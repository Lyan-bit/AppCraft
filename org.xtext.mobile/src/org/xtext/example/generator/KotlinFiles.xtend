package org.xtext.example.generator

import java.util.List
import org.xtext.example.mobile.MachineLearning
import javax.inject.Inject

class KotlinFiles {
	
	@Inject extension KotlinClassifierElements
	
/**
 *    
 * Android Manifest Class
 * 
 */
 
	def String generateManifestClassKotlin(String appName, List<String> classNameCloud, String usecaseTask, String theme, List<String> sensorList) {
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<manifest xmlns:android="http://schemas.android.com/apk/res/android"
		    package="com.example.«appName»">
		
		«IF classNameCloud.length > 0»    <uses-permission android:name="android.permission.INTERNET" />
		
		«ENDIF»
		«IF sensorList.contains("STEP_COUNTER")»    <uses-permission android:name="android.permission.ACTIVITY_RECOGNITION"/>
		
		«ENDIF»
		«IF  usecaseTask.contains('imageClassification')»
		    <queries>
		        <!-- Camera -->
		        <intent>
		            <action android:name="android.media.action.IMAGE_CAPTURE" />
		        </intent>
		        <intent>
		            <action android:name="android.intent.action.GET_CONTENT" />
		            <data android:mimeType="image/*" />
		        </intent>
		    </queries>
		    
		«ENDIF»
		«IF  usecaseTask.contains('audioClassification') || usecaseTask.contains('audioClassification')»    
		    <uses-permission android:name="android.permission.RECORD_AUDIO"/>
		    
		«ENDIF»
		    <application 
		        android:icon="@mipmap/ic_launcher"
		        android:label="@string/app_name" 
		        android:roundIcon="@mipmap/ic_launcher_round"
		        android:supportsRtl="true"
		        android:fullBackupContent="@xml/backup_rules"
		        android:usesCleartextTraffic="true"
		        android:theme="@style/Theme.«theme.toFirstUpper»">
		        <activity
		            android:name=".MainActivity"
		            android:exported="true">
		            <intent-filter>
		                <action android:name="android.intent.action.MAIN" />
		
		                <category android:name="android.intent.category.LAUNCHER" />
		            </intent-filter>
		        </activity>
		        
		        «IF  usecaseTask.contains('imageClassification')»
		        <provider
		              android:name="androidx.core.content.FileProvider"
		              android:authorities="com.example.«appName»"
		              android:exported="false"
		              android:grantUriPermissions="true">
		           <meta-data
		                 android:name="android.support.FILE_PROVIDER_PATHS"
		                 android:resource="@xml/fileprovider" />
		         </provider>
		        «ENDIF»
		    </application>
		
		</manifest>
		'''
	}
	
/**
 *    
 * Android Manifest Class Room
 * 
 */
 
	def String generateManifestRoomClassKotlin(String appName, List<String> classNameCloud, List<String> persistentClassName, String usecaseTask, String theme, List<String> sensorList) {
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<manifest xmlns:android="http://schemas.android.com/apk/res/android"
		    package="com.example.«appName»">
		
		«IF classNameCloud.length > 0»    <uses-permission android:name="android.permission.INTERNET" />
		
		«ENDIF»
		«IF sensorList.contains("STEP_COUNTER")»    <uses-permission android:name="android.permission.ACTIVITY_RECOGNITION"/> «ENDIF»
		
		«IF  usecaseTask.contains('imageClassification')»
		    <queries>
		        <!-- Camera -->
		        <intent>
		            <action android:name="android.media.action.IMAGE_CAPTURE" />
		        </intent>
		        <intent>
		            <action android:name="android.intent.action.GET_CONTENT" />
		            <data android:mimeType="image/*" />
		        </intent>
		    </queries>
		    
		«ENDIF»
		«IF  usecaseTask.contains('audioClassification') || usecaseTask.contains('audioClassification')»    
		    <uses-permission android:name="android.permission.RECORD_AUDIO"/>
		    
		«ENDIF»
		    <application 
		    	«IF persistentClassName.length > 0»        android:name=".«theme.toFirstUpper»Application"
		        «ENDIF»
		        android:allowBackup="true"  
		        android:icon="@mipmap/ic_launcher"
		        android:label="@string/app_name" 
		        android:roundIcon="@mipmap/ic_launcher_round"
		        android:supportsRtl="true"
		        android:fullBackupContent="@xml/backup_rules"
		        android:usesCleartextTraffic="true"
		        android:theme="@style/Theme.«theme.toFirstUpper»">
		        <activity
		            android:name=".MainActivity"
		            android:exported="true">
		            <intent-filter>
		                <action android:name="android.intent.action.MAIN" />
		
		                <category android:name="android.intent.category.LAUNCHER" />
		            </intent-filter>
		        </activity>
		        
		        «IF usecaseTask.contains('imageClassification')»
		        <provider
		                    android:name="androidx.core.content.FileProvider"
		                    android:authorities="com.example.«appName»"
		                    android:exported="false"
		                    android:grantUriPermissions="true">
		                    <meta-data
		                        android:name="android.support.FILE_PROVIDER_PATHS"
		                        android:resource="@xml/fileprovider" />
		                </provider>
		        «ENDIF»
		    </application>
		
		</manifest>
		'''
	}

/**
 *    
 * XML Fileprovider
 * 
 */
 
