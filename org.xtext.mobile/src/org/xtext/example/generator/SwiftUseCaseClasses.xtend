//package org.xtext.example.generator
//
//import java.util.List
//import java.util.ArrayList
//import javax.inject.Inject
//import org.eclipse.xtext.naming.IQualifiedNameProvider
//import org.xtext.example.mobile.Class
//import org.xtext.example.mobile.Attribute
//import org.xtext.example.mobile.Enumeration
//import org.xtext.example.mobile.DataType
//import org.xtext.example.mobile.OperationDeclaration
//import org.xtext.example.mobile.ReturnStatement
//import org.xtext.example.mobile.EnumLiteral
//
//class SwiftUseCaseClasses { 
//	
//	@Inject extension IQualifiedNameProvider
//	@Inject extension KotlinSwiftExpressionsInterpreter
//	@Inject extension MobileGenerator
//	@Inject extension SwiftOperations
//	
//	var type_written = false 
//	var type_written2 = false
//	var written = false
//	 
//	var variable = ""
//	public var className = ""
//	var objType = ""
//	var List<String> enumList = new ArrayList<String>()
//	
//	def Object printing6() {
//		 '''
//		printing6 - SwiftUseCaseClasses «'\n'»
//		enumList: «'\n'»
//		«enumList»
//		«'\n'»
//		''' 
//	}
//	 
//	//Generate other app's class
//	def generateVOSwift(Class c) {
//	  	type_written = false 
//	  	type_written2 = false
//	  	className = c.name
//	  	''' 
//		                 
//		                 
//		                 
//		import Foundation
//		
//		class «className»VO : ObservableObject {
//		 
//		«FOR stf : c.structuralFeatures»
//«««		//needs edit
//		«IF stf instanceof Attribute»    @Published var «stf.name»«IF stf.type.kind instanceof Enumeration»: «stf.name» = «stf.name».«FOR e : enumList»«IF e.substring(0,e.indexOf('.')) == stf.type.get.toString && !type_written»«changetype_written(type_written)»«e.substring(e.indexOf('.')+1,e.length)»«ENDIF»«ENDFOR»«ELSEIF stf.type.kind instanceof Class»«stf.type.get.toString»«ELSEIF stf.type instanceof DataType»«IF stf.type.get.toString == "String" »: String = ""«ELSEIF stf.type.get.toString == "Boolean"»: Bool = false«ELSEIF  stf.type.get.toString == "Double"»: Double = 0.0«ELSEIF stf.type.get.toString == "Integer"»: Int = 0
//		«ENDIF»
//		«ENDIF»
//		«ENDIF»
//		«changetype_written(type_written)» 
//		«ENDFOR»
//		    static var defaultInstance : «className»VO? = nil
//		    var errorlist : [String] = [String]()
//		                                         
//		    «checkType(className)»
//		    «buttonAndOperationTypeList»
//			  			
//		    init() {}
//		
//		    static func «className»VO() -> «className»VO {
//			    if defaultInstance == nil
//			     { defaultInstance = «className»VO() }
//			    return defaultInstance!
//			  }
//
//			 init(«FOR stf : c.structuralFeatures SEPARATOR ', '»«IF stf instanceof Attribute»«stf.name»x: «IF stf.type.kind instanceof Enumeration»«stf.type.get»«ELSEIF stf.type.kind instanceof Class»«stf.type.get»«ELSEIF stf.type instanceof DataType»«IF stf.type.get.toString == "String"»String«ELSEIF stf.type.get.toString == "Boolean"»Boolean«ELSEIF stf.type.get.toString == "Double"»Double«ELSEIF stf.type.get.toString == "Float"»Float«ELSEIF stf.type.get.toString == "Integer"»Int«ENDIF»«ENDIF»«ENDIF»«ENDFOR»)  {
//		«FOR stf : c.structuralFeatures»«IF stf instanceof Attribute»		 «stf.name» = «stf.name»x
//			          «ENDIF»«ENDFOR»
//			  }
//		
//		«FOR stf : c.structuralFeatures»«IF stf instanceof Attribute»    func get«stf.name»() -> «IF stf.type.kind instanceof Enumeration»«stf.type.get»«ELSEIF stf.type.kind instanceof Class»«stf.type.get»«ELSEIF stf.type instanceof DataType»«IF stf.type.get.toString == "String"»String«ELSEIF stf.type.get.toString == "Boolean"»Boolean«ELSEIF stf.type.get.toString == "Double"»Double«ELSEIF stf.type.get.toString == "Float"»Float«ELSEIF stf.type.get.toString == "Integer"»Int«ENDIF»«ENDIF» {
//			 return «stf.name»
//			 }
//				 
//			«ENDIF»«ENDFOR»
//			
//		«FOR stf : c.structuralFeatures»«IF stf instanceof Attribute»    func set«stf.name»(_x: «IF stf.type.kind instanceof Enumeration»«stf.name») «ELSEIF stf.type instanceof DataType»«IF stf.type.get.toString == "String"» String) «ELSEIF stf.type.get.toString == "Boolean"» Boolean) «ELSEIF stf.type.get.toString == "Double"»Double) «ELSEIF stf.type.get.toString == "Float"»Float)«ELSEIF stf.type.get.toString == "Integer"»Int) «ENDIF»«ENDIF»{
//			 «stf.name» = _x  
//			 }
//				  
//			«ENDIF»«ENDFOR»
//		
//		«IF objType == "String" »	func setresult (_x: String) {
//			 	   result = _x }
//		«ELSEIF objType == "Integer"»	func setresult (_x: Int) {
//				  result = _x }
//		«ELSEIF objType == "Double"»	func setresult (_x: Double) {
//				  result = _x }
//		«ELSEIF objType == "Boolean" || objType == "Bool"»	func setresult (_x: Int) {
//				  result = _x }
//		«ENDIF»
//		
//		«FOR bot: buttonAndOperationTypeList»
//	    «IF bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) == "void" && bot.substring(bot.indexOf('#')+1) == c.name »
//	        func «bot.substring(bot.indexOf('$')+1, bot.indexOf('@'))»«c.name»() {
//	     «FOR stf : c.structuralFeatures»
//	     «IF stf instanceof Attribute»	    «stf.name» = «IF stf.type.kind instanceof Enumeration»«stf.type.kind.name».«FOR e : enumList»«IF e.substring(0,e.indexOf('.')) == stf.type.get && !type_written2»«changetype_written2(type_written2)»«e.substring(e.indexOf('.')+1,e.length)»«ENDIF»«ENDFOR»«ELSEIF stf.type instanceof DataType»«IF stf.type.get.toString == "String"» "" «ELSEIF stf.type.get.toString == "Boolean"» false «ELSEIF  stf.type.get.toString == "Double"» 0.0 «ELSEIF  stf.type.get.toString == "Integer" » 0 «ENDIF»«ENDIF»«ENDIF»
//	     «changetype_written2(type_written2)»
//	     «ENDFOR»
//	     «IF objType == "String"»	    result = ""
//	     «ELSEIF objType == "Integer"»	    result = 0
//	     «ELSEIF objType == "Double"»	    result = 0.0
//	     «ENDIF»
//	          }
//		«ENDIF» 
//		«ENDFOR»
//
//		    func resetData() { 
//		  	   errorlist = [String]()
//		     }
//		
//		
//		  func is«c.name»Error() -> Bool { 
//		  	resetData()
//		    «FOR stf : c.structuralFeatures»
//			    «IF stf instanceof Attribute»
//			    «IF stf.type instanceof DataType»
//			    «IF  stf.type.get.toString == "Double" || stf.type.get.toString == "Float" || stf.type.get.toString == "Integer"»    if «stf.name» >= 0 { }
//			        else { errorlist.append("«c.name»: invariant «stf.fullyQualifiedName.lastSegment» failed") }
//			    «ENDIF»
//			    «ENDIF»
//			    «ENDIF»
//		    «ENDFOR»
//		                          
//		    if errorlist.count > 0 {
//		       return true }
//		    
//		    return false
//		  }
//		
//		  func errors() -> String {
//		    var res : String = ""
//		    for (_,x) in errorlist.enumerated()
//		    { res = res + x + ", " }
//		    return res
//		  }
//		}
//		
//		«operation(c)»
//		'''}
//		
//	def String changetype_written (Boolean write) {
//			if (!write)
//			 type_written = true
//		else 
//			 type_written = false
//		return ""	
//		}
//		
//	def String changetype_written2 (Boolean write) {
//			if (!write)
//			 type_written2 = true
//		else 	
//			 type_written2 = false
//		return ""
//		}
//		
//	def String changewritten (Boolean write) {
//			if (!write)
//			 written = true
//			else 
//			 written = false
//		return ""  
//		}
//	
//	
//	def String checkType (String currentClass) {
//		var returnType = ""
//		for (bot: buttonAndOperationTypeList)
//	    { if (bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) != "void" && bot.substring(bot.indexOf('#')+1) == currentClass )
//	      { returnType =  "@Published var result: " 
//	       
//	      if (bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) == "String")
//	        { returnType = returnType + "String = \"\"" 
//	          objType = "String"
//	        }
//	      else if (bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) == "Integer")
//	        { returnType = returnType + "Integer = 0" 
//	          objType = "Integer"	
//	        }
//	      else if (bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) == "Double")
//	        { returnType = returnType + "Double = 0.0" 
//	          objType = "Double"
//	        }
//	      else if (bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) == "Float")
//	        { returnType = returnType + "Float = 0.0" 
//	          objType = "Float"
//	        }
//	      else if (bot.substring(bot.indexOf('@')+1, bot.indexOf('#')) == "Boolean")
//	        { returnType = returnType + "Bool = false" 
//	          objType = "Bool"
//	        }
//	         } 
//	      }
//	      return returnType
//	}
//	
//	def generateEnumerationSwift(Enumeration e) {
//	//enumList.clear
//		'''
//		enum «e.name»«IF e.dataTypes !== null » : «e.dataTypes.get.toString»«ENDIF» {
//		«FOR l : e.literals»  
//		    case «l.generateEnumerationSwift»
//		«addToList(e.name,l.name)»
//		«ENDFOR»}''' }
//		
//	def generateEnumerationSwift (EnumLiteral el)
//		'''«el.name»'''
//	
//	def String addToList(String e, String l)
//		{enumList.add(e+"."+l)
//		 return ""
//		}	
//	
//	def String operation(Class clas) {
//		
//			for (opd : clas.operationDeclarations)
//			{	if ( !statementSwiftList.contains(opd.compileMFSwift() +"") && !opd.name.contains("delete") && !opd.name.contains("Delete") && !opd.name.contains("reset") && !opd.name.contains("Reset") && !opd.name.contains("clear") && !opd.name.contains("Clear") && !opd.name.contains("cancel") && !opd.name.contains("Cancel")  )
//				statementSwiftList.add(opd.compileMFSwift() +"")
//				else if ( (!statementSwiftList.contains(opd.compileMFDelete() +"")) && (opd.name.toFirstUpper.contains("Delete") || opd.name.toFirstUpper.contains("Reset") || opd.name.toFirstUpper.contains("Clear") || opd.name.toFirstUpper.contains("Cancel")) )
//				statementSwiftList.add(opd.compileMFDelete() +"")
//			}
//					   
//		    return "" 	
//	}
//	
//	def String compileMFDelete(OperationDeclaration op) {
//			var x = ""
//			
//			x = "func " +  op.name +  "(_x : " + className + "VO) {
//            _x." + op.name + className +" () } 
//\n \n"
//			return x
//		}
//		
//	def compileMFSwift(OperationDeclaration op) {
//		 var returnType = ""
//		 var result = ""
//		 var value = ""
//		 written = false
//
//		 if (op.retuns !== null)
//		 returnType = op.retuns.get.toString
//		 
//		 if (returnType  == "Double")
//		   { result = ": Double = 0.0" 
//		   	 value = "0.0"
//		   }
//		    else if (returnType == "Integer")
//		   { result = ": Int = 0" 
//		   	 value = "0"
//		   }
//		    else if (returnType == "String" )
//		   { result = ": String = \"\"" 
//		   	 value = ""
//		   }
//		    else if (returnType == "Boolean")
//		   { result = ": Bool = false" 
//		   	 value = "false"
//		   } if (returnType == "Float")
//		   { result = ": Float = 0.0" 
//		   	 value = "0.0"
//		   } 
//		    
//		'''private func «op.name» (_x: «className»VO)«IF op.retuns !== null» -> «op.retuns.get»«ENDIF» {
//
//«FOR st : op.statements»
//«IF st instanceof CreateVariable »«IF !written && textViewPropertyList.contains(st.fullyQualifiedName.lastSegment)»«changewritten(written)»«getVarName(st.fullyQualifiedName.lastSegment)» 	 var «variable» «result»
//                                 
// 	 if _x.is«className»Error()
//          { return «variable» }
//               
//«FOR ca : classAttributesList»
//   «IF ca.substring(0,ca.indexOf('@')) == className» 	 let «ca.substring(ca.indexOf('@')+1,ca.indexOf('$'))»: «ca.substring(ca.indexOf('$')+1)» = _x.get«ca.substring(ca.indexOf('@')+1,ca.indexOf('$'))»()
//«ENDIF»«ENDFOR»
//               
//«ELSEIF variable != st.fullyQualifiedName.lastSegment»
//«st.operationSwift»
//«ENDIF»
//«ELSEIF st instanceof AssignVariable» 
//«««@@@«variable» == «st.name.fullyQualifiedName.lastSegment» && «st.assign.get.toString()» == «value»@@@
//«IF !(variable == st.name.fullyQualifiedName.lastSegment && st.assign.get.toString() == value)»
//«st.operationSwift»
//«ENDIF»
//«ELSEIF st instanceof ReturnStatement » 	 _x.setresult(_x: «variable» )
//«st.operationSwift»
//«ELSE»
//«st.operationSwift»
//«ENDIF»
//«ENDFOR»
//««««IF written»
//«««return result
//««««ENDIF»
//«««		return result
//	  	 }
//«'\n'»
//'''
//	}
//	
//	def String getVarName (String str) {
//	variable = str
//	return ""
//	
//}
//}