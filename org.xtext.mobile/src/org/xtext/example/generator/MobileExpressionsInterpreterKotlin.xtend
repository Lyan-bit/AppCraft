package org.xtext.example.generator

import com.google.inject.Inject
import org.eclipse.xtext.naming.IQualifiedNameProvider
import org.xtext.example.mobile.Attribute
import org.xtext.example.mobile.BasicExpression
import org.xtext.example.mobile.BoolConstant
import org.xtext.example.mobile.BractedExpression
import org.xtext.example.mobile.CreationStatement
import org.xtext.example.mobile.DataType
import org.xtext.example.mobile.Datatypes
import org.xtext.example.mobile.DoubleConstant
import org.xtext.example.mobile.EnumLiteral
import org.xtext.example.mobile.EqualityExpression
import org.xtext.example.mobile.Expression
import org.xtext.example.mobile.Factor2Expression1
import org.xtext.example.mobile.Factor2Expression2
import org.xtext.example.mobile.Factor2Expression3
import org.xtext.example.mobile.Factor2Expression4
import org.xtext.example.mobile.Factor2ExpressionRef
import org.xtext.example.mobile.FactorExpression
import org.xtext.example.mobile.IntegerConstant
import org.xtext.example.mobile.LogicalExpression
import org.xtext.example.mobile.Not
import org.xtext.example.mobile.OCLFun
import org.xtext.example.mobile.OCLFunction
import org.xtext.example.mobile.OperationExpression
import org.xtext.example.mobile.Parameter
import org.xtext.example.mobile.ParameterDeclaration
import org.xtext.example.mobile.Par
import org.xtext.example.mobile.Result
import org.xtext.example.mobile.SignedDouble
import org.xtext.example.mobile.SignedINT
import org.xtext.example.mobile.StringConstant
import org.xtext.example.mobile.Type
import org.xtext.example.mobile.UnBoundedLoopStatement
import org.xtext.example.mobile.UsecaseBodyElement
import org.xtext.example.mobile.VariableRef
import org.xtext.example.mobile.Collection
import org.xtext.example.mobile.Sequence
import org.xtext.example.mobile.Set
import org.xtext.example.mobile.Map
import org.xtext.example.mobile.Function
import org.xtext.example.mobile.Classifier
import org.xtext.example.mobile.Enumeration
import org.xtext.example.mobile.Usecase
import org.xtext.example.mobile.Class
import org.xtext.example.mobile.Usage
import org.xtext.example.mobile.DotExpression
import org.xtext.example.mobile.EntityRef
import org.xtext.example.mobile.RefExpression
import org.xtext.example.mobile.ReferenceExpressionElement
import org.xtext.example.mobile.Ref
import org.xtext.example.mobile.OperationDeclaration
import org.eclipse.emf.ecore.EObject
import org.eclipse.xtext.nodemodel.util.NodeModelUtils
import org.xtext.example.mobile.MobilePackage
import org.xtext.example.mobile.Precondition

class MobileExpressionsInterpreterKotlin {

	@Inject extension IQualifiedNameProvider
	
	def dispatch Object interpret(OperationExpression oe) {
		if (oe.op == '->')
		'''«oe.left.get» -> «oe.right.get»'''
		else if (oe.op == '..')
		'''«oe.left.get» .. «oe.right.get»'''
	}
	
	def dispatch Object interpret(LogicalExpression a) {
		if (a.op == '&&')
		'''«a.left.get» && «a.right.get»'''
		else if (a.op == '||')
		'''«a.left.get» || «a.right.get»'''
	}
	
	def dispatch Object interpret(EqualityExpression e) {
	    if (e.op == '>')
		'''«e.left.get» > «e.right.get»'''
		else if (e.op == '<')
		'''«e.left.get» < «e.right.get»'''
		else if (e.op == '<=')
		'''«e.left.get» <= «e.right.get»'''
		else if (e.op == '>=')
		'''«e.left.get» >= «e.right.get»'''
		else if (e.op == '==')
		'''«e.left.get» == «e.right.get»'''
		else if (e.op == '!=')
		'''«e.left.get» != «e.right.get»'''
	}

	def dispatch Object interpret(FactorExpression m) {
		if (m.op == '*')
		'''«m.left.get» * «m.right.get»'''
		else if (m.op == '/')
		'''«m.left.get» / «m.right.get»'''
		else if (m.op == '+')
		'''«m.left.get» + «m.right.interpret»'''
		else if (m.op == '-')
		'''«m.left.get» - «m.right.get»'''
	}
		
	def dispatch Object interpret(BractedExpression e) {
		'''(«e.expression.get»)'''
	}
	
	def dispatch Object interpret(Not e) {
		'''!(«e.expression.get»)'''
	}
	
	def dispatch Object get(BasicExpression e) {
		'''«e.interpret»'''
	}	
	
	def dispatch Object get(Expression e) {
		'''«e.get»'''
	}
	
	def dispatch Object get(SignedINT i) {
		if (i.value.sign == '-')
		'''- «i.value.digit»'''
		else if (i.value.sign == '+')
		'''+ «i.value.digit»'''
	}
	