	def String generateFileproviderKotlin() {	
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<paths>
		    <external-files-path
		        name="images"
		        path="Pictures" />
		</paths>
		'''
	}
	
	
/**
 *    
 * Module Class (build.gradle)
 * 
 */
 
	def String generateModuleClassKotlin(String appName, List<String> classNameCloud, String usecaseTask) {
		'''
		plugins {
		    id 'com.android.application'
		    id 'kotlin-android'
		«IF classNameCloud.length > 0»    id 'com.google.gms.google-services'«ENDIF»
		}
		
		android {
		    compileSdk 33
		
		    defaultConfig {
		«IF classNameCloud.length > 0»        namespace 'com.example.«appName»'«ENDIF»
		        applicationId "com.example.«appName»"
		        minSdk 24
		        targetSdk 33
		        versionCode 1
		        versionName "1.0"
		
		        testInstrumentationRunner "androidx.test.runner.AndroidJUnitRunner"
		    }
		
		    buildTypes {
		        release {
		            minifyEnabled false
		            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
		        }
		    }
		    compileOptions {
		        sourceCompatibility JavaVersion.VERSION_1_8
		        targetCompatibility JavaVersion.VERSION_1_8
		    }
		    kotlinOptions {
		        jvmTarget = '1.8'
		    }
		    
		«IF usecaseTask.contains('imageClassification') || usecaseTask.contains('audioClassification') || usecaseTask.contains('numDataClassification')»
		// Specify tflite file should not be compressed for the app apk
			aaptOptions {
				noCompress "tflite"
			}
		«ENDIF»
		    
		}
		
		dependencies {
		
		    implementation 'androidx.core:core-ktx:1.7.0'
		    implementation 'androidx.appcompat:appcompat:1.4.1'
		    implementation 'com.google.android.material:material:1.5.0'
		    implementation 'androidx.constraintlayout:constraintlayout:2.1.3'
		    
		«IF classNameCloud.length > 0»    implementation 'com.google.firebase:firebase-database:20.0.4'
		    implementation 'com.google.firebase:firebase-database-ktx:20.0.4'
		    implementation platform('com.google.firebase:firebase-bom:29.3.0')
		    
		«ENDIF»
		«IF usecaseTask.contains('sensorData') || usecaseTask.contains('imageClassification') || usecaseTask.contains('audioClassification') || usecaseTask.contains('numDataClassification')»    // LifecycleScope Library
		   implementation "androidx.lifecycle:lifecycle-runtime-ktx:2.4.0"
		   //Tensorflow
		   implementation 'org.tensorflow:tensorflow-lite:2.4.0'
		«ENDIF»
		«IF usecaseTask.contains('imageClassification')»    // androidx camera
		    implementation 'androidx.camera:camera-core:1.1.0-alpha12'
		    
		«ENDIF»
		«IF usecaseTask.contains('audioClassification')»   // prepare input file for model
		    implementation("com.google.guava:guava:31.0.1-android")
		    implementation 'com.arthenica:ffmpeg-kit-full:4.5'
		    
		«ENDIF»
		«IF usecaseTask.contains('createProfile')»   // save object in  ModelPreferencesManager
			implementation 'com.google.code.gson:gson:2.8.6'
		«ENDIF»
		
		    testImplementation 'junit:junit:4.+'
		    androidTestImplementation 'androidx.test.ext:junit:1.1.3'
		    androidTestImplementation 'androidx.test.espresso:espresso-core:3.4.0'
		}
		
		'''
	}
	
/**
 *    
 * Module Class (build.gradle) Project Cloud
 * 
 */
 
	def String generateModuleClassKotlin() {
		'''
		// Top-level build file where you can add configuration options common to all sub-projects/modules.
		buildscript {
		    repositories {
		        google()
		        mavenCentral()
		    }
		    dependencies {
		        classpath "com.android.tools.build:gradle:7.0.1"
		        classpath "org.jetbrains.kotlin:kotlin-gradle-plugin:1.6.10"
		        classpath 'com.google.gms:google-services:4.3.14'
		
		        // NOTE: Do not place your application dependencies here; they belong
		        // in the individual module build.gradle files
		    }
		}
		plugins {
		    id 'com.android.application' version '7.3.0' apply false
		    id 'com.android.library' version '7.3.0' apply false
		    id 'org.jetbrains.kotlin.android' version '1.7.10' apply false
		}
		
		'''
	}
	
/**
 *    
 * Module Room Application Class
 * 
 */
 
	def String generateRoomApplicationKotlin(String appName, String theme) {
		'''
		package com.example.«appName»
		
		import android.app.Application
		import androidx.room.Room
		
		class «theme.toFirstUpper»Application : Application() {
		
		    companion object {
		        lateinit var database: «theme.toFirstUpper»Database
		            private set
		    }
		    override fun onCreate() {
		        super.onCreate()
		        database = Room
		            .databaseBuilder(
		                this,
		                «theme.toFirstUpper»Database::class.java,
		                "«theme.toFirstLower»Database"
		            )
		            .build() }
		}
		'''
	}
	
/**
 *    
 * Module Room Class (build.gradle)
 * 
 */
 
	def String generateModuleRoomClassKotlin(String appName, List<String> classNameCloud, String usecaseTask) {
		'''
		plugins {
		    id 'com.android.application'
		    id 'kotlin-android'
		«IF classNameCloud.length > 0»    id 'com.google.gms.google-services'«ENDIF»
			id 'kotlin-kapt'
		}
		
		android {
		    compileSdk 33
		
		    defaultConfig {
		        applicationId "com.example.«appName»"
		        minSdk 24
		        targetSdk 33
		        versionCode 1
		        versionName "1.0"
		
		        testInstrumentationRunner "androidx.test.runner.AndroidJUnitRunner"
		    }
		
		    buildTypes {
		        release {
		            minifyEnabled false
		            proguardFiles getDefaultProguardFile('proguard-android-optimize.txt'), 'proguard-rules.pro'
		        }
		    }
		    compileOptions {
		        sourceCompatibility JavaVersion.VERSION_1_8
		        targetCompatibility JavaVersion.VERSION_1_8
		    }
		    kotlinOptions {
		        jvmTarget = '1.8'
		    }
		    
		«IF usecaseTask.contains('imageClassification') || usecaseTask.contains('audioClassification') || usecaseTask.contains('numDataClassification')»
		// Specify tflite file should not be compressed for the app apk
			aaptOptions {
				noCompress "tflite"
			}
		«ENDIF»
		    
		}
		
		dependencies {
		
		    implementation 'androidx.core:core-ktx:1.7.0'
		    implementation 'androidx.appcompat:appcompat:1.4.1'
		    implementation 'com.google.android.material:material:1.5.0'
		    implementation 'androidx.constraintlayout:constraintlayout:2.1.3'
		    
		«IF classNameCloud.length > 0»    implementation 'com.google.firebase:firebase-database:20.0.4'
		    implementation 'com.google.firebase:firebase-database-ktx:20.0.4'
		    implementation platform('com.google.firebase:firebase-bom:29.3.0')
		    
		«ENDIF»
		«IF usecaseTask.contains('sensorData') || usecaseTask.contains('imageClassification') || usecaseTask.contains('audioClassification') || usecaseTask.contains('numDataClassification')»    // LifecycleScope Library
		   implementation "androidx.lifecycle:lifecycle-runtime-ktx:2.4.0"
		   //Tensorflow
		   implementation 'org.tensorflow:tensorflow-lite:2.4.0'
		«ENDIF»
		«IF usecaseTask.contains('imageClassification')»    // androidx camera
		    implementation 'androidx.camera:camera-core:1.1.0-alpha12'
		    
		«ENDIF»
		«IF usecaseTask.contains('audioClassification')»   // prepare input file for model
		    implementation("com.google.guava:guava:31.0.1-android")
		    implementation 'com.arthenica:ffmpeg-kit-full:4.5'
		    
		«ENDIF»
		    testImplementation 'junit:junit:4.+'
		    androidTestImplementation 'androidx.test.ext:junit:1.1.3'
		    androidTestImplementation 'androidx.test.espresso:espresso-core:3.4.0'
		
		    //Lifecycle
		    implementation "androidx.lifecycle:lifecycle-common:2.6.0-alpha02"
		    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.0-alpha02")
		    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.6.0-alpha02")
		
		    // Saved state module for ViewModel
		    implementation("androidx.lifecycle:lifecycle-viewmodel-savedstate:2.6.0-alpha02")
		    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.5.1")
		
		    //Coroutines Library
		    implementation "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4"
		
		    //Room
		    implementation "androidx.room:room-common:2.5.0-beta01"
		    implementation "androidx.room:room-runtime:2.5.0-beta01"
		    androidTestImplementation "androidx.room:room-testing:2.5.0-beta01"
		
		    // Kotlin Extensions and Coroutines support for Room
		    implementation "androidx.room:room-ktx:2.5.0-beta01"
		
		    kapt "androidx.room:room-compiler:2.5.0-beta01"
		
		«IF usecaseTask.contains('createProfile')»   // save object in  ModelPreferencesManager
			implementation 'com.google.code.gson:gson:2.8.6'
		«ENDIF»
		}
		
		'''
	}
/**
 *    
 * File Accessor Class
 * 
 */
 
	def String generateFileAccessorClassKotlin (String appName) {
		'''
		package com.example.«appName»
		
		import android.content.Context
		import java.io.*
		
		class FileAccessor (context: Context) {
		
		    init
		    { myContext = context }
		
		    companion object {
		        lateinit var myContext: Context
		
		        fun createFile(filename: String)
		        { try
		        { 
«««		        	//val newFile = 
		        	File(myContext.filesDir, filename) }
		        catch (e: Exception) { e.printStackTrace() }
		        }
		
		        fun readFile(filename: String) : ArrayList<String>
		        { val result: ArrayList<String> = ArrayList()
		            try {
		                val inStrm: InputStream? = myContext.openFileInput(filename)
		                if (inStrm != null)
		                { val inStrmRdr = InputStreamReader(inStrm)
		                    val buffRdr = BufferedReader(inStrmRdr)
		
		                    var fileContent: String
		                    while ((buffRdr.readLine().also { fileContent = it }) != null)
		                    { result.add(fileContent)}
		                    inStrm.close()
		                }
		            } catch (e: Exception) { e.printStackTrace() }
		            return result
		        }
		
		        fun writeFile(filename: String, contents: ArrayList<String>)
		        { try {
		            val outStrm = OutputStreamWriter(myContext.openFileOutput(filename, Context.MODE_PRIVATE))
		            try {
		                for (item in contents) {
		                    outStrm.write(item + "\n")
		                }
		            }
		            catch (ix: IOException) { 
		            	ix.printStackTrace()
		            }
		            outStrm.close()
		        }
		        catch (e: Exception) { e.printStackTrace() }
		        }
		    }
		
		}

		'''
	}
	
/**
 *    
 * Firebase Database Class
 * 
 */
 
	def String generateFirebaseDBClassKotlin (String appName, List<String> classNameCloud, List<String> idList) {
		'''
		package com.example.«appName»
		
		import com.google.firebase.database.*
		import kotlin.collections.ArrayList
		
		class FirebaseDB() {
		
		    var database: DatabaseReference? = null
		
		    companion object {
		        private var instance: FirebaseDB? = null
		        fun getInstance(): FirebaseDB {
		            return instance ?: FirebaseDB()
		        }
		    }
		
		    init {
		        connectByURL("base url for the data source")
		    }
		
		    fun connectByURL(url: String) {
		        database = FirebaseDatabase.getInstance(url).reference
		        if (database == null) {
		            return
		        }
		«FOR className: classNameCloud»        val «className.toFirstLower»Listener: ValueEventListener = object : ValueEventListener {
		            override fun onDataChange(dataSnapshot: DataSnapshot) {
		                // Get instances from the cloud database
		                val «className.toFirstLower»s = dataSnapshot.value as HashMap<«getIDType(getID(className, idList), idList)», Object>?
		                if («className.toFirstLower»s != null) {
		                    val keys = «className.toFirstLower»s.keys
		                    for (key in keys) {
		                        val x = «className.toFirstLower»s[key]
		                        «className»DAO.parseRaw(x)
		                    }
		                    // Delete local objects which are not in the cloud:
		                    val locals = ArrayList<«className»>()
		                    locals.addAll(«className».«className.toFirstLower»AllInstances)
		                    for (x in locals) {
		                        if (keys.contains(x.«getID(className, idList)»)) {
		                        //check
		                        } else {
		                            «className».kill«className»(x.«getID(className, idList)»)
		                        }
		                    }
		                }
		            }
		
		            override fun onCancelled(databaseError: DatabaseError) {
		            	//onCancelled
		            }
		        }
		        database!!.child("«className.toFirstLower»s").addValueEventListener(«className.toFirstLower»Listener)
		«ENDFOR»
		    }
		
		«FOR className: classNameCloud»    fun persist«className»(ex: «className») {
		        val evo = «className»VO(ex)
		        val key = evo.get«getID(className, idList).toFirstUpper»()
		        if (database == null) {
		            return
		        }
		        database!!.child("«className.toFirstLower»s").child(key).setValue(evo)
		    }
		
		    fun delete«className»(ex: «className») {
		        val key: String = ex.«getID(className, idList)»
		        if (database == null) {
		            return
		        }
		        database!!.child("«className.toFirstLower»s").child(key).removeValue()
		    }
		«ENDFOR»
		}
		'''
	}
	
/**
 *    
 * DAO Class
 * 
 */
 
	def String generateDAOClassKotlin (String appName, String className, List<String> classParameterList, String id, List<String> idList) {
		'''
		package com.example.«appName»
		
		import org.json.JSONObject
		import java.lang.Exception
		import org.json.JSONArray
		import kotlin.collections.ArrayList
		
		class «className»DAO {
		
		    companion object {
		
		        fun getURL(command: String?, pars: ArrayList<String>, values: ArrayList<String>): String {
		            var res = "base url for the data source"
		            if (command != null) {
		                res += command
		            }
		            if (pars.size == 0) {
		                return res
		            }
		            res = "$res?"
		            for (item in pars.indices) {
		                val par = pars[item]
		                val vals = values[item]
		                res = "$res$par=$vals"
		                if (item < pars.size - 1) {
		                    res = "$res&"
		                }
		            }
		            return res
		        }
		
		        fun isCached(id: «getIDType(id, idList)»?): Boolean {
		           «className».«className.toFirstLower»Index.get(id) ?: return false
		            return true
		        }
		
		        fun getCachedInstance(id: «getIDType(id, idList)»): «className»? {
		            return «className».«className.toFirstLower»Index.get(id)
		        }
		
		      fun parseCSV(line: String?): «className»? {
		          if (line == null) {
		              return null
		          }
		          val line1vals: ArrayList<String> = Ocl.tokeniseCSV(line)
		          var «className.toFirstLower»x: «className»? = «className».«className.toFirstLower»Index.get(line1vals[0])
		          if («className.toFirstLower»x == null) {
		              «className.toFirstLower»x = «className».createByPK«className»(line1vals[0])
		          }
		«FOR i: 0..classParameterList.length-1»          «className.toFirstLower»x.«classParameterList.get(i).substring(0,classParameterList.get(i).indexOf('.'))» = line1vals[«i»]«IF classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1).toFirstUpper == 'Int' || classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1).toFirstUpper == 'Double' || classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1).toFirstUpper == 'Float'».to«classParameterList.get(i).substring(classParameterList.get(i).indexOf('.')+1).toFirstUpper»()«ELSE».toString()«ENDIF»
		«ENDFOR»
		          return «className.toFirstLower»x
		      }
		
		
		        fun parseJSON(obj: JSONObject?): «className»? {
		            return if (obj == null) {
		                null
		            } else try {
		                val id = obj.get«getIDType(id, idList)»("«id»")
		                var «className.toFirstLower»x: «className»? = «className».«className.toFirstLower»Index.get(id)
		                if («className.toFirstLower»x == null) {
		                    «className.toFirstLower»x = «className».createByPK«className.toFirstUpper»(id)
		                }
		«FOR b: classParameterList»                «className.toFirstLower»x.«b.substring(0,b.indexOf('.'))» = obj.get«IF b.substring(b.indexOf('.')+1).toFirstUpper == "Float"»Double«ELSEIF b.substring(b.indexOf('.')+1).toFirstUpper == "Int" || b.substring(b.indexOf('.')+1).toFirstUpper == "Double"»«b.substring(b.indexOf('.')+1).toFirstUpper»«ELSE»String«ENDIF»("«b.substring(0,b.indexOf('.'))»")«IF b.substring(b.indexOf('.')+1).toFirstUpper == "Float"».toFloat()«ENDIF»
		«ENDFOR»
		                «className.toFirstLower»x
		            } catch (e: Exception) {
		                null
		            }
		        }
		
