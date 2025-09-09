package org.xtext.example.generator

import com.google.inject.Inject
import java.util.List
import org.xtext.example.mobile.Class
import org.xtext.example.mobile.Parameter
import org.xtext.example.mobile.Usecase
import org.xtext.example.mobile.DataType
import org.xtext.example.mobile.Enumeration
import org.xtext.example.mobile.ExtendedBy
import org.xtext.example.mobile.ParameterDeclaration
import org.eclipse.xtext.naming.IQualifiedNameProvider
import org.xtext.example.mobile.Stereotype
import org.xtext.example.mobile.MachineLearning
import org.xtext.example.mobile.Collection
import org.xtext.example.mobile.Precondition

class SwiftScreens {
	
	@Inject extension IQualifiedNameProvider
	@Inject extension SwiftClassifierElements
	@Inject extension MobileExpressionsInterpreterSwift
	@Inject extension ExpressionNumDataSwift
	@Inject extension SwiftClassifier 
	
	var enter = false

/**
 *    
 * Main Screen Class 
 * 
 */	

	//Generate main class
	def generateMainClassSwift(String appName, List<String> classNameCloud) { 
	  	'''          
		              
		              
		import SwiftUI
		«IF classNameCloud.length > 0»import Firebase
		
		@main 
		struct «appName»Main : App {
					
			init() {
			    FirebaseApp.configure()
			       }
		«ELSE»
		
		@main 
		struct «appName»Main : App {
		«ENDIF»

			var body: some Scene {
			        WindowGroup {
			            ContentView(model: ModelFacade.getInstance())
			        }
			    }
			} 
		'''}
		
/**
 *    
 * ContentView Class
 * 
 */	
	
	//Generate content view screen
	def String generateContentViewClassSwift (List<String> fragmentList, String usecaseName) {
		'''
		              
		              
		              
		import SwiftUI
		
		struct ContentView : View {
			
			@ObservedObject var model : ModelFacade
			                                       
			var body: some View {
		«IF fragmentList.length > 1»
				TabView {
		«getTabsName(fragmentList)»
						}.font(.headline)
				}
		«ELSE»		«usecaseName»Screen (model: model)
				}
		«ENDIF»
		}
		
		struct ContentView_Previews: PreviewProvider {
		    static var previews: some View {
		        ContentView(model: ModelFacade.getInstance())
		    }
		}
		
		'''
	}
	
