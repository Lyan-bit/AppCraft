package org.xtext.example.generator

import com.google.inject.Inject
import java.util.ArrayList
import java.util.List
import org.eclipse.xtext.naming.IQualifiedNameProvider
import org.xtext.example.mobile.Activity
import org.xtext.example.mobile.Class
import org.xtext.example.mobile.DataType
import org.xtext.example.mobile.EnumLiteral
import org.xtext.example.mobile.Enumeration
import org.xtext.example.mobile.Invariant
import org.xtext.example.mobile.OperationDeclaration
import org.xtext.example.mobile.Parameter
import org.xtext.example.mobile.Usecase
import org.xtext.example.mobile.MachineLearning
import org.xtext.example.mobile.ExecuteExpression
import org.xtext.example.mobile.BasicStatements
import org.xtext.example.mobile.ReturnStatement
import org.xtext.example.mobile.Collection
import org.xtext.example.mobile.Precondition

class SwiftClassifier {

	@Inject extension MobileExpressionsInterpreterSwift
	@Inject extension IQualifiedNameProvider
	@Inject extension SwiftClassifierElements
	@Inject extension SwiftClassifierElements2
	@Inject extension ExpressionNumDataSwift
  
	var returnStatement = false

/**
 *    
 * Class (Entity)  
 * 
 */	
		
	def String generateClassSwift(Class classes, List<String> parameterList, String id, List<String> classNameCloud, List<String> classNamePersistent, List<String> featureClassName) {
	var className = classes.name.toFirstUpper  
	'''
	
	import Foundation
	
	class «className» «IF classNameCloud.length > 0»: Decodable«ENDIF» {
		
	  private static var instance : «className»? = nil	
	  
	  init() { 
	  	//init
	  }
	  
	  init(copyFrom: «className») {
	«FOR bean: parameterList»  	self.«bean.substring(0,bean.indexOf('.'))» = «IF bean.substring(0,bean.indexOf('.')) == id»"copy" + «ENDIF»copyFrom.«bean.substring(0,bean.indexOf('.'))»
	«ENDFOR»
	«IF featureClassName.length > 2»
	«IF className == featureClassName.get(0)»  	self.«featureClassName.get(2)» = copyFrom.«featureClassName.get(2)»
	«ENDIF»
	«ENDIF»
	  }
	  
	  func copy() -> «className»
	  { let res : «className» = «className»(copyFrom: self)
	  	add«className»(instance: res)
	  	return res
	  }
	  
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»
	  static func defaultInstance«className»() -> «className»
	      { if (instance == nil)
	      { instance = create«className»() }
	      return instance!
	  }
	  
	  deinit
	  { kill«className»(obj: self) }	
	  
	«ENDIF»
	
	«FOR par : parameterList»  var «par.substring(0,par.indexOf('.'))»: «IF par.substring(par.indexOf('.')+1) == 'Bitmap' ||  par.substring(par.indexOf('.')+1) == 'Date'»String = ""«ELSEIF getValueofDataType(par.substring(par.indexOf('.')+1)) == 'nil' »String = ""«ELSE»«par.substring(par.indexOf('.')+1)» = «getValueofDataType(par.substring(par.indexOf('.')+1))»«ENDIF» «IF par.substring(0,par.indexOf('.')) == id» /* primary key */«ENDIF»
	«ENDFOR»
	«IF featureClassName.length > 2»
	«IF className == featureClassName.get(0)»    var «featureClassName.get(2).toFirstLower» : «featureClassName.get(1).toFirstUpper» = «featureClassName.get(1).toFirstUpper».defaultInstance«featureClassName.get(1).toFirstUpper»()
	«ELSEIF className == featureClassName.get(1)»    var «featureClassName.get(0).toFirstLower»s : Set<«featureClassName.get(0).toFirstUpper»> = []
	«ENDIF»
	«ENDIF»
	
	  static var «className.toFirstLower»Index : Dictionary<String,«className»> = [String:«className»]()
	
	  static func getByPK«className»(index : String) -> «className»?
	  { return «className.toFirstLower»Index[index] }

	«FOR body: classes.classBodyElement»«IF body instanceof OperationDeclaration»  «body.generateClassBody2»
	«ENDIF»«ENDFOR»
	
	}
	
	  var «className.toFirstLower»AllInstances : [«className»] = [«className»]()
	
	  func create«className»() -> «className»
		{ let result : «className» = «className»()
		  «className.toFirstLower»AllInstances.append(result)
		  return result }
	  
	  func add«className»(instance : «className»)
		{ «className.toFirstLower»AllInstances.append(instance) }
	
	  func kill«className»(obj: «className»)
		{ «className.toFirstLower»AllInstances = «className.toFirstLower»AllInstances.filter{ $0 !== obj } }
	
	  func createByPK«className»(key : String) -> «className»
		{ var result : «className»? = «className».getByPK«className»(index: key)
		  if result != nil { 
		  	return result!
		  }
		  result = «className»()
		  «className.toFirstLower»AllInstances.append(result!)
		  «className».«className.toFirstLower»Index[key] = result!
		  result!.«id» = key
		  return result! }
	
	  func kill«className»(key : String)
		{ «className».«className.toFirstLower»Index[key] = nil
		  «className.toFirstLower»AllInstances.removeAll(where: { $0.«id» == key })
		}
		
		extension «className» : Hashable, Identifiable
		{ 
		  static func == (lhs: «className», rhs: «className») -> Bool
		  { «FOR bean: parameterList SEPARATOR ' &&'»      lhs.«bean.substring(0,bean.indexOf('.'))» == rhs.«bean.substring(0,bean.indexOf('.'))»
		  	«ENDFOR»
		  }
		
		  func hash(into hasher: inout Hasher) {
	«FOR bean: parameterList»    	hasher.combine(«bean.substring(0,bean.indexOf('.'))»)
	«ENDFOR»
		  }
		}
		

	'''	
	}
	
/**
 *    
 * Bean Class (Entity)
 * 
 */	
	
	def String generateBeanClassSwift(Class c, List<String> parameterList) {
	var className = c.name.toFirstUpper
	'''
	
	import Foundation
	
	class «className»Bean {
		
	  var errorList : [String] = [String]()
	
	  init() {
	  	 //init
	  }
	
	  func resetData() { 
	  	errorList = [String]()
	  }
	
	  func isCreate«className»Error(«FOR bean: parameterList SEPARATOR ', '»«bean.substring(0,bean.indexOf('.'))»: «IF bean.substring(bean.indexOf('.')+1) == 'Date' || bean.substring(bean.indexOf('.')+1) == 'Bitmap' || getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »String«ELSE»«bean.substring(bean.indexOf('.')+1)»«ENDIF»«ENDFOR») -> Bool { 
	  	resetData() 
	«FOR bean: parameterList»«IF bean.substring(bean.indexOf('.')+1) == 'Date' || bean.substring(bean.indexOf('.')+1) == 'Bitmap' || bean.substring(bean.indexOf('.')+1) == 'String' || getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »  	if «bean.substring(0,bean.indexOf('.'))» == "" {
	  		errorList.append("«bean.substring(0,bean.indexOf('.'))» cannot be empty")
	  	}
	«ELSE»  	if «bean.substring(0,bean.indexOf('.'))» != 0 {
		  		errorList.append("«bean.substring(0,bean.indexOf('.'))» cannot be zero")
		  	}
	«ENDIF»«ENDFOR»
	«FOR body : c.classBodyElement»«IF body instanceof Invariant»  	«body.generateClassElements»«ENDIF»
	«ENDFOR»
	
	    return errorList.count > 0
	  }
	
	  func isEdit«className»Error() -> Bool
	    { return false }
	          
	  func isList«className»Error() -> Bool {
	    resetData() 
	    return false
	  }
	  
	   func isDelete«className»error() -> Bool
	     { return false }
	
	  func errors() -> String {
	    var res : String = ""
	    for (_,x) in errorList.enumerated()
	    { res = res + x + ", " }
	    return res
	  }
	
	}
	'''	
	}

/**
 *    
 * VO Class (Entity)
 * 
 */
	