		      fun makeFromCSV(lines: String?): ArrayList<«className»> {
		          val result: ArrayList<«className»> = ArrayList<«className»>()
		          if (lines == null) {
		              return result
		          }
		          val rows: ArrayList<String> = Ocl.parseCSVtable(lines)
		          for (item in rows.indices) {
		              val row = rows[item]
		              if (row == null || row.trim { it <= ' ' }.length == 0) {
		              	//trim
		              } else {
		                  val x: «className»? = parseCSV(row)
		                  if (x != null) {
		                      result.add(x)
		                  }
		              }
		          }
		          return result
		      }
		
		
		        fun parseJSONArray(jarray: JSONArray?): ArrayList<«className»>? {
		            if (jarray == null) {
		                return null
		            }
		            val res: ArrayList<«className»> = ArrayList<«className»>()
		            val len = jarray.length()
		            for (i in 0 until len) {
		                try {
		                    val x = jarray.getJSONObject(i)
		                    if (x != null) {
		                        val y: «className»? = parseJSON(x)
		                        if (y != null) {
		                            res.add(y)
		                        }
		                    }
		                } catch (e: Exception) {
		                	//Exception
		                }
		            }
		            return res
		        }
		
		
		        fun writeJSON(x: «className»): JSONObject? {
		            val result = JSONObject()
		            try {
		«FOR b: classParameterList»                result.put("«b.substring(0,b.indexOf('.'))»", x.«b.substring(0,b.indexOf('.'))»)
	    «ENDFOR»
		            } catch (e: Exception) {
		                return null
		            }
		            return result
		        }
		
		
		        fun parseRaw(obj: Any?): «className»? {
		             if (obj == null) {
		                 return null
		            }
		            try {
		                val map = obj as HashMap<String, Object>
		                val id: «getIDType(id, idList)» = map["«id»"].to«IF getIDType(id, idList) != 'Int' || getIDType(id, idList) != 'Double' || getIDType(id, idList) != 'Float' || getIDType(id, idList) != 'Boolean'»String«ELSE»«getIDType(id, idList)»«ENDIF»()
		                var «className.toFirstLower»x: «className»? = «className».«className.toFirstLower»Index.get(id)
		                if («className.toFirstLower»x == null) {
		                    «className.toFirstLower»x = «className».createByPK«className»(id)
		                }
		«FOR b: classParameterList»                «className.toFirstLower»x.«b.substring(0,b.indexOf('.'))» = «IF b.substring(b.indexOf('.')+1) != 'Int' && b.substring(b.indexOf('.')+1) != 'Double' && b.substring(b.indexOf('.')+1) != 'Float' && b.substring(b.indexOf('.')+1) != 'Boolean'»map["«b.substring(0,b.indexOf('.'))»"].toString()«ELSEIF b.substring(b.indexOf('.')+1) == 'Int'»(map["«b.substring(0,b.indexOf('.'))»"] as Long?)!!.toLong().toInt()«ELSEIF b.substring(b.indexOf('.')+1) == 'Double'»(map["«b.substring(0,b.indexOf('.'))»"] as Long?)!!.toLong().toDouble()«ELSEIF b.substring(b.indexOf('.')+1) == 'Float'»(map["«b.substring(0,b.indexOf('.'))»"] as Long?)!!.toLong().toFloat()«ELSEIF b.substring(b.indexOf('.')+1) == 'Boolean'»(map["«b.substring(0,b.indexOf('.'))»"] as Long?)!!.toLong().toBoolean()«ENDIF»
		«ENDFOR»
		                return «className.toFirstLower»x
		            } catch (e: Exception) {
		                return null
		            }
		        }
		
