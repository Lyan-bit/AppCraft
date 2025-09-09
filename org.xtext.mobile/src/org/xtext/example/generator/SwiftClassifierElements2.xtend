package org.xtext.example.generator

import javax.inject.Inject
import org.xtext.example.mobile.Activity
import org.xtext.example.mobile.BoundedLoopStatement
import org.xtext.example.mobile.BractedStatement
import org.xtext.example.mobile.Break
import org.xtext.example.mobile.ConditionalStatement
import org.xtext.example.mobile.Continue
import org.xtext.example.mobile.CreationStatement
import org.xtext.example.mobile.EvaluationStatement
import org.xtext.example.mobile.ExecuteExpression
import org.xtext.example.mobile.ExecutionStatement
import org.xtext.example.mobile.FullStatement
import org.xtext.example.mobile.ParameterDeclaration
import org.xtext.example.mobile.Par
import org.xtext.example.mobile.ReturnStatement
import org.xtext.example.mobile.SkipStatement
import org.xtext.example.mobile.Statement
import org.xtext.example.mobile.Usage
import org.xtext.example.mobile.UnBoundedLoopStatement
import org.xtext.example.mobile.FunctionExpression
import org.xtext.example.mobile.BasicExpression
import org.xtext.example.mobile.ConditionalExpression
import org.xtext.example.mobile.LambdaExpression
import org.xtext.example.mobile.LetExpression
import org.xtext.example.mobile.Expression
import java.util.List 
import org.xtext.example.mobile.UsecaseBodyElement
import org.xtext.example.mobile.Parameter
import org.xtext.example.mobile.Precondition
import org.xtext.example.mobile.Extends
import org.xtext.example.mobile.ExtendedBy
import org.xtext.example.mobile.UsecaseExpression 
import org.xtext.example.mobile.Stereotype
import org.eclipse.xtext.naming.IQualifiedNameProvider
import java.util.ArrayList
import org.xtext.example.mobile.ClassBodyElement
import org.xtext.example.mobile.Attribute
import org.xtext.example.mobile.OperationDeclaration
import org.xtext.example.mobile.Invariant
import org.xtext.example.mobile.Usecase
import org.xtext.example.mobile.BasicStatements
import org.xtext.example.mobile.Classifier

class SwiftClassifierElements2 {
	
	@Inject extension MobileExpressionsInterpreterSwift
	@Inject extension IQualifiedNameProvider
	
	var returnStatement = false
    	 
		//use by: generateClassElements(Attribute attribute) and generateClassElements(OperationDeclaration operation) 
		//goal: return value of datatype
		def String getValueofDataType2(String type) {
				var returning = ""
				if (type == 'String') 
				returning = '\"\"' 
				else if (type == 'Bool')
				returning = 'false'
				else if (type == 'Int') 
				returning = '0'
				else if (type == 'Double' || type == 'Float') 
				returning = '0.0'
				else 
				returning = 'nil'
				
				return returning
		}
		
		//used by: generateClassElements(OperationDeclaration operation)
		def Object generateParameterDeclaration2(ParameterDeclaration parameter) { 
		'''«parameter.name»: «parameter.type.get»'''		
		}
		
		//used by: generateClassElements(OperationDeclaration operation)
		def Object generateParameterDeclaration2(Par parameter) { 
		'''«parameter.name»: «parameter.type.get»'''		
		}
		
		//used by: generateClassElements(OperationDeclaration operation)
		def Object generateActivity2(Activity activity) {
		'''«FOR statement : activity.statements»«statement.generateStatements2»
«ENDFOR»'''	
		} 
		
