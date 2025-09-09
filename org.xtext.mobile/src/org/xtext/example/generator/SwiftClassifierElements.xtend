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

class SwiftClassifierElements {
	
	@Inject extension MobileExpressionsInterpreterSwift
	@Inject extension IQualifiedNameProvider
	
	var returnStatement = false
    	 
		//use by: generateClassElements(Attribute attribute) and generateClassElements(OperationDeclaration operation) 
		//goal: return value of datatype
		def String getValueofDataType(String type) {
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
		def Object generateParameterDeclaration(ParameterDeclaration parameter) { 
		'''«parameter.name»: «parameter.type.get»'''		
		}
		
		//used by: generateClassElements(OperationDeclaration operation)
		def Object generateParameterDeclaration(Par parameter) { 
		'''«parameter.name»: «parameter.type.get»'''		
		}
		
		//used by: generateClassElements(OperationDeclaration operation)
		def Object generateActivity(Activity activity) {
		'''«FOR statement : activity.statements»«statement.generateStatements»
«ENDFOR»'''	
		} 
		
		//used by: generateActivity
		def Object generateStatements(Statement statement) { 
		'''«statement.generateStatement»'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(UnBoundedLoopStatement loop) { 
		'''for (_,«loop.par.name») in «IF loop.par.type.ref instanceof Classifier»x.get«loop.condition.get.toString.toFirstUpper»()«ELSE»«loop.condition.get»«ENDIF» {
	«loop.statement.generateStatements»
}'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(BoundedLoopStatement loop) { 
		'''while «loop.condition.get» {
	«loop.statement.generateStatements»
}'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(ConditionalStatement conditional) { 
		'''if «conditional.condition.get» {
	  «conditional.then.generateStatements»
}«IF conditional.elses !== null» else {
      «conditional.elses.generateStatements»
}
«ENDIF»'''	
		}	
		
		//used by: generateStatements
		def dispatch Object generateStatement(CreationStatement creation) { 
		'''var «creation.name»: «creation.type.get»'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(ExecuteExpression execute) { 
		'''«execute.generateExecuteExpression»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#1
		def dispatch Object generateExecuteExpression(EvaluationStatement execute) { 
		'''«IF execute.create !== null»  «execute.create.name» «ELSEIF execute.sfRef !== null»  «execute.sfRef.get» «ELSEIF execute.result !== null»  result «ENDIF» = «execute.right.generateExpressions»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#2
		def dispatch Object generateExecuteExpression(SkipStatement execute) { 
		'''Skip'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#3
		def dispatch Object generateExecuteExpression(Continue execute) { 
		'''Continue'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#4
		def dispatch Object generateExecuteExpression(Break execute) { 
		'''Break'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#5
		def dispatch Object generateExecuteExpression(FullStatement execute) { 
		'''var «execute.name» : «execute.type.get» = «execute.expression1.get»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#6
		def dispatch Object generateExecuteExpression(ExecutionStatement execute) { 
		'''«execute.expression2.get»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#7
		def dispatch Object generateExecuteExpression(ReturnStatement execute) { 
		'''return «IF execute.expression3.get !== null»«execute.expression3.get»«ENDIF»'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#8
		def dispatch Object generateExecuteExpression(BractedStatement execute) { 
		'''(«execute.statement.generateStatements»)'''		
		}
		
		//used by: generateStatement(ExecuteExpression execute) 9
		//#9
		def dispatch Object generateExecuteExpression(FunctionExpression execute) { 
		if (execute.name.contains("persist"))
		'''«execute.name» (x: x.get«FOR par : execute.params SEPARATOR ', '»«par.get.toString.toFirstUpper»«ENDFOR»())'''
		else
		'''«execute.name» («FOR par : execute.params SEPARATOR ', '»«par.get»«ENDFOR»)'''		
		}
		
		//used by:  generateExecuteExpression(EvaluationStatement execute)
		def Object getStructuralFeatureReference (Usage ref) {
		'''«ref.ref.get»'''	
		}
		
		//Expression
		//used by: generateExecuteExpression(EvaluationStatement execute)
		def Object generateExpressions(Expression e) {
		'''«e.generateExpression»'''	
		}
		
		//used by: generateExpressions
		def dispatch Object generateExpression(BasicExpression be) {
		'''«be.get»'''	
		}
		
		//used by: generateExpressions
		def dispatch generateExpression(ConditionalExpression ce) {
		'''if «ce.expression.get» {
	«ce.expression1.get»
} else {
	«ce.expression2.get»
}'''	
		}
		
		//used by: generateExpressions
		def dispatch generateExpression(LambdaExpression la) {
		'''lambda «la.name»: «la.type.get» in «la.expression.get»'''	
		}
		    
		//used by: generateExpressions
		def dispatch generateExpression(LetExpression le) {
		'''let «le.name»: «le.type.get» = «le.expression.get» in «le.expression1.get»'''	
		}
		
		//Goal: generate usecase elements
		def Object generateUsecaseBodyElement(UsecaseBodyElement body) {
			'''«body.generateUsecaseElements»'''
		}
	 
	 	//1/7
		def dispatch Object generateUsecaseElements(Parameter parameter) {
        '''let «parameter.name»: «parameter.type.get» = «IF parameter.type.ref instanceof Classifier»x.get«parameter.name.toFirstUpper»()«ELSE»«parameter.name»«ENDIF»'''
		}
	
		def printParameter(List<String> enumes, String name) {
			var returning = ""
			for (var i=0; i<enumes.length; i++)
				if (enumes.get(i).substring(0,enumes.get(i).indexOf('.')) == name) {
					returning += enumes.get(i).substring(enumes.get(i).indexOf('.')+1,enumes.get(i).indexOf('@'))
					if (i+1<enumes.length && enumes.get(i+1).substring(0,enumes.get(i+1).indexOf('.')) == name)
					returning += ", "}
			return returning
		}
		
	    //To generate parameter of usecase	
		def generateUsecaseParameter (UsecaseBodyElement par) {
			if (par instanceof Parameter)
			'''«par.fullyQualifiedName.lastSegment»: «par.type.get»'''
		}
		
		//To generate parameter of usecase	
		def generateUsecaseParameterX (UsecaseBodyElement par) {
			if (par instanceof Parameter)
			'''«par.fullyQualifiedName.lastSegment»x: «par.type.get»'''
		}
		
		//2/7
		def dispatch Object generateUsecaseElements(Precondition pre) {
		'''«pre.expression.get»'''
		}

	 	//3/7
		def dispatch Object generateUsecaseElements(Extends extend) {
		'''«extend.extends.fullyQualifiedName.lastSegment»''' 
		}
		
		//4/7
		def dispatch Object generateUsecaseElements(ExtendedBy extend) {
		'''«extend.extendby.fullyQualifiedName.lastSegment»'''
		}
 		
		//5/7
		def dispatch Object generateUsecaseElements(Activity activity) {
		'''«FOR statement : activity.statements»«statement.generateStatements»«ENDFOR»'''
		}
		
		//6/7
		def dispatch Object generateUsecaseElements(UsecaseExpression usecaseExpression) {
		'''«usecaseExpression.expression.get»'''
		}
		
		//7/7
		def dispatch Object generateUsecaseElements(Stereotype stereotype) {
		''''''
		}
		
		//Goal: generate class elements (Attribute, OperationDeclaration, Invariant, and Stereotype) 
		def Object generateClassBody(ClassBodyElement body) {
				'''«body.generateClassElements»''' 
			}
		 
		//use by: generateFragmentClassSwift and generateClassSwift 4 (It should be here to fill the array)
		//#1/4
		def dispatch Object generateClassElements(Attribute attribute) {
			'''let «attribute.name»: «attribute.type.get» = «IF attribute.type.ref instanceof Classifier»x.get«attribute.name.toFirstUpper»«ELSE»«attribute.name»«ENDIF»()
			'''	
			}
			
		//#2/4
		def dispatch Object generateClassElements(OperationDeclaration operation) {
			var operationName = operation.name
			returnStatement = false
		'''func «operationName»(«FOR par : operation.params SEPARATOR ', '»«par.generateParameterDeclaration»«ENDFOR») «IF operation.type !== null»-> «operation.type.get»«ENDIF» {«IF operation.activity instanceof Activity»«FOR s : operation.activity.statements»«IF s instanceof ExecuteExpression»«IF s instanceof BasicStatements»«IF s instanceof ReturnStatement»«changereturnStatement(returnStatement)»
			«ENDIF»«ENDIF»«ENDIF»«ENDFOR»«ENDIF»

«IF returnStatement»«changereturnStatement(returnStatement)»
	var result = «IF operation.type !== null»«getValueofDataType(operation.type.get.toString)»«ELSE»""«ENDIF»

	if x.is«operation.name.toFirstUpper»Error()
	   {  «IF operation.type !== null» return result «ENDIF»}
«operation.activity.generateActivity»
«ELSE»
	var result = «IF operation.type !== null»«getValueofDataType(operation.type.get.toString)»«ELSE»""«ENDIF»
	        
	if x.is«operation.name.toFirstUpper»Error()
	   { «IF operation.type !== null» return result «ENDIF»}
	«operation.activity.generateActivity»
	«IF operation.type !== null»  return result «ENDIF»
	«ENDIF»
}
		
			'''		
			}
			
		//#3/4
		def dispatch Object generateClassElements(Invariant invariant) { 
			'''
			if («invariant.get») { } 
			else {
				  errorList.append("Invariant «invariant.get» failed")
				 }
			'''		 
			}
			
		//#4/4
		def dispatch Object generateClassElements(Stereotype stereotype) {
			''''''		
			}
		
		
		def String printEnumeration(List<String> strings, String str) {
			var returning = ""
			for (i : 0..strings.length-1)
			 if (strings.get(i).substring(0,strings.get(i).indexOf('.')) == str)
			 	returning = (str)+"."+(strings.get(i).substring(strings.get(i).indexOf('.')+1))
			
			return returning
		}
		
		def String getEntity (Usecase usecase) {
			var returning = ""
			for (element: usecase.usecaseBodyElement)
				if (element instanceof Stereotype)
			 		if (element.ref !== null)
			 			returning = element.ref.fullyQualifiedName.lastSegment
			return returning
		}
		
		def String getID (String entityName, List<String> idList) {
		'''«FOR element: idList»«IF element.substring(element.indexOf('.')+1,element.indexOf('@')) == entityName»«element.substring(0, element.indexOf('.'))»«ENDIF»«ENDFOR»'''
		}
		
		def String getIDType (String id, List<String> idList) {
		'''«FOR element: idList»«IF element.substring(0,element.indexOf('.')) == id»«element.substring(element.indexOf('@')+1)»«ENDIF»«ENDFOR»'''
		}
		
		def String getDerived (String entityName, List<String> derivedList) {
		'''«FOR element: derivedList»«IF element.substring(element.indexOf('.')+1,element.indexOf('@')) == entityName»«element.substring(0, element.indexOf('.'))»«ENDIF»«ENDFOR»'''
		}
		
		def String getTask (Usecase usecase) {
		'''«FOR element: usecase.usecaseBodyElement»«IF element instanceof Stereotype»«element.str»«ENDIF»«ENDFOR»'''
		}
		
		def List<String> getParameterList (String entityName, List<String> allClassParameterList) {
			var List<String> parameterList = new ArrayList<String>()
			for (element: allClassParameterList)
				if (element.substring(element.indexOf('&')+1) == entityName)
					parameterList.add(element.substring(0, element.indexOf('.'))+element.substring(element.indexOf('.'), element.indexOf('&')))
					
					return parameterList
		}

		
		def Boolean checkID (List<String> idList, String classNameCloud) {
			var returning = false
			for (i: idList) 
			{
				if (i.substring(i.indexOf('.')+1) == classNameCloud)
				returning = true
			} 
			return returning
		}
		
		public var parameterNumberSwift = 0
		def String printConstantDataBase(List<String> list, String name) {
			var returning = ""
			parameterNumberSwift = 0
			for (var i=0; i<list.length; i++)
			if ( list.get(i).toString.substring(list.get(i).toString.indexOf('&')+1) == name ) {
			returning += "  static let "+name+"Col"+list.get(i).toString.substring(0,list.get(i).toString.indexOf('.')).toFirstUpper+" = "+parameterNumberSwift+'\n'
	        parameterNumberSwift +=  1
	        }
			return returning
		}
		
		def String printParameterStringDataBase(List<String> list, String name) {
			var returning = ""
			for (var i=0; i<list.length; i++)
			if ( list.get(i).toString.substring(list.get(i).toString.indexOf('&')+1) == name ) {
			returning += "\"" + list.get(i).toString.substring(0,list.get(i).toString.indexOf('.')) + "\""
	         
	        if ( i+1<list.length && list.get(i+1).toString.substring(list.get(i+1).toString.indexOf('&')+1) == name)
	        returning += ", "
	        }
			return returning
		}
		
		def String printParameterDataBase(List<String> list, String name) {
			var returning = ""
			for (var i=0; i<list.length; i++)
			if ( list.get(i).toString.substring(list.get(i).toString.indexOf('&')+1) == name ) {
			returning += list.get(i).toString.substring(0,list.get(i).toString.indexOf('.'))
	         
	        if ( i+1<list.length && list.get(i+1).toString.substring(list.get(i+1).toString.indexOf('&')+1) == name)
	        returning += ", "
	        }
			return returning
		}
		
		def String printCreate (List<String> allClassParameterList, String className, List<String> idList) {
			var x = ""
			for (var i=0 ; i < allClassParameterList.length ;  i++) {
				if (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className) {
					if (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Double' || allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Int' || allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Float')
						x += "     + " +  "String(" + className.toFirstLower + "vo.get" + allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper +"())"
					else
					    x += "     + \"'\" + " + className.toFirstLower + "vo.get" + allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper + "() + \"'\"" 

					if (i+1 < allClassParameterList.length && allClassParameterList.get(i+1).substring(allClassParameterList.get(i+1).indexOf('&')+1) == className)
						 x += " + \",\" \n"
				}
			}
			return x
		}
		
		def String printEdit (List<String> allClassParameterList, String className, List<String> idList) {
			var x = ""
			
			for (var i=0 ; i < allClassParameterList.length ;  i++) {
			if (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className) 
				if (allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')) != getID (className, idList)) {
					if ((allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1 ,allClassParameterList.get(i).indexOf('&'))) == 'Int'|| (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1 ,allClassParameterList.get(i).indexOf('&'))) == 'Double'|| (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1 ,allClassParameterList.get(i).indexOf('&'))) == 'Float')
				     x += "    + \" " + allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')) + " = \" + String(" + className.toFirstLower + "vo.get" + allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper +"()) \n"
			    	else 
			    	 x += "    + \" " + allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')) + " = '\"+" + className.toFirstLower + "vo.get" + allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper + "() + \"'\" \n"
			    	
			    	if (i+1 < allClassParameterList.length && allClassParameterList.get(i+1).substring(allClassParameterList.get(i+1).indexOf('&')+1) == className)
			    	x += "    + \",\" \n"
			    }
			}
			if (getIDType(className, idList) == 'Int' || getIDType(className, idList) == 'Double' || getIDType(className, idList) == 'Float')  	
			    x += "    + \" WHERE " + getID (className, idList) + " = \" + String(" + className.toFirstLower + "vo.get" + getID (className, idList).toFirstUpper + "()) \n" 
 			else	
 			    x += "    + \" WHERE " + getID (className, idList) + " = '\" + " + className.toFirstLower + "vo.get" + getID (className, idList).toFirstUpper + "() + \"'\" \n" 
			
			
			return x
		}
		
		def String printList(List<String> allClassParameterList,String className) {
			var x = 0
			var all = ""
		
			for (i: 0..allClassParameterList.length-1) {
			if (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className) {
				x += 1
				if ((allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1 ,allClassParameterList.get(i).indexOf('&'))) == 'Int'|| (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1 ,allClassParameterList.get(i).indexOf('&'))) == 'Double' ) {
			    all +="    let queryResult"+className+"COL"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toUpperCase+" = sqlite3_column_"+(allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&'))).toLowerCase+"(queryStatement, "+x+") \n"
			    all +="    let "+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+" = "+(allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')))+"(queryResult"+className+"COL"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toUpperCase+") \n"
			    all +="    "+className.toFirstLower+"vo.set"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper+"(x: "+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+") \n"
				all += "\n"
				}
				else if ((allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1 ,allClassParameterList.get(i).indexOf('&'))) == 'Float') {
			    all +="    let queryResult"+className+"COL"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toUpperCase+" = sqlite3_column_double(queryStatement, "+x+") \n"
			    all +="    let "+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+" = Float(queryResult"+className+"COL"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toUpperCase+") \n"
			    all +="    "+className.toFirstLower+"vo.set"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper+"(x: "+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+") \n"
				all += "\n"
				}
				else {
				all += "    guard let queryResult"+className+"COL"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toUpperCase+" = sqlite3_column_text(queryStatement, "+x+") \n"
	      		all += "    else { return res } \n"
	      		all += "    let "+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+" = String(cString: queryResult"+className+"COL"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toUpperCase+") \n"
	      		all += "    "+className.toFirstLower+"vo.set"+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper+"(x: "+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+") \n"
				all += "\n"
				}
			  } 
			}
			return all
		}
		
		def String printCounter (List<String> allClassParameterList, String className) {
		var num = 0	
		var x = ""
		for (i: 0..allClassParameterList.length-1)
		if (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className) { 
		x +="		  " + "res!."+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))+" = list["+num+"]."+allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))
		num += 1
		}
		}
		
		def String getSearchName(Usecase usecase) {
		'''«FOR element: usecase.usecaseBodyElement»«IF element instanceof Stereotype»«IF element.str == 'searchBy' && element.ref !== null»«element.ref.fullyQualifiedName.lastSegment»«ENDIF»«ENDIF»«ENDFOR»'''
		}
		
		def String changereturnStatement(Boolean statement){
			if (!statement)
			returnStatement = true
			else 
			returnStatement = false
			return ""
		}
		
}