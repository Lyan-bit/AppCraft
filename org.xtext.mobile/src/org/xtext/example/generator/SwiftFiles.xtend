package org.xtext.example.generator

import java.util.List
import com.google.inject.Inject
import org.xtext.example.mobile.MachineLearning

class SwiftFiles {
	
	@Inject extension SwiftClassifierElements 
	@Inject extension MobileExpressionsInterpreterSwift 

/**
 *    
 * Podfile
 * 
 */	

	def String generatePodfileSwift (String theme, int num, String mlTask) {
		'''
		# Uncomment the next line to define a global platform for your project
		# platform :ios, '9.0'
		
		target '«theme»' do
		  # Comment the next line if you don't want to use dynamic frameworks
		  use_frameworks!
		
		«IF num > 0»  # Pods for «theme»
		    pod 'Firebase/Auth'
		    pod 'Firebase/Database'
		
		«ENDIF»
		«IF mlTask != ""»  #use_frameworks!
		  # Pods for «theme»
		    pod 'TensorFlowLiteSwift'
		        
		«ENDIF»
		  #To install from Terminal use:
		  #arch -x86_64 pod install
		end
		
		''' 
	}
	
/**
 *    
 * Generate SceneDelegateSwift
 * 
 */	

	def String generateSceneDelegateSwift () {
		'''
		import UIKit
		import SwiftUI
		
		class SceneDelegate: UIResponder, UIWindowSceneDelegate { 
		
		    var window: UIWindow?
		
		
		    func scene(_ scene: UIScene, willConnectTo session: UISceneSession, options connectionOptions: UIScene.ConnectionOptions) {
		        // Use this method to optionally configure and attach the UIWindow `window` to the provided UIWindowScene `scene`.
		        // If using a storyboard, the `window` property will automatically be initialized and attached to the scene.
		        // This delegate does not imply the connecting scene or session are new (see `application:configurationForConnectingSceneSession` instead).
				if let windowScene = scene as? UIWindowScene { 
					let window = UIWindow(windowScene: windowScene)
				    window.rootViewController = UIHostingController(rootView: ContentView(model: ModelFacade.getInstance()))
				    self.window = window
				    window.makeKeyAndVisible()
				 }
		    }
		
		    func sceneDidDisconnect(_ scene: UIScene) {
		        // Called as the scene is being released by the system.
		        // This occurs shortly after the scene enters the background, or when its session is discarded.
		        // Release any resources associated with this scene that can be re-created the next time the scene connects.
		        // The scene may re-connect later, as its session was not necessarily discarded (see `application:didDiscardSceneSessions` instead).
		    }
		
		    func sceneDidBecomeActive(_ scene: UIScene) {
		        // Called when the scene has moved from an inactive state to an active state.
		        // Use this method to restart any tasks that were paused (or not yet started) when the scene was inactive.
		    }
		
		    func sceneWillResignActive(_ scene: UIScene) {
		        // Called when the scene will move from an active state to an inactive state.
		        // This may occur due to temporary interruptions (ex. an incoming phone call).
		    }
		
		    func sceneWillEnterForeground(_ scene: UIScene) {
		        // Called as the scene transitions from the background to the foreground.
		        // Use this method to undo the changes made on entering the background.
		    }
		
		    func sceneDidEnterBackground(_ scene: UIScene) {
		        // Called as the scene transitions from the foreground to the background.
		        // Use this method to save data, release shared resources, and store enough scene-specific state information
		        // to restore the scene back to its current state.
		    }
		
		
		}
		
		
		'''
	}
	
/**
 *    
 * Generate AppDelegateClassSwift
 * 
 */	

	def String generateAppDelegateClassSwift (List<String> classNameCloud) {
		'''
		import UIKit
		import Firebase
		
		@main
		class AppDelegate: UIResponder, UIApplicationDelegate {
		
		    func application(_ application: UIApplication, didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]?) -> Bool {
		        // Override point for customization after application launch.
		«IF classNameCloud.length > 0»        FirebaseApp.configure()«ENDIF»
		        return true
		    }
		
		    // MARK: UISceneSession Lifecycle
		
		    func applicationWillTerminate(_ application: UIApplication) { }
		    
		    func application(_ application: UIApplication, configurationForConnecting connectingSceneSession: UISceneSession, options: UIScene.ConnectionOptions) -> UISceneConfiguration {
		        // Called when a new scene session is being created.
		        // Use this method to select a configuration to create the new scene with.
		        return UISceneConfiguration(name: "Default Configuration", sessionRole: connectingSceneSession.role)
		    }
		
		    func application(_ application: UIApplication, didDiscardSceneSessions sceneSessions: Set<UISceneSession>) {
		        // Called when the user discards a scene session.
		        // If any sessions were discarded while the application was not running, this will be called shortly after application:didFinishLaunchingWithOptions.
		        // Use this method to release any resources that were specific to the discarded scenes, as they will not return.
		    }
		
		
		}
		
		
		'''
	}

/**
 *    
 * File Accessor Class
 * 
 */
 
