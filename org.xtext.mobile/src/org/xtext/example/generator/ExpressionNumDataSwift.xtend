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
import org.xtext.example.mobile.Refrence

class ExpressionNumDataSwift {

	@Inject extension IQualifiedNameProvider

	
	def dispatch Object interpret(OperationExpression oe) {
		if (oe.op == '->')
		'''«oe.left.bring» -> «oe.right.bring»'''
		else if (oe.op == '..')
		'''«oe.left.bring» .. «oe.right.bring»'''
	}
	
	def dispatch Object interpret(LogicalExpression a) {
		if (a.op == '&&')
		'''«a.left.bring» && «a.right.bring»'''
		else if (a.op == '||')
		'''«a.left.bring» || «a.right.bring»'''
	}
	
	def dispatch Object interpret(EqualityExpression e) {
	    if (e.op == '>')
		'''«e.left.bring» > «e.right.bring»'''
		else if (e.op == '<')
		'''«e.left.bring» < «e.right.bring»'''
		else if (e.op == '<=')
		'''«e.left.bring» <= «e.right.bring»'''
		else if (e.op == '>=')
		'''«e.left.bring» >= «e.right.bring»'''
		else if (e.op == '==')
		'''«e.left.bring» == «e.right.bring»'''
		else if (e.op == '!=')
		'''«e.left.bring» != «e.right.bring»'''
	}

	def dispatch Object interpret(FactorExpression m) {
		if (m.op == '*')
		'''«m.left.bring» * «m.right.bring»'''
		else if (m.op == '/')
		'''«m.left.bring» / «m.right.bring»'''
		else if (m.op == '+')
		'''«m.left.bring» + «m.right.interpret»'''
		else if (m.op == '-')
		'''«m.left.bring» - «m.right.bring»'''
	}
		
	def dispatch Object interpret(BractedExpression e) {
		'''(«e.expression.bring»)'''
	}
	
	def dispatch Object interpret(Not e) {
		'''!(«e.expression.bring»)'''
	}
	
	def dispatch Object bring(BasicExpression e) {
		'''«e.interpret»'''
	}

	def dispatch Object bring(Expression e) {
		'''«e.bring»'''
	}
	
	def dispatch Object bring(SignedINT i) {
		if (i.value.sign == '-')
		'''- «i.value.digit»'''
		else if (i.value.sign == '+')
		'''+ «i.value.digit»'''
	}
	
	def dispatch Object bring(SignedDouble i) {
		if (i.value.sign == '-')
		'''- «i.value.digit».«i.value.digit2»'''
		else if (i.value.sign == '+')
		'''+ «i.value.digit».«i.value.digit2»'''
	}
	
	def dispatch Object bring(IntegerConstant i) {
		'''«i.value»'''
	}
	
	def dispatch Object bring(DoubleConstant n) {
		'''«n.value».«n.value2»'''
	} 
	
	def dispatch Object bring(StringConstant s) {
		'''"«s.value»"'''
	} 

	def dispatch Object bring(BoolConstant b) {
		'''«b.value»'''
	} 

	
	def dispatch Object interpret(VariableRef varRef) {
		if (varRef.variable.ref !== null )
		'''«varRef.variable.ref.fullyQualifiedName.lastSegment»'''
	}
	
		def dispatch Object interpret(Ref ref) {
		if (ref.variable.ref !== null )
		'''«ref.variable.bring»'''
	}
	
def dispatch bring(VariableRef varRef) {
		if (varRef.variable.ref !== null )
		if(varRef.variable.ref instanceof EnumLiteral)
		'''"«varRef.variable.ref.fullyQualifiedName.lastSegment»"'''
		else
		'''«varRef.variable.ref.fullyQualifiedName.lastSegment»'''
	}
	
		def dispatch bring(Ref ref) {
		if (ref.variable.ref !== null )
		'''«ref.variable.bring»'''
	}
	
	def dispatch Object interpret(Factor2ExpressionRef fe) {
		'''«fe.variable.bringting»'''	
	}
	
	def dispatch Object bring(Factor2ExpressionRef fe) {
		'''«fe.variable.bringting»'''	
	}
	
	def dispatch Object bringting(Factor2Expression1 factor) {
		'''«factor.function.bring»(«factor.expression.bring»)'''
	}
	