	def dispatch Object get(SignedDouble i) {
		if (i.value.sign == '-')
		'''- «i.value.digit».«i.value.digit2»'''
		else if (i.value.sign == '+')
		'''+ «i.value.digit».«i.value.digit2»'''
	}
	
	def dispatch Object get(IntegerConstant i) {
		'''«i.value»'''
	}
	
	def dispatch Object get(DoubleConstant n) {
		'''«n.value».«n.value2»'''
	} 
	
	def dispatch Object get(StringConstant s) {
		'''"«s.value»"'''
	} 

	def dispatch Object get(BoolConstant b) {
		'''«b.value»'''
	} 


	def dispatch Object interpret(VariableRef varRef) {
		if (varRef.variable.ref !== null )
		'''«varRef.variable.ref.fullyQualifiedName.lastSegment»'''
	}
	
		def dispatch Object interpret(Ref ref) {
		if (ref.variable.ref !== null )
		'''«ref.variable.get»'''
	}
	
def dispatch get(VariableRef varRef) {
		if (varRef.variable.ref !== null )
		if(varRef.variable.ref instanceof EnumLiteral)
		'''"«varRef.variable.ref.fullyQualifiedName.lastSegment»"'''
		else
		'''«varRef.variable.ref.fullyQualifiedName.lastSegment»'''
	}
	
		def dispatch get(Ref ref) {
		if (ref.variable.ref !== null )
		'''«ref.variable.get»'''
	}
	
	def dispatch Object interpret(Factor2ExpressionRef fe) {
		'''«fe.variable.getting»'''	
	}
	
	def dispatch Object get(Factor2ExpressionRef fe) {
		'''«fe.variable.getting»'''	
	}
	
	def dispatch Object getting(Factor2Expression1 factor) {
		'''«factor.function.get»(«factor.expression.get»)'''
	}
	
	def dispatch Object get(OCLFunction factor) { 
		switch (factor) {
			case POW: '''pow'''
			case GCD: '''gcd'''
			case AT: '''at'''
			case UNION: '''union'''
			case INTERSECTION: '''intersection'''
			case INCLUDES: '''includes'''
			case EXCLUDES: '''excludes'''
			case INCLUDING: '''including'''
			case EXCLUDING: '''excluding'''
			case APPLY: '''apply'''
			case OCLISTYPEOF: '''oclIsTypeOf'''
			case OCLISKINDOF: '''oclIsKindOf'''
			case COLLECT: '''collect'''
			case SELECT: '''select'''
			case REJECT: '''reject'''
			case FORALL: '''forAll'''
			case EXISTS: '''exists'''
			case EXISTS1: '''exists1'''
			case ONE: '''one'''
		}
	}
	
	def dispatch Object getting(Factor2Expression2 factor) {
		'''oclAsType («factor.type.get»)'''
	}
	
	def dispatch Object getting(Factor2Expression3 factor) {
		'''«factor.fun.get»'''
	}
	
	def dispatch Object get(OCLFun factor) {
		switch (factor) {
			case SIZE: '''size()''' 
			case ISEMPTY: '''isEmpty()'''
			case NOTEMPTY: '''notEmpty()'''
			case ANY: '''any()'''
			case LOG: '''log()'''
			case EXP: '''exp()'''
			case SIN: '''sin()'''
			case COS: '''cos()'''
			case TAN: '''tan()'''
			case ASIN: '''asin()'''
			case ACOS: '''acos()'''
			case ATAN: '''atan()'''
			case LOG10: '''log10()'''
			case FIRST: '''first()'''
			case LAST: '''last()'''
			case FRONT: '''front()'''
			case TAIL: '''tail()'''
			case COSH: '''cosh()'''
			case TANH: '''tanh()'''
			case SINH: '''sinh()'''
			case FLOOR: '''floor()'''
			case CEIL: '''ceil()'''
			case ROUND: '''round()'''
			case ABS: '''abs()'''
			case OCLTYPE: '''oclType()'''
			case OCLISUNDEFINED: '''oclIsUndefined()'''
			case OCLISINVALID: '''oclIsInvalid()'''
			case SUM: '''sum()'''
			case PRD: '''prd()'''
			case MAX: '''max()'''
			case MIN: '''min()'''
			case SQRT: '''sqrt()'''
			case CBRT: '''cbrt()'''
			case SQR: '''sqr()'''
		}
	}
	
	def dispatch Object getting(Factor2Expression4 factor) {
		if (factor.call !== null)
		'''«factor.call.name»(«FOR par: factor.params SEPARATOR ', '»«par.get»«ENDFOR»)'''
		else if (factor.op2 !== null)
		'''«factor.op2.get»(«FOR par: factor.params SEPARATOR ', '»«par.get»«ENDFOR»)'''
	}
	
	
	def dispatch Object get(Result result) {
		'''result'''
	}