		//used by: generateActivity
		def Object generateStatements2(Statement statement) { 
		'''«statement.generateStatement2»'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement2(UnBoundedLoopStatement loop) { 
		'''for (_,«loop.par.name») in «IF loop.par.type.ref instanceof Classifier»x.get«loop.condition.get.toString.toFirstUpper»()«ELSE»«loop.condition.get»«ENDIF» {
	«loop.statement.generateStatements2»
}'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement2(BoundedLoopStatement loop) { 
		'''while «loop.condition.get» {
	«loop.statement.generateStatements2»
}'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement2(ConditionalStatement conditional) { 
		'''if «conditional.condition.get» {
	  «conditional.then.generateStatements2»
}«IF conditional.elses !== null» else {
      «conditional.elses.generateStatements2»
}
«ENDIF»'''	
		}	
		
		//used by: generateStatements
		def dispatch Object generateStatement2(CreationStatement creation) { 
		'''var «creation.name»: «creation.type.get»'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement2(ExecuteExpression execute) { 
		'''«execute.generateExecuteExpression2»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#1
		def dispatch Object generateExecuteExpression2(EvaluationStatement execute) { 
		'''«IF execute.create !== null»  «execute.create.name» «ELSEIF execute.sfRef !== null»  «execute.sfRef.get» «ELSEIF execute.result !== null»  result «ENDIF» = «execute.right.generateExpressions2»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#2
		def dispatch Object generateExecuteExpression2(SkipStatement execute) { 
		'''Skip'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#3
		def dispatch Object generateExecuteExpression2(Continue execute) { 
		'''Continue'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#4
		def dispatch Object generateExecuteExpression2(Break execute) { 
		'''Break'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#5
		def dispatch Object generateExecuteExpression2(FullStatement execute) { 
		'''var «execute.name» : «execute.type.get» = «execute.expression1.get»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#6
		def dispatch Object generateExecuteExpression2(ExecutionStatement execute) { 
		'''«execute.expression2.get»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#7
		def dispatch Object generateExecuteExpression2(ReturnStatement execute) { 
		'''return «IF execute.expression3.get !== null»«execute.expression3.get»«ENDIF»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#8
		def dispatch Object generateExecuteExpression2(BractedStatement execute) { 
		'''(«execute.statement.generateStatements2»)'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#9
		def dispatch Object generateExecuteExpression2(FunctionExpression execute) { 
		if (execute.name.contains("persist"))
		'''«execute.name» (x: x.get«FOR par : execute.params SEPARATOR ', '»«par.get.toString.toFirstUpper»«ENDFOR»())'''
		else
		'''«execute.name» («FOR par : execute.params SEPARATOR ', '»«par.get»«ENDFOR»)'''		
		}
		
		//used by:  generateExecuteExpression(EvaluationStatement execute)
		def Object getStructuralFeatureReference2(Usage ref) {
		'''«ref.ref.get»'''	
		}
		
		//Expression
		//used by: generateExecuteExpression(EvaluationStatement execute)
		def Object generateExpressions2(Expression e) {
		'''«e.generateExpression2»'''	
		}
		
		//used by: generateExpressions
		def dispatch Object generateExpression2(BasicExpression be) {
		'''«be.get»'''	
		}
		
		//used by: generateExpressions
		def dispatch generateExpression2(ConditionalExpression ce) {
		'''if «ce.expression.get» {
	«ce.expression1.get»
} else {
	«ce.expression2.get»
}'''	
		}
		
		//used by: generateExpressions
		def dispatch generateExpression2(LambdaExpression la) {
		'''lambda «la.name»: «la.type.get» in «la.expression.get»'''	
		}
		    
		//used by: generateExpressions
		def dispatch generateExpression2(LetExpression le) {
		'''let «le.name»: «le.type.get» = «le.expression.get» in «le.expression1.get»'''	
		}
		
		//Goal: generate usecase elements
		def Object generateUsecaseBodyElement2(UsecaseBodyElement body) {
			'''«body.generateUsecaseElements2»'''
		}
	 
	 	//1/7
		def dispatch Object generateUsecaseElements2(Parameter parameter) {
        '''let «parameter.name»: «parameter.type.get» = «IF parameter.type.ref instanceof Classifier»x.get«parameter.name.toFirstUpper»()«ELSE»«parameter.name»«ENDIF»'''
		}
	
		def printParameter2(List<String> enumes, String name) {
			var returning = ""
			for (var i=0; i<enumes.length; i++)
				if (enumes.get(i).substring(0,enumes.get(i).indexOf('.')) == name) {
					returning += enumes.get(i).substring(enumes.get(i).indexOf('.')+1,enumes.get(i).indexOf('@'))
					if (i+1<enumes.length && enumes.get(i+1).substring(0,enumes.get(i+1).indexOf('.')) == name)
					returning += ", "}
			return returning
		}
		
	    //To generate parameter of usecase	
		def generateUsecaseParameter2 (UsecaseBodyElement par) {
			if (par instanceof Parameter)
			'''«par.fullyQualifiedName.lastSegment»: «par.type.get»'''
		}
		
		//To generate parameter of usecase	
		def generateUsecaseParameterX2(UsecaseBodyElement par) {
			if (par instanceof Parameter)
			'''«par.fullyQualifiedName.lastSegment»x: «par.type.get»'''
		}
		
		//2/7
		def dispatch Object generateUsecaseElements2(Precondition pre) {
		'''«pre.expression.get»'''
		}

	 	//3/7
		def dispatch Object generateUsecaseElements2(Extends extend) {
		'''«extend.extends.fullyQualifiedName.lastSegment»''' 
		}
		
		//4/7
		def dispatch Object generateUsecaseElements2(ExtendedBy extend) {
		'''«extend.extendby.fullyQualifiedName.lastSegment»'''
		}
 		
		//5/7
		def dispatch Object generateUsecaseElements2(Activity activity) {
		'''«FOR statement : activity.statements»«statement.generateStatements2»«ENDFOR»'''
		}
		
		//6/7
		def dispatch Object generateUsecaseElements2(UsecaseExpression usecaseExpression) {
		'''«usecaseExpression.expression.get»'''
		}
		
		//7/7
		def dispatch Object generateUsecaseElements2(Stereotype stereotype) {
		''''''
		}
		
		//Goal: generate class elements (Attribute, OperationDeclaration, Invariant, and Stereotype) 
		def Object generateClassBody2(ClassBodyElement body) {
				'''«body.generateClassElements2»''' 
			}
		 
		//use by: generateFragmentClassSwift and generateClassSwift 4 (It should be here to fill the array)
		//#1/4
		def dispatch Object generateClassElements2(Attribute attribute) {
			'''let «attribute.name»: «attribute.type.get» = «IF attribute.type.ref instanceof Classifier»x.get«attribute.name.toFirstUpper»«ELSE»«attribute.name»«ENDIF»()
			'''	
			}
			
		//#2/4
		def dispatch Object generateClassElements2(OperationDeclaration operation) {
			var operationName = operation.name

		'''func «operationName»(«FOR par : operation.params SEPARATOR ', '»«par.generateParameterDeclaration2»«ENDFOR») «IF operation.type !== null»-> «operation.type.get»«ENDIF» {
			var result = «IF operation.type !== null»«getValueofDataType2(operation.type.get.toString)»«ELSE»""«ENDIF»
			«operation.activity.generateActivity2»
			return result
			}
			'''		
			}
			
		//#3/4
		def dispatch Object generateClassElements2(Invariant invariant) { 
			'''
			if («invariant.get») { } 
			else {
				  errorList.append("Invariant «invariant.get» failed")
				 }
			'''		 
			}
			
		//#4/4
		def dispatch Object generateClassElements2(Stereotype stereotype) {
			''''''		
			}
		
}