		        fun writeJSONArray(es: ArrayList<«className»>): JSONArray {
		            val result = JSONArray()
		            for (i in 0 until es.size) {
		                val ex: «className» = es[i]
		                val jx = writeJSON(ex)
		                if (jx == null) {
		                	//Null
		                } else {
		                    try {
		                        result.put(jx)
		                    } catch (ee: Exception) {
		                    	//Exception
		                    }
		                }
		            }
		            return result
		        }
		    }
		}
		'''
	}
	
/**
 *    
 * Image Classification Class
 * 
 */
 	
	def String generateImageClassificationKotlin(String appName, MachineLearning ml) {
	if (ml.outputs.length == 1)
	'''
	package com.example.«appName»
	
	import android.content.Context 
	import android.content.res.AssetManager
	import android.graphics.Bitmap
	import android.util.Log
	import org.tensorflow.lite.Interpreter
	import java.io.FileInputStream
	import java.nio.ByteBuffer
	import java.nio.ByteOrder
	import java.nio.MappedByteBuffer
	import java.nio.channels.FileChannel
	import java.util.*
«««	import kotlin.Comparator
	
	class ImageClassifier (myContext: Context) {
	    private val assetManager: AssetManager = myContext.assets
	    private val mModelPath = "«ml.modelName».tflite" //model file name
	    private val mLabelPath = "«ml.outputs.get(0)».txt" //model file inference
	    private var interpreter: Interpreter
	    private var labelList: List<String>
	    private val INPUTSIZE: Int = 224
	    private val PIXELSIZE: Int = 3
	    private val IMAGEMEAN = 0
	    private val IMAGESTD = 255.0f
	    private val MAXRESULTS = 2
	    private val THRESHOLD = 0.4f
	
	    data class Recognition(
	        var id: String = "",
	        var title: String = "",
	        var confidence: Float = 0F
	    )  {
	        override fun toString(): String {
	            return "Title = $title, Confidence = $confidence)"
	        }
	    }
	
	    init {
	        val options = Interpreter.Options()
	        options.setNumThreads(5)
	        options.setUseNNAPI(true)
	        interpreter = Interpreter(loadModelFile(assetManager), options)
	        labelList = loadLabelList(assetManager)
	    }
	
	    private fun loadModelFile(assetManager: AssetManager): MappedByteBuffer {
	        val fileDescriptor = assetManager.openFd(mModelPath)
	        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
	        val fileChannel = inputStream.channel
	        val startOffset = fileDescriptor.startOffset
	        val declaredLength = fileDescriptor.declaredLength
	        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
	    }
	
	    private fun loadLabelList(assetManager: AssetManager): List<String> {
	        return assetManager.open(mLabelPath).bufferedReader().useLines { it.toList() }
	
	    }
	
	    /**
	     * Returns the result after running the recognition with the help of interpreter
	     * on the passed bitmap
	     */
	    fun recognizeImage(bitmap: Bitmap): List<Recognition> {
	        // create a new 224 × 224 bitmap
	        val scaledBitmap = Bitmap.createScaledBitmap(bitmap, INPUTSIZE, INPUTSIZE, false)
	        val byteBuffer = convertBitmapToByteBuffer(scaledBitmap)
	        //a structure to contain the output tensor
	        val result = Array(1) { FloatArray(labelList.size) }
	        interpreter.run(byteBuffer, result)
	        return getSortedResult(result)
	    }
	
	
	    private fun convertBitmapToByteBuffer(bitmap: Bitmap): ByteBuffer {
	        //To store image in a ByteArray:
	        // 224 × 224 × 3 float values between 0 and 1 to represent the image
	        // and 4 bytes make a float.
	        val byteBuffer = ByteBuffer.allocateDirect(4 * INPUTSIZE * INPUTSIZE * PIXELSIZE)
	        byteBuffer.order(ByteOrder.nativeOrder())
	        //turn bitmap into an array of 224 × 224 integers
	        // and copy the pixels in.
	        val intValues = IntArray(INPUTSIZE * INPUTSIZE)
	
	        //iterate through the array, reading the pixels one by one and converting them into normalized floats.
	        bitmap.getPixels(intValues, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
	        var pixel = 0
	        for (i in 0 until INPUTSIZE) {
	            for (j in 0 until INPUTSIZE) {
	                val input = intValues[pixel++]
	
	                byteBuffer.putFloat((((input.shr(16)  and 0xFF) - IMAGEMEAN) / IMAGESTD))
	                byteBuffer.putFloat((((input.shr(8) and 0xFF) - IMAGEMEAN) / IMAGESTD))
	                byteBuffer.putFloat((((input and 0xFF) - IMAGEMEAN) / IMAGESTD))
	            }
	        }
	        return byteBuffer
	    }
	
	    private fun getSortedResult(labelProbArray: Array<FloatArray>): List<Recognition> {

	        val pq = PriorityQueue(
	            MAXRESULTS,
	            Comparator<Recognition> {
	                    (_, _, confidence1), (_, _, confidence2)
	                -> java.lang.Float.compare(confidence1, confidence2) * -1
	                Log.d("Classifier", "confidence1 "+ confidence1)
	                Log.d("Classifier", "confidence2 "+ confidence2)
	            })
	
	        for (i in labelList.indices) {
	            val confidence = labelProbArray[0][i]
	            if (confidence >= THRESHOLD) {
	                pq.add(
	                    Recognition("" + i,
	                    if (labelList.size > i) labelList[i] else "Unknown", confidence)
	                )
	            }
	        }
	        Log.d("Classifier", "pqsize:(%d)".format(pq.size))
	
	        val recognitions = ArrayList<Recognition>()
	        val recognitionsSize = Math.min(pq.size, MAXRESULTS)
	
	        if (pq.size != 0) {
	            for (i in 0 until recognitionsSize) {
	                recognitions.add(pq.poll())
	            }
	        }
	        else {
	            recognitions.add(Recognition("0", "Unknown",100F))
	        }
	
	
	        return recognitions
	    }
	
	}
	'''
	else
	'''
	package com.example.«appName»
	
	import android.content.Context 
	import android.content.res.AssetManager
	import android.graphics.Bitmap
	import android.util.Log
	import org.tensorflow.lite.Interpreter
	import java.io.FileInputStream
	import java.nio.ByteBuffer
	import java.nio.ByteOrder
	import java.nio.MappedByteBuffer
	import java.nio.channels.FileChannel
	import java.util.*
«««	import kotlin.Comparator
	
	class ImageClassifier (myContext: Context) {
	    private val assetManager: AssetManager = myContext.assets
	    private val mModelPath = "«ml.modelName».tflite" //model file name
«««	    private val mLabelPath = "«ml.outputs.get(0)».txt" //model file inference
	    private var interpreter: Interpreter
	    private var labelList: List<String>
	    private val INPUTSIZE: Int = 224
	    private val PIXELSIZE: Int = 3
	    private val IMAGEMEAN = 0
	    private val IMAGESTD = 255.0f
	    private val MAXRESULTS = 2
	    private val THRESHOLD = 0.4f
	
	    data class Recognition(
	        var id: String = "",
	        var title: String = "",
	        var confidence: Float = 0F
	    )  {
	        override fun toString(): String {
	            return "Title = $title, Confidence = $confidence)"
	        }
	    }
	
	    init {
	        val options = Interpreter.Options()
	        options.setNumThreads(5)
	        options.setUseNNAPI(true)
	        interpreter = Interpreter(loadModelFile(assetManager), options)
	        labelList = listOf («FOR e: ml.outputs SEPARATOR ','»"«e»"«ENDFOR»)
	    }
	
	    private fun loadModelFile(assetManager: AssetManager): MappedByteBuffer {
	        val fileDescriptor = assetManager.openFd(mModelPath)
	        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
	        val fileChannel = inputStream.channel
	        val startOffset = fileDescriptor.startOffset
	        val declaredLength = fileDescriptor.declaredLength
	        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
	    }
«««	
«««	    private fun loadLabelList(assetManager: AssetManager): List<String> {
«««	        return assetManager.open(mLabelPath).bufferedReader().useLines { it.toList() }
«««	
«««	    }
	
	    /**
	     * Returns the result after running the recognition with the help of interpreter
	     * on the passed bitmap
	     */
	    fun recognizeImage(bitmap: Bitmap): List<Recognition> {
	        // create a new 224 × 224 bitmap
	        val scaledBitmap = Bitmap.createScaledBitmap(bitmap, INPUTSIZE, INPUTSIZE, false)
	        val byteBuffer = convertBitmapToByteBuffer(scaledBitmap)
	        //a structure to contain the output tensor
	        val result = Array(1) { FloatArray(labelList.size) }
	        interpreter.run(byteBuffer, result)
	        return getSortedResult(result)
	    }
	
	
	    private fun convertBitmapToByteBuffer(bitmap: Bitmap): ByteBuffer {
	        //To store image in a ByteArray:
	        // 224 × 224 × 3 float values between 0 and 1 to represent the image
	        // and 4 bytes make a float.
	        val byteBuffer = ByteBuffer.allocateDirect(4 * INPUTSIZE * INPUTSIZE * PIXELSIZE)
	        byteBuffer.order(ByteOrder.nativeOrder())
	        //turn bitmap into an array of 224 × 224 integers
	        // and copy the pixels in.
	        val intValues = IntArray(INPUTSIZE * INPUTSIZE)
	
	        //iterate through the array, reading the pixels one by one and converting them into normalized floats.
	        bitmap.getPixels(intValues, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
	        var pixel = 0
	        for (i in 0 until INPUTSIZE) {
	            for (j in 0 until INPUTSIZE) {
	                val input = intValues[pixel++]
	
	                byteBuffer.putFloat((((input.shr(16)  and 0xFF) - IMAGEMEAN) / IMAGESTD))
	                byteBuffer.putFloat((((input.shr(8) and 0xFF) - IMAGEMEAN) / IMAGESTD))
	                byteBuffer.putFloat((((input and 0xFF) - IMAGEMEAN) / IMAGESTD))
	            }
	        }
	        return byteBuffer
	    }
	
	    private fun getSortedResult(labelProbArray: Array<FloatArray>): List<Recognition> {

	        val pq = PriorityQueue(
	            MAXRESULTS,
	            Comparator<Recognition> {
	                    (_, _, confidence1), (_, _, confidence2)
	                -> java.lang.Float.compare(confidence1, confidence2) * -1
	                Log.d("Classifier", "confidence1 "+ confidence1)
	                Log.d("Classifier", "confidence2 "+ confidence2)
	            })
	
	        for (i in labelList.indices) {
	            val confidence = labelProbArray[0][i]
	            if (confidence >= THRESHOLD) {
	                pq.add(
	                    Recognition("" + i,
	                    if (labelList.size > i) labelList[i] else "Unknown", confidence)
	                )
	            }
	        }
	        Log.d("Classifier", "pqsize:(%d)".format(pq.size))
	
	        val recognitions = ArrayList<Recognition>()
	        val recognitionsSize = Math.min(pq.size, MAXRESULTS)
	
	        if (pq.size != 0) {
	            for (i in 0 until recognitionsSize) {
	                recognitions.add(pq.poll())
	            }
	        }
	        else {
	            recognitions.add(Recognition("0", "Unknown",100F))
	        }
	
	
	        return recognitions
	    }
	
	}
	'''
	}
	
/**
 *    
 * Audio Classification Class
 * 
 */
 	
	def String generateAudioClassificationKotlin(String appName) {
	'''
	package com.example.«appName»
		
	import android.content.Context 
	import com.arthenica.ffmpegkit.FFmpegKit
	import com.google.common.io.LittleEndianDataInputStream
	import org.tensorflow.lite.support.label.Category
	import org.tensorflow.lite.task.audio.classifier.AudioClassifier
	import java.io.EOFException
	import java.io.File
	import java.io.FileInputStream
	import java.io.IOException
	import java.lang.StringBuilder
	import java.util.*
	
	class AudioClassifier (myContext: Context) {
	    var modelPath = "yamnet_classification.tflite" //Model name
	    var probabilityThreshold = 0.3f
	    lateinit var classifier: AudioClassifier
	
	    init {
	        // Loading the model from the assets folder
	        try {
	            classifier = AudioClassifier.createFromFile(myContext, modelPath)
	        } catch (e: IOException) {
	            e.printStackTrace()
	        }
	    }
	
	    fun recognizeAudio (file: File) : String {
	        val audioTensor = classifier.createInputTensorAudio()
	
	        // input file
	        val srcFile = file
	
	        // temp file
	        val tempFile = File.createTempFile(System.currentTimeMillis().toString(),".wav")
	
	        if (!tempFile.exists()) {
	            tempFile.createNewFile()
	        }
	
	        // make input file required input for model model
	        FFmpegKit.execute("-i $srcFile -ar 16000 -ac 1 -y ${tempFile.absolutePath}")
	
	        val musicList = ArrayList<Short>()
	
	        // read file
	        val dis = LittleEndianDataInputStream(FileInputStream(tempFile))
	        while (true) {
	            try {
	                val d = dis.readShort()
	                musicList.add(d)
	            } catch (e: EOFException) {
	                break
	            }
	        }
	        // The input must be normalized to floats between -1 and 1.
	        // To normalize it, we just need to divide all the values by 2**16 or in our
	        //code, MAX_ABS_INT16 = 32768
	        val floatsForInference = FloatArray(musicList.size)
	        for ((index, value) in musicList.withIndex()) {
	            floatsForInference[index] = (value / 32768F)
	        }
	
	        audioTensor.load(floatsForInference)
	        val output = classifier.classify(audioTensor)
	
	        // Filtering out classifications with low probability
	        val finalOutput: MutableList<Category> = ArrayList()
	        for (classifications in output) {
	            for (category in classifications.categories) {
	                if (category.score > probabilityThreshold) {
	                    finalOutput.add(category)
	                }
	            }
	        }
	
	        // Sorting the results
	        Collections.sort(
	            finalOutput
	        ) { o1: Category, o2: Category -> (o1.score - o2.score).toInt() }
	
	        // Creating a multiline string with the filtered results
	        val outputStr = StringBuilder()
	        for (i in finalOutput.indices) {
	            if (i < 1) {
	                outputStr.append("\n").append(finalOutput[i].label)
	                    .append(": ").append(finalOutput[i].score)}
	        }
	
	        return outputStr.toString()
	    }
	}
	'''
	}
	
/**
 *    
 * SensorEventKotlin Class
 * 
 */
 	
	def String generateMySensorEventKotlin(String appName, List<String> sensorList) {
	'''
	package com.example.«appName»
	
	enum class SensorType(i: Int) {
	«FOR i: 0..sensorList.length-1 SEPARATOR ', '»«sensorList.get(i)»(«i+1»)
	«ENDFOR»
	}
	
	class MySensorEvent {
	    var type = SensorType.«sensorList.get(0)»
	    var value = ""
	    «FOR name: sensorList»
	    var data«name.toLowerCase.toFirstUpper» : FloatArray = FloatArray(«IF name == 'LIGHT' || name == 'TEMPERATURE' || name == 'STEP_COUNTER'»1«ELSE»3«ENDIF»)
	    «ENDFOR»
	
	}
	'''
	}
	
/**
 *    
 * ModelPreferencesManager Class
 * 
 */
 
	def String generateModelPreferencesManagersKotlin (String appName) {
	'''
	
	package com.example.«appName»
	
	import android.content.Context
	import android.content.SharedPreferences
	import com.google.gson.GsonBuilder
	
	/**
	 * Singleton class for managing preferences for POJO or model class's object.
	 */
	object ModelPreferencesManager {
	
	    //Shared Preference field used to save and retrieve JSON string
	    lateinit var preferences: SharedPreferences
	
	    fun with(context: Context, name: String) {
	        preferences = context.getSharedPreferences(
	            name, Context.MODE_PRIVATE)
	    }
	
	    /**
	     * Saves object into the Preferences.
	     **/
	    fun <T> put(`object`: T, key: String) {
	        //Convert object to JSON String.
	        val jsonString = GsonBuilder().create().toJson(`object`)
	        //Save that String in SharedPreferences
	        preferences.edit().putString(key, jsonString).apply()
	    }
	
	    /**
	     * Used to retrieve object from the Preferences.
	     **/
	    inline fun <reified T> get(key: String): T? {
	        //We read JSON String which was saved.
	        val value = preferences.getString(key, null)
	        //JSON String was found which means object can be read.
	        //We convert this JSON String to model object. Parameter "c" (of
	        //type Class < T >" is used to cast.
	        return GsonBuilder().create().fromJson(value, T::class.java)
	    }
	}
	'''
	}
	
/**
 *    
 * Circle XML 
 * 
 */
 
	def String generateCircleXMLKotlin () {
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
		    <item>
		        <shape
		            android:shape="ring"
		            android:thicknessRatio="16"
		            android:useLevel="false">
		            <solid android:color="#DDD" />
		        </shape>
		    </item>
		    <item>
		        <rotate
		            android:fromDegrees="270"
		            android:toDegrees="270">
		            <shape
		                android:shape="ring"
		                android:thicknessRatio="16"
		                android:useLevel="true">
		                <gradient
		                    android:endColor="@color/design_default_color_primary"
		                    android:startColor="@color/design_default_color_primary_variant"
		                    android:type="sweep" />
		            </shape>
		        </rotate>
		    </item>
		    <item android:id="@android:id/secondaryProgress">
		        <rotate
		            android:fromDegrees="270"
		            android:toDegrees="270">
		            <shape
		                android:shape="ring"
		                android:thicknessRatio="16"
		                android:useLevel="true">
		                <gradient
		                    android:endColor="#80ffd300"
		                    android:startColor="#80ffd300"
		                    android:type="sweep" />
		            </shape>
		        </rotate>
		    </item>
		</layer-list>
		'''
	}	
	
	def String generateStyleXMLKotlin () {
		'''
		<resources>
		    <!-- Base application theme. -->
		    <style name="AppTheme" parent="Theme.AppCompat.Light.DarkActionBar">
		        <!-- Customize your theme here. -->
		        <item name="colorPrimary">@color/design_default_color_primary</item>
		        <item name="colorPrimaryDark">@color/design_default_color_primary_dark</item>
		        <item name="colorAccent">@color/design_default_color_primary_variant</item>
		    </style>
		
		    <style name="CircularDeterminateProgressBar">
		        <item name="android:indeterminateOnly">false</item>
		        <item name="android:progressDrawable">@drawable/circle</item>
		    </style>
		
		</resources>
		'''
	}

}