	def String generateVOClassSwift(Class c, List<String> parameterList) {
	var className = c.name.toFirstUpper
	'''
	
	import Foundation
	
	class «className»VO : Identifiable, Decodable, Encodable {
	
	«FOR bean: parameterList»  var «bean.substring(0,bean.indexOf('.'))»: «IF bean.substring(bean.indexOf('.')+1) == 'Date' || bean.substring(bean.indexOf('.')+1) == 'Bitmap'»String = "" «ELSEIF getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »String = ""«ELSE»«bean.substring(bean.indexOf('.')+1)» = «getValueofDataType(bean.substring(bean.indexOf('.')+1))»«ENDIF»
	«ENDFOR»
	
	  static var defaultInstance : «className»VO? = nil
	  var errorList : [String] = [String]()
	
	  init() {
	  	//init
	  }
	
	  static func default«className»VO() -> «className»VO
	  { if defaultInstance == nil
	    { defaultInstance = «className»VO() }
	    return defaultInstance!
	  }
	
	  init(«FOR bean: parameterList SEPARATOR ', '»«bean.substring(0,bean.indexOf('.'))»x: «IF bean.substring(bean.indexOf('.')+1) == 'Date' || bean.substring(bean.indexOf('.')+1) == 'Bitmap'»String«ELSEIF getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »String«ELSE»«bean.substring(bean.indexOf('.')+1)»«ENDIF»«ENDFOR»)  {
	«FOR bean: parameterList»    «bean.substring(0,bean.indexOf('.'))» = «bean.substring(0,bean.indexOf('.'))»x
	«ENDFOR»
	  }
	
	  init(x : «className»)  {
	«FOR bean: parameterList»    «bean.substring(0,bean.indexOf('.'))» = x.«bean.substring(0,bean.indexOf('.'))»
	«ENDFOR»
	  }
	
	  func toString() -> String
	  { return "«FOR bean: parameterList SEPARATOR ','» «bean.substring(0,bean.indexOf('.'))»= \(«bean.substring(0,bean.indexOf('.'))»)«ENDFOR» "
	  }
	
	«FOR bean: parameterList»  func get«bean.substring(0,bean.indexOf('.')).toFirstUpper»() -> «IF bean.substring(bean.indexOf('.')+1) == 'Date' || bean.substring(bean.indexOf('.')+1) == 'Bitmap'»String«ELSEIF getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »String«ELSE»«bean.substring(bean.indexOf('.')+1)»«ENDIF»
		  { return «bean.substring(0,bean.indexOf('.'))» }
		
	  func set«bean.substring(0,bean.indexOf('.')).toFirstUpper»(x : «IF bean.substring(bean.indexOf('.')+1) == 'Date' || bean.substring(bean.indexOf('.')+1) == 'Bitmap'»String«ELSEIF getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »String«ELSE»«bean.substring(bean.indexOf('.')+1)»«ENDIF»)
		  { «bean.substring(0,bean.indexOf('.'))» = x }
		  
	«ENDFOR»

	}
	'''	
	}
	
/**
 *    
 * Usecase VO Class
 * 
 */
	
	def String generateVOClassSwift(Usecase usecase, List<String> usecaseParameterList, List<String> idList) {
	var useCaseName = usecase.name.toFirstUpper
	'''

	import Foundation
	
	class «useCaseName»VO {
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»  var «element.name»«IF element.type.ref instanceof Enumeration»: String = "" «ELSEIF element.type instanceof DataType»: «element.type.get» = «getValueofDataType(element.type.get.toString)»«ENDIF»
	«ENDIF»«ENDFOR»
	«FOR par: usecase.params»  var «par.name» : String = ""
	«ENDFOR»
	
	  static var defaultInstance : «useCaseName»VO? = nil
	  var errorList : [String] = [String]()
	
	  var result : «usecase.type.get» = «usecase.type.get.toString.getValueofDataType»
	
	  init() {
	  	//init
	  }
	  
	  static func default«useCaseName»VO() -> «useCaseName»VO
	  { if defaultInstance == nil
	    { defaultInstance = «useCaseName»VO() }
	    return defaultInstance!
	  }
	
	  init(«FOR u: usecaseParameterList SEPARATOR ', '»«u.substring(0,u.indexOf('.'))»x: «IF u.substring(u.indexOf('.')+1, u.indexOf('@')) == 'Double' || u.substring(u.indexOf('.')+1, u.indexOf('@')) == 'Float' || u.substring(u.indexOf('.')+1, u.indexOf('@')) == 'Int'»«u.substring(u.indexOf('.')+1, u.indexOf('@'))»«ELSE»String«ENDIF»«ENDFOR»)  {
	«FOR u: usecaseParameterList»  «u.substring(0,u.indexOf('.'))» = «u.substring(0,u.indexOf('.'))»x
	«ENDFOR»
	  }
	
	  func toString() -> String
	  	{ return "" + «FOR u: usecaseParameterList SEPARATOR ' + '»"«u.substring(0,u.indexOf('.'))» = " + «IF u.substring(u.indexOf('.')+1, u.indexOf('@')) == 'Double' || u.substring(u.indexOf('.')+1, u.indexOf('@')) == 'Float' || u.substring(u.indexOf('.')+1, u.indexOf('@')) == 'Int'»String(«u.substring(0,u.indexOf('.'))»)«ELSE»«u.substring(0,u.indexOf('.'))»«ENDIF»«ENDFOR» }
	
	«FOR par: usecase.params»«IF par.type.ref instanceof Class»  func get«par.name.toFirstUpper»() -> «IF par.type instanceof Collection»[String:«par.type.ref.fullyQualifiedName.lastSegment»]«ELSE»«par.type.ref.fullyQualifiedName.lastSegment»«ENDIF»
	  	{ return «IF par.type instanceof Collection»«par.type.ref.fullyQualifiedName.lastSegment».«par.type.ref.fullyQualifiedName.lastSegment.toFirstLower»Index«ELSE»«par.type.ref.fullyQualifiedName.lastSegment».«par.type.ref.fullyQualifiedName.lastSegment.toFirstLower»Index[«par.name»]!«ENDIF» }
	  	
	  func set«par.fullyQualifiedName.lastSegment.toFirstUpper»(x : «par.type.ref.fullyQualifiedName.lastSegment»)
	  	{ «par.name» = x.«getID(par.type.ref.fullyQualifiedName.lastSegment, idList)» }
				  
	«ELSEIF par.type instanceof DataType»  func get«par.name.toFirstUpper»() -> «IF par.type.get.toString == 'Bitmap' || par.type.get.toString == 'Date'»String«ELSE»«par.type.get»«ENDIF»
	  	{ return «par.name» }
		
	  func set«par.name.toFirstUpper»(x : «IF par.type.get.toString == 'Bitmap' || par.type.get.toString == 'Date'»String«ELSE»«par.type.get»«ENDIF»)
		{ «par.name» = x }
		  
	«ELSEIF par.type.ref instanceof Enumeration »  func get«par.name.toFirstUpper»() -> String
	  	{ return «par.name» }
		
	  func set«par.name.toFirstUpper»(x : String)
		{ «par.name» = x }
		  
	«ENDIF»
	«ENDFOR»
	«FOR par: usecase.usecaseBodyElement»«IF par instanceof Parameter»«IF par.type.ref instanceof Class»  func get«par.name.toFirstUpper»() -> «IF par.type instanceof Collection»[String:«par.type.ref.fullyQualifiedName.lastSegment»]«ELSE»«par.type.ref.fullyQualifiedName.lastSegment»«ENDIF»
	  	{ return «IF par.type instanceof Collection»«par.type.ref.fullyQualifiedName.lastSegment».«par.type.ref.fullyQualifiedName.lastSegment.toFirstLower»Index«ELSE»«par.type.ref.fullyQualifiedName.lastSegment».«par.type.ref.fullyQualifiedName.lastSegment.toFirstLower»Index[«par.name»]!«ENDIF» }
				
	  func set«par.fullyQualifiedName.lastSegment.toFirstUpper»(x : «par.type.ref.fullyQualifiedName.lastSegment»)
	  	{ «par.name» = x.«getID(par.type.ref.fullyQualifiedName.lastSegment, idList)» }
				  
	«ELSEIF  par.type instanceof DataType»  func get«par.name.toFirstUpper»() -> «IF par.type.get.toString == 'Bitmap' || par.type.get.toString == 'Date'»String«ELSE»«par.type.get»«ENDIF»
	  	{ return «par.name» }
		
	  func set«par.name.toFirstUpper»(x : «IF par.type.get.toString == 'Bitmap' || par.type.get.toString == 'Date'»String«ELSE»«par.type.get»«ENDIF»)
		{ «par.name» = x }
		  
	«ELSEIF par.type.ref instanceof Enumeration »  func get«par.name.toFirstUpper»() -> String
	  	{ return «par.name» }
		
	  func set«par.name.toFirstUpper»(x : String)
		{ «par.name» = x }
		  
	«ENDIF»«ENDIF»
	«ENDFOR»
	  func setResult (x: «usecase.type.get») {
	    result = x }
	          
	  func resetData()
	  	{ errorList = [String]() }
	
	  func is«useCaseName»Error() -> Bool
	  	{ resetData()
	  
	«FOR par: usecase.params»«IF par.type.ref instanceof Class» if «par.type.ref.fullyQualifiedName.lastSegment».«par.type.ref.fullyQualifiedName.lastSegment.toFirstLower»Index[«par.name»] == nil
		{ errorList.append("Invalid «par.name» «getID(par.type.ref.fullyQualifiedName.lastSegment, idList)»: " + «par.name») }
	«ENDIF»«ENDFOR»
	
	«FOR pre: usecase.usecaseBodyElement»«IF pre instanceof Precondition»	if «pre.expression.get» { 
		//check
	}
		else { errorList.append("«useCaseName»: «pre.expression.get»") }
	«ENDIF»
	«ENDFOR»
	
	    if errorList.count > 0
	    { return true }
	    
	    return false
	  }
	
	  func errors() -> String
	  { var res : String = ""
	    for (_,x) in errorList.enumerated()
	    { res = res + x + ", " }
	    return res
	  }
	
	}
	
	'''	
	}
	
/**
 *    
 * ModelFacade Class 
 * 
 */
			