	def String getTabsName(List<String> fragmentList) {
		var tabsName = "            "
		var name = ""
		
		
		var i =0
		for (i = 0 ; i < fragmentList.length ; i++) {
		name = fragmentList.get(i)
		tabsName = tabsName + name + "Screen (model: model).tabItem { 
                        Image(systemName: \"" + (i+1) + ".square.fill\")
	                    Text(\"" + (if (name.contains('CreateProfile')) name.replace('CreateProfile','+') else if (name.contains('Create')) name.replace('Create','+') else if (name.contains('Delete')) name.replace('Delete','-') else if (name.contains('List')) name.replace('List','')+"s" else if (name.contains('Screen')) name.replace('Screen','') else name ) + "\")"+"} \n            "}		
		return tabsName
	}
	
	def String generateUseCaseScreenSwift(Usecase u, String screenName,  List<Usecase> usecase, List<String> idList, String task , String classPreference, List<String> sensorList, List<String> enumerationList) {
		var extendedBy = false 
		var uscaseName = u.name.toFirstUpper
		var usecaseTask = getTask(u)
		var searchBy = getSearchName(u)
		enter = false

		var entityName = ""
		var id = ""
		entityName = getEntity(u)
		id = getID(entityName, idList)
		var entityName2 = ""
		if (usecaseTask.toLowerCase.contains('remove') || usecaseTask.toLowerCase.contains('add')) {
		for (element : u.usecaseBodyElement)
		if (element instanceof Stereotype) 
			if (element.str == 'feature'){
			entityName = element.ref1.fullyQualifiedName.lastSegment
			entityName2 = element.ref2.fullyQualifiedName.lastSegment
			}
		}			

		if (usecaseTask.contains('create') || task == 'create' )
		'''
		
		import SwiftUI
		
		struct «screenName»Screen: View {
		 
		  @State var bean : «u.type.get»VO = «u.type.get»VO()
		  @ObservedObject var model : ModelFacade
		
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»  @State var showSheet = false
		  @State var image = UIImage()
		  @State var sourceType:
		  UIImagePickerController.SourceType = .photoLibrary
		  
		«ENDIF»«ENDFOR»
		  var body: some View {
		  	NavigationView {
		  		ScrollView {
		  	VStack(spacing: 20) {
		
		«IF u.params.length > 8»  VStack(spacing: 20) {
		«FOR i: 0..u.params.length/2»«IF u.params.get(i).type.get.toString == 'Bitmap'»			Image(uiImage: self.image)
				.resizable()
				.scaledToFit()
				.frame(width: 150, height: 150, alignment: .center)
				                
			HStack (spacing: 20) {
				Button("Pick Photo") {
				showSheet = true
				sourceType = .photoLibrary
				}
				                                    
				Button("Take Photo"){
				showSheet = true
				sourceType = .camera
				}
		    }.buttonStyle(.bordered)
		«ELSEIF (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int')»		HStack (spacing: 20) {
				Text("«u.params.get(i).name.toFirstUpper»:").bold()
				TextField("«u.params.get(i).name.toFirstUpper»", value: $bean.«u.params.get(i).name», format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())
			}.frame(width: 300, height: 30).border(Color.gray)
		
		«ELSEIF getValueofDataType(u.params.get(i).type.get.toString) == 'nil'»		HStack (spacing: 20) {
						 Text("«u.params.get(i).name.toFirstUpper»:").bold()
						 TextField("«IF !enumerationList.isEmpty»«FOR item : 0..enumerationList.length-1 »«IF enumerationList.get(item).contains(u.params.get(i).type.get.toString)»«enumerationList.get(item).substring(enumerationList.get(item).indexOf('.')+1)»«IF item+1 < enumerationList.length && enumerationList.get(item+1).contains(u.params.get(i).type.get.toString)»/«ENDIF»«ENDIF»«ENDFOR»«u.params.get(i).name.toFirstUpper»«ENDIF»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
					}.frame(width: 300, height: 30).border(Color.gray)
				
		«ELSE»		HStack (spacing: 20) {
				 Text("«u.params.get(i).name.toFirstUpper»:").bold()
				 TextField("«u.params.get(i).name.toFirstUpper»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
			}.frame(width: 300, height: 30).border(Color.gray)
		
		«ENDIF»«ENDFOR»
			}
			VStack(spacing: 20) {
		«FOR i: (u.params.length/2)+1..u.params.length-1»«IF u.params.get(i).type.get.toString == 'Bitmap'»			Image(uiImage: self.image)
				.resizable()
				.scaledToFit()
				.frame(width: 150, height: 150, alignment: .center)
				                
			HStack (spacing: 20) {
				Button("Pick Photo") {
				showSheet = true
				sourceType = .photoLibrary
				}
				                                    
				Button("Take Photo"){
				showSheet = true
				sourceType = .camera
				}
		    }.buttonStyle(.bordered)
		«ELSEIF (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int')»		HStack (spacing: 20) {
				 Text("«u.params.get(i).name.toFirstUpper»:").bold()
				 TextField("«u.params.get(i).name.toFirstUpper»", value: $bean.«u.params.get(i).name», format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())
				 }.frame(width: 300, height: 30).border(Color.gray)
		
		«ELSEIF getValueofDataType(u.params.get(i).type.get.toString) == 'nil'»		HStack (spacing: 20) {
						 Text("«u.params.get(i).name.toFirstUpper»:").bold()
						 TextField("«IF !enumerationList.isEmpty»«FOR item : 0..enumerationList.length-1 »«IF enumerationList.get(item).contains(u.params.get(i).type.get.toString)»«enumerationList.get(item).substring(enumerationList.get(item).indexOf('.')+1)»«IF item+1 < enumerationList.length && enumerationList.get(item+1).contains(u.params.get(i).type.get.toString)»/«ENDIF»«ENDIF»«ENDFOR»«u.params.get(i).name.toFirstUpper»«ENDIF»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
					}.frame(width: 300, height: 30).border(Color.gray)
				
		«ELSE»		HStack (spacing: 20)  {
				  Text("«u.params.get(i).name.toFirstUpper»:").bold()
				  TextField("«u.params.get(i).name.toFirstUpper»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
				  }.frame(width: 300, height: 30).border(Color.gray)
		
		«ENDIF»«ENDFOR»
		}
		«ELSE»
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»		Image(uiImage: self.image)
				.resizable()
				.scaledToFit()
				.frame(width: 150, height: 150, alignment: .center)
				                
			HStack (spacing: 20) {
				Button("Pick Photo") {
				showSheet = true
				sourceType = .photoLibrary
				}
				                                    
				Button("Take Photo"){
				showSheet = true
				sourceType = .camera
				}
		    }.buttonStyle(.bordered)
		«ELSEIF (element.type.get.toString == 'Double' || element.type.get.toString == 'Float' || element.type.get.toString == 'Int')»		HStack (spacing: 20) {
				Text("«element.name.toFirstUpper»:").bold()
				TextField("«element.name.toFirstUpper»", value: $bean.«element.name», format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())
				}.frame(width: 300, height: 30).border(Color.gray)
		
		«ELSE»		HStack (spacing: 20) {
				Text("«element.name.toFirstUpper»:").bold()
				TextField("«element.name.toFirstUpper»", text: $bean.«element.name»).textFieldStyle(RoundedBorderTextFieldStyle())
				}.frame(width: 300, height: 30).border(Color.gray)
		
		«ENDIF»«ENDFOR»
		«ENDIF»
		
		      HStack(spacing: 20) {
		        Button(action: { 
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»        	let img : UIImage = image
		        if img.pngData() != nil {
		        	let imageData:NSData = img.pngData()! as NSData
		        	let strBase64 = imageData.base64EncodedString(options: .lineLength64Characters)
		        	bean.«element.name» = strBase64 
		        } else { bean.«element.name» = ""}
		«ENDIF»«ENDFOR»
		        	self.model.create«entityName»(x: bean)
		        } ) { «IF classPreference == entityName»if (bean.«id»  == "") { 
		        	Text("Create")
		        } else { 
		        	Text("Edit")
		        }«ELSE»Text("Create")«ENDIF» }
		        Button(action: { self.model.cancelCreate«entityName»() } ) { Text("Cancel") }
		      }.buttonStyle(.bordered)
		    }.padding(.top)«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'».sheet(isPresented: $showSheet) {
		    	ImagePicker(sourceType: sourceType, chosenImage: $image)
		    }«ENDIF»«ENDFOR»
		«IF classPreference.length > 0 && entityName == classPreference»    .onAppear() {
		         bean = model.get«classPreference»() ?? bean
		     }«ENDIF»
		     }.navigationTitle("Create «entityName»")
		    }
		  }
		}
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
		
		'''
		else if (usecaseTask.contains('delete') || task == 'delete')
		'''
		
		import SwiftUI
		
		struct «screenName»Screen: View {
		    @State var objectId: «getIDType(getID(entityName,idList),idList)» = «getValueofDataType(getIDType(getID(entityName,idList),idList))»
		    @ObservedObject var model : ModelFacade
		    
		    var body: some View {
		  	NavigationView {
		  		ScrollView {
		      VStack(spacing: 20) {
		            HStack (spacing: 20) {
		             	Text("«id»:").bold()
		             	Divider()
				        Picker("«entityName»", selection: $objectId) { 
				        	ForEach(model.current«entityName»s) { Text($0.«id»).tag($0.«id») }
				        }.pickerStyle(.menu)
				    }.frame(width: 300, height: 30).border(Color.gray)
		
		        HStack(spacing: 20) {
		            Button(action: { self.model.delete«entityName»(id: objectId) } ) { Text("Delete") }
					Button(action: { self.model.cancelDelete«entityName»() } ) { Text("Cancel") }
		        }.buttonStyle(.bordered)
		      }.padding(.top).onAppear(perform:
		        {   objectId = model.current«entityName»?.«id» ?? "«id»" 
		        	model.list«entityName»()
		        })
		        }.navigationTitle("Delete «entityName»")
		       }
		    } 
		}
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
		
		'''
		else if (usecaseTask.contains('list') || task == 'list')
		'''
		
		import SwiftUI
		
		struct «screenName»Screen: View {
		    @ObservedObject var model : ModelFacade = ModelFacade.getInstance()
		
		     var body: some View
		     { List(model.current«entityName»s){ instance in 
		     	List«entityName»RowScreen(instance: instance) }
		       .onAppear(perform: { model.list«entityName»() })
		     }
		    
		}
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
		
		'''
	else if (usecaseTask.contains('edit') || task == 'edit')
	'''

		import SwiftUI
		
		struct «screenName»Screen: View {
		    @State var objectId: «getIDType(getID(entityName,idList),idList)» = «getValueofDataType(getIDType(getID(entityName,idList),idList))»
		    @ObservedObject var model : ModelFacade
		    @State var bean : «u.type.get» = «u.type.get»()
		    
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»    @State var showSheet = false
		    @State var image = UIImage()
		    @State var sourceType:
		    UIImagePickerController.SourceType = .photoLibrary
		  
		«ENDIF»«ENDFOR»
		    var body: some View {
		  	NavigationView {
		  		ScrollView {
		      VStack(spacing: 20) {
		      	HStack (spacing: 20) {
		      	Text("«id»:")
		      	Divider()
		        Picker("«entityName»", selection: $objectId) { 
		        	ForEach(model.current«entityName»s) { Text($0.«id»).tag($0.«id») }
		        }.pickerStyle(.menu)
		        }.frame(width: 300, height: 30).border(Color.gray)
		«IF u.params.length > 8»
		VStack(spacing: 20) {
		«FOR i: 0..u.params.length/2»
		«IF u.params.get(i).type.get.toString == 'Bitmap'»	Image(uiImage: self.image)
				.resizable()
				.scaledToFit()
				.frame(width: 150, height: 150, alignment: .center)
				
			HStack (spacing: 20) {
				 Button("Pick Photo") {
				   showSheet = true
				   sourceType = .photoLibrary
				 }
				                                    
				 Button("Take Photo"){
				    showSheet = true
				    sourceType = .camera
				 }
		    }.buttonStyle(.bordered)
								                
		«ELSEIF (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int')»		HStack (spacing: 20) {
				 Text("«u.params.get(i).name.toFirstUpper»:").bold()
				 TextField("«u.params.get(i).name.toFirstUpper»", value: $bean.«u.params.get(i).name», format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())
				}.frame(width: 300, height: 30).border(Color.gray)
		
		«ELSEIF getValueofDataType(u.params.get(i).type.get.toString) == 'nil'»		HStack (spacing: 20) {
						 Text("«u.params.get(i).name.toFirstUpper»:").bold()
						 TextField("«IF !enumerationList.isEmpty»«FOR item : 0..enumerationList.length-1 »«IF enumerationList.get(item).contains(u.params.get(i).type.get.toString)»«enumerationList.get(item).substring(enumerationList.get(item).indexOf('.')+1)»«IF item+1 < enumerationList.length && enumerationList.get(item+1).contains(u.params.get(i).type.get.toString)»/«ENDIF»«ENDIF»«ENDFOR»«u.params.get(i).name.toFirstUpper»«ENDIF»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
					}.frame(width: 300, height: 30).border(Color.gray)
				
		«ELSE»		      HStack (spacing: 20) {
				        Text("«u.params.get(i).name.toFirstUpper»:").bold()
				        TextField("«u.params.get(i).name.toFirstUpper»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
				}.frame(width: 300, height: 30).border(Color.gray)
		
		«ENDIF»«ENDFOR»
		}
		VStack(spacing: 20) {
		«FOR i: (u.params.length/2)+1..u.params.length-1»
		«IF u.params.get(i).type.get.toString == 'Bitmap'»    Image(uiImage: self.image)
				.resizable()
				.scaledToFit()
				.frame(width: 150, height: 150, alignment: .center)
								                
			HStack (spacing: 20) {
				 Button("Pick Photo") {
				   showSheet = true
				   sourceType = .photoLibrary
				 }
				                                    
				 Button("Take Photo"){
				    showSheet = true
				    sourceType = .camera
				 }
		    }.buttonStyle(.bordered)
		«ELSEIF (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int')»		      HStack (spacing: 20) {
				        Text("«u.params.get(i).name.toFirstUpper»:").bold()
				        TextField("«u.params.get(i).name.toFirstUpper»", value: $bean.«u.params.get(i).name», format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())
				      }.frame(width: 300, height: 30).border(Color.gray)
		
		«ELSEIF getValueofDataType(u.params.get(i).type.get.toString) == 'nil'»		HStack (spacing: 20) {
						 Text("«u.params.get(i).name.toFirstUpper»:").bold()
						 TextField("«IF !enumerationList.isEmpty»«FOR item : 0..enumerationList.length-1 »«IF enumerationList.get(item).contains(u.params.get(i).type.get.toString)»«enumerationList.get(item).substring(enumerationList.get(item).indexOf('.')+1)»«IF item+1 < enumerationList.length && enumerationList.get(item+1).contains(u.params.get(i).type.get.toString)»/«ENDIF»«ENDIF»«ENDFOR»«u.params.get(i).name.toFirstUpper»«ENDIF»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
					}.frame(width: 300, height: 30).border(Color.gray)
				
		«ELSE»		      HStack (spacing: 20) {
				        Text("«u.params.get(i).name.toFirstUpper»:").bold()
				        TextField("«u.params.get(i).name.toFirstUpper»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
				      }.frame(width: 300, height: 30).border(Color.gray)
		
		«ENDIF»«ENDFOR»
		}
		«ELSE»
		«FOR i: 0..u.params.length-1»
		«IF u.params.get(i).type.get.toString == 'Bitmap'»    Image(uiImage: self.image)
				.resizable()
				.scaledToFit()
				.frame(width: 150, height: 150, alignment: .center)
								                
			HStack (spacing: 20) {
				 Button("Pick Photo") {
				   showSheet = true
				   sourceType = .photoLibrary
				 }
				                                    
				 Button("Take Photo"){
				    showSheet = true
				    sourceType = .camera
				 }
		    }.buttonStyle(.bordered)
								                
		«ELSEIF (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int')»		      HStack (spacing: 20) {
				        Text("«u.params.get(i).name.toFirstUpper»:").bold()
				        TextField("«u.params.get(i).name.toFirstUpper»", value: $bean.«u.params.get(i).name», format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())
				      }.frame(width: 300, height: 30).border(Color.gray)
		
		«ELSEIF getValueofDataType(u.params.get(i).type.get.toString) == 'nil'»		HStack (spacing: 20) {
						 Text("«u.params.get(i).name.toFirstUpper»:").bold()
						 TextField("«IF !enumerationList.isEmpty»«FOR item : 0..enumerationList.length-1 »«IF enumerationList.get(item).contains(u.params.get(i).type.get.toString)»«enumerationList.get(item).substring(enumerationList.get(item).indexOf('.')+1)»«IF item+1 < enumerationList.length && enumerationList.get(item+1).contains(u.params.get(i).type.get.toString)»/«ENDIF»«ENDIF»«ENDFOR»«ELSE»«u.params.get(i).name.toFirstUpper»«ENDIF»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
					}.frame(width: 300, height: 30).border(Color.gray)
				
		«ELSE»		      HStack (spacing: 20) {
				        Text("«u.params.get(i).name.toFirstUpper»:").bold()
				        TextField("«u.params.get(i).name.toFirstUpper»", text: $bean.«u.params.get(i).name»).textFieldStyle(RoundedBorderTextFieldStyle())
				      }.frame(width: 300, height: 30).border(Color.gray)
		
		«ENDIF»«ENDFOR»
		«ENDIF»
		
		HStack (spacing: 20) {
				Button(action: { 
			bean = model.get«entityName»ByPK(val: objectId) ?? bean
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»			let dataDecoded = Data(base64Encoded: bean.«FOR par: u.params»«IF par.type.get.toString == 'Bitmap'»«par.name»«ENDIF»«ENDFOR», options: .ignoreUnknownCharacters)
					guard let decodedimage:UIImage = UIImage(data: dataDecoded! as Data) else { return }
					image = decodedimage«ENDIF»«ENDFOR»
				} ) { Text("Search") }
		        Button(action: { 
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»        	let img : UIImage = image
		        if img.pngData() != nil {
		        	let imageData:NSData = img.pngData()! as NSData
		        	let strBase64 = imageData.base64EncodedString(options: .lineLength64Characters)
		        	bean.«element.name» = strBase64 
		        } else { bean.«element.name» = ""}
		«ENDIF»«ENDFOR»
		        	self.model.edit«entityName»(x: «entityName»VO(x: bean))
		        } ) { Text("Edit") }
		        Button(action: { self.model.cancelEdit«entityName»() } ) { Text("Cancel") }
		      }.buttonStyle(.bordered)
		    }.padding(.top)«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'».sheet(isPresented: $showSheet) {
		    	ImagePicker(sourceType: sourceType, chosenImage: $image)
		    }«ENDIF»«ENDFOR»
		    .onAppear(perform:
		            {   objectId = model.current«entityName»?.«id» ?? "id" 
		            	model.list«entityName»()
		            })
		    	}.navigationTitle("Edit «entityName»")
		     }
		  }
		}
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
	'''
	else if (usecaseTask.contains('searchBy'))
	'''

		import SwiftUI
		
		struct «screenName»Screen: View {
		    @State var «searchBy»: «FOR element: u.params »«IF searchBy == element.name»«IF element.type.get.toString == 'Date' ||  element.type.get.toString == 'Bitmap'» String = "" «ELSE»«element.type.get» = «getValueofDataType(element.type.get.toString)»«ENDIF»«ENDIF»«ENDFOR»
		    @ObservedObject var model : ModelFacade
		    @State var bean : «u.type.get» = «u.type.get» ()		    
		    var body: some View {
		  	NavigationView { 
		      VStack(alignment: HorizontalAlignment.center, spacing: 20) {
		      	 Spacer()
		      	
				 HStack (spacing: 20) {
				  	Text("«searchBy»:").bold()
				  	Divider()
			        Picker("«entityName»", selection: $«searchBy») { 
			        	ForEach(model.current«entityName»s) { «FOR i: 0..u.params.length-1»«IF (u.params.get(i).name == searchBy && (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int'))»Text(String($0.«searchBy»))«ELSEIF u.params.get(i).name == searchBy»Text($0.«searchBy»)«ENDIF»«ENDFOR»«FOR i: 0..u.params.length-1»«IF (u.params.get(i).name == searchBy && (u.params.get(i).type.get.toString == 'Double' || u.params.get(i).type.get.toString == 'Float' || u.params.get(i).type.get.toString == 'Int'))».tag(String($0.«searchBy»))«ELSEIF u.params.get(i).name == searchBy».tag($0.«searchBy»)«ENDIF»«ENDFOR» }
			        }.pickerStyle(.menu)
			 	 }.frame(width: 300, height: 30).border(Color.gray)
		       
				HStack(spacing: 20) {
			        Button(action: { bean = self.model.searchBy«entityName»«searchBy»(val: «searchBy») } ) { Text("Search") }
			        Button(action: { self.model.cancel«uscaseName.toFirstUpper»() } ) { Text("Cancel") }
			      }.buttonStyle(.bordered)
		    
				List(bean) { instance in 
					List«entityName»RowScreen(instance: instance) }
				    
				Spacer()
			
		    }.onAppear(perform:
		    	{   «searchBy» = model.current«entityName»?.«searchBy» ?? «searchBy» 
		    		model.list«entityName»()
		    	})
		     .navigationTitle("Search by «searchBy»")
		    }
		  }
		}
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
	'''
	else if (usecaseTask.contains('add') || usecaseTask.contains('remove'))
	'''
	
	import SwiftUI
	
	struct «screenName»Screen: View { 
		@State var x :«getIDType(getID(entityName,idList),idList)» = «getValueofDataType(getIDType(getID(entityName,idList),idList))»
	  	@State var y :«getIDType(getID(entityName2,idList),idList)» = «getValueofDataType(getIDType(getID(entityName2,idList),idList))»

	  	@ObservedObject var model : ModelFacade
	
	  var body: some View {
		  	NavigationView {
		  		ScrollView {
	    VStack(spacing: 20) {
		   HStack (spacing: 20) {
			  Text("«getID(entityName,idList)»:").bold()
			  Divider()
		      Picker("«entityName»", selection: $y) { 
		      	ForEach(model.current«entityName»s) { Text($0.«getID(entityName,idList)»).tag($0.«getID(entityName,idList)»)}
		      }.pickerStyle(.menu)
		   }.frame(width: 300, height: 30).border(Color.gray)
	
		   HStack (spacing: 20) {
			  Text("«getID(entityName2,idList)»:").bold()
			  Divider()
		      Picker("«entityName2»:", selection: $x) { 
		      	ForEach(model.current«entityName2»s) { Text($0.«getID(entityName2,idList)»).tag($0.«getID(entityName2,idList)»)}
		      }.pickerStyle(.menu)
		   }.frame(width: 300, height: 30).border(Color.gray)
	
	      HStack(spacing: 20) {
	        Button(action: { self.model.«uscaseName.toFirstLower»(x: x, y: y) } ) { Text("«IF usecaseTask.contains('add')»Add«ELSE»Remove«ENDIF»") }
	        Button(action: { self.model.cancel«uscaseName.toFirstUpper»() } ) { Text("Cancel") }
	      }.buttonStyle(.bordered)
	    }.padding(.top).onAppear(perform: 
	                {
	                	model.list«entityName»()
	                	model.list«entityName2»()
	                  y = model.current«entityName»?.«getID(entityName,idList)» ?? "id"
	                  x = model.current«entityName2»?.«getID(entityName2,idList)» ?? "id"})
	     }.navigationTitle("«uscaseName.toFirstLower»")
	    }
	  }
	}
	'''
	else if (usecaseTask.contains('classify'))
	'''
	«FOR item: u.usecaseBodyElement»
		«IF item instanceof MachineLearning»
		«IF item.type.toString == 'image'»
		
		import SwiftUI
		
		struct «screenName»Screen: View {
		    @State var objectId: «getIDType(id,idList)» = «getValueofDataType(getIDType(id,idList))»
		    @ObservedObject var model : ModelFacade
		    
		    @State var result : String = ""
		    
		    var body: some View {
		  	NavigationView {
		  		ScrollView {
		        VStack {
		            HStack (spacing: 20) {
		             	Text("«id»:").bold()
		             	Divider()
		                Picker("Select a object", selection: $objectId) {
		                  ForEach(model.current«entityName»s) { Text($0.«id»).tag($0.«id») }
		                }.pickerStyle(.menu)
		            }.frame(width: 300, height: 30).border(Color.gray)

		            VStack (spacing: 20) {
		             	Text("Result:").bold()
		                Text("\(result)")
		            }.frame(width: 300, height: 60).border(Color.gray)
		                
		            HStack (spacing: 20) {
		                Button(action: {result = self.model.«u.name»(x: objectId) } ) { Text("Classify") }
						Button(action: {self.model.cancel«u.name.toFirstUpper»() } ) { Text("Cancel") }
				    }.buttonStyle(.bordered)
		                        
		        }.onAppear(perform:
		        	{ objectId = model.current«entityName»?.«id» ?? "id" 
		        	  model.list«entityName»()
		        	})
		         }.navigationTitle("«uscaseName.toFirstLower»")
		        }
		      }
		    }
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
		
		«ELSEIF item.type.toString == 'numData'»«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»
		import Foundation
		import SwiftUI
		
		struct «screenName»Screen: View {
		    @State var objectId: «getIDType(getID(entityName,idList),idList)» = «getValueofDataType(getIDType(getID(entityName,idList),idList))»
		    @ObservedObject var model : ModelFacade
		    
		    @State var result = ""
		
		    var body: some View {
		  	NavigationView {
		  		ScrollView {
		        VStack {
		             HStack (spacing: 20) {
		             	Text("«id»:").bold()
		             	Divider()
		                Picker("Select a object", selection: $objectId) {
		                  ForEach(model.current«entityName»s) { Text($0.id).tag($0.id) }
		                }.pickerStyle(.menu)
		             }.frame(width: 300, height: 30).border(Color.gray)
		                        
		             VStack (spacing: 20) {
		             	Text("Result:").bold()
		                Text("\(result)")
		             }.frame(width: 300, height: 60).border(Color.gray)
		             
		             HStack (spacing: 20) {
		                Button(action: { result = self.model.«u.name»(x: objectId) } ) { Text("Classify") }
						Button(action: {self.model.cancel«u.name.toFirstUpper»() } ) { Text("Cancel") }
				     }.buttonStyle(.bordered)
		        }.onAppear(perform:
		        	{ objectId = model.current«entityName»?.«id» ?? "id" 
		        	  model.list«entityName»()
		        	})
		        }.navigationTitle("«uscaseName.toFirstLower»")
		      }
		    }
		}
		
		struct «screenName»Screen_Previews: PreviewProvider {
		    static var previews: some View {
		        «screenName»Screen(model: ModelFacade.getInstance())
		    }
		}
		
		«ENDIF»«ENDFOR»
		«ELSEIF item.type.toString == 'sensorData'»«FOR element : u.usecaseBodyElement»
				«IF element instanceof MachineLearning»
	import SwiftUI
	import CoreMotion
	
	struct «screenName»Screen: View {
	    
	    @ObservedObject var model : ModelFacade
	    
	    var body: some View {
		  	NavigationView {
		  		ScrollView {
	        VStack{
	«IF usecaseTask.contains('accelerometer')»        	HStack (spacing: 20) {
	            Text("Accelemeter:").bold()
				VStack {
		            Text("x: \(model.xAccelerometer)")
		            Text("y: \(model.yAccelerometer)")
		            Text("z: \(model.zAccelerometer)")
		        }
	            }.frame(width: 250, height: 90).border(Color.gray)
	            
	            HStack (spacing: 20) {
	                Text("Result:").bold()
	                Text("\(model.resultAccelerometer)")
	            }.frame(width: 250, height: 60).border(Color.gray)
	     
	«ENDIF»

	        }.onAppear {
	«IF getTask(u).contains('accelerometer')»	            self.model.getAccelerometer«uscaseName.toFirstLower»()
	«ENDIF»
	        }
	       }.navigationTitle("«uscaseName.toFirstLower»")
	      }
	    }
	}
	
	struct «screenName»Screen_Previews: PreviewProvider {
	    static var previews: some View {
	        «screenName»Screen(model: ModelFacade.getInstance())
	    }
	}
	
		«ENDIF»«ENDFOR»
	«ENDIF»
	«ENDIF»
	«ENDFOR»
	'''
	else if (usecaseTask.contains('accelerometer') || usecaseTask.contains('step_counter'))
	'''
	import SwiftUI
	import CoreMotion
	
	struct «screenName»Screen: View {
	    
	    @ObservedObject var model : ModelFacade
	    
	    var body: some View {
		  	NavigationView {
		  		ScrollView {
	        VStack{
	«IF usecaseTask.contains('accelerometer')»        	HStack (spacing: 20) {
	        	Text("Accelerometer:").bold()
				VStack{
		            Text("x: \(model.xAccelerometer)")
		            Text("y: \(model.yAccelerometer)")
		            Text("z: \(model.zAccelerometer)")
		        }
	            }.frame(width: 300, height: 30).border(Color.gray)
	«ELSEIF usecaseTask.contains('step_counter')»                 HStack (spacing: 20) {
						 Text("Number of steps:").bold()
			             Text("\(model.resultStepCounter)")
			         }.frame(width: 300, height: 30).border(Color.gray)       
	«ENDIF»

	        }.onAppear {
	«IF usecaseTask.contains('accelerometer')»	            self.model.getAccelerometer()
	«ELSEIF usecaseTask.contains('step_counter')»	            self.model.getStepCounter()
	«ENDIF»
	        }
		  }.navigationTitle("«u.name»")
		}
	  }
	}
	
	struct «screenName»Screen_Previews: PreviewProvider {
	    static var previews: some View {
	        «screenName»Screen(model: ModelFacade.getInstance())
	    }
	}
	
	'''
	else if (usecaseTask.contains('circleProgressBar'))
	'''
	import SwiftUI
	
	struct «screenName»Screen: View {
	    @ObservedObject var model : ModelFacade
	    
		@State var «u.name»Bean : «u.name.toFirstUpper»VO = «u.name.toFirstUpper»VO()
		@State var «u.name»Result «IF u.type !== null»: «u.type.get» = «u.type.get.toString.getValueofDataType»«ENDIF»
	«FOR element: u.usecaseBodyElement» «IF element instanceof ExtendedBy »«IF (extendedBy = !extendedBy)»		@State var «element.extendby.fullyQualifiedName.lastSegment»Bean : «element.extendby.fullyQualifiedName.lastSegment»VO = «element.extendby.fullyQualifiedName.lastSegment»VO()
		@State var «element.extendby.fullyQualifiedName.lastSegment»Result «IF u.type !== null»: «u.type.get» = «u.type.get.toString.getValueofDataType»«ENDIF»
	«ENDIF»«ENDIF»«ENDFOR»
	    	    
	    var body: some View {
		  	NavigationView {
		  		ScrollView {
			VStack {
	                   
	«FOR element: u.params»«IF element instanceof ParameterDeclaration»«IF element.type instanceof DataType»	       HStack(spacing: 20) {
		          Text("«element.name.toFirstUpper»:").bold()
	«IF element.type.get.toString == "Double" ||  element.type.get.toString == "Float" ||  element.type.get.toString == "Int"»	          TextField("«element.name.toFirstUpper»:", value: $«u.name»Bean.«element.name.toFirstLower», format: .number).textFieldStyle(RoundedBorderTextFieldStyle())
		                  .keyboardType(.decimalPad)
		          }.frame(width: 300, height: 30).border(Color.gray)
	«ELSE»		  TextField("«element.name.toFirstUpper»", text: $«u.name»Bean.«element.name.toFirstLower»).textFieldStyle(RoundedBorderTextFieldStyle())
		          }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ELSEIF element.type.ref instanceof Enumeration »		       HStack (spacing: 20) {
				  Text("«element.name.toFirstUpper»:").bold()
				  Divider()
				  Picker("«element.name.toFirstUpper»", selection: $«u.name»Bean.«element.name.toFirstLower») {
				  	ForEach( «element.type.ref.get».allCases, id:\.self) { item in
				  		Text("\(item.rawValue)").tag(item.rawValue)
				  	}
				  }.pickerStyle(.menu)
			      }.frame(width: 300, height: 30).border(Color.gray)
	«ELSEIF element.type.ref instanceof Class»		       HStack (spacing: 20) {
			       Text("«element.name.toFirstUpper»:").bold()
			       Divider()
			       Picker("«element.name.toFirstUpper»", selection: $«u.name»Bean.«element.name.toFirstLower») { ForEach(model.current«element.type.ref.fullyQualifiedName.lastSegment»s) { Text($0.«getID(element.type.ref.fullyQualifiedName.lastSegment, idList)»).tag($0.«getID(element.type.ref.fullyQualifiedName.lastSegment, idList)») } 
			       }.pickerStyle(.menu)
			       }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ENDIF»«ENDFOR»	      
		       HStack (spacing: 20){
		           Text("Result:").bold()
		           Text(String(«IF u.type.get.toString == 'Double' || u.type.get.toString == 'Float' »format: "%.2f", «ENDIF»«u.name»Result))
		       }.frame(width: 300, height: 60).border(Color.gray)
		                    
		HStack (spacing: 20){
		           Button(action: { «u.name»Result = self.model.«u.name.toFirstLower»(x: «u.name»Bean«FOR par: u.params»«IF par.type instanceof DataType», «par.name»: «u.name»Bean.«par.name»«ENDIF»«ENDFOR») }) { Text("OK")}
		                        
		           Button(action: { self.model.cancel«u.name.toFirstUpper»() }) { Text("Cancel") }
		       }.buttonStyle(.bordered)
		       
	            ZStack  (alignment: .center) {
	                Circle()
	                    .stroke(lineWidth: 20.0)
	                    .opacity(0.3)
	                    .foregroundColor(Color.green)
	               
	                Circle()
	                    .trim(from: 0.0, to:  «u.name»Result/100)
	                    .stroke(style: StrokeStyle(lineWidth: 20.0, lineCap: .round, lineJoin: .round))
	                    .foregroundColor(Color.green)
	                    .rotationEffect(Angle(degrees: 270.0))
	                
	                if ( «u.name»Result/100 > 1.0) {
	                    Circle()
	                        .trim(from: 0, to: «u.name»Result/100 - floor( «u.name»Result/100))
	                        .stroke(
	                            Color.red,
	                            style: StrokeStyle(lineWidth: 20, lineCap: .round))
	                        .rotationEffect (Angle (degrees: -90))
	                }
	
	                VStack{
	                    Text(String(format: "%.0f %%", «u.name»Result))
	                        .font(.largeTitle)
	                        .bold()
	                }
	            }//z
	            .frame(width: 150.0, height: 150.0)
	            .padding(40.0)
	        }//v
			.onAppear() {
	«FOR par: u.params»«IF par.type.ref !== null && par.type.ref instanceof Class»	        model.load«par.type.ref.get»()
				«u.name»Bean.«par.name.toFirstLower» = model.current«par.type.ref.get»?.«getID(par.type.ref.fullyQualifiedName.lastSegment, idList)» ?? "«getID(par.type.ref.fullyQualifiedName.lastSegment, idList)»"
	«ENDIF»«ENDFOR»
			}
	        }.navigationTitle("«u.name»")
	      }
	    }
	}
	
	struct «screenName»Screen_Previews: PreviewProvider {
	    static var previews: some View {
	        «screenName»Screen(model: ModelFacade.getInstance())
	    }
	}
	
	'''
	else
	'''
	import SwiftUI

	struct «screenName»Screen: View {
		
		@State var «u.name»Bean : «u.name.toFirstUpper»VO = «u.name.toFirstUpper»VO()
		@State var «u.name»Result «IF u.type !== null»: «u.type.get» = «u.type.get.toString.getValueofDataType»«ENDIF»
	«FOR element: u.usecaseBodyElement»«IF element instanceof ExtendedBy »«IF (extendedBy = !extendedBy)»		@State var «element.extendby.fullyQualifiedName.lastSegment»Bean : «element.extendby.fullyQualifiedName.lastSegment»VO = «element.extendby.fullyQualifiedName.lastSegment»VO()
		@State var «element.extendby.fullyQualifiedName.lastSegment»Result «IF u.type !== null»: «u.type.get» = «u.type.get.toString.getValueofDataType»«ENDIF»
	«ENDIF»«ENDIF»«ENDFOR»
		
	«FOR i: 0..u.usecaseBodyElement.length-1»«IF u.usecaseBodyElement.get(i) instanceof Precondition»		@State var isShowingAlert«i» = false«ENDIF»
	«ENDFOR»
		@ObservedObject var model : ModelFacade
		
		var body: some View {
		  	NavigationView {
		  		ScrollView {
			VStack {
	                   
	«FOR element: u.params»«IF element instanceof ParameterDeclaration»«IF element.type instanceof DataType»	       HStack (spacing: 20) {
		          Text("«element.name.toFirstUpper»:").bold()
	«IF element.type.get.toString == "Double" ||  element.type.get.toString == "Float" ||  element.type.get.toString == "Int"»	          TextField("«element.name.toFirstUpper»:", value: $«u.name»Bean.«element.name.toFirstLower», format: .number).textFieldStyle(RoundedBorderTextFieldStyle())
		                  .keyboardType(.decimalPad)
		          }.frame(width: 300, height: 30).border(Color.gray)
	«ELSE»		  TextField("«element.name.toFirstUpper»", text: $«u.name»Bean.«element.name.toFirstLower»).textFieldStyle(RoundedBorderTextFieldStyle())
		          }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ELSEIF element.type.ref instanceof Enumeration »		       HStack (spacing: 20) {
				  Text("«element.name.toFirstUpper»:").bold()
				  Divider()
				  Picker("«element.name.toFirstUpper»", selection: $«u.name»Bean.«element.name.toFirstLower») {
				  	ForEach( «element.type.ref.get».allCases, id:\.self) { item in
				  		Text("\(item.rawValue)").tag(item.rawValue)
				  	}                       
				  }.pickerStyle(.menu)
			       }.frame(width: 300, height: 30).border(Color.gray)
	«ELSEIF element.type.ref instanceof Class»		       HStack (spacing: 20) {
			       Text("«element.name.toFirstUpper»:").bold()
			       Divider()
			       Picker("«element.name.toFirstUpper»", selection: $«u.name»Bean.«element.name.toFirstLower») { ForEach(model.current«element.type.ref.fullyQualifiedName.lastSegment»s) { Text($0.«getID(element.type.ref.fullyQualifiedName.lastSegment, idList)»).tag($0.«getID(element.type.ref.fullyQualifiedName.lastSegment, idList)») } 
			       }.pickerStyle(.menu)
			       }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ENDIF»«ENDFOR»
	«FOR element: u.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»	       HStack (spacing: 20) {
		          Text("«element.name.toFirstUpper»:").bold()
	«IF element.type.get.toString == "Double" ||  element.type.get.toString == "Float" ||  element.type.get.toString == "Int"»	          TextField("«element.name.toFirstUpper»:", value: $«u.name»Bean.«element.name.toFirstLower», format: .number).textFieldStyle(RoundedBorderTextFieldStyle())
		                  .keyboardType(.decimalPad)
		          }.frame(width: 300, height: 30).border(Color.gray)
	«ELSE»		  TextField("«element.name.toFirstUpper»", text: $«u.name»Bean.«element.name.toFirstLower»).textFieldStyle(RoundedBorderTextFieldStyle())
		          }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ELSEIF element.type.ref instanceof Enumeration »		       HStack (spacing: 20) {
				  Text("«element.name.toFirstUpper»:").bold()
				  Divider()
				  Picker("«element.name.toFirstUpper»", selection: $«u.name»Bean.«element.name.toFirstLower») {
				  	ForEach( «element.type.ref.get».allCases, id:\.self) { item in
				  		Text("\(item.rawValue)").tag(item.rawValue)
				  	}                       
				  }.pickerStyle(.menu)
			       }.frame(width: 300, height: 30).border(Color.gray)
	«ELSEIF element.type.ref instanceof Class»		       HStack (spacing: 20) {
			       Text("«element.name.toFirstUpper»:").bold()
			       Divider()
			       Picker("«element.name.toFirstUpper»", selection: $«u.name»Bean.«element.name.toFirstLower») { ForEach(model.current«element.type.ref.fullyQualifiedName.lastSegment»s) { Text($0.«getID(element.type.ref.fullyQualifiedName.lastSegment, idList)»).tag($0.«getID(element.type.ref.fullyQualifiedName.lastSegment, idList)») } 
			       }.pickerStyle(.menu)
			       }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ENDIF»«ENDFOR»	

		       HStack (spacing: 20) {
		           Text("Result:").bold()
		           Text(String(«IF u.type.get.toString == 'Double' || u.type.get.toString == 'Float'»format: "%.2f", «ENDIF»«u.name»Result))
		       }.frame(width: 300, height: 60).border(Color.gray) 
		                      
			   HStack (spacing: 20) {
		          Button(action: { 
		          	«u.name»Result = self.model.«u.name.toFirstLower»(x: «u.name»Bean«FOR par: u.params»«IF par.type instanceof DataType», «par.name»: «u.name»Bean.«par.name»«ENDIF»«ENDFOR») 
	«FOR i: 0..u.usecaseBodyElement.length-1»«IF u.usecaseBodyElement.get(i) instanceof Precondition && !enter»«change(enter)»	          	if «u.name»Bean.is«u.name.toFirstUpper»Error() { 
	«FOR x: 0..u.usecaseBodyElement.length-1»«IF u.usecaseBodyElement.get(x) instanceof Precondition»	               isShowingAlert«x» = true
	«ENDIF»
	«ENDFOR»
	}«ENDIF»
	«ENDFOR»
		          }) { Text("OK")}
		                        
		          Button(action: { self.model.cancel«u.name.toFirstUpper»() }) { Text("Cancel") }
		       }.buttonStyle(.bordered)
		           
		}.onAppear() {
			//onAppear
	«FOR par: u.params»«IF par.type.ref !== null && par.type.ref instanceof Class»	        model.load«par.type.ref.get»()
					«u.name»Bean.«par.name.toFirstLower» = model.current«par.type.ref.get»?.«getID(par.type.ref.fullyQualifiedName.lastSegment, idList)» ?? "«getID(par.type.ref.fullyQualifiedName.lastSegment, idList)»"
	«ENDIF»«ENDFOR»
		    }«FOR i: 0..u.usecaseBodyElement.length-1»«IF u.usecaseBodyElement.get(i)  instanceof Precondition»	        .alert("Error", isPresented: $isShowingAlert«i») {
		    	Button("Ok", role: .cancel) { 
		    	//ok
		    }
		     } message: { ForEach (computeBMIBean.errorList, id:\.self) { item in Text("\(item)")} }«ENDIF»
	«ENDFOR»
		  }.navigationTitle("«u.name»")
		}
	  }
	}
	
	struct «screenName»Screen_Previews: PreviewProvider {
	    static var previews: some View {
	        «screenName»Screen(model: ModelFacade.getInstance())
	    }
	}
	
		'''
	}
	
	def String generateListRowScreenSwift (Usecase u, List<String> idList, List<String> allClassParameterList) {
	var uscaseName = u.name.toFirstUpper
		var entityName = getEntity(u)
		var id = getID(entityName, idList)
		var parameterList = getParameterList (entityName, allClassParameterList)
		'''
		
		import SwiftUI
		
		struct List«entityName»RowScreen: View {
		    
		    var instance : «entityName»VO
		    @ObservedObject var model : ModelFacade = ModelFacade.getInstance()
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»    @State var image = UIImage()
		«ENDIF»«ENDFOR»
		
		      var body: some View { 
		      	ScrollView {
		«IF parameterList.length > 7»
		    VStack {
		        HStack  {
		«FOR i: 0..(parameterList.length/2)»«IF parameterList.get(i).substring(parameterList.get(i).indexOf('.')+1) == 'Bitmap'»			Image(uiImage: self.image)
						.resizable()
						.scaledToFit()
						.frame(width: 50, height: 50, alignment: .center)
										                
		«ELSE»          Text(String(instance.«parameterList.get(i).substring(0,parameterList.get(i).indexOf('.'))»))«IF parameterList.get(i).substring(0,parameterList.get(i).indexOf('.')) == id».bold()«ENDIF»
		«ENDIF»
		«ENDFOR»
			    }
		        HStack {
		«FOR i: (parameterList.length/2)+1..parameterList.length-1»«IF parameterList.get(i).substring(parameterList.get(i).indexOf('.')+1) == 'Bitmap'»			  Image(uiImage: self.image)
						.resizable()
						.scaledToFit()
						.frame(width: 50, height: 50, alignment: .center)
										                
		«ELSE»          Text(String(«IF u.type.get.toString == 'Double' || u.type.get.toString == 'Float'»format: "%.2f", «ENDIF»instance.«parameterList.get(i).substring(0,parameterList.get(i).indexOf('.'))»))«IF parameterList.get(i).substring(0,parameterList.get(i).indexOf('.')) == id».bold()«ENDIF»
		«ENDIF»
		«ENDFOR»
		        }
		}.onAppear()
		«ELSE»
		    HStack  {
		«FOR element: parameterList»«IF element.substring(element.indexOf('.')+1) == 'Bitmap'»			Image(uiImage: self.image)
						.resizable()
						.scaledToFit()
						.frame(width: 50, height: 50, alignment: .center)
										                
		«ELSE»          Text(String(«IF u.type.get.toString == 'Double' || u.type.get.toString == 'Float'»format: "%.2f", «ENDIF»instance.«element.substring(0,element.indexOf('.'))»))«IF element.substring(0,element.indexOf('.')) == id».bold()«ENDIF»
		«ENDIF»«ENDFOR»
		    }.onAppear()
		«ENDIF»
		          { model.setSelected«entityName»(x: instance) 
		«FOR element: u.params»«IF element.type.get.toString == 'Bitmap'»            let dataDecoded = Data(base64Encoded: instance.«element.name», options: .ignoreUnknownCharacters)
		            guard let decodedimage:UIImage = UIImage(data: dataDecoded! as Data) else { return }
		            image = decodedimage
		«ENDIF»«ENDFOR»
		          }
		        }
		      }
		    }
		
		    struct List«entityName»RowScreen_Previews: PreviewProvider {
		      static var previews: some View {
		        List«entityName»RowScreen(instance: «entityName»VO(x: «entityName.toFirstLower»AllInstances[0]))
		      }
		    }
		
		'''
	}
	
	def String generateUseCaseSingleScreenSwift(List<Usecase> usecase, String usecaseName, List<String> enumerationList) {
	'''
	
	import SwiftUI
	
	struct «usecaseName»Screen: View {
	    
	    @StateObject var model : ModelFacade
	
	«FOR use: usecase»    @StateObject var «use.name»Bean : «use.name.toFirstLower»VO = «use.name.toFirstLower»VO()
	«ENDFOR»
		
	    var body: some View {
	           NavigationView {
	                 ScrollView {
	                       VStack {
	«FOR use: usecase»                        GroupBox (
				                        label: Text("«use.name»")
				                        ) {«FOR element: use.params»«IF element instanceof ParameterDeclaration»
	«IF element.type.ref instanceof Enumeration || element.type.ref instanceof Class»	                HStack (spacing: 20) {
				  Text("«element.name.toFirstUpper»:").bold()
				  Divider()
			      Picker("«element.name.toFirstUpper»", selection: $«use.name»Bean.«element.name.toFirstLower») {
				  	ForEach( «element.type.ref.get».allCases, id:\.self) { item in
				  		Text("\(item.rawValue)").tag(item.rawValue)
				  	}                     
			      }.pickerStyle(.menu)
			     }.frame(width: 300, height: 30).border(Color.gray)
		                    
	«ELSEIF  element.type instanceof DataType && (element.type.get.toString == "Double" ||  element.type.get.toString == "Float" ||  element.type.get.toString == "Int")»                        HStack (spacing: 20) {
		                                Text("«element.name.toFirstUpper»:").bold()
		                                TextField(«element.name.toFirstUpper»", value: $«use.name»Bean.«use.name.toFirstLower», format: .number).textFieldStyle(RoundedBorderTextFieldStyle())
		                                            .keyboardType(.decimalPad)
		                                }.frame(width: 300, height: 30).border(Color.gray)
		                    
	«ELSEIF  element.type instanceof DataType && element.type.get.toString == "String"»	                        HStack (spacing: 20) {
			                                 Text("«element.name.toFirstUpper»:").bold()
			                                 TextField("«element.name.toFirstUpper»:", text: $«use.name»Bean.«use.name.toFirstLower»).textFieldStyle(RoundedBorderTextFieldStyle())
			                                }.frame(width: 300, height: 30).border(Color.gray)
	«ENDIF»
	«ENDIF»
	«ENDFOR»
	HStack (spacing: 20) {
		                    Button {
				                 «use.name»Bean.«use.name»Result = self.model.«use.name»(x: «use.name»Bean)
				                   } label: {
				                 Text("«use.name»")
				                       .font(.title3)
				                       .fontWeight(.semibold)
				                       .frame(width: 120, height: 40)
				                       .foregroundColor(.white)
				                       .background(Color.gray)
				                       .cornerRadius(10)
				                            }.padding()
				                                               
				            Button {
				                 self.model.cancel(x: «use.name»Bean)
				                  } label: {
				                 Text("Cancel")
				                       .font(.title3)
				                       .fontWeight(.semibold)
				                       .frame(width: 120, height: 40)
				                       .foregroundColor(.white)
				                       .background(Color.gray)
				                       .cornerRadius(10)
				                            }.padding()
				      }
				            HStack (spacing: 20) {  
				            Text("Result:").bold()          
				            Text("\(«use.name»Bean.«use.name»Result, specifier: "%.4f")").bold()
				            }.frame(width: 300, height: 60).border(Color.gray)
				           }
				        }
				                     
	«ENDFOR»
				}
	     	}.navigationTitle("«usecaseName»")
	     }
	   }
	}
	
	struct «usecaseName»Screen_Previews: PreviewProvider {
	    static var previews: some View {
	        «usecaseName»Screen (model: ModelFacade.getInstance())
	    }
	}
	
	
	'''
	}
	
	def String change(Boolean statement){
		if (statement == false)
		enter = true
		else 
		enter = false
		return ""
	}
	
	
}