	def String generateFileAccessorClassSwift (String appName) {
		'''
		import Foundation
		import Darwin
		
		class FileAccessor
		{
		  init() { 
		  	//init
		  }
		
		  static func createFile(filename : String) 
		  { let fm = FileManager.default
		    do
		    { let path = try fm.url(for: .documentDirectory, in: .allDomainsMask, appropriateFor: nil, create: false)
		      let furl = path.appendingPathComponent(filename)
		      try "".write(to: furl, atomically: true, encoding: .utf8)
		    }
		    catch { print("Unable to create file " + filename); }
		  }
		
		  static func fileExists(filename : String) -> Bool 
		  { let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask) 
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename)
		    var pathtext : String = ""
		    do
		    { pathtext =
		        try String(contentsOf: path, encoding: .utf8)
		    }
		    catch { return false }
		    return filemgr.fileExists(atPath: pathtext) 
		  }
		
		  static func fileExistsAbsolutePath(filename : String) -> Bool 
		  { let filemgr = FileManager.default
		    return filemgr.fileExists(atPath: filename) 
		  }
		
		  static func fileIsWritable(filename : String) -> Bool
		  { let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask) 
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename)
		    var pathtext : String = ""
		    do
		    { pathtext =
		        try String(contentsOf: path, encoding: .utf8)
		    }
		    catch { return false }
		    return filemgr.isWritableFile(atPath: pathtext) 
		  }
		
		  static func deleteFile(filename : String) -> String
		  { let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask) 
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename) 
		    var pathtext : String = ""
		    do
		    { pathtext =
		        try String(contentsOf: path, encoding: .utf8)
		    }
		    catch { return "ERROR in filename" }
		    do 
		    { try filemgr.removeItem(atPath: pathtext) 
		      return "Success" 
		    } 
		    catch let error 
		    { return "Error: " + error.localizedDescription }
		  }
		  
		  static func readFile(filename : String) -> [String]
		  { var res : [String] = [String]()
		    let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask) 
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename)
		    do
		    { let text = 
		          try String(contentsOf: path, encoding: .utf8)
		      res = Ocl.toLineSequence(str: text)
		      return res
		    }
		    catch { return res } 
		  }
		  
		  static func writeFile(filename : String, contents : [String])
		  { var text : String = ""
		    let filemgr = FileManager.default
		    let dirPaths = filemgr.urls(for: .documentDirectory, in: .userDomainMask) 
		    let docsDir = dirPaths[0]
		    let path = docsDir.appendingPathComponent(filename)
		    for s in contents
		    { text = text + s + "\n" } 
		
		    do
		    { let pathtext =
		          try String(contentsOf: path, encoding: .utf8)
		
		      let file: FileHandle? = FileHandle(forUpdatingAtPath: pathtext) 
		      if file != nil 
		      { let data = (text as NSString).data(using: String.Encoding.utf8.rawValue)
		        file?.write(data!) 
		        file?.closeFile() 
		      }
		    }
		    catch { return }
		  }
		}

		'''
	}


	
/**
 *    
 * Firebase Database Class
 * 
 */
 