	//generate ModelFacade class for swift
	def generateModelFacadeClassSwift(List<Usecase> useCaseList, List<String> classNameList, List<String> classNameCloud, List<String> classNamePersistent,List<String> allClassParameterList, List <String> idList, List <String> featureClassName, List<String> derivedList, String mlTask, String classPreference, List<String> sensorList) {
	returnStatement = false
	var getReturn = ""
	'''
		                  
	import Foundation
	import SwiftUI
	«IF sensorList.length > 0»import CoreMotion«ENDIF»
	
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»
	/* This code requires OclFile.swift */
	
	func initialiseOclFile()
	{ 
«««	  //let systemIn = 
	  createByPKOclFile(key: "System.in")
«««	  //let systemOut = 
	  createByPKOclFile(key: "System.out")
«««	  //let systemErr = 
	  createByPKOclFile(key: "System.err")
	}
	
	/* This metatype code requires OclType.swift */
	
	func initialiseOclType()
	{ let intOclType = createByPKOclType(key: "int")
	  intOclType.actualMetatype = Int.self
	  let doubleOclType = createByPKOclType(key: "double")
	  doubleOclType.actualMetatype = Double.self
	  let longOclType = createByPKOclType(key: "long")
	  longOclType.actualMetatype = Int64.self
	  let stringOclType = createByPKOclType(key: "String")
	  stringOclType.actualMetatype = String.self
	  let sequenceOclType = createByPKOclType(key: "Sequence")
	  sequenceOclType.actualMetatype = type(of: [])
	  let anyset : Set<AnyHashable> = Set<AnyHashable>()
	  let setOclType = createByPKOclType(key: "Set")
	  setOclType.actualMetatype = type(of: anyset)
	  let mapOclType = createByPKOclType(key: "Map")
	  mapOclType.actualMetatype = type(of: [:])
	  let voidOclType = createByPKOclType(key: "void")
	  voidOclType.actualMetatype = Void.self
		
	«FOR name: classNameList»  let «name.toFirstLower»OclType = createByPKOclType(key: "«name»")
	  «name.toFirstLower»OclType.actualMetatype = «name».self
	
	«FOR bean:allClassParameterList»
	«IF bean.substring(bean.indexOf('&')+1) == name»  let «name.toFirstLower»«bean.substring(0,bean.indexOf('.')).toFirstUpper» = createOclAttribute()
	  	  «name.toFirstLower»«bean.substring(0,bean.indexOf('.')).toFirstUpper».name = "«bean.substring(0,bean.indexOf('.'))»"
	  	  «name.toFirstLower»«bean.substring(0,bean.indexOf('.')).toFirstUpper».type = «IF bean.substring(bean.indexOf('.')+1, bean.indexOf('&')) == 'Float'»double«ELSEIF bean.substring(bean.indexOf('.')+1, bean.indexOf('&')) == 'Bitmap' || bean.substring(bean.indexOf('.')+1, bean.indexOf('&')) == 'Date' || getValueofDataType(bean.substring(bean.indexOf('.')+1)) == 'nil' »string«ELSE»«bean.substring(bean.indexOf('.')+1, bean.indexOf('&')).toFirstLower»«ENDIF»OclType
	  	  «name.toFirstLower»OclType.attributes.append(«bean.substring(bean.indexOf('&')+1).toFirstLower»«bean.substring(0,bean.indexOf('.')).toFirstUpper»)
	 «ENDIF»
	 «ENDFOR»
	«ENDFOR»
	}
	
	func instanceFromJSON(typeName: String, json: String) -> AnyObject?
		{ let jdata = json.data(using: .utf8)!
		  let decoder = JSONDecoder()
		  if typeName == "String"
		  { let x = try? decoder.decode(String.self, from: jdata)
		      return x as AnyObject
		  }
	«IF classNameCloud.length > 0»
	«FOR name: classNameList»
		  if typeName == "«name»"
		    { let x = try? decoder.decode(«name».self, from: jdata) 
		    return x
		  }
	«ENDFOR»
	«ENDIF»
	  return nil
		}
	«ENDIF»
	
	class ModelFacade : ObservableObject {
			                      
		static var instance : ModelFacade? = nil
	«IF classNameCloud.length > 0»	var cdb : FirebaseDB = FirebaseDB.getInstance()
	«ENDIF»
	«IF mlTask != "" && mlTask != "createProfile"»	private var modelParser : ModelParser? = ModelParser(modelFileInfo: ModelFile.modelInfo)
	«ENDIF»
	«IF (classNamePersistent.length == 1 && classPreference != classNamePersistent.get(0)) || classNamePersistent.length > 1 »	var db : DB?
			
		// path of document directory for SQLite database (absolute path of db)
		let dbpath: String = NSSearchPathForDirectoriesInDomains(.documentDirectory, .userDomainMask, true).first ?? ""
	«ENDIF»
	«IF classNamePersistent.length > 0 || classNameCloud.length > 0»	var fileSystem : FileAccessor = FileAccessor()
	«ENDIF»
	«IF mlTask.contains('accelerometer') »	@Published var resultAccelerometer : String = ""	

	«ENDIF»
	«FOR sensor: sensorList»

	«IF sensor.toLowerCase == 'step_counter'»	private let pedometer = CMPedometer()
		@Published var resultStepCounter : String = ""
	«ELSEIF sensor.toLowerCase == 'accelerometer'»	let motionManager = CMMotionManager()
		let queue = OperationQueue()
		@Published var x«sensor.toLowerCase.toFirstUpper»: Double = 0.0
		@Published var y«sensor.toLowerCase.toFirstUpper»: Double = 0.0
		@Published var z«sensor.toLowerCase.toFirstUpper»: Double = 0.0
	«ENDIF»
	«ENDFOR»
	
		static func getInstance() -> ModelFacade { 
			if instance == nil
		     { instance = ModelFacade() 
		       «IF classNameCloud.length > 0 || classNamePersistent.length > 0»initialiseOclFile()
		       initialiseOclType()«ENDIF» }
		    return instance! }
		                          
		init() { 
			// init
	«IF (classNamePersistent.length == 1 && classPreference != classNamePersistent.get(0)) || classNamePersistent.length > 1 »		db = DB.obtainDatabase(path: "\(dbpath)/myDatabase.sqlite3")
	«FOR className: classNamePersistent»«IF className == classPreference»		current«className» = get«className»()
			load«className»()
	«ELSE»		load«className»()
	«ENDIF»
	«ENDFOR»
	«ENDIF»
		}
		      
	«FOR name: classNameList»«IF name == classPreference»	@Published private var preference = ModelPreferencesManager()«ENDIF»
		@Published var current«name» : «name»VO? = «name»VO.default«name»VO()
		@Published var current«name»s : [«name»VO] = [«name»VO]()
	«ENDFOR»
	
	«FOR u: useCaseList»«IF (getTask(u).contains('createProfile'))&& classPreference.contains(getEntity(u))»    func create«classPreference»(x : «classPreference»VO) {
	        let res : «classPreference» = createByPK«classPreference»(key: x.«getID(classPreference, idList)»)
	«FOR par: allClassParameterList»«IF classPreference == par.substring(par.indexOf('&')+1)»        res.«par.substring(0,par.indexOf('.'))» = x.«par.substring(0,par.indexOf('.'))»«ENDIF»
	«ENDFOR»

	        current«classPreference» = x
		    current«getEntity(u)»s = [«getEntity(u)»VO] ()
		    current«getEntity(u)»s.append(x)
		    
	        preference.«classPreference.toLowerCase» = x
	    }
	    
	    func get«classPreference» () -> «classPreference»VO? {
	    	current«classPreference» = preference.«classPreference.toLowerCase»
	    	if (current«classPreference» != nil) {
		    current«classPreference»s = [«classPreference»VO] ()
		    current«classPreference»s.append(current«classPreference»!)
		    }
	        return current«classPreference»
	    }
	    
		func cancelCreate«classPreference»() {
			//cancel function
		}
		
	«ELSEIF (getTask(u).contains('create')) && classNamePersistent.contains(getEntity(u))»	func create«getEntity(u)»(x : «getEntity(u)»VO) {
			let res : «getEntity(u)» = createByPK«getEntity(u)»(key: x.«getID(getEntity(u),idList)»)
		«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == getEntity(u)»		res.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = x.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»
		«ENDIF»«ENDFOR»
		    current«getEntity(u)» = x

		    do { try db?.«u.name.toFirstLower»(«getEntity(u).toFirstLower»vo: x) }
		    catch { print("Error creating «getEntity(u)»") }
		}
		
		func cancelCreate«getEntity(u)»() {
			//cancel function
		}
	
	«ELSEIF (getTask(u).contains('delete')) && classNamePersistent.contains(getEntity(u))»	func delete«getEntity(u)»(id : «getIDType(getID(getEntity(u), idList), idList)») {
			 if db != nil
		      { db!.«u.name.toFirstLower»(val: id) }
		     	current«getEntity(u)» = nil
		}
			
		func cancelDelete«getEntity(u)»() {
			//cancel function
		}
		
	«ELSEIF (getTask(u).contains('list')) && classNamePersistent.contains(getEntity(u))»
	«ELSEIF (getTask(u).contains('edit')) && classNamePersistent.contains(getEntity(u))»	func cancelEdit«getEntity(u)»() {
		//cancel function
	}
	
	«ELSEIF (getTask(u).contains('CRUD')) && classNamePersistent.contains(getEntity(u))»	func create«getEntity(u)»(x : «getEntity(u)»VO) {
			  let res : «getEntity(u)» = createByPK«getEntity(u)»(key: x.«getID(getEntity(u),idList)»)
			«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == getEntity(u)»		res.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = x.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»
			«ENDIF»«ENDFOR»
			  current«getEntity(u)» = x
			  do { try db?.create«getEntity(u)»(«getEntity(u).toFirstLower»vo: x) }
			  catch { print("Error creating «getEntity(u)»") }
		}
			
		func cancelCreate«getEntity(u)»() {
			//cancel function
		}
		
		func delete«getEntity(u)»(id : «getIDType(getID(getEntity(u), idList), idList)») {
			  if db != nil
		      { db!.delete«getEntity(u)»(val: id) }
		     	current«getEntity(u)» = nil
		}
			
		func cancelDelete«getEntity(u)»() {
			//cancel function
		}
				
		func cancelEdit«getEntity(u)»() {
			//cancel function
		}
	
	«ELSEIF (getTask(u).contains('searchBy')) && classNamePersistent.contains(getEntity(u))»	func cancel«u.name.toFirstUpper»() {
		//cancel function
	}
	
	«ELSEIF (getTask(u).contains('add') || getTask(u).contains('remove') ) && !featureClassName.isEmpty && classNamePersistent.contains(featureClassName.get(0))»  func «u.name»(x: «getIDType(getID(featureClassName.get(1), idList), idList)», y: «getIDType(getID(featureClassName.get(0), idList), idList)») {
			  if db != nil
		      { db!.«u.fullyQualifiedName.lastSegment»(«IF u.fullyQualifiedName.lastSegment.contains("add")»«getID(featureClassName.get(1), idList)» : x, «ENDIF»«getID(featureClassName.get(0), idList)» : y) }
		    	let «featureClassName.get(1).toFirstLower»obj : «featureClassName.get(1)»? = «featureClassName.get(1)».getByPK«featureClassName.get(1)»(index : x)
		    	let «featureClassName.get(0).toFirstLower»obj : «featureClassName.get(0)»? = «featureClassName.get(0)».getByPK«featureClassName.get(0)»(index : y)
		      if «featureClassName.get(1).toFirstLower»obj != nil
		      { current«featureClassName.get(1)» = «featureClassName.get(1)»VO(x : «featureClassName.get(1).toFirstLower»obj!) 
		      	current«featureClassName.get(0)» = «featureClassName.get(0)»VO(x : «featureClassName.get(0).toFirstLower»obj!) 
		      }
		}
		  
		func cancel«u.name.toFirstUpper»() {
			//cancel function
		}
	
	«ELSEIF (getTask(u).contains('create')) && classNameCloud.contains(getEntity(u))»	func create«getEntity(u)»(x : «getEntity(u)»VO) {
			   if let obj = get«getEntity(u)»ByPK(val: x.«getID(getEntity(u),idList)»)
			   { cdb.persist«getEntity(u)»(x: obj) }
			   else {
			   let item : «getEntity(u)» = createByPK«getEntity(u)»(key: x.«getID(getEntity(u),idList)»)
	«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == getEntity(u)»«IF bean.substring(0,bean.indexOf('.')) != checkID(idList, getEntity(u))»		 item.«bean.substring(0,bean.indexOf('.'))» = x.get«bean.substring(0,bean.indexOf('.')).toFirstUpper»()«ENDIF»«ENDIF»
	«ENDFOR»
			   cdb.persist«getEntity(u)»(x: item)
			   }
		     current«getEntity(u)» = x
		}
	
		func cancelCreate«getEntity(u)»() {
			//cancel function
		}
	
	«ELSEIF (getTask(u).contains('delete')) && classNameCloud.contains(getEntity(u))»	func delete«getEntity(u)»(id : String) {
		  	  if let obj = get«getEntity(u)»ByPK(val: id)
		      { cdb.delete«getEntity(u)»(x: obj) }
		}
			
		func cancelDelete«getEntity(u)»() {
			
		}
	
	«ELSEIF (getTask(u).contains('list')) && classNameCloud.contains(getEntity(u))»
	«ELSEIF (getTask(u).contains('edit')) && classNameCloud.contains(getEntity(u))»		func cancelEdit«getEntity(u)»() {
		//cancel function
	}
	
	«ELSEIF (getTask(u).contains('CRUD')) && classNameCloud.contains(getEntity(u))»		func create«getEntity(u)»(x : «getEntity(u)»VO) {
			    if let obj = get«getEntity(u)»ByPK(val: x.«getID(getEntity(u),idList)»)
				{ cdb.persist«getEntity(u)»(x: obj) }
				else {
				let item : «getEntity(u)» = createByPK«getEntity(u)»(key: x.«getID(getEntity(u),idList)»)
	«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == getEntity(u)»«IF bean.substring(0,bean.indexOf('.')) != checkID(idList, getEntity(u))»		      item.«bean.substring(0,bean.indexOf('.'))» = x.get«bean.substring(0,bean.indexOf('.')).toFirstUpper»()«ENDIF»«ENDIF»
	«ENDFOR»
				cdb.persist«getEntity(u)»(x: item)
				}
				current«getEntity(u)» = x
		}
				
		func cancelCreate«getEntity(u)»() {
			//cancel function
		}
		
		func delete«getEntity(u)»(id : String) {
			if let obj = get«getEntity(u)»ByPK(val: id)
			{ cdb.delete«getEntity(u)»(x: obj) }
		}
			
		func cancelDelete«getEntity(u)»() {
			//cancel function
		}
		
		func cancelEdit«getEntity(u)»() {
			//cancel function
		}
	
	«ELSEIF (getTask(u).contains('searchBy')) && classNameCloud.contains(getEntity(u))»		func cancel«u.name.toFirstUpper»() {
		//cancel function
	}
	
	«ELSEIF ( getTask(u).contains('add')) && !featureClassName.isEmpty && classNameCloud.contains(featureClassName.get(0))»  func «u.name.toFirstLower»(x: «getIDType(getID(featureClassName.get(1), idList), idList)», y: «getIDType(getID(featureClassName.get(0), idList), idList)») {
			if let obj = get«featureClassName.get(0)»ByPK(val: y) {
			obj.«getID(featureClassName.get(1), idList)» = x
			cdb.persist«featureClassName.get(0)»(x: obj)
			}
	«IF classNameCloud.contains(featureClassName.get(1))»		if let obj2 = get«featureClassName.get(1)»ByPK(val: x) {
				cdb.persist«featureClassName.get(1)»(x: obj2)
			}
	«ENDIF»
		}
		
		func cancel«u.name.toFirstUpper»() {
			//cancel function
		}
		
	«ELSEIF (getTask(u).contains('remove')) && !featureClassName.isEmpty && classNameCloud.contains(featureClassName.get(0))»  func «u.name.toFirstLower»(x: «getIDType(getID(featureClassName.get(1), idList), idList)», y: «getIDType(getID(featureClassName.get(0), idList), idList)») {
			if let obj = get«featureClassName.get(0)»ByPK(val: y) {
			obj.«getID(featureClassName.get(1), idList)» = "NULL"
			cdb.persist«featureClassName.get(0)»(x: obj)
			}
	«IF classNameCloud.contains(featureClassName.get(1))»		if let obj2 = get«featureClassName.get(1)»ByPK(val: x) {
			cdb.persist«featureClassName.get(1)»(x: obj2)
			}
	«ENDIF»
		}
			
		func cancel«u.name.toFirstUpper»() {
			//cancel function
		}

	«ELSEIF getTask(u).contains('classify')»
	«FOR item: u.usecaseBodyElement»
	«IF item instanceof MachineLearning»
		«IF item.type.toString == 'image'»    func «u.fullyQualifiedName.lastSegment»(x : «getIDType(getID(getEntity(u),idList),idList)») -> String {
		        guard let obj = get«getEntity(u)»ByPK(val: x)
		        else {
		            return "Please selsect valid «getID(getEntity(u),idList)»"
		        }
		        
				let dataDecoded = Data(base64Encoded: obj.«FOR element: allClassParameterList»«IF element.substring(element.indexOf('&')+1) == getEntity(u)»«IF element.substring(element.indexOf('.')+1,element.indexOf('&')) == 'Bitmap'»«element.substring(0,element.indexOf('.'))»«ENDIF»«ENDIF»«ENDFOR», options: .ignoreUnknownCharacters)
				let decodedimage:UIImage = UIImage(data: dataDecoded! as Data)!
		        		
		    	guard let pixelBuffer = decodedimage.pixelBuffer() else {
		        	return "Error"
		    	}
		    
		        // Hands over the pixel buffer to ModelDatahandler to perform inference
		        let inferencesResults = modelParser?.runModel(onFrame: pixelBuffer)
		        
		        // Formats inferences and resturns the results
		        guard let firstInference = inferencesResults else {
		          return "Error"
		        }
		        
		        obj.«getDerived(getEntity(u), derivedList)» = firstInference[0].label
		        persist«getEntity(u)»(x: obj)
		        
		        return firstInference[0].label
		        
		    }
		    
		«ELSEIF item.type.toString == 'numData'»
		«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»    func «u.fullyQualifiedName.lastSegment»(x : «getIDType(getID(getEntity(u),idList),idList)») -> String {
		        guard let «FOR par: u.params»«IF par.type.ref instanceof Class»«par.name»«ENDIF»«ENDFOR» = get«getEntity(u)»ByPK(val: x)
		        else {
		            return "Please selsect valid «getID(getEntity(u),idList)»"
		        }
		        
		        guard let result = self.modelParser?.runModel(
		«FOR i: 0..element.inputs.length-1 SEPARATOR ','»          input«i»: Float(«element.inputs.get(i).bring»)
		«ENDFOR»
		        ) else{
		            return "Error"
		        }
		        
		        «FOR par: u.params»«IF par.type.ref instanceof Class»«par.name»«ENDIF»«ENDFOR».«getDerived(getEntity(u), derivedList)» = result
		        persist«getEntity(u)»(x: «FOR par: u.params»«IF par.type.ref instanceof Class»«par.name»«ENDIF»«ENDFOR»)
		        
		        return result
			}
			
			«ENDIF»«ENDFOR»
		«ELSEIF item.type.toString == 'sensorData'»«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»    func «u.fullyQualifiedName.lastSegment»(obj : [[Float]]) -> String? {
				guard let result = self.modelParser?.runModel(input: obj)
				else { return "Classification Error" }
				return result
			}
			
			func getAccelerometer«u.fullyQualifiedName.lastSegment» () {
		        var accelerometerArray: [[Float]] = [[Float]]()
		        motionManager.startAccelerometerUpdates(to: queue) {
		            (data: CMAccelerometerData?, error: Error?) in
		            guard let data = data else {
		            print("Error: \(error!)")
		            return
		        } 
		            let trackMotion: CMAcceleration = data.acceleration
		            self.motionManager.accelerometerUpdateInterval = 0.2
		            DispatchQueue.main.async { [self] in
		                self.xAccelerometer = trackMotion.x
		                self.yAccelerometer = trackMotion.y
		                self.zAccelerometer = trackMotion.z
		                
		                let xyzArray : [Float] = [Float] ([Float(trackMotion.x)/4000, Float(trackMotion.y)/4000, Float(trackMotion.z)/4000])
		                
		                accelerometerArray.append(xyzArray)
		                
		                if accelerometerArray.count == «item.size1» {
		                    resultAccelerometer = «u.fullyQualifiedName.lastSegment»(obj: accelerometerArray) ?? ""
		                    accelerometerArray.removeAll()
		                }		
		            }		
		        }
		    }
	«ENDIF»«ENDFOR»
		«ENDIF»
		«ENDIF»
		«ENDFOR»
		func cancel«u.fullyQualifiedName.lastSegment.toFirstUpper»() {
			//cancel function
		}
		    
	«ELSEIF getTask(u).contains('accelerometer')»    func getAccelerometer () {
	        var accelerometerArray: [[Float]] = [[Float]]()
	        motionManager.startAccelerometerUpdates(to: queue) {
	            (data: CMAccelerometerData?, error: Error?) in
	            guard let data = data else {
	            print("Error: \(error!)")
	            return
	        } 
	            let trackMotion: CMAcceleration = data.acceleration
	            self.motionManager.accelerometerUpdateInterval = 0.2
	            DispatchQueue.main.async { [self] in
	                self.xAccelerometer = trackMotion.x
	                self.yAccelerometer = trackMotion.y
	                self.zAccelerometer = trackMotion.z	
	            }
	        }
	    }
	«ELSEIF getTask(u).contains('step_counter')»    func getStepCounter () {
			print("getSteps1")
	        if CMPedometer.isStepCountingAvailable() {
	        	print("getSteps2")
	            pedometer.startUpdates(from: Date()) { pedometerData, error in
	            	print("getSteps3")
	                guard let pedometerData = pedometerData, error == nil else { return }
	                print("getSteps4")
	                DispatchQueue.main.async {
	                	print(pedometerData.numberOfSteps.intValue)
	                    self.resultStepCounter = String(pedometerData.numberOfSteps.intValue)
	                }
	            }
	        }
	    }
	«ELSE»		func «u.name.toFirstLower» (x: «u.fullyQualifiedName.lastSegment.toFirstUpper»VO«FOR par: u.params»«IF !(par.type.ref instanceof Class) && !(par.type instanceof Collection)», «par.name»: «par.type.get»«ENDIF»«ENDFOR»)«IF u.type !== null» -> «u.type.get»«ENDIF» {
	«FOR e : u.usecaseBodyElement»
	«IF e.activity instanceof Activity»«FOR s : e.activity.statements»«IF s instanceof ExecuteExpression»«IF s instanceof BasicStatements»«IF s instanceof ReturnStatement»
	«changereturnStatement(returnStatement)»
	«ENDIF»«ENDIF»«ENDIF»«ENDFOR»«ENDIF»«ENDFOR»
	«IF returnStatement»«changereturnStatement(returnStatement)»
		let result = «IF u.type !== null»«getValueofDataType(u.type.get.toString)»«ELSE»""«ENDIF»
	
	«FOR element : u.usecaseBodyElement»«IF element.activity instanceof Activity»«element.activity.generateActivity»«ELSEIF element instanceof Parameter» let «element.name»: «IF element.type.ref instanceof Enumeration»String  = x.get«element.name.toFirstUpper»()«ELSE»«element.type.get»  = x.get«element.name.toFirstUpper»()«ENDIF»«ENDIF»
	«ENDFOR»
		if x.is«u.name.toFirstUpper»Error()
		   {  «IF u.type !== null» return result «ENDIF»}
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»        x.setResult(x: result )
	«ENDIF»
	«ELSE»	      var result = «IF u.type !== null»«getValueofDataType(u.type.get.toString)»«ELSE»""«ENDIF»
	
	«FOR element : u.usecaseBodyElement»«IF element.activity instanceof Activity»«element.activity.generateActivity»«ELSEIF element instanceof Parameter» let «element.name»: «IF element.type.ref instanceof Enumeration»String  = x.get«element.name.toFirstUpper»()«ELSE»«element.type.get»  = x.get«element.name.toFirstUpper»()«ENDIF»«ENDIF»
	«ENDFOR»
		if x.is«u.name.toFirstUpper»Error()
		   {  «IF u.type !== null» return result «ENDIF»}
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»        x.setResult(x: result )
	«ENDIF»
		   
		return result
	«ENDIF»
	        
	    }
	       
		func cancel«u.name.toFirstUpper»() {
			//cancel function
		}
		          
	«ENDIF»
	«ENDFOR»
	
	«FOR className: classNamePersistent»«IF classPreference != className»	func load«className»() {
			let res : [«className»VO] = list«className»()
			
			for (_,x) in res.enumerated() {
				let obj = createByPK«className»(key: x.«getID(className, idList)»)
		«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == className»        obj.«bean.substring(0,bean.indexOf('.'))» = x.get«bean.substring(0,bean.indexOf('.')).toFirstUpper»()
		«ENDIF»«ENDFOR»
				}
			 current«className» = res.first
			 current«className»s = res
			}
			
	  		func list«className»() -> [«className»VO] {
				if db != nil
				{ current«className»s = (db?.list«className»())!
				  return current«className»s
				}
				current«className»s = [«className»VO]()
				let list : [«className»] = «className.toFirstLower»AllInstances
				for (_,x) in list.enumerated()
				{ current«className»s.append(«className»VO(x: x)) }
				return current«className»s
			}
					
			func stringList«className»() -> [String] { 
				current«className»s = list«className»()
				var res : [String] = [String]()
				for (_,obj) in current«className»s.enumerated()
				{ res.append(obj.toString()) }
				return res
			}
					
			func get«className»ByPK(val: String) -> «className»? {
				var res : «className»? = «className».getByPK«className»(index: val)
				if res == nil && db != nil
				{ let list = db!.searchBy«className»«getID(className,idList)»(val: val)
				if list.count > 0
				{ res = createByPK«className»(key: val)
	«printCounter (allClassParameterList, className)»
				}
			  }
			  return res
			}
					
			func retrieve«className»(val: String) -> «className»? {
				let res : «className»? = get«className»ByPK(val: val)
				return res 
			}
					
			func all«className»ids() -> [String] {
				var res : [String] = [String]()
				for (_,item) in current«className»s.enumerated()
				{ res.append(item.«getID(className, idList)» + "") }
				return res
			}
					
			func setSelected«className»(x : «className»VO)
				{ current«className» = x }
					
			func setSelected«className»(i : Int) {
				if 0 <= i && i < current«className»s.count
				{ current«className» = current«className»s[i] }
			}
					
			func getSelected«className»() -> «className»VO?
				{ return current«className» }
					
			func persist«className»(x : «className») {
				let vo : «className»VO = «className»VO(x: x)
				edit«className»(x: vo)
			}
				
			func edit«className»(x : «className»VO) {
				let val : String = x.«getID(className, idList)»
				let res : «className»? = «className».getByPK«className»(index: val)
				if res != nil {
		«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className»		res!.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = x.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»
		«ENDIF»
		«ENDFOR»
			}
			current«className» = x
				if db != nil
				 { db!.edit«className»(«className.toFirstLower»vo: x) }
			 }
				
		    func cancel«className»Edit() {
		    	//cancel function
		    }
		    
	«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className» 	func searchBy«className»«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»(val : «IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Bitmap' || allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Date' || getValueofDataType(allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&'))) == 'nil' »String«ELSE»«allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&'))»«ENDIF») -> [«className»VO]
			  { 
			      if db != nil
			        { let res = (db?.searchBy«className»«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»(val: val))!
			          return res
			        }
			    current«className»s = [«className»VO]()
			    let list : [«className»] = «className.toFirstLower»AllInstances
			    for (_,x) in list.enumerated()
			    { if x.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» == val
			      { current«className»s.append(«className»VO(x: x)) }
			    }
			    return current«className»s
			  }
			  
	«ENDIF»«ENDFOR»
	«ELSE»	func load«className»() {
				let res : [«className»VO] = list«className»()
				
				for (_,x) in res.enumerated() {
					let obj = createByPK«className»(key: x.«getID(className, idList)»)
			«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == className»        obj.«bean.substring(0,bean.indexOf('.'))» = x.get«bean.substring(0,bean.indexOf('.')).toFirstUpper»()
			«ENDIF»«ENDFOR»
					}
				 current«className» = res.first
				 current«className»s = res
			}
			
			func list«className»() -> [«className»VO] {
				current«className» = get«className»()
		            if current«className» != nil {
		                current«className»s = [«className»VO]()
		                current«className»s.append(current«className»!)
		            }
	            return current«className»s
			}
							
		func stringList«className»() -> [String] { 
			current«className»s = list«className»()
			var res : [String] = [String]()
			for (_,obj) in current«className»s.enumerated()
			{ res.append(obj.toString()) }
			return res
		}
				
		func get«className»ByPK(val: String) -> «className»? {
			var res : «className»? = «className».getByPK«className»(index: val)
			if res == nil {
			   res = createByPK«className»(key: preference.«className.toLowerCase».«getID(className, idList)»)
			}
			return res 
		}
				
		func retrieve«className»(val: String) -> «className»? {
			let res : «className»? = get«className»ByPK(val: val)
			return res 
		}
				
		func all«className»ids() -> [String] {
			var res : [String] = [String]()
			for (_,item) in current«className»s.enumerated()
			{ res.append(item.«getID(className, idList)» + "") }
			return res
		}
				
		func setSelected«className»(x : «className»VO)
			{ current«className» = x }
				
		func setSelected«className»(i : Int) {
			if 0 <= i && i < current«className»s.count
			{ current«className» = current«className»s[i] }
		}
				
		func getSelected«className»() -> «className»VO?
			{ return current«className» }
				
		func persist«className»(x : «className») {
			let vo : «className»VO = «className»VO(x: x)
			edit«className»(x: vo)
		}
			
		func edit«className»(x : «className»VO) {
			let val : String = x.«getID(className, idList)»
			let res : «className»? = «className».getByPK«className»(index: val)
			if res != nil {
	«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className»		res!.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = x.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»
	«ENDIF»
	«ENDFOR»
			}
			current«className» = x
			preference.«className.toLowerCase» = x
		 }
			
	    func cancel«className»Edit() {
	    	//cancel function
	    }
	    
	«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className» 	func searchBy«className»«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»(val : «IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Bitmap' || allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&')) == 'Date' || getValueofDataType(allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&'))) == 'nil' »String«ELSE»«allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&'))»«ENDIF») -> [«className»VO] {
			current«className» = get«className»()
	        if current«className» != nil && current«className»?.«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» == val {
	           current«className»s = [«className»VO]()
	           current«className»s.append(current«className»!)
	        }
	        return current«className»s
			}
			
	«ENDIF»«ENDFOR»
	«ENDIF»«ENDFOR»
	
	«FOR className : classNameCloud»    func list«className»() -> [«className»VO] {
			current«className»s = [«className»VO]()
			let list : [«className»] = «className.toFirstLower»AllInstances
			for (_,x) in list.enumerated()
			{ current«className»s.append(«className»VO(x: x)) }
			return current«className»s
		}
				
		func load«className»() {
			let res : [«className»VO] = list«className»()
			
			for (_,x) in res.enumerated() {
				let obj = createByPK«className»(key: x.«getID(className, idList)»)
		«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == className»        obj.«bean.substring(0,bean.indexOf('.'))» = x.get«bean.substring(0,bean.indexOf('.')).toFirstUpper»()
		«ENDIF»«ENDFOR»
				}
			 current«className» = res.first
			 current«className»s = res
		}
			
		func stringList«className»() -> [String] { 
			var res : [String] = [String]()
			for (_,obj) in current«className»s.enumerated()
			{ res.append(obj.toString()) }
			return res
		}
				
	«FOR element: allClassParameterList»«IF element.substring(element.indexOf('&')+1) == className»    func searchBy«className»«element.substring(0,element.indexOf('.'))»(val : «IF element.substring(element.indexOf('.')+1,element.indexOf('&')) == 'Date' || element.substring(element.indexOf('.')+1,element.indexOf('&')) == 'Bitmap' || getValueofDataType(element.substring(element.indexOf('.')+1,element.indexOf('&'))) == 'nil' »String«ELSE»«element.substring(element.indexOf('.')+1,element.indexOf('&'))»«ENDIF») -> [«className»VO] {
		    var resultList: [«className»VO] = [«className»VO]()
		    let list : [«className»] = «className.toFirstLower»AllInstances
		    for (_,x) in list.enumerated() {
		    	if (x.«element.substring(0,element.indexOf('.'))» == val) {
		    		resultList.append(«className»VO(x: x))
		    	}
		    }
		  return resultList
		}
		
    «ENDIF»«ENDFOR»
			
		func get«className»ByPK(val: String) -> «className»?
			{ return «className».«className.toFirstLower»Index[val] }
				
		func retrieve«className»(val: String) -> «className»?
				{ return «className».«className.toFirstLower»Index[val] }
				
		func all«className»ids() -> [String] {
				var res : [String] = [String]()
				for (_,item) in current«className»s.enumerated()
				{ res.append(item.«getID(className, idList)» + "") }
				return res
		}
				
		func setSelected«className»(x : «className»VO)
			{ current«className» = x }
				
		func setSelected«className»(i : Int) {
			if i < current«className»s.count
			{ current«className» = current«className»s[i] }
		}
				
		func getSelected«className»() -> «className»VO?
			{ return current«className» }
				
		func persist«className»(x : «className») {
			let vo : «className»VO = «className»VO(x: x)
			cdb.persist«className»(x: x)
			current«className» = vo
		}
			
		func edit«className»(x : «className»VO) {
			if let obj = get«className»ByPK(val: x.«getID(className, idList)») {
	«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == className»«IF bean.substring(0,bean.indexOf('.')) != checkID(idList, className)»		 obj.«bean.substring(0,bean.indexOf('.'))» = x.get«bean.substring(0,bean.indexOf('.')).toFirstUpper»()«ENDIF»«ENDIF»
	«ENDFOR»
			cdb.persist«className»(x: obj)
			}
		    current«className» = x
		}
				
	«ENDFOR»
		}
		'''
	}
	
/**
 *    
 * EnumerationLiteral
 * 
 */
	