	def dispatch Object get(CreationStatement c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(ParameterDeclaration c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	def dispatch Object get(Par c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(UsecaseBodyElement c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(Attribute c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(EnumLiteral c) {
		'''"«c.fullyQualifiedName.lastSegment»"'''
	}
	
	def dispatch Object get(UnBoundedLoopStatement c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object interpret(Par c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object interpret(Parameter c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(Parameter c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(Type d) {
		if (d instanceof DataType)
		'''«d.dataType.get»''' 
		else if (d.ref !== null)
		'''«d.ref.fullyQualifiedName.lastSegment»''' 
		else if (d instanceof Collection)
		'''«d.get»'''
	} 
	
	def dispatch Object interpret(Type d) {
		if (d instanceof DataType)
		'''«d.dataType.get»''' 
		else if (d.ref !== null)
		'''«d.ref.fullyQualifiedName.lastSegment»''' 
		else if (d instanceof Collection)
		'''«d.get»'''
	} 
	
	def dispatch Object get(Datatypes d) {
		switch (d) {
			case STRING: '''String''' 
			case BOOLEAN: '''Boolean'''
			case INTEGER: '''Int'''
			case DOUBLE: '''Double'''
			case FLOAT: '''Float'''
			case IMAGE: '''Bitmap'''
			case FILE: '''File''' 
			case DATE: '''Date''' 
			case VOID: '''''' 
		}
	}
	
	def dispatch Object iterpret(Datatypes d) {
		switch (d) {
			case STRING: '''String''' 
			case BOOLEAN: '''Boolean'''
			case INTEGER: '''Int'''
			case DOUBLE: '''Double'''
			case FLOAT: '''Float'''
			case IMAGE: '''Bitmap'''
			case FILE: '''File''' 
			case DATE: '''Date''' 
			case VOID: '''''' 
		}
	}
	
	def dispatch Object get(Classifier c) {
		'''«c.fullyQualifiedName.lastSegment»''' 
	}
	
	def dispatch Object get(Class c) {
		'''«c.fullyQualifiedName.lastSegment»''' 
	}  
	
	def dispatch Object get(Enumeration e) {
		'''«e.fullyQualifiedName.lastSegment»''' 
	}
	
	def dispatch Object get(Usecase u) {
		'''«u.fullyQualifiedName.lastSegment»''' 
	}
	
	def dispatch Object get(Collection c) {
		'''«IF c instanceof Sequence»
		   «IF c.ref !== null»
			ArrayList <«c.ref.get»>
			«ELSEIF c.dataType !== null»
			ArrayList <«c.dataType.get»>
		   «ENDIF»
		«ELSEIF c instanceof Set»
		   «IF c.ref !== null»
		   	List <«c.ref.get»>
		   	«ELSEIF c.dataType !== null»
		   	List <«c.dataType.get»>
		   «ENDIF»
		«ELSEIF c instanceof Map»
		   «IF c.dataType !== null»
		    Map<«c.dataType.get», <«c.ref.get»>
		   «ELSE»
		    Map<«c.dataType.get», <«c.dataType2.get»>
		   «ENDIF»
		«ENDIF»
		'''
	}
	
	def dispatch Object get(Sequence c) {
		if (c.ref !== null)
			'''ArrayList<«c.ref.fullyQualifiedName.lastSegment»>'''
		else if (c.dataType !== null)
			'''ArrayList<«c.dataType.get»>'''
		
	}
	
	def dispatch Object get(Set c) {
		if (c.ref !== null)
			'''List<«c.ref.fullyQualifiedName.lastSegment»>'''
		else if (c.dataType !== null)
			'''List<«c.dataType.get»>'''
	}
	
	def dispatch Object get(Map c) {
	'''Map<«c.dataType.get» ,«c.ref.fullyQualifiedName.lastSegment»>'''
	}
	
	def dispatch Object get(Function c) {
		if (c.dataType !== null && c.dataType2 !== null)
			'''fun («c.dataType.get», «c.dataType2.get»)'''
		else if (c.dataType !== null && c.ref2 !== null)
		'''fun («c.dataType.get», «c.ref2.fullyQualifiedName.lastSegment»)'''
		else if (c.ref !== null && c.dataType2 !== null)
			'''fun («c.ref.fullyQualifiedName.lastSegment», «c.dataType2.get»)'''
		else if (c.ref !== null && c.ref2 !== null)
		'''fun («c.ref.fullyQualifiedName.lastSegment», «c.ref2.fullyQualifiedName.lastSegment»)'''
	}
	
	def dispatch Object get(Usage use) {
		'''«use.ref.get»'''
	}
	
	def dispatch Object get(RefExpression ref) {
		'''«ref.get»'''
	}
	
	def dispatch Object get(DotExpression exp) {
		'''«IF exp.head !== null»«exp.head.get»«ENDIF»«IF exp.tail !== null».«exp.tail.get.toString»«IF exp.op !== null»()«ENDIF»«ENDIF»'''
	} 
	
	def dispatch Object get(EntityRef entity) {
		'''«entity.entity.fullyQualifiedName.lastSegment»'''  
	}
	
	def dispatch Object get(ReferenceExpressionElement ref) {
		'''«ref.ref.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object get(OperationDeclaration ref) {
		'''«ref.fullyQualifiedName.lastSegment»'''
	}
	
}