	def String generateFirebaseDBClassSwift (String appName, List<String> classNameCloud, List<String> idList) {
		'''
		import UIKit
		import FirebaseAuth
		import FirebaseDatabase
		
		class FirebaseDB
		{ static var instance : FirebaseDB? = nil
		  var database : DatabaseReference? = nil
		
		  static func getInstance() -> FirebaseDB
		  { if instance == nil
		    { instance = FirebaseDB() }
		    return instance!
		  }
		
		  init() {
			  //cloud database link
		      connectByURL("base url for the data source")
		  }
		
		  func connectByURL(_ url: String)
		  { self.database = Database.database(url: url).reference()
		    if self.database == nil
		    { print("Invalid database url")
		      return
		    }
		«FOR className: classNameCloud»    self.database?.child("«className.toFirstLower»s").observe(.value,
		      with:
		      { (change) in
		        var keys : [String] = [String]()
		        if let d = change.value as? [String : AnyObject]
		        { for (_,v) in d.enumerated()
		          { let einst = v.1 as! [String : AnyObject]
		            let ex : «className»? = «className»DAO.parseJSON(obj: einst)
		            keys.append(ex!.«getID(className, idList)»)
		          }
		        }
		        var runtime«className.toFirstLower»s : [«className»] = [«className»]()
		        runtime«className.toFirstLower»s.append(contentsOf: «className.toFirstLower»AllInstances)
		
		        for (_,obj) in runtime«className.toFirstLower»s.enumerated()
		        { if keys.contains(obj.«getID(className, idList)») {
		        	//check
		        }
		          else
		          { kill«className»(key: obj.«getID(className, idList)») }
		        }
		      })
		«ENDFOR»
		  }
		
		«FOR className: classNameCloud»
		  func persist«className»(x: «className»)
		  { let evo = «className»DAO.writeJSON(x: x) 
		    if let newChild = self.database?.child("«className.toFirstLower»s").child(x.«getID(className, idList)»)
		    { newChild.setValue(evo) }
		  }
		  
		  func delete«className»(x: «className»)
		  { if let oldChild = self.database?.child("«className.toFirstLower»s").child(x.«getID(className, idList)»)
		    { oldChild.removeValue() }
		  }
		  
		«ENDFOR»
		}
		'''
	}
	