	def generateEnumerationClassSwift(Enumeration e) {
	//enumList.clear
		'''
		
		import Foundation
		
		enum «e.name»«IF e.type !== null » : «e.type.get.toString»«ELSE» : String«ENDIF», CaseIterable  {
		«FOR l : e.literals»       case «l.generateEnumerationSwift»
«««		«addToList(e.name,l.generateEnumerationSwift.toString)»
		«ENDFOR»}''' }

/**
 *    
 * EnumerationLiteral
 * 
 */
 		
	def generateEnumerationSwift (EnumLiteral el)
		'''«el.name»'''
		
		
/**
 *    
 * Database Class
 * 
 */
 	
	def String generateDataBaseClassSwift(String appName, List<String> featurePersistentClassName, List<String> allClassParameterList, List<String> idList, List<String> featureUsecaseName,  List<String> featureClassName, List<String> classNameCloud, String classPreference) {
	'''	
	import Foundation
	import SQLite3
	
	/* Code adapted from https://www.raywenderlich.com/6620276-sqlite-with-swift-tutorial-getting-started */
	
	class DB {
	  let dbPointer : OpaquePointer?
	  static let dbName = "«appName»App.db"
	  static let dbVersion = 1
	
	«FOR className : featurePersistentClassName»«IF classPreference != className »
	  static let «className.toFirstLower»TableName = "«className»"
	  static let «className.toFirstLower»ID = 0
	«printConstantDataBase(allClassParameterList, className.toFirstLower)»
	  static let «className.toFirstLower»Cols : [String] = ["TableId", «printParameterStringDataBase(allClassParameterList, className)»]
	  static let «className.toFirstLower»NumberCols = «parameterNumberSwift»
	
	  static let «className.toFirstLower»CreateSchema =
	    "create table «className» (TableId integer primary key autoincrement" + 
	«FOR b: allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »        ", «b.substring(0,b.indexOf('.'))»«IF b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Double' && b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Int' && b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Float' && b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Boolean'» VARCHAR(50) not null«ELSEIF b.substring(b.indexOf('.')+1, b.indexOf('&')) == 'Double'» double not null«ELSEIF b.substring(b.indexOf('.')+1, b.indexOf('&')) == 'Int'» integer not null«ELSEIF b.substring(b.indexOf('.')+1, b.indexOf('&')) == 'Float'» float not null«ENDIF»"  +
	«ENDIF»«ENDFOR»
		"" + ")"
		
	«ENDIF»«ENDFOR»
	  private init(dbPointer: OpaquePointer?)
	  { self.dbPointer = dbPointer }
	
	  func createDatabase() throws
	  { do 
	    { «FOR className : featurePersistentClassName»«IF classPreference != className »
	    	try createTable(table: DB.«className.toFirstLower»CreateSchema)
	     «ENDIF»«ENDFOR»
	      print("Created database")
	    }
	    catch { print("Errors: " + errorMessage) }
	  }
	
	  static func obtainDatabase(path: String) -> DB?
	  {
	    var db : DB? = nil
	    if FileAccessor.fileExistsAbsolutePath(filename: path)
	    { print("Database already exists")
	      do
	      { try db = DB.open(path: path)
	        if db != nil
	        { print("Opened database") }
	        else
	        { print("Failed to open existing database") }
	      }
	      catch { print("Error opening existing database") 
	              return nil 
	            }
	    }
	    else
	    { print("New database will be created")
	      do
	      { try db = DB.open(path: path)
	        if db != nil
	        { print("Opened new database") 
	          try db!.createDatabase() 
	        }
	        else
	        { print("Failed to open new database") }
	      }
	      catch { print("Error opening new database")  
	              return nil }
	    }
	    return db
	  }
	
	  fileprivate var errorMessage: String
	  { if let errorPointer = sqlite3_errmsg(dbPointer)
	    { let eMessage = String(cString: errorPointer)
	      return eMessage
	    } 
	    else 
	    { return "Unknown error from sqlite." }
	  }
	  
	  func prepareStatement(sql: String) throws -> OpaquePointer?   
	  { var statement: OpaquePointer?
	    guard sqlite3_prepare_v2(dbPointer, sql, -1, &statement, nil) 
	        == SQLITE_OK
	    else 
	    { return nil }
	    return statement
	  }
	  
	  static func open(path: String) throws -> DB? 
	  { var db: OpaquePointer?
	  
	    if sqlite3_open(path, &db) == SQLITE_OK 
	    { return DB(dbPointer: db) }
	    else 
	    { defer 
	      { if db != nil 
	        { sqlite3_close(db) }
	      }
	  
	      if let errorPointer = sqlite3_errmsg(db)
	      { let message = String(cString: errorPointer)
	        print("Error opening database: " + message)
	      } 
	      else 
	      { print("Unknown error opening database") }
	      return nil
	    }
	  }
	  
	  func createTable(table: String) throws
	  { let createTableStatement = try prepareStatement(sql: table)
	    defer 
	    { sqlite3_finalize(createTableStatement) }
	    
	    guard sqlite3_step(createTableStatement) == SQLITE_DONE 
	    else
	    { print("Error creating table") 
	      return
	    }
	    print("table " + table + " created.")
	  }
	
	«FOR className : featurePersistentClassName»«IF classPreference != className »
	  func list«className»() -> [«className»VO]
	  { 
	  	let statement = "SELECT * FROM «className» "
	  	return setData«className»(statement: statement)
	  }
	
	  func create«className»(«className.toFirstLower»vo : «className»VO) throws
	  { let insertSQL : String = "INSERT INTO «className» («printParameterDataBase(allClassParameterList, className)») VALUES (" 

	«printCreate(allClassParameterList,className,idList)»
	      + ")"
	    let insertStatement = try prepareStatement(sql: insertSQL)
	    defer 
	    { sqlite3_finalize(insertStatement)
	    }
	    sqlite3_step(insertStatement)
	  }
	
	«FOR bean: allClassParameterList»«IF bean.substring(bean.indexOf('&')+1) == className »  func searchBy«className»«bean.substring(0,bean.indexOf('.'))»(val : «IF bean.substring(bean.indexOf('.')+1, bean.indexOf('&')) == 'Date' || bean.substring(bean.indexOf('.')+1, bean.indexOf('&')) == 'Bitmap' || getValueofDataType(bean.substring(bean.indexOf('.')+1, bean.indexOf('&'))) == 'nil'»String«ELSE»«bean.substring(bean.indexOf('.')+1, bean.indexOf('&'))»«ENDIF») -> [«className»VO]
		  { 
		  	let statement : String = "SELECT * FROM «className» WHERE «bean.substring(0,bean.indexOf('.'))» = " + «IF bean.substring(bean.indexOf('.')+1,bean.indexOf('&')) == "Int" || bean.substring(bean.indexOf('.')+1,bean.indexOf('&')) == "Double" || bean.substring(bean.indexOf('.')+1,bean.indexOf('&')) == "Float"»String( val )«ELSE»"'" + val + "'" «ENDIF»
		  	return setData«className»(statement: statement)
		  }
		  
	«ENDIF»«ENDFOR»
	
	  func edit«className»(«className.toFirstLower»vo : «className»VO)
	  { var updateStatement: OpaquePointer?
	    let statement : String = "UPDATE «className» SET " 
	«printEdit(allClassParameterList,className,idList)»
	
	    if sqlite3_prepare_v2(dbPointer, statement, -1, &updateStatement, nil) == SQLITE_OK
	    { sqlite3_step(updateStatement) }
	    sqlite3_finalize(updateStatement)
	  }
	
	  func delete«className»(val : «getIDType(getID(className,idList), idList)»)
	  { let deleteStatementString = "DELETE FROM «className» WHERE «getID (className, idList)» = '" + val + "'"
	    var deleteStatement: OpaquePointer?
	    
	    if sqlite3_prepare_v2(dbPointer, deleteStatementString, -1, &deleteStatement, nil) == SQLITE_OK
	    { sqlite3_step(deleteStatement) }
	    sqlite3_finalize(deleteStatement)
	  }
	«ENDIF»«ENDFOR»
	
		«IF featureClassName.length > 2»
		«IF !classNameCloud.contains(featureClassName.get(0))»
	«FOR use: featureUsecaseName»  func «use»(«IF use.contains("add")»«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «ENDIF»«getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)»)
	  { var updateStatement : OpaquePointer?
		let statement : String = "UPDATE «featureClassName.get(0)» SET «getID (featureClassName.get(1), idList)» = '«IF use.contains("remove")»NULL «ELSE»" + «getID (featureClassName.get(1), idList)» + "«ENDIF»' WHERE «getID (featureClassName.get(0), idList)» = '" + «getID (featureClassName.get(0), idList)» + "'"
		if sqlite3_prepare_v2(dbPointer, statement, -1, &updateStatement, nil) == SQLITE_OK
		{ sqlite3_step(updateStatement) }
		  sqlite3_finalize(updateStatement)
		}
		
	«ENDFOR»«ENDIF»«ENDIF»
	
	  deinit
	  { sqlite3_close(self.dbPointer) }
	
	«FOR className : featurePersistentClassName»«IF classPreference != className »  func setData«className»(statement: String) -> [«className»VO] {
	          var res : [«className»VO] = [«className»VO]()
	          let queryStatement = try? prepareStatement(sql: statement)
	          
	          while (sqlite3_step(queryStatement) == SQLITE_ROW)
	          { 
	            let «className.toFirstLower»vo = «className»VO()
	            
	«FOR i: 0..allClassParameterList.length-1»«IF allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('&')+1) == className »«IF (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&')))=='Date' || (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&')))=='Bitmap' || (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&')))=='String'»	      guard let queryResult«className»Col«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper» = sqlite3_column_text(queryStatement, «i+1»)
				      else { return res }	      
				      let «allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = String(cString: queryResult«className»Col«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper»)
				      «className.toFirstLower»vo.set«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper»(x: «allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»)
				      «ELSEIF (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&'))) == 'Int'|| (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&'))) == 'Double'»	      let queryResult«className»Col«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper» = sqlite3_column_«(allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1,allClassParameterList.get(i).indexOf('&'))).toLowerCase»(queryStatement, «i+1»)
				      let «allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = «allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&'))»(queryResult«className»Col«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper»)
				      «className.toFirstLower»vo.set«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper»(x: «allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»)
					  «ELSEIF (allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&'))) == 'Float'»	      let queryResult«className»Col«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper» = sqlite3_column_double(queryStatement, «i+1»)
				      let «allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))» = «allClassParameterList.get(i).substring(allClassParameterList.get(i).indexOf('.')+1, allClassParameterList.get(i).indexOf('&'))»(queryResult«className»Col«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper»)
				      «className.toFirstLower»vo.set«allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.')).toFirstUpper»(x: «allClassParameterList.get(i).substring(0,allClassParameterList.get(i).indexOf('.'))»)«ENDIF»
	«ENDIF»«ENDFOR»
	  
	            res.append(«className.toFirstLower»vo)
	          }
	          sqlite3_finalize(queryStatement)
	          return res
	      }
	      
	«ENDIF»«ENDFOR»
	}
	
	'''	
	}
	
/**
 *    
 * DAO Class
 * 
 */
 
