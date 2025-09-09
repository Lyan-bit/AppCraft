//package org.xtext.example.generator
//
//import java.util.List
//import javax.inject.Inject
//import java.util.ArrayList
//import org.eclipse.xtext.naming.IQualifiedNameProvider
//import org.xtext.example.mobile.Attribute
//import org.xtext.example.mobile.BoundedLoopStatement
//import org.xtext.example.mobile.UnBoundedLoopStatement
//import org.xtext.example.mobile.ConditionalStatement
//import org.xtext.example.mobile.ReturnStatement
//import org.xtext.example.mobile.Enumeration
//import org.xtext.example.mobile.OperationDeclaration
//
//class SwiftOperations {
//	
//	@Inject extension IQualifiedNameProvider
//	@Inject extension KotlinSwiftExpressionsInterpreter
//	@Inject extension SwiftUseCaseClasses
//	 
//	var init_written = false
//	
//	def dispatch Object operationsSwift(Attribute a) 
//	{
//	'''var «a.name»: «a.type.get.toString» 
//	'''
//	} 
//
//	def dispatch Object operationSwift(BoundedLoopStatement bls) ''' 	 while «bls.condition.get» {
//			«bls.state.operationSwift»
//	 }
//	     '''
//
//	def dispatch Object operationSwift(UnBoundedLoopStatement uls) ''' 	    for «uls.variable.get» in «uls.range.getSwift» {
//		    «uls.state.operationSwift»
//	 }
//	  '''
//
//	def dispatch Object operationSwift(ConditionalStatement cs) ''' 	 if «cs.condition.get» {
//		«cs.then.operationSwift» 
//	 }
//«IF cs.elses !== null» 	    else {
//		«cs.elses.operationSwift»
//	 }
//		«ENDIF»  
//	'''
//
//	def dispatch Object operationSwift(CreateParameter cp) 
//	''' 	 «cp.name»: «cp.type.get.toString»'''
//
//	def dispatch Object operationSwift(CreateVariable cv) 
//	''' 	 «cv.declaration.get» «cv.name» : «cv.type.get.toString»'''
//
//	def dispatch Object operationSwift(CreateList cl) 
//	''' 	 «cl.declaration.get» «cl.name» = [«cl.type.get.toString»] ()'''
//
//	def dispatch Object operationSwift(AssignVariable ass) {
//		var text = ass.assign.get.toString()		
//		''' 	 «IF ass.target !== null »«ass.target.get».«ENDIF»«ass.name.fullyQualifiedName.lastSegment»«IF !(text.equals("\"\""))» = «IF (text.contains("Integer.valueOf") || text.contains("Double.valueOf")) && text.contains("+")»«convertStringToInt(text)»«ELSE»«text»«ENDIF»«ELSE» = «IF text.contains("Integer.valueOf")&& text.contains("+")»«convertStringToInt(text)»«ELSE»«text»«ENDIF»«ENDIF»'''
//	}
//	
//	def dispatch Object operationSwift(AssignList l) '''
//	«FOR v : l.values» 	 «l.name.fullyQualifiedName.lastSegment».append(«v.interpret»)
//	«ENDFOR»
//	'''
//
//	def dispatch operationSwift(BreakStatement bs) ''' 	 break
//	'''
//
//	def dispatch Object operationSwift(ReturnStatement rs) ''' 	 return «rs.assign.get»
//	'''
//	
//	//تحتاج مراجهة نسختها من كوتلن
//	def dispatch Object operationSwift(OperationCallStatement ocs) 
//		''' 	 «IF ocs.variable !== null » «ocs.variable.get» = «ENDIF»«IF ocs.target !== null »«ocs.target.get».«ENDIF»«ocs.name.fullyQualifiedName.lastSegment»(«FOR p : ocs.params SEPARATOR ', '»«p.get»«ENDFOR»)'''
//	
//	def structuralFeaturesSwift(StructuralFeature a) {
//		''' 	 «IF a instanceof Attribute»«IF a.type.kind instanceof Enumeration»«a.name»: «a.type.get.toString»«ENDIF»«ENDIF»'''
//	}
//	
//	// Convert String to Integer if it is a number (this is for kotlin not swift needs editing)
//	def String convertStringToInt(String str) {
//		var extend = ""
//		var text = ""
//		var num = 0
//		var check = false
//
//		if (!str.equals("\"\"")) {
//			var String[] splited = str.split("\\+")
//			num = splited.length
//			var List<String> newStatement = new ArrayList<String>()
//
//			for (var i = 0; i < num; i++) {
//				if ((i + 1 < num) && !check && (splited.get(i).contains("Integer.valueOf") || splited.get(i).contains("Double.valueOf")) &&
//					(splited.get(i + 1).contains("Integer.valueOf") || splited.get(i+1).contains("Double.valueOf"))) {
//					extend = "(" + splited.get(i) + " + "
//					check = true
//				} else if ((i + 1 < num) && check && (splited.get(i).contains("Integer.valueOf") || splited.get(i).contains("Double.valueOf")) &&
//					(splited.get(i + 1).contains("Integer.valueOf") || splited.get(i+1).contains("Double.valueOf")))
//					extend = extend + splited.get(i) + " + "
//				else if ((i + 1 < num) && (splited.get(i).contains("Integer.valueOf") || splited.get(i).contains("Double.valueOf")) &&
//					(!splited.get(i + 1).contains("Integer.valueOf") || !splited.get(i+1).contains("Double.valueOf"))) {
//					extend = extend + splited.get(i) + ")"
//					newStatement.add(extend)
//					extend = ""
//				} else if ((splited.get(i).contains("Integer.valueOf") || splited.get(i).contains("Double.valueOf") ) && !check) {
//					extend = "(" + splited.get(i) + ")"
//					newStatement.add(extend)
//					extend = ""
//					check = true
//				} else if ((splited.get(i).contains("Integer.valueOf") || splited.get(i).contains("Double.valueOf"))) {
//					extend = extend + splited.get(i) + ")"
//					newStatement.add(extend)
//					extend = ""
//				} else
//					newStatement.add(splited.get(i))
//			}
//        		
//			for (String s : newStatement) {
//				if (text == "")
//					text = s
//				else
//					text = text + " + " + s
//			}
//		}
//		return text
//	}
//	
//	///Generate Operations    
//	def generateSwift(OperationDeclaration op) {
//		'''
//		«IF !init_written»
//		«changeinit_written(init_written)»
//		init («IF op.params !== null»«FOR p : op.params SEPARATOR ', '»«p.get»«ENDFOR»«ENDIF») {
//			 «IF op.params !== null»
//			 «FOR p : op.params»
//			 «p.name» = «p.name»x
//			 «ENDFOR»
//			 «ENDIF»
//				  }
//		«ELSEIF op.name.toUpperCase.contains("reset") || op.name.toUpperCase.contains("clear") || op.name.toUpperCase.contains("cancel") »
//		  func resetData()
//		  { errorlist = [String]() }
//		«ELSE»
//		func «op.name»(«IF op.params !== null»«FOR p : op.params SEPARATOR ', '»«p.get»«ENDFOR»«ENDIF»)«IF op.retuns !== null» -> «op.retuns.get»«ENDIF» {
//		«FOR st : op.statements»
//			«st.operationSwift»
//		«ENDFOR»
//		}
//		«ENDIF»
//		'''}
//		
//	def String changeinit_written (Boolean write){
//		if (!write)
//			 init_written =  true
//		else 
//			 init_written = false
//		return ""
//	}
//}