	def String generateImageModelParserSwift(String appName, MachineLearning ml) {
	'''
	// Copyright 2019 The TensorFlow Authors. All Rights Reserved.
	//
	// Licensed under the Apache License, Version 2.0 (the "License");
	// you may not use this file except in compliance with the License.
	// You may obtain a copy of the License at
	//
	//    http://www.apache.org/licenses/LICENSE-2.0
	//
	// Unless required by applicable law or agreed to in writing, software
	// distributed under the License is distributed on an "AS IS" BASIS,
	// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
	// See the License for the specific language governing permissions and
	// limitations under the License.
	
	import CoreImage
	import TensorFlowLite
	import UIKit
	
	
	/// An inference from invoking the `Interpreter`.
	struct Inference {
	  let confidence: Float
	  let label: String
	}
	
	/// Information about a model file or labels file.
	typealias FileInfo = (name: String, extension: String)
	
	/// Information about the MobileNet model.
	enum ModelFile {
	  static let modelInfo: FileInfo = (name: "«ml.modelName»", extension: "tflite")
	}
	
	/// This class handles all data preprocessing and makes calls to run inference on a given frame
	/// by invoking the `Interpreter`. It then formats the inferences obtained and returns the top N
	/// results for a successful inference.
	class ModelParser {
	  
	  // MARK: - Public Properties
	  
	  /// The current thread count used by the TensorFlow Lite Interpreter.
	  let threadCount: Int
	  
	  let resultCount = 1
	  
	  // MARK: - Model Parameters
	  
	  let batchSize = 1
	  let inputChannels = 3
	  let inputWidth = 224
	  let inputHeight = 224
	  
	  // MARK: - Private Properties
	  
	  /// List of labels from the given labels file.
	  private var labels: [String] = [«FOR par: ml.outputs SEPARATOR ', '»"«par»"«ENDFOR»]
	  
	  /// TensorFlow Lite `Interpreter` object for performing inference on a given model.
	  private var interpreter: Interpreter
	  
	  /// Information about the alpha component in RGBA data.
	  private let alphaComponent = (baseOffset: 4, moduloRemainder: 3)
	  
	  // MARK: - Initialization
	  
	  /// A failable initializer for `ModelDataHandler`. A new instance is created if the model and
	  /// labels files are successfully loaded from the app's main bundle. Default `threadCount` is 1.
	  init?(modelFileInfo: FileInfo, threadCount: Int = 1) {
	    let modelFilename = modelFileInfo.name
	    
	    // Construct the path to the model file.
	    guard let modelPath = Bundle.main.path(
	      forResource: modelFilename,
	      ofType: modelFileInfo.extension
	      ) else {
	        print("Failed to load the model file with name: \(modelFilename).")
	        return nil
	    }
	    
	    // Specify the options for the `Interpreter`.
	    self.threadCount = threadCount
	      var options = Interpreter.Options()
	    options.threadCount = threadCount
	    do {
	      // Create the `Interpreter`.
	      interpreter = try Interpreter(modelPath: modelPath, options: options)
	    } catch let error {
	      print("Failed to create the interpreter with error: \(error.localizedDescription)")
	      return nil
	    }
	   
	  }
	  
	  // MARK: - Public Methods
	  
	  /// Performs image preprocessing, invokes the `Interpreter`, and process the inference results.
	  func runModel(onFrame pixelBuffer: CVPixelBuffer) -> [Inference]? {
	    let sourcePixelFormat = CVPixelBufferGetPixelFormatType(pixelBuffer)
	    assert(sourcePixelFormat == kCVPixelFormatType_32ARGB ||
	      sourcePixelFormat == kCVPixelFormatType_32BGRA ||
	      sourcePixelFormat == kCVPixelFormatType_32RGBA)
	    
	    
	    let imageChannels = 4
	    assert(imageChannels >= inputChannels)
	    
	    // Crops the image to the biggest square in the center and scales it down to model dimensions.
	    let scaledSize = CGSize(width: inputWidth, height: inputHeight)
	    guard let thumbnailPixelBuffer = pixelBuffer.centerThumbnail(ofSize: scaledSize) else {
	      return nil
	    }
	    
	    let outputTensor: Tensor
	    do {
	      // Allocate memory for the model's input `Tensor`s.
	      try interpreter.allocateTensors()
	      
	      // Remove the alpha component from the image buffer to get the RGB data.
	      guard let rgbData = rgbDataFromBuffer(
	        thumbnailPixelBuffer,
	        byteCount: batchSize * inputWidth * inputHeight * inputChannels
	        ) else {
	          print("Failed to convert the image buffer to RGB data.")
	          return nil
	      }
	      
	      // Copy the RGB data to the input `Tensor`.
	      try interpreter.copy(rgbData, toInputAt: 0)
	      
	      // Run inference by invoking the `Interpreter`.
	      try interpreter.invoke()
	      
	      // Get the output `Tensor` to process the inference results.
	      outputTensor = try interpreter.output(at: 0)
	    } catch let error {
	      print("Failed to invoke the interpreter with error: \(error.localizedDescription)")
	      return nil
	    }
	    
	    let results = [Float32](unsafeData: outputTensor.data) ?? []
	    
	    // Process the results.
	    let topNInferences = getTopN(results: results)
	    
	    // Return the inference time and inference results.
	    return topNInferences
	  }
	  
	  // MARK: - Private Methods
	  
	  /// Returns the top N inference results sorted in descending order.
	  private func getTopN(results: [Float]) -> [Inference] {
	    // Create a zipped array of tuples [(labelIndex: Int, confidence: Float)].
	    let zippedResults = zip(labels.indices, results)
	    
	    // Sort the zipped results by confidence value in descending order.
	    let sortedResults = zippedResults.sorted { $0.1 > $1.1 }.prefix(resultCount)
	    
	    // Return the `Inference` results.
	    return sortedResults.map { result in Inference(confidence: result.1, label: labels[result.0]) }
	  }
	  
	  /// Returns the RGB data representation of the given image buffer with the specified `byteCount`.
	  ///
	  /// - Parameters
	  ///   - buffer: The pixel buffer to convert to RGB data.
	  ///   - byteCount: The expected byte count for the RGB data calculated using the values that the
	  ///       model was trained on: `batchSize * imageWidth * imageHeight * componentsCount`.
	  ///   - isModelQuantized: Whether the model is quantized (i.e. fixed point values rather than
	  ///       floating point values).
	  /// - Returns: The RGB data representation of the image buffer or `nil` if the buffer could not be
	  ///     converted.
	  private func rgbDataFromBuffer(
	    _ buffer: CVPixelBuffer,
	    byteCount: Int
	    ) -> Data? {
	    CVPixelBufferLockBaseAddress(buffer, .readOnly)
	    defer { CVPixelBufferUnlockBaseAddress(buffer, .readOnly) }
	    guard let mutableRawPointer = CVPixelBufferGetBaseAddress(buffer) else {
	      return nil
	    }
	    let count = CVPixelBufferGetDataSize(buffer)
	    let bufferData = Data(bytesNoCopy: mutableRawPointer, count: count, deallocator: .none)
	    var rgbBytes = [Float](repeating: 0, count: byteCount)
	    var index = 0
	    for component in bufferData.enumerated() {
	      let offset = component.offset
	      let isAlphaComponent = (offset % alphaComponent.baseOffset) == alphaComponent.moduloRemainder
	      guard !isAlphaComponent else { continue }
	      rgbBytes[index] = Float(component.element) / 255.0
	      index += 1
	    }
	    
	    return rgbBytes.withUnsafeBufferPointer(Data.init)
	
	  }
	}
	
	// MARK: - Extensions
	
	extension Data {
	  /// Creates a new buffer by copying the buffer pointer of the given array.
	  ///
	  /// - Warning: The given array's element type `T` must be trivial in that it can be copied bit
	  ///     for bit with no indirection or reference-counting operations; otherwise, reinterpreting
	  ///     data from the resulting buffer has undefined behavior.
	  /// - Parameter array: An array with elements of type `T`.
	  init<T>(copyingBufferOf array: [T]) {
	    self = array.withUnsafeBufferPointer(Data.init)
	  }
	}
	
	extension Array {
	  /// Creates a new array from the bytes of the given unsafe data.
	  ///
	  /// - Warning: The array's `Element` type must be trivial in that it can be copied bit for bit
	  ///     with no indirection or reference-counting operations; otherwise, copying the raw bytes in
	  ///     the `unsafeData`'s buffer to a new array returns an unsafe copy.
	  /// - Note: Returns `nil` if `unsafeData.count` is not a multiple of
	  ///     `MemoryLayout<Element>.stride`.
	  /// - Parameter unsafeData: The data containing the bytes to turn into an array.
	  init?(unsafeData: Data) {
	    
	    guard unsafeData.count % MemoryLayout<Element>.stride == 0 else { return nil }
	    #if swift(>=5.0)
	    self = unsafeData.withUnsafeBytes { .init($0.bindMemory(to: Element.self)) }
	    #else
	    self = unsafeData.withUnsafeBytes {
	      .init(UnsafeBufferPointer<Element>(
	        start: $0,
	        count: unsafeData.count / MemoryLayout<Element>.stride
	      ))
	    }
	    #endif  // swift(>=5.0)
	  }
	}
	

	'''
	}
	