	def String generateDAOClassSwift (String appName, String className, List<String> classParameterList, List<String> idList) {
		'''
		import Foundation
		
		class «className»DAO
		{ static func getURL(command : String?, pars : [String], values : [String]) -> String
		  { var res : String = "base url for the data source"
		    if command != nil
		    { res = res + command! }
		    if pars.count == 0
		    { return res }
		    res = res + "?"
		    for (i,v) in pars.enumerated()
		    { res = res + v + "=" + values[i]
		      if i < pars.count - 1
		      { res = res + "&" }
		    }
		    return res
		  }
		
		  static func isCached(id : String) -> Bool
		    { let x : «className»? = «className».«className.toFirstLower»Index[id]
		    if x == nil 
		    { return false }
		    return true
		  }
		
		  static func getCachedInstance(id : String) -> «className»
		    { return «className».«className.toFirstLower»Index[id]! }
		
		  static func parseCSV(line: String) -> «className»?
		  { if line.count == 0
		    { return nil }
		    let line1vals : [String] = Ocl.tokeniseCSV(line: line)
		    var «className.toFirstLower»x : «className»? = nil
		      «className.toFirstLower»x = «className».«className.toFirstLower»Index[line1vals[0]]
		    if «className.toFirstLower»x == nil
		    { «className.toFirstLower»x = createByPK«className»(key: line1vals[0]) }
		«FOR i : 0..classParameterList.length-1»«IF (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'Int' || (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'Double' || (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'Float'»    «className.toFirstLower»x!.«classParameterList.get(i).substring(0,classParameterList.get(i).indexOf('.'))» = «(classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1))»(line1vals[«i»]) ?? 0
		«ELSEIF (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'String' || (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'Bitmap' || (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'Date'»    «className.toFirstLower»x!.«classParameterList.get(i).substring(0,classParameterList.get(i).indexOf('.'))» = line1vals[«i»]
		«ELSEIF (classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1)) == 'Bool'»«(classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1))»(line1vals[«i»]) ?? false«ENDIF»«ENDFOR»
		
		    return «className.toFirstLower»x
		  }
		
		  static func parseJSON(obj : [String : AnyObject]?) -> «className»?
		  {
		
		    if let jsonObj = obj
		    { let id : String? = jsonObj["«getID(className, idList)»"] as! String?
		      var «className.toFirstLower»x : «className»? = «className».«className.toFirstLower»Index[id!]
		      if («className.toFirstLower»x == nil)
		      { «className.toFirstLower»x = createByPK«className»(key: id!) }
		
		«FOR bean : classParameterList»       «className.toFirstLower»x!.«bean.substring(0, bean.indexOf('.'))» = jsonObj["«bean.substring(0, bean.indexOf('.'))»"] as! «IF (bean.substring(bean.indexOf('.')+1)) == 'Int' || (bean.substring(bean.indexOf('.')+1)) == 'Double' || (bean.substring(bean.indexOf('.')+1)) == 'Float'»«bean.substring(bean.indexOf('.')+1)»«ELSE»String«ENDIF»
		«ENDFOR»
		      return «className.toFirstLower»x!
		    }
		    return nil
		  }
		
		  static func writeJSON(x : «className») -> NSDictionary
		  { return [    
		«FOR bean : classParameterList SEPARATOR ', '»       "«bean.substring(0, bean.indexOf('.'))»": «IF (bean.substring(bean.indexOf('.')+1)) == 'Int' || (bean.substring(bean.indexOf('.')+1)) == 'Double' || (bean.substring(bean.indexOf('.')+1)) == 'Float'»NSNumber(value: x.«bean.substring(0, bean.indexOf('.'))»)«ELSE»x.«bean.substring(0, bean.indexOf('.'))» as NSString«ENDIF»
		«ENDFOR»     ]
		  } 
		
		  static func makeFromCSV(lines: String) -> [«className»]
		  { var res : [«className»] = [«className»]()
		
		    if lines.count == 0
		    { return res }
		
		    let rows : [String] = Ocl.parseCSVtable(rows: lines)
		
		    for (_,row) in rows.enumerated()
		    { if row.count == 0 {
		    	//check
		    }
		      else
		      { let x : «className»? = parseCSV(line: row)
		        if (x != nil)
		        { res.append(x!) }
		      }
		    }
		    return res
		  }
		}

		'''
	}
	
	
/**
 *    
 * View Controller Class
 * 
 */
	