	def dispatch Object bring(OCLFunction factor) { 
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
	
	def dispatch Object bringting(Factor2Expression2 factor) {
		'''oclAsType («factor.type.bring»)'''
	}
	
	def dispatch Object bringting(Factor2Expression3 factor) {
		'''«factor.fun.bring»'''
	}
	
	def dispatch Object bring(OCLFun factor) {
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
	
	def dispatch Object bringting(Factor2Expression4 factor) {
		if (factor.call !== null)
		'''«factor.call.name»(«FOR par: factor.params SEPARATOR ', '»«par.bring»«ENDFOR»)'''
		else if (factor.op2 !== null)
		'''«factor.op2.bring»(«FOR par: factor.params SEPARATOR ', '»«par.bring»«ENDFOR»)'''
	}
	
	
	def dispatch Object bring(Result result) {
		'''result'''
	}

	def dispatch Object bring(CreationStatement c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(ParameterDeclaration c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(Par c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(UsecaseBodyElement c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(Attribute c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(EnumLiteral c) {
		'''"«c.fullyQualifiedName.lastSegment»"'''
	}
	
	def dispatch Object bring(UnBoundedLoopStatement c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object interpret(Parameter c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(Parameter c) {
		'''«c.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(Type d) {
		if (d instanceof DataType)
		'''«d.dataType.bring»''' 
		else if (d.ref !== null)
		'''«d.ref.fullyQualifiedName.lastSegment»''' 
		else if (d instanceof Collection)
		'''«d.bring»'''
	} 
	
	def dispatch Object bring(Datatypes d) {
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
	
	def dispatch Object bring(Classifier c) {
		'''«c.fullyQualifiedName.lastSegment»''' 
	}
	
	def dispatch Object bring(Class c) {
		'''«c.fullyQualifiedName.lastSegment.toFirstUpper»''' 
	}  
	
	def dispatch Object bring(Enumeration e) {
		'''«e.fullyQualifiedName.lastSegment»''' 
	}
	
	def dispatch Object bring(Usecase u) {
		'''«u.fullyQualifiedName.lastSegment»''' 
	}
	
	def dispatch Object bring(Collection c) {
		'''«IF c instanceof Sequence»
		   «IF c.ref !== null»
			[«c.ref.bring»VO]
			«ELSEIF c.dataType !== null»
			[«c.dataType.bring»]
		   «ENDIF»
		«ELSEIF c instanceof Set»
		   «IF c.ref !== null»
		   	List <«c.ref.bring»>
		   	«ELSEIF c.dataType !== null»
		   	List <«c.dataType.bring»>
		   «ENDIF»
		«ELSEIF c instanceof Map»
		   «IF c.dataType !== null»
		    Map<«c.dataType.bring», <«c.ref.bring»>
		   «ELSE»
		    Map<«c.dataType.bring», <«c.dataType2.bring»>
		   «ENDIF»
		«ENDIF»
		'''
	}
	
	def dispatch Object bring(Sequence c) {
		if (c.ref !== null)
			'''[«c.ref.fullyQualifiedName.lastSegment»VO]'''
		else if (c.dataType !== null)
			'''[«c.dataType.bring»]'''
		
	}
	
	def dispatch Object bring(Set c) {
		if (c.ref !== null)
			'''List<«c.ref.fullyQualifiedName.lastSegment»>'''
		else if (c.dataType !== null)
			'''List<«c.dataType.bring»>'''
	}
	
	def dispatch Object bring(Map c) {
	'''Map<«c.dataType.bring» ,«c.ref.fullyQualifiedName.lastSegment»>'''
	}
	
	def dispatch Object bring(Function c) {
		if (c.dataType !== null && c.dataType2 !== null)
			'''func («c.dataType.bring», «c.dataType2.bring»)'''
		else if (c.dataType !== null && c.ref2 !== null)
		'''func («c.dataType.bring», «c.ref2.fullyQualifiedName.lastSegment»)'''
		else if (c.ref !== null && c.dataType2 !== null)
			'''func («c.ref.fullyQualifiedName.lastSegment», «c.dataType2.bring»)'''
		else if (c.ref !== null && c.ref2 !== null)
		'''func («c.ref.fullyQualifiedName.lastSegment», «c.ref2.fullyQualifiedName.lastSegment»)'''
	}
	
	def dispatch Object bring(Usage use) {
		'''«use.ref.bring»'''
	}
	
	def dispatch Object bring(RefExpression ref) {
		'''«ref.bring»'''
	}
	
	def dispatch Object bring(DotExpression exp) {
		'''«IF exp.head !== null»«exp.head.bring»«ENDIF»«IF exp.tail !== null».«exp.tail.bring.toString»«ENDIF»'''
	}
	
	def dispatch Object bring(EntityRef entity) {
		'''«entity.entity.fullyQualifiedName.lastSegment»'''  
	}
	
	def dispatch Object bring(ReferenceExpressionElement ref) {
		'''«ref.ref.fullyQualifiedName.lastSegment»'''
	}
	
	def dispatch Object bring(OperationDeclaration ref) {
		'''«ref.fullyQualifiedName.lastSegment»'''
	}
}