	def String generateNumDataModelParserSwift(String appName, MachineLearning ml) {
	'''
	import Foundation
	import TensorFlowLite
	
	typealias FileInfo = (name: String, extension: String)
	
	enum ModelFile {
	  static let modelInfo: FileInfo = (name: "«ml.modelName»", extension: "tflite")
	}
	
	class ModelParser {
	
	    private var interpreter: Interpreter
	    private var labels: [String] = [«FOR par: ml.outputs SEPARATOR ', '»"«par»"«ENDFOR»]
	    
	    init?(modelFileInfo: FileInfo, threadCount: Int = 1) {
	        let modelFilename = modelFileInfo.name
	
	        guard let modelPath = Bundle.main.path(
	          forResource: modelFilename,
	          ofType: modelFileInfo.extension
	        ) else {
	          print("Failed to load the model file")
	          return nil
	        }
	        do {
	            interpreter = try Interpreter(modelPath: modelPath)
	        } catch _
	        {
	            print("Failed to create the interpreter")
	            return nil
	        }
	    }
	    
	    func runModel(
	«FOR i: 0..ml.inputs.length-1 SEPARATOR ', '»				 input«i» item«i»: Float
	«ENDFOR»
					 ) -> String? {
	        do {
	            try interpreter.allocateTensors()
	            var data = [Float] (arrayLiteral: 
	«FOR i: 0..ml.inputs.length-1 SEPARATOR ', '»				 			   item«i»
	«ENDFOR»
					 			   )
	            let buffer: UnsafeMutableBufferPointer<Float> = UnsafeMutableBufferPointer(start: &data, count: «ml.inputs.length»)
	            try interpreter.copy(Data(buffer: buffer), toInputAt: 0)
	            try interpreter.invoke()
	            let outputTensor = try interpreter.output(at: 0)
	            let results: [Float32] =
	            [Float32](unsafeData: outputTensor.data) ?? []
	            
	           let result : [Inference] = getTopN(results: results, labels: labels)
	           
	           return "(\(result[0].label) " + String(format: "%.2f", result[0].confidence * 100) + "%)"
	        }
	        catch {
	              print(error)
	              return nil
	        }
	    }
	}
	
	/// An inference from invoking the `Interpreter`.
	struct Inference {
	  let confidence: Float
	  let label: String
	}
	
	/// Returns the top N inference results sorted in descending order.
	private func getTopN(results: [Float], labels: [String]) -> [Inference] {
	  // Create a zipped array of tuples [(labelIndex: Int, confidence: Float)].
	  let zippedResults = zip(labels.indices, results)
	  
	  // Sort the zipped results by confidence value in descending order.
	  let sortedResults = zippedResults.sorted { $0.1 > $1.1 }.prefix(1)
	  
	  // Return the `Inference` results.
	  return sortedResults.map { result in Inference(confidence: result.1, label: labels[result.0]) }
	}
	    
	extension Array {
	  init?(unsafeData: Data) {
	    guard unsafeData.count % MemoryLayout<Element>.stride == 0
	          else { return nil }
	    #if swift(>=5.0)
	    self = unsafeData.withUnsafeBytes {
	      .init($0.bindMemory(to: Element.self))
	    }
	    #else
	    self = unsafeData.withUnsafeBytes {
	      .init(UnsafeBufferPointer<Element>(
	        start: $0,
	        count: unsafeData.count / MemoryLayout<Element>.stride
	      ))
	    }
	    #endif  // swift(>=5.0)
	  }
	}
	'''
	}
	
