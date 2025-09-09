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
import org.xtext.example.mobile.DataType
import org.eclipse.xtext.naming.IQualifiedNameProvider
import java.util.ArrayList
import org.xtext.example.mobile.ClassBodyElement
import org.xtext.example.mobile.Attribute
import org.xtext.example.mobile.OperationDeclaration
import org.xtext.example.mobile.Invariant
import org.xtext.example.mobile.Class
import org.xtext.example.mobile.Usecase
import org.xtext.example.mobile.Usage
import org.xtext.example.mobile.MachineLearning
import org.xtext.example.mobile.Classifier
import org.xtext.example.mobile.Ref
import org.xtext.example.mobile.Enumeration
import org.xtext.example.mobile.BasicStatements

class KotlinClassifierElements {  
	
	@Inject extension MobileExpressionsInterpreterKotlin 
	@Inject extension IQualifiedNameProvider 
	@Inject extension KotlinClassifier 
	@Inject extension MobileGenerator
	
	var returnStatement = false
    	 
		//use by: generateClassElements(Attribute attribute) and generateClassElements(OperationDeclaration operation) 
		//goal: return value of datatype
		def String getValueofDataType(String type) {
				var returning = "" 
				if (type == 'String')
				returning = '\"\"' 
				else if (type == 'Boolean')
				returning = 'false'
				else if (type == 'Int') 
				returning = '0'
				else if (type == 'Double') 
				returning = '0.0'
				else if (type == 'Float') 
				returning = '0.0F'
				else if (type == 'Date') 
				returning = '\"\"' 
				else if (type == 'Bitmap') 
				returning = '\"\"' 
				else if (type.contains('ArrayList')) 
				returning = type + '()'
				else if (type.contains('List')) 
				returning = type + '()'
				else if (type.contains('HashMap')) 
				returning = type + '()'
				else 
				returning = ''
				
				return returning
		}
		
		
		//classParameterList.add(element.name +'.'+ element.type.get.toString)
		//allClassParameterList.add(element.name +'.'+ element.type.get.toString+'&'+className
		//use by: DB class
		public var parameterNumber = 0
		def String printConstantDataBase(List<String> list, String name) {
			var returning = ""
			parameterNumber = 0
			for (var i=0; i<list.length; i++)
			if ( list.get(i).toString.substring(list.get(i).toString.indexOf('&')+1) == name ) {
			parameterNumber +=  1
			returning += "        const val "+name.toFirstLower+"Col"+list.get(i).toString.substring(0,list.get(i).toString.indexOf('.')).toFirstUpper+" = "+parameterNumber+'\n'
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
		
		def String printParameterPersist(String name, List<String> list) {
			var returning = ""
			for (var i=0; i<list.length; i++)
			if ( list.get(i).toString.substring(list.get(i).toString.indexOf('&')+1) == name ) {
			returning += "x."+list.get(i).toString.substring(0,list.get(i).toString.indexOf('.')) 
	         
	        if ( i+1<list.length && list.get(i+1).toString.substring(list.get(i+1).toString.indexOf('&')+1) == name)
	        returning += ", "
	        }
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
		'''        for («loop.par.name» in «loop.condition.get») {
	«loop.statement.generateStatements»
    }'''		
		}
		
//		def dispatch Object generateStatement(Counter c) { 
//		'''«c.name» in «c.condition.get»'''		
//		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(BoundedLoopStatement loop) { 
		'''        while («loop.condition.get») {
	«loop.statement.generateStatements»
	}'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(ConditionalStatement conditional) { 
		'''        if («conditional.condition.get») {
	  «conditional.then.generateStatements»
        }«IF conditional.elses !== null» else {
      «conditional.elses.generateStatements»
        }
«ENDIF»'''	
		}	

		//used by: generateStatements
		def dispatch Object generateStatement(CreationStatement creation) { 
		'''        var «creation.name»: «creation.type.get»'''		
		}
		
		//used by: generateStatements
		def dispatch Object generateStatement(ExecuteExpression execute) { 
		'''        «execute.generateExecuteExpression»'''		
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
		'''if («ce.expression.get») {
	«ce.expression1.get»
			}
	else {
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
		
		def dispatch Object generateUsecaseElements(MachineLearning ml) {
			''''''
		}
		
		def dispatch Object generateUsecaseElements(Parameter parameter) {
			'''private var «parameter.name»: «parameter.type.get»'''
		}
		
		def  Object generateParamsDeclaration(ParameterDeclaration parameter) { 
			'''private var «parameter.name»: «parameter.type.get»'''
		} 
	
		def printParameter(List<String> enumes, String name) {
			var returning = ""
			for (var i=0; i<enumes.length; i++)
				if (enumes.get(i).substring(0,enumes.get(i).indexOf('.')) == name) {
					returning += "\""+enumes.get(i).substring(enumes.get(i).indexOf('.')+1)+"\""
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
		 
		//use by: generateFragmentClassKotlin and generateClassKotlin 4 (It should be here to fill the array)
		//#1/4 «addToGuiList(className,'Class')»
		def dispatch Object generateClassElements(Attribute attribute) {
			'''
			«IF attribute.type.ref instanceof Class»    private lateinit var «attribute.type.ref.get»Bean: «attribute.type.ref.get»Bean
			«ELSEIF attribute.type.ref instanceof Enumeration»   var «attribute.name» = ""«IF attribute.kind !== null» /* «attribute.kind» */«ENDIF»
			«ELSEIF attribute.type instanceof DataType»    var «attribute.name» = «getValueofDataType(attribute.type.get.toString)» «IF attribute.kind !== null» /* «attribute.kind» */«ENDIF»
			«ENDIF»   
			'''	
			}
			
		//#2/4
		def dispatch Object generateClassElements(OperationDeclaration operation) {
			var operationName = operation.name
			returnStatement = false
			'''             
			    fun «operationName»(«FOR par : operation.params SEPARATOR ', '»«par.generateParameterDeclaration»«ENDFOR») «IF operation.type !== null»: «operation.type.get»«ENDIF» {
				«IF operation.activity instanceof Activity»
				«FOR s : operation.activity.statements»
				«IF s instanceof ExecuteExpression»
				«IF s instanceof BasicStatements»
«IF s instanceof ReturnStatement»«changereturnStatement(returnStatement)»
				«ENDIF»«ENDIF»«ENDIF»«ENDFOR»«ENDIF»
				
				«IF returnStatement»«changereturnStatement(returnStatement)»«operation.activity.generateActivity»
				«ELSE»var result = «IF operation.type !== null»«getValueofDataType(operation.type.get.toString)»«ELSE»""«ENDIF»
						«operation.activity.generateActivity»
				return result
				«ENDIF»
				             
		}			'''		
			}
			
		//#3/4
		def dispatch Object generateClassElements(Invariant invariant) { 
			'''
			if (d«invariant.get») {
				        } else {
				            errors.add("Constraint: d«invariant.get» failed")
				        }
			'''		
			}
			
		//#4/4
		def dispatch Object generateClassElements(Stereotype stereotype) {
			''''''		
			}
		
		//used by parameterList
		def String printParameterXList (List<UsecaseBodyElement> list, String name) {
			var returning = ""
						for (var i=0; i<list.length; i++)
							if (list.get(i).fullyQualifiedName.getSegment(list.get(i).fullyQualifiedName.getSegmentCount-2) == name) {
								returning += list.get(i).generateUsecaseParameterX
								if (i+1<list.length && list.get(i+1).fullyQualifiedName.getSegment(list.get(i).fullyQualifiedName.getSegmentCount-2) == name)
								returning += ", "}
			return returning
		}
		
		//used by PagerAdapter
		def String printPagerAdapter(List<String> list) {
			var returning = "    "
						for (var i=0; i<list.length; i++) {
								returning += "if (position == "+i+") {"+'\n'+
											 "        return "+list.get(i)+"Fragment.newInstance(mContext)"+
											 "    } \n"
							if (i+1<list.length )
								returning += "    else "
							else 	
								returning += "    return "+list.get(0)+"Fragment.newInstance(mContext) \n"
						}
			        			
			return returning
		}
		
		def String getEntity (Usecase usecase) {
			var returning = ""
			for (element: usecase.usecaseBodyElement)
				if (element instanceof Stereotype)
			 		if (element.ref !== null)
			 		 if (element.ref instanceof Ref)
			 		 	if (element.ref instanceof Classifier)
			 				returning = element.ref.fullyQualifiedName.lastSegment
			return returning
		}
		
		def String getSecondEntity (Usecase usecase, String entityName) {
			var returning = ""
			for (element: usecase.usecaseBodyElement)
				if (element instanceof Stereotype) 
			 		if (element.ref !== null)
			 		 if (element.ref instanceof Ref)
			 		 	if (element.ref instanceof Classifier)
			 		 	 if (element.ref.fullyQualifiedName.lastSegment.toString != entityName)
			 				returning = element.ref.fullyQualifiedName.lastSegment
			return returning
		}
		
		
		def String getEntity (Usecase usecase, String par) {
			var returning = ""
			var i = -1
			for (element: usecase.usecaseBodyElement) {
				i +=1
				if (element instanceof Stereotype) 
				 if (element.ref !== null ) {
				 	if (element.ref instanceof Ref)
			 		if ((element.ref instanceof ParameterDeclaration && element.ref.fullyQualifiedName.lastSegment.toString == par) || (element.ref instanceof Parameter && element.ref.fullyQualifiedName.lastSegment.toString == par))
			 			{val x = usecase.usecaseBodyElement.get(i+1)
			 			if (x instanceof Stereotype)
			 			if (x.ref !== null)
			 			if (x.ref instanceof Classifier)
			 				returning = x.ref.fullyQualifiedName.lastSegment}
			 			}
			 			}
			 			
			return returning
		}
		
		def String getEntityFromParameter (Usecase usecase) {
			var returning = ""
			for (element: usecase.params)
				if (element.type.ref instanceof Class)
			 		returning = element.type.ref.fullyQualifiedName.lastSegment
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
		
		def String getSearchName(Usecase usecase) {
		'''«FOR element: usecase.usecaseBodyElement»«IF element instanceof Stereotype»«IF element.str == 'searchBy' && element.ref !== null»«element.ref.fullyQualifiedName.lastSegment»«ENDIF»«ENDIF»«ENDFOR»'''
		}
		
		def List<String> getParameterList (String entityName, List<String> allClassParameterList) {
			var List<String> parameterList = new ArrayList<String>()  
			for (element: allClassParameterList)
				if (element.substring(element.indexOf('&')+1) == entityName)
					parameterList.add(element.substring(0, element.indexOf('.')))
					 
					return parameterList
		}
		
		def List<String> getParameterwithTypeList (String entityName, List<String> allClassParameterList) {
			var List<String> parameterList = new ArrayList<String>()
			for (element: allClassParameterList)
				if (element.substring(element.indexOf('&')+1) == entityName)
					parameterList.add(element.substring(0, element.indexOf('&')))
					
					return parameterList
		}
		
		def Boolean checkID (List<String> idList, String classNameCloud) {
			var returning = false
			for (i: idList) 
			{
				if (i.substring(i.indexOf('.')+1,i.indexOf('@')) == classNameCloud)
				returning = true
			} 
			return returning 
		}
		
		def String getParameter(List<String> parameterList, String useCaseName) {
			var returning = ""
				if (!parameterList.isEmpty )
				for(var i=0; i<parameterList.length; i++){
					if (parameterList.get(i).substring(parameterList.get(i).indexOf('@')+1) == useCaseName.toFirstUpper)
					returning+=parameterList.get(i).substring(0,parameterList.get(i).indexOf('.'))+"x: "+parameterList.get(i).substring(parameterList.get(i).indexOf('.')+1, parameterList.get(i).indexOf('@'))
					if (i+1 < parameterList.length && parameterList.get(i+1).substring(parameterList.get(i+1).indexOf('@')+1) == useCaseName.toFirstUpper && returning!="")
					returning+=", "}
				return returning	
		}
		
		def String getParameterd(List<String> parameterList, String useCaseName) {
			var returning = ""
				if (!parameterList.isEmpty)
				for(var i=0; i<parameterList.length; i++){
					if (parameterList.get(i).substring(parameterList.get(i).indexOf('@')+1) == useCaseName.toFirstUpper && parameterList.get(i).substring(parameterList.get(i).indexOf('.')+1,parameterList.get(i).indexOf('@')) == 'Bitmap')
					returning+="d"+parameterList.get(i).substring(0,parameterList.get(i).indexOf('.'))+"!!"
					else if (parameterList.get(i).substring(parameterList.get(i).indexOf('@')+1) == useCaseName.toFirstUpper)
					returning+="d"+parameterList.get(i).substring(0,parameterList.get(i).indexOf('.'))
					
					if (i+1 < parameterList.length && parameterList.get(i+1).substring(parameterList.get(i+1).indexOf('@')+1) == useCaseName.toFirstUpper && returning!="")
					returning+=", "}
				return returning	
		}
		def String getParameters(List<ParameterDeclaration> parameterList, List<UsecaseBodyElement> bodyList) {
			var returning = ""
			var x = 0
				for(body : bodyList){
					
					if (body instanceof Parameter) { 
					returning+=body.name + ": " + if (body.type.ref instanceof Enumeration || body.type.get.toString == 'Date' || body.type.get.toString == 'Bitmap') "String" else body.type.get
					
					if (x+1 < bodyList.length && bodyList.get(x+1) instanceof Parameter)
					returning+=", "}
					x+=1
				}
				if (!parameterList.isEmpty && returning != "")
				returning = ", "
				for(var i=0; i<parameterList.length; i++){
					returning+=parameterList.get(i).name+": " + if ( parameterList.get(i).type.ref instanceof Enumeration || parameterList.get(i).type.get.toString == 'Date' || parameterList.get(i).type.get.toString == 'Bitmap') "String" else parameterList.get(i).type.get
					if (i+1 < parameterList.length )
					returning+=", "}
				return returning	
		}

		def String changereturnStatement(Boolean statement){
			if (!statement)
			returnStatement = true
			else 
			returnStatement = false
			return ""
		}
		
		def String getScreenELement(Parameter element, String usecaseName, List<String> enumerationList) {
			var returning = ""
		    var done = false
			for (var i=0; i< enumerationList.length; i++)
			if (!done && element.type.ref.fullyQualifiedName.lastSegment == enumerationList.get(i).substring(0,enumerationList.get(i).indexOf('.')) && enumerationList.get(i).substring(enumerationList.get(i).indexOf('@')+1) == '2')  
			 { returning="		    <TableRow>" + '\n' +
						"				<TextView    android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Label\"" +'\n' +
						"				             android:textStyle=\"bold\"" +'\n' +
						"				             android:background=\"#EEFFBB\"" +'\n' +
						"				             android:text=\""+element.name.toFirstUpper+":\" />" +'\n' +
						"				<RadioGroup" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Group\"" +'\n' +
						"				             android:orientation=\"horizontal\"" +'\n' +
						"				             android:layout_span=\"4\"" +'\n' +
						"				             android:layout_width=\"fill_parent\"" +'\n' +
						"				             android:layout_height=\"wrap_content\" >" +'\n' +
						"				"+'\n' +
						"				<RadioButton android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+(enumerationList.get(i).substring(enumerationList.get(i).indexOf('.')+1,enumerationList.get(i).indexOf('@'))).toFirstUpper+"\""+'\n' +
						"				             android:layout_width=\"wrap_content\"" +'\n' +
						"				             android:layout_height=\"wrap_content\"" +'\n' +
						"				             android:text=\""+enumerationList.get(i).substring(enumerationList.get(i).indexOf('.')+1,enumerationList.get(i).indexOf('@')).toFirstUpper+"\" />" +'\n' +
						"				"+'\n' +
						"				<RadioButton android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+enumerationList.get(i+1).substring(enumerationList.get(i+1).indexOf('.')+1,enumerationList.get(i+1).indexOf('@')).toFirstUpper+"\"" +'\n' +
						"				             android:layout_width=\"wrap_content\"" +'\n' +
						"				             android:layout_height=\"wrap_content\"" +'\n' +
						"				             android:text=\""+enumerationList.get(i+1).substring(enumerationList.get(i+1).indexOf('.')+1,enumerationList.get(i+1).indexOf('@')).toFirstUpper+"\" />" +'\n' +
						"				"+'\n' +
						"				</RadioGroup>" +'\n' +
						"		    </TableRow>" + '\n\n' 
				
				done = true}
				else if (element.type.ref.fullyQualifiedName.lastSegment == enumerationList.get(i).substring(0,enumerationList.get(i).indexOf('.')) && enumerationList.get(i).substring(enumerationList.get(i).indexOf('@')+1) != '2')
				returning="		    <TableRow>"+'\n' +
						"				 <TextView" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Label\"" +'\n' +
						"				             android:textStyle=\"bold\"" +'\n' +
						"				             android:background=\"#EEFFBB\""+'\n' +
						"				             android:text=\""+element.name.toFirstUpper+":\" />" +'\n' +
						"				 <Spinner" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Spinner\"" +'\n' +
						"				             android:layout_width=\"fill_parent\""+'\n' +
						"				             android:layout_height=\"wrap_content\""+'\n' +
						"				             android:layout_span=\"4\" />"+'\n' +
						"			</TableRow>"+'\n\n' 
				 
				 return returning
		}
		
		def String getScreenELement(ParameterDeclaration element, String usecaseName, List<String> enumerationList) {
			var returning = ""
		
			for (var i=0; i< enumerationList.length; i++)
			if (element.type.ref.fullyQualifiedName.lastSegment == enumerationList.get(i).substring(0,enumerationList.get(i).indexOf('.')) && enumerationList.get(i).substring(enumerationList.get(i).indexOf('@')+1) == '2')  
			  returning="		    <TableRow>" + '\n' +
						"				<TextView    android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Label\"" +'\n' +
						"				             android:textStyle=\"bold\"" +'\n' +
						"				             android:background=\"#EEFFBB\"" +'\n' +
						"				             android:text=\""+element.name.toFirstUpper+":\" />" +'\n' +
						"				<RadioGroup" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Group\"" +'\n' +
						"				             android:orientation=\"horizontal\"" +'\n' +
						"				             android:layout_span=\"4\"" +'\n' +
						"				             android:layout_width=\"fill_parent\"" +'\n' +
						"				             android:layout_height=\"wrap_content\" >" +'\n' +
						"				"+'\n' +
						"				<RadioButton android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+(enumerationList.get(i).substring(enumerationList.get(i).indexOf('.')+1,enumerationList.get(i).indexOf('@'))).toFirstUpper+"\""+'\n' +
						"				             android:layout_width=\"wrap_content\"" +'\n' +
						"				             android:layout_height=\"wrap_content\"" +'\n' +
						"				             android:text=\""+enumerationList.get(i).substring(enumerationList.get(i).indexOf('.')+1,enumerationList.get(i).indexOf('@')).toFirstUpper+"\" />" +'\n' +
						"				"+'\n' +
						"				<RadioButton android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+enumerationList.get(i+1).substring(enumerationList.get(i+1).indexOf('.')+1,enumerationList.get(i+1).indexOf('@')).toFirstUpper+"\"" +'\n' +
						"				             android:layout_width=\"wrap_content\"" +'\n' +
						"				             android:layout_height=\"wrap_content\"" +'\n' +
						"				             android:text=\""+enumerationList.get(i+1).substring(enumerationList.get(i+1).indexOf('.')+1,enumerationList.get(i+1).indexOf('@')).toFirstUpper+"\" />" +'\n' +
						"				"+'\n' +
						"				</RadioGroup>" +'\n' +
						"		    </TableRow>" + '\n\n' 
				
				
				else if (element.type.ref.fullyQualifiedName.lastSegment == enumerationList.get(i).substring(0,enumerationList.get(i).indexOf('.')) && enumerationList.get(i).substring(enumerationList.get(i).indexOf('@')+1) != '2')
				returning="		    <TableRow>"+'\n' +
						"				 <TextView" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Label\"" +'\n' +
						"				             android:textStyle=\"bold\"" +'\n' +
						"				             android:background=\"#EEFFBB\""+'\n' +
						"				             android:text=\""+element.name.toFirstUpper+":\" />" +'\n' +
						"				 <Spinner" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Spinner\"" +'\n' +
						"				             android:layout_width=\"fill_parent\""+'\n' +
						"				             android:layout_height=\"wrap_content\""+'\n' +
						"				             android:layout_span=\"4\" />"+'\n' +
						"			</TableRow>"+'\n\n' 
				 
				 return returning
		}
		
		def String getScreenELement(ParameterDeclaration element, String usecaseName) {
			var returning = ""
			returning="		    <TableRow>"+'\n' +
						"				 <TextView" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Label\"" +'\n' +
						"				             android:textStyle=\"bold\"" +'\n' +
						"				             android:background=\"#EEFFBB\""+'\n' +
						"				             android:text=\""+element.name.toFirstUpper+":\" />" +'\n' +
						"				 <Spinner" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Spinner\"" +'\n' +
						"				             android:layout_width=\"fill_parent\""+'\n' +
						"				             android:layout_height=\"wrap_content\""+'\n' +
						"				             android:layout_span=\"4\" />"+'\n' +
						"			</TableRow>"+'\n\n' 
				 
				 return returning

		}
		def String getScreenELement(Parameter element, String usecaseName) {
			var returning = ""
			returning="		    <TableRow>"+'\n' +
						"				 <TextView" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Label\"" +'\n' +
						"				             android:textStyle=\"bold\"" +'\n' +
						"				             android:background=\"#EEFFBB\""+'\n' +
						"				             android:text=\""+element.name.toFirstUpper+":\" />" +'\n' +
						"				 <Spinner" +'\n' +
						"				             android:id=\"@+id/"+usecaseName+element.name.toFirstUpper+"Spinner\"" +'\n' +
						"				             android:layout_width=\"fill_parent\""+'\n' +
						"				             android:layout_height=\"wrap_content\""+'\n' +
						"				             android:layout_span=\"4\" />"+'\n' +
						"			</TableRow>"+'\n\n' 
				 
				 return returning
		}
		
		def String getParamater (Usecase usecase) {
			var written = false
			var result = ""
			var x = 1
			for (i: usecase.usecaseBodyElement) {
				if (i instanceof Parameter) {
					if (usecase.params.length > 0 && !written) 
					{ result += ", " 
					  changeWritten(written)
					}
					if (i.type.ref instanceof Class) 
					{   result += "instance"+i.type.ref.get.toString
						result +="!!"
					}
					else if (i.type.get.toString == 'Bitmap') 
					{result += "d"+i.name+"!!"}
					else 
				    {result += "d"+i.name}
				    
				    if (x < usecase.usecaseBodyElement.length)
				    if (usecase.usecaseBodyElement.get(x) instanceof Parameter)
				    result += ', '
				}
				x += 1
			}
			return result
		}
		
		def Boolean changeWritten(Boolean written) {
		if (!written) 
		return true
		else 
		return false
		}
	
}