	def generateClassViewControllerSwift (Usecase u, List<String> usecaseParameterList) {
		var usecaseName = u.name.toFirstUpper
		var entityName = getEntity(u).toFirstUpper
		if (usecaseName.contains('Create'))
		'''
		import UIKit
		
		class «usecaseName»ViewController : UIViewController
		{
		  var modelfacade : ModelFacade = ModelFacade.getInstance()
		«FOR par: u.params»  var validator«par.type.get» : «par.type.get»Bean = «par.type.get»Bean()«ENDFOR»
		
		«FOR bean: usecaseParameterList»  @IBOutlet weak var «bean.substring(0,bean.indexOf('.'))»Input: UITextField!
		«ENDFOR»
		
		  override func viewDidLoad()
		  { super.viewDidLoad()
		  }
		
		  @IBAction func «usecaseName»(_ sender: Any) {
		    guard  «FOR bean: usecaseParameterList SEPARATOR ', \n'» let «bean.substring(0,bean.indexOf('.'))» = «bean.substring(0,bean.indexOf('.'))»Input.text«ENDFOR»
		    else { return }
		
		    modelfacade.«usecaseName»(x: «FOR par: u.params»«par.type.get»«ENDFOR»VO(«FOR par: u.params SEPARATOR ','»«par.name»x: «par.type.get»«ENDFOR»))
		  }
		
		  override func didReceiveMemoryWarning()
		  { super.didReceiveMemoryWarning() }
		
		}
		'''
		else if (usecaseName.contains('List'))
		'''
		import Foundation
		import UIKit
		
		class «usecaseName»ViewController : UIViewController, UITableViewDataSource, UITableViewDelegate
		{
		  var model : ModelFacade = ModelFacade.getInstance()
		  @IBOutlet weak var tableView: UITableView!
		  
		  var «entityName.toFirstLower»List : [«entityName»VO] = [«entityName»VO]()
		  { didSet
		    { DispatchQueue.main.async { self.tableView.reloadData() } }
		  }
		
		  override func viewDidLoad()
		  { super.viewDidLoad()
		    self.tableView.delegate = self
		    self.tableView.dataSource = self
		    self.«entityName.toFirstLower»List = model.list«entityName»()
		  }
		
		  override func didReceiveMemoryWarning()
		  { super.didReceiveMemoryWarning() }
		
		  func numberOfSections(in tableView: UITableView) -> Int
		  { return 1 }
		
		  func tableView(_ tableView: UITableView, numberOfRowsInSection section: Int) -> Int
		  { return self.«entityName.toFirstLower»List.count }
		
		
		  func tableView(_ tableView: UITableView, cellForRowAt indexPath: IndexPath) -> UITableViewCell
		  { let cell = self.tableView.dequeueReusableCell(withIdentifier: "Cell", for: indexPath)
		
		    self.«entityName.toFirstLower»List = model.list«entityName»()
		
		    if indexPath.row < self.«entityName.toFirstLower»List.count
		    { let item = self.«entityName.toFirstLower»List[indexPath.row]
		      cell.textLabel?.text = item.toString()
		    }
		    else
		    { cell.textLabel?.text = "" }
		    
		    return cell
		  }
		  
		  func tableView(_ tableView: UITableView, didSelectRowAt indexPath : IndexPath)
		  { if indexPath.row < «entityName.toFirstLower»List.count
		    { let item = «entityName.toFirstLower»List[indexPath.row]
		      model.setSelected«entityName»(x: item)
		    }
		  }
		}
		
		
		''' 
	}
	
	def String changereturnStatement(Boolean statement){
		if (statement == false)
		returnStatement = true
		else 
		returnStatement = false
		return ""
	}
	
	def String getReturn(String s) {
		getReturn = s
		return ""
	}

		
}