	def String generateSensorDataModelParserSwift(String appName, MachineLearning ml) {
	'''
	import Foundation
	import TensorFlowLite
	
	typealias FileInfo = (name: String, extension: String)
	
	enum ModelFile {
	  static let modelInfo: FileInfo = (name: "«ml.modelName»", extension: "tflite")
	}
	
	class ModelParser {
	
	    private var interpreter: Interpreter
	    private var labels: [String] = [«FOR par: ml.outputs SEPARATOR ', '»"«par»"«ENDFOR»]
	    
	    init?(modelFileInfo: FileInfo, threadCount: Int = 1) {
	        let modelFilename = modelFileInfo.name
	
	        guard let modelPath = Bundle.main.path(
	          forResource: modelFilename,
	          ofType: modelFileInfo.extension
	        ) else {
	          print("Failed to load the model file")
	          return nil
	        }
	        do {
	            interpreter = try Interpreter(modelPath: modelPath)
	        } catch _
	        {
	            print("Failed to create the interpreter")
	            return nil
	        }
	    }
	    
	    func runModel(input obj: [[Float]]) -> String? {
	        do {
	            try interpreter.allocateTensors()
	            var data = [Float] ()
	«FOR i: 0..ml.size1-1»            data.append(contentsOf: obj[«i»])
	«ENDFOR»
	                                
	            let buffer: UnsafeMutableBufferPointer<Float> = UnsafeMutableBufferPointer(start: &data, count: «ml.size1»*«ml.size2»)
	            try interpreter.copy(Data(buffer: buffer), toInputAt: 0)
	            try interpreter.invoke()
	            let outputTensor = try interpreter.output(at: 0)
	            let results: [Float32] =
	            [Float32](unsafeData: outputTensor.data) ?? []
	            
				let result : [Inference] = getTopN(results: results, labels: labels)
		           
		           return "(\(result[0].label) " + String(format: "%.2f", result[0].confidence * 100) + "%)"
		        }
		        catch {
		              print(error)
		              return nil
		        }
	    }
	}
	    
	/// An inference from invoking the `Interpreter`.
	struct Inference {
	  let confidence: Float
	  let label: String
	}
	
	/// Returns the top N inference results sorted in descending order.
	private func getTopN(results: [Float], labels: [String]) -> [Inference] {
	  // Create a zipped array of tuples [(labelIndex: Int, confidence: Float)].
	  let zippedResults = zip(labels.indices, results)
	  
	  // Sort the zipped results by confidence value in descending order.
	  let sortedResults = zippedResults.sorted { $0.1 > $1.1 }.prefix(1)
	  
	  // Return the `Inference` results.
	  return sortedResults.map { result in Inference(confidence: result.1, label: labels[result.0]) }
	}
	    
	extension Array {
	  init?(unsafeData: Data) {
	    guard unsafeData.count % MemoryLayout<Element>.stride == 0
	          else { return nil }
	    #if swift(>=5.0)
	    self = unsafeData.withUnsafeBytes {
	      .init($0.bindMemory(to: Element.self))
	    }
	    #else
	    self = unsafeData.withUnsafeBytes {
	      .init(UnsafeBufferPointer<Element>(
	        start: $0,
	        count: unsafeData.count / MemoryLayout<Element>.stride
	      ))
	    }
	    #endif  // swift(>=5.0)
	  }
	}
	'''
	}
	
	def String generateImagePickerSwift() {
	'''
	//
	//  ImagePicker.swift
	//  Diet Pro
	//
	//  Created by Lyan Alwakeel on 26/09/2022.
	//
	
	import Foundation
	import SwiftUI
	
	struct ImagePicker: UIViewControllerRepresentable {
	    
	    var sourceType = UIImagePickerController.SourceType.camera
	    
	    @Binding var chosenImage: UIImage
	    @Environment(\.presentationMode) var presentationMode
	    
	    func makeUIViewController(context: UIViewControllerRepresentableContext<ImagePicker>) -> UIImagePickerController {
	        let myImagePicker = UIImagePickerController()
	        myImagePicker.sourceType = sourceType
	        myImagePicker.delegate = context.coordinator
	        return myImagePicker
	    }
	    
	    func updateUIViewController(_ uiViewController: UIImagePickerController, context: UIViewControllerRepresentableContext<ImagePicker>) {
	    //updateUIViewController
	    }
	    
	    func makeCoordinator() -> Coordinator {
	        Coordinator(self)
	    }
	    
	}
	
	class Coordinator: NSObject, UIImagePickerControllerDelegate, UINavigationControllerDelegate {
	    var imagePicked: ImagePicker
	    init(_ imagePicked: ImagePicker) {
	        self.imagePicked = imagePicked
	    }
	    
	    func imagePickerController(_ picker: UIImagePickerController, didFinishPickingMediaWithInfo info: [UIImagePickerController.InfoKey : Any]) {
	        if let image = info[UIImagePickerController.InfoKey.originalImage] as? UIImage {
	            imagePicked.chosenImage = image
	        }
	        imagePicked.presentationMode.wrappedValue.dismiss()
	    }
	}
	
	
	'''
	}
	
	def String generateCVPixelBufferSwift() {
	'''
	// Copyright 2019 The TensorFlow Authors. All Rights Reserved.
	//
	// Licensed under the Apache License, Version 2.0 (the "License");
	// you may not use this file except in compliance with the License.
	// You may obtain a copy of the License at
	//
	//     http://www.apache.org/licenses/LICENSE-2.0
	//
	// Unless required by applicable law or agreed to in writing, software
	// distributed under the License is distributed on an "AS IS" BASIS,
	// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
	// See the License for the specific language governing permissions and
	// limitations under the License.
	
	import Foundation
	import Accelerate
	
	extension CVPixelBuffer {
	    
	    /**
	     Returns thumbnail by cropping pixel buffer to biggest square and scaling the cropped image to
	     model dimensions.
	     */
	    func centerThumbnail(ofSize size: CGSize ) -> CVPixelBuffer? {
	        
	        let imageWidth = CVPixelBufferGetWidth(self)
	        let imageHeight = CVPixelBufferGetHeight(self)
	        let pixelBufferType = CVPixelBufferGetPixelFormatType(self)
	        
	        assert(pixelBufferType == kCVPixelFormatType_32BGRA)
	        
	        let inputImageRowBytes = CVPixelBufferGetBytesPerRow(self)
	        let imageChannels = 4
	        
	        let thumbnailSize = min(imageWidth, imageHeight)
	        CVPixelBufferLockBaseAddress(self, CVPixelBufferLockFlags(rawValue: 0))
	        
	        var originX = 0
	        var originY = 0
	        
	        if imageWidth > imageHeight {
	            originX = (imageWidth - imageHeight) / 2
	        }
	        else {
	            originY = (imageHeight - imageWidth) / 2
	        }
	        
	        // Finds the biggest square in the pixel buffer and advances rows based on it.
	        guard let inputBaseAddress = CVPixelBufferGetBaseAddress(self)?.advanced(
	            by: originY * inputImageRowBytes + originX * imageChannels) else {
	                return nil
	        }
	        
	        // Gets vImage Buffer from input image
	        var inputVImageBuffer = vImage_Buffer(
	            data: inputBaseAddress, height: UInt(thumbnailSize), width: UInt(thumbnailSize),
	            rowBytes: inputImageRowBytes)
	        
	        let thumbnailRowBytes = Int(size.width) * imageChannels
	        guard  let thumbnailBytes = malloc(Int(size.height) * thumbnailRowBytes) else {
	            return nil
	        }
	        
	        // Allocates a vImage buffer for thumbnail image.
	        var thumbnailVImageBuffer = vImage_Buffer(data: thumbnailBytes, height: UInt(size.height), width: UInt(size.width), rowBytes: thumbnailRowBytes)
	        
	        // Performs the scale operation on input image buffer and stores it in thumbnail image buffer.
	        let scaleError = vImageScale_ARGB8888(&inputVImageBuffer, &thumbnailVImageBuffer, nil, vImage_Flags(0))
	        
	        CVPixelBufferUnlockBaseAddress(self, CVPixelBufferLockFlags(rawValue: 0))
	        
	        guard scaleError == kvImageNoError else {
	            return nil
	        }
	        
	        let releaseCallBack: CVPixelBufferReleaseBytesCallback = {mutablePointer, pointer in
	            
	            if let pointer = pointer {
	                free(UnsafeMutableRawPointer(mutating: pointer))
	            }
	        }
	        
	        var thumbnailPixelBuffer: CVPixelBuffer?
	        
	        // Converts the thumbnail vImage buffer to CVPixelBuffer
	        let conversionStatus = CVPixelBufferCreateWithBytes(
	            nil, Int(size.width), Int(size.height), pixelBufferType, thumbnailBytes,
	            thumbnailRowBytes, releaseCallBack, nil, nil, &thumbnailPixelBuffer)
	        
	        guard conversionStatus == kCVReturnSuccess else {
	            
	            free(thumbnailBytes)
	            return nil
	        }
	        
	        return thumbnailPixelBuffer
	    }
	}
	
	'''
	}
	
	def String UIImageExtensionSwift() {
	'''
	// Copyright 2019 The TensorFlow Authors. All Rights Reserved.
	//
	// Licensed under the Apache License, Version 2.0 (the "License");
	// you may not use this file except in compliance with the License.
	// You may obtain a copy of the License at
	//
	//    http://www.apache.org/licenses/LICENSE-2.0
	//
	// Unless required by applicable law or agreed to in writing, software
	// distributed under the License is distributed on an "AS IS" BASIS,
	// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
	// See the License for the specific language governing permissions and
	// limitations under the License.
	
	import UIKit
	
	extension UIImage {
	  
	  // Computes the pixel buffer from  UIImage
	  func pixelBuffer() -> CVPixelBuffer? {
	    
	    let attrs = [kCVPixelBufferCGImageCompatibilityKey: kCFBooleanTrue, kCVPixelBufferCGBitmapContextCompatibilityKey: kCFBooleanTrue] as CFDictionary
	    
	    // Allocates a new pixel buffer
	    var pixelBuffer : CVPixelBuffer?
	    let status = CVPixelBufferCreate(kCFAllocatorDefault, Int(self.size.width), Int(self.size.height), kCVPixelFormatType_32BGRA, attrs, &pixelBuffer)
	    guard (status == kCVReturnSuccess) else {
	      return nil
	    }
	    
	    CVPixelBufferLockBaseAddress(pixelBuffer!, CVPixelBufferLockFlags(rawValue: 0))
	    let pixelData = CVPixelBufferGetBaseAddress(pixelBuffer!)
	    
	    let rgbColorSpace = CGColorSpaceCreateDeviceRGB()
	    
	    // Gets the CGContext with the base address of newly allocated pixelBuffer
	    let context = CGContext(data: pixelData, width: Int(self.size.width), height: Int(self.size.height), bitsPerComponent: 8, bytesPerRow: CVPixelBufferGetBytesPerRow(pixelBuffer!), space: rgbColorSpace, bitmapInfo: CGImageAlphaInfo.premultipliedLast.rawValue)
	    
	    // Translates the origin to bottom left before drawing the UIImage to pixel buffer, since Core Graphics expects origin to be at bottom left as opposed to top left expected by UIKit.
	    context?.translateBy(x: 0, y: self.size.height)
	    context?.scaleBy(x: 1.0, y: -1.0)
	    
	    // Draws the UIImage in the context to extract the CVPixelBuffer
	    UIGraphicsPushContext(context!)
	    self.draw(in: CGRect(x: 0, y: 0, width: self.size.width, height: self.size.height))
	    UIGraphicsPopContext()
	    CVPixelBufferUnlockBaseAddress(pixelBuffer!, CVPixelBufferLockFlags(rawValue: 0))
	    
	    return pixelBuffer
	  }
	
	}
	
	'''
	}
	
/**
 *    
 * ModelPreferencesManager Class
 * 
 */
 
	def String generateModelPreferencesManagersSwift (String entityName) {
	'''
	import Foundation
	
	class ModelPreferencesManager : ObservableObject {
	
	    @Published var «entityName.toLowerCase» = «entityName»VO() {
	        didSet {
	            if let encoded = try? JSONEncoder().encode(«entityName.toLowerCase») {
	               UserDefaults.standard.set(encoded, forKey: "«entityName.toLowerCase»")
	            }
	        }
	    }
	
	    init() {
	        if let savedItems = UserDefaults.standard.data(forKey: "«entityName.toLowerCase»"), let decodedItems = try? 
	        	JSONDecoder().decode(«entityName»VO.self, from: savedItems) {
	                «entityName.toLowerCase» = decodedItems
	                return
	            }
	        «entityName.toLowerCase» = «entityName»VO ()
	    }
	
	}
	
	'''
	}
}