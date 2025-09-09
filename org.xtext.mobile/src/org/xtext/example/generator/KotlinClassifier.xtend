package org.xtext.example.generator

import com.google.inject.Inject
import java.util.ArrayList
import java.util.List
import org.xtext.example.mobile.Activity
import org.xtext.example.mobile.Class
import org.xtext.example.mobile.EnumLiteral
import org.xtext.example.mobile.Enumeration
import org.xtext.example.mobile.ExtendedBy
import org.xtext.example.mobile.Invariant
import org.xtext.example.mobile.Usecase
import org.xtext.example.mobile.Parameter
import org.xtext.example.mobile.DataType
import org.eclipse.xtext.naming.IQualifiedNameProvider
import org.xtext.example.mobile.MachineLearning
import org.xtext.example.mobile.BasicExpression
import org.xtext.example.mobile.Stereotype
import org.xtext.example.mobile.ExecuteExpression
import org.xtext.example.mobile.BasicStatements
import org.xtext.example.mobile.ReturnStatement
import org.xtext.example.mobile.Collection
import org.xtext.example.mobile.Precondition
import org.xtext.example.mobile.Expression

/**
 *   
 * Generate MainActivity, Fragments, FragmentAdapter
 * Usecase
 */
 
class KotlinClassifier {  

	@Inject extension KotlinClassifierElements 
	@Inject extension MobileExpressionsInterpreterKotlin    
	@Inject extension IQualifiedNameProvider
    
    var date = false
    var returnStatement = false
    var written1 = false
    var written2 = false
    var written3 = false
    var written4 = false
    var written5 = false
    var typed = false
    var typed2 = false
    var typed3 = false
    var x = 0
    var List<String> contansOnListFragmentInteractionListener = new ArrayList<String>()
    

/**
 *    
 * Main Screen Kotlin
 * 
 */	
	
	def String generateMainScreenKotlin (List<Usecase> usecase,  Integer fragmentsNumbers, List<String> uiElementsTypeList, List<String> sensorList) {
		var usecaseTask = ""
		val singleUsecase = usecase.get(0)
		if (usecase.length == 1)
		for (use: usecase) 
		 	usecaseTask = getTask(use)
		//tap app
		if (fragmentsNumbers > 1)
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<androidx.coordinatorlayout.widget.CoordinatorLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:app="http://schemas.android.com/apk/res-auto"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    tools:context=".MainActivity">
		
		    <com.google.android.material.appbar.AppBarLayout
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content">
		
		        <com.google.android.material.tabs.TabLayout
		            android:id="@+id/tabs"
		            android:layout_width="match_parent"
		            android:layout_height="wrap_content" />
		
		    </com.google.android.material.appbar.AppBarLayout>
		
		    <androidx.viewpager.widget.ViewPager
		        android:id="@+id/view_pager"
		        android:layout_width="match_parent"
		        android:layout_height="match_parent"
		        app:layout_behavior="@string/appbar_scrolling_view_behavior" />
		
		</androidx.coordinatorlayout.widget.CoordinatorLayout>
		'''
		//single page app
		else if (usecaseTask.contains('classify'))
		'''«FOR item: singleUsecase.usecaseBodyElement»
		«IF item instanceof MachineLearning»
		«IF item.type.toString == 'image'»
		<?xml version="1.0" encoding="utf-8"?>
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".MainActivity" >
		    
		        <TableRow>
		        	<TextView
		        	     android:id="@+id/imageViewLabel"
		        	     android:textStyle="bold"
		        	     android:background="#EEFFBB"
		        	     android:text="Image:" />
		        	<ImageView
		        	      android:id="@+id/imageView"
		        	      tools:srcCompat="@tools:sample/avatars"
		        	      android:layout_width="fill_parent"
		        	      android:layout_height="300dp"
		        	      android:layout_span="4" />
		        </TableRow>
		        <TableRow>
		        	<TextView
		        		android:id="@+id/textViewLabel"
		        		android:textStyle="bold"
		        		android:background="#EEFFBB"
		        		android:text="Result:" />
		            <TextView
		                android:id="@+id/textView"
		                android:textStyle="bold"
		                android:layout_span="4" />
		        </TableRow>
		        <TableRow>
		            <Button
		                android:id="@+id/buttonPickPhoto"
		                android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:background="#AAAAFF"
		                android:layout_column="1"
		                android:text="Pick Photo" 
		                android:onClick="onPickImage"/>
		         </TableRow>
		         <TableRow>
		            <Button
		                android:id="@+id/buttonTakePhoto"
		                android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:background="#AAAAFF"
		                android:layout_column="3"
		                android:text="Take Photo"
		                android:onClick="onTakeImage" />
		        </TableRow>
		        <TableRow>
		            <Button
		                android:id="@+id/buttonTest"
		                android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:background="#AAAAFF"
		                android:layout_column="1"
		                android:text="Classify" 
		                android:onClick="«singleUsecase.name»OK"/>
«««					<Button
«««				      android:id="@+id/«singleUsecase.name»OK"
«««				      android:layout_width="wrap_content"
«««				      android:layout_height="wrap_content"
«««				      android:background="#AAAAFF"
«««				      android:layout_column="3"
«««				      android:text="Save"
«««				      android:onClick="«singleUsecase.name»OK" />
		        </TableRow>		
		</TableLayout>
		«ELSEIF item.type.toString == 'audio'»
		<?xml version="1.0" encoding="utf-8"?>
		<LinearLayout
		    xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:orientation="vertical"
		    tools:context=".MainActivity">
		
		    <Button
		        android:id="@+id/buttonRecord"
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content"
		        android:onClick="onClick"
		        android:layout_marginTop="100dp"
		        android:text="Record"/>
		
		    <Button
		        android:id="@+id/buttonPlayRecording"
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content"
		        android:onClick="onClick"
		        android:text="Play Record"/>
		
		    <Button
		        android:id="@+id/buttonAnalysing"
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content"
		        android:onClick="onClick"
		        android:text="Classify"/>
		
		    <TextView
		        android:id="@+id/outputTextViewabel"
		        android:layout_width="wrap_content"
		        android:layout_height="wrap_content"
		        android:text="Classification Result:" />
		
		    <TextView
		        android:id="@+id/outputTextView"
		        android:textStyle="bold"
		        android:layout_width="wrap_content"
		        android:layout_height="wrap_content" />
		
		</LinearLayout>
		«ELSEIF item.type.toString == 'numData'»
		<?xml version="1.0" encoding="utf-8"?>
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		             xmlns:tools="http://schemas.android.com/tools"
		             android:layout_width="match_parent"
		             android:layout_height="match_parent"
		             android:stretchColumns="1"
		             tools:context=".MainActivity" >

		«FOR element: usecase»
		«FOR par : uiElementsTypeList»
		«IF par.contains('TextField') &&  par.substring(par.indexOf('%')+1,par.indexOf('&'))==element.name»    <TableRow>
				  <TextView
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Label"
				      android:textStyle="bold"
				      android:background="#EEFFBB"
				      android:text="«par.substring(0,par.indexOf('.')).toFirstUpper»:" />
				  <EditText
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Field"
		«IF par.substring(par.indexOf('&')+1,par.indexOf('&')+1)=="Double" || par.substring(par.indexOf('&')+1)=="Int" || par.substring(par.indexOf('&')+1)=="Float"»		android:inputType="number|numberDecimal"«ENDIF»
				      android:layout_span="4" />
			</TableRow>
		«ELSEIF par.contains('Spinner') &&  par.substring(par.indexOf('%')+1,par.indexOf('&'))==element.name»    <TableRow>
				 <TextView
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Label"
				      android:textStyle="bold"
				      android:background="#EEFFBB"
				      android:text="«par.substring(0,par.indexOf('.')).toFirstUpper»:" />
				 <Spinner
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Spinner"
				      android:layout_width="fill_parent"
				      android:layout_height="wrap_content"
				      android:layout_span="4" />
			</TableRow>
		«ELSEIF par.contains('RadioGroup') &&  par.substring(par.indexOf('%')+1,par.indexOf('&'))== element.name»    <TableRow>
				<TextView    
					  android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Label"
«««				      android:hint="«par.substring(0,par.indexOf('.'))»"
				      android:textStyle="bold"
				      android:background="#EEFFBB"
				      android:text="«par.substring(0,par.indexOf('.')).toFirstUpper»:" />
				<RadioGroup
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Group"
				      android:orientation="horizontal"
				      android:layout_span="4"
				      android:layout_width="fill_parent"
				      android:layout_height="wrap_content" >
				
				<RadioButton
					  android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»«par.substring(par.indexOf('$')+1,par.indexOf('%')).toFirstUpper»"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:text="«par.substring(par.indexOf('$')+1,par.indexOf('%')).toFirstUpper»" />
				
				<RadioButton
					  android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»«par.substring(par.indexOf('&')+1).toFirstUpper»"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:text="«par.substring(par.indexOf('&')+1).toFirstUpper»" />
				
				</RadioGroup>
		    </TableRow>
		 «ENDIF»
		«ENDFOR»
		    <TableRow>
				<Button
				      android:id="@+id/«element.name»OK"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:background="#AAAAFF"
				      android:layout_column="1"
				      android:text="OK"
				      android:onClick="«element.name»OK" />
			    <Button
				      android:id="@+id/«element.name»Cancel"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:background="#FFAAAA"
				      android:layout_column="3"
				      android:text="Cancel"
				      android:onClick="«element.name»Cancel" />
			</TableRow>
				    
			<TableRow>
				<TextView
					  android:id="@+id/«element.name»ResultLabel"
					  android:textStyle="bold"
					  android:background="#EEFFBB"
					  android:text="Result:" />
				<TextView
					  android:id="@+id/«element.name»Result" 
					  android:textStyle="bold"
					  android:layout_span="4" />
			 </TableRow>
		«ENDFOR»
		
		</TableLayout>
		
		«ELSEIF item.type.toString == 'sensorData'»
				<?xml version="1.0" encoding="utf-8"?>
				<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
				    xmlns:tools="http://schemas.android.com/tools"
				    android:layout_width="match_parent"
				    android:layout_height="match_parent"
				    tools:context=".MainActivity">
				    <TableLayout
				        android:layout_width="match_parent"
				        android:layout_height="match_parent"
				        android:stretchColumns="1">
				«FOR sensor : sensorList»    <TableRow>
				            <!-- «sensor.toLowerCase.toFirstUpper» Sensor Output -->
				            <TextView
				                android:id="@+id/«sensor.toLowerCase»SensorLabel"
				                android:layout_width="wrap_content" 
				                android:layout_height="wrap_content"
				                android:textStyle="bold"
				                android:text="«sensor.toLowerCase.toFirstLower» Sensor: "/>
				        </TableRow>
				        <TableRow>
				            <TextView 
				                android:id="@+id/«sensor.toLowerCase»SensorValue"
				                android:textStyle="bold"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:text=""/>
				       </TableRow>
						«ENDFOR»

		        <TableRow>
		            <TextView
		                android:id="@+id/resultLabel"
		                android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:textStyle="bold"
				        android:background="#EEFFBB"
		                android:text="Classification Result:" />
		
		            <TextView
		                android:id="@+id/result"
		                android:layout_span="4" />
		        </TableRow>
		        
						<TableRow>
						      <Button
						           android:id="@+id/buttonStart"
				                   android:layout_width="0dp"
					               android:layout_height="wrap_content"
			 	                   android:layout_weight="1"
						           android:onClick="start"
						           android:text="Start" />
						 </TableRow>
						 <TableRow>
						      <Button
						           android:id="@+id/buttonStop"
						           android:layout_width="0dp"
						           android:layout_height="wrap_content"
					               android:layout_weight="1"
						           android:onClick="stop"
						           android:text="Stop" />
						 </TableRow>
					</TableLayout>
				</FrameLayout>
		«ENDIF»
		«ENDIF»
		«ENDFOR»
		'''
		else if (usecaseTask.contains('light') ||  usecaseTask.contains('temperature') ||  usecaseTask.contains('accelerometer') ||  usecaseTask.contains('gravity') ||  usecaseTask.contains('gyroscope') ||  usecaseTask.contains('step_counter'))
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    tools:context=".MainActivity">
		    <TableLayout
		        android:layout_width="match_parent"
		        android:layout_height="match_parent"
		        android:stretchColumns="1">
		«FOR sensor : sensorList»    <TableRow>
		            <!-- «sensor.toLowerCase.toFirstUpper» Sensor Output -->
		            <TextView
		                android:id="@+id/«sensor.toLowerCase»SensorLabel"
		                android:layout_width="wrap_content" 
		                android:layout_height="wrap_content"
		                android:textStyle="bold"
		                android:text="«sensor.toLowerCase.toFirstLower» Sensor: "/>
		        </TableRow>
		        <TableRow>
		            <TextView 
		                android:id="@+id/«sensor.toLowerCase»SensorValue"
		                android:textStyle="bold"
		                android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:text=""/>
		       </TableRow>
				«ENDFOR»
				<TableRow>
				      <Button
				           android:id="@+id/buttonStart"
		                   android:layout_width="0dp"
			               android:layout_height="wrap_content"
	 	                   android:layout_weight="1"
				           android:onClick="start"
				           android:text="Start" />
				 </TableRow>
				 <TableRow>
				      <Button
				           android:id="@+id/buttonStop"
				           android:layout_width="0dp"
				           android:layout_height="wrap_content"
			               android:layout_weight="1"
				           android:onClick="stop"
				           android:text="Stop" />
				 </TableRow>
			</TableLayout>
		</FrameLayout>
		'''
		else
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		             xmlns:tools="http://schemas.android.com/tools"
		             android:layout_width="match_parent"
		             android:layout_height="match_parent"
		             android:stretchColumns="1"
		             tools:context=".MainActivity" >

		«FOR element: usecase»
		«FOR par : uiElementsTypeList»
		«IF par.contains('TextField') &&  par.substring(par.indexOf('%')+1,par.indexOf('&'))==element.name»    <TableRow>
				  <TextView
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Label"
				      android:textStyle="bold"
				      android:background="#EEFFBB"
				      android:text="«par.substring(0,par.indexOf('.')).toFirstUpper»:" />
				  <EditText
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Field"
		«IF par.substring(par.indexOf('&')+1,par.indexOf('&')+1)=="Double" || par.substring(par.indexOf('&')+1)=="Int" || par.substring(par.indexOf('&')+1)=="Float"»		android:inputType="number|numberDecimal"«ENDIF»
				      android:layout_span="4" />
			</TableRow>
		«ELSEIF par.contains('Spinner') &&  par.substring(par.indexOf('%')+1,par.indexOf('&'))==element.name»    <TableRow>
				 <TextView
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Label"
				      android:textStyle="bold"
				      android:background="#EEFFBB"
				      android:text="«par.substring(0,par.indexOf('.')).toFirstUpper»:" />
				 <Spinner
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Spinner"
				      android:layout_width="fill_parent"
				      android:layout_height="wrap_content"
				      android:layout_span="4" />
			</TableRow>
		«ELSEIF par.contains('RadioGroup') &&  par.substring(par.indexOf('%')+1,par.indexOf('&'))== element.name»    <TableRow>
				<TextView    
					  android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Label"
				      android:textStyle="bold"
				      android:background="#EEFFBB"
				      android:text="«par.substring(0,par.indexOf('.')).toFirstUpper»:" />
				<RadioGroup
				      android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»Group"
				      android:orientation="horizontal"
				      android:layout_span="4"
				      android:layout_width="fill_parent"
				      android:layout_height="wrap_content" >
				
				<RadioButton
					  android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»«par.substring(par.indexOf('$')+1,par.indexOf('%')).toFirstUpper»"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:text="«par.substring(par.indexOf('$')+1,par.indexOf('%')).toFirstUpper»" />
				
				<RadioButton
					  android:id="@+id/«element.name»«par.substring(0,par.indexOf('.')).toFirstUpper»«par.substring(par.indexOf('&')+1).toFirstUpper»"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:text="«par.substring(par.indexOf('&')+1).toFirstUpper»" />
				
				</RadioGroup>
		    </TableRow>
		 «ENDIF»
		«ENDFOR»
		«IF usecaseTask.contains('circleProgressBar')»
	    <TableRow>
	        <TextView
	            android:id="@+id/progressBarLabel"
	            android:hint="Target calories"
	            android:textStyle="bold"
	            android:background="#EEFFBB"
	            android:text="Progress Bar:" />
	        <ProgressBar
	            android:id="@+id/progressBar"
	            style="@style/CircularDeterminateProgressBar"
	            android:layout_width="200dp"
	            android:layout_height="200dp" />
	    </TableRow>
	    
	    <TableRow>
	        <TextView
	            android:id="@+id/percentProgressBarLabel"
	            android:hint="Target calories"
	            android:textStyle="bold"
	            android:background="#EEFFBB"
	            android:text="Percent:" />
	        <TextView
	            android:id="@+id/percentProgressBar"
	            android:layout_width="wrap_content"
	            android:layout_height="wrap_content"
	            android:textAppearance="@style/TextAppearance.AppCompat.Large" />
	    </TableRow>
	    «ENDIF»
		    <TableRow>
				<Button
				      android:id="@+id/«element.name»OK"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:background="#AAAAFF"
				      android:layout_column="1"
				      android:text="OK"
				      android:onClick="«element.name»OK" />
			    <Button
				      android:id="@+id/«element.name»Cancel"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:background="#FFAAAA"
				      android:layout_column="3"
				      android:text="Cancel"
				      android:onClick="«element.name»Cancel" />
			</TableRow>
				    
			<TableRow>
				<TextView
					  android:id="@+id/«element.name»ResultLabel"
					  android:textStyle="bold"
					  android:background="#EEFFBB"
					  android:text="Result:" />
				<TextView
					  android:id="@+id/«element.name»Result" 
					  android:textStyle="bold"
					  android:layout_span="4" />
			</TableRow>
		«ENDFOR»
		
		</TableLayout>
		
		'''
	}
	    
/**
 *    
 * MainActivity Class with menu if exists
 * 
 */	

	def String generateMainClassKotlin(List<Usecase> usecase, Integer fragmentsNumbers, List<String> classNameList, List<String> idList, String appName, List<String> spinnerNamesList, List<String> uiElementsList2, List<String> uiElementsTypeList, List<String> uiallList, List<String> uiallDeleteList, List<String> uiallParameterList, List<String> sensorList) {
		//Tap app
		var usecaseTask = ""
		var usecaseName = ""
		var par = ""
		val singleUsecase = usecase.get(0)
		if (usecase.length == 1)
		for (use: usecase) {
		 	usecaseTask = getTask(use)
		 	usecaseName = use.name.toFirstLower
		 	for (parameter: use.params)
		 	if (parameter.type.get.toString =='Bitmap')
		 	    par = parameter.name.toFirstUpper
		 }
		
		if ( fragmentsNumbers > 1)
	 	'''
	 	package com.example.«appName»
	 	
	 	import androidx.appcompat.app.AppCompatActivity
	 	import android.os.Bundle
	 	import androidx.viewpager.widget.ViewPager

	 	import com.google.android.material.tabs.TabLayout
	 	
	 	class MainActivity : AppCompatActivity()«FOR constant: contansOnListFragmentInteractionListener»«IF constant.contains(appName)», «constant.substring(0,constant.indexOf("."))».OnList«constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»FragmentInteractionListener«ENDIF»«ENDFOR»  {
	 	        
	 	       	private lateinit var model: ModelFacade
	 	       	
	 	       	override fun onCreate(savedInstanceState: Bundle?) {
	 	       	      super.onCreate(savedInstanceState)
	 	       	      setContentView(R.layout.activity_main)
	 	       	
	 	       	      val myPagerAdapter = PagerAdapter(this, supportFragmentManager)
	 	       	      val viewpager: ViewPager = findViewById(R.id.view_pager)
	 	       	      viewpager.adapter = myPagerAdapter
	 	       	      val tabs: TabLayout = findViewById(R.id.tabs)
	 	       	      tabs.setupWithViewPager(viewpager)
	 	       	      model = ModelFacade.getInstance(this)
	 	       	}
	 	       	
	 	«FOR constant: contansOnListFragmentInteractionListener»«IF constant.contains(appName)»       	override fun onList«constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»FragmentInteraction(item: «constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»VO) {
	 	       		  model.setSelected«constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»(item)
	 	       	}«ENDIF»
	 	       		 	       	
	 	«ENDFOR»

«««	 	       	«menuKotlin»
	 	    }
	 	'''
	 	//Single page app
		else if (usecaseTask.contains('classify'))
		'''«FOR item: singleUsecase.usecaseBodyElement»
		«IF item instanceof MachineLearning»
		«IF item.type.toString == 'image'»
		package com.example.«appName»
		
		import android.Manifest
		import android.content.Intent
		import android.content.pm.PackageManager
		import android.graphics.Bitmap
		import android.graphics.BitmapFactory
		import android.graphics.ImageDecoder
		import android.graphics.Matrix
		import android.graphics.drawable.BitmapDrawable
		import android.media.ExifInterface
		import android.net.Uri
		import android.os.Build
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.os.Environment
		import android.provider.MediaStore
		import android.util.Base64
		import android.util.Log
		import android.view.View
		import android.widget.ImageView
		import android.widget.TextView
		import android.widget.Toast
		import androidx.core.content.ContextCompat
		import androidx.core.content.FileProvider
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.launch
		import java.io.ByteArrayOutputStream
		import java.io.File
		import java.io.IOException
		import java.text.SimpleDateFormat
		import java.util.*
		
		class MainActivity : AppCompatActivity() {
			lateinit  var «usecaseName»Bean : «usecaseName.toFirstUpper»Bean
		
			val logTag = "MLImageHelper"
			val captureImageActivityRequestCode = 1034
			val pickImageActivityRequestCode = 1064
			val requestReadExternalStorage = 2031
			lateinit var photoFile: File
		
			private lateinit var inputImageView: ImageView
			private lateinit var outputTextView: TextView
			var imgData: String = ""		        
		       	
		       	override fun onCreate(savedInstanceState: Bundle?) {
		       	      super.onCreate(savedInstanceState)
		       	      setContentView(R.layout.activity_main)
		
					//Object declaration
					«usecaseName»Bean = «usecaseName.toFirstUpper»Bean (this)
		
					//UI components declaration
					inputImageView = findViewById(R.id.imageView)
					outputTextView = findViewById(R.id.textView)
		
					if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE), requestReadExternalStorage)
					}
		       	}
		
			fun onTakeImage(view: View?) {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
				// Create a File reference for future access
				photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
		
				// wrap File object into a content provider
				// required for API >= 24
				// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
				val fileProvider = FileProvider.getUriForFile(
					this, "com.example.«appName»",
					photoFile)
				intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(this.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					this?.startActivityForResult(intent, captureImageActivityRequestCode)
				}
			}
		
			// Returns the File for a photo stored on disk given the fileName
			fun getPhotoFileUri(fileName: String): File {
				// Get safe storage directory for photos
				// Use `getExternalFilesDir` on Context to access package-specific directories.
				// This way, we don't need to request external read/write runtime permissions.
				val mediaStorageDir: File =
					File(this.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
		
				// Create the storage directory if it does not exist
				if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
					Log.d(logTag, "failed to create directory")
				}
		
				// Return the file target for the photo based on filename
				return File(mediaStorageDir.path + File.separator + fileName)
			}
		
			/**
			 * getCapturedImage():
			 * Decodes and crops the captured image from camera.
			 */
			private fun getCapturedImage(): Bitmap {
				// Get the dimensions of the View
				val targetW = inputImageView.width
				val targetH = inputImageView.height
		
				var bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = true
		
				BitmapFactory.decodeFile(photoFile.absolutePath)
				val photoW = bmOptions.outWidth
				val photoH = bmOptions.outHeight
				val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
		
				bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = false
				bmOptions.inSampleSize = scaleFactor
				bmOptions.inMutable = true
				return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
			}
		
			private fun rotateIfRequired(bitmap: Bitmap) {
				try {
					val exifInterface = ExifInterface(
						photoFile.absolutePath
					)
					val orientation = exifInterface.getAttributeInt(
						ExifInterface.TAG_ORIENTATION,
						ExifInterface.ORIENTATION_UNDEFINED
					)
					if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
						rotateImage(bitmap, 90f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
						rotateImage(bitmap, 180f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
						rotateImage(bitmap, 270f)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
			}
		
			/**
			 * Rotate the given bitmap.
			 */
			private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
				val matrix = Matrix()
				matrix.postRotate(angle)
				return Bitmap.createBitmap(
					source, 0, 0, source.width, source.height,
					matrix, true
				)
			}
		
			fun onPickImage(view: View?) {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(Intent.ACTION_GET_CONTENT)
				intent.type = "image/*"
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(this.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					startActivityForResult(intent, pickImageActivityRequestCode)
				}
			}
		
			protected fun loadFromUri(photoUri: Uri?): Bitmap? {
				var image: Bitmap? = null
				try {
					image = if (Build.VERSION.SDK_INT > 27) {
						val source = ImageDecoder.createSource(
							this.getContentResolver(),
							photoUri!!
						)
						ImageDecoder.decodeBitmap(source)
					} else {
						MediaStore.Images.Media.getBitmap(this.getContentResolver(), photoUri)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
				return image
			}
		
			override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
				super.onActivityResult(requestCode, resultCode, data)
				if (requestCode == captureImageActivityRequestCode) {
					if (resultCode == RESULT_OK) {
						val bitmap = getCapturedImage()
						rotateIfRequired(bitmap)
						inputImageView.setImageBitmap(bitmap)
					} else { // Result was a failure
						Toast.makeText(this, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
					}
				} else if (requestCode == pickImageActivityRequestCode) {
					if (resultCode == RESULT_OK) {
						val takenImage = loadFromUri(data?.data)
						inputImageView.setImageBitmap(takenImage)
					} else { // Result was a failure
						Toast.makeText(this, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
					}
				}
			}
		
			fun «usecaseName»OK (v: View?) {
				if (inputImageView.getDrawable() != null) {
					//Convert image to bitmap
					val bitmap = (inputImageView.getDrawable() as BitmapDrawable).getBitmap()
					val stream = ByteArrayOutputStream()
					bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
					val image = stream.toByteArray()
		
					// Android Bitmap to Base64 String
					val encoded = Base64.encodeToString(image, Base64.DEFAULT)
		
					imgData = encoded
					«usecaseName»Bean.set«par»(imgData)
		
					if («usecaseName»Bean.is«usecaseName.toFirstUpper»Error()) {
						Log.w(javaClass.name, «usecaseName»Bean.errors())
						Toast.makeText(this, "Errors: " + «usecaseName»Bean.errors(), Toast.LENGTH_LONG).show()
					} else {
						viewLifecycleOwner.lifecycleScope.launchWhenStarted {
							outputTextView.setText(«usecaseName»Bean.«usecaseName»()) }
					}
				} else {
					Toast.makeText(this, "Please select or take an image!", Toast.LENGTH_SHORT).show()
				}
			}
			
		}		
		«ELSEIF item.type.toString == 'audio'»
		package com.example.«appName»
		
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import android.media.MediaPlayer
		import android.media.MediaRecorder
		import android.os.Build
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.util.Log
		import android.view.View
		import android.widget.Button
		import android.widget.TextView
		import android.widget.Toast
		import androidx.core.content.ContextCompat
		import androidx.core.content.PermissionChecker
		import java.io.File
		
		class MainActivity : AppCompatActivity() {
		
		    var mediaRecorder: MediaRecorder? = null
		    var mediaPlayer: MediaPlayer? = null
		
		    lateinit  var «usecaseName»Bean : «usecaseName.toFirstUpper»Bean
		
		    private var fileRecording = ""
		
		    val audioPermission = Manifest.permission.RECORD_AUDIO
		    val permissionRequestCode = 100
		
		    lateinit var file : File
		
		    lateinit var buttonPlaying : Button
		    lateinit var buttonRecording : Button
		    lateinit var buttonAnalysing : Button
		
		    lateinit var outputTextView : TextView
		
		    override fun onCreate(savedInstanceState: Bundle?) {
		        super.onCreate(savedInstanceState)
		        setContentView(R.layout.activity_main)
		
		        «usecaseName»Bean = «usecaseName.toFirstUpper»Bean (this)
		
		        //UI components declaration
		        fileRecording = "${this.externalCacheDir?.absolutePath}/recorder.aac"
		
		        buttonPlaying = findViewById(R.id.buttonPlayRecording)
		        buttonRecording = findViewById(R.id.buttonRecord)
		        buttonAnalysing = findViewById(R.id.buttonAnalysing)
		
		        outputTextView = findViewById(R.id.outputTextView)
		
		        enableDisableButtonPlayRecording()
		
		        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
		                requestPermissions(
		                    arrayOf(Manifest.permission.RECORD_AUDIO), permissionRequestCode)
		        }
		    }
		
		    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
		        super.onActivityResult(requestCode, resultCode, data)
		        if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
		                Toast.makeText(this, "Audio can't record!", Toast.LENGTH_SHORT).show()
		            }
		    }
		
		    private fun isPermissionGranted(): Boolean{
		        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
		            this,
		            audioPermission
		        ) == permissionGranted
		        else return true
		
		    }
		
		    private fun requestaudioPermission(){
		        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
		            requestPermissions(arrayOf(audioPermission), permissionRequestCode)
		        }
		    }
		
		    private fun enableDisableButtonPlayRecording(){
		        buttonPlaying.isEnabled = doesFileExist()
		    }
		
		    private fun doesFileExist(): Boolean{
		        file = File(fileRecording)
		        return file.exists()
		    }
		
		    fun onClick(v: View?) {
		
		        when (v?.id) {
		            R.id.buttonRecord-> {
		                if(!isPermissionGranted()){
		                    requestaudioPermission()
		                    return
		                }
		                if(buttonRecording.text.toString().equals(getString(R.string.record), true)){
		                    record()
		                }else{
		                    stopRecording()
		                    enableDisableButtonPlayRecording()
		                    buttonRecording.text = getString(R.string.record)
		                }
		            }
		            R.id.buttonPlayRecording-> {
		                if(buttonPlaying.text.toString().equals(getString(R.string.playRecord), true)){
		                    buttonPlaying.text = getString(R.string.stopPlayingRecord)
		                    playRecording()
		                }else{
		                    buttonPlaying.text = getString(R.string.playRecord)
		                    stopPlayingRecording()
		                }
		
		            }
		            R.id.buttonAnalysing-> {
		                analysing()
		            }
		
		        }
		    }
		
		    private fun record(){
		        if(!isPermissionGranted()){
		            requestaudioPermission()
		            return
		        }
		
		        buttonRecording.text = getString(R.string.stopRecording)
		        mediaRecorder = MediaRecorder()
		        mediaRecorder!!.setAudioSource(MediaRecorder.AudioSource.MIC)
		        mediaRecorder!!.setOutputFormat(MediaRecorder.OutputFormat.AAC_ADTS)
		        mediaRecorder!!.setOutputFile(fileRecording)
		        mediaRecorder!!.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
		        mediaRecorder!!.prepare()
		        mediaRecorder!!.start()
		    }
		
		    private fun stopRecording(){
		        mediaRecorder?.stop()
		        mediaRecorder?.release()
		        mediaRecorder = null
		    }
		
		    private fun playRecording(){
		        buttonRecording.isEnabled = false
		        mediaPlayer = MediaPlayer()
		        mediaPlayer!!.setDataSource(fileRecording)
		        mediaPlayer!!.prepare()
		        mediaPlayer!!.start()
		        mediaPlayer!!.setOnCompletionListener {
		            buttonPlaying.text = getString(R.string.playRecord)
		            buttonRecording.isEnabled = true
		        }
		    }
		
		    private fun stopPlayingRecording(){
		        mediaPlayer?.stop()
		        mediaPlayer?.release()
		        mediaPlayer = null
		    }
		
		    private fun «usecaseName» () {
		        if (doesFileExist()) {
		            «usecaseName»Bean.setRecord(file)
		
		            if («usecaseName»Bean.is«usecaseName.toFirstLower»Error()) {
		                Log.w(javaClass.name, «usecaseName»Bean.errors())
		                Toast.makeText(this, "Errors: " + «usecaseName»Bean.errors(), Toast.LENGTH_LONG).show()
		            } else {
		                outputTextView.setText(«usecaseName»Bean.«usecaseName»())
		            }
		        } else {
		            Toast.makeText(this, "Please register an audio!", Toast.LENGTH_SHORT).show()
		        }
		
		    }
		}
		«ELSEIF item.type.toString == 'numData'»
		package com.example.«appName»
		
		import android.os.Bundle
		import android.widget.*
		import android.content.Context
		«IF !spinnerNamesList.isEmpty»	 	
		import android.widget.ArrayAdapter
		import android.widget.AdapterView
		«ENDIF»
		import android.view.View
		import android.widget.Toast
		import android.util.Log
		import android.view.inputmethod.InputMethodManager
		import androidx.appcompat.app.AppCompatActivity

		class MainActivity : AppCompatActivity()«IF !spinnerNamesList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		
		«FOR element: usecase»    private lateinit var «element.name.toFirstLower»Bean: «element.name.toFirstUpper»Bean
		    private lateinit var «element.name.toFirstLower»Result : TextView
		«ENDFOR»
		
		«FOR e: uiallParameterList»    «e»
		«ENDFOR»
		
		    override fun onCreate(savedInstanceState: Bundle?) {
			 	super.onCreate(savedInstanceState)
			 	setContentView(R.layout.activity_main)
			 	
		«FOR element : uiElementsList2»	 	«IF element.contains("root.")»«element.replaceAll("root.","")»«ELSEIF element.contains("myContext")»«element.replaceAll("myContext","this")»«ELSE»«element»«ENDIF»
		«ENDFOR»
		
		«FOR element: usecase»	 	«element.name.toFirstLower»Result = findViewById(R.id.«element.name.toFirstLower»Result)
			 	«element.name.toFirstLower»Bean = «element.name.toFirstUpper»Bean(this)
		«ENDFOR»
		
			}
		«IF !spinnerNamesList.isEmpty»	 	override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			 	«FOR s: spinnerNamesList»
			 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
			 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
			 	        }
			 	«ENDFOR»
			}
			 	
			 override fun onNothingSelected(parent: AdapterView<*>) {
			 	//onNothingSelected
			 }
			 	«ENDIF»

		«FOR cases: usecase»    fun «cases.name»OK (v: View?) {
			 	 val imm = this.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			 	 try {
			 		 	  imm.hideSoftInputFromWindow(v?.windowToken, 0)
			 		 } catch (e: Exception) {
			 		 	 e.message
			 		 }		
			 		 		        	            
			 				«FOR element: uiallList»«IF element.substring(0, element.indexOf('@')) == cases.name.toFirstUpper»
			 				«element.replaceAll("@"+cases.name.toFirstUpper,"")»
			 				«ENDIF»«ENDFOR»

			 	if («cases.name.toFirstLower»Bean.is«cases.name.toFirstUpper»Error()) {
			 		 Log.w(javaClass.name, «cases.name.toFirstLower»Bean.errors())
			 		 Toast.makeText(this, "Errors: " + «cases.name.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			 	 } else {
			 		 «cases.name.toFirstLower»Result.text = «cases.name.toFirstLower»Bean.«cases.name.toFirstLower»().toString()
			 	 }
			}
			 			
			fun «cases.name»Cancel (v: View?) {
			 	«cases.name.toFirstLower»Bean.resetData()
			 	«cases.name.toFirstLower»Result.text = ""
		«FOR element: uiallDeleteList»		    «element»
		«ENDFOR»
		
			}
		«ENDFOR»
		}
		
		«ELSEIF item.type.toString == 'sensorData'»
		package com.example.«appName»
		
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.view.View
		import android.widget.Button
		import android.widget.TextView
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.delay
		import kotlinx.coroutines.launch
		«IF sensorList.contains('STEP_COUNTER')»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import androidx.core.content.PermissionChecker
		import androidx.core.content.ContextCompat
		«ENDIF»
		
		class MainActivity : AppCompatActivity(){
		
			private lateinit var model: ModelFacade
		
		«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
		«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
				val permissionGranted = PackageManager.PERMISSION_GRANTED
				val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
		«ENDIF»
		«ENDFOR»
			lateinit var resultTextView : TextView
		
			private lateinit var buttonStart : Button
			private lateinit var buttonStop : Button
			
			private var start = true
		       	
			override fun onCreate(savedInstanceState: Bundle?) {
				super.onCreate(savedInstanceState)
				setContentView(R.layout.activity_main)
		
				model = ModelFacade.getInstance(this)
				model.setHandler()
		
				//UI components declaration
		«FOR sensor: sensorList»	«sensor.toLowerCase»SensorValue  = findViewById(R.id.«sensor.toLowerCase»SensorValue)
		«ENDFOR»
 				resultTextView = root.findViewById(R.id.result)

		
				buttonStart =  findViewById(R.id.buttonStart)
				buttonStop = findViewById(R.id.buttonStop)
		«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
						requestPermissions(
							arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
		«ENDIF»
			}
			
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
		«ENDIF»
		
			fun start (v: View?) {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
				model.startSensors()
				start = true
		
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					while (start) {
						delay(100)
		«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
		«ENDFOR»
					resultTextView.text = model.res
					}
				}
			}
		
			fun stop (v: View?) {
				start = false
				model.stopSensors()
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
		«ENDFOR»
			}
		
		}
		
		«ENDIF»
		«ENDIF»
		«ENDFOR»
		'''
		else if (usecaseTask.contains('light') ||  usecaseTask.contains('temperature') ||  usecaseTask.contains('accelerometer') ||  usecaseTask.contains('gravity') ||  usecaseTask.contains('gyroscope') ||  usecaseTask.contains('step_counter'))
		'''
		package com.example.«appName»
		
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.view.View
		import android.widget.Button
		import android.widget.TextView
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.delay
		import kotlinx.coroutines.launch
		«IF sensorList.contains('STEP_COUNTER')»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import androidx.core.content.PermissionChecker
		import androidx.core.content.ContextCompat
		«ENDIF»
		
		class MainActivity : AppCompatActivity(){
		
			private lateinit var model: ModelFacade
		
		«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
		«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
			val permissionGranted = PackageManager.PERMISSION_GRANTED
			val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
		«ENDIF»
		«ENDFOR»
		
			private lateinit var buttonStart : Button
			private lateinit var buttonStop : Button
			
			private var start = true
		       	
			override fun onCreate(savedInstanceState: Bundle?) {
				super.onCreate(savedInstanceState)
				setContentView(R.layout.activity_main)
		
				model = ModelFacade.getInstance(this)
				model.setHandler()
		
				//UI components declaration
		«FOR sensor: sensorList»	«sensor.toLowerCase»SensorValue  = findViewById(R.id.«sensor.toLowerCase»SensorValue)
		«ENDFOR»
		
				buttonStart =  findViewById(R.id.buttonStart)
				buttonStop = findViewById(R.id.buttonStop)
		«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
		«ENDIF»
			}
			
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
			«ENDIF»
		
			fun start (v: View?) {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
				model.startSensors()
				start = true
		
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					while (start) {
						delay(100)
		«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
		«ENDFOR»
					}
				}
			}
		
			fun stop (v: View?) {
				start = false
				model.stopSensors()
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
		«ENDFOR»
			}
		
		}
		
		'''
	 	else 
	 	'''
	 	package com.example.«appName»
	 	
	 	import android.os.Bundle
	 	import android.widget.*
	 	import android.content.Context
	 	«IF !spinnerNamesList.isEmpty»import android.widget.ArrayAdapter
	 	import android.widget.AdapterView«ENDIF»
	 	import android.view.View
	 	import android.widget.Toast
	 	import android.util.Log
	 	import android.view.inputmethod.InputMethodManager
	 	import androidx.appcompat.app.AppCompatActivity

	 	class MainActivity : AppCompatActivity()«IF !spinnerNamesList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
	 	
	 	«FOR element: usecase»    private lateinit var «element.name.toFirstLower»Bean: «element.name.toFirstUpper»Bean
	 	    private lateinit var «element.name.toFirstLower»Result : TextView
		«ENDFOR»

		 «FOR e: uiallParameterList»		 «e»
		 «ENDFOR»
	 	
	 	    override fun onCreate(savedInstanceState: Bundle?) {
	 	        super.onCreate(savedInstanceState)
	 	        setContentView(R.layout.activity_main)
	 	
	 	«FOR element : uiElementsList2»        «IF element.contains("root.")»«element.replaceAll("root.","")»«ELSEIF element.contains("myContext")»«element.replaceAll("myContext","this")»«ELSE»«element»«ENDIF»
	 	«ENDFOR»
	 	
	 	«FOR element: usecase»        «element.name.toFirstLower»Result = findViewById(R.id.«element.name.toFirstLower»Result)
	 		 	        «element.name.toFirstLower»Bean = «element.name.toFirstUpper»Bean(this)
	 	«ENDFOR»
	 	
	 	    }
	 	«IF !spinnerNamesList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
	 	«FOR s: spinnerNamesList»
	 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
	 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
	 	        }
	 	«ENDFOR»
	 	    }
	 	
	 	    override fun onNothingSelected(parent: AdapterView<*>) {
	 	    	//onNothingSelected
	 	    }
	 	«ENDIF»
	 	
	 	«FOR cases: usecase»    fun «cases.name»OK (v: View?) {
	 	 			val imm = this.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	 		 		        try {
	 		 		                imm.hideSoftInputFromWindow(v?.windowToken, 0)	 		 		        } catch (e: Exception) {
	 		 		        	 e.message
	 		 		        }		
	 		 		        	            
	 				«FOR element: uiallList»«IF element.substring(0, element.indexOf('@')) == cases.name.toFirstUpper»
	 				«element.replaceAll("@"+cases.name.toFirstUpper,"")»
	 				«ENDIF»«ENDFOR»
	 	
	 			    if («cases.name.toFirstLower»Bean.is«cases.name.toFirstUpper»Error()) {
	 			       Log.w(javaClass.name, «cases.name.toFirstLower»Bean.errors())
	 			       Toast.makeText(this, "Errors: " + «cases.name.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
	 			    } else {
	 			       «cases.name.toFirstLower»Result.text = «cases.name.toFirstLower»Bean.«cases.name.toFirstLower»().toString()
	 			    }
	 			}
	 			
	 			fun «cases.name»Cancel (v: View?) {
	 			    «cases.name.toFirstLower»Bean.resetData()
	 			    «cases.name.toFirstLower»Result.text = ""
	 	«FOR element: uiallDeleteList»		    «element»
	 		«ENDFOR»
	 		
	 			}
	 	
	 	«ENDFOR»
	 	}
	 	
	 	'''
	 }
	 
/**
 *    
 * MainActivity Class Room with menu if exists
 * 
 */	

	def String generateMainRoomClassKotlin(List<Usecase> usecase, Integer fragmentsNumbers, List<String> classNameList, List<String> idList, String appName, List<String> spinnerNamesList, List<String> uiElementsList2, List<String> uiElementsTypeList, List<String> uiallList, List<String> uiallDeleteList, List<String> uiallParameterList, List<String> sensorList, List<String> classNameCloud, String classPreference) {
		//Tap app
		var usecaseTask = ""
		var usecaseName = ""
		var par = ""
		val singleUsecase = usecase.get(0)
		if (usecase.length == 1)
		for (use: usecase) {
		 	usecaseTask = getTask(use)
		 	usecaseName = use.name.toFirstLower
		 	for (parameter: use.params)
		 	if (parameter.type.get.toString =='Bitmap')
		 	    par = parameter.name.toFirstUpper
		 }
		
		if ( fragmentsNumbers > 1)
	 	'''
	 	package com.example.«appName»
	 	
	 	import androidx.appcompat.app.AppCompatActivity
	 	import android.os.Bundle
	 	import androidx.viewpager.widget.ViewPager
	 	import com.google.android.material.tabs.TabLayout
	 	
	 	class MainActivity : AppCompatActivity()«FOR constant: contansOnListFragmentInteractionListener»«IF constant.contains(appName)», «constant.substring(0,constant.indexOf("."))».OnList«constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»FragmentInteractionListener«ENDIF»«ENDFOR»  {
	 	        
	 	       	private lateinit var model: ModelFacade
	 	       	
	 	       	override fun onCreate(savedInstanceState: Bundle?) {
	 	       	      super.onCreate(savedInstanceState)
	 	       	      setContentView(R.layout.activity_main)
	 	       	
	 	       	      val myPagerAdapter = PagerAdapter(this, supportFragmentManager)
	 	       	      val viewpager: ViewPager = findViewById(R.id.view_pager)
	 	       	      viewpager.adapter = myPagerAdapter
	 	       	      val tabs: TabLayout = findViewById(R.id.tabs)
	 	       	      tabs.setupWithViewPager(viewpager)
	 	       	      model = ModelFacade.getInstance(this)
	 	       	}
	 	       	
	 	«FOR constant: contansOnListFragmentInteractionListener»«IF constant.contains(appName)»       	override fun onList«constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»FragmentInteraction(item: «constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»«IF classNameCloud.contains(constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))) || classPreference == constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»VO«ELSE»Entity«ENDIF») {
	 	       		  model.setSelected«constant.substring(constant.indexOf(".")+1,constant.indexOf("&"))»(item)
	 	       	}«ENDIF»
	 	       		 	       	
	 	«ENDFOR»

	 	    }
	 	'''
	 	//Single page app
		else if (usecaseTask.contains('classify'))
		'''«FOR item: singleUsecase.usecaseBodyElement»
		«IF item instanceof MachineLearning»
		«IF item.type.toString == 'image'»
		package com.example.«appName»
		
		import android.Manifest
		import android.content.Intent
		import android.content.pm.PackageManager
		import android.graphics.Bitmap
		import android.graphics.BitmapFactory
		import android.graphics.ImageDecoder
		import android.graphics.Matrix
		import android.graphics.drawable.BitmapDrawable
		import android.media.ExifInterface
		import android.net.Uri
		import android.os.Build
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.os.Environment
		import android.provider.MediaStore
		import android.util.Base64
		import android.util.Log
		import android.view.View
		import android.widget.ImageView
		import android.widget.TextView
		import android.widget.Toast
		import androidx.core.content.ContextCompat
		import androidx.core.content.FileProvider
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.launch
		import java.io.ByteArrayOutputStream
		import java.io.File
		import java.io.IOException
		import java.text.SimpleDateFormat
		import java.util.*
		
		class MainActivity : AppCompatActivity() {
			lateinit  var «usecaseName»Bean : «usecaseName.toFirstUpper»Bean
		
			val logTag = "MLImageHelper"
			val captureImageActivityRequestCode = 1034
			val pickImageActivityRequestCode = 1064
			val requestReadExternalStorage = 2031
			lateinit var photoFile: File
		
			private lateinit var inputImageView: ImageView
			private lateinit var outputTextView: TextView
			var imgData: String = ""
		       	
		       	override fun onCreate(savedInstanceState: Bundle?) {
		       	      super.onCreate(savedInstanceState)
		       	      setContentView(R.layout.activity_main)
		
					//Object declaration
					«usecaseName»Bean = «usecaseName.toFirstUpper»Bean (this)
		
					//UI components declaration
					inputImageView = findViewById(R.id.imageView)
					outputTextView = findViewById(R.id.textView)
		
					if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE), requestReadExternalStorage)
					}
		       	}
		
			fun onTakeImage(view: View?) {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
				// Create a File reference for future access
				photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
		
				// wrap File object into a content provider
				// required for API >= 24
				// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
				val fileProvider = FileProvider.getUriForFile(
					this, "com.example.«appName»",
					photoFile)
				intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(this.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					this?.startActivityForResult(intent, captureImageActivityRequestCode)
				}
			}
		
			// Returns the File for a photo stored on disk given the fileName
			fun getPhotoFileUri(fileName: String): File {
				// Get safe storage directory for photos
				// Use `getExternalFilesDir` on Context to access package-specific directories.
				// This way, we don't need to request external read/write runtime permissions.
				val mediaStorageDir: File =
					File(this.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
		
				// Create the storage directory if it does not exist
				if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
					Log.d(logTag, "failed to create directory")
				}
		
				// Return the file target for the photo based on filename
				return File(mediaStorageDir.path + File.separator + fileName)
			}
		
			/**
			 * getCapturedImage():
			 * Decodes and crops the captured image from camera.
			 */
			private fun getCapturedImage(): Bitmap {
				// Get the dimensions of the View
				val targetW = inputImageView.width
				val targetH = inputImageView.height
		
				var bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = true
		
				BitmapFactory.decodeFile(photoFile.absolutePath)
				val photoW = bmOptions.outWidth
				val photoH = bmOptions.outHeight
				val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
		
				bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = false
				bmOptions.inSampleSize = scaleFactor
				bmOptions.inMutable = true
				return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
			}
		
			private fun rotateIfRequired(bitmap: Bitmap) {
				try {
					val exifInterface = ExifInterface(
						photoFile.absolutePath
					)
					val orientation = exifInterface.getAttributeInt(
						ExifInterface.TAG_ORIENTATION,
						ExifInterface.ORIENTATION_UNDEFINED
					)
					if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
						rotateImage(bitmap, 90f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
						rotateImage(bitmap, 180f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
						rotateImage(bitmap, 270f)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
			}
		
			/**
			 * Rotate the given bitmap.
			 */
			private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
				val matrix = Matrix()
				matrix.postRotate(angle)
				return Bitmap.createBitmap(
					source, 0, 0, source.width, source.height,
					matrix, true
				)
			}
		
			fun onPickImage(view: View?) {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(Intent.ACTION_GET_CONTENT)
				intent.type = "image/*"
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(this.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					startActivityForResult(intent, pickImageActivityRequestCode)
				}
			}
		
			protected fun loadFromUri(photoUri: Uri?): Bitmap? {
				var image: Bitmap? = null
				try {
					image = if (Build.VERSION.SDK_INT > 27) {
						val source = ImageDecoder.createSource(
							this.getContentResolver(),
							photoUri!!
						)
						ImageDecoder.decodeBitmap(source)
					} else {
						MediaStore.Images.Media.getBitmap(this.getContentResolver(), photoUri)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
				return image
			}
		
			override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
				super.onActivityResult(requestCode, resultCode, data)
				if (requestCode == captureImageActivityRequestCode) {
					if (resultCode == RESULT_OK) {
						val bitmap = getCapturedImage()
						rotateIfRequired(bitmap)
						inputImageView.setImageBitmap(bitmap)
					} else { // Result was a failure
						Toast.makeText(this, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
					}
				} else if (requestCode == pickImageActivityRequestCode) {
					if (resultCode == RESULT_OK) {
						val takenImage = loadFromUri(data?.data)
						inputImageView.setImageBitmap(takenImage)
					} else { // Result was a failure
						Toast.makeText(this, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
					}
				}
			}
		
			fun «usecaseName»OK (v: View?) {
				if (inputImageView.getDrawable() != null) {
					//Convert image to bitmap
					val bitmap = (inputImageView.getDrawable() as BitmapDrawable).getBitmap()
					val stream = ByteArrayOutputStream()
					bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
					val image = stream.toByteArray()
		
					// Android Bitmap to Base64 String
					val encoded = Base64.encodeToString(image, Base64.DEFAULT)
		
					imgData = encoded
					«usecaseName»Bean.set«par»(imgData)
		
					if («usecaseName»Bean.is«usecaseName.toFirstUpper»Error()) {
						Log.w(javaClass.name, «usecaseName»Bean.errors())
						Toast.makeText(this, "Errors: " + «usecaseName»Bean.errors(), Toast.LENGTH_LONG).show()
					} else {
						viewLifecycleOwner.lifecycleScope.launchWhenStarted {
							outputTextView.setText(«usecaseName»Bean.«usecaseName»()) }
					}
				} else {
					Toast.makeText(this, "Please select or take an image!", Toast.LENGTH_SHORT).show()
				}
			}
		}		

		«ELSEIF item.type.toString == 'audio'»
		package com.example.«appName»
		
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import android.media.MediaPlayer
		import android.media.MediaRecorder
		import android.os.Build
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.util.Log
		import android.view.View
		import android.widget.Button
		import android.widget.TextView
		import android.widget.Toast
		import androidx.core.content.ContextCompat
		import androidx.core.content.PermissionChecker
		import java.io.File
		
		class MainActivity : AppCompatActivity() {
		
		    var mediaRecorder: MediaRecorder? = null
		    var mediaPlayer: MediaPlayer? = null
		
		lateinit  var «usecaseName»Bean : «usecaseName.toFirstUpper»Bean
		
		    private var fileRecording = ""
		
		    val permissionGranted = PackageManager.PERMISSION_GRANTED
		    val audioPermission = Manifest.permission.RECORD_AUDIO
		    val permissionRequestCode = 100
		
		    lateinit var file : File
		
		    lateinit var buttonPlaying : Button
		    lateinit var buttonRecording : Button
		    lateinit var buttonAnalysing : Button
		
		    lateinit var outputTextView : TextView
		
		    override fun onCreate(savedInstanceState: Bundle?) {
		        super.onCreate(savedInstanceState)
		        setContentView(R.layout.activity_main)
		
		        «usecaseName»Bean = «usecaseName.toFirstUpper»Bean (this)
		
		        //UI components declaration
		        fileRecording = "${this.externalCacheDir?.absolutePath}/recorder.aac"
		
		        buttonPlaying = findViewById(R.id.buttonPlayRecording)
		        buttonRecording = findViewById(R.id.buttonRecord)
		        buttonAnalysing = findViewById(R.id.buttonAnalysing)
		
		        outputTextView = findViewById(R.id.outputTextView)
		
		        enableDisableButtonPlayRecording()
		
		        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
		                requestPermissions(
		                    arrayOf(Manifest.permission.RECORD_AUDIO), permissionRequestCode)
		        }
		    }
		
		    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
		        super.onActivityResult(requestCode, resultCode, data)
		        if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
		                Toast.makeText(this, "Audio can't record!", Toast.LENGTH_SHORT).show()
		            }
		    }
		
		    private fun isPermissionGranted(): Boolean{
		        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
		            this,
		            audioPermission
		        ) == permissionGranted
		        else return true
		
		    }
		
		    private fun requestaudioPermission(){
		        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
		            requestPermissions(arrayOf(audioPermission), permissionRequestCode)
		        }
		    }
		
		    private fun enableDisableButtonPlayRecording(){
		        buttonPlaying.isEnabled = doesFileExist()
		    }
		
		    private fun doesFileExist(): Boolean{
		        file = File(fileRecording)
		        return file.exists()
		    }
		
		    fun onClick(v: View?) {
		
		        when (v?.id) {
		            R.id.buttonRecord-> {
		                if(!isPermissionGranted()){
		                    requestaudioPermission()
		                    return
		                }
		                if(buttonRecording.text.toString().equals(getString(R.string.record), true)){
		                    record()
		                }else{
		                    stopRecording()
		                    enableDisableButtonPlayRecording()
		                    buttonRecording.text = getString(R.string.record)
		                }
		            }
		            R.id.buttonPlayRecording-> {
		                if(buttonPlaying.text.toString().equals(getString(R.string.playRecord), true)){
		                    buttonPlaying.text = getString(R.string.stopPlayingRecord)
		                    playRecording()
		                }else{
		                    buttonPlaying.text = getString(R.string.playRecord)
		                    stopPlayingRecording()
		                }
		
		            }
		            R.id.buttonAnalysing-> {
		                analysing()
		            }
		
		        }
		    }
		
		    private fun record(){
		        if(!isPermissionGranted()){
		            requestaudioPermission()
		            return
		        }
		
		        buttonRecording.text = getString(R.string.stopRecording)
		        mediaRecorder = MediaRecorder()
		        mediaRecorder!!.setAudioSource(MediaRecorder.AudioSource.MIC)
		        mediaRecorder!!.setOutputFormat(MediaRecorder.OutputFormat.AAC_ADTS)
		        mediaRecorder!!.setOutputFile(fileRecording)
		        mediaRecorder!!.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
		        mediaRecorder!!.prepare()
		        mediaRecorder!!.start()
		    }
		
		    private fun stopRecording(){
		        mediaRecorder?.stop()
		        mediaRecorder?.release()
		        mediaRecorder = null
		    }
		
		    private fun playRecording(){
		        buttonRecording.isEnabled = false
		        mediaPlayer = MediaPlayer()
		        mediaPlayer!!.setDataSource(fileRecording)
		        mediaPlayer!!.prepare()
		        mediaPlayer!!.start()
		        mediaPlayer!!.setOnCompletionListener {
		            buttonPlaying.text = getString(R.string.playRecord)
		            buttonRecording.isEnabled = true
		        }
		    }
		
		    private fun stopPlayingRecording(){
		        mediaPlayer?.stop()
		        mediaPlayer?.release()
		        mediaPlayer = null
		    }
		
		    private fun «usecaseName» () {
		        if (doesFileExist()) {
		            «usecaseName»Bean.setRecord(file)
		
		            if («usecaseName»Bean.is«usecaseName.toFirstLower»Error()) {
		                Log.w(javaClass.name, «usecaseName»Bean.errors())
		                Toast.makeText(this, "Errors: " + «usecaseName»Bean.errors(), Toast.LENGTH_LONG).show()
		            } else {
		                outputTextView.setText(«usecaseName»Bean.«usecaseName»())
		            }
		        } else {
		            Toast.makeText(this, "Please register an audio!", Toast.LENGTH_SHORT).show()
		        }
		
		    }
		}
		«ELSEIF item.type.toString == 'numData'»
		package com.example.«appName»
		
		import android.os.Bundle
		import android.widget.*
		import android.content.Context
		«IF !spinnerNamesList.isEmpty»import android.widget.ArrayAdapter
		import android.widget.AdapterView«ENDIF»
		import android.view.View
		import android.widget.Toast
		import android.util.Log
		import android.view.inputmethod.InputMethodManager
		import androidx.appcompat.app.AppCompatActivity
		
		class MainActivity : AppCompatActivity()«IF !spinnerNamesList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		
		«FOR element: usecase»    private lateinit var «element.name.toFirstLower»Bean: «element.name.toFirstUpper»Bean
		    private lateinit var «element.name.toFirstLower»Result : TextView
			 	«ENDFOR»
		
		«FOR e: uiallParameterList»    «e»
		«ENDFOR»
		
		    override fun onCreate(savedInstanceState: Bundle?) {
			 	     super.onCreate(savedInstanceState)
			 	     setContentView(R.layout.activity_main)
			 	
		«FOR element : uiElementsList2»        «IF element.contains("root.")»«element.replaceAll("root.","")»«ELSEIF element.contains("myContext")»«element.replaceAll("myContext","this")»«ELSE»«element»«ENDIF»
		«ENDFOR»
		
		«FOR element: usecase»        «element.name.toFirstLower»Result = findViewById(R.id.«element.name.toFirstLower»Result)
		        «element.name.toFirstLower»Bean = «element.name.toFirstUpper»Bean(this)
		«ENDFOR»
		
			}
		«IF !spinnerNamesList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		«FOR s: spinnerNamesList»	 	if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
			     	«s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
			}
		«ENDFOR»
			 	
		    override fun onNothingSelected(parent: AdapterView<*>) {
		    	//onNothingSelected
		    }
		«ENDIF»
			 	
		«FOR cases: usecase»    fun «cases.name»OK (v: View?) {
			 	val imm = this.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			 	try {
			 		 	imm.hideSoftInputFromWindow(v?.windowToken, 0)
			 		} catch (e: Exception) {
			 			 e.message
			 		}		
			 		 		        	            
		«FOR element: uiallList»«IF element.substring(0, element.indexOf('@')) == cases.name.toFirstUpper»	 	«element.replaceAll("@"+cases.name.toFirstUpper,"")»
		«ENDIF»«ENDFOR»
			 	if («cases.name.toFirstLower»Bean.is«cases.name.toFirstUpper»Error()) {
			 		Log.w(javaClass.name, «cases.name.toFirstLower»Bean.errors())
			 		Toast.makeText(this, "Errors: " + «cases.name.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			 	} else {
			 		«cases.name.toFirstLower»Result.text = «cases.name.toFirstLower»Bean.«cases.name.toFirstLower»().toString()
			    }
			}
			 			
			fun «cases.name»Cancel (v: View?) {
			 	«cases.name.toFirstLower»Bean.resetData()
			 	«cases.name.toFirstLower»Result.text = ""
		«FOR element: uiallDeleteList»		    «element»
		«ENDFOR»
			 }
			 	
		«ENDFOR»
		}
			 	
		«ELSEIF item.type.toString == 'sensorData'»
		package com.example.«appName»
		
		import android.content.Context
		import android.os.*
		import android.widget.*
		import android.view.View
		import android.view.ViewGroup
		import android.view.LayoutInflater
		import androidx.fragment.app.Fragment
		import androidx.lifecycle.MutableLiveData
		import androidx.lifecycle.Observer
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.MainScope
		import kotlinx.coroutines.delay
		import kotlinx.coroutines.launch
		«IF sensorList.contains('STEP_COUNTER')»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import androidx.core.content.PermissionChecker
		import androidx.core.content.ContextCompat
		«ENDIF»
		
		class MainActivity : AppCompatActivity(), View.OnClickListener {
			lateinit var root: View
			lateinit var myContext: Context
			private lateinit var model: ModelFacade
		
		«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
		«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
			val permissionGranted = PackageManager.PERMISSION_GRANTED
			val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
		«ENDIF»
		«ENDFOR»
			lateinit var resultTextView: TextView
		
			private lateinit var buttonStart : Button
			private lateinit var buttonStop : Button
			private var start = true
		
			companion object {
				fun newInstance(c: Context): SensorFragment {
					val fragment = SensorFragment()
					val args = Bundle()
					fragment.arguments = args
					fragment.myContext = c
					return fragment
				}
			}
		
			override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
				root = inflater.inflate(R.layout.sensor_layout, container, false)
				super.onViewCreated(root, savedInstanceState)
		
				model = ModelFacade.getInstance(myContext)
				model.setHandler()
		
				//UI components declaration
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue  = root.findViewById(R.id.«sensor.toLowerCase»SensorValue)
		«ENDFOR»
		
				buttonStart = root.findViewById(R.id.buttonStart)
				buttonStart.setOnClickListener(this)
		
				buttonStop = root.findViewById(R.id.buttonStop)
				buttonStop.setOnClickListener(this)
		
				resultTextView = root.findViewById(R.id.result)
		
		«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
		«ENDIF»
				return root
			}
		
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
			«ENDIF»
			
			override fun onClick(v: View?) {
		
				when (v?.id) {
					R.id.buttonStart-> {
		«IF sensorList.contains('STEP_COUNTER')»				requestactivityPermission()«ENDIF»
						start(v)
					}
					R.id.buttonStop-> {
						stop(v)
					}
				}
			}
		
			private fun start (v: View?) {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
				model.startSensors()
				start = true
		
				viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					while (start) {
					delay(100)
				«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
				«ENDFOR»
				resultTextView.text = model.res
					}
			    }
			}
		
			private fun stop (v: View?) {
				start = false
				model.stopSensors()
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
		«ENDFOR»
			}
		}
		«ENDIF»
		«ENDIF»
		«ENDFOR»
		'''
		else if (usecaseTask.contains('light') ||  usecaseTask.contains('temperature') ||  usecaseTask.contains('accelerometer') ||  usecaseTask.contains('gravity') ||  usecaseTask.contains('gyroscope') ||  usecaseTask.contains('step_counter'))
		'''
		package com.example.«appName»
		
		import androidx.appcompat.app.AppCompatActivity
		import android.os.Bundle
		import android.view.View
		import android.widget.Button
		import android.widget.TextView
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.delay
		import kotlinx.coroutines.launch
		«IF sensorList.contains('STEP_COUNTER')»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import androidx.core.content.PermissionChecker
		import androidx.core.content.ContextCompat
		«ENDIF»
		
		class MainActivity : AppCompatActivity(){
		
			private lateinit var model: ModelFacade
		
		«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
		«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
			val permissionGranted = PackageManager.PERMISSION_GRANTED
			val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
		«ENDIF»
		«ENDFOR»
		
			private lateinit var buttonStart : Button
			private lateinit var buttonStop : Button
			
			private var start = true
		       	
			override fun onCreate(savedInstanceState: Bundle?) {
				super.onCreate(savedInstanceState)
				setContentView(R.layout.activity_main)
		
				model = ModelFacade.getInstance(this)
				model.setHandler()
		
				//UI components declaration
		«FOR sensor: sensorList»	«sensor.toLowerCase»SensorValue  = findViewById(R.id.«sensor.toLowerCase»SensorValue)
		«ENDFOR»
		
				buttonStart =  findViewById(R.id.buttonStart)
				buttonStop = findViewById(R.id.buttonStop)
		«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
		«ENDIF»
			}
		
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
		«ENDIF»
		
			fun start (v: View?) {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
				model.startSensors()
				start = true
		
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					while (start) {
						delay(100)
		«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
		«ENDFOR»
		«FOR item: singleUsecase.usecaseBodyElement»
		«IF item instanceof MachineLearning»
		«IF item.type.toString == 'sensorData'»	resultTextView.text = model.res
		«ENDIF»«ENDIF»
		«ENDFOR»
					}
				}
		
			}
		
			fun stop (v: View?) {
				start = false
				model.stopSensors()
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
		«ENDFOR»
			}
		
		}
		
		'''
	 	else 
	 	'''
	 	package com.example.«appName»
	 	
	 	import android.os.Bundle
	 	import android.widget.*
	 	import android.content.Context
	 	«IF !spinnerNamesList.isEmpty»import android.widget.ArrayAdapter
	 	import android.widget.AdapterView«ENDIF»
	 	import android.view.View
	 	import android.widget.Toast
	 	import android.util.Log
	 	import android.view.inputmethod.InputMethodManager
	 	import androidx.appcompat.app.AppCompatActivity

	 	class MainActivity : AppCompatActivity()«IF !spinnerNamesList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
	 	
	 	«FOR element: usecase»    private lateinit var «element.name.toFirstLower»Bean: «element.name.toFirstUpper»Bean
	 	    private lateinit var «element.name.toFirstLower»Result : TextView
	 	«ENDFOR»

		 «FOR e: uiallParameterList»
		 		 «e»
		 «ENDFOR»
	 	
	 	    override fun onCreate(savedInstanceState: Bundle?) {
	 	        super.onCreate(savedInstanceState)
	 	        setContentView(R.layout.activity_main)
	 	
	 	«FOR element : uiElementsList2»        «IF element.contains("root.")»«element.replaceAll("root.","")»«ELSEIF element.contains("myContext")»«element.replaceAll("myContext","this")»«ELSE»«element»«ENDIF»
	 	«ENDFOR»
	 	
	 	«FOR element: usecase»        «element.name.toFirstLower»Result = findViewById(R.id.«element.name.toFirstLower»Result)
	 		 	        «element.name.toFirstLower»Bean = «element.name.toFirstUpper»Bean(this)
	 	«ENDFOR»
	 	
	 	    }
	 	«IF !spinnerNamesList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
	 	«FOR s: spinnerNamesList»
	 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
	 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
	 	        }
	 	«ENDFOR»
	 	    }
	 	
	 	    override fun onNothingSelected(parent: AdapterView<*>) {
	 	    	//onNothingSelected
	 	    }
	 	«ENDIF»
	 	
	 	«FOR cases: usecase»    fun «cases.name»OK (v: View?) {
	 	 			val imm = this.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	 		 		        try {
	 		 		                imm.hideSoftInputFromWindow(v?.windowToken, 0)
	 		 		        } catch (e: Exception) {
	 		 		        	 e.message
	 		 		        }		
	 		 		        	            
	 				«FOR element: uiallList»«IF element.substring(0, element.indexOf('@')) == cases.name.toFirstUpper»
	 				«element.replaceAll("@"+cases.name.toFirstUpper,"")»
	 				«ENDIF»«ENDFOR»

	 			    if («cases.name.toFirstLower»Bean.is«cases.name.toFirstUpper»Error()) {
	 			       Log.w(javaClass.name, «cases.name.toFirstLower»Bean.errors())
	 			       Toast.makeText(this, "Errors: " + «cases.name.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
	 			    } else {
	 			       «cases.name.toFirstLower»Result.text = «cases.name.toFirstLower»Bean.«cases.name.toFirstLower»().toString()
	 			    }
	 			}
	 			
	 			fun «cases.name»Cancel (v: View?) {
	 			    «cases.name.toFirstLower»Bean.resetData()
	 			    «cases.name.toFirstLower»Result.text = ""
	 	«FOR element: uiallDeleteList»		    «element»
	 		«ENDFOR»
	 		
	 			}
	 	
	 	«ENDFOR»
	 	}
	 	
	 	'''
	 }


/**
 *    
 * Tab Screen Kotlin usecase
 * 
 */	
	
	def String generateUsecaseScreenKotlin(Usecase uc, List<String> parameterList, List<String> idList, String task, List<String> derivedList, List<String> sensorList, List<String> enumerationList) {
		var usecaseName = uc.name
		var usecaseTask = getTask(uc)
		var entityName = ""
		var id = ""
		entityName = getEntity(uc)
		id = getID(entityName, idList)
		var entityName2 = ""
		var id2 = ""
		if (usecaseName.toLowerCase.contains('remove') || usecaseName.toLowerCase.contains('add')) {
		for (element : uc.usecaseBodyElement)
		if (element instanceof Stereotype) 
			if (element.str == 'feature'){
			entityName = element.ref1.fullyQualifiedName.lastSegment
			id = getID(entityName, idList)
			entityName2 = element.ref2.fullyQualifiedName.lastSegment
			id2 = getID(entityName2, idList)
			}
		}
		var searchBy = getSearchName(uc)
		if (usecaseTask.contains('list') || task == 'list') 
		'''
		<?xml version="1.0" encoding="utf-8"?>
		<androidx.recyclerview.widget.RecyclerView xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:app="http://schemas.android.com/apk/res-auto"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:id="@+id/list«usecaseName.toFirstUpper»"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:layout_marginLeft="16dp"
		    android:layout_marginRight="16dp"
		    app:layoutManager="LinearLayoutManager"
		    tools:listitem="@layout/recyclerview«usecaseName.toLowerCase»_item"
		    tools:context=".«IF task != ''»List«entityName»«ELSE»«usecaseName.toFirstUpper»«ENDIF»Fragment"/>
		'''
		else if (usecaseTask.contains('create') || task == 'create')
		'''
		<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
			android:layout_width="match_parent"
			android:layout_height="match_parent">
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".«IF task != ''»Create«entityName»«ELSE»«usecaseName.toFirstUpper»«ENDIF»Fragment" >
		
		«FOR view : parameterList»
		«IF derivedList.contains(view.substring(0,view.indexOf('.'))+"."+entityName+'@'+view.substring(view.indexOf('.')+1,view.indexOf('@')))»    <TableRow>
						      <TextView
								   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
						   		   android:textStyle="bold"
								   android:background="#EEFFBB"
								   android:text="«view.substring(0,view.indexOf('.')).toFirstUpper»:" />
								
					  <TextView
						   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»View"
						   android:textStyle="bold"
						   android:layout_span="4" />
					</TableRow>	
		«ELSEIF view.substring(view.indexOf('.')+1,view.indexOf('@')) == "Bitmap"»    <TableRow>
					  <TextView
					       android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
					       android:textStyle="bold"
					       android:background="#EEFFBB"
					       android:text="Image:" />
					  <ImageView
					        android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»ImageView"
					        tools:srcCompat="@tools:sample/avatars"
					        android:layout_width="fill_parent"
					        android:layout_height="300dp"
						    android:layout_span="4" />
				     </TableRow>
				     
				        <TableRow>
				            <Button
				                android:id="@+id/buttonPickPhoto"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:background="#AAAAFF"
				                android:layout_column="1"
				                android:text="Pick Photo" 
				                android:onClick="onPickImage"/>
				            <Button
				                android:id="@+id/buttonTakePhoto"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:background="#AAAAFF"
				                android:layout_column="3"
				                android:text="Take Photo"
				                android:onClick="onTakeImage" />
				        </TableRow>
		«ELSE»    <TableRow>
				      <TextView
						   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
				   		   android:textStyle="bold"
						   android:background="#EEFFBB"
						   android:text="«view.substring(0,view.indexOf('.')).toFirstUpper»:" />
						
			  <EditText
				   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Field"
		«IF view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Double" || view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Int" || view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Float"»		android:inputType="number|numberDecimal"
		«ELSEIF view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Date" »		   android:hint="DD-MM-YYYY"
		«ELSEIF view.substring(view.indexOf('.')+1,view.indexOf('@')).contains ("Enumeration")»		   android:hint="«FOR i : 0..enumerationList.length-1 »«IF enumerationList.get(i).contains(view.substring(view.indexOf('Enumeration')+11,view.indexOf('@')))»«enumerationList.get(i).substring(enumerationList.get(i).indexOf('.')+1)»«IF i+1 < enumerationList.length && enumerationList.get(i+1).contains(view.substring(view.indexOf('Enumeration')+11,view.indexOf('@')))»/«ENDIF»«ENDIF»«ENDFOR»"«ENDIF»
				   android:layout_span="4" />
			</TableRow>	
		«ENDIF»«ENDFOR»
			<TableRow>
			  <Button
				   android:id="@+id/«usecaseName»OK"
				   android:layout_width="wrap_content"
				   android:layout_height="wrap_content"
				   android:layout_column="1"
				   android:background="#AAAAFF"
				   android:text="OK"
				   android:onClick="«usecaseName»OK"/>
			  <Button
				   android:id="@+id/«usecaseName»Cancel"
				   android:layout_width="wrap_content"
				   android:layout_height="wrap_content"
				   android:layout_column="3"
				   android:background="#FFAAAA"
				   android:text="Cancel"
				   android:onClick="«usecaseName»Cancel"/>
			 </TableRow>		
		
		</TableLayout>
		</ScrollView>
		'''
		else if (usecaseTask.contains('delete') || task == 'delete')
		'''
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".«IF task != ''»Delete«entityName»«ELSE»«usecaseName.toFirstUpper»«ENDIF»Fragment" >

		    <TableRow>
		        <TextView
		            android:id="@+id/«usecaseName»«id»Label"
«««		            android:hint="«id»"
		            android:textStyle="bold"
		            android:background="#EEFFBB"
		            android:text="«id»:" />
		        
		        <EditText
		            android:id="@+id/«usecaseName»«id»Field"
		            android:layout_span="4" />
		    </TableRow>
		
		
		    <TableRow>
		        <TextView
		            android:id="@+id/«usecaseName»Label"
		            android:textStyle="bold"
		            android:background="#EEFFBB"
		            android:text="«entityName»:" />
		        <Spinner
		            android:id="@+id/«usecaseName»Spinner"
		            android:layout_width="fill_parent"
		            android:layout_height="wrap_content"
		            android:layout_span="4" />
		    </TableRow>
		    <TableRow>
		        <Button
		            android:id="@+id/«usecaseName»OK"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="1"
		            android:background="#AAAAFF"
		            android:text="OK"
		            android:onClick="«usecaseName»OK"
		            />
		        <Button
		            android:id="@+id/«usecaseName»Cancel"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="3"
		            android:background="#FFAAAA"
		            android:text="Cancel"
		            android:onClick="«usecaseName»Cancel"
		            />
		    </TableRow>
		</TableLayout>
		'''
		else if (usecaseTask.contains('edit') || task == 'edit')
		'''
		<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
			android:layout_width="match_parent"
			android:layout_height="match_parent">
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".«IF task != ''»Edit«entityName»«ELSE»«usecaseName.toFirstUpper»«ENDIF»Fragment" >
		
		    <TableRow>
		        <TextView
		            android:id="@+id/«usecaseName»Label"
«««		            android:hint="«id»"
		            android:textStyle="bold"
		            android:background="#EEFFBB"
		            android:text="«entityName»:" />
		        <Spinner
		            android:id="@+id/«usecaseName»Spinner"
		            android:layout_width="fill_parent"
		            android:layout_height="wrap_content"
		            android:layout_span="4" />
		        </TableRow>
		«FOR view : parameterList»«IF derivedList.contains(view.substring(0,view.indexOf('.'))+"."+entityName+'@'+view.substring(view.indexOf('.')+1,view.indexOf('@')))»    <TableRow>
				<TextView
					  android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
					  android:textStyle="bold"
					  android:background="#EEFFBB"
					  android:text="«view.substring(0,view.indexOf('.')).toFirstUpper»:" />
										
				<TextView
					 android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»View"
					 android:textStyle="bold"
					 android:layout_span="4" />
				</TableRow>	
		«ELSEIF view.substring(view.indexOf('.')+1,view.indexOf('@')) == "Bitmap"»    <TableRow>
					  <TextView
					       android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
					       android:textStyle="bold"
					       android:background="#EEFFBB"
					       android:text="Image:" />
					  <ImageView
					        android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»ImageView"
					        tools:srcCompat="@tools:sample/avatars"
					        android:layout_width="fill_parent"
					        android:layout_height="300dp"
						    android:layout_span="4" />
				     </TableRow>
				     
				        <TableRow>
				            <Button
				                android:id="@+id/buttonPickPhoto"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:background="#AAAAFF"
				                android:layout_column="1"
				                android:text="Pick Photo" 
				                android:onClick="onPickImage"/>
				            <Button
				                android:id="@+id/buttonTakePhoto"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:background="#AAAAFF"
				                android:layout_column="3"
				                android:text="Take Photo"
				                android:onClick="onTakeImage" />
				        </TableRow>
		«ELSE»    <TableRow>
		      <TextView
				   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
«««				   android:hint="«view.substring(0,view.indexOf('.')).toFirstUpper»"
				   android:textStyle="bold"
				   android:background="#EEFFBB"
				   android:text="«view.substring(0,view.indexOf('.')).toFirstUpper»:" />
				
			  <EditText
				   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Field"
		«IF view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Double" || view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Int" || view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Float"»		android:inputType="number|numberDecimal"
		«ELSEIF view.substring(view.indexOf('.')+1,view.indexOf('@'))=="Date" »		   android:hint="DD-MM-YYYY"
		«ELSEIF view.substring(view.indexOf('.')+1,view.indexOf('@')).contains ("Enumeration")»		   android:hint="«FOR i : 0..enumerationList.length-1 »«IF enumerationList.get(i).contains(view.substring(view.indexOf('Enumeration')+11,view.indexOf('@')))»«enumerationList.get(i).substring(enumerationList.get(i).indexOf('.')+1)»«IF i+1 < enumerationList.length && enumerationList.get(i+1).contains(view.substring(view.indexOf('Enumeration')+11,view.indexOf('@')))»/«ENDIF»«ENDIF»«ENDFOR»"«ENDIF»
				   android:layout_span="4" />
			</TableRow>	
		«ENDIF»«ENDFOR»
		    <TableRow>
				<Button
		            android:id="@+id/«usecaseName»Search"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="1"
		            android:background="#AAAAFF"
		            android:text="Search"
		            android:onClick="«usecaseName»Search"
		            />		    
		        <Button
		            android:id="@+id/«usecaseName»OK"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="1"
		            android:background="#AAAAFF"
		            android:text="OK"
		            android:onClick="«usecaseName»OK"
		            />
		        <Button
		            android:id="@+id/«usecaseName»Cancel"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="3"
		            android:background="#FFAAAA"
		            android:text="Cancel"
		            android:onClick="«usecaseName»Cancel"
		            />
		    </TableRow>
		</TableLayout>
		</ScrollView>
		'''
		else if (usecaseTask.contains('remove') || usecaseTask.contains('add'))
		'''
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		  xmlns:tools="http://schemas.android.com/tools"
		  android:layout_width="match_parent"
		  android:layout_height="match_parent"
		  android:stretchColumns="1"
		  tools:context=".«usecaseName.toFirstUpper»Fragment">
		  <TableRow>
		  <TextView
		    android:id="@+id/«usecaseName»«id»Label"
		    android:textStyle="bold"
		    android:background="#EEFFBB"
		    android:text="«id.toFirstUpper»:" />
		  <EditText
		    android:id="@+id/«usecaseName»«id»Field"
		    android:layout_span="4" />
		  </TableRow>
		  <TableRow>
		  <TextView
		    android:id="@+id/«usecaseName»«id2»Label"
		    android:textStyle="bold"
		    android:background="#EEFFBB"
		    android:text="«id2.toFirstUpper»:" />
		  <EditText
		    android:id="@+id/«usecaseName»«id2»Field"
		    android:layout_span="4" />
		  </TableRow>
		 <TableRow>
		  <TextView
		    android:id="@+id/«usecaseName»«id»SpinnerLabel"
		    android:textStyle="bold"
		    android:background="#EEFFBB"
		    android:text="«entityName»:" />
		<Spinner
		  android:id="@+id/«usecaseName»«id»Spinner"
		  android:layout_width="fill_parent"
		  android:layout_height="wrap_content" 
		  android:layout_span="4" />
		 </TableRow>
		 <TableRow>
		  <TextView
		    android:id="@+id/«usecaseName»«id2»SpinnerLabel"
		    android:textStyle="bold"
		    android:background="#EEFFBB"
		    android:text="«entityName2»:" />
		<Spinner
		  android:id="@+id/«usecaseName»«id2»Spinner"
		  android:layout_width="fill_parent"
		  android:layout_height="wrap_content" 
		  android:layout_span="4" />
		 </TableRow>
		 <TableRow>
		  <Button
		    android:id="@+id/«usecaseName»OK"
		    android:layout_width="wrap_content"
		    android:layout_height="wrap_content"
		    android:layout_column="1"
		    android:background="#AAAAFF"
		    android:text="OK"
		    android:onClick="«usecaseName»OK"
		    />
		  <Button
		    android:id="@+id/«usecaseName»Cancel"
		    android:layout_width="wrap_content"
		    android:layout_height="wrap_content"
		    android:layout_column="3"
		    android:background="#FFAAAA"
		    android:text="Cancel"
		    android:onClick="«usecaseName»Cancel"
		    />
		 </TableRow>
		</TableLayout>
		'''
		else if (usecaseTask.contains('classify'))
		'''«FOR item: uc.usecaseBodyElement»
		«IF item instanceof MachineLearning»
		«IF item.type.toString == 'image'»
		<?xml version="1.0" encoding="utf-8"?>
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		        xmlns:tools="http://schemas.android.com/tools"
		        android:layout_width="match_parent"
		        android:stretchColumns="1"
		        android:layout_height="match_parent"
		        tools:context=".«usecaseName.toFirstUpper»Fragment">

		    	<TableRow>
			        <TextView
			            android:id="@+id/«usecaseName»«id»Label"
			            android:textStyle="bold"
			            android:background="#EEFFBB"
			            android:text="«id»:" />
			        
			        <EditText
			            android:id="@+id/«usecaseName»«id»Field"
			            android:layout_span="4" />
			    </TableRow>		
				<TableRow>
		           	 <TextView
		                android:id="@+id/«usecaseName»Label"
		                android:textStyle="bold"
		                android:background="#EEFFBB"
		                android:text="«usecaseName»:" />
		            <Spinner
		                android:id="@+id/«usecaseName»Spinner"
		                android:layout_width="fill_parent"
		                android:layout_height="wrap_content"
		                android:layout_span="4" />
					</TableRow>
		        <TableRow>
		        	<TextView
		        		android:id="@+id/textViewLabel"
		        		android:textStyle="bold"
		        		android:background="#EEFFBB"
		        		android:text="Result:" />
		            <TextView
		                android:id="@+id/textView"
		                android:textStyle="bold"
		                android:layout_span="4" />
		        </TableRow>
		        <TableRow>
		            <Button
		                android:id="@+id/«usecaseName»OK"
		                android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:background="#AAAAFF"
		                android:layout_column="1"
		                android:text="Classify" 
		                android:onClick="«usecaseName»OK"/>
					<Button
				      android:id="@+id/«usecaseName»Cancel"
				      android:layout_width="wrap_content"
				      android:layout_height="wrap_content"
				      android:background="#AAAAFF"
				      android:layout_column="3"
				      android:text="Cancel"
				      android:onClick="«usecaseName»Cancel" />
		        </TableRow>		
		</TableLayout>
		«ELSEIF item.type.toString == 'audio'»
		<?xml version="1.0" encoding="utf-8"?>
		<LinearLayout
		    xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:orientation="vertical"
		    tools:context=".RecordingFragment">
		
		    <Button
		        android:id="@+id/buttonRecord"
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content"
		        android:onClick="record"
		        android:layout_marginTop="100dp"
		        android:text="Record"/>
		
		    <Button
		        android:id="@+id/buttonPlayRecording"
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content"
		        android:onClick="playRecording"
		        android:text="Play Record"/>
		
		    <Button
		        android:id="@+id/buttonAnalysing"
		        android:layout_width="match_parent"
		        android:layout_height="wrap_content"
		        android:text="Analyse"/>
		
		    <TextView
		        android:id="@+id/outputTextViewabel"
		        android:layout_width="wrap_content"
		        android:layout_height="wrap_content"
		        android:text="Classification Result:" />
		
		    <TextView
		        android:id="@+id/outputTextView"
		        android:textStyle="bold"
		        android:layout_width="wrap_content"
		        android:layout_height="wrap_content" />
		
		</LinearLayout>
		«ELSEIF item.type.toString == 'numData'»
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".«usecaseName.toFirstUpper»Fragment">
		    
		«FOR element: uc.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»«IF derivedList.contains(element.name+"."+entityName+'@'+element.type.get)»    <TableRow>
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
					 android:textStyle="bold"
					 android:background="#EEFFBB"
					 android:text="«element.name.toFirstUpper»:" />
														
			    <TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»View"
					 android:textStyle="bold"
					 android:layout_span="4" />
				</TableRow>	
		«ELSE»	<TableRow>
			<TextView
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ENDIF»
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,usecaseName, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,usecaseName)»
		«ENDIF»
		«ENDIF»«ENDFOR»
		«FOR element: uc.params»«IF element.type instanceof DataType»«IF derivedList.contains(element.name+"."+entityName+'@'+element.type.get)»    <TableRow>
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
					 android:textStyle="bold"
					 android:background="#EEFFBB"
					 android:text="«element.name.toFirstUpper»:" />
																
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»View"
					 android:textStyle="bold"
					 android:layout_span="4" />
				</TableRow>	
		«ELSE»	<TableRow>
			<TextView
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ENDIF»
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,usecaseName, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,usecaseName)»
		«ENDIF»
		«ENDFOR»
			<TableRow>
			<Button
				android:id="@+id/«usecaseName»OK"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#AAAAFF"
				android:layout_column="1"
				android:text="OK"
				android:onClick="«usecaseName»OK" />
			<Button
				android:id="@+id/«usecaseName»Cancel"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#FFAAAA"
				android:layout_column="3"
				android:text="Cancel"
				android:onClick="«usecaseName»Cancel" />
			</TableRow>
								    
			<TableRow>
			<TextView
				android:id="@+id/«usecaseName»ResultLabel"
«««				android:hint="«usecaseName»"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="Result:" />
			<TextView
				android:id="@+id/«usecaseName»Result"
				android:textStyle="bold"
				android:layout_span="4" />
			</TableRow>
		«FOR e: uc.usecaseBodyElement»«IF e instanceof ExtendedBy»
		«FOR element: e.extendby.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»	<TableRow>
			<TextView
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,e.extendby.name, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,e.extendby.name)»
						«ENDIF»
						«ENDIF»«ENDFOR»
		«FOR element: e.extendby.params»«IF element.type instanceof DataType»	<TableRow>
			<TextView
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,e.extendby.name, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,e.extendby.name)»
								«ENDIF»
								«ENDFOR»
			<TableRow>
			<Button
				android:id="@+id/«e.extendby.name»OK"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#AAAAFF"
				android:layout_column="1"
				android:text="OK"
				android:onClick="«e.extendby.name»OK" />
			<Button
				android:id="@+id/«e.extendby.name»Cancel"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#FFAAAA"
				android:layout_column="3"
				android:text="Cancel"
				android:onClick="«e.extendby.name»Cancel" />
			</TableRow>
										    
			<TableRow>
			<TextView
				android:id="@+id/«e.extendby.name»ResultLabel"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="Result:" />
			<TextView
				android:id="@+id/«e.extendby.name»Result"
				android:textStyle="bold"
				android:layout_span="4" />
			</TableRow>
				        
		«ENDIF»«ENDFOR»
		
		</TableLayout>
		«ELSEIF item.type.toString == 'sensorData'»
				<?xml version="1.0" encoding="utf-8"?>
				<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
				        xmlns:tools="http://schemas.android.com/tools"
				        android:layout_width="match_parent"
				        android:layout_height="match_parent"
				        tools:context=".«usecaseName.toFirstUpper»Fragment">
				    <TableLayout
				        android:layout_width="match_parent"
				        android:layout_height="match_parent"
				        android:stretchColumns="1">
				
				«FOR sensor: sensorList»
				        <TableRow>
				            <!-- «sensor.toLowerCase» Sensor Output -->
				            <TextView
				                android:id="@+id/«sensor.toLowerCase»SensorLabel"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:textStyle="bold"
				                android:text="«sensor.toLowerCase.toFirstUpper» Sensor: "/>
				        </TableRow>
				        <TableRow>
				            <TextView
			                	android:id="@+id/«sensor.toLowerCase»SensorValue"
				                android:textStyle="bold"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:text=""/>
				        </TableRow>
				        
				«ENDFOR»

		        <TableRow>
		            <TextView
		               android:id="@+id/resultLabel"
		               android:layout_width="wrap_content"
		                android:layout_height="wrap_content"
		                android:textStyle="bold"
				        android:background="#EEFFBB"
		              android:text="Classification Result:" />
		
		            <TextView
		                android:id="@+id/result"
		                android:layout_span="4" />
		        </TableRow>

				        <TableRow>
				            <Button
				                android:id="@+id/buttonStart"
				                android:layout_width="0dp"
				                android:layout_height="wrap_content"
				                android:layout_weight="1"
				                android:onClick="start"
				                android:text="Start" />
				        </TableRow>
				        <TableRow>
				            <Button
				                android:id="@+id/buttonStop"
				                android:layout_width="0dp"
				                android:layout_height="wrap_content"
				                android:layout_weight="1"
				                android:onClick="stop"
				                android:text="Stop" />
				        </TableRow>
				    </TableLayout>
				</FrameLayout>		
		«ENDIF»
		«ENDIF»
		«ENDFOR»
		'''
		else if (usecaseTask.contains('light') ||  usecaseTask.contains('temperature') ||  usecaseTask.contains('accelerometer') ||  usecaseTask.contains('gravity') ||  usecaseTask.contains('gyroscope') ||  usecaseTask.contains('step_counter'))
		'''
				<?xml version="1.0" encoding="utf-8"?>
				<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
				        xmlns:tools="http://schemas.android.com/tools"
				        android:layout_width="match_parent"
				        android:layout_height="match_parent"
				        tools:context=".«usecaseName.toFirstUpper»Fragment">
				    <TableLayout
				        android:layout_width="match_parent"
				        android:layout_height="match_parent"
				        android:stretchColumns="1">
				
				«FOR sensor: sensorList»
				        <TableRow>
				            <!-- «sensor.toLowerCase» Sensor Output -->
				            <TextView
				                android:id="@+id/«sensor.toLowerCase»SensorLabel"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:textStyle="bold"
				                android:text="«sensor.toLowerCase.toFirstUpper» Sensor: "/>
				        </TableRow>
				        <TableRow>
				            <TextView
			                	android:id="@+id/«sensor.toLowerCase»SensorValue"
				                android:textStyle="bold"
				                android:layout_width="wrap_content"
				                android:layout_height="wrap_content"
				                android:text=""/>
				        </TableRow>
				        
				«ENDFOR»

				        <TableRow>
				            <Button
				                android:id="@+id/buttonStart"
				                android:layout_width="0dp"
				                android:layout_height="wrap_content"
				                android:layout_weight="1"
				                android:onClick="start"
				                android:text="Start" />
				        </TableRow>
				        <TableRow>
				            <Button
				                android:id="@+id/buttonStop"
				                android:layout_width="0dp"
				                android:layout_height="wrap_content"
				                android:layout_weight="1"
				                android:onClick="stop"
				                android:text="Stop" />
				        </TableRow>
				    </TableLayout>
				</FrameLayout>
		'''
		else if (usecaseTask.contains('searchBy'))
		'''
		<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
			android:layout_width="match_parent"
			android:layout_height="match_parent">
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".«usecaseName.toFirstUpper»Fragment" >
		    
		    <TableRow>
			     <TextView
			         android:id="@+id/«usecaseName»Label"
		             android:textStyle="bold"
		             android:background="#EEFFBB"
			         android:text="«searchBy.toFirstUpper»:" />
			        
			    <EditText
			         android:id="@+id/«usecaseName»Field"
		«FOR b: parameterList»«IF b.substring(0,b.indexOf('.')) == searchBy && (b.substring(b.indexOf('.')+1, b.indexOf('@')) == 'Date') »			android:hint="DD-MM-YYYY"«ELSEIF b.substring(0,b.indexOf('.')) == searchBy && (b.substring(b.indexOf('.')+1, b.indexOf('@')) == 'Int' || b.substring(b.indexOf('.')+1, b.indexOf('@')) == 'Double' || b.substring(b.indexOf('.')+1, b.indexOf('@')) == 'Float')»			android:inputType="number|numberDecimal"«ENDIF»«ENDFOR»
			         android:layout_span="4" />
			</TableRow>	
		    <TableRow>
		        <TextView
		            android:id="@+id/«usecaseName»SpinnerLabel"
		            android:textStyle="bold"
		            android:background="#EEFFBB"
		            android:text="«usecaseName»:" />
		        <Spinner
		            android:id="@+id/«usecaseName»Spinner"
		            android:layout_width="fill_parent"
		            android:layout_height="wrap_content"
		            android:layout_span="4" />
		        </TableRow>
		«FOR view : parameterList»«IF view.substring(view.indexOf('.')+1,view.indexOf('@')) == "Bitmap"»    <TableRow>
							  <TextView
							       android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
							       android:textStyle="bold"
							       android:background="#EEFFBB"
							       android:text="Image:" />
							  <ImageView
							        android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»ImageView"
							        tools:srcCompat="@tools:sample/avatars"
							        android:layout_width="fill_parent"
							        android:layout_height="300dp"
								    android:layout_span="4" />
						     </TableRow>
						     
		«ELSE»    <TableRow>
		      <TextView
				   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»Label"
				   android:textStyle="bold"
				   android:background="#EEFFBB"
				   android:text="«view.substring(0,view.indexOf('.')).toFirstUpper»:" />
				
			  <TextView
				   android:id="@+id/«usecaseName»«view.substring(0,view.indexOf('.'))»View"
				   android:textStyle="bold"
				   android:layout_span="4" />
			</TableRow>	
		«ENDIF»«ENDFOR»
		    <TableRow>
		        <Button
		            android:id="@+id/«usecaseName»OK"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="1"
		            android:background="#AAAAFF"
		            android:text="OK"
		            android:onClick="«usecaseName»OK"
		            />
		        <Button
		            android:id="@+id/«usecaseName»Cancel"
		            android:layout_width="wrap_content"
		            android:layout_height="wrap_content"
		            android:layout_column="3"
		            android:background="#FFAAAA"
		            android:text="Cancel"
		            android:onClick="«usecaseName»Cancel"
		            />
		    </TableRow>
		</TableLayout>
		</ScrollView>
		'''
		else 
		'''
		<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
		    xmlns:tools="http://schemas.android.com/tools"
		    android:layout_width="match_parent"
		    android:layout_height="match_parent"
		    android:stretchColumns="1"
		    tools:context=".«usecaseName.toFirstUpper»Fragment">
		«FOR element: uc.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»«IF derivedList.contains(element.name+"."+entityName+'@'+element.type.get)»    <TableRow>
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
					 android:background="#EEFFBB"
					 android:text="«element.name.toFirstUpper»:" />
												
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»View"
					 android:textStyle="bold"
					 android:layout_span="4" />
				</TableRow>	
		«ELSE»	<TableRow>
			<TextView
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ENDIF»
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,usecaseName, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,usecaseName)»
		«ENDIF»
		«ENDIF»«ENDFOR»
		«FOR element: uc.params»«IF element.type instanceof DataType»«IF element.type instanceof DataType»«IF derivedList.contains(element.name+"."+entityName+'@'+element.type.get)»    <TableRow>
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
					 android:textStyle="bold"
					 android:background="#EEFFBB"
					 android:text="«element.name.toFirstUpper»:" />
				<TextView
					 android:id="@+id/«usecaseName»«element.name.toFirstUpper»View"
					 android:textStyle="bold"
					 android:layout_span="4" />
				</TableRow>	
		«ELSE»	<TableRow>
			<TextView
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«usecaseName»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ENDIF»
		«ENDIF»
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,usecaseName, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,usecaseName)»
		«ENDIF»
		«ENDFOR»
		«IF usecaseTask.contains('circleProgressBar')»
	    <TableRow>
	        <TextView
	            android:id="@+id/progressBarLabel"
	            android:hint="Target calories"
	            android:textStyle="bold"
	            android:background="#EEFFBB"
	            android:text="Progress Bar:" />
	        <ProgressBar
	            android:id="@+id/progressBar"
	            style="@style/CircularDeterminateProgressBar"
	            android:layout_width="200dp"
	            android:layout_height="200dp" />
	    </TableRow>
	    
	    <TableRow>
	        <TextView
	            android:id="@+id/percentProgressBarLabel"
	            android:hint="Target calories"
	            android:textStyle="bold"
	            android:background="#EEFFBB"
	            android:text="Percent of consumed calories:" />
	        <TextView
	            android:id="@+id/percentProgressBar"
	            android:layout_width="wrap_content"
	            android:layout_height="wrap_content"
	            android:textAppearance="@style/TextAppearance.AppCompat.Large" />
	    </TableRow>
	    «ENDIF»
			<TableRow>
			<Button
				android:id="@+id/«usecaseName»OK"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#AAAAFF"
				android:layout_column="1"
				android:text="OK"
				android:onClick="«usecaseName»OK" />
			<Button
				android:id="@+id/«usecaseName»Cancel"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#FFAAAA"
				android:layout_column="3"
				android:text="Cancel"
				android:onClick="«usecaseName»Cancel" />
			</TableRow>
								    
			<TableRow>
			<TextView
				android:id="@+id/«usecaseName»ResultLabel"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="Result:" />
			<TextView
				android:id="@+id/«usecaseName»Result"
				android:textStyle="bold"
				android:layout_span="4" />
			</TableRow>
		«FOR e: uc.usecaseBodyElement»«IF e instanceof ExtendedBy»
		«FOR element: e.extendby.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»«IF derivedList.contains(element.name+"."+entityName+'@'+element.type.get)»    <TableRow>
						<TextView
							 android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
							 android:textStyle="bold"
							 android:background="#EEFFBB"
							 android:text="«element.name.toFirstUpper»:" />
						<TextView
							 android:id="@+id/«usecaseName»«element.name.toFirstUpper»View"
							 android:textStyle="bold"
							 android:layout_span="4" />
						</TableRow>	
		«ELSE»	<TableRow>
			<TextView
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ENDIF»
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,e.extendby.name, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,e.extendby.name)»
						«ENDIF»
						«ENDIF»«ENDFOR»
		«FOR element: e.extendby.params»«IF element.type instanceof DataType»«IF derivedList.contains(element.name+"."+entityName+'@'+element.type.get)»    <TableRow>
						<TextView
							 android:id="@+id/«usecaseName»«element.name.toFirstUpper»Label"
							 android:textStyle="bold"
							 android:background="#EEFFBB"
							 android:text="«element.name.toFirstUpper»:" />
						<TextView
							 android:id="@+id/«usecaseName»«element.name.toFirstUpper»View"
							 android:textStyle="bold"
							 android:layout_span="4" />
						</TableRow>	
		«ELSE»	<TableRow>
			<TextView
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Label"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="«element.name.toFirstUpper»:" />
			<EditText
				android:id="@+id/«e.extendby.name»«element.name.toFirstUpper»Field"
		«IF element.type.get=="Double" || element.type.get=="Int" || element.type.get=="Float"»		android:inputType="number|numberDecimal"«ELSEIF element.type.get=="Date"»			android:hint="DD-MM-YYYY"«ENDIF»
				android:layout_span="4" />
			</TableRow>
		«ENDIF»
		«ELSEIF element.type.ref instanceof Enumeration»«getScreenELement(element,e.extendby.name, enumerationList)»
		«ELSEIF element.type.ref instanceof Class»«getScreenELement(element,e.extendby.name)»
		«ENDIF»
		«ENDFOR»
		«IF usecaseTask.contains('circleProgressBar')»
	    <TableRow>
	        <TextView
	            android:id="@+id/progressBarLabel"
	            android:hint="Target calories"
	            android:textStyle="bold"
	            android:background="#EEFFBB"
	            android:text="Progress Bar:" />
	        <ProgressBar
	            android:id="@+id/progressBar"
	            style="@style/CircularDeterminateProgressBar"
	            android:layout_width="200dp"
	            android:layout_height="200dp" />
	    </TableRow>
	    
	    <TableRow>
	        <TextView
	            android:id="@+id/percentProgressBarLabel"
	            android:hint="Target calories"
	            android:textStyle="bold"
	            android:background="#EEFFBB"
	            android:text="Percent of consumed calories:" />
	        <TextView
	            android:id="@+id/percentProgressBar"
	            android:layout_width="wrap_content"
	            android:layout_height="wrap_content"
	            android:textAppearance="@style/TextAppearance.AppCompat.Large" />
	    </TableRow>
	    «ENDIF»
			<TableRow>
			<Button
				android:id="@+id/«e.extendby.name»OK"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#AAAAFF"
				android:layout_column="1"
				android:text="OK"
				android:onClick="«e.extendby.name»OK" />
			<Button
				android:id="@+id/«e.extendby.name»Cancel"
				android:layout_width="wrap_content"
				android:layout_height="wrap_content"
				android:background="#FFAAAA"
				android:layout_column="3"
				android:text="Cancel"
				android:onClick="«e.extendby.name»Cancel" />
			</TableRow>
										    
			<TableRow>
			<TextView
				android:id="@+id/«e.extendby.name»ResultLabel"
				android:textStyle="bold"
				android:background="#EEFFBB"
				android:text="Result:" />
			<TextView
				android:id="@+id/«e.extendby.name»Result"
				android:textStyle="bold"
				android:layout_span="4" />
			</TableRow>
				        
		«ENDIF»«ENDFOR»
		
		</TableLayout>
		'''
	}
	
/**
 *   
 * Fragment Usecase (Entity) SQL
 * 
 */	
						
	def generateUseCaseFragmentClassKotlin(Usecase usecase, String fragmentName, String screen, List<String> usecaseParameterList, String appName, List<String> uiParameterList, List<String> uiElementsList2, List<String> uiDeleteList, List<String> uiList, List<String> idList, List<String> spinnerUsecaseList, String task, List<String> classNameCloud, List<String>  derivedList, List<String> sensorList) {
	var useCaseName = usecase.fullyQualifiedName.lastSegment.toFirstLower
	var entityName = ""
	var id = ""
	entityName = getEntity(usecase)
	id = getID(entityName, idList)
	var entityName2 = ""
	var id2 = ""
	if (useCaseName.toLowerCase.contains('remove') || useCaseName.toLowerCase.contains('add')) {
	for (element : usecase.usecaseBodyElement)
		if (element instanceof Stereotype) 
			if (element.str == 'feature'){
			entityName = element.ref1.fullyQualifiedName.lastSegment
			id = getID(entityName, idList)
			entityName2 = element.ref2.fullyQualifiedName.lastSegment
			id2 = getID(entityName2, idList)
			}
	}
	var usecaseTask = getTask(usecase)
	var searchBy = getSearchName(usecase)
	
	if(!contansOnListFragmentInteractionListener.contains(fragmentName+"."+entityName+"&"+appName) && fragmentName.contains('List'))
	contansOnListFragmentInteractionListener.add(fragmentName+"."+entityName+"&"+appName)

	if (usecaseTask.contains('createProfile') || task == 'createProfile')
	'''«createProfile (appName, usecaseParameterList, useCaseName, fragmentName, entityName, derivedList, screen)»'''
	else if (usecaseTask.contains('create') || task == 'create')
	'''
	package com.example.«appName»
		
	import android.content.Context
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»
	import android.Manifest
	import android.app.Activity
	import android.content.Intent
	import android.content.pm.PackageManager
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.graphics.ImageDecoder
	import android.graphics.Matrix
	import android.graphics.drawable.BitmapDrawable
	import android.icu.text.SimpleDateFormat
	import android.media.ExifInterface
	import android.net.Uri
	import android.os.Build
	import android.util.Base64
	import java.io.ByteArrayOutputStream
	import android.os.Environment
	import android.provider.MediaStore
	import java.io.File
	import java.io.IOException
	import androidx.core.content.ContextCompat
	import androidx.core.content.FileProvider
	«ENDIF»«ENDIF»«ENDFOR»
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import java.lang.Exception
	import java.util.*

	class «fragmentName» : Fragment(), View.OnClickListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
			private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextField: EditText
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ENDIF»«ENDIF»«ENDFOR»
	
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	val logTag = "MLImageHelper"
	val captureImageActivityRequestCode = 1034
	val pickImageActivityRequestCode = 1064
	val requestReadExternalStorage = 2031
	lateinit var photoFile: File

	lateinit var buttonPick: Button
	lateinit var buttonCapture: Button
	
	«ENDIF»«ENDIF»«ENDFOR»
	    private lateinit var create«entityName»Button: Button
		private lateinit var cancel«entityName»Button: Button

			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	
			«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
			«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
			«ELSE»
			«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
			«ENDIF»«ENDIF»«ENDFOR»
			
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
	
			create«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
			create«entityName»Button.setOnClickListener(this)
	
			cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«entityName»Button.setOnClickListener(this)
			
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
			buttonPick.setOnClickListener(this)
	
			buttonCapture = root.findViewById(R.id.buttonTakePhoto)
			buttonCapture.setOnClickListener(this)		
			
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
					myContext,
					Manifest.permission.READ_EXTERNAL_STORAGE
				) != PackageManager.PERMISSION_GRANTED
			) {
				requestPermissions(
					arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
					requestReadExternalStorage
				)
		}
		
	«ENDIF»«ENDIF»«ENDFOR»		
		    return root
		}
	
		override fun onClick(v: View?) {
			val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			try {
				imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}
			when (v?.id) {
				R.id.«useCaseName»OK-> {
					createOK()
				}
				R.id.«useCaseName»Cancel-> {
					createCancel()
				}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		R.id.buttonPickPhoto-> {
					onPickImage()
				}
				R.id.buttonTakePhoto-> {
					onTakeImage()
				}
	«ENDIF»«ENDIF»«ENDFOR»
			}
		}
	
		private fun createOK () {
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	if («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() != null) {
				//Convert image to bitmap
				val bitmap = («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() as BitmapDrawable).getBitmap()
				val stream = ByteArrayOutputStream()
				bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
				val image = stream.toByteArray()
	
				// Android Bitmap to Base64 String
				val encoded = Base64.encodeToString(image, Base64.DEFAULT)
	
	«ENDIF»«ENDIF»«ENDFOR»
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0, b.indexOf('.'))»Data = encoded
			«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextView.text.toString()
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSE»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ENDIF»«ENDIF»«ENDFOR»

				if («entityName.toFirstLower»Bean.isCreate«entityName»Error()) {
					Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
					Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
						«entityName.toFirstLower»Bean.create«entityName»()
						Toast.makeText(myContext, "«entityName» created!", Toast.LENGTH_LONG).show()
				}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		} else {
					Toast.makeText(myContext, "Please select or take an image!", Toast.LENGTH_SHORT).show()
				}
	«ENDIF»«ENDIF»«ENDFOR»
		}
	
		private fun createCancel () {
			«entityName.toFirstLower»Bean.resetData()
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»TextView.text = ""
	«ELSE»		«b.substring(0, b.indexOf('.'))»TextField.setText("")
	«ENDIF»«ENDIF»«ENDFOR»
		}
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		fun onTakeImage() {
			// create Intent to take a picture and return control to the calling application
			val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
			// Create a File reference for future access
			photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
	
			// wrap File object into a content provider
			// required for API >= 24
			// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
			val fileProvider = FileProvider.getUriForFile(
				myContext, "com.example.«appName»",
				photoFile)
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
	
			// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
			// So as long as the result is not null, it's safe to use the intent.
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				// Start the image capture intent to take photo
				activity?.startActivityForResult(intent, captureImageActivityRequestCode)
			}
		}
	
		// Returns the File for a photo stored on disk given the fileName
		fun getPhotoFileUri(fileName: String): File {
			// Get safe storage directory for photos
			// Use `getExternalFilesDir` on Context to access package-specific directories.
			// This way, we don't need to request external read/write runtime permissions.
			val mediaStorageDir: File =
				File(myContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
	
			// Create the storage directory if it does not exist
			if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
				Log.d(logTag, "failed to create directory")
			}
	
			// Return the file target for the photo based on filename
			return File(mediaStorageDir.path + File.separator + fileName)
		}
	
		/**
		 * getCapturedImage():
		 * Decodes and crops the captured image from camera.
		 */
		private fun getCapturedImage(): Bitmap {
			// Get the dimensions of the View
			val targetW = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».width
			val targetH = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».height
	
			var bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = true
	
			BitmapFactory.decodeFile(photoFile.absolutePath)
			val photoW = bmOptions.outWidth
			val photoH = bmOptions.outHeight
			val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
	
			bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = false
			bmOptions.inSampleSize = scaleFactor
			bmOptions.inMutable = true
			return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
		}
	
		private fun rotateIfRequired(bitmap: Bitmap) {
			try {
				val exifInterface = ExifInterface(
					photoFile.absolutePath
				)
				val orientation = exifInterface.getAttributeInt(
					ExifInterface.TAG_ORIENTATION,
					ExifInterface.ORIENTATION_UNDEFINED
				)
				if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
					rotateImage(bitmap, 90f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
					rotateImage(bitmap, 180f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
					rotateImage(bitmap, 270f)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
		}
	
		/**
		 * Rotate the given bitmap.
		 */
		private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
			val matrix = Matrix()
			matrix.postRotate(angle)
			return Bitmap.createBitmap(
				source, 0, 0, source.width, source.height,
				matrix, true
			)
		}
	
		fun onPickImage() {
			// create Intent to take a picture and return control to the calling application
			val intent = Intent(Intent.ACTION_GET_CONTENT)
			intent.type = "image/*"
	
			// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
			// So as long as the result is not null, it's safe to use the intent.
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				// Start the image capture intent to take photo
				startActivityForResult(intent, pickImageActivityRequestCode)
			}
		}
	
		protected fun loadFromUri(photoUri: Uri?): Bitmap? {
			var image: Bitmap? = null
			try {
				image = if (Build.VERSION.SDK_INT > 27) {
					val source = ImageDecoder.createSource(
						myContext.getContentResolver(),
						photoUri!!
					)
					ImageDecoder.decodeBitmap(source)
				} else {
					MediaStore.Images.Media.getBitmap(myContext.getContentResolver(), photoUri)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
			return image
		}
	
		override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
			super.onActivityResult(requestCode, resultCode, data)
			if (requestCode == captureImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val bitmap = getCapturedImage()
					rotateIfRequired(bitmap)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(bitmap)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
				}
			} else if (requestCode == pickImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val takenImage = loadFromUri(data?.data)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(takenImage)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
				}
			}
		}
	«ENDIF»«ENDIF»«ENDFOR»
			
	}
	'''
	else if (usecaseTask.contains('list') || task == 'list')
	'''
	package com.example.«appName»
		
	import android.content.Context
	import android.os.Bundle
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import androidx.fragment.app.Fragment
	import androidx.recyclerview.widget.GridLayoutManager
	import androidx.recyclerview.widget.LinearLayoutManager
	import androidx.recyclerview.widget.RecyclerView
	import java.lang.RuntimeException

	class «fragmentName» : Fragment() { 
		private var mColumnCount = 1
		private var mListener: OnList«entityName»FragmentInteractionListener? = null
	
		private var root: View? = null
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
			  		
	    companion object {
	    	const val ArgColumnCount = "column-count"
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
				args.putInt(ArgColumnCount, 1)
				fragment.arguments = args
				fragment.myContext = c
				return fragment
			}
		}
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	        if (arguments != null) {
	        	mColumnCount = requireArguments().getInt(ArgColumnCount)
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			val view = inflater.inflate(R.layout.«screen», container, false)
			model = ModelFacade.getInstance(myContext)
	
			if (view is RecyclerView) {
				val context = view.getContext()
				if (mColumnCount <= 1) {
					view.layoutManager = LinearLayoutManager(context)
				} else {
					view.layoutManager = GridLayoutManager(context, mColumnCount)
				}
			}
			root = view
	
			return root as View
		}
	
		override fun onAttach(context: Context) {
			super.onAttach(context)
			if (context is OnList«entityName»FragmentInteractionListener) {
				mListener = context
			} else {
				throw RuntimeException("$context must implement OnList«entityName»FragmentInteractionListener")
			}
		}
	
		override fun onResume() {
			super.onResume()
			(root as RecyclerView).adapter = «entityName»RecyclerViewAdapter(model.list«entityName»(), mListener!!)
		}
	
		override fun onDetach() {
			super.onDetach()
			mListener = null
		}
	
		interface OnList«entityName»FragmentInteractionListener {
			fun onList«entityName»FragmentInteraction(item: «entityName»VO)
		}
	}
	'''
	else if (usecaseTask.contains('edit') || task == 'edit')
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import java.lang.Exception
	import java.util.ArrayList
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»
	import android.Manifest
	import android.app.Activity
	import android.content.Intent
	import android.content.pm.PackageManager
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.graphics.ImageDecoder
	import android.graphics.Matrix
	import android.graphics.drawable.BitmapDrawable
	import android.icu.text.SimpleDateFormat
	import android.media.ExifInterface
	import android.net.Uri
	import android.os.Build
	import android.util.Base64
	import java.io.ByteArrayOutputStream
	import android.os.Environment
	import android.provider.MediaStore
	import java.io.File
	import java.io.IOException
	import androidx.core.content.ContextCompat
	import androidx.core.content.FileProvider
	import androidx.lifecycle.lifecycleScope
	import java.util.*
	«ENDIF»«ENDIF»«ENDFOR»
	

	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
		private lateinit var edit«entityName»Spinner: Spinner
		private var all«entityName»«id»s: List<String> = ArrayList()

		private lateinit var search«entityName»Button : Button	
		private lateinit var edit«entityName»Button : Button
		private lateinit var cancel«entityName»Button : Button	

	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
		private var «b.substring(0,b.indexOf('.'))»Data = ""
		var d«b.substring(0,b.indexOf('.'))»: Bitmap? = null
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextField: EditText
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ENDIF»«ENDIF»«ENDFOR»

	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	val logTag = "MLImageHelper"
	val captureImageActivityRequestCode = 1034
	val pickImageActivityRequestCode = 1064
	val requestReadExternalStorage = 2031
	lateinit var photoFile: File

	lateinit var buttonPick: Button
	lateinit var buttonCapture: Button
	
	«ENDIF»«ENDIF»«ENDFOR»
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }

	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
			model = ModelFacade.getInstance(myContext)

			edit«entityName»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())«ENDIF»

			all«entityName»«id»s = model.all«entityName»«id.toFirstUpper»s()
			val edit«entityName»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
			edit«entityName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			edit«entityName»Spinner.adapter = edit«entityName»Adapter
	
			edit«entityName»Spinner.onItemSelectedListener = this
			
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
			search«entityName»Button = root.findViewById(R.id.«useCaseName»Search)
			search«entityName»Button.setOnClickListener(this)
			edit«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
			edit«entityName»Button.setOnClickListener(this)
			cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«entityName»Button.setOnClickListener(this)

	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
	«ELSE»		«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
	«ENDIF»«ENDIF»«ENDFOR»
	
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
			buttonPick.setOnClickListener(this)
	
			buttonCapture = root.findViewById(R.id.buttonTakePhoto)
			buttonCapture.setOnClickListener(this)		
			
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
					myContext,
					Manifest.permission.READ_EXTERNAL_STORAGE
				) != PackageManager.PERMISSION_GRANTED
			) {
				requestPermissions(
					arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
					requestReadExternalStorage
				)
		}
		
	«ENDIF»«ENDIF»«ENDFOR»	
			return root
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			if (parent === edit«entityName»Spinner) {
				«id»TextField.setText(all«entityName»«id»s[position])
			}
		}

		override fun onNothingSelected(parent: AdapterView<*>?) {
			//onNothingSelected
		}

		override fun onClick(v: View?) {
		val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
		try {
			imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}

		when (v?.id) {
			R.id.«useCaseName»Search-> {
				editSearch()
			}			
			R.id.«useCaseName»OK-> {
				editOK()
			}
			R.id.«useCaseName»Cancel-> {
				editCancel()
			}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		R.id.buttonPickPhoto-> {
				onPickImage()
			}
			R.id.buttonTakePhoto-> {
				onTakeImage()
			}
	«ENDIF»«ENDIF»«ENDFOR»
		  }
	    }
	    
		private fun editSearch() {
			«id»Data = «id»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«id.toFirstUpper»(«id»Data)
			
			if («entityName.toFirstLower»Bean.isSearch«entityName»IdError(all«entityName»«id»s)) {
				Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
				Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			} else {
				val selectedItem = model.get«entityName»ByPK(«id»Data)
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»				«b.substring(0, b.indexOf('.'))»TextView.text = selectedItem?.«b.substring(0, b.indexOf('.'))».toString()
	«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»    d«b.substring(0, b.indexOf('.'))» = try {
				     // convert base64 to bitmap android
				        val decodedString: ByteArray = Base64.decode(selectedItem?.«b.substring(0, b.indexOf('.'))», Base64.DEFAULT)
				        val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
				        decodedByte
				 }
				 catch (e: Exception) {
				        e.message
				        null
				 }
				viewLifecycleOwner.lifecycleScope.launchWhenStarted {
				    «b.substring(0, b.indexOf('.'))»ImageView.setImageBitmap(d«b.substring(0, b.indexOf('.'))»)}
	«ELSE»				«b.substring(0, b.indexOf('.'))»TextField.setText(selectedItem?.«b.substring(0, b.indexOf('.'))».toString())«ENDIF»
	«ENDIF»«ENDFOR»
					Toast.makeText(myContext, "search «entityName» is done!", Toast.LENGTH_LONG).show()
			}
		}

		private fun editOK() {
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	if («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() != null) {
				//Convert image to bitmap
				val bitmap = («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() as BitmapDrawable).getBitmap()
				val stream = ByteArrayOutputStream()
				bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
				val image = stream.toByteArray()
	
				// Android Bitmap to Base64 String
				val encoded = Base64.encodeToString(image, Base64.DEFAULT)
	
	«ENDIF»«ENDIF»«ENDFOR»
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextView.text.toString()
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»		«b.substring(0, b.indexOf('.'))»Data = encoded
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSE»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextField.text.toString()
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ENDIF»«ENDIF»«ENDFOR»
	
			if («entityName.toFirstLower»Bean.isEdit«entityName»Error(all«entityName»«id»s)) {
				Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
				Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			} else {
			«entityName.toFirstLower»Bean.edit«entityName»()
			Toast.makeText(myContext, "«entityName» edited!", Toast.LENGTH_LONG).show()
			}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		} else {
					Toast.makeText(myContext, "Please select or take an image!", Toast.LENGTH_SHORT).show()
				}
	«ENDIF»«ENDIF»«ENDFOR»
		}

		private fun editCancel() {
			«entityName.toFirstLower»Bean.resetData()
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»TextView.text = "" 
	«ELSE»		«b.substring(0, b.indexOf('.'))»TextField.setText("")
	«ENDIF»«ENDIF»«ENDFOR»
		}
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		fun onTakeImage() {
			// create Intent to take a picture and return control to the calling application
			val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
			// Create a File reference for future access
			photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
	
			// wrap File object into a content provider
			// required for API >= 24
			// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
			val fileProvider = FileProvider.getUriForFile(
				myContext, "com.example.«appName»",
				photoFile)
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
	
			// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
			// So as long as the result is not null, it's safe to use the intent.
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				// Start the image capture intent to take photo
				activity?.startActivityForResult(intent, captureImageActivityRequestCode)
			}
		}
	
		// Returns the File for a photo stored on disk given the fileName
		fun getPhotoFileUri(fileName: String): File {
			// Get safe storage directory for photos
			// Use `getExternalFilesDir` on Context to access package-specific directories.
			// This way, we don't need to request external read/write runtime permissions.
			val mediaStorageDir: File =
				File(myContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
	
			// Create the storage directory if it does not exist
			if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
				Log.d(logTag, "failed to create directory")
			}
	
			// Return the file target for the photo based on filename
			return File(mediaStorageDir.path + File.separator + fileName)
		}
	
		/**
		 * getCapturedImage():
		 * Decodes and crops the captured image from camera.
		 */
		private fun getCapturedImage(): Bitmap {
			// Get the dimensions of the View
			val targetW = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».width
			val targetH = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».height
	
			var bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = true
	
			BitmapFactory.decodeFile(photoFile.absolutePath)
			val photoW = bmOptions.outWidth
			val photoH = bmOptions.outHeight
			val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
	
			bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = false
			bmOptions.inSampleSize = scaleFactor
			bmOptions.inMutable = true
			return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
		}
	
		private fun rotateIfRequired(bitmap: Bitmap) {
			try {
				val exifInterface = ExifInterface(
					photoFile.absolutePath
				)
				val orientation = exifInterface.getAttributeInt(
					ExifInterface.TAG_ORIENTATION,
					ExifInterface.ORIENTATION_UNDEFINED
				)
				if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
					rotateImage(bitmap, 90f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
					rotateImage(bitmap, 180f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
					rotateImage(bitmap, 270f)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
		}
	
		/**
		 * Rotate the given bitmap.
		 */
		private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
			val matrix = Matrix()
			matrix.postRotate(angle)
			return Bitmap.createBitmap(
				source, 0, 0, source.width, source.height,
				matrix, true
			)
		}
	
		fun onPickImage() {
			// create Intent to take a picture and return control to the calling application
			val intent = Intent(Intent.ACTION_GET_CONTENT)
			intent.type = "image/*"
	
			// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
			// So as long as the result is not null, it's safe to use the intent.
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				// Start the image capture intent to take photo
				startActivityForResult(intent, pickImageActivityRequestCode)
			}
		}
	
		protected fun loadFromUri(photoUri: Uri?): Bitmap? {
			var image: Bitmap? = null
			try {
				image = if (Build.VERSION.SDK_INT > 27) {
					val source = ImageDecoder.createSource(
						myContext.getContentResolver(),
						photoUri!!
					)
					ImageDecoder.decodeBitmap(source)
				} else {
					MediaStore.Images.Media.getBitmap(myContext.getContentResolver(), photoUri)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
			return image
		}
	
		override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
			super.onActivityResult(requestCode, resultCode, data)
			if (requestCode == captureImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val bitmap = getCapturedImage()
					rotateIfRequired(bitmap)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(bitmap)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
				}
			} else if (requestCode == pickImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val takenImage = loadFromUri(data?.data)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(takenImage)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
				}
			}
		}
	«ENDIF»«ENDIF»«ENDFOR»
			 
	}
	'''
	else if (usecaseTask.contains('delete') || task == 'delete')
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import java.lang.Exception
	import java.util.ArrayList

	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
		private lateinit var delete«entityName»Spinner: Spinner
		private var all«entityName»«id»s: List<String> = ArrayList()
		private lateinit var «id»TextField: EditText
		private var «id»Data = ""
		private lateinit var delete«entityName»Button : Button
		private lateinit var cancel«entityName»Button : Button	
		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
		    return root
		}
		
		override fun onResume() {
			super.onResume()
			model = ModelFacade.getInstance(myContext)
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
	
			«id»TextField = root.findViewById(R.id.«useCaseName»«id»Field)
			delete«entityName»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())«ENDIF»
	
			all«entityName»«id»s = model.all«entityName»«id.toFirstUpper»s()
			val delete«entityName»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
			delete«entityName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			delete«entityName»Spinner.adapter = delete«entityName»Adapter
			delete«entityName»Spinner.onItemSelectedListener = this
	
			delete«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
			delete«entityName»Button.setOnClickListener(this)
			cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«entityName»Button.setOnClickListener(this)
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			if (parent === delete«entityName»Spinner) {
				«id»TextField.setText(all«entityName»«id»s[position])
			}
		}

		override fun onNothingSelected(parent: AdapterView<*>?) {
			//onNothingSelected
		}

		override fun onClick(v: View?) {
		val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
		try {
			imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}

		when (v?.id) {
			R.id.«useCaseName»OK-> {
				deleteOK()
			}
			R.id.«useCaseName»Cancel-> {
				deleteCancel()
			}
		  }
	    }

		private fun deleteOK() {
			«id»Data = «id»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«id.toFirstUpper»(«id»Data)
			if («entityName.toFirstLower»Bean.isDelete«entityName»Error(all«entityName»«id»s)) {
				Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
				Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			} else {
			«entityName.toFirstLower»Bean.delete«entityName»()
			Toast.makeText(myContext, "«entityName.toFirstLower» is deleted!", Toast.LENGTH_LONG).show()
			}
		}

		private fun deleteCancel() {
			«entityName.toFirstLower»Bean.resetData()
			«id»TextField.setText("")
		}
			 
	}
	'''
	else if (usecaseTask.contains('add'))
	'''
	«add (appName, fragmentName, entityName, entityName2, screen, id, id2, useCaseName, classNameCloud)»
	'''
	else if (usecaseTask.contains('remove'))
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.view.LayoutInflater
	import android.view.View
	import android.view.ViewGroup
	import android.view.inputmethod.InputMethodManager
	import android.widget.*
	import androidx.fragment.app.Fragment
	
	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
	    private lateinit var root: View
	    private lateinit var myContext: Context
	    private lateinit var model: ModelFacade
	    
	    private lateinit var «entityName2.toFirstLower»Bean: «entityName2.toFirstUpper»Bean
	
	    private lateinit var «id»Spinner: Spinner
	    private lateinit var «id2»Spinner: Spinner
	
	    private var all«entityName.toFirstUpper»«id»s: List<String> = ArrayList()
	    private var all«entityName2.toFirstUpper»«id2»s: List<String> = ArrayList()
	
	    private lateinit var «id»TextField: EditText
	    private var «id»Data = ""
	    private lateinit var «id2»TextField: EditText
	    private var «id2»Data = ""
	    private lateinit var okButton: Button
	    private lateinit var cancelButton: Button
	
	    companion object {
	        fun newInstance(c: Context):  «fragmentName» {
	            val fragment =  «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
	        root = inflater.inflate(R.layout.«screen», container, false)
	        super.onViewCreated(root, savedInstanceState)
	        return root
	    }
	
	    override fun onResume() {
	        super.onResume()
	        model = ModelFacade.getInstance(myContext)
	        
	 «IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
	 		Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())«ENDIF»
	        
	        all«entityName.toFirstUpper»«id»s = model.all«entityName.toFirstUpper»«id.toFirstUpper»s()
	        «id»TextField =
	            root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
	        «id»Spinner =
	            root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
	        val «id»Adapter: ArrayAdapter<String> =
	            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»s)
	        «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	        «id»Spinner.setAdapter(«id»Adapter)
	        «id»Spinner.setOnItemSelectedListener(this)
	        
	«IF classNameCloud.contains(entityName2)»		Log.i("model",model.list«entityName2»().toString())
			Log.i("model",model.all«entityName2»«id2.toFirstUpper»s().toString())«ENDIF»
			
			all«entityName2.toFirstUpper»«id2»s = model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s()
	        «id2»TextField =
	            root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
	        «id2»Spinner =
	            root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
	        val «id2»Adapter: ArrayAdapter<String> =
	            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»s)
	        «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	        «id2»Spinner.setAdapter(«id2»Adapter)
	        «id2»Spinner.setOnItemSelectedListener(this)
	
	        «entityName2.toFirstLower»Bean = «entityName2.toFirstUpper»Bean(myContext)
	
	        okButton = root.findViewById(R.id.«useCaseName»OK)
	        okButton.setOnClickListener(this)
	        cancelButton = root.findViewById(R.id.«useCaseName»Cancel)
	        cancelButton.setOnClickListener(this)
	    }
	
	    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
	        if (parent === «id»Spinner) {
		            «id»TextField.setText(all«entityName.toFirstUpper»«id»s.get(position))
		        }
		    if (parent ==«id2»Spinner) {
		            «id2»TextField.setText(all«entityName2.toFirstUpper»«id2»s.get(position))
		        }
	    }
	
	    override fun onNothingSelected(parent: AdapterView<*>?) {
	    	//onNothingSelected
	    }
	
	    override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            imm.hideSoftInputFromWindow(v?.windowToken, 0)
	        } catch (e: Exception) {
	        	 e.message
	        }
	
	        when (v?.id) {
	            R.id.«useCaseName»OK -> {
	                «useCaseName»OK()
	            }
	            R.id.«useCaseName»Cancel -> {
	                «useCaseName»Cancel()
	            }
	        }
	    }
	
	    private fun «useCaseName»OK() {
	        «id»Data = «id»TextField.getText().toString() + ""
	        «entityName2.toFirstLower»Bean.set«id.toFirstUpper»(«id»Data)
	        «id2»Data = «id2»TextField.getText().toString() + ""
	        «entityName2.toFirstLower»Bean.set«id2.toFirstUpper»(«id2»Data)
	        if («entityName2.toFirstLower»Bean.is«useCaseName.toFirstUpper»Error()) {
	            Log.w(javaClass.name, «entityName2.toFirstLower»Bean.errors())
	            Toast.makeText(myContext, "Errors: " + «entityName2.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
	        } else {
	            «entityName2.toFirstLower»Bean.«useCaseName»()
	            Toast.makeText(myContext, "removed!", Toast.LENGTH_LONG).show()
	        }
	    }
	
	    private fun «useCaseName»Cancel() {
	        «entityName2.toFirstLower»Bean.resetData()
	        «id»TextField.setText("")
	        «id2»TextField.setText("")
	    }
	}
	'''
	else if (usecaseTask.contains('searchBy'))
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import java.lang.Exception
	import java.util.ArrayList
	import androidx.lifecycle.lifecycleScope
	import android.util.Base64
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory

	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
		private lateinit var «useCaseName»Spinner: Spinner
		private var all«entityName»«searchBy»s: List<String> = ArrayList()
		
		private lateinit var «searchBy»TextField: EditText
		private var «searchBy»Data = ""
		
		private lateinit var «useCaseName»Button : Button
		private lateinit var cancel«useCaseName»Button : Button		
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
			private var «b.substring(0,b.indexOf('.'))»Data = ""
			var d«b.substring(0,b.indexOf('.'))»: Bitmap? = null
	«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
«««		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ENDIF»«ENDIF»«ENDFOR»
			
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
		    return root
		}
		
		override fun onResume() {
			super.onResume()
			model = ModelFacade.getInstance(myContext)
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
	
			«useCaseName»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
			
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())«ENDIF»
	
			all«entityName»«searchBy»s = model.«useCaseName»()
			val «useCaseName»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«searchBy»s)
			«useCaseName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			«useCaseName»Spinner.adapter = «useCaseName»Adapter
			«useCaseName»Spinner.onItemSelectedListener = this
	
			«useCaseName»Button = root.findViewById(R.id.«useCaseName»OK)
			«useCaseName»Button.setOnClickListener(this)
			cancel«useCaseName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«useCaseName»Button.setOnClickListener(this)
			
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
	«ELSE»		«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
	«ENDIF»«ENDIF»«ENDFOR»
			«searchBy»TextField = root.findViewById(R.id.«useCaseName»Field)
	
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			if (parent === «useCaseName»Spinner) {
				«searchBy»TextField.setText(all«entityName»«searchBy»s[position])
			}
		}

		override fun onNothingSelected(parent: AdapterView<*>?) {
			//onNothingSelected
		}

		override fun onClick(v: View?) {
		val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
		try {
			imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}

		when (v?.id) {
			R.id.«useCaseName»OK-> {
				«useCaseName»OK()
			}
			R.id.«useCaseName»Cancel-> {
				«useCaseName»Cancel()
			}
		  }
	    }

		private fun «useCaseName»OK() {
			«searchBy»Data = «searchBy»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«searchBy.toFirstUpper»(«searchBy»Data)
			
			if («entityName.toFirstLower»Bean.isSearch«entityName»Error(all«entityName»«searchBy»s)) {
				Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
				Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			} else {
					val selectedItem = model.«useCaseName»(«searchBy»Data«FOR b: usecaseParameterList»«IF b.substring(0,b.indexOf('.')) ==  searchBy &&  b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Int'».toInt()«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Double'».toDouble()«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Float'».toFloat()«ENDIF»«ENDIF»«ENDFOR»)
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»      d«b.substring(0, b.indexOf('.'))» = try {
					// convert base64 to bitmap android
					val decodedString: ByteArray = Base64.decode(selectedItem[0].«b.substring(0, b.indexOf('.'))», Base64.DEFAULT)
					val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
						decodedByte
					}
					catch (e: Exception) {
						   e.message
						   null
					}
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
						«b.substring(0, b.indexOf('.'))»ImageView.setImageBitmap(d«b.substring(0, b.indexOf('.'))»)
					}
	«ELSE»				«b.substring(0, b.indexOf('.'))»TextView.text = selectedItem[0].«b.substring(0, b.indexOf('.'))».toString()
	«ENDIF»«ENDIF»«ENDFOR»
					Toast.makeText(myContext, "search «entityName» done!", Toast.LENGTH_LONG).show()
					
			}
		}

		private fun «useCaseName»Cancel() {
			«entityName.toFirstLower»Bean.resetData()
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
	«ELSE»		«b.substring(0,b.indexOf('.'))»TextView.text = ""
	«ENDIF»«ENDIF»«ENDFOR»
	    }	 
	}
	'''
	else if (usecaseTask.contains('classify') )
	'''«FOR item: usecase.usecaseBodyElement»
	«IF item instanceof MachineLearning»
	«IF item.type.toString == 'image'»
	package com.example.«appName»

	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import androidx.lifecycle.lifecycleScope
	import androidx.fragment.app.Fragment
	import java.util.*
	
	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		lateinit  var «useCaseName.toFirstLower»Bean : «useCaseName.toFirstUpper»Bean		
		private lateinit var «useCaseName.toFirstLower»Spinner: Spinner
		private var all«entityName»«id»s: List<String> = ArrayList()

		private lateinit var «id»TextField: EditText
		var «id»Data = ""
		private lateinit var outputTextView: TextView
	
		//Button declaration
		lateinit var buttonTest: Button
		lateinit var buttonCancel: Button
	
		companion object {
			fun newInstance(c: Context): «fragmentName» {
				val fragment = «fragmentName»()
				val args = Bundle()
				fragment.arguments = args
				fragment.myContext = c
				return fragment
			}
		}
	
		override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
			root = inflater.inflate(R.layout.«screen», container, false)
			super.onViewCreated(root, savedInstanceState)
			model = ModelFacade.getInstance(myContext)
	
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean (myContext)
			«useCaseName.toFirstLower»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
	
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())«ENDIF»
	
			all«entityName»«id»s = model.all«entityName»«id.toFirstUpper»s()
			val «useCaseName.toFirstLower»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
			«useCaseName.toFirstLower»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			«useCaseName.toFirstLower»Spinner.adapter = «useCaseName.toFirstLower»Adapter
			«useCaseName.toFirstLower»Spinner.onItemSelectedListener = this
		
			//UI components declaration
			«id»TextField = root.findViewById(R.id.«useCaseName»«id»Field)
			outputTextView = root.findViewById(R.id.textView)
	
			buttonTest = root.findViewById(R.id.«useCaseName»OK)
			buttonTest.setOnClickListener(this)
			
			buttonCancel = root.findViewById(R.id.«useCaseName»Cancel)
			buttonTest.setOnClickListener(this)

			return root
	
		}
	
		override fun onClick(v: View?) {
	
			when (v?.id) {
				R.id.«useCaseName»OK-> {
					«useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					«useCaseName»Cancel()
				}
			}
		}
	
		fun «useCaseName.toFirstLower»OK () {
	
				«id»Data = «id»TextField.text.toString()
				«useCaseName.toFirstLower»Bean.set«entityName»(«id»Data)
	
				if («useCaseName.toFirstLower»Bean.is«useCaseName.toFirstUpper»Error()) {
					Log.w(javaClass.name, «useCaseName.toFirstLower»Bean.errors())
					Toast.makeText(requireContext(), "Errors: " + «useCaseName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					outputTextView.setText(«useCaseName.toFirstLower»Bean.«useCaseName.toFirstLower»()) }
				}
		}

		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    outputTextView.text = ""
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		 	if (parent ===«useCaseName»Spinner) {
		 	    «id»TextField.setText(all«entityName»«id»s[position])
		 	}
	 	}
	 	
	 	override fun onNothingSelected(parent: AdapterView<*>) {
	 		//onNothingSelected
	 	}

	}
	«ELSEIF item.type.toString == 'audio'»
	«getAudio(appName, fragmentName, useCaseName, usecase)»
	«ELSEIF item.type.toString == 'numData'»
	package com.example.«appName»
		
	import android.os.Bundle
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.content.Context
	import android.util.Log
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import com.example.«appName».* 
	import java.lang.Exception

	class «fragmentName» : Fragment(), View.OnClickListener «IF !spinnerUsecaseList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
				
		private lateinit var «useCaseName»Bean: «useCaseName.toFirstUpper»Bean
		
		private lateinit var «useCaseName»: Button
		private lateinit var cancel«useCaseName.toFirstUpper»: Button
		private lateinit var «useCaseName.toFirstLower»Result: TextView

	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	private lateinit var «element.extendby.name.toFirstLower»Bean: «element.extendby.name.toFirstUpper»Bean
		private lateinit var «element.extendby.name.toFirstLower»: Button
		private lateinit var cancel«element.extendby.name.toFirstUpper»: Button
		private lateinit var «element.extendby.name.toFirstLower»Result: TextView
		
	«ENDIF»«ENDFOR»
	«FOR e: uiParameterList»	«e»
	«ENDFOR»
			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	        
	«FOR element: uiElementsList2»		«element»
	«ENDFOR»
	
			«useCaseName.toFirstLower»Result = root.findViewById(R.id.«useCaseName»Result)
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean(myContext)

	        «useCaseName» = root.findViewById(R.id.«useCaseName»OK)
	        «useCaseName».setOnClickListener(this)
		
	        cancel«useCaseName.toFirstUpper» = root.findViewById(R.id.«useCaseName»Cancel)
	        cancel«useCaseName.toFirstUpper».setOnClickListener(this)
	        
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	    «element.extendby.name.toFirstLower»Result = root.findViewById(R.id.«element.extendby.name»Result)
			
			«element.extendby.name.toFirstLower»Bean = «element.extendby.name.toFirstUpper»Bean(myContext)
	
		    «element.extendby.name.toFirstLower» = root.findViewById(R.id.«element.extendby.name»OK)
		    «element.extendby.name.toFirstLower».setOnClickListener(this)
			
		    cancel«element.extendby.name.toFirstUpper» = root.findViewById(R.id.«element.extendby.name»Cancel)
		    cancel«element.extendby.name.toFirstUpper».setOnClickListener(this)
		        
	«ENDIF»
	«ENDFOR»
				
		    return root
		}
	
		override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            if (v != null) {
	                imm.hideSoftInputFromWindow(v?.windowToken, 0)
	            }
	        } catch (e: Exception) {
	        	 e.message
	        }
	
			when (v?.id) {
				
				R.id.«useCaseName»OK-> {
					 «useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					 «useCaseName»Cancel()
				}
				
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»			R.id.«element.extendby.name»OK-> {
					 «element.extendby.name»OK()
				}
				R.id.«element.extendby.name»Cancel-> {
					 «element.extendby.name»Cancel()
				}
	«ENDIF»
	«ENDFOR»
			}
			
		}
		
		private fun «useCaseName»OK () {
			«FOR element: uiList»«IF element.contains(useCaseName)»		«element»
			«ENDIF»«ENDFOR»

		    if («useCaseName»Bean.is«useCaseName.toFirstUpper»Error()) {
		       Log.w(javaClass.name, «useCaseName»Bean.errors())
		       Toast.makeText(myContext, "Errors: " + «useCaseName»Bean.errors(), Toast.LENGTH_LONG).show()
		    } else {
		       «useCaseName»Result.text = «useCaseName»Bean.«useCaseName»().toString()
		       Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
		    }
		}
		
		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    «useCaseName»Result.text = ""
	«FOR element: uiDeleteList»		«element»
	«ENDFOR»
	
		}
		
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	  private fun «element.extendby.name»OK () {
			«FOR e: uiList»«IF e.contains(element.extendby.name)»		«e»
			«ENDIF»«ENDFOR»
			
			if («element.extendby.name»Bean.is«element.extendby.name.toFirstUpper»Error()) {
			    Log.w(javaClass.name, «element.extendby.name»Bean.errors())
			    Toast.makeText(myContext, "Errors: " + «element.extendby.name»Bean.errors(), Toast.LENGTH_LONG).show()
			 } else {
			    «element.extendby.name»Result.text = «element.extendby.name»Bean.«element.extendby.name»()
			    Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
			 }
		 }
		 
		 	private fun «element.extendby.name»Cancel () {
		 		    «element.extendby.name»Bean.resetData()
		 		    «element.extendby.name»Result.text = ""
	«FOR e: uiDeleteList»	 		    «e»
		 	«ENDFOR»
		 		}
	«ENDIF»
	«ENDFOR»
	
	«IF !spinnerUsecaseList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		 	«FOR s: spinnerUsecaseList»
		 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
		 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
		 	        }
			«ENDFOR»
		 	    }
		 	
		 	    override fun onNothingSelected(parent: AdapterView<*>) {
		 	    	//onNothingSelected
		 	    }
		«ENDIF»
	
	}
		«ELSEIF item.type.toString == 'sensorData'»
		package com.example.«appName»
		
		import android.content.Context
		import android.os.*
		import android.widget.*
		import android.view.View
		import android.view.ViewGroup
		import android.view.LayoutInflater
		import androidx.fragment.app.Fragment
		import androidx.lifecycle.MutableLiveData
		import androidx.lifecycle.Observer
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.MainScope
		import kotlinx.coroutines.delay
		import kotlinx.coroutines.launch
		«IF sensorList.contains('STEP_COUNTER')»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import androidx.core.content.PermissionChecker
		import androidx.core.content.ContextCompat
		«ENDIF»
		
		class «fragmentName» : Fragment(), View.OnClickListener {
			lateinit var root: View
			lateinit var myContext: Context
			private lateinit var model: ModelFacade
		
		«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
		«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
			val permissionGranted = PackageManager.PERMISSION_GRANTED
			val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
		«ENDIF»
		«ENDFOR»
			lateinit var resultTextView: TextView
		
			private lateinit var buttonStart : Button
			private lateinit var buttonStop : Button
			private var start = true
		
			companion object {
				fun newInstance(c: Context): «fragmentName»  {
					val fragment = «fragmentName» ()
					val args = Bundle()
					fragment.arguments = args
					fragment.myContext = c
					return fragment
				}
			}
		
			override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
				root = inflater.inflate(R.layout.«screen» , container, false)
				super.onViewCreated(root, savedInstanceState)
		
				model = ModelFacade.getInstance(myContext)
				model.setHandler()
		
				//UI components declaration
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue  = root.findViewById(R.id.«sensor.toLowerCase»SensorValue)
		«ENDFOR»
		
				buttonStart = root.findViewById(R.id.buttonStart)
				buttonStart.setOnClickListener(this)
		
				buttonStop = root.findViewById(R.id.buttonStop)
				buttonStop.setOnClickListener(this)
		
				resultTextView = root.findViewById(R.id.result)
		
		«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
		«ENDIF»
				return root
			}
		
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
		«ENDIF»
			
			override fun onClick(v: View?) {
		
				when (v?.id) {
					R.id.buttonStart-> {
		«IF sensorList.contains('STEP_COUNTER')»				requestactivityPermission()«ENDIF»
						start()
					}
					R.id.buttonStop-> {
						stop()
					}
				}
			}
		
			private fun start () {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
				model.startSensors()
				start = true
		
				viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					while (start) {
					delay(100)
				«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
				«ENDFOR»
				resultTextView.text = model.res
					}
			    }
			}
		
			private fun stop () {
				start = false
				model.stopSensors()
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
		«ENDFOR»
			}
		}
		«ENDIF»
		«ENDIF»
		«ENDFOR»
	'''
	else if (usecaseTask.contains('light') ||  usecaseTask.contains('temperature') ||  usecaseTask.contains('accelerometer') ||  usecaseTask.contains('gravity') ||  usecaseTask.contains('gyroscope') ||  usecaseTask.contains('step_counter'))
	'''
			package com.example.«appName»
			
			import android.content.Context
			import android.os.*
			import android.widget.*
			import android.view.View
			import android.view.ViewGroup
			import android.view.LayoutInflater
			import androidx.fragment.app.Fragment
			import androidx.lifecycle.MutableLiveData
			import androidx.lifecycle.Observer
			import androidx.lifecycle.lifecycleScope
			import kotlinx.coroutines.MainScope
			import kotlinx.coroutines.delay
			import kotlinx.coroutines.launch
			«IF sensorList.contains('STEP_COUNTER')»
			import android.Manifest
			import android.app.Activity
			import android.content.Intent
			import android.content.pm.PackageManager
			import androidx.core.content.PermissionChecker
			import androidx.core.content.ContextCompat
			«ENDIF»
			
			class «fragmentName» : Fragment(), View.OnClickListener {
				lateinit var root: View
				lateinit var myContext: Context
				private lateinit var model: ModelFacade
			
			«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
			«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
				val permissionGranted = PackageManager.PERMISSION_GRANTED
				val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
			«ENDIF»
			«ENDFOR»
			
				private lateinit var buttonStart : Button
				private lateinit var buttonStop : Button
				private var start = true
			
				companion object {
					fun newInstance(c: Context): «fragmentName»  {
						val fragment = «fragmentName» ()
						val args = Bundle()
						fragment.arguments = args
						fragment.myContext = c
						return fragment
					}
				}
			
				override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
					root = inflater.inflate(R.layout.«screen» , container, false)
					super.onViewCreated(root, savedInstanceState)
			
					model = ModelFacade.getInstance(myContext)
					model.setHandler()
			
					//UI components declaration
			«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue  = root.findViewById(R.id.«sensor.toLowerCase»SensorValue)
			«ENDFOR»
			
					buttonStart = root.findViewById(R.id.buttonStart)
					buttonStart.setOnClickListener(this)
			
					buttonStop = root.findViewById(R.id.buttonStop)
					buttonStop.setOnClickListener(this)
						
			«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
						}
			«ENDIF»
					return root
				}
			
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
			«ENDIF»
				override fun onClick(v: View?) {
			
					when (v?.id) {
						R.id.buttonStart-> {
		«IF sensorList.contains('STEP_COUNTER')»				requestactivityPermission()«ENDIF»
							start()
						}
						R.id.buttonStop-> {
							stop()
						}
					}
				}
			
				private fun start () {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
					model.startSensors()
					start = true
			
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
						while (start) {
						delay(100)
					«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
					«ENDFOR»
						}
				    }
				}
			
				private fun stop () {
					start = false
					model.stopSensors()
			«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
			«ENDFOR»
				}
			}
	'''
	else if (usecaseTask.contains('circleProgressBar')) 
	'''	
	package com.example.«appName»
		
	import android.os.Bundle
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.content.Context
	import android.util.Log
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import com.example.«appName».* 
	import java.lang.Exception

	class «fragmentName» : Fragment(), View.OnClickListener «IF !spinnerUsecaseList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
				
		private lateinit var «useCaseName»Bean: «useCaseName.toFirstUpper»Bean
		private lateinit var «useCaseName»: Button
		private lateinit var cancel«useCaseName.toFirstUpper»: Button
		private lateinit var «useCaseName.toFirstLower»Result: TextView
		
	    private lateinit var progressBar: ProgressBar
	    private lateinit var percentProgressBar: TextView

	«FOR e: uiParameterList»	«e»
	«ENDFOR»
			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	        
	«FOR element: uiElementsList2»		«element»
	«ENDFOR»
	
			«useCaseName.toFirstLower»Result = root.findViewById(R.id.«useCaseName»Result)
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean(myContext)

	        «useCaseName» = root.findViewById(R.id.«useCaseName»OK)
	        «useCaseName».setOnClickListener(this)
		
	        cancel«useCaseName.toFirstUpper» = root.findViewById(R.id.«useCaseName»Cancel)
	        cancel«useCaseName.toFirstUpper».setOnClickListener(this)
	        
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	    «element.extendby.name»Result = root.findViewById(R.id.«element.extendby.name»Result)
			
			«element.extendby.name.toFirstLower»Bean = «element.extendby.name.toFirstUpper»Bean(myContext)
	
		    «element.extendby.name.toFirstLower» = root.findViewById(R.id.«element.extendby.name»OK)
		    «element.extendby.name.toFirstLower».setOnClickListener(this)
			
		    cancel«element.extendby.name.toFirstUpper» = root.findViewById(R.id.«element.extendby.name»Cancel)
		    cancel«element.extendby.name.toFirstUpper».setOnClickListener(this)
		        
	«ENDIF»
	«ENDFOR»
			progressBar = root.findViewById(R.id.progressBar)
		    percentProgressBar = root.findViewById(R.id.percentProgressBar)
				
		    return root
		}
	
		override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            if (v != null) {
	                imm.hideSoftInputFromWindow(v?.windowToken, 0)
	            }
	        } catch (e: Exception) { 
	        	 e.message
	        }
	
			when (v?.id) {
				
				R.id.«useCaseName»OK-> {
					 «useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					 «useCaseName»Cancel()
				}
				
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»			R.id.«element.extendby.name»OK-> {
					 «element.extendby.name»OK()
				}
				R.id.«element.extendby.name»Cancel-> {
					 «element.extendby.name»Cancel()
				}
	«ENDIF»
	«ENDFOR»
			}
			
		}
		
		private fun «useCaseName»OK () {
	«FOR element: usecase.params»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»
	«ENDFOR»
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»«ENDIF»
	«ENDFOR»

	«FOR element: uiList»«IF element.contains(useCaseName)»		«element»
	«ENDIF»«ENDFOR»
		    if («useCaseName»Bean.is«useCaseName.toFirstUpper»Error()) {
		       Log.w(javaClass.name, «useCaseName»Bean.errors())
		       Toast.makeText(myContext, "Errors: " + «useCaseName»Bean.errors(), Toast.LENGTH_LONG).show()
		    } else {
		       «useCaseName»Result.text = «useCaseName»Bean.«useCaseName»().toString()
		       progressBar(«useCaseName»Bean.«useCaseName»())
		       Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
		    }
		}
		
		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    «useCaseName»Result.text = ""
	«FOR element: uiDeleteList»		«element»
	«ENDFOR»	
		}
	    
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	  private fun «element.extendby.name»OK () {
			«FOR e: uiList»«IF e.contains(element.extendby.name)»		«e»
			«ENDIF»«ENDFOR»
			
			if («element.extendby.name»Bean.is«element.extendby.name.toFirstUpper»Error()) {
			    Log.w(javaClass.name, «element.extendby.name»Bean.errors())
			    Toast.makeText(myContext, "Errors: " + «element.extendby.name»Bean.errors(), Toast.LENGTH_LONG).show()
			 } else {
			    «element.extendby.name»Result.text = «element.extendby.name»Bean.«element.extendby.name»()
			    Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
			 }
		 }
		 
		 private fun «element.extendby.name»Cancel () {
		 		    «element.extendby.name»Bean.resetData()
		 		    «element.extendby.name»Result.text = ""
	«FOR e: uiDeleteList»	 		    «e»
	«ENDFOR»
		 }
	«ENDIF»
	«ENDFOR»
	
	«IF !spinnerUsecaseList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		 	«FOR s: spinnerUsecaseList»
		 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
		 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
		 	        }
			«ENDFOR»
		 	}
		 	
		override fun onNothingSelected(parent: AdapterView<*>) {
			//onNothingSelected
		}

	«ENDIF»
		
	    private fun progressBar(result: «usecase.type.get») {
	        progressBar.progress = result.toInt()
	        percentProgressBar.text = String.format("%.2f", result) + "%"
	    }
	    
	}
	'''
	else 
	'''	
	package com.example.«appName»
		
	import android.os.Bundle
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.content.Context
	import android.util.Log
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import com.example.«appName».* 
	import java.lang.Exception

	class «fragmentName» : Fragment(), View.OnClickListener «IF !spinnerUsecaseList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
				
		private lateinit var «useCaseName»Bean: «useCaseName.toFirstUpper»Bean
		private lateinit var «useCaseName»: Button
		private lateinit var cancel«useCaseName.toFirstUpper»: Button
		private lateinit var «useCaseName.toFirstLower»Result: TextView

	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	private lateinit var «element.extendby.name.toFirstLower»Bean: «element.extendby.name.toFirstUpper»Bean
		private lateinit var «element.extendby.name.toFirstLower»: Button
		private lateinit var cancel«element.extendby.name.toFirstUpper»: Button
		private lateinit var «element.extendby.name.toFirstLower»Result: TextView
		
	«ENDIF»«ENDFOR»
	«FOR e: uiParameterList»	«e»
	«ENDFOR»
			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	        
	«FOR element: uiElementsList2»		«element»
	«ENDFOR»
	
			«useCaseName.toFirstLower»Result = root.findViewById(R.id.«useCaseName»Result)
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean(myContext)

	        «useCaseName» = root.findViewById(R.id.«useCaseName»OK)
	        «useCaseName».setOnClickListener(this)
		
	        cancel«useCaseName.toFirstUpper» = root.findViewById(R.id.«useCaseName»Cancel)
	        cancel«useCaseName.toFirstUpper».setOnClickListener(this)
	        
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	    «element.extendby.name»Result = root.findViewById(R.id.«element.extendby.name»Result)
			
			«element.extendby.name.toFirstLower»Bean = «element.extendby.name.toFirstUpper»Bean(myContext)
	
		    «element.extendby.name.toFirstLower» = root.findViewById(R.id.«element.extendby.name»OK)
		    «element.extendby.name.toFirstLower».setOnClickListener(this)
			
		    cancel«element.extendby.name.toFirstUpper» = root.findViewById(R.id.«element.extendby.name»Cancel)
		    cancel«element.extendby.name.toFirstUpper».setOnClickListener(this)
		        
	«ENDIF»
	«ENDFOR»
				
		    return root
		}
	
		override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            if (v != null) {
	                imm.hideSoftInputFromWindow(v?.windowToken, 0)
	            }
	        } catch (e: Exception) { 
	        	 e.message
	        }
	
			when (v?.id) {
				
				R.id.«useCaseName»OK-> {
					 «useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					 «useCaseName»Cancel()
				}
				
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»			R.id.«element.extendby.name»OK-> {
					 «element.extendby.name»OK()
				}
				R.id.«element.extendby.name»Cancel-> {
					 «element.extendby.name»Cancel()
				}
	«ENDIF»
	«ENDFOR»
			}
			
		}
		
		private fun «useCaseName»OK () {
	«FOR element: usecase.params»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»
	«ENDFOR»
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»«ENDIF»
	«ENDFOR»

			«FOR element: uiList»«IF element.contains(useCaseName)»		«element»
			«ENDIF»«ENDFOR»

		    if («useCaseName»Bean.is«useCaseName.toFirstUpper»Error()) {
		       Log.w(javaClass.name, «useCaseName»Bean.errors())
		       Toast.makeText(myContext, "Errors: " + «useCaseName»Bean.errors(), Toast.LENGTH_LONG).show()
		    } else {
		       «useCaseName»Result.text = «useCaseName»Bean.«useCaseName»().toString()
		       Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
		    }
		}
		
		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    «useCaseName»Result.text = ""
	«FOR element: uiDeleteList»		«element»
	«ENDFOR»
	
		}
		
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	  private fun «element.extendby.name»OK () {
«««	«FOR par : element.extendby.params»«IF par.type.ref instanceof Class »		«element.extendby.name»Bean.set« par.type.ref.get»(«element.extendby.name»Data)
«««			«ENDIF»«ENDFOR»
			«FOR e: uiList»«IF e.contains(element.extendby.name)»		«e»
			«ENDIF»«ENDFOR»
			
			if («element.extendby.name»Bean.is«element.extendby.name.toFirstUpper»Error()) {
			    Log.w(javaClass.name, «element.extendby.name»Bean.errors())
			    Toast.makeText(myContext, "Errors: " + «element.extendby.name»Bean.errors(), Toast.LENGTH_LONG).show()
			 } else {
			    «element.extendby.name»Result.text = «element.extendby.name»Bean.«element.extendby.name»()
			    Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
			 }
		 }
		 
		 	private fun «element.extendby.name»Cancel () {
		 		    «element.extendby.name»Bean.resetData()
		 		    «element.extendby.name»Result.text = ""
	«FOR e: uiDeleteList»	 		    «e»
		 	«ENDFOR»
		 		}
	«ENDIF»
	«ENDFOR»
	
	«IF !spinnerUsecaseList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		 	«FOR s: spinnerUsecaseList»
		 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
		 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
		 	        }
			«ENDFOR»
		 	    }
		 	
		 	    override fun onNothingSelected(parent: AdapterView<*>) {
		 	    	//onNothingSelected
		 	    }
		«ENDIF»
	
	}
	'''
	} 
	
/**
 *   
 * Fragment Usecase (Entity) Room
 * 
 */	
						
	def generateUseCaseRoomFragmentClassKotlin(Usecase usecase, String fragmentName, String screen, List<String> usecaseParameterList, String appName, List<String> uiParameterList, List<String> uiElementsList2, List<String> uiDeleteList, List<String> uiList, List<String> idList, List<String> spinnerUsecaseList,  List<String>  suspendList, String task, List<String> classNameCloud, List<String>  derivedList, List<String> sensorList, String classPreference) {
	written3 = false
	written4 = false
	written5 = false
	typed = false
	typed2 = false
	typed3 = false
	x = 0
	var useCaseName = usecase.fullyQualifiedName.lastSegment.toFirstLower
	var entityName = ""
	var id = ""
	entityName = getEntity(usecase)
	id = getID(entityName, idList)
	var entityName2 = ""
	var id2 = ""
	if (useCaseName.toLowerCase.contains('remove') || useCaseName.toLowerCase.contains('add')) {
	for (element : usecase.usecaseBodyElement)
		if (element instanceof Stereotype) 
			if (element.str == 'feature'){
			entityName = element.ref1.fullyQualifiedName.lastSegment
			id = getID(entityName, idList)
			entityName2 = element.ref2.fullyQualifiedName.lastSegment
			id2 = getID(entityName2, idList)
			}
	}
	var usecaseTask = getTask(usecase)
	var searchBy = getSearchName(usecase)
	
	if(!contansOnListFragmentInteractionListener.contains(fragmentName+"."+entityName+"&"+appName) && fragmentName.contains('List'))
	contansOnListFragmentInteractionListener.add(fragmentName+"."+entityName+"&"+appName)

	if (usecaseTask.contains('createProfile') || task == 'createProfile')
	'''«createProfile (appName, usecaseParameterList, useCaseName, fragmentName, entityName, derivedList, screen)»'''
	else if (usecaseTask.contains('create') || task == 'create')
	'''
	package com.example.«appName»
		
	import android.content.Context
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»
	import android.Manifest
	import android.app.Activity
	import android.content.Intent
	import android.content.pm.PackageManager
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.graphics.ImageDecoder
	import android.graphics.Matrix
	import android.graphics.drawable.BitmapDrawable
	import android.icu.text.SimpleDateFormat
	import android.media.ExifInterface
	import android.net.Uri
	import android.os.Build
	import android.util.Base64
	import java.io.ByteArrayOutputStream
	import android.os.Environment
	import android.provider.MediaStore
	import java.io.File
	import java.io.IOException
	import androidx.core.content.ContextCompat
	import androidx.core.content.FileProvider
	import java.util.*
	«ENDIF»«ENDIF»«ENDFOR»
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.lifecycle.lifecycleScope
	import androidx.fragment.app.Fragment
	import java.lang.Exception
	import java.util.*

	class «fragmentName» : Fragment(), View.OnClickListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
			private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextField: EditText
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ENDIF»«ENDIF»«ENDFOR»
	
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	val logTag = "MLImageHelper"
	val captureImageActivityRequestCode = 1034
	val pickImageActivityRequestCode = 1064
	val requestReadExternalStorage = 2031
	lateinit var photoFile: File

	lateinit var buttonPick: Button
	lateinit var buttonCapture: Button
	
	«ENDIF»«ENDIF»«ENDFOR»
	    private lateinit var create«entityName»Button: Button
		private lateinit var cancel«entityName»Button: Button

			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	
			«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
			«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0,b.indexOf('.'))»TextView= root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
			«ELSE»
			«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
			«ENDIF»«ENDIF»«ENDFOR»
			
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
	
			create«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
			create«entityName»Button.setOnClickListener(this)
	
			cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«entityName»Button.setOnClickListener(this)
			
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
			buttonPick.setOnClickListener(this)
	
			buttonCapture = root.findViewById(R.id.buttonTakePhoto)
			buttonCapture.setOnClickListener(this)		
			
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
					myContext,
					Manifest.permission.READ_EXTERNAL_STORAGE
				) != PackageManager.PERMISSION_GRANTED
			) {
				requestPermissions(
					arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
					requestReadExternalStorage
				)
		}
		
	«ENDIF»«ENDIF»«ENDFOR»	
		    return root
		}
	
		override fun onClick(v: View?) {
			val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			try {
				imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}
			when (v?.id) {
				R.id.«useCaseName»OK-> {
					createOK()
				}
				R.id.«useCaseName»Cancel-> {
					createCancel()
				}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		R.id.buttonPickPhoto-> {
					onPickImage()
				}
				R.id.buttonTakePhoto-> {
					onTakeImage()
				}
	«ENDIF»«ENDIF»«ENDFOR»
			}
		}
	
		private fun createOK () {
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	if («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() != null) {
					//Convert image to bitmap
					val bitmap = («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() as BitmapDrawable).getBitmap()
					val stream = ByteArrayOutputStream()
					bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
					val image = stream.toByteArray()
		
					// Android Bitmap to Base64 String
					val encoded = Base64.encodeToString(image, Base64.DEFAULT)
	
	«ENDIF»«ENDIF»«ENDFOR»
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0, b.indexOf('.'))»Data = encoded
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextView.text.toString()
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSE»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ENDIF»«ENDIF»«ENDFOR»

				if («entityName.toFirstLower»Bean.isCreate«entityName»Error()) {
					Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
					Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
					viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	
						«entityName.toFirstLower»Bean.create«entityName»()
						Toast.makeText(myContext, "«entityName» created!", Toast.LENGTH_LONG).show()
						
					}
				}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		} else {
				Toast.makeText(myContext, "Please select or take an image!", Toast.LENGTH_SHORT).show()
			}
	«ENDIF»«ENDIF»«ENDFOR»
		}
	
		private fun createCancel () {
			«entityName.toFirstLower»Bean.resetData()
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»TextView.text = "" 
	«ELSE»		«b.substring(0, b.indexOf('.'))»TextField.setText("")
	«ENDIF»«ENDIF»«ENDFOR»
		}
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		fun onTakeImage() {
			val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
			photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
	
			val fileProvider = FileProvider.getUriForFile(
				myContext, "com.example.«appName»",
				photoFile)
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
	
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				activity?.startActivityForResult(intent, captureImageActivityRequestCode)
			}
		}
	
		fun getPhotoFileUri(fileName: String): File {
			val mediaStorageDir: File =
				File(myContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
	
			if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
				Log.d(logTag, "failed to create directory")
			}
	
			return File(mediaStorageDir.path + File.separator + fileName)
		}
	
		private fun getCapturedImage(): Bitmap {
			val targetW = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».width
			val targetH = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».height
	
			var bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = true
	
			BitmapFactory.decodeFile(photoFile.absolutePath)
			val photoW = bmOptions.outWidth
			val photoH = bmOptions.outHeight
			val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
	
			bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = false
			bmOptions.inSampleSize = scaleFactor
			bmOptions.inMutable = true
			return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
		}
	
		private fun rotateIfRequired(bitmap: Bitmap) {
			try {
				val exifInterface = ExifInterface(
					photoFile.absolutePath
				)
				val orientation = exifInterface.getAttributeInt(
					ExifInterface.TAG_ORIENTATION,
					ExifInterface.ORIENTATION_UNDEFINED
				)
				if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
					rotateImage(bitmap, 90f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
					rotateImage(bitmap, 180f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
					rotateImage(bitmap, 270f)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
		}
	
		private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
			val matrix = Matrix()
			matrix.postRotate(angle)
			return Bitmap.createBitmap(
				source, 0, 0, source.width, source.height,
				matrix, true
			)
		}
	
		fun onPickImage() {
			val intent = Intent(Intent.ACTION_GET_CONTENT)
			intent.type = "image/*"
	
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				startActivityForResult(intent, pickImageActivityRequestCode)
			}
		}
	
		protected fun loadFromUri(photoUri: Uri?): Bitmap? {
			var image: Bitmap? = null
			try {
				image = if (Build.VERSION.SDK_INT > 27) {
					val source = ImageDecoder.createSource(
						myContext.getContentResolver(),
						photoUri!!
					)
					ImageDecoder.decodeBitmap(source)
				} else {
					MediaStore.Images.Media.getBitmap(myContext.getContentResolver(), photoUri)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
			return image
		}
	
		override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
			super.onActivityResult(requestCode, resultCode, data)
			if (requestCode == captureImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val bitmap = getCapturedImage()
					rotateIfRequired(bitmap)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(bitmap)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
				}
			} else if (requestCode == pickImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val takenImage = loadFromUri(data?.data)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(takenImage)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
				}
			}
		}
	«ENDIF»«ENDIF»«ENDFOR»

			
	}
	'''
	else if (usecaseTask.contains('list') || task == 'list')
	'''
	package com.example.«appName»
		
	import android.content.Context
	import android.os.Bundle
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import androidx.fragment.app.Fragment
	import androidx.recyclerview.widget.GridLayoutManager
	import androidx.recyclerview.widget.LinearLayoutManager
	import androidx.recyclerview.widget.RecyclerView
	import java.lang.RuntimeException

	class «fragmentName» : Fragment() { 
		private var mColumnCount = 1
		private var mListener: OnList«entityName»FragmentInteractionListener? = null
	
		private var root: View? = null
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
			  		
	    companion object {
	    	const val ArgColumnCount = "column-count"
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
				args.putInt(ArgColumnCount, 1)
				fragment.arguments = args
				fragment.myContext = c
				return fragment
			}
		}
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	        if (arguments != null) {
	        	mColumnCount = requireArguments().getInt(ArgColumnCount)
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			val view = inflater.inflate(R.layout.«screen», container, false)
			model = ModelFacade.getInstance(myContext)
	
			if (view is RecyclerView) {
				val context = view.getContext()
				if (mColumnCount <= 1) {
					view.layoutManager = LinearLayoutManager(context)
				} else {
					view.layoutManager = GridLayoutManager(context, mColumnCount)
				}
			}
			root = view
	
			return root as View
		}
	
		override fun onAttach(context: Context) {
			super.onAttach(context)
			if (context is OnList«entityName»FragmentInteractionListener) {
				mListener = context
			} else {
				throw RuntimeException("$context must implement OnList«entityName»FragmentInteractionListener")
			}
		}
	
		override fun onResume() {
			super.onResume()
	«IF classNameCloud.contains(entityName)»			(root as RecyclerView).adapter = «entityName»RecyclerViewAdapter(model.list«entityName»(), mListener!!)
	«ELSE»		model.all«entityName»s.observe( this) { «entityName.toFirstLower» ->
			            «entityName.toFirstLower».let {
							(root as RecyclerView).adapter = «entityName»RecyclerViewAdapter(«entityName.toFirstLower», mListener!!)
					 }
		        }«ENDIF»
		}
	
		override fun onDetach() {
			super.onDetach()
			mListener = null
		}
	
		interface OnList«entityName»FragmentInteractionListener {
			fun onList«entityName»FragmentInteraction(item: «entityName»«IF classNameCloud.contains(entityName)»VO«ELSE»Entity«ENDIF»)
		}
	}
	'''
	else if (usecaseTask.contains('delete') || task == 'delete')
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import androidx.lifecycle.lifecycleScope
	import java.lang.Exception
	import java.util.ArrayList

	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
		private lateinit var delete«entityName»Spinner: Spinner
		private var all«entityName»«id»s: List<String> = ArrayList()
		private lateinit var «id»TextField: EditText
		private var «id»Data = ""
		private lateinit var delete«entityName»Button : Button
		private lateinit var cancel«entityName»Button : Button	
		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
		    return root
		}
		
		override fun onResume() {
			super.onResume()
			model = ModelFacade.getInstance(myContext)
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
			«id»TextField = root.findViewById(R.id.«useCaseName»«id»Field)	    
			delete«entityName»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
	
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())
	
			all«entityName»«id»s = model.all«entityName»«id.toFirstUpper»s()
			val delete«entityName»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
			delete«entityName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			delete«entityName»Spinner.adapter = delete«entityName»Adapter
			delete«entityName»Spinner.onItemSelectedListener = this
	«ELSE»		model.all«entityName»«id.toFirstUpper»s.observe( viewLifecycleOwner, androidx.lifecycle.Observer { «entityName.toFirstLower»Id ->
						«entityName.toFirstLower»Id.let {
							all«entityName»«id»s = «entityName.toFirstLower»Id
							val delete«entityName»Adapter =
							ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
							delete«entityName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
							delete«entityName»Spinner.adapter = delete«entityName»Adapter
							delete«entityName»Spinner.onItemSelectedListener = this
						}
					})
					
	«ENDIF»	
	
			delete«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
			delete«entityName»Button.setOnClickListener(this)
			cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«entityName»Button.setOnClickListener(this)
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			if (parent === delete«entityName»Spinner) {
				«id»TextField.setText(all«entityName»«id»s[position])
			}
		}

		override fun onNothingSelected(parent: AdapterView<*>?) {
			//onNothingSelected
		}

		override fun onClick(v: View?) {
		val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
		try {
			imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}

		when (v?.id) {
			R.id.«useCaseName»OK-> {
				deleteOK()
			}
			R.id.«useCaseName»Cancel-> {
				deleteCancel()
			}
		  }
	    }

		private fun deleteOK() {
			«id»Data = «id»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«id.toFirstUpper»(«id»Data)
			if («entityName.toFirstLower»Bean.isDelete«entityName»Error(all«entityName»«id»s)) {
				Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
				Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			} else {
				viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	
					«entityName.toFirstLower»Bean.delete«entityName»()
					Toast.makeText(myContext, "«entityName» deleted!", Toast.LENGTH_LONG).show()
					
				}
			}
		}

		private fun deleteCancel() {
			«entityName.toFirstLower»Bean.resetData()
			«id»TextField.setText("")
		}
			 
	}
	'''
	else if (usecaseTask.contains('edit') || task == 'edit')
	'''
	«edit(appName, usecaseParameterList, useCaseName, fragmentName, entityName, id, derivedList, screen, classNameCloud)»
	'''
	else if (usecaseTask.contains('searchBy'))
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import androidx.lifecycle.lifecycleScope
	import java.lang.Exception
	import java.util.ArrayList
	import androidx.lifecycle.lifecycleScope
	import android.util.Base64
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory

	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
		private lateinit var «searchBy»TextField: EditText
		private var «searchBy»Data = ""
		private lateinit var «useCaseName»Spinner: Spinner
		private var all«entityName»«searchBy»s: List<String> = ArrayList()
		private lateinit var «useCaseName»Button : Button
		private lateinit var cancel«useCaseName»Button : Button	
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
		private var «b.substring(0,b.indexOf('.'))»Data = ""
		var d«b.substring(0,b.indexOf('.'))»: Bitmap? = null
	«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
	«ENDIF»«ENDIF»«ENDFOR»
		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
		    return root
		}
		
		override fun onResume() {
			super.onResume()
			model = ModelFacade.getInstance(myContext)
			«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
	
			«searchBy»TextField = root.findViewById(R.id.«useCaseName»Field)	    
			«useCaseName»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
			
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.«useCaseName»().toString())
	
			all«entityName»«searchBy»s = model.«useCaseName»()
			val «useCaseName»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«searchBy»s)
			«useCaseName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			«useCaseName»Spinner.adapter = «useCaseName»Adapter
			«useCaseName»Spinner.onItemSelectedListener = this
	«ELSE»		model.all«entityName»«searchBy.toFirstUpper»s.observe( viewLifecycleOwner, androidx.lifecycle.Observer { «entityName.toLowerCase»«searchBy.toFirstUpper» ->
						«entityName.toLowerCase»«searchBy.toFirstUpper».let {
							all«entityName»«searchBy»s = «FOR b: usecaseParameterList»«IF b.substring(0,b.indexOf('.')) ==  searchBy &&  b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Double' || b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Int' || b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Float'»«entityName.toLowerCase»«searchBy.toFirstUpper».map { it.toString() }«ELSE»«entityName.toLowerCase»«searchBy.toFirstUpper»«ENDIF»«ENDIF»«ENDFOR»
							val «useCaseName»Adapter =
							ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«searchBy»s)
							«useCaseName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
							«useCaseName»Spinner.adapter = «useCaseName»Adapter
							«useCaseName»Spinner.onItemSelectedListener = this
						}
					})
						
	«ENDIF»	
	
			«useCaseName»Button = root.findViewById(R.id.«useCaseName»OK)
			«useCaseName»Button.setOnClickListener(this)
			cancel«useCaseName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«useCaseName»Button.setOnClickListener(this)
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
	«ELSE»		«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
	«ENDIF»«ENDIF»«ENDFOR»
			«searchBy»TextField = root.findViewById(R.id.«useCaseName»Field)
	
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			if (parent === «useCaseName»Spinner) {
				«searchBy»TextField.setText(all«entityName»«searchBy»s[position])
			}
		}

		override fun onNothingSelected(parent: AdapterView<*>?) {
			//onNothingSelected
		}

		override fun onClick(v: View?) {
		val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
		try {
			imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}

		when (v?.id) {
			R.id.«useCaseName»OK-> {
				«useCaseName»OK()
			}
			R.id.«useCaseName»Cancel-> {
				«useCaseName»Cancel()
			}
		  }
	    }

		private fun «useCaseName»OK() {
			«searchBy»Data = «searchBy»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«searchBy.toFirstUpper»(«searchBy»Data)
			
			if («entityName.toFirstLower»Bean.isSearch«entityName»Error(all«entityName»«searchBy»s)) {
				Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
				Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
			} else {
	«IF classNameCloud.contains(entityName)»			val selectedItem = model.«useCaseName»(«searchBy»Data«FOR b: usecaseParameterList»«IF b.substring(0,b.indexOf('.')) ==  searchBy &&  b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Int'».toInt()«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Double'».toDouble()«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Float'».toFloat()«ENDIF»«ENDIF»«ENDFOR»)
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»      d«b.substring(0, b.indexOf('.'))» = try {
					    // convert base64 to bitmap android
					    val decodedString: ByteArray = Base64.decode(selectedItem.get«b.substring(0, b.indexOf('.')).toFirstUpper»(), Base64.DEFAULT)
					    val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					        decodedByte
					    }
					    catch (e: Exception) {
					       e.message
					       null
					    }
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					    «b.substring(0, b.indexOf('.'))»ImageView.setImageBitmap(d«b.substring(0, b.indexOf('.'))»)
					    }
	«ELSE»				«b.substring(0, b.indexOf('.'))»TextView.text = selectedItem.get«b.substring(0, b.indexOf('.')).toFirstUpper»().toString()
	«ENDIF»«ENDIF»«ENDFOR»
	«ELSE»			viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	
						val selectedItem = model.«useCaseName»(«searchBy»Data«FOR b: usecaseParameterList»«IF b.substring(0,b.indexOf('.')) ==  searchBy &&  b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Int'».toInt()«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Double'».toDouble()«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Float'».toFloat()«ENDIF»«ENDIF»«ENDFOR»)[0]
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»      d«b.substring(0, b.indexOf('.'))» = try {
						    // convert base64 to bitmap android
						    val decodedString: ByteArray = Base64.decode(selectedItem.«b.substring(0, b.indexOf('.'))», Base64.DEFAULT)
						    val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
						        decodedByte
						    }
						    catch (e: Exception) {
						       e.message
						       null
						    }
						viewLifecycleOwner.lifecycleScope.launchWhenStarted {
						    «b.substring(0, b.indexOf('.'))»ImageView.setImageBitmap(d«b.substring(0, b.indexOf('.'))»)
						    }
	«ELSE»«b.substring(0, b.indexOf('.'))»TextView.text = selectedItem.«b.substring(0, b.indexOf('.'))».toString()
	«ENDIF»«ENDIF»«ENDFOR»
				}
	«ENDIF»
					Toast.makeText(myContext, "search «entityName» done!", Toast.LENGTH_LONG).show()
			}
		}

		private fun «useCaseName»Cancel() {
			«entityName.toFirstLower»Bean.resetData()
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
	«ELSE»		«b.substring(0,b.indexOf('.'))»TextView.text = ""
	«ENDIF»«ENDIF»«ENDFOR»
		}
			 
	}
	'''
	else if (usecaseTask.contains('add'))
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.view.LayoutInflater
	import android.view.View
	import android.view.ViewGroup
	import android.view.inputmethod.InputMethodManager
	import android.widget.*
	import androidx.fragment.app.Fragment
	import androidx.lifecycle.lifecycleScope
	import java.util.*
	
	class «fragmentName» : Fragment() , View.OnClickListener, AdapterView.OnItemSelectedListener {
	    private lateinit var root: View
	    private lateinit var myContext: Context
	    private lateinit var model: ModelFacade
	    
	    private lateinit var «entityName2.toLowerCase»Bean: «entityName2.toFirstUpper»Bean
	
	    private lateinit var «id»Spinner: Spinner
	    private lateinit var «id2»Spinner: Spinner
	
	    private var all«entityName.toFirstUpper»«id»: List<String> = ArrayList()
	    private var all«entityName2.toFirstUpper»«id2»: List<String> = ArrayList()
	
	    private lateinit var «id»TextField: EditText
	    private var «id»Data = ""
	    private lateinit var «id2»TextField: EditText
	    private var «id2»Data = ""
	    
	    private lateinit var okButton: Button
	    private lateinit var cancelButton: Button
	
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
	        root = inflater.inflate(R.layout.«screen», container, false)
	        super.onViewCreated(root, savedInstanceState)
	        return root
	    }
	
	    override fun onResume() {
	        super.onResume()
	        model = ModelFacade.getInstance(myContext)
	
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())
	       
	        all«entityName.toFirstUpper»«id» = model.all«entityName.toFirstUpper»«id.toFirstUpper»s()
	        «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
	        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
	        val «id»Adapter: ArrayAdapter<String> =
	            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»)
	        «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	        «id»Spinner.setAdapter(«id»Adapter)
	        «id»Spinner.setOnItemSelectedListener(this)        
	«ELSEIF classPreference == entityName.toFirstUpper»	        all«entityName.toFirstUpper»«id» = model.all«entityName.toFirstUpper»«id.toFirstUpper»s()
		        «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
		        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
		        val «id»Adapter: ArrayAdapter<String> =
		            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»)
		        «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
		        «id»Spinner.setAdapter(«id»Adapter)
		        «id»Spinner.setOnItemSelectedListener(this)        
	«ELSE»	    «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
		        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
		     	
		     	model.all«entityName.toFirstUpper»«id.toFirstUpper»s.observe(viewLifecycleOwner, androidx.lifecycle.Observer { all«entityName.toFirstUpper»«id»s ->
				all«entityName.toFirstUpper»«id»s.let {
				all«entityName.toFirstUpper»«id» = all«entityName.toFirstUpper»«id»s
				val «id»Adapter =
						ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»)
	            «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	            «id»Spinner.adapter = «id»Adapter
	            «id»Spinner.onItemSelectedListener = this
					}
				})	        
	«ENDIF»       
	«IF classNameCloud.contains(entityName2)»		Log.i("model",model.list«entityName2»().toString())
			Log.i("model",model.all«entityName2»«id2.toFirstUpper»s().toString())
	        
	        all«entityName2.toFirstUpper»«id2» = model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s()
	        «id2»TextField = root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
	        «id2»Spinner = root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
	        val «id2»Adapter: ArrayAdapter<String> =
	            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»)
	        «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	        «id2»Spinner.setAdapter(«id2»Adapter)
	        «id2»Spinner.setOnItemSelectedListener(this)	
	«ELSEIF classPreference == entityName2.toFirstUpper»        all«entityName2.toFirstUpper»«id2» = model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s()
		        «id2»TextField = root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
		        «id2»Spinner = root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
		        val «id2»Adapter: ArrayAdapter<String> =
		            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»)
		        «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
		        «id2»Spinner.setAdapter(«id2»Adapter)
		        «id2»Spinner.setOnItemSelectedListener(this)	
	«ELSE»        «id2»TextField = root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
		        «id2»Spinner = root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
		            
		        model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s.observe(viewLifecycleOwner, androidx.lifecycle.Observer { all«entityName2.toFirstUpper»«id2»s ->
				all«entityName2.toFirstUpper»«id2»s.let {
				all«entityName2.toFirstUpper»«id2» = all«entityName2.toFirstUpper»«id2»s
				val «id2»Adapter =
					 ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»)
	            «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	            «id2»Spinner.adapter = «id2»Adapter
	            «id2»Spinner.onItemSelectedListener = this
					}
				})		
	«ENDIF»       

	        «entityName2.toLowerCase»Bean = «entityName2.toFirstUpper»Bean(myContext)
	
	        okButton = root.findViewById(R.id.«useCaseName»OK)
	        okButton.setOnClickListener(this)
	        cancelButton = root.findViewById(R.id.«useCaseName»Cancel)
	        cancelButton.setOnClickListener(this)
	    }
	
	    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
	        if (parent === «id»Spinner) {
	            «id»TextField.setText(all«entityName.toFirstUpper»«id».get(position))
	        }
	        if (parent ==«id2»Spinner) {
	            «id2»TextField.setText(all«entityName2.toFirstUpper»«id2».get(position))
	        }
	    }
	
	    override fun onNothingSelected(parent: AdapterView<*>?) {
	    	//onNothingSelected
	    }
	
	    override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            imm.hideSoftInputFromWindow(v?.windowToken, 0)
	        } catch (e: Exception) {
	        	 e.message
	        }
	
	        when (v?.id) {
	            R.id.«useCaseName»OK -> {
	                «useCaseName»OK()
	            }
	            R.id.«useCaseName»Cancel -> {
	                «useCaseName»Cancel()
	            }
	        }
	    }
	
	    private fun «useCaseName»OK() {
	        «id»Data = «id»TextField.getText().toString() + ""
	        «entityName2.toLowerCase»Bean.set«id.toFirstUpper»(«id»Data)
	        «id2»Data = «id2»TextField.getText().toString() + ""
	        «entityName2.toLowerCase»Bean.set«id2.toFirstUpper»(«id2»Data)
	        if («entityName2.toLowerCase»Bean.is«useCaseName.toFirstUpper»Error()) {
	            Log.w(javaClass.name, «entityName2.toLowerCase»Bean.errors())
	            Toast.makeText(myContext, "Errors: " + «entityName2.toLowerCase»Bean.errors(), Toast.LENGTH_LONG).show()
	        } else {
	        	viewLifecycleOwner.lifecycleScope.launchWhenStarted {
		            «entityName2.toLowerCase»Bean.«useCaseName»()
		            Toast.makeText(myContext, "added!", Toast.LENGTH_LONG).show()
	            }
	        }
	    }
	
	    private fun «useCaseName»Cancel() {
	        «entityName2.toLowerCase»Bean.resetData()
	        «id»TextField.setText("")
	        «id2»TextField.setText("")
	    }
	}
	'''
	else if (usecaseTask.contains('remove'))
	'''
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.view.LayoutInflater
	import android.view.View
	import android.view.ViewGroup
	import android.view.inputmethod.InputMethodManager
	import android.widget.*
	import androidx.fragment.app.Fragment
	import androidx.lifecycle.lifecycleScope
	
	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
	    private lateinit var root: View
	    private lateinit var myContext: Context
	    private lateinit var model: ModelFacade
	    
	    private lateinit var «entityName2.toLowerCase»Bean: «entityName2.toFirstUpper»Bean
	
	    private lateinit var «id»Spinner: Spinner
	    private lateinit var «id2»Spinner: Spinner
	
	    private var all«entityName.toFirstUpper»«id»: List<String> = ArrayList()
	    private var all«entityName2.toFirstUpper»«id2»: List<String> = ArrayList()
	
	    private lateinit var «id»TextField: EditText
	    private var «id»Data = ""
	    private lateinit var «id2»TextField: EditText
	    private var «id2»Data = ""
	    private lateinit var okButton: Button
	    private lateinit var cancelButton: Button
	
	    companion object {
	        fun newInstance(c: Context):  «fragmentName» {
	            val fragment =  «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
	        root = inflater.inflate(R.layout.«screen», container, false)
	        super.onViewCreated(root, savedInstanceState)
	        return root
	    }
	
	    override fun onResume() {
	        super.onResume()
	
	        model = ModelFacade.getInstance(myContext)

	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())
	        
	        all«entityName.toFirstUpper»«id» = model.all«entityName.toFirstUpper»«id.toFirstUpper»s()
	        «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
	        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
	        val «id»Adapter: ArrayAdapter<String> =
	            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»)
	        «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	        «id»Spinner.setAdapter(«id»Adapter)
	        «id»Spinner.setOnItemSelectedListener(this)
	«ELSEIF classPreference == entityName.toFirstUpper»        all«entityName.toFirstUpper»«id» = model.all«entityName.toFirstUpper»«id.toFirstUpper»s()
		        «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
		        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
		        val «id»Adapter: ArrayAdapter<String> =
		            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»)
		        «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
		        «id»Spinner.setAdapter(«id»Adapter)
		        «id»Spinner.setOnItemSelectedListener(this)
	«ELSE»      «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
		        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
		     	
		     	model.all«entityName.toFirstUpper»«id.toFirstUpper»s.observe(viewLifecycleOwner, androidx.lifecycle.Observer { all«entityName.toFirstUpper»«id»s ->
				all«entityName.toFirstUpper»«id»s.let {
				all«entityName.toFirstUpper»«id» = all«entityName.toFirstUpper»«id»s
				val «id»Adapter =
						ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»)
	            «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	            «id»Spinner.adapter = «id»Adapter
	            «id»Spinner.onItemSelectedListener = this
					}
				})	   
	«ENDIF»        
	«IF classNameCloud.contains(entityName2)»		Log.i("model",model.list«entityName2»().toString())
			Log.i("model",model.all«entityName2»«id2.toFirstUpper»s().toString())	
	        
	        all«entityName2.toFirstUpper»«id2» = model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s()
	        «id2»TextField =
	            root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
	        «id2»Spinner =
	            root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
	        val «id2»Adapter: ArrayAdapter<String> =
	            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»)
	        «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	        «id2»Spinner.setAdapter(«id2»Adapter)
	        «id2»Spinner.setOnItemSelectedListener(this)
	«ELSEIF classPreference == entityName2.toFirstUpper»        all«entityName2.toFirstUpper»«id2» = model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s()
		        «id2»TextField = root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
		        «id2»Spinner = root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
		        val «id2»Adapter: ArrayAdapter<String> =
		            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»)
		        «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
		        «id2»Spinner.setAdapter(«id2»Adapter)
		        «id2»Spinner.setOnItemSelectedListener(this)	
	«ELSE»        «id2»TextField =
		            root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
		        «id2»Spinner =
		            root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
		            
		        model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s.observe(viewLifecycleOwner, androidx.lifecycle.Observer { all«entityName2.toFirstUpper»«id2»s ->
				all«entityName2.toFirstUpper»«id2»s.let {
				all«entityName2.toFirstUpper»«id2» = all«entityName2.toFirstUpper»«id2»s
				val «id2»Adapter =
					 ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»)
	            «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
	            «id2»Spinner.adapter = «id2»Adapter
	            «id2»Spinner.onItemSelectedListener = this
					}
				})	
	«ENDIF»
	        «entityName2.toLowerCase»Bean = «entityName2.toFirstUpper»Bean(myContext)
	
	        okButton = root.findViewById(R.id.«useCaseName»OK)
	        okButton.setOnClickListener(this)
	        cancelButton = root.findViewById(R.id.«useCaseName»Cancel)
	        cancelButton.setOnClickListener(this)
	    }
	
	    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
	        if (parent === «id»Spinner) {
		            «id»TextField.setText(all«entityName.toFirstUpper»«id».get(position))
		        }
		    if (parent ==«id2»Spinner) {
		            «id2»TextField.setText(all«entityName2.toFirstUpper»«id2».get(position))
		        }
	    }
	
	    override fun onNothingSelected(parent: AdapterView<*>?) {
	    	//onNothingSelected
	    }
	
	    override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            imm.hideSoftInputFromWindow(v?.windowToken, 0)
	        } catch (e: Exception) {
	        	 e.message
	        }
	
	        when (v?.id) {
	            R.id.«useCaseName»OK -> {
	                «useCaseName»OK()
	            }
	            R.id.«useCaseName»Cancel -> {
	                «useCaseName»Cancel()
	            }
	        }
	    }
	
	    private fun «useCaseName»OK() {
	        «id»Data = «id»TextField.getText().toString() + ""
	        «entityName2.toLowerCase»Bean.set«id.toFirstUpper»(«id»Data)
	        «id2»Data = «id2»TextField.getText().toString() + ""
	        «entityName2.toLowerCase»Bean.set«id2.toFirstUpper»(«id2»Data)
	        if («entityName2.toLowerCase»Bean.is«useCaseName.toFirstUpper»Error()) {
	            Log.w(javaClass.name, «entityName2.toLowerCase»Bean.errors())
	            Toast.makeText(myContext, "Errors: " + «entityName2.toLowerCase»Bean.errors(), Toast.LENGTH_LONG).show()
	        } else {
	        	viewLifecycleOwner.lifecycleScope.launchWhenStarted {
		            «entityName2.toLowerCase»Bean.«useCaseName»()
		            Toast.makeText(myContext, "removed!", Toast.LENGTH_LONG).show()
		        }
	        }
	    }
	
	    private fun «useCaseName»Cancel() {
	        «entityName2.toLowerCase»Bean.resetData()
	        «id»TextField.setText("")
	        «id2»TextField.setText("")
	    }
	}
	'''
	else if (usecaseTask.contains('classify'))
	'''«FOR item: usecase.usecaseBodyElement»
	«IF item instanceof MachineLearning»
	«IF item.type.toString == 'image'»
	package com.example.«appName»
	
	import android.content.Context
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import androidx.lifecycle.lifecycleScope
	import androidx.fragment.app.Fragment
	import java.util.*
	
	class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
		//Object declaration
			private lateinit var root: View
			private lateinit var myContext: Context
			private lateinit var model: ModelFacade
			
			lateinit  var «useCaseName.toFirstLower»Bean : «useCaseName.toFirstUpper»Bean
			
			private lateinit var «useCaseName.toFirstLower»Spinner: Spinner
			private var all«entityName»«id»s: List<String> = ArrayList()
	
			private lateinit var «id»TextField: EditText
			var «id»Data = ""
			private lateinit var outputTextView: TextView
		
			//Button declaration
			lateinit var buttonTest: Button
			lateinit var buttonCancel: Button
	
		companion object {
			fun newInstance(c: Context): «fragmentName» {
				val fragment = «fragmentName»()
				val args = Bundle()
				fragment.arguments = args
				fragment.myContext = c
				return fragment
			}
		}
	
		override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
			root = inflater.inflate(R.layout.«screen», container, false)
			super.onViewCreated(root, savedInstanceState)
			model = ModelFacade.getInstance(myContext)
	
			//Object declaration
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean (myContext)
			«useCaseName.toFirstLower»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
	
	«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
			Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())
	
			all«entityName»«id»s = model.all«entityName»«id.toFirstUpper»s()
			val «useCaseName.toFirstLower»Adapter =
			ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
			«useCaseName.toFirstLower»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			«useCaseName.toFirstLower»Spinner.adapter = «useCaseName.toFirstLower»Adapter
			«useCaseName.toFirstLower»Spinner.onItemSelectedListener = this
	«ELSE»        model.all«entityName»«id.toFirstUpper»s.observe(viewLifecycleOwner, androidx.lifecycle.Observer { all«entityName»«id» ->
				  all«entityName»«id».let {
				  all«entityName»«id»s = all«entityName»«id»
				  val «useCaseName.toFirstLower»Adapter =
						 ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
		            «useCaseName.toFirstLower»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
		            «useCaseName.toFirstLower»Spinner.adapter = «useCaseName.toFirstLower»Adapter
		            «useCaseName.toFirstLower»Spinner.onItemSelectedListener = this
				}
			})	
	«ENDIF»
			//UI components declaration
			«id»TextField = root.findViewById(R.id.«useCaseName»«id»Field)
			outputTextView = root.findViewById(R.id.textView)
	
			buttonTest = root.findViewById(R.id.«useCaseName»OK)
			buttonTest.setOnClickListener(this)
			
			buttonCancel = root.findViewById(R.id.«useCaseName»Cancel)
			buttonTest.setOnClickListener(this)

			return root
	
		}
	
		override fun onClick(v: View?) {
	
			when (v?.id) {
				R.id.«useCaseName»OK-> {
					«useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					«useCaseName»Cancel()
				}
			}
		}
	
		fun «useCaseName.toFirstLower»OK () {
	
				«id»Data = «id»TextField.text.toString()
				«useCaseName.toFirstLower»Bean.set«entityName»(«id»Data)
	
		viewLifecycleOwner.lifecycleScope.launchWhenStarted {
				if («useCaseName.toFirstLower»Bean.is«useCaseName.toFirstUpper»Error()) {
					Log.w(javaClass.name, «useCaseName.toFirstLower»Bean.errors())
					Toast.makeText(requireContext(), "Errors: " + «useCaseName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
					outputTextView.setText(«useCaseName.toFirstLower»Bean.«useCaseName.toFirstLower»()) 
				}
			}
		}

		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    outputTextView.text = ""
		}
		
		override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		 	if (parent ===«useCaseName»Spinner) {
		 		«id»TextField.setText(all«entityName»«id»s[position])
		 	}
	 	}
	 	
	 	override fun onNothingSelected(parent: AdapterView<*>) {
	 		//onNothingSelected
	 	}
	}
	«ELSEIF item.type.toString == 'audio'»
	package com.example.«appName»
	
	import android.Manifest
	import android.app.Activity
	import android.content.Context
	import android.content.Intent
	import android.content.pm.PackageManager
	import android.graphics.Bitmap
	import android.graphics.drawable.BitmapDrawable
	import android.media.MediaPlayer
	import android.media.MediaRecorder
	import android.os.Build
	import android.os.Bundle
	import android.util.Base64
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import androidx.core.content.ContextCompat
	import androidx.core.content.PermissionChecker.checkSelfPermission
	import androidx.fragment.app.Fragment
	import java.io.ByteArrayOutputStream
	import java.io.File
	
	class «fragmentName» : Fragment(), View.OnClickListener {
		//Object declaration
		lateinit var root: View
		lateinit var myContext: Context
	
		var mediaRecorder: MediaRecorder? = null
		var mediaPlayer: MediaPlayer? = null
	
		lateinit  var «useCaseName.toFirstLower»Bean : «useCaseName.toFirstUpper»Bean
	
		var fileRecording = ""
	
		val permissionGranted = PackageManager.PERMISSION_GRANTED
		val audioPermission = Manifest.permission.RECORD_AUDIO
		val permissionRequestCode = 100
	
		lateinit var file : File
	
		lateinit var buttonPlaying : Button
		lateinit var buttonRecording : Button
		lateinit var buttonAnalysing : Button
	
		lateinit var outputTextView : TextView
	
		companion object {
			fun newInstance(c: Context): RecordingFragment {
				val fragment = RecordingFragment()
				val args = Bundle()
				fragment.arguments = args
				fragment.myContext = c
				return fragment
			}
		}
	
		override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
			root = inflater.inflate(R.layout.record_layout, container, false)
			super.onViewCreated(root, savedInstanceState)
	
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean (myContext)
	
			//UI components declaration
			fileRecording = "${requireActivity().externalCacheDir?.absolutePath}/recorder.aac"
	
			buttonPlaying = root.findViewById(R.id.buttonPlayRecording)
			buttonPlaying.setOnClickListener(this)
			buttonRecording = root.findViewById(R.id.buttonRecord)
			buttonRecording.setOnClickListener(this)
			buttonAnalysing = root.findViewById(R.id.buttonAnalysing)
			buttonAnalysing.setOnClickListener(this)
	
			outputTextView = root.findViewById(R.id.outputTextView)
	
			enableDisableButtonPlayRecording()
	
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(myContext, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
					requestPermissions(
						arrayOf(Manifest.permission.RECORD_AUDIO), permissionRequestCode)
			}
	
			return root
		}
	
		override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
			super.onActivityResult(requestCode, resultCode, data)
			if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_OK) {
					//record()
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
				}
		}
	
		private fun isPermissionGranted(): Boolean{
			return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) checkSelfPermission(myContext,audioPermission) == permissionGranted
			else return true
	
		}
	
		private fun requestaudioPermission(){
			if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
				requestPermissions(arrayOf(audioPermission), permissionRequestCode)
			}
		}
	
		private fun enableDisableButtonPlayRecording(){
			buttonPlaying.isEnabled = doesFileExist()
		}
	
		private fun doesFileExist(): Boolean{
			file = File(fileRecording)
			return file.exists()
		}
	
		override fun onClick(v: View?) {
	
			when (v?.id) {
				R.id.buttonRecord-> {
					if(buttonRecording.text.toString().equals(getString(R.string.record), true)){
						record()
					}else{
						stopRecording()
						enableDisableButtonPlayRecording()
						buttonRecording.text = getString(R.string.record)
					}
				}
				R.id.buttonPlayRecording-> {
					if(buttonPlaying.text.toString().equals(getString(R.string.playRecord), true)){
						buttonPlaying.text = getString(R.string.stopPlayingRecord)
						playRecording()
					}else{
						buttonPlaying.text = getString(R.string.playRecord)
						stopPlayingRecording()
					}
	
				}
				R.id.buttonAnalysing-> {
						analysing()
				}
	
			}
		}
	
		private fun record(){
			if(!isPermissionGranted()){
				requestaudioPermission()
				return
			}
			buttonRecording.text = getString(R.string.stopRecording)
			mediaRecorder = MediaRecorder()
			mediaRecorder!!.setAudioSource(MediaRecorder.AudioSource.MIC)
			mediaRecorder!!.setOutputFormat(MediaRecorder.OutputFormat.AAC_ADTS)
			mediaRecorder!!.setOutputFile(fileRecording)
			mediaRecorder!!.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
			mediaRecorder!!.prepare()
			mediaRecorder!!.start()
		}
	
		private fun stopRecording(){
			mediaRecorder?.stop()
			mediaRecorder?.release()
			mediaRecorder = null
		}
	
		private fun playRecording(){
			buttonRecording.isEnabled = false
			mediaPlayer = MediaPlayer()
			mediaPlayer!!.setDataSource(fileRecording)
			mediaPlayer!!.prepare()
			mediaPlayer!!.start()
			mediaPlayer!!.setOnCompletionListener {
				buttonPlaying.text = getString(R.string.playRecord)
				buttonRecording.isEnabled = true
			}
		}
	
		private fun stopPlayingRecording(){
	
			mediaPlayer?.stop()
			mediaPlayer?.release()
			mediaPlayer = null
		}
	
		fun «useCaseName.toFirstLower» () {
			if (doesFileExist()) {
	«FOR par:  usecase.params»«IF par.type.get.toString =='File'»			«useCaseName.toFirstLower»Bean.set«par.name.toFirstUpper»(«par.name.toFirstLower»)«ENDIF»«ENDFOR»
	
				if («useCaseName.toFirstLower»Bean.is«useCaseName.toFirstUpper»Error()) {
					Log.w(javaClass.name, «useCaseName.toFirstLower»Bean.errors())
					Toast.makeText(requireContext(), "Errors: " + «useCaseName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
					outputTextView.setText(«useCaseName.toFirstLower»Bean.«useCaseName.toFirstLower»())
				}
			} else {
				Toast.makeText(myContext, "Please register your voice!", Toast.LENGTH_SHORT).show()
			}
	
		}
	}
	«ELSEIF item.type.toString == 'numData'»
	package com.example.«appName»
		
	import android.os.Bundle
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import androidx.lifecycle.asLiveData
	import androidx.lifecycle.lifecycleScope
	import android.content.Context
	import android.util.Log
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import java.lang.Exception

	class «fragmentName» : Fragment(), View.OnClickListener «IF !spinnerUsecaseList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
				
		private lateinit var «useCaseName»Bean: «useCaseName.toFirstUpper»Bean
		
		private lateinit var «useCaseName»: Button
		private lateinit var cancel«useCaseName.toFirstUpper»: Button
		private lateinit var «useCaseName.toFirstLower»Result: TextView

	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	private lateinit var «element.extendby.name.toFirstLower»Bean: «element.extendby.name.toFirstUpper»Bean
		private lateinit var «element.extendby.name.toFirstLower»: Button
		private lateinit var cancel«element.extendby.name.toFirstUpper»: Button
		private lateinit var «element.extendby.name.toFirstLower»Result: TextView
		
	«ENDIF»«ENDFOR»
	«FOR e: uiParameterList»	«e»
	«ENDFOR»
			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	        
	«FOR element: uiElementsList2»«IF element.contains("Spinner = root.findViewById(R.id.") || element.contains("Adapter = ArrayAdapter(myContext, android.R.layout.simple_spinner_item, ")»«IF !typed»«FOR e: suspendList»«e»«ENDFOR»«changeTyped(typed)»«ENDIF»«ELSE»		«uiElementsList2»«ENDIF»
	«ENDFOR»
	
			«useCaseName.toFirstLower»Result = root.findViewById(R.id.«useCaseName»Result)
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean(myContext)

	        «useCaseName» = root.findViewById(R.id.«useCaseName»OK)
	        «useCaseName».setOnClickListener(this)
		
	        cancel«useCaseName.toFirstUpper» = root.findViewById(R.id.«useCaseName»Cancel)
	        cancel«useCaseName.toFirstUpper».setOnClickListener(this)
	        
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	    «element.extendby.name»Result = root.findViewById(R.id.«element.extendby.name»Result)
			
			«element.extendby.name.toFirstLower»Bean = «element.extendby.name.toFirstUpper»Bean(myContext)
	
		    «element.extendby.name.toFirstLower» = root.findViewById(R.id.«element.extendby.name»OK)
		    «element.extendby.name.toFirstLower».setOnClickListener(this)
			
		    cancel«element.extendby.name.toFirstUpper» = root.findViewById(R.id.«element.extendby.name»Cancel)
		    cancel«element.extendby.name.toFirstUpper».setOnClickListener(this)
		        
	«ENDIF»
	«ENDFOR»
				
		    return root
		}
	
		override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            if (v != null) {
	                imm.hideSoftInputFromWindow(v?.windowToken, 0)
	            }
	        } catch (e: Exception) {
	        	 e.message
	        }
	
			when (v?.id) {
				
				R.id.«useCaseName»OK-> {
					 «useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					 «useCaseName»Cancel()
				}
				
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»			R.id.«element.extendby.name»OK-> {
					 «element.extendby.name»OK()
				}
				R.id.«element.extendby.name»Cancel-> {
					 «element.extendby.name»Cancel()
				}
	«ENDIF»
	«ENDFOR»
			}
			
		}
		
		private fun «useCaseName»OK () {
	«FOR element: uiList»«IF element.contains(useCaseName)»		«element»
			«ENDIF»«ENDFOR»
	
			viewLifecycleOwner.lifecycleScope.launchWhenStarted  {
			    if («useCaseName»Bean.is«useCaseName.toFirstUpper»Error()) {
			       Log.w(javaClass.name, «useCaseName»Bean.errors())
			       Toast.makeText(myContext, "Errors: " + «useCaseName»Bean.errors(), Toast.LENGTH_LONG).show()
			    } else {
			       	«useCaseName»Result.text = «useCaseName»Bean.«useCaseName»().toString()
			    }
			}
		}
		
		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    «useCaseName»Result.text = ""
	«FOR element: uiDeleteList»		«element»
	«ENDFOR»
	
		}
		
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	  private fun «element.extendby.name»OK () {
	«FOR e: uiList»«IF e.contains(element.extendby.name)»		«e»
	«ENDIF»«ENDFOR»
	
			viewLifecycleOwner.lifecycleScope.launchWhenStarted  {
				if («element.extendby.name»Bean.is«element.extendby.name.toFirstUpper»Error()) {
				    Log.w(javaClass.name, «element.extendby.name»Bean.errors())
				    Toast.makeText(myContext, "Errors: " + «element.extendby.name»Bean.errors(), Toast.LENGTH_LONG).show()
				 } else {
				    «element.extendby.name»Result.text = «element.extendby.name»Bean.«element.extendby.name»()
				    Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
				 }
			 }
		 }
		 
		 	private fun «element.extendby.name»Cancel () {
		 		    «element.extendby.name»Bean.resetData()
		 		    «element.extendby.name»Result.text = ""
	«FOR e: uiDeleteList»	 		    «e»
		 	«ENDFOR»
		 		}
	«ENDIF»
	«ENDFOR»
	
	«IF !spinnerUsecaseList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
		 	«FOR s: spinnerUsecaseList»
		 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
		 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
		 	        }
			«ENDFOR»
	    }
		 	
		override fun onNothingSelected(parent: AdapterView<*>) {
			//onNothingSelected
		}
		«ENDIF»
	
	}
		«ELSEIF item.type.toString == 'sensorData'»
		package com.example.«appName»
		
		import android.content.Context
		import android.os.*
		import android.widget.*
		import android.view.View
		import android.view.ViewGroup
		import android.view.LayoutInflater
		import androidx.fragment.app.Fragment
		import androidx.lifecycle.MutableLiveData
		import androidx.lifecycle.Observer
		import androidx.lifecycle.lifecycleScope
		import kotlinx.coroutines.MainScope
		import kotlinx.coroutines.delay
		import kotlinx.coroutines.launch
		«IF sensorList.contains('STEP_COUNTER')»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import androidx.core.content.PermissionChecker
		import androidx.core.content.ContextCompat
		«ENDIF»
		
		class «fragmentName» : Fragment(), View.OnClickListener {
			lateinit var root: View
			lateinit var myContext: Context
			private lateinit var model: ModelFacade
		
		«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
		«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
			val permissionGranted = PackageManager.PERMISSION_GRANTED
			val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
		«ENDIF»
		«ENDFOR»
			lateinit var resultTextView: TextView
		
			private lateinit var buttonStart : Button
			private lateinit var buttonStop : Button
			private var start = true
		
			companion object {
				fun newInstance(c: Context): «fragmentName» {
					val fragment = «fragmentName»()
					val args = Bundle()
					fragment.arguments = args
					fragment.myContext = c
					return fragment
				}
			}
		
			override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
				root = inflater.inflate(R.layout.«screen», container, false)
				super.onViewCreated(root, savedInstanceState)
		
				model = ModelFacade.getInstance(myContext)
				model.setHandler()
		
				//UI components declaration
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue  = root.findViewById(R.id.«sensor.toLowerCase»SensorValue)
		«ENDFOR»
		
				buttonStart = root.findViewById(R.id.buttonStart)
				buttonStart.setOnClickListener(this)
		
				buttonStop = root.findViewById(R.id.buttonStop)
				buttonStop.setOnClickListener(this)
		
				resultTextView = root.findViewById(R.id.result)
		
		«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
		«ENDIF»
				return root
			}
		
		«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
					}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
			«ENDIF»
			
			override fun onClick(v: View?) {
		
				when (v?.id) {
					R.id.buttonStart-> {
		«IF sensorList.contains('STEP_COUNTER')»				requestactivityPermission()«ENDIF»
						start()
					}
					R.id.buttonStop-> {
						stop()
					}
				}
			}
		
			private fun start () {
		«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
				model.startSensors()
				start = true
		
				viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					while (start) {
					delay(100)
				«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
				«ENDFOR»
				resultTextView.text = model.res
					}
			    }
			}
		
			private fun stop () {
				start = false
				model.stopSensors()
		«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
		«ENDFOR»
			}
		}
	«ENDIF»
	«ENDIF»
	«ENDFOR»
	'''
	else if (usecaseTask.contains('light') ||  usecaseTask.contains('temperature') ||  usecaseTask.contains('accelerometer') ||  usecaseTask.contains('gravity') ||  usecaseTask.contains('gyroscope') ||  usecaseTask.contains('step_counter'))
	'''
			package com.example.«appName»
			
			import android.content.Context
			import android.os.*
			import android.widget.*
			import android.view.View
			import android.view.ViewGroup
			import android.view.LayoutInflater
			import androidx.fragment.app.Fragment
			import androidx.lifecycle.MutableLiveData
			import androidx.lifecycle.Observer
			import androidx.lifecycle.lifecycleScope
			import kotlinx.coroutines.MainScope
			import kotlinx.coroutines.delay
			import kotlinx.coroutines.launch
			«IF sensorList.contains('STEP_COUNTER')»
			import android.Manifest
			import android.app.Activity
			import android.content.Intent
			import android.content.pm.PackageManager
			import androidx.core.content.PermissionChecker
			import androidx.core.content.ContextCompat
			«ENDIF»
			
			class «fragmentName» : Fragment(), View.OnClickListener {
				lateinit var root: View
				lateinit var myContext: Context
				private lateinit var model: ModelFacade
			
			«FOR sensor: sensorList»	private lateinit var «sensor.toLowerCase»SensorValue : TextView
			«IF sensor.toLowerCase == 'step_counter'»	val permissionRequestCode = 100
				val permissionGranted = PackageManager.PERMISSION_GRANTED
				val activityPermission = Manifest.permission.ACTIVITY_RECOGNITION
			«ENDIF»
			«ENDFOR»
			
				private lateinit var buttonStart : Button
				private lateinit var buttonStop : Button
				private var start = true
			
				companion object {
					fun newInstance(c: Context): «fragmentName» {
						val fragment = «fragmentName»()
						val args = Bundle()
						fragment.arguments = args
						fragment.myContext = c
						return fragment
					}
				}
			
				override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
					root = inflater.inflate(R.layout.«screen», container, false)
					super.onViewCreated(root, savedInstanceState)
			
					model = ModelFacade.getInstance(myContext)
					model.setHandler()
			
					//UI components declaration
			«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue  = root.findViewById(R.id.«sensor.toLowerCase»SensorValue)
			«ENDFOR»
			
					buttonStart = root.findViewById(R.id.buttonStart)
					buttonStart.setOnClickListener(this)
			
					buttonStop = root.findViewById(R.id.buttonStop)
					buttonStop.setOnClickListener(this)
					
			«IF sensorList.contains('STEP_COUNTER')»		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACTIVITY_RECOGNITION) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), permissionRequestCode)
					}
			«ENDIF»
						
					return root
				}
				
			«IF sensorList.contains('STEP_COUNTER')»	override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_CANCELED) {
							Toast.makeText(requireContext(), "Steps can't count!", Toast.LENGTH_SHORT).show()
					}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PermissionChecker.checkSelfPermission(
						requireContext(),
						activityPermission
					) == permissionGranted
					else return true
			
				}
			
				private fun requestactivityPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(activityPermission), permissionRequestCode)
					}
				}
			«ENDIF»
			
				override fun onClick(v: View?) {
			
					when (v?.id) {
						R.id.buttonStart-> {
			«IF sensorList.contains('STEP_COUNTER')»				requestactivityPermission()
			«ENDIF»
							start()
						}
						R.id.buttonStop-> {
							stop()
						}
					}
				}
			
				private fun start () {
			«IF sensorList.contains('STEP_COUNTER')»		if(!isPermissionGranted()){
						requestactivityPermission()
						return
					}
			«ENDIF»
					model.startSensors()
					start = true
			
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
						while (start) {
						delay(100)
					«FOR sensor: sensorList»				«sensor.toLowerCase»SensorValue.text = model.listSensors().get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»()
					«ENDFOR»
						}
				    }
				}
			
				private fun stop () {
					start = false
					model.stopSensors()
			«FOR sensor: sensorList»		«sensor.toLowerCase»SensorValue.text = ""
			«ENDFOR»
				}
			}
	'''
	else if (usecaseTask.contains('circleProgressBar')) 
	'''
		package com.example.«appName»
			
		import android.os.Bundle
		import android.widget.*
		import android.view.View
		import android.view.ViewGroup
		import android.view.LayoutInflater
		import android.content.Context
		import android.util.Log
		import android.view.inputmethod.InputMethodManager
		import androidx.fragment.app.Fragment
		import com.example.«appName».* 
		import java.lang.Exception
	
		class «fragmentName» : Fragment(), View.OnClickListener «IF !spinnerUsecaseList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
			private lateinit var root: View
			private lateinit var myContext: Context
			private lateinit var model: ModelFacade
					
			private lateinit var «useCaseName»Bean: «useCaseName.toFirstUpper»Bean
			
			private lateinit var «useCaseName»: Button
			private lateinit var cancel«useCaseName.toFirstUpper»: Button
			private lateinit var «useCaseName.toFirstLower»Result: TextView

			private lateinit var progressBar: ProgressBar
			private lateinit var percentProgressBar: TextView
		
		«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	private lateinit var «element.extendby.name.toFirstLower»Bean: «element.extendby.name.toFirstUpper»Bean
			private lateinit var «element.extendby.name.toFirstLower»: Button
			private lateinit var cancel«element.extendby.name.toFirstUpper»: Button
			private lateinit var «element.extendby.name.toFirstLower»Result: TextView
			
		«ENDIF»«ENDFOR»
		«FOR e: uiParameterList»	«e»
		«ENDFOR»
				  		
		    companion object {
		        fun newInstance(c: Context): «fragmentName» {
		            val fragment = «fragmentName»()
		            val args = Bundle()
		            fragment.arguments = args
		            fragment.myContext = c
		            return fragment
		        }
		    }
		
		override fun onCreate(savedInstanceState: Bundle?) {
		    super.onCreate(savedInstanceState)
		}
		
		override fun onResume() {
		    super.onResume()
		}
		
		override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
		    model = ModelFacade.getInstance(myContext)
		        
	«FOR element: uiElementsList2»«IF element.contains("Spinner = root.findViewById(R.id.") || element.contains("Adapter = ArrayAdapter(myContext, android.R.layout.simple_spinner_item, ")»«IF !typed2»«FOR e: suspendList»«e»«ENDFOR»«changeTyped2(typed2)»«ENDIF»«ELSE»		«element»«ENDIF»
	«ENDFOR»
		
				«useCaseName.toFirstLower»Result = root.findViewById(R.id.«useCaseName.toFirstLower»Result)
				«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean(myContext)
	
		        «useCaseName» = root.findViewById(R.id.«useCaseName»OK)
		        «useCaseName».setOnClickListener(this)
			
		        cancel«useCaseName.toFirstUpper» = root.findViewById(R.id.«useCaseName»Cancel)
		        cancel«useCaseName.toFirstUpper».setOnClickListener(this)
		        
		«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	    «element.extendby.name.toFirstLower»Result = root.findViewById(R.id.«element.extendby.name»Result)
				
				«element.extendby.name.toFirstLower»Bean = «element.extendby.name.toFirstUpper»Bean(myContext)
		
			    «element.extendby.name.toFirstLower» = root.findViewById(R.id.«element.extendby.name»OK)
			    «element.extendby.name.toFirstLower».setOnClickListener(this)
				
			    cancel«element.extendby.name.toFirstUpper» = root.findViewById(R.id.«element.extendby.name»Cancel)
			    cancel«element.extendby.name.toFirstUpper».setOnClickListener(this)
			        
		«ENDIF»
		«ENDFOR»
				progressBar = root.findViewById(R.id.progressBar)
				percentProgressBar = root.findViewById(R.id.percentProgressBar)
					
			    return root
			}
		
			override fun onClick(v: View?) {
		        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
		        try {
		            if (v != null) {
		                imm.hideSoftInputFromWindow(v?.windowToken, 0)
		            }
		        } catch (e: Exception) {
		        	 e.message
		        }
		
				when (v?.id) {
					
					R.id.«useCaseName»OK-> {
						 «useCaseName»OK()
					}
					R.id.«useCaseName»Cancel-> {
						 «useCaseName»Cancel()
					}
					
		«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»			R.id.«element.extendby.name»OK-> {
						 «element.extendby.name»OK()
					}
					R.id.«element.extendby.name»Cancel-> {
						 «element.extendby.name»Cancel()
					}
		«ENDIF»
		«ENDFOR»
				}
				
			}
			
		private fun «useCaseName»OK () {
	«FOR element: usecase.params»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»
	«ENDFOR»
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»«ENDIF»
	«ENDFOR»

	«FOR element: uiList»«IF element.contains(useCaseName)»«element»
	«ENDIF»«ENDFOR»
	
			    if («useCaseName»Bean.is«useCaseName.toFirstUpper»Error()) {
			       Log.w(javaClass.name, «useCaseName»Bean.errors())
			       Toast.makeText(myContext, "Errors: " + «useCaseName»Bean.errors(), Toast.LENGTH_LONG).show()
			    } else {
			       «useCaseName»Result.text = «useCaseName»Bean.«useCaseName»().toString()
			       progressBar(«useCaseName»Bean.«useCaseName»())
			       Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
			    }
			}
			
		private fun «useCaseName»Cancel () {
			 «useCaseName»Bean.resetData()
			 «useCaseName»Result.text = ""
	«FOR element: uiDeleteList»		«element»
	«ENDFOR»
		
		}
			
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	  private fun «element.extendby.name»OK () {
	«FOR e: uiList»«IF e.contains(element.extendby.name)»		«e»
				«ENDIF»«ENDFOR»
				
				if («element.extendby.name»Bean.is«element.extendby.name.toFirstUpper»Error()) {
				    Log.w(javaClass.name, «element.extendby.name»Bean.errors())
				    Toast.makeText(myContext, "Errors: " + «element.extendby.name»Bean.errors(), Toast.LENGTH_LONG).show()
				 } else {
				    «element.extendby.name»Result.text = «element.extendby.name»Bean.«element.extendby.name»()
				    Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
				 }
			 }
			 
		private fun «element.extendby.name»Cancel () {
			 «element.extendby.name»Bean.resetData()
			 «element.extendby.name»Result.text = ""
	«FOR e: uiDeleteList»	 		    «e»
	«ENDFOR»
		}
	«ENDIF»
	«ENDFOR»
	
	«IF !spinnerUsecaseList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
	«FOR s: spinnerUsecaseList»
			 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
			 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
			 	        }
	«ENDFOR»
			 	    }
			 	
		override fun onNothingSelected(parent: AdapterView<*>) {
			//onNothingSelected
		}
	«ENDIF»
	
	    private fun progressBar(result: «usecase.type.get») {
	        progressBar.progress = result.toInt()
	        percentProgressBar.text = String.format("%.2f", result) + "%"
	    }
	    
	}
		
	'''
	else 
	'''	
	package com.example.«appName»
		
	import android.os.Bundle
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.content.Context
	import android.util.Log
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	«FOR item: usecase.params»«IF item.type.ref instanceof Class»«IF classPreference != item.type.ref.get.toString.toFirstUpper && !written5»«IF item.type instanceof Collection»«change4(written5)»import androidx.lifecycle.lifecycleScope«ENDIF»«ENDIF»«ENDIF»«ENDFOR»
	import java.lang.Exception

	class «fragmentName» : Fragment(), View.OnClickListener «IF !spinnerUsecaseList.isEmpty», AdapterView.OnItemSelectedListener«ENDIF» {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
				
		private lateinit var «useCaseName»Bean: «useCaseName.toFirstUpper»Bean
		
		private lateinit var «useCaseName»: Button
		private lateinit var cancel«useCaseName.toFirstUpper»: Button
		private lateinit var «useCaseName.toFirstLower»Result: TextView

	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	private lateinit var «element.extendby.name.toFirstLower»Bean: «element.extendby.name.toFirstUpper»Bean
		private lateinit var «element.extendby.name.toFirstLower»: Button
		private lateinit var cancel«element.extendby.name.toFirstUpper»: Button
		private lateinit var «element.extendby.name.toFirstLower»Result: TextView
		
	«ENDIF»«ENDFOR»
	«FOR e: uiParameterList»	«e»
	«ENDFOR»
			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	        
	«FOR element: uiElementsList2»«IF element.contains("Spinner = root.findViewById(R.id.") || element.contains("Adapter = ArrayAdapter(myContext, android.R.layout.simple_spinner_item, ")»«IF !typed3»«FOR e: suspendList»«e»«ENDFOR»«changeTyped3(typed3)»«ENDIF»«ELSE»		«element»«ENDIF»
	«ENDFOR»
	
			«useCaseName.toFirstLower»Result = root.findViewById(R.id.«useCaseName.toFirstLower»Result)
			«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean(myContext)

	        «useCaseName» = root.findViewById(R.id.«useCaseName»OK)
	        «useCaseName».setOnClickListener(this)
		
	        cancel«useCaseName.toFirstUpper» = root.findViewById(R.id.«useCaseName»Cancel)
	        cancel«useCaseName.toFirstUpper».setOnClickListener(this)
	        
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	    «element.extendby.name.toFirstLower»Result = root.findViewById(R.id.«element.extendby.name»Result)
			
			«element.extendby.name.toFirstLower»Bean = «element.extendby.name.toFirstUpper»Bean(myContext)
	
		    «element.extendby.name.toFirstLower» = root.findViewById(R.id.«element.extendby.name»OK)
		    «element.extendby.name.toFirstLower».setOnClickListener(this)
			
		    cancel«element.extendby.name.toFirstUpper» = root.findViewById(R.id.«element.extendby.name»Cancel)
		    cancel«element.extendby.name.toFirstUpper».setOnClickListener(this)
		        
	«ENDIF»
	«ENDFOR»
				
		    return root
		}
	
		override fun onClick(v: View?) {
	        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
	        try {
	            if (v != null) {
	                imm.hideSoftInputFromWindow(v?.windowToken, 0)
	            }
	        } catch (e: Exception) {
	        	 e.message
	        }
	
			when (v?.id) {
				
				R.id.«useCaseName»OK-> {
					 «useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					 «useCaseName»Cancel()
				}
				
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»			R.id.«element.extendby.name»OK-> {
					 «element.extendby.name»OK()
				}
				R.id.«element.extendby.name»Cancel-> {
					 «element.extendby.name»Cancel()
				}
	«ENDIF»
	«ENDFOR»
			}
			
		}
		
		private fun «useCaseName»OK () {
	«FOR element: usecase.params»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»
	«ENDFOR»
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»«IF element.type instanceof DataType»    «element.name»Data = «element.name»TextField.text.toString()«ENDIF»«ENDIF»
	«ENDFOR»
			«FOR element: uiList»«IF element.contains(useCaseName)»		«element»
			«ENDIF»«ENDFOR»
	«FOR item: usecase.params»«IF item.type.ref instanceof Class»«IF classPreference != item.type.ref.get.toString.toFirstUpper && !written3»«IF item.type instanceof Collection»«change2(written3)»    viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	«ENDIF»«ENDIF»«ENDIF»«ENDFOR»
		    if («useCaseName»Bean.is«useCaseName.toFirstUpper»Error()) {
		       Log.w(javaClass.name, «useCaseName»Bean.errors())
		       Toast.makeText(myContext, "Errors: " + «useCaseName»Bean.errors(), Toast.LENGTH_LONG).show()
		    } else {
		       «useCaseName»Result.text = «useCaseName»Bean.«useCaseName»().toString()
		       Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
		    }
	«FOR item: usecase.params»«IF item.type.ref instanceof Class»«IF classPreference != item.type.ref.get.toString.toFirstUpper && !written4»«IF item.type instanceof Collection»«change3(written4)»    }	«ENDIF»«ENDIF»«ENDIF»«ENDFOR»
		}
		
		private fun «useCaseName»Cancel () {
		    «useCaseName»Bean.resetData()
		    «useCaseName»Result.text = ""
	«FOR element: uiDeleteList»		«element»
	«ENDFOR»
	
		}
		
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof ExtendedBy»	  private fun «element.extendby.name»OK () {
			«FOR e: uiList»«IF e.contains(element.extendby.name)»		«e»
			«ENDIF»«ENDFOR»
			
			if («element.extendby.name»Bean.is«element.extendby.name.toFirstUpper»Error()) {
			    Log.w(javaClass.name, «element.extendby.name»Bean.errors())
			    Toast.makeText(myContext, "Errors: " + «element.extendby.name»Bean.errors(), Toast.LENGTH_LONG).show()
			 } else {
			    «element.extendby.name»Result.text = «element.extendby.name»Bean.«element.extendby.name»()
			    Toast.makeText(myContext, "done!", Toast.LENGTH_LONG).show()
			 }
		 }
		 
		 	private fun «element.extendby.name»Cancel () {
		 		    «element.extendby.name»Bean.resetData()
		 		    «element.extendby.name»Result.text = ""
	«FOR e: uiDeleteList»	 		    «e»
		 	«ENDFOR»
		 		}
	«ENDIF»
	«ENDFOR»
	
	«printSpinner(spinnerUsecaseList)»
	
	}
	'''
	} 


	def printSpinner(List<String> spinnerUsecaseList) {
	'''	«IF !spinnerUsecaseList.isEmpty»    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			 	«FOR s: spinnerUsecaseList»
			 	        if (parent === «s.substring(0,s.indexOf('@'))»Spinner) {
			 	            «s.substring(0,s.indexOf('@'))»Data = «s.substring(0,s.indexOf('@'))»ListItems[position]
			 	        }
				«ENDFOR»
			 	    }
			 	
			 	    override fun onNothingSelected(parent: AdapterView<*>) {
			 	    	//onNothingSelected
			 	    }
			«ENDIF»
	'''
}

/**
 *    
 * Enumeration
 * 
 */

	def String generateEnumerationClassKotlin(Enumeration enumeration, String appName) {
		'''
		package com.example.«appName»
		
		enum class «enumeration.name.toFirstUpper» { 
			 «FOR literal : enumeration.literals SEPARATOR ', '»«literal.generateEnumerationLiteralKotlin»«ENDFOR»
		}
		'''
	}
	
/**
 *    
 * EnumerationLiteral
 * 
 */
	
	def generateEnumerationLiteralKotlin(EnumLiteral el)
		'''«el.name»'''
	
/**
 *    
 * Class (Entity)
 * 
 */	
		
	def String generateClassKotlin(Class classes, List<String> classParameterList, String id, List<String> classNameCloud, List<String> featurePersistentClassName, String appName, List<String> featureClassName, List<String> idList) {
	var className = classes.name.toFirstUpper
	contansOnListFragmentInteractionListener.clear
	'''
	package com.example.«appName»
	
	import java.util.HashMap
	
	class «className» {
	
	    init {
	        «className.toFirstLower»AllInstances.add(this)
	    }
	
	    companion object {
	        var «className.toFirstLower»AllInstances = ArrayList<«className»>()
	        fun create«className»(): «className» {
	            return «className»()
	        }
	        
	        var «className.toFirstLower»Index: HashMap<String, «className»> = HashMap<String, «className»>()
	        
	        fun createByPK«className»(idx: «getIDType(id, idList)»): «className» {
	            var result: «className»? = «className.toFirstLower»Index[idx]
	            if (result != null) { return result }
	                  result = «className»()
	                  «className.toFirstLower»Index.put(idx,result)
	                  result.«id» = idx
	                  return result
	        }
	        
			fun kill«className»(idx: «getIDType(id, idList)»?) {
	            val rem = «className.toFirstLower»Index[idx] ?: return
	            val remd = ArrayList<«className»>()
	            remd.add(rem)
	            «className.toFirstLower»Index.remove(idx)
	            «className.toFirstLower»AllInstances.removeAll(remd)
	        }        
	    }
	
«««***classBodyElement Attributes and OperationDeclarations***
	«FOR body : classes.classBodyElement»«body.generateClassBody»«ENDFOR»
	«IF featureClassName.length > 2»
		«IF className == featureClassName.get(0)»    var «featureClassName.get(2).toFirstLower» : «featureClassName.get(1).toFirstUpper»? = null
		«ELSEIF className == featureClassName.get(1)»    var «featureClassName.get(0).toFirstLower»s = ArrayList<«featureClassName.get(0).toFirstUpper»>()
		«ENDIF»
	«ENDIF»
	
	}
	'''	
	}
	
/**
 *    
 * Bean Class (Entity)
 * 
 */	
	
	def String generateBeanClassKotlin(Class c, List<String> classParameterList, String id, String appName, List<String> baseList, List<String> featureClassName, List<String> idList, List<String> featureUsecaseName, List<String> searchBy, List<String> usecaseTaskList, List<String> classNameCloud, List<String> derivedList, List<String> enumerationList) {
	var className = c.name.toFirstUpper
	date = false
	'''
	package com.example.«appName»
	
	import android.content.Context
«««	import java.lang.Exception
	«FOR att : classParameterList»«IF att.substring(att.indexOf('.')+1) == 'Date'»import java.util.regex.Pattern«ENDIF»
	«ENDFOR»
	
	class «className»Bean(c: Context) {
	
	    private var model: ModelFacade = ModelFacade.getInstance(c)
	
	«FOR att : classParameterList»    private var «att.substring(0,att.indexOf('.'))» = ""
	«IF id != att.substring(0,att.indexOf('.')) && att.substring(att.indexOf('.')+1) != 'String' && att.substring(att.indexOf('.')+1) != 'Bitmap' && att.substring(att.indexOf('.')+1) != 'Date' && getValueofDataType(att.substring(att.indexOf('.')+1).toString) != ''»    private var d«att.substring(0,att.indexOf('.'))»«IF getValueofDataType(att.substring(att.indexOf('.')+1)) == '' » = ""«ELSE» = «getValueofDataType(att.substring(att.indexOf('.')+1))»«ENDIF»«ENDIF»
	«IF att.substring(att.indexOf('.')+1) == 'Date' && !date»«checkDate(date)»«ENDIF»
	«ENDFOR»
	«IF featureClassName.length > 2»
		«IF className == featureClassName.get(1)»    private var «getID(featureClassName.get(0), idList)» = «getValueofDataType(getIDType(getID(featureClassName.get(0), idList), idList))»
		«ENDIF»
	«ENDIF»
	
	    private var errors = ArrayList<String>()
	    private var checkParameter = " is not exist"
	    private var checkEmpty = " cannot be empty"
	
	«FOR att: classParameterList»    fun set«att.substring(0,att.indexOf('.')).toFirstUpper»(«att.substring(0,att.indexOf('.'))»x: String) {
		 «att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))»x
	    }
	    
	«ENDFOR»
	
	«IF featureClassName.length > 2»
	«IF className == featureClassName.get(1)»    fun set«getID(featureClassName.get(0), idList).toFirstUpper»(«getID(featureClassName.get(0), idList)»x : String) {
		«getID(featureClassName.get(0), idList)» = «getID(featureClassName.get(0), idList)»x
	    }
	«ENDIF»
	«ENDIF»
	
	    fun resetData() {
	    	//resetData
	«FOR att: classParameterList»	  «att.substring(0,att.indexOf('.'))» = ""
	«ENDFOR»
	    }
	    
 	 «FOR i : 0..usecaseTaskList.length-1»
 	 «IF i+1 < usecaseTaskList.length && usecaseTaskList.get(i).substring(usecaseTaskList.get(i).indexOf('.')+1) == usecaseTaskList.get(i+1).substring(usecaseTaskList.get(i+1).indexOf('.')+1)»
  	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == className || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == className»
	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'create' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'create' || usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'createProfile' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'createProfile'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	 errors.clear()
	 	        
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	  d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	} catch (e: Exception) {
	  errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	}
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
	}
	else {
	 	  errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	}
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
}
	 else {
	 	  errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 }
«ENDIF»«ENDIF»
«ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 	    
	 	    fun create«className»() {
	 	        model.create«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'edit' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'edit'»     fun edit«className»() {
	 		     model.edit«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 		     resetData()
	 		 }
	 		       
	 		 fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	 	        
	 	        errors.clear()
	 			
	 			if (!all«className»«id»s.contains(«id»)) {
	 				errors.add(«id» + checkParameter)
	 		    }
			«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	        } catch (e: Exception) {
	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	        }
	        «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	        	//validate
	        }
	         else {
	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	         }
	        «ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	        	//validateDate
	        }
	                else {
	                    errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	                }
	        «ENDIF»«ENDIF»
	        «ENDFOR»

	«FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'list' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'list'»    fun isList«className»Error(): Boolean {
	 	        errors.clear()
	 	        //if statement
	 	        return errors.size > 0
	 	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'delete' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'delete'»	    fun delete«className»() {
	 	        model.delete«className»(«id»)
	 	        resetData()
	 	    }
	 	    
	 	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	 	         errors.clear()
	 			 if (!all«className»«id»s.contains(«id»)) {
	 			    errors.add(«id» + checkParameter)
	 	         }
	 	         return errors.size > 0
	 		}    
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'CRUD' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'CRUD'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	        errors.clear()
	 	        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	        } catch (e: Exception) {
	 	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	        }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	//validate
	 }
	 	         else {
	 	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	         }
	«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
		//validateDate
	}
	 	         else {
	 	               errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	         }
	 	        «ENDIF»«ENDIF»
	 	        «ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»		«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 	    
	 	    fun create«className»() {
	 	        model.create«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 	   
     fun edit«className»() {
		     model.edit«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
		     resetData()
		 }
		       
		 fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	        
	        errors.clear()
			
			if (!all«className»«id»s.contains(«id»)) {
				errors.add(«id» + checkParameter)
		    }
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	        } catch (e: Exception) {
	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	        }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
}
	         else {
	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	         }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
}
	                else {
	                    errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	                }
	        «ENDIF»«ENDIF»
	        «ENDFOR»

«FOR body : c.classBodyElement»«IF body instanceof Invariant»		«body.generateClassBody»«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }
	        
	    fun delete«className»() {
	        model.delete«className»(«id»)
	        resetData()
	    }
	    
	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	         errors.clear()
			 if (!all«className»«id»s.contains(«id»)) {
			    errors.add(«id» + checkParameter)
	         }
	         return errors.size > 0
		}    
	 «ENDIF»«ENDIF»
	 «ENDIF»
	 «ENDFOR»

	«FOR par : searchBy»«IF par.substring(par.indexOf('.')+1) == className»   	fun isSearch«className»Error(all«className»«par.substring(0,par.indexOf('.'))»s: List<String>): Boolean {
	        errors.clear()
	        if (!all«className»«par.substring(0,par.indexOf('.'))»s.contains(«par.substring(0,par.indexOf('.'))»)) {
	            errors.add(«par.substring(0,par.indexOf('.'))» + checkParameter)
	        }
	        return errors.size > 0
    }
    
	«ENDIF»«ENDFOR»		fun isSearch«className»IdError(all«className»Ids: List<String>): Boolean {
    	   errors.clear()
   	       if (!all«className»Ids.contains(«id»)) {
    	       errors.add(«id»  + checkParameter)
    	   }
           return errors.size > 0
    }
	
	    fun errors(): String {
	        return errors.toString()
	    }
	
	«IF featureClassName.length > 2 && className == featureClassName.get(1)»
	«FOR feature : featureUsecaseName»   fun is«feature.toFirstUpper»Error(): Boolean {
	        errors.clear()
	«IF feature .contains('remove')»        if («id» != "" && «id» != "Null") {
	        		   //ok
	        } else 
	          errors.add("«id» cannot be empty or already null")
	«ELSE»        if («id» != "" ) {
		        		   //ok
		        } else 
		          errors.add("«id»" + checkEmpty)
	«ENDIF» 
	        
	        if ( «getID(featureClassName.get(0), idList)» != "") {
	        		   //ok
	        } else
	          errors.add("«getID(featureClassName.get(0), idList)»" + checkEmpty)
	        return errors.size > 0
	    }
	
	    fun «feature»() {
	         model.«feature»(«id», «getID(featureClassName.get(0), idList)»)
	         resetData()
	    }
	    
	«ENDFOR» 
	«ENDIF» 

	«IF date»
	 private fun validateDate(date: String): Boolean {
	        val regex = "^(1[0-9]|0[1-9]|3[0-1]|2[1-9])-(0[1-9]|1[0-2])-[0-9]{4}$"
	        val matcher = Pattern.compile(regex).matcher(date)
	        return if (matcher.matches()) {
	            matcher.reset()
	            if (matcher.find()) {
	                val dateDetails = date.split("-")
	                val day: String = dateDetails[1]
	                val month: String = dateDetails[0]
	                val year: String = dateDetails[2]
	                if (validateMonthWithMaxDate(day, month)) {
	                    false
	                } else if (isFebruaryMonth(month)) {
	                    if (isLeapYear(year)) {
	                        leapYearWith29Date(day)
	                    } else {
	                        notLeapYearFebruary(day)
	                    }
	                } else {
	                    true
	                }
	            } else {
	                false
	            }
	        } else {
	            false
	        }
	    }
	
	    private fun validateMonthWithMaxDate(day: String, month: String): Boolean = day == "31" && (month == "11" || month == "04" || month == "06" || month == "09")
	    private fun isFebruaryMonth(month: String): Boolean = month == "02"
	    private fun isLeapYear(year: String): Boolean = year.toInt() % 4 == 0
	    private fun leapYearWith29Date(day: String): Boolean = !(day == "30" || day == "31")
	    private fun notLeapYearFebruary(day: String): Boolean = !(day == "29" || day == "30" || day == "31")
	«ENDIF»
	
	}
	
	'''	
	}
	
/**
 *    
 * Bean Class (Entity) Room with create profile
 * 
 */	
	
	def String generateBeanClassKotlinRoom(Class c, List<String> classParameterList, String id, String appName, List<String> baseList, List<String> featureClassName, List<String> idList, List<String> featureUsecaseName, List<String> searchBy, List<String> usecaseTaskList, List<String> classNameCloud, List<String> derivedList, List<String> enumerationList) {
	var className = c.name.toFirstUpper
	date = false
	'''
	package com.example.«appName»
	
	import android.content.Context
«««	import java.lang.Exception
	«FOR att : classParameterList»«IF att.substring(att.indexOf('.')+1) == 'Date'»import java.util.regex.Pattern«ENDIF»
	«ENDFOR»
	
	class «className»Bean(c: Context) {
	
	    private var model: ModelFacade = ModelFacade.getInstance(c)
	
	«FOR att : classParameterList»    private var «att.substring(0,att.indexOf('.'))» = ""
	«IF id != att.substring(0,att.indexOf('.')) && att.substring(att.indexOf('.')+1) != 'String' && att.substring(att.indexOf('.')+1) != 'Bitmap' && att.substring(att.indexOf('.')+1) != 'Date' && getValueofDataType(att.substring(att.indexOf('.')+1).toString) != ''»    private var d«att.substring(0,att.indexOf('.'))»«IF getValueofDataType(att.substring(att.indexOf('.')+1)) == '' » = ""«ELSE» = «getValueofDataType(att.substring(att.indexOf('.')+1))»«ENDIF»«ENDIF»
	«IF att.substring(att.indexOf('.')+1) == 'Date' && !date»«checkDate(date)»«ENDIF»
	«ENDFOR»
	«IF featureClassName.length > 2»
		«IF className == featureClassName.get(1)»    private var «getID(featureClassName.get(0), idList)» = «getValueofDataType(getIDType(getID(featureClassName.get(0), idList), idList))»
		«ENDIF»
	«ENDIF»
	
	    private var errors = ArrayList<String>()
	    private var checkParameter = " is not exist"
	    private var checkEmpty = " cannot be empty"
	
	«FOR att: classParameterList»    fun set«att.substring(0,att.indexOf('.')).toFirstUpper»(«att.substring(0,att.indexOf('.'))»x: String) {
		 «att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))»x
	    }
	    
	«ENDFOR»
	
	«IF featureClassName.length > 2»
	«IF className == featureClassName.get(1)»    fun set«getID(featureClassName.get(0), idList).toFirstUpper»(«getID(featureClassName.get(0), idList)»x : String) {
		«getID(featureClassName.get(0), idList)» = «getID(featureClassName.get(0), idList)»x
	    }
	«ENDIF»
	«ENDIF»
	
	    fun resetData() {
	    	//resetData
	«FOR att: classParameterList»	  «att.substring(0,att.indexOf('.'))» = ""
	«ENDFOR»
	    }
	    
 	 «FOR i : 0..usecaseTaskList.length-1»
 	 «IF i+1 < usecaseTaskList.length && usecaseTaskList.get(i).substring(usecaseTaskList.get(i).indexOf('.')+1) == usecaseTaskList.get(i+1).substring(usecaseTaskList.get(i+1).indexOf('.')+1)»
  	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == className || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == className»
	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'create' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'create' || usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'createProfile' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'createProfile'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	 errors.clear()
	 	        
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	  d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	} catch (e: Exception) {
	  errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	}
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
}
	else {
	 	  errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	}
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
}
	 else {
	 	  errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 }
«ENDIF»«ENDIF»
«ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 	    
	 	    fun create«className»() {
	 	        model.create«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'edit' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'edit'»     fun edit«className»() {
	 		     model.edit«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 		     resetData()
	 		 }
	 		       
	 		 fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	 	        
	 	        errors.clear()
	 			
	 			if (!all«className»«id»s.contains(«id»)) {
	 				errors.add(«id» + checkParameter)
	 		    }
			«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	        } catch (e: Exception) {
	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	        }
	        «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	        	//validate
	        }
	         else {
	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	         }
	        «ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	        	//validateDate
	        }
	                else {
	                    errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	                }
	        «ENDIF»«ENDIF»
	        «ENDFOR»

	«FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'list' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'list'»    fun isList«className»Error(): Boolean {
	 	        errors.clear()
	 	        //if statement
	 	        return errors.size > 0
	 	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'delete' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'delete'»	    fun delete«className»() {
	 	        model.delete«className»(«id»)
	 	        resetData()
	 	    }
	 	    
	 	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	 	         errors.clear()
	 			 if (!all«className»«id»s.contains(«id»)) {
	 			    errors.add(«id» + checkParameter)
	 	         }
	 	         return errors.size > 0
	 		}    
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'CRUD' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'CRUD'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	        errors.clear()
	 	        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	        } catch (e: Exception) {
	 	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	        }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	//validate
	 }
	 	         else {
	 	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	         }
	«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
		//validateDate
	}
	 	         else {
	 	               errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	         }
	 	        «ENDIF»«ENDIF»
	 	        «ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»		«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 	    
	 	    fun create«className»() {
	 	        model.create«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 	   
     fun edit«className»() {
		     model.edit«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
		     resetData()
		 }
		       
		 fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	        
	        errors.clear()
			
			if (!all«className»«id»s.contains(«id»)) {
				errors.add(«id» + checkParameter)
		    }
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	        } catch (e: Exception) {
	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	        }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
}
	         else {
	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	         }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
}
	                else {
	                    errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	                }
	        «ENDIF»«ENDIF»
	        «ENDFOR»

«FOR body : c.classBodyElement»«IF body instanceof Invariant»		«body.generateClassBody»«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }
	        
	    fun delete«className»() {
	        model.delete«className»(«id»)
	        resetData()
	    }
	    
	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	         errors.clear()
			 if (!all«className»«id»s.contains(«id»)) {
			    errors.add(«id» + checkParameter)
	         }
	         return errors.size > 0
		}    
	 «ENDIF»«ENDIF»
	 «ENDIF»
	 «ENDFOR»

	«FOR par : searchBy»«IF par.substring(par.indexOf('.')+1) == className»   	fun isSearch«className»Error(all«className»«par.substring(0,par.indexOf('.'))»s: List<String>): Boolean {
	        errors.clear()
	        if (!all«className»«par.substring(0,par.indexOf('.'))»s.contains(«par.substring(0,par.indexOf('.'))»)) {
	            errors.add(«par.substring(0,par.indexOf('.'))» + checkParameter)
	        }
	        return errors.size > 0
    }
    
	«ENDIF»«ENDFOR»		fun isSearch«className»IdError(all«className»Ids: List<String>): Boolean {
    	   errors.clear()
   	       if (!all«className»Ids.contains(«id»)) {
    	       errors.add(«id» + checkParameter)
    	   }
           return errors.size > 0
    }
	
	    fun errors(): String {
	        return errors.toString()
	    }
	
	«IF featureClassName.length > 2 && className == featureClassName.get(1)»
	«FOR feature : featureUsecaseName»   fun is«feature.toFirstUpper»Error(): Boolean {
	        errors.clear()
	«IF feature .contains('remove')»        if («id» != "" && «id» != "Null") {
	        		   //ok
	        } else 
	          errors.add("«id» cannot be empty or already null")
	«ELSE»        if («id» != "" ) {
		        		   //ok
		        } else 
		          errors.add("«id»" + checkEmpty)
	«ENDIF» 
	        
	        if ( «getID(featureClassName.get(0), idList)» != "") {
	        		   //ok
	        } else
	          errors.add("«getID(featureClassName.get(0), idList)»" + checkEmpty)
	        return errors.size > 0
	    }
	
	    «IF !classNameCloud.contains(featureClassName.get(0))»suspend«ENDIF» fun «feature»() {
	         model.«feature»(«id», «getID(featureClassName.get(0), idList)»)
	         resetData()
	    }
	    
	«ENDFOR» 
	«ENDIF» 

	«IF date»
	 private fun validateDate(date: String): Boolean {
	        val regex = "^(1[0-9]|0[1-9]|3[0-1]|2[1-9])-(0[1-9]|1[0-2])-[0-9]{4}$"
	        val matcher = Pattern.compile(regex).matcher(date)
	        return if (matcher.matches()) {
	            matcher.reset()
	            if (matcher.find()) {
	                val dateDetails = date.split("-")
	                val day: String = dateDetails[1]
	                val month: String = dateDetails[0]
	                val year: String = dateDetails[2]
	                if (validateMonthWithMaxDate(day, month)) {
	                    false
	                } else if (isFebruaryMonth(month)) {
	                    if (isLeapYear(year)) {
	                        leapYearWith29Date(day)
	                    } else {
	                        notLeapYearFebruary(day)
	                    }
	                } else {
	                    true
	                }
	            } else {
	                false
	            }
	        } else {
	            false
	        }
	    }
	
	    private fun validateMonthWithMaxDate(day: String, month: String): Boolean = day == "31" && (month == "11" || month == "04" || month == "06" || month == "09")
	    private fun isFebruaryMonth(month: String): Boolean = month == "02"
	    private fun isLeapYear(year: String): Boolean = year.toInt() % 4 == 0
	    private fun leapYearWith29Date(day: String): Boolean = !(day == "30" || day == "31")
	    private fun notLeapYearFebruary(day: String): Boolean = !(day == "29" || day == "30" || day == "31")
	«ENDIF»
	
	}
	
	'''	
	}
	
/**
 *    
 * Bean Class (Room)2
 * 
 */	
	
	def String generateBeanRoomClassKotlin2(Class c, List<String> classParameterList, String id, String appName, List<String> baseList, List<String> featureClassName, List<String> idList, List<String> featureUsecaseName, List<String> searchBy, List<String> usecaseTaskList, List<String> classNameCloud, List<String> derivedList, List<String> enumerationList) {
	var className = c.name.toFirstUpper
	date = false
	'''
	package com.example.«appName»
	
	import android.content.Context
«««	import java.lang.Exception
	«FOR att : classParameterList»«IF att.substring(att.indexOf('.')+1) == 'Date'»import java.util.regex.Pattern«ENDIF»
	«ENDFOR»
	
	class «className»Bean(c: Context) {
	
	    private var model: ModelFacade = ModelFacade.getInstance(c)
	
	«FOR att : classParameterList»    private var «att.substring(0,att.indexOf('.'))» = ""
	«IF id != att.substring(0,att.indexOf('.')) && att.substring(att.indexOf('.')+1) != 'String' && att.substring(att.indexOf('.')+1) != 'Bitmap' && att.substring(att.indexOf('.')+1) != 'Date' && getValueofDataType(att.substring(att.indexOf('.')+1).toString) != ''»    private var d«att.substring(0,att.indexOf('.'))»«IF getValueofDataType(att.substring(att.indexOf('.')+1)) == '' » : String = «FOR enumeration: enumerationList»«IF enumeration.substring(0, enumeration.indexOf('.')) == att.substring(att.indexOf('.')+1)»"«enumeration.substring(enumeration.indexOf('.')+1)»"«ENDIF»«ENDFOR»«ELSE» = «getValueofDataType(att.substring(att.indexOf('.')+1))»«ENDIF»«ENDIF»
	«IF att.substring(att.indexOf('.')+1) == 'Date' && !date»«checkDate(date)»«ENDIF»
	«ENDFOR»
	«IF featureClassName.length > 2»
		«IF className == featureClassName.get(1)»    private var «getID(featureClassName.get(0), idList)» = «getValueofDataType(getIDType(getID(featureClassName.get(0), idList), idList))»
		«ENDIF»
	«ENDIF»
	
	    private var errors = ArrayList<String>()
	    private var checkParameter = " is not exist"
	    private var checkEmpty = " cannot be empty"
	
	«FOR att: classParameterList»    fun set«att.substring(0,att.indexOf('.')).toFirstUpper»(«att.substring(0,att.indexOf('.'))»x: String) {
		 «att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))»x
	    }
	    
	«ENDFOR»
	
	«IF featureClassName.length > 2»
	«IF className == featureClassName.get(1)»    fun set«getID(featureClassName.get(0), idList).toFirstUpper»(«getID(featureClassName.get(0), idList)»x : String) {
		«getID(featureClassName.get(0), idList)» = «getID(featureClassName.get(0), idList)»x
	    }
	«ENDIF»
	«ENDIF»
	
	    fun resetData() {
	    	//resetData
	«FOR att: classParameterList»	  «att.substring(0,att.indexOf('.'))» = ""
	«ENDFOR»
	    }
	    
 	 «FOR i : 0..usecaseTaskList.length-1»
 	 «IF i+1 < usecaseTaskList.length && usecaseTaskList.get(i).substring(usecaseTaskList.get(i).indexOf('.')+1) == usecaseTaskList.get(i+1).substring(usecaseTaskList.get(i+1).indexOf('.')+1)»
  	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == className || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == className»
	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'create' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'create' || usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'createProfile' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'createProfile'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	        errors.clear()
	 	        
	 «««	        if (model.all«className»«id.toFirstUpper»s().contains(«id»)) {
	 «««	            errors.add("Please use another «id»")
	 «««	        }
	 «««
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	  d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	} catch (e: Exception) {
	 	  errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	}
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
	}
	 else {
	 	  errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
	}
	 else {
	 	   errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 }
	 	        «ENDIF»«ENDIF»
	 	        «ENDFOR»
	 
	 	«FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 	«ENDFOR»
	 	        return errors.size > 0
	 	    }
	 	    
	 	    fun create«className»() {
	 	        model.create«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'edit' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'edit'»     fun edit«className»() {
	 		     model.edit«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 		     resetData()
	 		 }
	 		       
	 		 fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	 	        
	 	        errors.clear()
	 			
	 			if (!all«className»«id»s.contains(«id»)) {
	 				errors.add(«id» + checkParameter)
	 		    }
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	        } catch (e: Exception) {
	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	        }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
	}
	else {
	      errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	}
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
	}
	  else {
	        errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	  }
	        «ENDIF»«ENDIF»
	        «ENDFOR»

	«FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'list' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'list'»    fun isList«className»Error(): Boolean {
	 	        errors.clear()
	 	        //if statement
	 	        return errors.size > 0
	 	    }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'delete' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'delete'»	    fun delete«className»() {
	 	        model.delete«className»(«id»)
	 	        resetData()
	 	    }
	 	    
	 	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	 	         errors.clear()
	 			 if (!all«className»«id»s.contains(«id»)) {
	 			    errors.add(«id» + checkParameter)
	 	         }
	 	         return errors.size > 0
	 		}    
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'CRUD' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'CRUD'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	        errors.clear()
	 	        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	        } catch (e: Exception) {
	 	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	        }
	 	        «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	        	//validate
	 	        }
	 	         else {
	 	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	         }
	 	        «ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	 	        	//validateDate
	 	        }
	 	                else {
	 	                    errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	                }
	 	        «ENDIF»«ENDIF»
	 	        «ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»		«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 	    
	 	    fun create«className»() {
	 	        model.create«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 	   
     fun edit«className»() {
		     model.edit«className»(«className»VO(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'|| att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
		     resetData()
		 }
		       
		 fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	        
	        errors.clear()
			
			if (!all«className»«id»s.contains(«id»)) {
				errors.add(«id» + checkParameter)
		    }
«FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	        } catch (e: Exception) {
	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	        }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap'»          if («att.substring(0,att.indexOf('.'))» != "") {
	//validate
}
	         else {
	               errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	         }
«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	//validateDate
}
	    else {
	          errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	   }
	        «ENDIF»«ENDIF»
	        «ENDFOR»

«FOR body : c.classBodyElement»«IF body instanceof Invariant»		«body.generateClassBody»«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }
	        
	    fun delete«className»() {
	        model.delete«className»(«id»)
	        resetData()
	    }
	    
	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	         errors.clear()
			 if (!all«className»«id»s.contains(«id»)) {
			    errors.add(«id» + checkParameter)
	         }
	         return errors.size > 0
		}    
«ENDIF»«ENDIF»
	 «ENDIF»
	 «ENDFOR»

	«FOR par : searchBy»«IF par.substring(par.indexOf('.')+1) == className»   	fun isSearch«className»Error(all«className»«par.substring(0,par.indexOf('.'))»s: List<String>): Boolean {
		        errors.clear()
		        if (!all«className»«par.substring(0,par.indexOf('.'))»s.contains(«par.substring(0,par.indexOf('.'))»)) {
		            errors.add(«par.substring(0,par.indexOf('.'))» + checkParameter)
		        }
		        return errors.size > 0
	    }
	    
	«ENDIF»«ENDFOR»
	
		fun isSearch«className»IdError(all«className»Ids: List<String>): Boolean {
    	   errors.clear()
   	       if (!all«className»Ids.contains(«id»)) {
    	       errors.add(«id» + checkParameter)
    	   }
           return errors.size > 0
    	}
	
	    fun errors(): String {
	        return errors.toString()
	    }
	
	«IF featureClassName.length > 2 && className == featureClassName.get(1)»
	«FOR feature : featureUsecaseName»   fun is«feature.toFirstUpper»Error(): Boolean {
	        errors.clear()
	«IF feature .contains('remove')»        if («id» != "" && «id» != "Null") {
	        		   //ok
	        } else 
	          errors.add("«id» cannot be empty or already null")
	«ELSE»        if («id» != "" ) {
		        		   //ok
		        } else 
		          errors.add("«id»" + checkEmpty)
	«ENDIF» 
	        
	        if ( «getID(featureClassName.get(0), idList)» != "") {
	        		   //ok
	        } else
	          errors.add("«getID(featureClassName.get(0), idList)»" + checkEmpty)	        
	        return errors.size > 0
	    }
	
	«IF !classNameCloud.contains(featureClassName.get(0))»	suspend«ENDIF»  fun «feature»() {
	         model.«feature»(«id», «getID(featureClassName.get(0), idList)»)
	         resetData()
	    }
	    
	«ENDFOR» 
	«ENDIF» 
	
	«IF date»
	 private fun validateDate(date: String): Boolean {
	        val regex = "^(1[0-9]|0[1-9]|3[0-1]|2[1-9])-(0[1-9]|1[0-2])-[0-9]{4}$"
	        val matcher = Pattern.compile(regex).matcher(date)
	        return if (matcher.matches()) {
	            matcher.reset()
	            if (matcher.find()) {
	                val dateDetails = date.split("-")
	                val day: String = dateDetails[1]
	                val month: String = dateDetails[0]
	                val year: String = dateDetails[2]
	                if (validateMonthWithMaxDate(day, month)) {
	                    false
	                } else if (isFebruaryMonth(month)) {
	                    if (isLeapYear(year)) {
	                        leapYearWith29Date(day)
	                    } else {
	                        notLeapYearFebruary(day)
	                    }
	                } else {
	                    true
	                }
	            } else {
	                false
	            }
	        } else {
	            false
	        }
	    }
	
	    private fun validateMonthWithMaxDate(day: String, month: String): Boolean = day == "31" && (month == "11" || month == "04" || month == "06" || month == "09")
	    private fun isFebruaryMonth(month: String): Boolean = month == "02"
	    private fun isLeapYear(year: String): Boolean = year.toInt() % 4 == 0
	    private fun leapYearWith29Date(day: String): Boolean = !(day == "30" || day == "31")
	    private fun notLeapYearFebruary(day: String): Boolean = !(day == "29" || day == "30" || day == "31")
	«ENDIF»
	
	}
	
	'''	
	}
	
/**
 *    
 * Bean Class (Entity) Room
 * 
 */	
	
	def String generateBeanRoomClassKotlin(Class c, List<String> classParameterList, String id, String appName, List<String> baseList, List<String> featureClassName, List<String> idList, List<String> featureUsecaseName, List<String> searchBy, List<String> usecaseTaskList, List<String> classNameCloud, List<String> derivedList, List<String> enumerationList) {
	var className = c.name.toFirstUpper
	date = false
	'''
package com.example.«appName»
	
import android.content.Context
«FOR att : classParameterList»«IF att.substring(att.indexOf('.')+1) == 'Date'»import java.util.regex.Pattern«ENDIF»
«ENDFOR»

	
class «className»Bean(c: Context) {
	
    private var model: ModelFacade = ModelFacade.getInstance(c)
	
«FOR att : classParameterList»    private var «att.substring(0,att.indexOf('.'))» = ""
«IF id != att.substring(0,att.indexOf('.')) && att.substring(att.indexOf('.')+1) != 'String' && att.substring(att.indexOf('.')+1) != 'Bitmap' && att.substring(att.indexOf('.')+1) != 'Date' && getValueofDataType(att.substring(att.indexOf('.')+1).toString) != ''»    private var d«att.substring(0,att.indexOf('.'))»«IF getValueofDataType(att.substring(att.indexOf('.')+1)) == '' » : String = «FOR enumeration: enumerationList»«IF enumeration.substring(0, enumeration.indexOf('.')) == att.substring(att.indexOf('.')+1)»"«enumeration.substring(enumeration.indexOf('.')+1)»"«ENDIF»«ENDFOR»«ELSE» = «getValueofDataType(att.substring(att.indexOf('.')+1))»«ENDIF»«ENDIF»
«IF att.substring(att.indexOf('.')+1) == 'Date' && !date»«checkDate(date)»«ENDIF»
«ENDFOR»
«IF featureClassName.length > 2»
«IF className == featureClassName.get(1)»    private var «getID(featureClassName.get(0), idList)» = «getValueofDataType(getIDType(getID(featureClassName.get(0), idList), idList))»
«ENDIF»
«ENDIF»
    private var errors = ArrayList<String>()
    private var checkParameter = " is not exist"
    private var checkEmpty = " cannot be empty"
    
«FOR att: classParameterList»    fun set«att.substring(0,att.indexOf('.')).toFirstUpper»(«att.substring(0,att.indexOf('.'))»x: String) {
	 «att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))»x
    }
«ENDFOR»
«IF featureClassName.length > 2»
«IF className == featureClassName.get(1)»    fun set«getID(featureClassName.get(0), idList).toFirstUpper»(«getID(featureClassName.get(0), idList)»x : String) {
		«getID(featureClassName.get(0), idList)» = «getID(featureClassName.get(0), idList)»x
	}
«ENDIF»
«ENDIF»
	fun resetData() {
		//resetData
«FOR att: classParameterList»	  «att.substring(0,att.indexOf('.'))» = ""
«ENDFOR»
	}
 	 «FOR i : 0..usecaseTaskList.length-1»
 	 «IF i+1 < usecaseTaskList.length && usecaseTaskList.get(i).substring(usecaseTaskList.get(i).indexOf('.')+1) == usecaseTaskList.get(i+1).substring(usecaseTaskList.get(i+1).indexOf('.')+1)»
  	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == className || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == className»
	 «IF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'create' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'create' || usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'createProfile' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'createProfile'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	        
	 	     errors.clear()
	 	        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	     d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	     } catch (e: Exception) {
	 	       errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	     }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	//validate
	 }
	 	     else {
	 	        errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	     }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'» 	     if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	 	//validate
	 }
	 	     else {
	 	        errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	     }
	 «ENDIF»«ENDIF»
	 «ENDFOR»
	 
«FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	     return errors.size > 0
	 	 }
	 	
	 	    suspend fun create«className»() {
	 	        model.create«className»(«className»Entity(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	        resetData()
	 	    }
	 	
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'edit' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'edit'»	fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	 	        errors.clear()
	 				
	 			if (!all«className»«id»s.contains(«id»)) {
	 				errors.add(«id» + checkParameter)
	 			 }
	 		        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	        } catch (e: Exception) {
	 	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	        }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	//validate
	 }
	 	        else {
	 	            errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	        }
	«ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
		//validateDate
	}
	 	        else {
	 	            errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	        }
	 «ENDIF»«ENDIF»
	 «ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 
	     suspend fun edit«className»() {
	 	      model.edit«className»(«className»Entity(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	      resetData()
	 	 }
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'list' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'list'»	    fun isList«className»Error(): Boolean {
	 	 	  errors.clear()
	 	 	  //if statement
	 	      return errors.size > 0
	 	 }
	 	 	    
	 
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'delete' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'delete'»	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	 		 errors.clear()
	 	     if (!all«className»«id»s.contains(«id»)) {
	 		   errors.add(«id» + checkParameter)
	  	     }
	 	     return errors.size > 0
	 	  }    
	 		
	      suspend fun delete«className»() {
	 	       model.delete«className»(«id»)
	           resetData()
	 	  }
	 	    
	 «ELSEIF usecaseTaskList.get(i).substring(0,usecaseTaskList.get(i).indexOf('.')) == 'CRUD' || usecaseTaskList.get(i+1).substring(0,usecaseTaskList.get(i+1).indexOf('.')) == 'CRUD'»    fun isCreate«className.toFirstUpper»Error(): Boolean {
	 	 	        
	 	 	     errors.clear()
	 	 	        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	 	     d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	 	     } catch (e: Exception) {
	 	 	       errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	 	     }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	//validate
	 }
	 	 	     else {
	 	 	        errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	 	     }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'» 	     if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	 	//validate
	 }
	 	 	     else {
	 	 	        errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	 	     }
	 «ENDIF»«ENDIF»
	 «ENDFOR»
	 	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	 	     return errors.size > 0
	 	}
	 	 	
	 	suspend fun create«className»() {
	 	 	 model.create«className»(«className»Entity(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	 	 resetData()
	 	}
	 	 	
	 	fun isEdit«className»Error(all«className»«id»s: List<String>): Boolean {
	 	     errors.clear()
	 				
	 		 if (!all«className»«id»s.contains(«id»)) {
	 			errors.add(«id» + checkParameter)
	 		 }
	 		        
	 «FOR att: classParameterList»«IF derivedList.contains(att.substring(0,att.indexOf('.'))+'.'+className+'@'+att.substring(att.indexOf('.')+1))»«ELSE»«IF att.substring(att.indexOf('.')+1).toString == 'Float' || att.substring(att.indexOf('.')+1).toString == 'Double' || att.substring(att.indexOf('.')+1).toString== 'Int'»    try {
	 	          d«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))».to«att.substring(att.indexOf('.')+1)»()
	 	        } catch (e: Exception) {
	 	        	errors.add("«att.substring(0,att.indexOf('.'))» is not a «att.substring(att.indexOf('.')+1)»")
	 	        }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'String' || att.substring(att.indexOf('.')+1).toString == 'Bitmap' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»          if («att.substring(0,att.indexOf('.'))» != "") {
	 	//validate
	 }
	 	        else {
	 	            errors.add("«att.substring(0,att.indexOf('.'))»" + checkEmpty)
	 	        }
	 «ELSEIF att.substring(att.indexOf('.')+1).toString == 'Date'»            if (validateDate(«att.substring(0,att.indexOf('.'))»)) {
	 	//validateDate
	 }
	 	        else {
	 	            errors.add("«att.substring(0,att.indexOf('.'))» should written as \"DD-MM-YYYY\"")
	 	        }
	 «ENDIF» «ENDIF»
	 «ENDFOR»
	 
	 «FOR body : c.classBodyElement»«IF body instanceof Invariant»«body.generateClassBody»«ENDIF»
	 «ENDFOR»
	 	        return errors.size > 0
	 	    }
	 
	     suspend fun edit«className»() {
	 	      model.edit«className»(«className»Entity(«FOR att: classParameterList SEPARATOR ', '»«IF att.substring(0,att.indexOf('.')) == id»«id»«ELSEIF att.substring(att.indexOf('.')+1) == 'String' || att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»«att.substring(0,att.indexOf('.'))»«ELSE»d«att.substring(0,att.indexOf('.'))»«ENDIF»«ENDFOR»))
	 	      resetData()
	 	 }
	 	 
	    fun isList«className»Error(): Boolean {
	 	 	  errors.clear()
	 	 	  //if statement
	 	      return errors.size > 0
	 	}
	 	 	    
	    fun isDelete«className»Error(all«className»«id»s: List<String>): Boolean {
	 		 errors.clear()
	 	     if (!all«className»«id»s.contains(«id»)) {
	 		   errors.add(«id» + checkParameter)
	  	     }
	 	     return errors.size > 0
	 	}    
	 	
	    suspend fun delete«className»() {
	 	     model.delete«className»(«id»)
	         resetData()
	 	}
	 	    
	 «ENDIF»«ENDIF»
	 «ENDIF»
	 «ENDFOR»
	
	«FOR par : searchBy»«IF par.substring(par.indexOf('.')+1) == className»   	fun isSearch«className»Error(all«className»«par.substring(0,par.indexOf('.'))»s: List<String>): Boolean {
	        errors.clear()
	        if (!all«className»«par.substring(0,par.indexOf('.'))»s.contains(«par.substring(0,par.indexOf('.'))»)) {
	            errors.add(«par.substring(0,par.indexOf('.'))» + checkParameter)
	        }
	        return errors.size > 0
    }
    
	«ENDIF»«ENDFOR»
		fun isSearch«className»IdError(all«className»Ids: List<String>): Boolean {
    	    errors.clear()
    	    if (!all«className»Ids.contains(«id»)) {
    	        errors.add(«id» + checkParameter)
    	        }
    	    return errors.size > 0
     }
	
	    fun errors(): String {
	        return errors.toString()
	    }
	
	«IF featureClassName.length > 2 && className == featureClassName.get(1)»
	«FOR feature : featureUsecaseName»    fun is«feature.toFirstUpper»Error(): Boolean {
	        errors.clear()
	«IF feature .contains('remove')»        if («id» != "" && «id» != "Null") {
	        		   //ok
	        } else 
	          errors.add("«id» cannot be empty or already null")
	«ELSE»        if («id» != "" ) {
		        		   //ok
		        } else 
		          errors.add("«id»" + checkEmpty)
	«ENDIF» 
	        
	        if ( «getID(featureClassName.get(0), idList)» != "") {
	        		   //ok
	        } else
	          errors.add("«getID(featureClassName.get(0), idList)»" + checkEmpty)	        
	        return errors.size > 0
	    }
	    
	    «IF !classNameCloud.contains(featureClassName.get(0))»suspend«ENDIF»  fun «feature»() {
	         model.«feature»(«id», «getID(featureClassName.get(0), idList)»)
	         resetData()
	    }
	    
	«ENDFOR» 
	«ENDIF» 
	
	«IF date»
	 private fun validateDate(date: String): Boolean {
	        val regex = "^(1[0-9]|0[1-9]|3[0-1]|2[1-9])-(0[1-9]|1[0-2])-[0-9]{4}$"
	        val matcher = Pattern.compile(regex).matcher(date)
	        return if (matcher.matches()) {
	            matcher.reset()
	            if (matcher.find()) {
	                val dateDetails = date.split("-")
	                val day: String = dateDetails[1]
	                val month: String = dateDetails[0]
	                val year: String = dateDetails[2]
	                if (validateMonthWithMaxDate(day, month)) {
	                    false
	                } else if (isFebruaryMonth(month)) {
	                    if (isLeapYear(year)) {
	                        leapYearWith29Date(day)
	                    } else {
	                        notLeapYearFebruary(day)
	                    }
	                } else {
	                    true
	                }
	            } else {
	                false
	            }
	        } else {
	            false
	        }
	    }

	    private fun validateMonthWithMaxDate(day: String, month: String): Boolean = day == "31" && (month == "11" || month == "04" || month == "06" || month == "09")
	    private fun isFebruaryMonth(month: String): Boolean = month == "02"
	    private fun isLeapYear(year: String): Boolean = year.toInt() % 4 == 0
	    private fun leapYearWith29Date(day: String): Boolean = !(day == "30" || day == "31")
	    private fun notLeapYearFebruary(day: String): Boolean = !(day == "29" || day == "30" || day == "31")
	«ENDIF»
	
	}
	'''	
	}

/**
 *    
 * VO Class (Entity)
 * 
 */
	
	def String generateVOClassKotlin(Class c, List<String> classParameterList, String appName) {
	var className = c.name.toFirstUpper
	'''
	package com.example.«appName»
	
	import java.util.ArrayList
	
	class «className»VO  {
	
	«FOR att: classParameterList»    private var «att.substring(0,att.indexOf('.'))»: «IF att.substring(att.indexOf('.')+1) == 'String' ||att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»String = ""«ELSEIF getValueofDataType(att.substring(att.indexOf('.')+1)) == '' »String = ""«ELSE»«att.substring(att.indexOf('.')+1)» = «getValueofDataType(att.substring(att.indexOf('.')+1))»«ENDIF»
	«ENDFOR»
	
	    constructor() {
	    	//constructor
	    }
	
	    constructor(«FOR att: classParameterList SEPARATOR ', '»«att.substring(0,att.indexOf('.'))»x: «IF att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1)) == ''»String«ELSE»«att.substring(att.indexOf('.')+1)»«ENDIF»
	        «ENDFOR») {
	«FOR att: classParameterList»        this.«att.substring(0,att.indexOf('.'))» = «att.substring(0,att.indexOf('.'))»x
	«ENDFOR»
	    }
	
	    constructor (x: «className») {
	«FOR att: classParameterList»        «att.substring(0,att.indexOf('.'))» = x.«att.substring(0,att.indexOf('.'))»
	«ENDFOR»
	    }
	
	    override fun toString(): String {
	        return "«FOR att: classParameterList SEPARATOR ','»«att.substring(0,att.indexOf('.'))» = $«att.substring(0, att.indexOf('.'))»«ENDFOR»"
	    }
	
	    fun toStringList(list: List<«className»VO>): List<String> {
	        val res: MutableList<String> = ArrayList()
	        for (i in list.indices) {
	            res.add(list[i].toString())
	        }
	        return res
	    }
	    
	«FOR att: classParameterList»    fun get«att.substring(0,att.indexOf('.')).toFirstUpper»(): «IF att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1)) == '' »String«ELSE»«att.substring(att.indexOf('.')+1)»«ENDIF» {
	        return «att.substring(0,att.indexOf('.'))»
	    }
	    
	«ENDFOR»

	«FOR att: classParameterList»    fun set«att.substring(0,att.indexOf('.')).toFirstUpper»(x: «IF att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1)) == ''»String«ELSE»«att.substring(att.indexOf('.')+1)»«ENDIF») {
	    	«att.substring(0,att.indexOf('.'))» = x
	    }
	    
	«ENDFOR»
	}
	'''	
	}
	
/**
 *    
 * Entity Class (Room)
 * 
 */
	
	def String generateEntityClassKotlin(Class c, List<String> classParameterList, String appName, String id) {
	'''
	package com.example.«appName»
	
	import androidx.room.Entity
	import androidx.room.PrimaryKey
	
	@Entity(tableName = "«c.name.toFirstLower»Table")
	data class «c.name.toFirstUpper»Entity (
	«FOR att: classParameterList SEPARATOR ', '»
	«IF id == att.substring(0,att.indexOf('.'))»    @PrimaryKey
	«ENDIF»
	    val «att.substring(0,att.indexOf('.'))»: «IF att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1)) == '' »String«ELSE»«att.substring(att.indexOf('.')+1)»«ENDIF»
	«ENDFOR»
	)
	'''
	}


	
/**
 *    
 * Usecase Class
 * 
 */
	
	def String generateUseCaseClassKotlin(Usecase usecase, List<String> usecaseParameterList, String appName, List<String> derivedList) {
	var useCaseName = usecase.name.toFirstUpper
	'''
	package com.example.«appName»
	
	import java.util.HashSet
	«FOR element: usecase.params»«IF element.type.get.toString == 'Bitmap'»import android.graphics.Bitmap«ENDIF»«ENDFOR»
	
	class «useCaseName» {
	
	    companion object {
	        val «useCaseName.toFirstLower»AllInstances = ArrayList<«useCaseName»>()
	        fun create«useCaseName»(): «useCaseName» {
	            return «useCaseName»()
	        }
	    }
	
	    init {
	        «useCaseName.toFirstLower»AllInstances.add(this)
	    }
	
	    fun «useCaseName.toFirstLower»(«getParameter(usecaseParameterList,useCaseName)»): «usecase.type.get» {
	        return «IF usecase.type !== null && usecase.type.get.toString.getValueofDataType.toString != ''»«usecase.type.get.toString.getValueofDataType.toString»«ELSE»""«ENDIF»
	    }
	}
	'''	
	}
	
/**
 *    
 * Usecase Bean Class
 * 
 */
	
	def String generateUsecaseBeanClassKotlin(Usecase usecase, List<String> usecaseParameterList, String appName, List<String> allClassParameterList, List<String> derivedNameList) {
	var useCaseName = usecase.name.toFirstUpper
	'''
	package com.example.«appName»
	
	import android.content.Context
	import java.util.*
	«FOR item: usecase.usecaseBodyElement»
	«IF item instanceof MachineLearning»
	«IF item.type.toString == 'image'»
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.util.Base64
	«ENDIF»«ENDIF»«ENDFOR»
	
	class «useCaseName»Bean(c: Context) {
	    private var model: ModelFacade = ModelFacade.getInstance(c)
	
«««	«IF className != ""»
	«FOR item: usecase.params»
	«IF item.type.ref instanceof Class»    private var «item.name.toLowerCase» = ""
		private var instance«item.type.ref.get.toString»: «item.type.get»? = null
		
	«FOR img: usecase.usecaseBodyElement»«IF img instanceof MachineLearning»«IF img.type.toString == 'image'»«FOR i: allClassParameterList»«IF i.substring(i.indexOf('.')+1,i.indexOf('&')) == 'Bitmap' && i.substring(i.indexOf('&')+1) == item.type.ref.get.toString»     private var «i.substring(0,i.indexOf('.'))» = ""    
				private var d«i.substring(0,i.indexOf('.'))»: Bitmap? = null
	
	«ENDIF»«ENDFOR»«ENDIF»«ENDIF»«ENDFOR»
	«ELSEIF item.type.get.toString == 'Bitmap'»     private var «item.name.toLowerCase» = ""    
		private var d«item.name.toLowerCase»: Bitmap? = null
	«ELSE»	private var «item.name.toLowerCase» = ""
		private var d«item.name.toLowerCase» = «IF getValueofDataType(item.type.get.toString) == ''» ""«ELSE»«getValueofDataType(item.type.get.toString)»«ENDIF»
	«ENDIF»«ENDFOR»
	«FOR item: usecase.usecaseBodyElement»«IF item instanceof Parameter»
	«IF item.type.ref instanceof Class»    private var «item.name.toLowerCase» = ""
		private var instance«item.type.ref.get.toString»: «item.type.get»? = null
	«ELSEIF item.type.get.toString == 'Bitmap'»     private var «item.name.toLowerCase» = ""    
		private var d«item.name.toLowerCase»: Bitmap? = null
	«ELSE»	private var «item.name.toLowerCase» = ""
		private var d«item.name.toLowerCase» = «IF getValueofDataType(item.type.get.toString) == ''» ""«ELSE»«getValueofDataType(item.type.get.toString)»«ENDIF»
	«ENDIF»«ENDIF»«ENDFOR»

	    private var errors = ArrayList<String>()
	    private var checkEmpty = " cannot be empty"

	«FOR item: usecase.params»    fun set«item.name.toFirstUpper»(«item.name.toLowerCase»x: String) {
	        «item.name.toLowerCase» = «item.name.toLowerCase»x
	    }
	    
	«ENDFOR»
	«FOR item: usecase.usecaseBodyElement»«IF item instanceof Parameter»    fun set«item.name.toFirstUpper»(«item.name.toLowerCase»x: String) {
	        «item.name.toLowerCase» = «item.name.toLowerCase»x
	    }
	«ENDIF»«ENDFOR»
	
	    fun resetData() {
	«FOR item: usecase.params»        «item.name.toLowerCase» = ""
	«ENDFOR»
	    }

	    fun is«useCaseName»Error(): Boolean {
	        errors.clear()
	«FOR item: usecase.params»
	«IF item.type.ref instanceof Class»        instance«item.type.ref.get.toString» = model.«IF item.type instanceof Collection»listAll«item.type.ref.get.toString.toFirstUpper»()«ELSE»get«item.type.ref.get.toString.toFirstUpper»ByPK(«item.name.toLowerCase»)«ENDIF»
	        if (instance«item.type.ref.get.toString» == null) {
	            errors.add("«item.name» must be a valid «item.type.ref.get.toString» id")
	        }
	        
	«FOR img: usecase.usecaseBodyElement»«IF img instanceof MachineLearning»«IF img.type.toString == 'image'»«FOR x: allClassParameterList»«IF x.substring(x.indexOf('.')+1,x.indexOf('&')) == 'Bitmap' && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»             if («FOR i: usecase.params»«IF i.type.ref instanceof Class && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»instance«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«x.substring(0,x.indexOf('.'))» != "") {
			            val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«x.substring(0,x.indexOf('.'))»
			            d«x.substring(0,x.indexOf('.'))»= try {
					                // convert base64 to bitmap android
					                val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
					                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					                decodedByte
					            }
					            catch (e: Exception) {
					                e.message
					                null
					            }
					        } else {
					            errors.add("This is not a type of image")
					        }
	
	«ENDIF»«ENDFOR»«ENDIF»«ENDIF»«ENDFOR»
	«ELSE»«IF derivedNameList.contains(item.name)»«ELSE»«IF item.type.get.toString == 'Float' || item.type.get.toString == 'Double' || item.type.get.toString == 'Int'»    try {
	  d«item.name» = «item.name».to«item.type.get.toString»()
	} catch (e: Exception) {
	  errors.add("«item.name» is not a «item.type.get.toString»")
	}
	«ELSEIF item.type.get.toString == 'String' || item.type.ref instanceof Enumeration»          if («item.name» != "") { d«item.name.toLowerCase» = «item.name» }
	else {
	 	  errors.add("«item.name»" + checkEmpty)
	 	  }
	«ELSEIF  item.type.get.toString == 'Bitmap'»        if («FOR i: usecase.params»«IF i.type.ref instanceof Class»instance«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name» != "") {
		            val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name»
		            d«item.name» = try {
				                // convert base64 to bitmap android
				                val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
				                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
				                decodedByte
				            }
				            catch (e: Exception) {
				                e.message
				                null
				            }
				        } else {
				            errors.add("This is not a type of image")
				        }
	«ELSEIF item.type.get.toString == 'Date'»            if (validateDate(«item.name»)) { d«item.name.toLowerCase» = «item.name»}
	 else {
	 	  errors.add("«item.name» should written as \"DD-MM-YYYY\"")
	 }
	«ENDIF»«ENDIF»
	«ENDIF»«ENDFOR»
	«FOR item: usecase.usecaseBodyElement»«IF item instanceof Parameter»
	«IF item.type.ref instanceof Class»        instance«item.type.ref.get.toString» = model.«IF item.type instanceof Collection»listAll«item.type.ref.get.toString.toFirstUpper»()«ELSE»get«item.type.ref.get.toString.toFirstUpper»ByPK(«item.name.toLowerCase»)«ENDIF»
	        if (instance«item.type.ref.get.toString» == null) {
	            errors.add("«item.name» must be a valid «item.type.ref.get.toString» id")
	        }
	        
	«FOR x: allClassParameterList»«IF x.substring(x.indexOf('.')+1,x.indexOf('&')) == 'Bitmap' && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»             if («FOR i: usecase.params»«IF i.type.ref instanceof Class && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»instance«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«x.substring(0,x.indexOf('.'))» != "") {
			            val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«x.substring(0,x.indexOf('.'))»
			            d«x.substring(0,x.indexOf('.'))»= try {
					                // convert base64 to bitmap android
					                val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
					                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					                decodedByte
					            }
					            catch (e: Exception) {
					                e.message
					                null
					            }
					        } else {
					            errors.add("This is not a type of image")
					        }
	
	«ENDIF»«ENDFOR»
	«ELSE»«IF derivedNameList.contains(item.name)»«ELSE»«IF item.type.get.toString == 'Float' || item.type.get.toString == 'Double' || item.type.get.toString == 'Int'»    try {
	  d«item.name» = «item.name».to«item.type.get.toString»()
	} catch (e: Exception) {
	  errors.add("«item.name» is not a «item.type.get.toString»")
	}
	«ELSEIF item.type.get.toString == 'String' || item.type.ref instanceof Enumeration»          if («item.name» != "") { d«item.name.toLowerCase» = «item.name» }
	else {
	 	  errors.add("«item.name»" + checkEmpty)
	 	  }
	«ELSEIF  item.type.get.toString == 'Bitmap'»        if («FOR i: usecase.params»«IF i.type.ref instanceof Class»instance«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name» != "") {
		            val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name»
		            d«item.name» = try {
				                // convert base64 to bitmap android
				                val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
				                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
				                decodedByte
				            }
				            catch (e: Exception) {
				                e.message
				                null
				            }
				        } else {
				            errors.add("This is not a type of image")
				        }
	«ELSEIF item.type.get.toString == 'Date'»            if (validateDate(«item.name»)) { d«item.name.toLowerCase» = «item.name»}
	 else {
	 	  errors.add("«item.name» should written as \"DD-MM-YYYY\"")
	 }
	«ENDIF»«ENDIF»
	«ENDIF»«ENDIF»«ENDFOR»
	
	«FOR pre: usecase.usecaseBodyElement»«IF pre instanceof Precondition»	if (d«pre.expression.get») {
			//validation
		}
		else { errors.add("«useCaseName»: «pre.expression.get»") }
	«ENDIF»
	«ENDFOR»
	        return errors.size > 0
	    }

	    fun errors(): String {
	        return errors.toString()
	    }

	     fun «useCaseName.toFirstLower» ()«IF usecase.type !== null»: «usecase.type.get» «ENDIF»{
	        return model.«useCaseName.toFirstLower»(«FOR i: usecase.params SEPARATOR ', '»«IF i.type.ref instanceof Class»instance«i.type.ref.get.toString»!!«FOR img: usecase.usecaseBodyElement»«IF img instanceof MachineLearning»«IF img.type.toString == 'image'»«FOR x: allClassParameterList»«IF x.substring(x.indexOf('.')+1,x.indexOf('&')) == 'Bitmap' && x.substring(x.indexOf('&')+1) == i.type.ref.get.toString», d«x.substring(0,x.indexOf('.'))»!!«ENDIF»«ENDFOR»«ENDIF»«ENDIF»«ENDFOR»«ELSEIF i.type.get.toString == 'Bitmap'»d«i.name»!!«ELSE»d«i.name»«ENDIF»«ENDFOR»«getParamater(usecase)»)
	     }
	}
	'''	
	}

/**
 *    
 * Usecase Bean Class Room
 * 
 */
	
	def String generateUsecaseBeanRoomClassKotlin(Usecase usecase, List<String> usecaseParameterList, String appName, List<String> allClassParameterList, List<String> derivedNameList, String classPreference) {
	var useCaseName = usecase.name.toFirstUpper
	written1 = false
	written2 = false
	
	'''
	package com.example.«appName»
	
	import android.content.Context
	import java.util.*
	«FOR item: usecase.usecaseBodyElement»
	«IF item instanceof MachineLearning»
	«IF item.type.toString == 'image'»
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.util.Base64
	«ENDIF»«ENDIF»«ENDFOR»
	
	class «useCaseName»Bean(c: Context) {
	    private var model: ModelFacade = ModelFacade.getInstance(c)
	
	«FOR item: usecase.params»
	«IF item.type.ref instanceof Class»    private var «item.name.toLowerCase» = ""
		private var instance«item.type.ref.get.toString»: «item.type.get»? = null
		
	«FOR img: usecase.usecaseBodyElement»«IF img instanceof MachineLearning»«IF img.type.toString == 'image'»«FOR x: allClassParameterList»«IF x.substring(x.indexOf('.')+1,x.indexOf('&')) == 'Bitmap' && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»             private var «x.substring(0,x.indexOf('.'))» = ""    
				private var d«x.substring(0,x.indexOf('.'))»: Bitmap? = null
	
	«ENDIF»«ENDFOR»«ENDIF»«ENDIF»«ENDFOR»
	«ELSEIF item.type.get.toString == 'Bitmap'»     private var «item.name.toLowerCase» = ""    
		privatevar d«item.name.toLowerCase»: Bitmap? = null
	«ELSE»	private var «item.name.toLowerCase» = ""
		private var d«item.name.toLowerCase» = «IF getValueofDataType(item.type.get.toString) == ''» ""«ELSE»«getValueofDataType(item.type.get.toString)»«ENDIF»
	«ENDIF»«ENDFOR»
	«FOR item: usecase.usecaseBodyElement»«IF item instanceof Parameter»
	«IF item.type.ref instanceof Class»    private var «item.name.toLowerCase» = ""
		private var instance«item.type.ref.get.toString»: «item.type.get»? = null
	«ELSEIF item.type.get.toString == 'Bitmap'»     private var «item.name.toLowerCase» = ""    
		privatevar d«item.name.toLowerCase»: Bitmap? = null
	«ELSE»	private var «item.name.toLowerCase» = ""
		private var d«item.name.toLowerCase» = «IF getValueofDataType(item.type.get.toString) == ''» ""«ELSE»«getValueofDataType(item.type.get.toString)»«ENDIF»
	«ENDIF»«ENDIF»«ENDFOR»

	    private var errors = ArrayList<String>()
	    private var checkEmpty = " cannot be empty"

	«FOR item: usecase.params»    fun set«item.name.toFirstUpper»(«item.name.toLowerCase»x: String) {
	        «item.name.toLowerCase» = «item.name.toLowerCase»x
	    }
	    
	«ENDFOR»
	«FOR item: usecase.usecaseBodyElement»«IF item instanceof Parameter»    fun set«item.name.toFirstUpper»(«item.name.toLowerCase»x: String) {
	        «item.name.toLowerCase» = «item.name.toLowerCase»x
	    }
	«ENDIF»«ENDFOR»	
	
	    fun resetData() {
	«FOR item: usecase.params»        «item.name.toLowerCase» = ""
	«ENDFOR»
	    }

	«FOR item: usecase.params»«IF item.type.ref instanceof Class»«IF classPreference != item.type.ref.get.toString.toFirstUpper && !written1»«change(written1)»suspend «ENDIF»«ENDIF»«ENDFOR»fun is«useCaseName»Error(): Boolean {
		    errors.clear()
	«FOR item: usecase.params»
	«IF item.type.ref instanceof Class»        instance«item.type.ref.get.toString» = model.«IF item.type instanceof Collection»listAll«item.type.ref.get.toString.toFirstUpper»()«ELSEIF classPreference == item.type.ref.get.toString.toFirstUpper»get«item.type.ref.get.toString.toFirstUpper»ByPK(«item.name.toLowerCase»)«ELSE»get«item.type.ref.get.toString.toFirstUpper»ByPK2(«item.name.toLowerCase»)«ENDIF»
	        if (instance«item.type.ref.get.toString» == null) {
	            errors.add("«item.name» must be a valid «item.name.toFirstUpper» id")
	        }
	        
	«FOR img: usecase.usecaseBodyElement»«IF img instanceof MachineLearning»«IF img.type.toString == 'image'»«FOR x: allClassParameterList»«IF x.substring(x.indexOf('.')+1,x.indexOf('&')) == 'Bitmap' && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»             if («FOR i: usecase.params»«IF i.type.ref instanceof Class && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»instance«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«x.substring(0,x.indexOf('.'))» != "") {
			            val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class && x.substring(x.indexOf('&')+1) == item.type.ref.get.toString»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«x.substring(0,x.indexOf('.'))»
			            d«x.substring(0,x.indexOf('.'))»= try {
					                // convert base64 to bitmap android
					                val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
					                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					                decodedByte
					            }
					            catch (e: Exception) {
					                e.message
					                null
					            }
					        } else {
					            errors.add("This is not a type of image")
					        }
	
	«ENDIF»«ENDFOR»«ENDIF»«ENDIF»«ENDFOR»
	«ELSE»«IF derivedNameList.contains(item.name)»«ELSE»«IF item.type.get.toString == 'Float' || item.type.get.toString == 'Double' || item.type.get.toString == 'Int'»    try {
	  d«item.name» = «item.name».to«item.type.get.toString»()
	} catch (e: Exception) {
	  errors.add("«item.name» is not a «item.type.get.toString»")
	}
	«ELSEIF item.type.get.toString == 'String' || item.type.ref instanceof Enumeration»          if («item.name» != "") { d«item.name.toLowerCase» = «item.name»}
	else {
	 	  errors.add("«item.name»" + checkEmpty)
	}
	«ELSEIF  item.type.get.toString == 'Bitmap'»        if (instance«FOR i: usecase.params»«IF i.type.ref instanceof Class»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name» != "") {
	      val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name»
		  d«item.name» = try {
	           // convert base64 to bitmap android
			   val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
			   val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
				   decodedByte
			   }
			   catch (e: Exception) {
				      e.message
				      null
			   }
		  } else {
				  errors.add("This is not a type of image")
		     }

	«ELSEIF item.type.get.toString == 'Date'»            if (validateDate(«item.name»)) { d«item.name.toLowerCase» = «item.name»}
	 else {
	 	  errors.add("«item.name» should written as \"DD-MM-YYYY\"")
	 }
	«ENDIF»«ENDIF»
	«ENDIF»«ENDFOR»
	«FOR item: usecase.usecaseBodyElement»«IF item instanceof Parameter»
	«IF item.type.ref instanceof Class»        instance«item.type.ref.get.toString» = model.«IF item.type instanceof Collection»listAll«item.type.ref.get.toString.toFirstUpper»()«ELSE»get«item.type.ref.get.toString.toFirstUpper»ByPK2(«item.name.toLowerCase»)«ENDIF»
	        if (instance«item.type.ref.get.toString» == null) {
	            errors.add("«item.name» must be a valid «item.name.toFirstUpper» id")
	        }
	«ELSE»«IF derivedNameList.contains(item.name)»«ELSE»«IF item.type.get.toString == 'Float' || item.type.get.toString == 'Double' || item.type.get.toString == 'Int'»    try {
	  d«item.name» = «item.name».to«item.type.get.toString»()
	} catch (e: Exception) {
	  errors.add("«item.name» is not a «item.type.get.toString»")
	}
	«ELSEIF item.type.get.toString == 'String' || item.type.ref instanceof Enumeration»          if («item.name» != "") { d«item.name.toLowerCase» = «item.name»}
	else {
	 	  errors.add("«item.name»" + checkEmpty)
	}
	«ELSEIF  item.type.get.toString == 'Bitmap'»        if (instance«FOR i: usecase.params»«IF i.type.ref instanceof Class»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name» != "") {
	      val x = instance«FOR i: usecase.params»«IF i.type.ref instanceof Class»«i.type.ref.get.toString»«ENDIF»«ENDFOR»!!.«item.name»
		  d«item.name» = try {
	           // convert base64 to bitmap android
			   val decodedString: ByteArray = Base64.decode(x, Base64.DEFAULT)
			   val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
				   decodedByte
			   }
			   catch (e: Exception) {
				      e.message
				      null
			   }
		  } else {
				  errors.add("This is not a type of image")
		     }

	«ELSEIF item.type.get.toString == 'Date'»            if (validateDate(«item.name»)) { d«item.name.toLowerCase» = «item.name»}
	 else {
	 	  errors.add("«item.name» should written as \"DD-MM-YYYY\"")
	 }
	«ENDIF»«ENDIF»
	«ENDIF»«ENDIF»«ENDFOR»
	
	«FOR pre: usecase.usecaseBodyElement»«IF pre instanceof Precondition»	if (d«pre.expression.get») {
		//validation
	}
		else { errors.add("«useCaseName»: «pre.expression.get»") }
	«ENDIF»
	«ENDFOR»
		    return errors.size > 0
		}

	    fun errors(): String {
	        return errors.toString()
	    }

	    «FOR item: usecase.params»«IF item.type.ref instanceof Class»«IF classPreference != item.type.ref.get.toString.toFirstUpper && !written2»«change1(written2)»suspend «ENDIF»«ENDIF»«ENDFOR»fun «useCaseName.toFirstLower» ()«IF usecase.type !== null»: «usecase.type.get» «ENDIF»{
	        return model.«useCaseName.toFirstLower»(«FOR i: usecase.params SEPARATOR ', '»«IF i.type.ref instanceof Class»instance«i.type.ref.get.toString»!!«FOR img: usecase.usecaseBodyElement»«IF img instanceof MachineLearning»«IF img.type.toString == 'image'»«FOR x: allClassParameterList»«IF x.substring(x.indexOf('.')+1,x.indexOf('&')) == 'Bitmap' && x.substring(x.indexOf('&')+1) == i.type.ref.get.toString» ,d«x.substring(0,x.indexOf('.'))»!!«ENDIF»«ENDFOR»«ENDIF»«ENDIF»«ENDFOR»«ELSEIF i.type.get.toString == "Bitmap"»d«i.name»!!«ELSE»d«i.name»«ENDIF»«ENDFOR»«getParamater(usecase)»)
	    }

	}
	'''	
	}
	

/**
 *    
 * Usecase VO Class
 * 
 */
	
	def String generateVOClassKotlin(Usecase usecase, List<String> usecaseParameterList, String appName) {
	var useCaseName = usecase.name.toFirstUpper
	var className = getEntityFromParameter(usecase)
	'''
	package com.example.«appName»
	
	«FOR element: usecase.params»«IF element.type.get.toString == 'Bitmap'»import android.graphics.Bitmap«ENDIF»«ENDFOR»
	
	class «useCaseName»VO {
			
	«IF className != ""»
	    private lateinit var «className.toLowerCase»: «className»
	
	    constructor() {
	    	//constructor
	    }
	
	    constructor («className.toLowerCase»x: «className») {
	        «className.toLowerCase» = «className.toLowerCase»x
	    }
	
	    fun get«className.toFirstUpper»(): «className» {
	        return «className.toLowerCase»
	    }
	
	    fun set«className.toFirstUpper»(x: «className») {
	        «className.toLowerCase» = x
	    }
	    
	«ELSE»
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»    private var «element.name»: «element.type.get»«IF element.type.get.toString.getValueofDataType.toString == ''»? = null«ELSE» = «element.type.get.toString.getValueofDataType»«ENDIF»«ENDIF»
	«ENDFOR»
	«FOR element: usecase.params»    private var «element.name»: «element.type.get»«IF element.type.get.toString.getValueofDataType.toString == ''»? = null«ELSE» = «element.type.get.toString.getValueofDataType»«ENDIF»
	«ENDFOR»
	
	    constructor () {
	    	//constructor
	    }
	
	    constructor(«getParameter(usecaseParameterList,useCaseName)») {
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»        «element.name» = «element.name»x«ENDIF»
	«ENDFOR»
	«FOR element: usecase.params»        «element.name» = «element.name»x
	«ENDFOR»
	    }
	
	«FOR element: usecase.usecaseBodyElement»«IF element instanceof Parameter»    fun get«element.name.toFirstUpper»(): «element.type.get»«IF element.type.ref instanceof Enumeration»?«ENDIF» {
		     return «element.name»
		}
			    
		fun set«element.name.toFirstUpper»(x: «element.type.get») {
			 «element.name» = x
		}
			    
	«ENDIF»«ENDFOR»
	«FOR element: usecase.params»    fun get«element.name.toFirstUpper»(): «element.type.get»«IF element.type.ref instanceof Enumeration || element.type.get.toString.getValueofDataType.toString == ''»?«ENDIF» {
		        return «element.name»
		    }
			    
		    fun set«element.name.toFirstUpper»(x: «element.type.get») {
			    «element.name» = x
		    }
			    
	«ENDFOR»
	«ENDIF»
	
	}
	'''	
	}
	
/**
 *    
 * ModelFacade Class
 * 
 */
	
	def String generateModelFacadeClassKotlin(List<Usecase> usecase, List<String> classNameCloud, List<String> classNamePersistent,  List<String> allClassParameterList, List<String> idList, String appName, String mlTask, List<String> sensorList, List<String> featureClassName, List<String> derivedList, String classPreference) {
	returnStatement = false
	'''
	package com.example.«appName»
	
	import android.content.Context
	«IF !classNameCloud.isEmpty || !classNamePersistent.isEmpty»import java.util.ArrayList«ENDIF»
	«IF mlTask.contains("imageClassification")»import android.graphics.Bitmap«ENDIF»
	«IF mlTask.contains("imageClassification") || mlTask.contains("audioClassification") || mlTask.contains("numDataClassification") || mlTask.contains("sensorData")»import android.content.res.AssetManager
	import org.tensorflow.lite.Interpreter
«««	import java.io.FileInputStream
	«ENDIF»
	«IF mlTask.contains("numDataClassification") || mlTask.contains("sensorData")»
	import java.io.FileInputStream
	import java.nio.ByteBuffer
	import java.nio.ByteOrder
	import java.nio.channels.FileChannel
	import java.util.*
«««	import kotlin.Comparator
	«ENDIF»
	«IF sensorList.length >0»
	import android.os.Handler
	import android.os.Looper
	import android.os.Message
	«ENDIF»
	
	
	class ModelFacade private constructor(context: Context) {
	
	«IF classNameCloud.length > 0»    private var cdb: FirebaseDB = FirebaseDB.getInstance()«ENDIF»
	«IF (classNamePersistent.length == 1 && classPreference != classNamePersistent.get(0)) || classNamePersistent.length > 1 »    private val db: DB by lazy { DB(context, null) } «ENDIF»
	«IF mlTask.contains("imageClassification") || mlTask.contains("audioClassification") || mlTask.contains("numDataClassification") || mlTask.contains("sensorData")»    private val assetManager: AssetManager = context.assets«ENDIF»
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»    private val fileSystem: FileAccessor by lazy { FileAccessor(context) }«ENDIF»
	«IF mlTask.contains("imageClassification")»    private val imageClassifier : ImageClassifier by lazy {  ImageClassifier(context) }«ENDIF»
	«IF mlTask.contains("audioClassification")»    private val audioClassifier: AudioClassifier by lazy {  AudioClassifier(context) }«ENDIF»
	«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»				private var «sensor.toLowerCase.replace("_","").replace("c","C")»: «sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»SensorManager = «sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»SensorManager(context)
	«ELSE»				private var «sensor.toLowerCase»: «sensor.toLowerCase.toFirstUpper»SensorManager = «sensor.toLowerCase.toFirstUpper»SensorManager(context)
	«ENDIF»
	«ENDFOR»
	«IF sensorList.length >0»  var currentSensor = SensorVO ()	
	var res = ""«ENDIF»
	
	«IF classPreference.length > 0»   private var current«classPreference»: «classPreference»VO? = null
			private var current«classPreference»s: ArrayList<«classPreference»VO> = ArrayList()
	«ENDIF»
	«IF classNameCloud.length > 0 »«FOR className : classNameCloud»«IF classPreference != className»    private var current«className»: «className»VO? = null
	    private var current«className»s: ArrayList<«className»VO> = ArrayList()
	«ENDIF»«ENDFOR»
	«ENDIF»
	«IF classNamePersistent.length > 0 »«FOR className : classNamePersistent»«IF classPreference != className»    private var current«className»: «className»VO? = null
		private var current«className»s: ArrayList<«className»VO> = ArrayList()
	«ENDIF»«ENDFOR»
	«ENDIF»
	
	    init {
	    	//init
	«IF classPreference.length > 0»        ModelPreferencesManager.with(context, "«classPreference»DATA")
	        current«classPreference» = get«classPreference»()
	«ENDIF»
		}
	
	    companion object {
	        private var instance: ModelFacade? = null
	        fun getInstance(context: Context): ModelFacade {
	            return instance ?: ModelFacade(context)
	        }
	    }
	    
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»	/* This metatype code requires OclType.java, OclAttribute.java, OclOperation.java */
		fun initialiseOclTypes() {
			«FOR className : classNameCloud»	val «className.toFirstLower»OclType: OclType = OclType.createByPKOclType("«className»")
			«className.toFirstLower»OclType.setMetatype(«className»::class.java)
			«ENDFOR»
			«FOR className : classNamePersistent»    val «className.toFirstLower»OclType: OclType = OclType.createByPKOclType("«className»")
			«className.toFirstLower»OclType.setMetatype(«className»::class.java)
			«ENDFOR»
	    }
	    
	«ENDIF»
	«FOR u: usecase»«IF getTask(u).contains('createProfile') && classPreference.contains(getEntity(u))»	fun get«classPreference»() : «classPreference»VO? {
	        current«classPreference»s.clear()
	        current«classPreference» = ModelPreferencesManager.get<«classPreference»>("KEY«classPreference»")?.let { «classPreference»VO(it) }
	    	current«classPreference»?.let { current«classPreference»s.add(0, it) }
	    	return current«classPreference»
	    }
	    
	    fun create«classPreference»(x: «classPreference»VO) {
	        ModelPreferencesManager.put(x, "KEY«classPreference»")
	        current«classPreference» = x
	        current«classPreference»?.let { current«classPreference»s.add(0, it) }
	    }
	«ELSEIF getTask(u).contains('list') && classNamePersistent.contains(getEntity(u))»
	«IF !contansOnListFragmentInteractionListener.isEmpty»    fun setSelected«getEntity(u)»(x: «getEntity(u)»VO) {
		      current«getEntity(u)» = x
		}
		    
	«ENDIF»
	«ELSEIF( getTask(u).contains('delete')) && classNamePersistent.contains(getEntity(u))»    fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList), idList)») {
	          db.delete«getEntity(u)»(id)
	          current«getEntity(u)» = null
		}
			
	«ELSEIF (getTask(u).contains('create')) && classNamePersistent.contains(getEntity(u))»    fun create«getEntity(u)»(x: «getEntity(u)»VO) { 
	          db.create«getEntity(u)»(x)
	          current«getEntity(u)» = x
		}
			    
	«ELSEIF (getTask(u).contains('edit')) && classNamePersistent.contains(getEntity(u))»    fun edit«getEntity(u)»(x: «getEntity(u)»VO) {
	«IF getEntity(u) != ""»        db.edit«getEntity(u)»(x)
	          current«getEntity(u)» = x
	«ENDIF»
		}	
			
	«ELSEIF getTask(u).contains('add') && !featureClassName.isEmpty && classNamePersistent.contains(featureClassName.get(0))»    fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
	          db.«u.name»(«getID(featureClassName.get(1), idList)», «getID(featureClassName.get(0), idList)»)
		    val obj = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
	        current«featureClassName.get(1)» = obj?.let { «featureClassName.get(1)»VO(it) }
	    }
	    
	«ELSEIF getTask(u).contains('remove') && !featureClassName.isEmpty && classNamePersistent.contains(featureClassName.get(0))»    fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
		        db.«u.name»(«getID(featureClassName.get(1), idList)», «getID(featureClassName.get(0), idList)»)
		    val obj = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
	        current«featureClassName.get(1)» = obj?.let { «featureClassName.get(1)»VO(it) }
		}
		    
	«ELSEIF getTask(u).contains('CRUD') && classNamePersistent.contains(getEntity(u))»    fun create«getEntity(u)»(x: «getEntity(u)»VO) { 
				 db.create«getEntity(u)»(x)
				 current«getEntity(u)» = x
		}
				    
	    fun edit«getEntity(u)»(x: «getEntity(u)»VO) {
	«IF getEntity(u) != ""»        db.edit«getEntity(u)»(x)
	        current«getEntity(u)» = x
	«ENDIF»
		}

		«IF !contansOnListFragmentInteractionListener.isEmpty»   fun setSelected«getEntity(u)»(x: «getEntity(u)»VO) {
			    current«getEntity(u)» = x
		}
			    
		«ENDIF»
			    
		 fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList), idList)») {
				 db.delete«getEntity(u)»(id)
				 current«getEntity(u)» = null
		 }
				
	«ELSEIF getTask(u).contains('create') && classNameCloud.contains(getEntity(u))»    fun create«getEntity(u)»(x: «getEntity(u)»VO) { 
				 edit«getEntity(u)»(x)
		 }
					    
		fun edit«getEntity(u)»(x: «getEntity(u)»VO) {
			     var obj = get«getEntity(u)»ByPK(x.get«getID(getEntity(u), idList).toFirstUpper»())
			     if (obj == null) {
			         obj = «getEntity(u)».createByPK«getEntity(u)»(x.get«getID(getEntity(u), idList).toFirstUpper»())
				 }
	«FOR par: u.params»		  obj.«par.name» = x.get«par.name.toFirstUpper»()
	«ENDFOR»
				 cdb.persist«getEntity(u)»(obj)
				 current«getEntity(u)» = x
			
		 }
		 
	«ELSEIF getTask(u).contains('edit') && classNameCloud.contains(getEntity(u))»
	«ELSEIF getTask(u).contains('delete') && classNameCloud.contains(getEntity(u))»    fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList),idList)») {
			  val obj = get«getEntity(u)»ByPK(id)
			  if (obj != null) {
			      cdb.delete«getEntity(u)»(obj)
		          «getEntity(u)».kill«getEntity(u)»(id)
		      }
			  current«getEntity(u)» = null	
		}
			
	«ELSEIF getTask(u).contains('list') && classNameCloud.contains(getEntity(u))»
	«IF !contansOnListFragmentInteractionListener.isEmpty»    fun setSelected«getEntity(u)»(x: «getEntity(u)»VO) {
				  current«getEntity(u)» = x
		}
	«ENDIF»
	
	«ELSEIF getTask(u).contains('add') && !featureClassName.isEmpty && classNameCloud.contains(featureClassName.get(0))»    fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
		      var obj = get«featureClassName.get(0)»ByPK(«getID(featureClassName.get(0), idList)»)
		      if (obj == null) {
		          obj = «featureClassName.get(0)».createByPK«featureClassName.get(0)»(«getID(featureClassName.get(0), idList)»)
	          }
		      obj.«getID(featureClassName.get(1), idList)» = «getID(featureClassName.get(1), idList)»
		      cdb.persist«featureClassName.get(0)»(obj)
		      current«featureClassName.get(0)» = «featureClassName.get(0)»VO(obj)
		          
	«IF classNameCloud.contains(featureClassName.get(1))»		var obj2 = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
				if (obj2 == null) {
					obj2 = «featureClassName.get(1)».createByPK«featureClassName.get(1)»(«getID(featureClassName.get(1), idList)»)
				}
				cdb.persist«featureClassName.get(1)»(obj2)
				current«featureClassName.get(1)» = «featureClassName.get(1)»VO(obj2)
	«ENDIF»
		 }
		    
	«ELSEIF getTask(u).contains('remove') && !featureClassName.isEmpty && classNameCloud.contains(featureClassName.get(0))»    fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
			     var obj = get«featureClassName.get(0)»ByPK(«getID(featureClassName.get(0), idList)»)
			     if (obj == null) {
		             obj = «featureClassName.get(0)».createByPK«featureClassName.get(0)»(«getID(featureClassName.get(0), idList)»)
		         }
			     obj.«getID(featureClassName.get(1), idList)» = "Null"
			     cdb.persist«featureClassName.get(0)»(obj)
		         current«featureClassName.get(0)» = «featureClassName.get(0)»VO(obj)
			          
	«IF classNameCloud.contains(featureClassName.get(1))»		var obj2 = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
				if (obj2 == null) {
					obj2 = «featureClassName.get(1)».createByPK«featureClassName.get(1)»(«getID(featureClassName.get(1), idList)»)
				}
				cdb.persist«featureClassName.get(1)»(obj2)
				current«featureClassName.get(1)» = «featureClassName.get(1)»VO(obj2)
	«ENDIF»
		}
		
	«ELSEIF getTask(u).contains('CRUD') && classNameCloud.contains(getEntity(u))»    fun create«getEntity(u)»(x: «getEntity(u)»VO) { 
				  edit«getEntity(u)»(x)
		}
					    
	    fun edit«getEntity(u)»(x: «getEntity(u)»VO) {
			var obj = get«getEntity(u)»ByPK(x.get«getID(getEntity(u).toFirstUpper, idList).toFirstUpper»())
			if (obj == null) {
				obj = «getEntity(u)».createByPK«getEntity(u)»(x.get«getID(getEntity(u), idList).toFirstUpper»())
			}
				
	«FOR par: u.params»		  obj.«par.name» = x.get«par.name.toFirstUpper»()
	«ENDFOR»
			cdb.persist«getEntity(u)»(obj)
			current«getEntity(u)» = x
		}
			
		fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList),idList)») {
				  val obj = get«getEntity(u)»ByPK(id)
				  if (obj != null) {
				      cdb.delete«getEntity(u)»(obj)
				          «getEntity(u)».kill«getEntity(u)»(id)
				      }
				  current«getEntity(u)» = null	
			}
					    
	«IF !contansOnListFragmentInteractionListener.isEmpty»    fun setSelected«getEntity(u)»(x: «getEntity(u)»VO) {
				  current«getEntity(u)» = x
		}
	«ENDIF»
	«ELSEIF getTask(u).contains('classify')»
	«FOR item: u.usecaseBodyElement»
	«IF item instanceof MachineLearning»
	«IF item.type.toString == 'image'»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR parameter: u.params SEPARATOR ', '»«parameter.name»: «IF parameter.type.get.toString == 'Bitmap'»Bitmap«ELSE»«parameter.type.get»«ENDIF»«FOR par: allClassParameterList»«IF parameter.type.ref.get.toString ==  par.substring(par.indexOf('&')+1) && par.substring(par.indexOf('.')+1,par.indexOf('&')) == 'Bitmap'» ,«par.substring(0,par.indexOf('.'))»: Bitmap«ENDIF»«ENDFOR»«ENDFOR»): «u.type.get» {
				val result = imageClassifier.recognizeImage(«FOR par: u.params»«IF par.type.get.toString == 'Bitmap'»«par.name»«ENDIF»«ENDFOR»«FOR par: allClassParameterList»«IF par.substring(par.indexOf('.')+1,par.indexOf('&')) == 'Bitmap'»«par.substring(0,par.indexOf('.'))»«ENDIF»«ENDFOR»)
	«FOR par: u.params»«IF par.type.ref instanceof Class»	        «par.name».«getDerived(getEntity(u), derivedList)» = result[0].title  +": " + result[0].confidence
			    persist«par.name.toFirstUpper»(«par.name»)
	«ENDIF»«ENDFOR»
		    	return result[0].title  +": " + result[0].confidence
			}
				     
	«ELSEIF item.type.toString == 'audio'»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params»«IF par.type.get.toString =='File'»«par.name»: «par.type.get»«ENDIF»«ENDFOR»)«IF u.type !== null»: «u.type.get»«ENDIF» {
				return audioClassifier.recognizeAudio(«FOR par: u.params»«IF par.type.get.toString =='File'»«par.name»«ENDIF»«ENDFOR»)
			}
						     
	«ELSEIF item.type.toString == 'numData'»«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params SEPARATOR ','»«par.name»: «par.type.get»«ENDFOR») «IF u.type !== null»: «u.type.get»«ENDIF» {
			    var result = ""
				lateinit var tflite : Interpreter
			    lateinit var tflitemodel : ByteBuffer
			
			    try{
				    tflitemodel = loadModelFile(assetManager, "«element.modelName».tflite")
			    	tflite = Interpreter(tflitemodel) 
			    } catch(ex: Exception){
				  ex.printStackTrace()
			    }
			        
			    val inputVal: FloatArray = floatArrayOf(
		«FOR exp: element.inputs SEPARATOR ','»
		«IF exp !== null»	            («exp.generateExpression»).toFloat()
		«ENDIF»
		«ENDFOR»
			        )
			    val outputVal: ByteBuffer = ByteBuffer.allocateDirect(«element.outputs.length*4»)
			    outputVal.order(ByteOrder.nativeOrder())
			    tflite.run(inputVal, outputVal)
			    outputVal.rewind()
			        
			  	val labelsList : List<String> = listOf («FOR e: element.outputs SEPARATOR ','»"«e»"«ENDFOR»)
			    val output = FloatArray(«element.outputs.length»)
			        for (i in 0..«element.outputs.length-1») {
			            output[i] = outputVal.float
			        }
			        
			    result = getSortedResult(output, labelsList).get(0).toString()
			        
		«FOR par: u.params»	        «par.name».«getDerived(getEntity(u), derivedList)» = result
			        persist«par.name.toFirstUpper»(«par.name»)
			        «ENDFOR»	
			        
			     return result
			    }
			    
		    data class Recognition(
			     var id: String = "",
			     var title: String = "",
			     var confidence: Float = 0F
			     )  {
				override fun toString(): String {
				     return "$title ($confidence%)"
				}
			}
			    
			private fun getSortedResult(labelProbArray: FloatArray, labelList: List<String>): List<Recognition> {
			    
			       val pq = PriorityQueue(
			           labelList.size,
			           Comparator<Recognition> {
			                   (_, _, confidence1), (_, _, confidence2)
			                 -> confidence1.compareTo(confidence2) * -1
			           })
			    
			      for (i in labelList.indices) {
			           val confidence = labelProbArray[i]
			           pq.add(
			               Recognition("" + i,
			                   if (labelList.size > i) labelList[i] else "Unknown", confidence*100))
			            }
			           val recognitions = ArrayList<Recognition>()
			           val recognitionsSize = Math.min(pq.size, labelList.size)
			    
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
			        	   
			private fun loadModelFile(assetManager: AssetManager, modelPath: String): ByteBuffer {
		        val fileDescriptor = assetManager.openFd(modelPath)
		        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
		        val fileChannel = inputStream.channel
		        val startOffset = fileDescriptor.startOffset
		        val declaredLength = fileDescriptor.declaredLength
		        return fileChannel.map(
		            FileChannel.MapMode.READ_ONLY,
		            startOffset, declaredLength)
		    }
		«ENDIF»«ENDFOR»
		«ELSEIF item.type.toString == 'sensorData'»«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»
		fun classify(x: ArrayList<FloatArray>): String {
	        lateinit var tflite : Interpreter
	        lateinit var tflitemodel : ByteBuffer
	
	        try{
	            tflitemodel = loadModelFile(assetManager, "«element.modelName».tflite")
	            tflite = Interpreter(tflitemodel)
	        } catch(ex: Exception){
	            ex.printStackTrace()
	        }
	
	        val byteBuffer = ByteBuffer.allocateDirect(4 * «element.size1» * «element.size2» )
	        for (j in x) {
	«FOR i: 0..element.size2 - 1»        	byteBuffer.putFloat(j[1]/4000)
«««	            byteBuffer.putFloat(j[1])
«««	            byteBuffer.putFloat(j[2])
	«ENDFOR»
	        }
	        
	        val labelsList : List<String> = listOf («FOR e: element.outputs SEPARATOR ','»"«e»"«ENDFOR»)
	        val outputVal: ByteBuffer = ByteBuffer.allocateDirect(«element.outputs.length*4»)
	        outputVal.order(ByteOrder.nativeOrder())
	        tflite.run(byteBuffer, outputVal)
	        outputVal.rewind()
	        
			val output = FloatArray(«element.outputs.length»)
			for (i in 0..«element.outputs.length-1») {
			    output[i] = outputVal.float
			}
	
		    res = getSortedResult(output, labelsList).get(0).toString()
	        return res
	    }
	    
			    data class Recognition(
			            var id: String = "",
			            var title: String = "",
			            var confidence: Float = 0F
			        )  {
			            override fun toString(): String {
			                return "$title ($confidence%)"
			            }
			        }
			    
			private fun getSortedResult(labelProbArray: FloatArray, labelList: List<String>): List<Recognition> {
			    
			    val pq = PriorityQueue(
			        labelList.size,
			        Comparator<Recognition> {
			              (_, _, confidence1), (_, _, confidence2)
			              -> confidence1.compareTo(confidence2) * -1
			        })
			    
			    for (i in labelList.indices) {
			        val confidence = labelProbArray[i]
			        pq.add(
			        Recognition("" + i,
			         	if (labelList.size > i) labelList[i] else "Unknown", confidence*100))
			    }
			    val recognitions = ArrayList<Recognition>()
			    val recognitionsSize = Math.min(pq.size, labelList.size)
			    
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
			        
			private fun loadModelFile(assetManager: AssetManager, modelPath: String): ByteBuffer {
			        val fileDescriptor = assetManager.openFd(modelPath)
			        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
			        val fileChannel = inputStream.channel
			        val startOffset = fileDescriptor.startOffset
			        val declaredLength = fileDescriptor.declaredLength
			        return fileChannel.map(
			            FileChannel.MapMode.READ_ONLY,
			            startOffset, declaredLength)
			}
		«ENDIF»«ENDFOR»
		
	«ENDIF»
	«ENDIF»
	«ENDFOR»
	
	«ELSEIF getTask(u).contains('searchBy') && classNamePersistent.contains(getEntity(u))»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»: «IF par.type.get.toString != 'Int' && par.type.get.toString != 'Float' && par.type.get.toString != 'Double' && par.type.get.toString != 'Boolean'»String«ELSE»«par.type.get»«ENDIF»«ENDIF»«ENDFOR») : ArrayList<«getEntity(u)»> {
	«IF classNamePersistent.contains(getEntity(u)) »		val itemsList: ArrayList<«getEntity(u)»> = ArrayList()
				current«getEntity(u)»s = db.list«getEntity(u)»()«ENDIF»
				for (x in current«getEntity(u)»s.indices) {
					if ( current«getEntity(u)»s[x].get«getSearchName(u).toFirstUpper»() == «FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»«ENDIF»«ENDFOR») {
						val vo: «getEntity(u)»VO = current«getEntity(u)»s[x]
					    val itemx = «getEntity(u)».createByPK«getEntity(u)»(vo.get«getID(getEntity(u),idList).toFirstUpper»())
		«FOR bean: getParameterList(getEntity(u), allClassParameterList)»				    itemx.«bean» = vo.get«bean.toFirstUpper»()
		«ENDFOR»
						itemsList.add(itemx)
					}
				}
				return itemsList
			}
		fun «u.fullyQualifiedName.lastSegment.toFirstLower»(): ArrayList<String> {
	«IF classNamePersistent.contains(getEntity(u)) »		current«getEntity(u)»s = db.list«getEntity(u)»()«ENDIF»
			val res: ArrayList<String> = ArrayList()
			for (x in current«getEntity(u)»s.indices) {
				res.add(current«getEntity(u)»s[x].get«getSearchName(u).toFirstUpper»().toString())
			}
			return res
		}
		
	«ELSEIF getTask(u).contains('searchBy') && classNameCloud.contains(getEntity(u))»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»: «IF par.type.get.toString != 'Int' && par.type.get.toString != 'Float' && par.type.get.toString != 'Double' && par.type.get.toString != 'Boolean'»String«ELSE»«par.type.get»«ENDIF»«ENDIF»«ENDFOR») : ArrayList<«getEntity(u)»> {
				var itemsList = ArrayList<«getEntity(u)»>()
				for (x in current«getEntity(u)»s.indices) {
					if ( current«getEntity(u)»s[x].get«getSearchName(u).toFirstUpper»() == «FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»«ENDIF»«ENDFOR») {
						val vo: «getEntity(u)»VO = current«getEntity(u)»s[x]
					    val itemx = «getEntity(u)».createByPK«getEntity(u)»(vo.get«getID(getEntity(u),idList).toFirstUpper»())
		«FOR bean: getParameterList(getEntity(u), allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
		«ENDFOR»
						itemsList.add(itemx)
					}
				}
				return itemsList
			}
			
		
		fun «u.fullyQualifiedName.lastSegment.toFirstLower»(): ArrayList<String> {
			val res: ArrayList<String> = ArrayList()
			for (x in current«getEntity(u)»s.indices) {
				res.add(current«getEntity(u)»s[x].get«getSearchName(u).toFirstUpper»().toString())
			}
			return res
		}
			
	«ELSE»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«getParameters(u.params,u.usecaseBodyElement)»)«IF u.type !== null»: «u.type.get»«ENDIF» {
	«FOR e : u.usecaseBodyElement»
	«IF e.activity instanceof Activity»«FOR s : e.activity.statements»«IF s instanceof ExecuteExpression»«IF s instanceof BasicStatements»«IF s instanceof ReturnStatement»
	«changereturnStatement(returnStatement)»
	«ENDIF»«ENDIF»«ENDIF»«ENDFOR»«ENDIF»«ENDFOR»
	«IF returnStatement»«changereturnStatement(returnStatement)»«FOR element : u.usecaseBodyElement»«IF element.activity instanceof Activity»«element.activity.generateActivity»«ENDIF»
	«ENDFOR»
	«ELSE»	      var result = «IF u.type !== null»«getValueofDataType(u.type.get.toString)»«ELSE»""«ENDIF»
	«FOR element : u.usecaseBodyElement»«IF element.activity instanceof Activity»«element.activity.generateActivity»«ENDIF»
	«ENDFOR»
		return result
	«ENDIF»
		}
		          
	«ENDIF»
	«ENDFOR»

	«IF classNamePersistent.length > 0 »
	«FOR className : classNamePersistent»«IF classPreference != className»	fun list«className»(): ArrayList<«className»VO> {
	        current«className»s = db.list«className»()
			
	        return current«className»s
		}
	
		fun listAll«className»(): ArrayList<«className»> {	
			current«className»s = db.list«className»()
			var res = ArrayList<«className»>()
				for (x in current«className»s.indices) {
						val vo: «className»VO = current«className»s[x]
					    val itemx = «className».createByPK«className»(vo.get«getID(className,idList).toFirstUpper»())
		«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
		«ENDFOR»
				res.add(itemx)
			}
			return res
		}
	
	    fun stringList«className»(): ArrayList<String> {
	        current«className»s = db.list«className»()
	        val res: ArrayList<String> = ArrayList()
	        for (x in current«className»s.indices) {
	            res.add(current«className»s[x].toString())
	        }
	        return res
	    }
	
	    fun get«className.toFirstUpper»ByPK(value: «getIDType(getID(className, idList), idList)»): «className»? {
	        val res: ArrayList<«className»VO> = db.searchBy«className»«getID(className, idList)»(value)
		        return if (res.isEmpty()) {
		            null
		        } else {
		            val vo: «className»VO = res[0]
		            val itemx = «className».createByPK«className»(value)
	«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
	«ENDFOR»
		            itemx
		        }
	    }
	    
	    fun retrieve«className»(value: «getIDType(getID(className, idList), idList)»): «className»? {
	        return get«className»ByPK(value)
	    }
	
	    fun all«className»«getID(className.toFirstUpper, idList).toFirstUpper»s(): ArrayList<String> {
	        current«className»s = db.list«className»()
	        val res: ArrayList<String> = ArrayList()
	            for («className.toLowerCase» in current«className»s.indices) {
	                res.add(current«className»s[«className.toLowerCase»].get«getID(className, idList).toFirstUpper»())
	            }
	        return res
	    }

	    fun setSelected«className»(i: Int) {
	        if (i < current«className»s.size) {
	            current«className» = current«className»s[i]
	        }
	    }
	
	    fun getSelected«className»(): «className»VO? {
	        return current«className»
	    }
	
	    fun persist«className»(x: «className») {
	        val vo = «className»VO(x)
	        db.edit«className»(vo)
	        current«className» = vo
	    }
		
	«ELSE»	fun list«className»(): ArrayList<«className»VO> {
			 	get«className»()
		        return current«className»s
			}
		
			fun listAll«className»(): ArrayList<«className»> {	
				current«className»s = list«className»()
				var res = ArrayList<«className»>()
					for (x in current«className»s.indices) {
							val vo: «className»VO = current«className»s[x]
						    val itemx = «className».createByPK«className»(vo.get«getID(className,idList).toFirstUpper»())
			«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
			«ENDFOR»
					res.add(itemx)
				}
				return res
			}
		
		    fun stringList«className»(): ArrayList<String> {
		        current«className»s = list«className»()
		        val res: ArrayList<String> = ArrayList()
		        for (x in current«className»s.indices) {
		            res.add(current«className»s[x].toString())
		        }
		        return res
		    }
		
		    fun get«className.toFirstUpper»ByPK(value: «getIDType(getID(className, idList), idList)»): «className»? {
		        val res: ArrayList<«className»VO> = list«className»()
			        return if (res.isEmpty()) {
			            null
			        } else {
			            val vo: «className»VO = res[0]
			            val itemx = «className».createByPK«className»(value)
		«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
		«ENDFOR»
			            itemx
			        }
		    }
		    
		    fun retrieve«className»(value: «getIDType(getID(className, idList), idList)»): «className»? {
		        return get«className»ByPK(value)
		    }
		
		    fun all«className»«getID(className.toFirstUpper, idList).toFirstUpper»s(): ArrayList<String> {
		        current«className»s = list«className»()
		        val res: ArrayList<String> = ArrayList()
		            for («className.toLowerCase» in current«className»s.indices) {
		                res.add(current«className»s[«className.toLowerCase»].get«getID(className, idList).toFirstUpper»())
		            }
		        return res
		    }
	
		    fun setSelected«className»(i: Int) {
		        if (i < current«className»s.size) {
		            current«className» = current«className»s[i]
		        }
		    }
		
		    fun getSelected«className»(): «className»VO? {
		        return current«className»
		    }
		
		    fun persist«className»(x: «className») {
		        val vo = «className»VO(x)
		        create«className»(vo)
		        current«className» = vo
		    }
					
	«ENDIF»
	«ENDFOR»
	«ENDIF»
	
	«IF classNameCloud.length > 0 »«FOR className : classNameCloud»
	    	fun list«className»(): ArrayList<«className»VO> {
				  val «className.toFirstLower»s: ArrayList<«className»> = «className».«className.toFirstLower»AllInstances
				  current«className»s.clear()
				  for (i in «className.toFirstLower»s.indices) {
				       current«className»s.add(«className»VO(«className.toFirstLower»s[i]))
				  }
					      
				 return current«className»s
			}
			
			fun listAll«className»(): ArrayList<«className»> {
				  val «className.toFirstLower»s: ArrayList<«className»> = «className».«className.toFirstLower»AllInstances    
				  return «className.toFirstLower»s
			}
			

					    
		    fun stringList«className»(): ArrayList<String> {
		        val res: ArrayList<String> = ArrayList()
		        for (x in current«className»s.indices) {
		            res.add(current«className»s[x].toString())
		        }
		        return res
		    }
		
		    fun get«className»ByPK(value: «getIDType(getID(className, idList), idList)»): «className»? {
		        return «className».«className.toFirstLower»Index[value]
		    }
		    
		    fun retrieve«className»(value: «getIDType(getID(className, idList), idList)»): «className»? {
		            return get«className»ByPK(value)
		    }
		
		    fun all«className»«getID(className, idList).toFirstUpper»s(): ArrayList<String> {
		        val res: ArrayList<String> = ArrayList()
		            for (x in current«className»s.indices) {
		                res.add(current«className»s[x].get«getID(className, idList).toFirstUpper»())
		            }
		        return res
		    }
		    
		    fun setSelected«className»(i: Int) {
		        if (i < current«className»s.size) {
		            current«className» = current«className»s[i]
		        }
		    }
		
		    fun getSelected«className»(): «className»VO? {
		        return current«className»
		    }
		
		    fun persist«className»(x: «className») {
		        val vo = «className»VO(x)
		        cdb.persist«className»(x)
		        current«className» = vo
		    }

		«ENDFOR»
		«ENDIF»
		«IF sensorList.length >0»
			
			fun startSensors () {
			«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»        if (!«sensor.toLowerCase.replace("_","").replace("c","C")».sensorExists()){
						            currentSensor.set«sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»("No «sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper» Sensor")
						        }
						        else {
						            «sensor.toLowerCase.replace("_","").replace("c","C")».startSensor()
						        }
			«ELSE»        if (!«sensor.toLowerCase».sensorExists()){
									            currentSensor.set«sensor.toLowerCase.toFirstUpper»("No «sensor.toLowerCase.toFirstUpper» Sensor")
									        }
									        else {
									            «sensor.toLowerCase».startSensor()
									        }
			«ENDIF»
			«ENDFOR»
			}        
			
			fun stopSensors () {
			«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»            if («sensor.toLowerCase.replace("_","").replace("c","C")».sensorExists()){
				«sensor.toLowerCase.replace("_","").replace("c","C")».stopSensor()
			}
			«ELSE»            if («sensor.toLowerCase».sensorExists()){
							«sensor.toLowerCase».stopSensor()
						}
			«ENDIF»
			«ENDFOR»
			}
			
			fun setHandler() {
			«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»        «sensor.toLowerCase.replace("_","").replace("c","C")».setHandler(handler)
			«ELSE»        «sensor.toLowerCase».setHandler(handler)
			«ENDIF»
			«ENDFOR»
			}
			
			    	// Handle messages
			        private val handler: Handler = object : Handler(Looper.getMainLooper()) {
					/*
			         * handleMessage() defines the operations to perform when
			         * the Handler receives a new Message to process.
			         */
					override fun handleMessage(inputMessage: Message) {
						// Gets the image task from the incoming Message object.
						val sensorEvent = inputMessage.obj as MySensorEvent
						«FOR sensor: sensorList»«IF mlTask.contains("sensorData") && mlTask.contains(sensor.toLowerCase)»
						val «sensor.toLowerCase»Array: ArrayList<FloatArray> = ArrayList()
						«ENDIF»«ENDFOR»
			
			«FOR sensor: sensorList SEPARATOR 'else'»if (sensorEvent.type == SensorType.«sensor»){
						   currentSensor.set«IF sensor.toLowerCase == 'step_counter'»«sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»(sensorEvent.value)

		«IF mlTask.contains("sensorData") && mlTask.contains(sensor.toLowerCase)»	«sensor.toLowerCase»Array.add(sensorEvent.data«sensor.toLowerCase.toFirstUpper»)
		classify(«sensor.toLowerCase»Array)
		«sensor.toLowerCase»Array.clear()
		«ENDIF»
			}        
			«ENDFOR»
					}
				}
			
			    fun listSensors(): SensorVO {
			        return currentSensor
			    }
			    
		«ENDIF»
		
	}
	'''	
	}
	
	def String machineLearningParmeter (MachineLearning ml) {
		'''«IF  ml.inputs !== null»
		   «FOR par: ml.inputs SEPARATOR ', '»
		   «IF  par instanceof BasicExpression»
		   «par.generateExpression»: Float
		  «ENDIF»
		   «ENDFOR»
		   «ENDIF»'''
	}
	
	def String machineLearningParmeter2 (MachineLearning ml) {
		'''«IF  ml.inputs !== null»
		   «FOR par: ml.inputs SEPARATOR ', '»
		   «IF  par instanceof BasicExpression»
		   «par.generateExpression»
		  «ENDIF»
		   «ENDFOR»
		   «ENDIF»'''
	}
	
/**
 *    
 * ModelFacade Room Class
 * 
 */
	
	def String generateModelFacadeRoomClassKotlin(List<Usecase> usecase, List<String> classNameCloud, List<String> classNamePersistent,  List<String> allClassParameterList, List<String> idList, String appName, String mlTask, List<String> sensorList, List<String> featureClassName, List<String> derivedList, String classPreference) {
	returnStatement = false
	'''
	package com.example.«appName»
	
	import android.content.Context
	«IF classNamePersistent.length > 0»
	import androidx.lifecycle.LiveData
	import androidx.lifecycle.asLiveData
	import kotlinx.coroutines.flow.Flow
	import kotlinx.coroutines.flow.map
	import java.util.ArrayList
	«ENDIF»
	«IF mlTask.contains("imageClassification")»import android.graphics.Bitmap«ENDIF»
	«IF mlTask.contains("imageClassification") || mlTask.contains("audioClassification") || mlTask.contains("numDataClassification") || mlTask.contains("sensorData")»import android.content.res.AssetManager
	import org.tensorflow.lite.Interpreter
	«ENDIF»
	«IF mlTask.contains("numDataClassification") || mlTask.contains("sensorData")»
	import java.io.FileInputStream
	import java.nio.ByteBuffer
	import java.nio.ByteOrder
	import java.nio.channels.FileChannel
	import java.util.*
	«ENDIF»
	«IF sensorList.length >0»
	import android.os.Handler
	import android.os.Looper
	import android.os.Message
	«ENDIF»
	
	class ModelFacade private constructor(context: Context) {
	
	«IF classNameCloud.length > 0»    private var cdb: FirebaseDB = FirebaseDB.getInstance()«ENDIF»
	«IF mlTask.contains("imageClassification") || mlTask.contains("audioClassification") || mlTask.contains("numDataClassification") || mlTask.contains("sensorData")»    private val assetManager: AssetManager = context.assets«ENDIF»
	«IF classNameCloud.length > 0 || classNamePersistent.length > 0»    private val fileSystem: FileAccessor by lazy { FileAccessor(context) }«ENDIF»
	«IF mlTask.contains("imageClassification")»    private val imageClassifier : ImageClassifier by lazy {  ImageClassifier(context) }«ENDIF»
	«IF mlTask.contains("audioClassification")»    private val audioClassifier: AudioClassifier by lazy {  AudioClassifier(context) }«ENDIF»

	«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»    private var «sensor.toLowerCase.replace("_","").replace("c","C")»: «sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»SensorManager = «sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»SensorManager(context)
	«ELSE»    private var «sensor.toLowerCase»: «sensor.toLowerCase.toFirstUpper»SensorManager = «sensor.toLowerCase.toFirstUpper»SensorManager(context)
	«ENDIF»
	«ENDFOR»
	«IF sensorList.length >0»  var currentSensor = SensorVO ()	
	var res = ""«ENDIF»
	
	«IF classPreference.length > 0»   private var current«classPreference»: «classPreference»VO? = null
			private var current«classPreference»s: ArrayList<«classPreference»VO> = ArrayList()
	«ENDIF»
	«IF classNameCloud.length > 0 »«FOR className : classNameCloud»«IF classPreference != className»    private var current«className»: «className»VO? = null
	    private var current«className»s: ArrayList<«className»VO> = ArrayList()
	«ENDIF»«ENDFOR»
	«ENDIF»
	
	    init {
	    	//init
	«IF classPreference.length > 0»    ModelPreferencesManager.with(context, "«classPreference»DATA")
		current«classPreference» = get«classPreference»()
	«ENDIF»
    }
	
	    companion object {
	«IF classNamePersistent.length > 0»    	private val repository by lazy { Repository() }«ENDIF»
	        private var instance: ModelFacade? = null
	        fun getInstance(context: Context): ModelFacade {
	            return instance ?: ModelFacade(context)
	        }
	    }
	    
	«IF classNameCloud.length > 0 »	    /* This metatype code requires OclType.java, OclAttribute.java, OclOperation.java */
		    fun initialiseOclTypes() {«FOR className : classNameCloud»	    val «className.toFirstLower»OclType: OclType = OclType.createByPKOclType("«className»")
	        «className.toFirstLower»OclType.setMetatype(«className»::class.java)
	«ENDFOR»
	    }
	«ENDIF»

	«IF classNamePersistent.length > 0 »«FOR className : classNamePersistent»«IF classPreference != className»    val all«className»s: LiveData<List<«className»Entity>> = repository.all«className»s.asLiveData()

	«FOR att: getParameterwithTypeList(className, allClassParameterList)»    val all«className»«att.substring(0,att.indexOf('.')).toFirstUpper»s: LiveData<List<«IF att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»String«ELSE»«att.substring(att.indexOf('.')+1)»«ENDIF»>> = repository.all«className»«att.substring(0,att.indexOf('.'))»s.asLiveData()
	«ENDFOR»
	    private var current«className»: «className»Entity? = null
	    private var current«className»s: List<«className»Entity> = ArrayList()
		    
	«FOR att: getParameterwithTypeList(className, allClassParameterList)»    fun searchBy«className»«att.substring(0,att.indexOf('.'))»(searchQuery: «IF att.substring(att.indexOf('.')+1) == 'Bitmap' || att.substring(att.indexOf('.')+1) == 'Date' || getValueofDataType(att.substring(att.indexOf('.')+1).toString) == ''»String«ELSE»«att.substring(att.indexOf('.')+1)»«ENDIF»): LiveData<List<«className»Entity>>  {
	        return repository.searchBy«className»«att.substring(0,att.indexOf('.'))»(searchQuery).asLiveData()
	    }
	    
	«ENDFOR»
	
		fun get«className»ByPK(value: «getIDType(getID(className, idList), idList)»): Flow<«className»> {
	        val res: Flow<List<«className»Entity>> = repository.searchBy«className»«getID(className.toFirstUpper, idList)»(value)
	        return res.map { «className.toFirstLower» ->
	            val itemx = «className».createByPK«className»(value)
	            if («className.toFirstLower».isNotEmpty()) {
	«FOR att: getParameterList(className, allClassParameterList)»            itemx.«att» = «className.toFirstLower»[0].«att»
	«ENDFOR»
	            }
	            itemx
	        }
	    }
	    
	«ENDIF»«ENDFOR»«ENDIF»
	«FOR u: usecase»«IF getTask(u).contains('createProfile') && classPreference.contains(getEntity(u))»	fun get«classPreference»() : «classPreference»VO? {
		      current«classPreference»s.clear()
		      current«classPreference» = ModelPreferencesManager.get<«classPreference»>("KEY«classPreference»")?.let { «classPreference»VO(it) }
		  	  current«classPreference»?.let { current«classPreference»s.add(0, it) }
		  	  return current«classPreference»
	    }
		    
		fun create«classPreference»(x: «classPreference»VO) {
		      ModelPreferencesManager.put(x, "KEY«classPreference»")
		      current«classPreference» = x
		      current«classPreference»?.let { current«classPreference»s.add(0, it) }
		}
	«ELSEIF  getTask(u).contains('list') && classNamePersistent.contains(getEntity(u))»
	«IF !contansOnListFragmentInteractionListener.isEmpty»   fun setSelected«getEntity(u)»(x: «getEntity(u)»«IF classPreference == getEntity(u)»VO«ELSE»Entity«ENDIF») {
		     current«getEntity(u)» = x
		}
		    
	«ENDIF»
	«ELSEIF getTask(u).contains('delete')  && classNamePersistent.contains(getEntity(u))»   suspend fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList), idList)») {
	        repository.delete«getEntity(u)»(id)
	        current«getEntity(u)» = null
	    }
	    
	«ELSEIF getTask(u).contains('create') && classNamePersistent.contains(getEntity(u))»    suspend fun create«getEntity(u)»(x: «getEntity(u)»Entity) {
	        repository.create«getEntity(u)»(x)
	        current«getEntity(u)» = x
	    }
	    
	    suspend fun edit«getEntity(u)»(x: «getEntity(u)»Entity) {
	    	        repository.update«getEntity(u)»(x)
	    	        current«getEntity(u)» = x
	    }	    
	    
	«ELSEIF getTask(u).contains('edit') && classNamePersistent.contains(getEntity(u))»
	«ELSEIF getTask(u).contains('add') && !featureClassName.isEmpty && classNamePersistent.contains(featureClassName.get(0))»	   suspend fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
		    repository.«u.name»(«getID(featureClassName.get(1), idList)»,«getID(featureClassName.get(0), idList)»)
	«IF classNamePersistent.contains(featureClassName.get(1))»«IF classPreference == featureClassName.get(1)»	    current«featureClassName.get(1)» = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)?.let { «featureClassName.get(1)»VO(it) }«ELSE»	    current«featureClassName.get(1)» = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)?.let { «featureClassName.get(1)»Entity(«getID(featureClassName.get(1), idList)»,«getID(featureClassName.get(0), idList)») }«ENDIF»
	«ELSE»	    val obj = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
	        current«featureClassName.get(1)» = obj?.let { «featureClassName.get(1)»VO(it) }
	«ENDIF» 
	    }
	    
	«ELSEIF getTask(u).contains('remove') && !featureClassName.isEmpty && classNamePersistent.contains(featureClassName.get(0))»	 suspend fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
	        repository.«u.name»("NULL", «getID(featureClassName.get(0), idList)»)
	«IF classNamePersistent.contains(featureClassName.get(1))»«IF classPreference == featureClassName.get(1)»	    current«featureClassName.get(1)» = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)?.let { «featureClassName.get(1)»VO(it) }«ELSE»	    current«featureClassName.get(1)» = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)?.let { «featureClassName.get(1)»Entity(«getID(featureClassName.get(1), idList)»,«getID(featureClassName.get(0), idList)») }«ENDIF»
	«ELSE»	    val obj = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
	        current«featureClassName.get(1)» = obj?.let { «featureClassName.get(1)»VO(it) }
	«ENDIF»
	 	    }
	    
	«ELSEIF getTask(u).contains('CRUD') && classNamePersistent.contains(getEntity(u))»	  suspend fun create«getEntity(u)»(x: «getEntity(u)»Entity) {
		    repository.create«getEntity(u)»(x)
		    current«getEntity(u)» = x
		}
	    
	    suspend fun edit«getEntity(u)»(x: «getEntity(u)»Entity) {
			 repository.update«getEntity(u)»(x)
	         current«getEntity(u)» = x
	    }
			    
«««		suspend fun list«getEntity(u)»(): List<«getEntity(u)»Entity> {
«««		     current«getEntity(u)»s = repository.list«getEntity(u)»()
«««		     return current«getEntity(u)»s
«««		}
«««		
	«IF !contansOnListFragmentInteractionListener.isEmpty»   fun setSelected«getEntity(u)»(x: «getEntity(u)»Entity) {
			 current«getEntity(u)» = x
		}
			    
	«ENDIF»    
	    suspend fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList), idList)») {
	  		  repository.delete«getEntity(u)»(id)
	  		  current«getEntity(u)» = null
	  	}
	  				
	«ELSEIF getTask(u).contains('create') && classNameCloud.contains(getEntity(u))»    fun create«getEntity(u)»(x: «getEntity(u)»VO) { 
			  edit«getEntity(u)»(x)
		}
					
		fun edit«getEntity(u)»(x: «getEntity(u)»VO) {
			  var obj = get«getEntity(u)»ByPK(x.get«getID(getEntity(u).toFirstUpper, idList).toFirstUpper»())
			  if (obj == null) {
			      obj = «getEntity(u)».createByPK«getEntity(u)»(x.get«getID(getEntity(u), idList).toFirstUpper»())
			  }
	«FOR par: u.params»		  obj.«par.name» = x.get«par.name.toFirstUpper»()
	«ENDFOR»
			  cdb.persist«getEntity(u)»(obj)
			  current«getEntity(u)» = x
		 }		
			
		fun search«getEntity(u)»ById(search: String) : «getEntity(u)»VO {
			var res = «getEntity(u)»VO()
			for (x in current«getEntity(u)»s.indices) {
				if ( current«getEntity(u)»s[x].get«getID(getEntity(u), idList).toFirstUpper»().toString() == search)
				res = current«getEntity(u)»s[x]
			}
			return res
		}
		
	«ELSEIF getTask(u).contains('edit') && classNameCloud.contains(getEntity(u))»
	«ELSEIF getTask(u).contains('delete') && classNameCloud.contains(getEntity(u))»	  fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList),idList)») {
			  val obj = get«getEntity(u)»ByPK(id)
			  if (obj != null) {
				  cdb.delete«getEntity(u)»(obj)
				  «getEntity(u)».kill«getEntity(u)»(id)
			   }
			   current«getEntity(u)» = null	
			}
			
	«ELSEIF getTask(u).contains('list') && classNameCloud.contains(getEntity(u))»
	«IF !contansOnListFragmentInteractionListener.isEmpty»	fun setSelected«getEntity(u)»(x: «getEntity(u)»VO) {
			current«getEntity(u)» = x
		}
	«ENDIF»
				    
	«ELSEIF getTask(u).contains('add') && !featureClassName.isEmpty && classNameCloud.contains(featureClassName.get(0))»    fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
			var obj = get«featureClassName.get(0)»ByPK(«getID(featureClassName.get(0), idList)»)
		    if (obj == null) {
	            obj = «featureClassName.get(0)».createByPK«featureClassName.get(0)»(«getID(featureClassName.get(0), idList)»)
	        }
		    obj.«getID(featureClassName.get(1), idList)» = «getID(featureClassName.get(1), idList)»
	        cdb.persist«featureClassName.get(0)»(obj)
	        current«featureClassName.get(0)» = «featureClassName.get(0)»VO(obj)
	
	«IF classNameCloud.contains(featureClassName.get(1))»		var obj2 = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
				if (obj2 == null) {
					obj2 = «featureClassName.get(1)».createByPK«featureClassName.get(1)»(«getID(featureClassName.get(1), idList)»)
				}
				cdb.persist«featureClassName.get(1)»(obj2)
				current«featureClassName.get(1)» = «featureClassName.get(1)»VO(obj2)
	«ENDIF»
		}
			    
	«ELSEIF getTask(u).contains('remove') && !featureClassName.isEmpty && classNameCloud.contains(featureClassName.get(0))»    fun «u.name»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
			var obj = get«featureClassName.get(0)»ByPK(«getID(featureClassName.get(0), idList)»)
			if (obj == null) {
		        obj = «featureClassName.get(0)».createByPK«featureClassName.get(0)»(«getID(featureClassName.get(0), idList)»)
			}
			obj.«getID(featureClassName.get(1), idList)» = "Null"
			cdb.persist«featureClassName.get(0)»(obj)
			current«featureClassName.get(0)» = «featureClassName.get(0)»VO(obj)
				          
	«IF classNameCloud.contains(featureClassName.get(1))»		var obj2 = get«featureClassName.get(1)»ByPK(«getID(featureClassName.get(1), idList)»)
				if (obj2 == null) {
					obj2 = «featureClassName.get(1)».createByPK«featureClassName.get(1)»(«getID(featureClassName.get(1), idList)»)
				}
				cdb.persist«featureClassName.get(1)»(obj2)
				current«featureClassName.get(1)» = «featureClassName.get(1)»VO(obj2)
	«ENDIF»
		}
		
	«ELSEIF getTask(u).contains('CRUD') && classNameCloud.contains(getEntity(u))»    fun create«getEntity(u)»(x: «getEntity(u)»VO) { 
			edit«getEntity(u)»(x)
		}
					    
	    fun edit«getEntity(u)»(x: «getEntity(u)»VO) {
			var obj = get«getEntity(u)»ByPK(x.get«getID(getEntity(u).toFirstUpper, idList).toFirstUpper»())
			if (obj == null) {
				obj = «getEntity(u)».createByPK«getEntity(u)»(x.get«getID(getEntity(u), idList).toFirstUpper»())
		    }
				
	«FOR par: u.params»		  obj.«par.name» = x.get«par.name.toFirstUpper»()
	«ENDFOR»
			cdb.persist«getEntity(u)»(obj)
			current«getEntity(u)» = x
		}
			
		fun search«getEntity(u)»ById(search: String) : «getEntity(u)»VO {
			var res = «getEntity(u)»VO()
			for (x in current«getEntity(u)»s.indices) {
				if ( current«getEntity(u)»s[x].get«getID(getEntity(u), idList).toFirstUpper»().toString() == search)
				res = current«getEntity(u)»s[x]
			}
			return res
		}
		
	  	fun delete«getEntity(u)»(id: «getIDType(getID(getEntity(u), idList),idList)») {
			  val obj = get«getEntity(u)»ByPK(id)
			  if (obj != null) {
				  cdb.delete«getEntity(u)»(obj)
				  «getEntity(u)».kill«getEntity(u)»(id)
			   }
			   current«getEntity(u)» = null	
		}
			
«««		fun list«getEntity(u)»(): List<«getEntity(u)»VO> {
«««	«IF classNameCloud.length > 0»        val «getEntity(u).toFirstLower»s: ArrayList<«getEntity(u)»> = «getEntity(u)».«getEntity(u)»_allInstances
«««			   current«getEntity(u)»s.clear()
«««			   for (i in «getEntity(u).toFirstLower»s.indices) {
«««				   current«getEntity(u)»s.add(«getEntity(u)»VO(«getEntity(u).toFirstLower»s[i]))
«««			   }
«««				        
«««	«ENDIF»
«««				return current«getEntity(u)»s
«««		}
«««				    
	«IF !contansOnListFragmentInteractionListener.isEmpty»	fun setSelected«getEntity(u)»(x: «getEntity(u)»VO) {
			current«getEntity(u)» = x
		}
	«ENDIF»
				    
«««	3«ELSEIF getTask(u).contains('imageClassification')»
«««	«ELSEIF getTask(u).contains('numDataClassification')»
«««	«ELSEIF getTask(u).contains('audioClassification')»
	«ELSEIF getTask(u).contains('classify')»
	«FOR item: u.usecaseBodyElement»
	«IF item instanceof MachineLearning»
	«IF item.type.toString == 'image'  && classNameCloud.contains(getEntity(u))»     fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR parameter: u.params SEPARATOR ', '»«parameter.name»: «IF parameter.type.get.toString == 'Bitmap'»Bitmap«ELSE»«parameter.type.get»«ENDIF»«FOR par: allClassParameterList»«IF parameter.type.ref.get.toString ==  par.substring(par.indexOf('&')+1) && par.substring(par.indexOf('.')+1,par.indexOf('&')) == 'Bitmap'» ,«par.substring(0,par.indexOf('.'))»: Bitmap«ENDIF»«ENDFOR»«ENDFOR»): «u.type.get» {
					val result = imageClassifier.recognizeImage(«FOR par: u.params»«IF par.type.get.toString == 'Bitmap'»«par.name»«ENDIF»«ENDFOR»«FOR par: allClassParameterList»«IF par.substring(par.indexOf('.')+1,par.indexOf('&')) == 'Bitmap'»«par.substring(0,par.indexOf('.'))»«ENDIF»«ENDFOR»)
		«FOR par: u.params»«IF par.type.ref instanceof Class»	        «par.name».«getDerived(getEntity(u), derivedList)» = result[0].title  +": " + result[0].confidence
				    persist«par.name.toFirstUpper»(«par.name»)
		«ENDIF»«ENDFOR»
			    	return result[0].title  +": " + result[0].confidence
				}
					     
	«ELSEIF item.type.toString == 'image'  && classNamePersistent.contains(getEntity(u))»    suspend fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR parameter: u.params SEPARATOR ', '»«parameter.name»: «IF parameter.type.get.toString == 'Bitmap'»Bitmap«ELSE»«parameter.type.get»«ENDIF»«FOR par: allClassParameterList»«IF parameter.type.ref.get.toString ==  par.substring(par.indexOf('&')+1) && par.substring(par.indexOf('.')+1,par.indexOf('&')) == 'Bitmap'» ,«par.substring(0,par.indexOf('.'))»: Bitmap«ENDIF»«ENDFOR»«ENDFOR»): «u.type.get» {
					val result = imageClassifier.recognizeImage(«FOR par: u.params»«IF par.type.get.toString == 'Bitmap'»«par.name»«ENDIF»«ENDFOR»«FOR par: allClassParameterList»«IF par.substring(par.indexOf('.')+1,par.indexOf('&')) == 'Bitmap'»«par.substring(0,par.indexOf('.'))»«ENDIF»«ENDFOR»)
		«FOR par: u.params»«IF par.type.ref instanceof Class»	        «par.name».«getDerived(getEntity(u), derivedList)» = result[0].title  +": " + result[0].confidence
				    persist«par.name.toFirstUpper»(«par.name»)
		«ENDIF»«ENDFOR»
			    	return result[0].title  +": " + result[0].confidence
				}
					     
	«ELSEIF item.type.toString == 'audio'»     fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params»«IF par.type.get.toString =='File'»«par.name»: «par.type.get»«ENDIF»«ENDFOR»): «u.type.get» {
				return audioClassifier.recognizeAudio(«FOR par: u.params»«IF par.type.get.toString =='File'»«par.name»«ENDIF»«ENDFOR»)
			}
				    
	«ELSEIF item.type.toString == 'numData'»«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»    «IF classNamePersistent.length > 0»suspend «ENDIF»fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params SEPARATOR ','»«par.name»: «par.type.get»«ENDFOR») «IF u.type !== null»: «u.type.get»«ENDIF» {
		        var result = ""
			    lateinit var tflite : Interpreter
			    lateinit var tflitemodel : ByteBuffer
			
			    try{
			        tflitemodel = loadModelFile(assetManager, "«element.modelName».tflite")
			        tflite = Interpreter(tflitemodel) 
			       } catch(ex: Exception){
			            ex.printStackTrace()
			    }
			        		
			    val inputVal: FloatArray = floatArrayOf(
		«FOR exp: element.inputs SEPARATOR ','»
		«IF exp !== null»	            («exp.generateExpression»).toFloat()
		«ENDIF»
			       «ENDFOR»
			        )
			    val outputVal: ByteBuffer = ByteBuffer.allocateDirect(«element.outputs.length*4»)
			    outputVal.order(ByteOrder.nativeOrder())
			    tflite.run(inputVal, outputVal)
			    outputVal.rewind()
			        
			  	val labelsList : List<String> = listOf («FOR e: element.outputs SEPARATOR ','»"«e»"«ENDFOR»)
			    val output = FloatArray(«element.outputs.length»)
			        for (i in 0..«element.outputs.length-1») {
			            output[i] = outputVal.float
			        }
			        
			     result = getSortedResult(output, labelsList).get(0).toString()
			        
		«FOR par: u.params»	        «par.name».«getDerived(getEntity(u), derivedList)» = result
			        persist«par.name.toFirstUpper»(«par.name»)
			        «ENDFOR»	
			        
			     return result
			    }
			    
			    data class Recognition(
			            var id: String = "",
			            var title: String = "",
			            var confidence: Float = 0F
			        )  {
			            override fun toString(): String {
			                return "$title ($confidence%)"
			            }
			        }
			    
			private fun getSortedResult(labelProbArray: FloatArray, labelList: List<String>): List<Recognition> {
			    
			    val pq = PriorityQueue(
			        labelList.size,
			        Comparator<Recognition> {
			              (_, _, confidence1), (_, _, confidence2)
			              -> confidence1.compareTo(confidence2) * -1
			        })
			    
			    for (i in labelList.indices) {
			        val confidence = labelProbArray[i]
			        pq.add(
			        Recognition("" + i,
			         	if (labelList.size > i) labelList[i] else "Unknown", confidence*100))
			    }
			    val recognitions = ArrayList<Recognition>()
			    val recognitionsSize = Math.min(pq.size, labelList.size)
			    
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
			        
			private fun loadModelFile(assetManager: AssetManager, modelPath: String): ByteBuffer {
			        val fileDescriptor = assetManager.openFd(modelPath)
			        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
			        val fileChannel = inputStream.channel
			        val startOffset = fileDescriptor.startOffset
			        val declaredLength = fileDescriptor.declaredLength
			        return fileChannel.map(
			            FileChannel.MapMode.READ_ONLY,
			            startOffset, declaredLength)
			}
		«ENDIF»«ENDFOR»
		«ELSEIF item.type.toString == 'sensorData'»«FOR element : u.usecaseBodyElement»
		«IF element instanceof MachineLearning»
		fun classify(x: ArrayList<FloatArray>): String {
	        lateinit var tflite : Interpreter
	        lateinit var tflitemodel : ByteBuffer
	
	        try{
	            tflitemodel = loadModelFile(assetManager, "«element.modelName».tflite")
	            tflite = Interpreter(tflitemodel)
	        } catch(ex: Exception){
	            ex.printStackTrace()
	        }
	
	        val byteBuffer = ByteBuffer.allocateDirect(4 * «element.size1» * «element.size2» )
	        for (j in x) {
	«FOR i: 0..element.size2-1»            byteBuffer.putFloat(j[«i»]/4000)
	«ENDFOR»
	        }
	        
	        val labelsList : List<String> = listOf («FOR e: element.outputs SEPARATOR ','»"«e»"«ENDFOR»)
	        val outputVal: ByteBuffer = ByteBuffer.allocateDirect(«element.outputs.length*4»)
	        outputVal.order(ByteOrder.nativeOrder())
	        tflite.run(byteBuffer, outputVal)
	        outputVal.rewind()
	        
			val output = FloatArray(«element.outputs.length»)
			for (i in 0..«element.outputs.length-1») {
			    output[i] = outputVal.float
			}
	
		    res = getSortedResult(output, labelsList).get(0).toString()
	        return res
	    }
	    
			    data class Recognition(
			            var id: String = "",
			            var title: String = "",
			            var confidence: Float = 0F
			        )  {
			            override fun toString(): String {
			                return "$title ($confidence%)"
			            }
			        }
			    
			private fun getSortedResult(labelProbArray: FloatArray, labelList: List<String>): List<Recognition> {
			    
			    val pq = PriorityQueue(
			        labelList.size,
			        Comparator<Recognition> {
			              (_, _, confidence1), (_, _, confidence2)
			              -> confidence1.compareTo(confidence2) * -1
			        })
			    
			    for (i in labelList.indices) {
			        val confidence = labelProbArray[i]
			        pq.add(
			        Recognition("" + i,
			         	if (labelList.size > i) labelList[i] else "Unknown", confidence*100))
			    }
			    val recognitions = ArrayList<Recognition>()
			    val recognitionsSize = Math.min(pq.size, labelList.size)
			    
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
			        
			private fun loadModelFile(assetManager: AssetManager, modelPath: String): ByteBuffer {
			        val fileDescriptor = assetManager.openFd(modelPath)
			        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
			        val fileChannel = inputStream.channel
			        val startOffset = fileDescriptor.startOffset
			        val declaredLength = fileDescriptor.declaredLength
			        return fileChannel.map(
			            FileChannel.MapMode.READ_ONLY,
			            startOffset, declaredLength)
			}
		«ENDIF»«ENDFOR»
		
	«ENDIF»
	«ENDIF»
	«ENDFOR»

	«ELSEIF getTask(u).contains('searchBy') && classNameCloud.contains(getEntity(u))»    fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»: «IF par.type.get.toString != 'Int' && par.type.get.toString != 'Float' && par.type.get.toString != 'Double' && par.type.get.toString != 'Boolean'»String«ELSE»«par.type.get»«ENDIF»«ENDIF»«ENDFOR») : ArrayList<«getEntity(u)»> {
				var itemsList = ArrayList<«getEntity(u)»>()
				for (x in current«getEntity(u)»s.indices) {
					if ( current«getEntity(u)»s[x].get«getSearchName(u).toFirstUpper»() == «FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»«ENDIF»«ENDFOR») {
						val vo: «getEntity(u)»VO = current«getEntity(u)»s[x]
					    val itemx = «getEntity(u)».createByPK«getEntity(u)»(vo.get«getID(getEntity(u),idList).toFirstUpper»())
		«FOR bean: getParameterList(getEntity(u), allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
		«ENDFOR»
						itemsList.add(itemx)
					}
				}
				return itemsList
			}
			
		fun «u.fullyQualifiedName.lastSegment.toFirstLower»(): ArrayList<String> {
			val res: ArrayList<String> = ArrayList()
			for (x in current«getEntity(u)»s.indices) {
				res.add(current«getEntity(u)»s[x].get«getSearchName(u).toFirstUpper»().toString())
			}
			return res
		}
			
	«ELSEIF getTask(u).contains('searchBy') && classNamePersistent.contains(getEntity(u))»      suspend fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»: «IF par.type.get.toString != 'Int' && par.type.get.toString != 'Float' && par.type.get.toString != 'Double' && par.type.get.toString != 'Boolean'»String«ELSE»«par.type.get»«ENDIF»«ENDIF»«ENDFOR») : ArrayList<«getEntity(u)»> {
					current«getEntity(u)»s = repository.searchBy«getEntity(u)»«getSearchName(u)»2(«FOR par: u.params»«IF par.name == getSearchName(u)»«par.name»«ENDIF»«ENDFOR»)
					var itemsList = ArrayList<«getEntity(u)»>()
					for (x in current«getEntity(u)»s.indices) {
						val vo: «getEntity(u)»Entity = current«getEntity(u)»s[x]
					    val itemx = «getEntity(u)».createByPK«getEntity(u)»(vo.«getID(getEntity(u),idList)»)
	«FOR bean: getParameterList(getEntity(u), allClassParameterList)»					    itemx.«bean» = vo.«bean»
			«ENDFOR»
					itemsList.add(itemx)
				}
			return itemsList
			}

			
	«ELSE»	 fun «u.fullyQualifiedName.lastSegment.toFirstLower»(«getParameters(u.params,u.usecaseBodyElement)»)«IF u.type !== null»: «u.type.get»«ENDIF» {
	«FOR e : u.usecaseBodyElement»
	«IF e.activity instanceof Activity»«FOR s : e.activity.statements»«IF s instanceof ExecuteExpression»«IF s instanceof BasicStatements»«IF s instanceof ReturnStatement»
	«changereturnStatement(returnStatement)»
	«ENDIF»«ENDIF»«ENDIF»«ENDFOR»«ENDIF»«ENDFOR»
	«IF returnStatement»«changereturnStatement(returnStatement)»«FOR element : u.usecaseBodyElement»«IF element.activity instanceof Activity»«element.activity.generateActivity»«ENDIF»
	«ENDFOR»
	«ELSE»	      var result = «IF u.type !== null»«getValueofDataType(u.type.get.toString)»«ELSE»""«ENDIF»
	«FOR element : u.usecaseBodyElement»«IF element.activity instanceof Activity»«element.activity.generateActivity»«ENDIF»
	«ENDFOR»
		return result
	«ENDIF»
		    }
		          
	«ENDIF»
	«ENDFOR»
	«IF classNamePersistent.length > 0»«FOR className : classNamePersistent»«IF classPreference != className»
	    suspend fun list«className»(): List<«className»Entity> {
		        current«className»s = repository.list«className»()
		        return current«className»s
		    }	
		  
		suspend fun listAll«className»(): ArrayList<«className»> {	
			current«className»s = repository.list«className»()
			var res = ArrayList<«className»>()
				for (x in current«className»s.indices) {
						val vo: «className»Entity = current«className»s[x]
					    val itemx = «className».createByPK«className»(vo.«getID(className,idList)»)
		«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.«bean»
		«ENDFOR»
				res.add(itemx)
			}
			return res
		}
	
	    suspend fun stringList«className»(): List<String> {
	        current«className»s = repository.list«className»()
	        val res: ArrayList<String> = ArrayList()
	        for (x in current«className»s.indices) {
	            res.add(current«className»s[x].toString())
	        }
	        return res
	    }
	
	    suspend fun get«className.toFirstUpper»ByPK2(value: «getIDType(getID(className.toFirstUpper, idList), idList)»): «className»? {
	        val res: List<«className»Entity> = repository.searchBy«className»«getID(className, idList)»2(value)
		        return if (res.isEmpty()) {
		            null
		        } else {
		            val vo: «className»Entity = res[0]
		            val itemx = «className».createByPK«className»(value)
		«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.«bean»
		«ENDFOR»
		            itemx
		        }
	    }
	    
	    suspend fun retrieve«className»(value: «getIDType(getID(className.toFirstUpper, idList), idList)»): «className»? {
	            return get«className»ByPK2(value)
	    }
	
	    suspend fun all«className»«getID(className.toFirstUpper, idList).toFirstUpper»s(): ArrayList<String> {
	        current«className»s = repository.list«className»()
	        val res: ArrayList<String> = ArrayList()
	            for («className.toLowerCase» in current«className»s.indices) {
	                res.add(current«className»s[«className.toLowerCase»].«getID(className, idList)»)
	            }
	        return res
	    }

	    fun setSelected«className»(i: Int) {
	        if (i < current«className»s.size) {
	            current«className» = current«className»s[i]
	        }
	    }
	
	    fun getSelected«className»(): «className»Entity? {
	        return current«className»
	    }
	
	    suspend fun persist«className»(x: «className») {
	        val vo = «className»Entity(«printParameterPersist(className, allClassParameterList)»)
	        repository.update«className»(vo)
	        current«className» = vo
	    }
		
	«ELSE»	fun list«className»(): ArrayList<«className»VO> {
				 	get«className»()
			        return current«className»s
				}
			
				fun listAll«className»(): ArrayList<«className»> {	
					current«className»s = list«className»()
					var res = ArrayList<«className»>()
						for (x in current«className»s.indices) {
								val vo: «className»VO = current«className»s[x]
							    val itemx = «className».createByPK«className»(vo.get«getID(className,idList).toFirstUpper»())
				«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
				«ENDFOR»
						res.add(itemx)
					}
					return res
				}
			
			    fun stringList«className»(): ArrayList<String> {
			        current«className»s = list«className»()
			        val res: ArrayList<String> = ArrayList()
			        for (x in current«className»s.indices) {
			            res.add(current«className»s[x].toString())
			        }
			        return res
			    }
			
			    fun get«className.toFirstUpper»ByPK(value: «getIDType(getID(className, idList), idList)»): «className»? {
			        val res: ArrayList<«className»VO> = list«className»()
				        return if (res.isEmpty()) {
				            null
				        } else {
				            val vo: «className»VO = res[0]
				            val itemx = «className».createByPK«className»(value)
			«FOR bean: getParameterList(className, allClassParameterList)»            itemx.«bean» = vo.get«bean.toFirstUpper»()
			«ENDFOR»
				            itemx
				        }
			    }
			    
			    fun retrieve«className»(value: «getIDType(getID(className, idList), idList)»): «className»? {
			        return get«className»ByPK(value)
			    }
			
			    fun all«className»«getID(className.toFirstUpper, idList).toFirstUpper»s(): ArrayList<String> {
			        current«className»s = list«className»()
			        val res: ArrayList<String> = ArrayList()
			            for («className.toLowerCase» in current«className»s.indices) {
			                res.add(current«className»s[«className.toLowerCase»].get«getID(className, idList).toFirstUpper»())
			            }
			        return res
			    }
		
			    fun setSelected«className»(i: Int) {
			        if (i < current«className»s.size) {
			            current«className» = current«className»s[i]
			        }
			    }
			
			    fun getSelected«className»(): «className»VO? {
			        return current«className»
			    }
			
			    fun persist«className»(x: «className») {
			        val vo = «className»VO(x)
			        create«className»(vo)
			        current«className» = vo
			    }
				
	«ENDIF»
	«ENDFOR»
	«ENDIF»
	
	«IF classNameCloud.length > 0 »«FOR className : classNameCloud»
			fun list«className»(): List<«className»VO> {
		«IF classNameCloud.length > 0»        val «className.toFirstLower»s: ArrayList<«className»> = «className».«className.toFirstLower»AllInstances
				   current«className»s.clear()
				   for (i in «className.toFirstLower»s.indices) {
					   current«className»s.add(«className»VO(«className.toFirstLower»s[i]))
				   }
					        
		«ENDIF»
					return current«className»s
			}
			
			fun listAll«className»(): ArrayList<«className»> {
				  val «className.toFirstLower»s: ArrayList<«className»> = «className».«className.toFirstLower»AllInstances    
				  return «className.toFirstLower»s
			}
					    
		    fun stringList«className»(): List<String> {
		        val res: ArrayList<String> = ArrayList()
		        for (x in current«className»s.indices) {
		            res.add(current«className»s[x].toString())
		        }
		        return res
		    }
		
		    fun get«className»ByPK(value: «getIDType(getID(className, idList), idList)»): «className»? {
		        return «className».«className.toFirstLower»Index[value]
		    }
		    
		    fun retrieve«className»(value: «getIDType(getID(className, idList), idList)»): «className»? {
		            return get«className»ByPK(value)
		        }
		
		    fun all«className»«getID(className, idList).toFirstUpper»s(): ArrayList<String> {
		        val res: ArrayList<String> = ArrayList()
		            for (x in current«className»s.indices) {
		                res.add(current«className»s[x].get«getID(className, idList).toFirstUpper»())
		            }
		        return res
		    }
		
		    fun setSelected«className»(i: Int) {
		        if (i < current«className»s.size) {
		            current«className» = current«className»s[i]
		        }
		    }
		
		    fun getSelected«className»(): «className»VO? {
		        return current«className»
		    }
		
		    fun persist«className»(x: «className») {
		        val vo = «className»VO(x)
		        cdb.persist«className»(x)
		        current«className» = vo
		    }
		«ENDFOR»
		«ENDIF»
		«IF sensorList.length >0»
			
			fun startSensors () {
			«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»        if (!«sensor.toLowerCase.replace("_","").replace("c","C")».sensorExists()){
						            currentSensor.set«sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»("No «sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper» Sensor")
						        }
						        else {
						            «sensor.toLowerCase.replace("_","").replace("c","C")».startSensor()
						        }
			«ELSE»        if (!«sensor.toLowerCase».sensorExists()){
									            currentSensor.set«sensor.toLowerCase.toFirstUpper»("No «sensor.toLowerCase.toFirstUpper» Sensor")
									        }
									        else {
									            «sensor.toLowerCase».startSensor()
									        }
			«ENDIF»
			«ENDFOR»
			}        
			
			fun stopSensors () {
			«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»            if («sensor.toLowerCase.replace("_","").replace("c","C")».sensorExists()){
				«sensor.toLowerCase.replace("_","").replace("c","C")».stopSensor()
			}
			«ELSE»            if («sensor.toLowerCase».sensorExists()){
							«sensor.toLowerCase».stopSensor()
						}
			«ENDIF»
			«ENDFOR»
			}
			
			fun setHandler() {
			«FOR sensor: sensorList»«IF sensor.toLowerCase == 'step_counter'»        «sensor.toLowerCase.replace("_","").replace("c","C")».setHandler(handler)
			«ELSE»        «sensor.toLowerCase».setHandler(handler)
			«ENDIF»
			«ENDFOR»
			}
			
			    	// Handle messages
			        private val handler: Handler = object : Handler(Looper.getMainLooper()) {
					/*
			         * handleMessage() defines the operations to perform when
			         * the Handler receives a new Message to process.
			         */
					override fun handleMessage(inputMessage: Message) {
						// Gets the image task from the incoming Message object.
						val sensorEvent = inputMessage.obj as MySensorEvent
						«FOR sensor: sensorList»«IF mlTask.contains("sensorData") && mlTask.contains(sensor.toLowerCase)»
						val «sensor.toLowerCase»Array: ArrayList<FloatArray> = ArrayList()
						«ENDIF»«ENDFOR»
			
			«FOR sensor: sensorList SEPARATOR 'else'»if (sensorEvent.type == SensorType.«sensor»){
						   currentSensor.set«IF sensor.toLowerCase == 'step_counter'»«sensor.toLowerCase.replace("_","").replace("c","C").toFirstUpper»«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»(sensorEvent.value)

		«IF mlTask.contains("sensorData") && mlTask.contains(sensor.toLowerCase)»	«sensor.toLowerCase»Array.add(sensorEvent.data«sensor.toLowerCase.toFirstUpper»)
		classify(«sensor.toLowerCase»Array)
		«sensor.toLowerCase»Array.clear()
		«ENDIF»
			}        
			«ENDFOR»
					}
				}
			
			    fun listSensors(): SensorVO {
			        return currentSensor
			    }
			    
		«ENDIF»
		
	}
	'''	
	}

/**
 *    
 * Database Class
 * 
 */
 	
	def String generateDataBaseClassKotlin(String appName, List<String> featurePersistentClassName, List<String> allClassParameterList, List<String> idList, List<String> featureUsecaseName, List<String> featureClassName, List<String> classNameCloud, String classPreference) {
	'''
	package com.example.«appName»
	
	import android.content.ContentValues
	import android.content.Context
	import android.database.Cursor
	import android.database.sqlite.SQLiteDatabase
	import android.database.sqlite.SQLiteOpenHelper
	
	class DB (context: Context, factory: SQLiteDatabase.CursorFactory?) :
	    SQLiteOpenHelper(context, databaseName, factory, databaseVersion) {
	
	    companion object{
	        lateinit var database: SQLiteDatabase
	
	        private val databaseName = "«appName»App.db"
	        private val databaseVersion = 1
	
	«FOR className: featurePersistentClassName»«IF classPreference != className»        const val «className.toFirstLower»TableName = "«className»"
	        const val «className.toLowerCase»ColTableId = 0
	«printConstantDataBase(allClassParameterList, className)»

	        val «className.toLowerCase»Cols: Array<String> = arrayOf<String>("tableId", «printParameterStringDataBase(allClassParameterList, className)»)
	        const val «className.toLowerCase»NumberCols = «parameterNumber»
	    
	«ENDIF»«ENDFOR»
	   }
	«FOR className: featurePersistentClassName»«IF classPreference != className»
	    private val «className.toLowerCase»CreateSchema =
	        "create table «className» (tableId integer primary key autoincrement" +
«FOR b: allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »        ", «b.substring(0,b.indexOf('.'))»«IF b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Double' && b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Int' && b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Float' && b.substring(b.indexOf('.')+1,b.indexOf('&')) != 'Boolean'» VARCHAR(50) not null«ELSEIF b.substring(b.indexOf('.')+1, b.indexOf('&')) == 'Double'» double not null«ELSEIF b.substring(b.indexOf('.')+1, b.indexOf('&')) == 'Int'» integer not null«ELSEIF b.substring(b.indexOf('.')+1, b.indexOf('&')) == 'Float'» float not null«ENDIF»"+
	«ENDIF»«ENDFOR»
	        ")"
	«ENDIF»«ENDFOR»
	
	    override fun onCreate(db: SQLiteDatabase) {
	«FOR className: featurePersistentClassName»«IF classPreference != className»         db.execSQL(«className.toLowerCase»CreateSchema)
	«ENDIF»«ENDFOR»
	    }
	
	    override fun onUpgrade(db: SQLiteDatabase, p1: Int, p2: Int) {
	«FOR className: featurePersistentClassName»«IF classPreference != className»        db.execSQL("DROP TABLE IF EXISTS " + «className.toLowerCase»CreateSchema)
	«ENDIF» «ENDFOR»
	        onCreate(db)
	    }
	
	    fun onDestroy() {
	        database.close()
	    }
	
	«FOR className: featurePersistentClassName»«IF classPreference != className»
	    fun list«className»(): ArrayList<«className»VO> {
	        val res = ArrayList<«className»VO>()
	        database = readableDatabase
	        val cursor: Cursor =
	            database.query(«className.toFirstLower»TableName, «className.toLowerCase»Cols, null, null, null, null, null)
	        cursor.moveToFirst()
	        while (!cursor.isAfterLast()) {
«««	            val «className.toLowerCase»vo = «className»VO()
«««	«FOR b: allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »            «className.toLowerCase»vo.set«b.substring(0,b.indexOf('.')).toFirstUpper»(cursor.get«IF b.substring(b.indexOf('.')+1, b.indexOf('&')) != 'Int' && b.substring(b.indexOf('.')+1, b.indexOf('&')) != 'Double' && b.substring(b.indexOf('.')+1, b.indexOf('&')) != 'Float'»String«ELSE»«b.substring(b.indexOf('.')+1, b.indexOf('&'))»«ENDIF»(«className.toFirstLower»Col«b.substring(0,b.indexOf('.')).toFirstUpper»))
«««	«ENDIF»
«««	«ENDFOR»
	            res.add(setData«className»(cursor))
	            cursor.moveToNext()
	        }
	        cursor.close()
	        return res
	    }
	
	    fun create«className»(«className.toLowerCase»vo: «className»VO) {
	        database = writableDatabase
	        database.insert(«className.toFirstLower»TableName, «className.toLowerCase»Cols[1], putData«className»(«className.toLowerCase»vo))
	    }
	
	«FOR b: allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »    fun searchBy«className»«b.substring(0,b.indexOf('.'))»(value: String): ArrayList<«className»VO> {
	            val res = ArrayList<«className»VO>()
		        database = readableDatabase
		        val args = arrayOf(value)
		        val cursor: Cursor = database.rawQuery(
		            "select tableId, «printParameterDataBase(allClassParameterList, className)» from «className» where «b.substring(0, b.indexOf('.'))» = ?",
		            args
		        )
		        cursor.moveToFirst()
		        while (!cursor.isAfterLast()) {
		            res.add(setData«className»(cursor))
		            cursor.moveToNext()
		        }
		        cursor.close()
		        return res
		    }
		     
«ENDIF»
«ENDFOR»	
	
	    fun edit«className»(«className.toLowerCase»vo: «className»VO) {
	        database = writableDatabase
«««	        val wr = ContentValues(«className.toLowerCase»NumberCols)
«««	«FOR b:allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »        wr.put(«className.toLowerCase»Cols[«className.toFirstLower»Col«b.substring(0,b.indexOf('.')).toFirstUpper»], «className.toLowerCase»vo.get«b.substring(0,b.indexOf('.')).toFirstUpper»())
«««	«ENDIF»
«««	«ENDFOR»
	        val args = arrayOf(«className.toLowerCase»vo.get«getID(className, idList).toFirstUpper»())
	        database.update(«className.toFirstLower»TableName, putData«className»(«className.toLowerCase»vo), "«getID(className, idList)» =?", args)
	    }
	
	    fun delete«className»(value: «getIDType(getID(className, idList), idList)») {
	        database = writableDatabase
	        val args = arrayOf(value)
	        database.delete(«className.toFirstLower»TableName, "«getID(className, idList)» = ?", args)
	    }
	«ENDIF»«ENDFOR»
	
	«IF featureClassName.length > 2»
	«IF !classNameCloud.contains(featureClassName.get(0))»		val check = "«getID(featureClassName.get(0), idList)» = ?"
	«FOR use: featureUsecaseName»    fun «use.toFirstLower»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(0), idList), idList)») {
	        database = writableDatabase
	        val wr = ContentValues(1)
	        wr.put(«featureClassName.get(0).toFirstLower»Cols.get(«featureClassName.get(0).toFirstLower»Col«getID(featureClassName.get(1), idList).toFirstUpper»), «IF use.contains("remove")»"NULL"«ELSE»«getID(featureClassName.get(1), idList)»«ENDIF»)
	        val args = arrayOf(«getID(featureClassName.get(0), idList)»)
	        database.update(«featureClassName.get(0).toFirstLower»TableName, wr, check, args)
	    }
	    
	«ENDFOR»«ENDIF»«ENDIF»
	
	«FOR className: featurePersistentClassName»«IF classPreference != className»	private fun setData«className»(cursor: Cursor): «className»VO {
			val «className.toLowerCase»vo = «className»VO()
	«FOR b: allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »		    «className.toLowerCase»vo.set«b.substring(0,b.indexOf('.')).toFirstUpper»(cursor.get«IF b.substring(b.indexOf('.')+1, b.indexOf('&')) != 'Int' && b.substring(b.indexOf('.')+1, b.indexOf('&')) != 'Double' && b.substring(b.indexOf('.')+1, b.indexOf('&')) != 'Float'»String«ELSE»«b.substring(b.indexOf('.')+1, b.indexOf('&'))»«ENDIF»(«className.toFirstLower»Col«b.substring(0,b.indexOf('.')).toFirstUpper»))
	«ENDIF»«ENDFOR»
			return «className.toLowerCase»vo
		}
		
		private fun putData«className»(«className.toLowerCase»vo: «className»VO): ContentValues {
	        val wr = ContentValues(«className.toLowerCase»NumberCols)
	«FOR b:allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className »        wr.put(«className.toLowerCase»Cols[«className.toFirstLower»Col«b.substring(0,b.indexOf('.')).toFirstUpper»], «className.toLowerCase»vo.get«b.substring(0,b.indexOf('.')).toFirstUpper»())
	«ENDIF»«ENDFOR»
			return wr
		}
	«ENDIF»«ENDFOR»
	}
	'''	
	}
	
/**
 *    
 * Room Database Class
 * 
 */
 	
	def String generateRoomDataBaseClassKotlin(String appName, List<String> classNameList, List<String> classParameterList, String theme, String classPreference) {
	'''
	package com.example.«appName»
	
	import androidx.room.Database
	import androidx.room.RoomDatabase
	
	@Database(entities = [«FOR i: 0..classNameList.length-1»«IF classNameList.get(i) != classPreference»(«classNameList.get(i)»Entity::class)«IF i+1< classNameList.length-1 && classNameList.get(i) != classPreference» ,«ENDIF»«ENDIF»«ENDFOR»], version = 1, exportSchema = false)
	abstract class «theme.toFirstUpper»Database : RoomDatabase() {
	    «FOR className:  classNameList»«IF className != classPreference»
	    abstract fun «className.toFirstLower»Dao(): «className»EntityDao
	    «ENDIF»«ENDFOR»
	}
	'''
}

/**
 *    
 * Room Entity DAO Class
 * 
 */
 	
	def String generateRoomEntityDAOClassKotlin(String appName, String className, List<String> allClassParameterList, String id, List<String> idList, List<String> featureUsecaseName, List<String> featureClassName) {
	'''
	package com.example.«appName»
	
	import androidx.room.*
	import kotlinx.coroutines.flow.Flow
	
	@Dao
	interface «className»EntityDao {
	    //LiveData
	    //Read (list entity)
	    @Query("SELECT * FROM «className.toFirstLower»Table")
	    fun list«className»s(): Flow<List<«className»Entity>>
	
	«FOR par: allClassParameterList»«IF par.substring(par.indexOf('&')+1) == className»    //Read (list «par.substring(0,par.indexOf('.'))»)
		@Query("SELECT «par.substring(0,par.indexOf('.'))» FROM «className.toFirstLower»Table")
		fun list«className»«par.substring(0,par.indexOf('.'))»s (): Flow<List<«IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»>>
	«ENDIF»«ENDFOR»
	
		//Suspend
	    //Create
	    @Insert(onConflict = OnConflictStrategy.IGNORE)
	    suspend fun create«className» («className.toFirstLower»: «className»Entity)
	
	    //Read (list entity with suspend)
	    @Query("SELECT * FROM «className.toFirstLower»Table")
	    suspend fun list«className»(): List<«className»Entity>
	
	    //Update
	    @Update
	    suspend fun update«className» («className.toFirstLower»: «className»Entity)
	
	    //Delete all records
	    @Query("DELETE FROM «className.toFirstLower»Table")
	    suspend fun delete«className»s ()
	
	    //Delete a single record by PK
	«FOR par: allClassParameterList»«IF par.substring(par.indexOf('&')+1) == className»
	«IF par.substring(0,par.indexOf('.')) == id»    @Query("DELETE FROM «className.toFirstLower»Table WHERE «id» = :id")
	    suspend fun delete«className» (id: «par.substring(par.indexOf('.')+1, par.indexOf('&'))»)
	    «ENDIF»«ENDIF»«ENDFOR»
	    
	    //Search with live data
	«FOR par: allClassParameterList»«IF par.substring(par.indexOf('&')+1) == className»	@Query("SELECT * FROM  «className.toFirstLower»Table WHERE «par.substring(0,par.indexOf('.'))» LIKE :searchQuery ")
		fun searchBy«className»«par.substring(0,par.indexOf('.'))»(searchQuery: «IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»): Flow<List<«className»Entity>>
	«ENDIF»«ENDFOR»
	
	    //Search with suspend
	«FOR par: allClassParameterList»«IF par.substring(par.indexOf('&')+1) == className»    @Query("SELECT * FROM  «className.toFirstLower»Table WHERE «par.substring(0,par.indexOf('.'))» LIKE :searchQuery")
		suspend fun searchBy«className»«par.substring(0,par.indexOf('.'))»2(searchQuery: «IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap'|| par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date' »String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»): List<«className»Entity>
	«ENDIF»«ENDFOR»
	
	«FOR useCaseName: featureUsecaseName»«IF featureClassName.get(0) == className»    @Query("UPDATE «className.toFirstLower»Table SET «getID(featureClassName.get(1), idList)» = :«getID(featureClassName.get(1), idList)» WHERE «getID(featureClassName.get(0), idList)» LIKE :«getID(featureClassName.get(0), idList)»")
	    suspend fun «useCaseName»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)»)
	«ENDIF»«ENDFOR»
	}
	'''
}

/**
 *    
 * Room className Repository Class
 * 
 */
 	
	def String generateRoomRepositoryClassKotlin(String appName, String className, List<String> allClassParameterList, List<String> idList, List<String> featureUsecaseName, List<String> featureClassName) {
	'''
	package com.example.«appName»
	
	import kotlinx.coroutines.flow.Flow
	
	interface «className»Repository {
	    //Read
	    suspend fun list«className»(): List<«className»Entity>
	
	    //Create
	    suspend fun create«className»(«className.toFirstLower»: «className»Entity)
	
	    //Update
	    suspend fun update«className»(«className.toFirstLower»: «className»Entity)
	
	    //Delete All «className»s
	    suspend fun delete«className»s()
	
	
	«FOR par: allClassParameterList»«IF par.substring(par.indexOf('&')+1) == className»«IF par.substring(0,par.indexOf('.')) == getID(className, idList)»    //Delete a «className» by PK
		suspend fun delete«className»(id: «par.substring(par.indexOf('.')+1, par.indexOf('&'))»)
		    
    «ENDIF»
	    //Search with live data
	    fun searchBy«className»«par.substring(0,par.indexOf('.'))»(searchQuery: «IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»): Flow<List<«className»Entity>>
	«ENDIF»«ENDFOR»
	
	    //Search with suspend
	«FOR par: allClassParameterList»«IF par.substring(par.indexOf('&')+1) == className»    suspend fun searchBy«className»«par.substring(0,par.indexOf('.'))»2(searchQuery: «IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»): List<«className»Entity>
    «ENDIF»«ENDFOR»
	
	«IF featureClassName.length > 2»
    «FOR useCaseName: featureUsecaseName»«IF className == featureClassName.get(0)»    //Add remove Relationship
        suspend fun «useCaseName»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)»)
    «ENDIF»«ENDFOR»
    «ENDIF»
	}
	'''
}
	
/**
 *    
 * Room Repository Database Class
 * 
 */
 	
	def String generateRoomRepositoryKotlin(String appName, List<String> classNameList, List<String> classParameterList, List<String> idList, String theme, List<String> featureUsecaseName, List<String> featureClassName, List<String> classNameCloud, String classPreference) {
	'''
	package com.example.«appName»
	
«««	«FOR className: classNameList»import com.example.«appName».«className»Application
«««	import com.example.«appName».«className»Entity
«««	«ENDFOR»
	import kotlinx.coroutines.flow.Flow
	
	class Repository : «FOR i: 0..classNameList.length-1»«IF classNameList.get(i) != classPreference»«classNameList.get(i)»Repository «IF i+1< classNameList.length-1 && classNameList.get(i) != classPreference» ,«ENDIF»«ENDIF»«ENDFOR» {
	
	«FOR className: classNameList»«IF className != classPreference»    private val «className.toFirstLower»Dao: «className»EntityDao by lazy { «theme.toFirstUpper»Application.database.«className.toFirstLower»Dao() }
	«ENDIF»«ENDFOR»
	
	«FOR className: classNameList»«IF className != classPreference»    val all«className»s: Flow<List<«className»Entity>> = «className.toFirstLower»Dao.list«className»s()
	«ENDIF»«ENDFOR»

	«FOR className: classNameList»«IF className != classPreference»
	«FOR par: classParameterList»«IF par.substring(par.indexOf('&')+1) == className »    val all«className»«par.substring(0,par.indexOf('.'))»s: Flow<List<«IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»>> = «className.toFirstLower»Dao.list«className»«par.substring(0,par.indexOf('.'))»s()
	«ENDIF»«ENDFOR»
	«ENDIF»«ENDFOR»
	
	«FOR className: classNameList»«IF className != classPreference»
	    //Create
	    override suspend fun create«className»(«className.toFirstLower»: «className»Entity) {
	        «className.toFirstLower»Dao.create«className»(«className.toFirstLower»)
	    }
	
	    //Read
	    override suspend fun list«className»(): List<«className»Entity> {
	        return «className.toFirstLower»Dao.list«className»()
	    }
	
	    //Update
	    override suspend fun update«className»(«className.toFirstLower»: «className»Entity) {
	        «className.toFirstLower»Dao.update«className»(«className.toFirstLower»)
	    }
	
	    //Delete all «className»s
	    override suspend fun delete«className»s() {
	       «className.toFirstLower»Dao.delete«className»s()
	    }
	
	«FOR par: classParameterList»«IF par.substring(par.indexOf('&')+1) == className »«IF par.substring(0,par.indexOf('.')) == getID(className, idList)»    //Delete a «className»
		override suspend fun delete«className»(«getID(className, idList)»: «par.substring(par.indexOf('.')+1, par.indexOf('&'))») {
		   «className.toFirstLower»Dao.delete«className»(«getID(className, idList)»)
	    }
	    
	«ENDIF»
	     //Search with live data
	     override fun searchBy«className»«par.substring(0,par.indexOf('.'))» (searchQuery: «IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»): Flow<List<«className»Entity>>  {
	         return «className.toFirstLower»Dao.searchBy«className»«par.substring(0,par.indexOf('.'))»(searchQuery)
	     }
	     
	«ENDIF»«ENDFOR»
	
	«FOR par: classParameterList»«IF par.substring(par.indexOf('&')+1) == className »    //Search with suspend
	     override suspend fun searchBy«className»«par.substring(0,par.indexOf('.'))»2 («par.substring(0,par.indexOf('.'))»: «IF par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Bitmap' || par.substring(par.indexOf('.')+1, par.indexOf('&')) == 'Date'»String«ELSE»«par.substring(par.indexOf('.')+1, par.indexOf('&'))»«ENDIF»): List<«className»Entity> {
	          return «className.toFirstLower»Dao.searchBy«className»«par.substring(0,par.indexOf('.'))»2(«par.substring(0,par.indexOf('.'))»)
	     }
		     
	«ENDIF»«ENDFOR»
	«ENDIF»«ENDFOR»
	
	
	«IF featureClassName.length > 2»
	«IF !classNameCloud.contains(featureClassName.get(0))»
		//Add remove Relationship
	«FOR useCaseName: featureUsecaseName»     override suspend fun «useCaseName»(«getID(featureClassName.get(1), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)», «getID(featureClassName.get(0), idList)»: «getIDType(getID(featureClassName.get(1), idList), idList)») {
	          return  «featureClassName.get(0).toFirstLower»Dao.«useCaseName»(«getID(featureClassName.get(1), idList)», «getID(featureClassName.get(0), idList)»)
	     }
	        
	«ENDFOR»
	«ENDIF»«ENDIF»
	}
	'''
}

/**
 *    
 * RecyclerViewAdapter Class
 * 
 */
 	
	def String generateRecyclerViewAdapter(String appName, String className, List<String> allClassParameterList, String useCaseName, String task) {
	'''
	package com.example.«appName»
	
	import android.annotation.SuppressLint
	import android.view.LayoutInflater
	import android.view.View
	import android.view.ViewGroup
	import android.widget.TextView
	import android.widget.ImageView
	import androidx.recyclerview.widget.RecyclerView
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.util.Base64
	
	class «className»RecyclerViewAdapter (items: List<«className»VO>, listener: «IF task != ''»List«className»«ELSE»«useCaseName»«ENDIF»Fragment.OnList«className»FragmentInteractionListener)
	    : RecyclerView.Adapter<«className»RecyclerViewAdapter.«className»ViewHolder>() {
	
	    private var mValues: List<«className»VO> = items
	    private var mListener: «IF task != ''»List«className»«ELSE»«useCaseName»«ENDIF»Fragment.OnList«className»FragmentInteractionListener = listener
		
	    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): «className»ViewHolder {
	        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.recyclerview«useCaseName.toLowerCase»_item, parent, false)
	        return «className»ViewHolder(itemView)
	    }
	
	    @SuppressLint("SetTextI18n")
	    override fun onBindViewHolder(holder: «className»ViewHolder, position: Int) {
	        holder.mItem = mValues[position]
	«FOR b : allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('&')) == 'Bitmap'»        val dimage: Bitmap? = try {
	            // convert base64 to bitmap android
	            val decodedString: ByteArray = Base64.decode(mValues[position].get«b.substring(0,b.indexOf('.')).toFirstUpper»(), Base64.DEFAULT)
	            val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
	            decodedByte
	        }
	        catch (e: Exception) {
	            e.message
	            null
	        }
	        holder.«useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View.setImageBitmap(dimage)
	«ELSE»        holder.«useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View.text = " " + mValues[position].get«b.substring(0,b.indexOf('.')).toFirstUpper»() + " "
	«ENDIF»«ENDIF»«ENDFOR»
	
	        holder.mView.setOnClickListener { mListener.onList«className.toFirstUpper»FragmentInteraction(holder.mItem) }
	    }
	    
	    override fun getItemCount(): Int {
	        return mValues.size
	    }
	
	    inner class «className»ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
	
	        var mView: View
	«FOR b : allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('&')) == 'Bitmap'»        var «useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View: ImageView
	«ELSE»        var «useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View: TextView
	«ENDIF»«ENDIF»«ENDFOR»
	        lateinit var mItem: «className»VO
	
	        init {
	            mView = view
	«FOR b : allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className.toFirstUpper»            «useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View = view.findViewById(R.id.«useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View)
	«ENDIF»«ENDFOR»
	        }
	
	        override fun toString(): String {
	            return super.toString() + " " + mItem
	        }
	
	    }
	}
	'''
	}
	
	
/**
 *    
 * RecyclerViewAdapter Room Class
 * 
 */
 	
	def String generateRecyclerViewRoomAdapter(String appName, String className, List<String> allClassParameterList, String useCaseName, String task) {
	'''
	package com.example.«appName»
	
	import android.annotation.SuppressLint
	import android.view.LayoutInflater
	import android.view.View
	import android.view.ViewGroup
	import android.widget.TextView
	import android.widget.ImageView
	import androidx.recyclerview.widget.RecyclerView
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.util.Base64
	
	class «className»RecyclerViewAdapter (items: List<«className»Entity>, listener: «IF task != ''»List«className»«ELSE»«useCaseName»«ENDIF»Fragment.OnList«className»FragmentInteractionListener)
	    : RecyclerView.Adapter<«className»RecyclerViewAdapter.«className»ViewHolder>() {
	
	    private var mValues: List<«className»Entity> = items
	    private var mListener: «IF task != ''»List«className»«ELSE»«useCaseName»«ENDIF»Fragment.OnList«className»FragmentInteractionListener = listener
		
	    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): «className»ViewHolder {
	        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.recyclerview«useCaseName.toLowerCase»_item, parent, false)
	        return «className»ViewHolder(itemView)
	    }
	
	    @SuppressLint("SetTextI18n")
	    override fun onBindViewHolder(holder: «className»ViewHolder, position: Int) {
	        holder.mItem = mValues[position]
	«FOR b : allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('&')) == 'Bitmap'»        val dimage: Bitmap? = try {
		            // convert base64 to bitmap android
		            val decodedString: ByteArray = Base64.decode(mValues[position].«b.substring(0,b.indexOf('.'))», Base64.DEFAULT)
		            val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
		            decodedByte
		        }
		        catch (e: Exception) {
		            e.message
		            null
		        }
		        holder.«useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View.setImageBitmap(dimage)
	«ELSE»        holder.«useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View.text = " " + mValues[position].«b.substring(0,b.indexOf('.'))» + " "
	«ENDIF»«ENDIF»«ENDFOR»
	
	        holder.mView.setOnClickListener { mListener.onList«className.toFirstUpper»FragmentInteraction(holder.mItem) }
	    }
	    
	    override fun getItemCount(): Int {
	        return mValues.size
	    }
	
	    inner class «className»ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
	
	        var mView: View
	«FOR b : allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('&')) == 'Bitmap'»        var «useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View: ImageView
	«ELSE»        var «useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View: TextView
	«ENDIF»«ENDIF»«ENDFOR»
	        lateinit var mItem: «className»Entity
	
	        init {
	            mView = view
	«FOR b : allClassParameterList»«IF b.substring(b.indexOf('&')+1) == className.toFirstUpper»            «useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View = view.findViewById(R.id.«useCaseName.toFirstLower»«b.substring(0,b.indexOf('.')).toFirstUpper»View)
	«ENDIF»«ENDFOR»
	        }
	
	        override fun toString(): String {
	            return super.toString() + " " + mItem
	        }
	
	    }
	}
	'''
	}
	
	
/**
 *    
 * RecyclerView Kotlin
 * 
 */
	
	def String generateRecyclerViewItem(Usecase uc, List<String> allClassParameterList, String className) {
	var usecaseName = uc.name.toFirstUpper
	'''
	<?xml version="1.0" encoding="utf-8"?> 
	<GridLayout xmlns:android="http://schemas.android.com/apk/res/android"
	    android:layout_width="wrap_content"
	    android:layout_height="wrap_content"
	    android:columnCount="3"
	    android:orientation="horizontal">
	
	«FOR item : allClassParameterList»«IF item.substring(item.indexOf('&')+1) == className.toFirstUpper»«IF item.substring(item.indexOf('.')+1,item.indexOf('&')) == 'Bitmap'»    <ImageView
			android:id="@+id/«usecaseName.toFirstLower»«item.substring(0,item.indexOf('.')).toFirstUpper»View"
			android:layout_width="50dp"
			android:layout_height="50dp"
			android:layout_span="4" />
	«ELSE»    <TextView
	    	android:id="@+id/«usecaseName.toFirstLower»«item.substring(0,item.indexOf('.')).toFirstUpper»View"
	    	android:layout_width="wrap_content"
	    	android:layout_height="wrap_content"
	    	android:background="#99FFFF"
	    	android:textAppearance="?attr/textAppearanceListItem" />
	«ENDIF»«ENDIF»«ENDFOR»
	
	</GridLayout> 
	
	'''	
	}
	

/**
 *    
 * PagerAdapter Class
 * 
 */
 	
	def String generatePagerAdapter(List<String> fragmentList, Integer fragmentListLength, String appName) {
	'''
	package com.example.«appName»
	
	import android.content.Context
	import androidx.fragment.app.Fragment
	import androidx.fragment.app.FragmentManager
	import androidx.fragment.app.FragmentPagerAdapter
	
	class PagerAdapter(private val mContext: Context, fm: FragmentManager) : FragmentPagerAdapter(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {
	
	    companion object {
	        private val TABTITLES = arrayOf(«FOR fragment: fragmentList SEPARATOR ', '»"«IF fragment.contains('CreateProfile')»«fragment.replace("CreateProfile","+")»«ELSEIF fragment.contains('Create')»«fragment.replace("Create","+")»«ELSEIF fragment.contains('Delete')»«fragment.replace("Delete","-")»«ELSEIF fragment.contains('List')»«fragment.replace("List","")»s«ELSE»«fragment»«ENDIF»"«ENDFOR»)
	    }

	    override fun getItem(position: Int): Fragment {
	        // instantiate a fragment for the page.
	    «printPagerAdapter(fragmentList)»
	    }

	    override fun getPageTitle(position: Int): CharSequence {
	        return TABTITLES[position]
	    }

	    override fun getCount(): Int {
	        return «fragmentListLength»
	    }
	}
	'''	
	}
		

/**
 *    
 * Sensors Functions
 * 
 */
		
	def generateSensorManagerKotlin(String appName , String sensorName) {
		'''
		package com.example.«appName»
		
		import android.app.Service
		import android.content.Context
		import android.hardware.Sensor
		import android.hardware.SensorEvent
		import android.hardware.SensorEventListener
		import android.hardware.SensorManager
		import android.os.Handler
		import android.os.HandlerThread
		import android.util.Log
		
		class «sensorName»SensorManager(myContext: Context) :
		    HandlerThread("«sensorName»SensorManager"), SensorEventListener {
		    private val TAG: String = "«sensorName»SensorManager"
		    private var handler: Handler? = null
		    private var sensorManager: SensorManager? = null
		    private var sensor: Sensor? = null
		    private var sensorExists = false
		    private var sensorThread: HandlerThread? = null
		    private var sensorHandler: Handler? = null
		
		    init {
		        sensorManager =
		            (myContext.applicationContext.getSystemService(Service.SENSOR_SERVICE)) as SensorManager
		        sensor = sensorManager!!.getDefaultSensor(Sensor.TYPE_«IF sensorName == "StepCounter"»STEP_COUNTER«ELSE»«sensorName.toUpperCase»«ENDIF»)
		        // Check sensor exists
		        if (sensor != null) {
		            sensorExists = true
		        } else {
		            sensorExists = false
		        }
		    }
		
		    fun startSensor() {
		        sensorThread = HandlerThread(TAG, Thread.NORM_PRIORITY)
		        sensorThread!!.start()
		        sensorHandler =
		            Handler(sensorThread!!.getLooper()) //Blocks until looper is prepared, which is fairly quick
		        sensorManager!!.registerListener(
		            this,
		            sensor, SensorManager.SENSOR_DELAY_NORMAL,
		            sensorHandler
		        )
		    }
		
		    fun stopSensor() {
		        sensorManager!!.unregisterListener(this)
		        sensorThread!!.quitSafely()
		    }
		
		    fun sensorExists(): Boolean {
		        return sensorExists
		    }
		
		    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
		        Log.d(TAG, "" + accuracy)
		    }
		
		    override fun onSensorChanged(event: SensorEvent?) {
		        if (event != null && event.values.isNotEmpty()) {
		
		            var msgEvent = MySensorEvent()
		            msgEvent.type = SensorType.«IF sensorName == "StepCounter"»STEP_COUNTER«ELSE»«sensorName.toUpperCase»«ENDIF»
		            		
		
		            // Format event values
		            msgEvent.value =
		                "x: " + event.values[0] «IF sensorName.toUpperCase != 'LIGHT' && sensorName.toUpperCase != 'TEMPERATURE' && sensorName.toUpperCase != 'STEPCOUNTER'»+ "\ny: " + event.values[1] + "\nz: " + event.values[2]«ENDIF»
		
		            // Send message to MainActivity
		            sendMessage(msgEvent)
		        }
		    }
		
		    fun setHandler(handler: Handler) {
		        this.handler = handler
		    }
		
		    fun sendMessage(sensorEvent: MySensorEvent) {
		        if (handler == null) return
		
		        handler?.obtainMessage(sensorEvent.type.ordinal, sensorEvent)?.apply {
		            sendToTarget()
		        }
		    }
		}
		
		'''
	}
	

	
	def String generateSensorVOKotlin (String appName, List<String> sensorList){
		'''
		package com.example.«appName»
		
		import java.util.ArrayList
		
		class SensorVO  {
		
		«FOR sensor: sensorList»    private var «IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF»: String = ""
		«ENDFOR»
		
		    constructor() {
		    	//constructor
		    }
		
		    constructor(«FOR sensor: sensorList SEPARATOR ', '»«IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF»x: String«ENDFOR»
		        ) {
		«FOR sensor: sensorList»       this.«IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF» = «IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF»x
		«ENDFOR»
		    }
		
		    constructor (x: SensorVO) {
		«FOR sensor: sensorList»      «IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF» = x.«IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF»
		«ENDFOR»
		    }
		
		    override fun toString(): String {
		        return "«FOR sensor: sensorList SEPARATOR ', '»«IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF» = $«IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF»«ENDFOR»"
		    }
		
		    fun toStringList(list: List<SensorVO>): List<String> {
		        val res: MutableList<String> = ArrayList()
		        for (i in list.indices) {
		            res.add(list[i].toString())
		        }
		        return res
		    }
		
		«FOR sensor: sensorList»    fun get«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»(): String {
		        return «IF sensor.toLowerCase == "step_counter"»stepCounter«ELSE»«sensor.toLowerCase»«ENDIF»
			}
				
			fun set«IF sensor.toLowerCase == "step_counter"»StepCounter«ELSE»«sensor.toLowerCase.toFirstUpper»«ENDIF»(x: String) {
		«IF sensor.toLowerCase == "step_counter"»        stepCounter«ELSE»        «sensor.toLowerCase»«ENDIF» = x
			}
		«ENDFOR»
		}
		
		'''
	}
	
	def String checkDate(Boolean dates) {
		if (!dates) 
		date = true
		return ""
	}
	
	def String changereturnStatement(Boolean statement){
		if (!statement)
		returnStatement = true
		else 
		returnStatement = false
		return ""
	}
	
	def String change(Boolean statement){
		if (!statement)
		written1 = true
		else 
		written1 = false
		return ""
	}
	
	def String change1(Boolean statement){
		if (!statement)
		written2 = true
		else 
		written2 = false
		return ""
	}
	
	def String change2(Boolean statement){
		if (!statement)
		written3 = true
		else 
		written3 = false
		return ""
	}
	
	def String change3(Boolean statement){
		if (!statement)
		written4 = true
		else 
		written4 = false
		return ""
	}
	
	def String change4(Boolean statement){
		if (!statement)
		written5 = true
		else 
		written5 = false
		return ""
	}
	
	def createProfile (String appName, List<String> usecaseParameterList, String useCaseName, String fragmentName, String entityName, List<String> derivedList, String screen) {
	'''
	package com.example.«appName»
		
	import android.content.Context
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»
	import android.Manifest
	import android.app.Activity
	import android.content.Intent
	import android.content.pm.PackageManager
	import android.graphics.Bitmap
	import android.graphics.BitmapFactory
	import android.graphics.ImageDecoder
	import android.graphics.Matrix
	import android.graphics.drawable.BitmapDrawable
	import android.icu.text.SimpleDateFormat
	import android.media.ExifInterface
	import android.net.Uri
	import android.os.Build
	import android.util.Base64
	import java.io.ByteArrayOutputStream
	import android.os.Environment
	import android.provider.MediaStore
	import java.io.File
	import java.io.IOException
	import androidx.core.content.ContextCompat
	import androidx.core.content.FileProvider
	«ENDIF»«ENDIF»«ENDFOR»
	import android.os.Bundle
	import android.util.Log
	import android.widget.*
	import android.view.View
	import android.view.ViewGroup
	import android.view.LayoutInflater
	import android.view.inputmethod.InputMethodManager
	import androidx.fragment.app.Fragment
	import java.lang.Exception
	import java.util.*

	class «fragmentName» : Fragment(), View.OnClickListener {
		private lateinit var root: View
		private lateinit var myContext: Context
		private lateinit var model: ModelFacade
		
		private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
		private var «b.substring(0,b.indexOf('.'))»Data = ""
		var d«b.substring(0,b.indexOf('.'))»: Bitmap? = null
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
			private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextField: EditText
		private var «b.substring(0,b.indexOf('.'))»Data = ""
	«ENDIF»«ENDIF»«ENDFOR»
	
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	val logTag = "MLImageHelper"
	val captureImageActivityRequestCode = 1034
	val pickImageActivityRequestCode = 1064
	val requestReadExternalStorage = 2031
	lateinit var photoFile: File

	lateinit var buttonPick: Button
	lateinit var buttonCapture: Button
	
	«ENDIF»«ENDIF»«ENDFOR»
	    private lateinit var create«entityName»Button: Button
		private lateinit var cancel«entityName»Button: Button

			  		
	    companion object {
	        fun newInstance(c: Context): «fragmentName» {
	            val fragment = «fragmentName»()
	            val args = Bundle()
	            fragment.arguments = args
	            fragment.myContext = c
	            return fragment
	        }
	    }
	
	    override fun onCreate(savedInstanceState: Bundle?) {
	        super.onCreate(savedInstanceState)
	    }
	
	    override fun onResume() {
	        super.onResume()
	    }
	
	    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			root = inflater.inflate(R.layout.«screen», container, false)
	        model = ModelFacade.getInstance(myContext)
	
«««			if (model.get«entityName»() == null) {
			«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
			«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
			«ELSE»
			«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
			«ENDIF»«ENDIF»«ENDFOR»
	
			create«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
			create«entityName»Button.setOnClickListener(this)
	
			cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
			cancel«entityName»Button.setOnClickListener(this)
			
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
			buttonPick.setOnClickListener(this)
	
			buttonCapture = root.findViewById(R.id.buttonTakePhoto)
			buttonCapture.setOnClickListener(this)		
			
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
					myContext,
					Manifest.permission.READ_EXTERNAL_STORAGE
				) != PackageManager.PERMISSION_GRANTED
			) {
				requestPermissions(
					arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
					requestReadExternalStorage
				)
		}
		
	«ENDIF»«ENDIF»«ENDFOR»
«««			} else {
	            val «entityName.toLowerCase» = model.get«entityName»()
	
	            if («entityName.toLowerCase» != null) {
				«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
				    d«b.substring(0, b.indexOf('.'))» = try {
							   // convert base64 to bitmap android
							   val decodedString: ByteArray = Base64.decode(selectedItem.get«b.substring(0, b.indexOf('.')).toFirstUpper»().toString(), Base64.DEFAULT)
							   val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
							   decodedByte
							}
							catch (e: Exception) {
					           e.message
					           null
					        }
«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Double"»			«b.substring(0,b.indexOf('.'))»TextView.text = String.format("%.2f", «entityName.toLowerCase».get«b.substring(0,b.indexOf('.')).toFirstUpper»())«ELSE»		«b.substring(0,b.indexOf('.'))»TextView.text = «entityName.toLowerCase».get«b.substring(0,b.indexOf('.')).toFirstUpper»()«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Bitmap" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "String" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Date"».toString()«ENDIF»«ENDIF»
				«ELSE»
				«b.substring(0,b.indexOf('.'))»TextField.setText(«entityName.toLowerCase».get«b.substring(0,b.indexOf('.')).toFirstUpper»()«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Bitmap" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "String" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Date"».toString()«ENDIF»)
				«ENDIF»«ENDIF»«ENDFOR»
		
				create«entityName»Button.setText("Edit")
				
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
				buttonPick.setOnClickListener(this)
		
				buttonCapture = root.findViewById(R.id.buttonTakePhoto)
				buttonCapture.setOnClickListener(this)		
				
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) && ContextCompat.checkSelfPermission(
						myContext,
						Manifest.permission.READ_EXTERNAL_STORAGE
					) != PackageManager.PERMISSION_GRANTED
				) {
					requestPermissions(
						arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
						requestReadExternalStorage
					)
			}
			
		«ENDIF»«ENDIF»«ENDFOR»
	            	
«««	            }
	     	  }
	      
	      «entityName.toFirstLower»Bean = «entityName»Bean(myContext)
		  return root
		}
	
		override fun onClick(v: View?) {
			val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			try {
				imm.hideSoftInputFromWindow(v?.windowToken, 0)
			} catch (e: Exception) {
				 e.message
			}
			when (v?.id) {
				R.id.«useCaseName»OK-> {
					«useCaseName»OK()
				}
				R.id.«useCaseName»Cancel-> {
					«useCaseName»Cancel()
				}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		R.id.buttonPickPhoto-> {
					onPickImage()
				}
				R.id.buttonTakePhoto-> {
					onTakeImage()
				}
	«ENDIF»«ENDIF»«ENDFOR»
			}
		}
	
		private fun «useCaseName»OK () {
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	if («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() != null) {
				//Convert image to bitmap
				val bitmap = («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() as BitmapDrawable).getBitmap()
				val stream = ByteArrayOutputStream()
				bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
				val image = stream.toByteArray()
	
				// Android Bitmap to Base64 String
				val encoded = Base64.encodeToString(image, Base64.DEFAULT)
	
	«ENDIF»«ENDIF»«ENDFOR»
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		    d«b.substring(0, b.indexOf('.'))» = try {
					                // convert base64 to bitmap android
					                val decodedString: ByteArray = Base64.decode(selectedItem.get«b.substring(0, b.indexOf('.')).toFirstUpper»().toString(), Base64.DEFAULT)
					                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					                decodedByte
					            }
					            catch (e: Exception) {
					                e.message
					                null
					            }
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextView.text.toString()
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSE»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextField.text.toString()
			«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ENDIF»«ENDIF»«ENDFOR»

				if («entityName.toFirstLower»Bean.isCreate«entityName»Error()) {
					Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
					Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
						«entityName.toFirstLower»Bean.create«entityName»()
						Toast.makeText(myContext, if (create«entityName»Button.text == "OK") "«entityName» created!" else "«entityName» updated!", Toast.LENGTH_LONG).show()
				}
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		} else {
					Toast.makeText(myContext, "Please select or take an image!", Toast.LENGTH_SHORT).show()
				}
	«ENDIF»«ENDIF»«ENDFOR»
		}
	
		private fun «useCaseName»Cancel () {
			«entityName.toFirstLower»Bean.resetData()
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
	«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»TextView.text = ""
	«ELSE»		«b.substring(0, b.indexOf('.'))»TextField.setText("")
	«ENDIF»«ENDIF»«ENDFOR»
		}
		
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		fun onTakeImage() {
			// create Intent to take a picture and return control to the calling application
			val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
			// Create a File reference for future access
			photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
	
			// wrap File object into a content provider
			// required for API >= 24
			// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
			val fileProvider = FileProvider.getUriForFile(
				myContext, "com.example.«appName»",
				photoFile)
			intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
	
			// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
			// So as long as the result is not null, it's safe to use the intent.
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				// Start the image capture intent to take photo
				activity?.startActivityForResult(intent, captureImageActivityRequestCode)
			}
		}
	
		// Returns the File for a photo stored on disk given the fileName
		fun getPhotoFileUri(fileName: String): File {
			// Get safe storage directory for photos
			// Use `getExternalFilesDir` on Context to access package-specific directories.
			// This way, we don't need to request external read/write runtime permissions.
			val mediaStorageDir: File =
				File(myContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
	
			// Create the storage directory if it does not exist
			if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
				Log.d(logTag, "failed to create directory")
			}
	
			// Return the file target for the photo based on filename
			return File(mediaStorageDir.path + File.separator + fileName)
		}
	
		/**
		 * getCapturedImage():
		 * Decodes and crops the captured image from camera.
		 */
		private fun getCapturedImage(): Bitmap {
			// Get the dimensions of the View
			val targetW = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».width
			val targetH = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».height
	
			var bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = true
	
			BitmapFactory.decodeFile(photoFile.absolutePath)
			val photoW = bmOptions.outWidth
			val photoH = bmOptions.outHeight
			val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
	
			bmOptions = BitmapFactory.Options()
			bmOptions.inJustDecodeBounds = false
			bmOptions.inSampleSize = scaleFactor
			bmOptions.inMutable = true
			return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
		}
	
		private fun rotateIfRequired(bitmap: Bitmap) {
			try {
				val exifInterface = ExifInterface(
					photoFile.absolutePath
				)
				val orientation = exifInterface.getAttributeInt(
					ExifInterface.TAG_ORIENTATION,
					ExifInterface.ORIENTATION_UNDEFINED
				)
				if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
					rotateImage(bitmap, 90f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
					rotateImage(bitmap, 180f)
				} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
					rotateImage(bitmap, 270f)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
		}
	
		/**
		 * Rotate the given bitmap.
		 */
		private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
			val matrix = Matrix()
			matrix.postRotate(angle)
			return Bitmap.createBitmap(
				source, 0, 0, source.width, source.height,
				matrix, true
			)
		}
	
		fun onPickImage() {
			// create Intent to take a picture and return control to the calling application
			val intent = Intent(Intent.ACTION_GET_CONTENT)
			intent.type = "image/*"
	
			// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
			// So as long as the result is not null, it's safe to use the intent.
			if (intent.resolveActivity(myContext.getPackageManager()) != null) {
				// Start the image capture intent to take photo
				startActivityForResult(intent, pickImageActivityRequestCode)
			}
		}
	
		protected fun loadFromUri(photoUri: Uri?): Bitmap? {
			var image: Bitmap? = null
			try {
				image = if (Build.VERSION.SDK_INT > 27) {
					val source = ImageDecoder.createSource(
						myContext.getContentResolver(),
						photoUri!!
					)
					ImageDecoder.decodeBitmap(source)
				} else {
					MediaStore.Images.Media.getBitmap(myContext.getContentResolver(), photoUri)
				}
			} catch (e: IOException) {
				e.printStackTrace()
			}
			return image
		}
	
		override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
			super.onActivityResult(requestCode, resultCode, data)
			if (requestCode == captureImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val bitmap = getCapturedImage()
					rotateIfRequired(bitmap)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(bitmap)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
				}
			} else if (requestCode == pickImageActivityRequestCode) {
				if (resultCode == Activity.RESULT_OK) {
					val takenImage = loadFromUri(data?.data)
					«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(takenImage)
				} else { // Result was a failure
					Toast.makeText(myContext, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
				}
			}
		}
	«ENDIF»«ENDIF»«ENDFOR»
			
	}
	'''
	}
	
	def creatProfileRoom (String appName, List<String> usecaseParameterList, String useCaseName, String fragmentName, String entityName, List<String> derivedList, String screen) { 
	'''
	package com.example.«appName»
			
		import android.content.Context
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import android.graphics.Bitmap
		import android.graphics.BitmapFactory
		import android.graphics.ImageDecoder
		import android.graphics.Matrix
		import android.graphics.drawable.BitmapDrawable
		import android.icu.text.SimpleDateFormat
		import android.media.ExifInterface
		import android.net.Uri
		import android.os.Build
		import android.util.Base64
		import java.io.ByteArrayOutputStream
		import android.os.Environment
		import android.provider.MediaStore
		import java.io.File
		import java.io.IOException
		import androidx.core.content.ContextCompat
		import androidx.core.content.FileProvider
		import java.util.*
		«ENDIF»«ENDIF»«ENDFOR»
		import android.os.Bundle
		import android.util.Log
		import android.widget.*
		import android.view.View
		import android.view.ViewGroup
		import android.view.LayoutInflater
		import android.view.inputmethod.InputMethodManager
		import androidx.lifecycle.lifecycleScope
		import androidx.fragment.app.Fragment
		import java.lang.Exception
		import java.util.*
	
		class «fragmentName» : Fragment(), View.OnClickListener {
			private lateinit var root: View
			private lateinit var myContext: Context
			private lateinit var model: ModelFacade
			
			private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
			
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
			private var «b.substring(0,b.indexOf('.'))»Data = ""
			var d«b.substring(0,b.indexOf('.'))»: Bitmap? = null
		«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
				private var «b.substring(0,b.indexOf('.'))»Data = ""
		«ELSE»	private lateinit var «b.substring(0,b.indexOf('.'))»TextField: EditText
			private var «b.substring(0,b.indexOf('.'))»Data = ""
		«ENDIF»«ENDIF»«ENDFOR»
		
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	val logTag = "MLImageHelper"
		val captureImageActivityRequestCode = 1034
		val pickImageActivityRequestCode = 1064
		val requestReadExternalStorage = 2031
		lateinit var photoFile: File
	
		lateinit var buttonPick: Button
		lateinit var buttonCapture: Button
		
		«ENDIF»«ENDIF»«ENDFOR»
		    private lateinit var create«entityName»Button: Button
			private lateinit var cancel«entityName»Button: Button
	
				  		
		    companion object {
		        fun newInstance(c: Context): «fragmentName» {
		            val fragment = «fragmentName»()
		            val args = Bundle()
		            fragment.arguments = args
		            fragment.myContext = c
		            return fragment
		        }
		    }
		
		    override fun onCreate(savedInstanceState: Bundle?) {
		        super.onCreate(savedInstanceState)
		    }
		
		    override fun onResume() {
		        super.onResume()
		    }
		
		    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
				root = inflater.inflate(R.layout.«screen», container, false)
		        model = ModelFacade.getInstance(myContext)
		
				if (model.get«entityName»() == null) {
				«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
				«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0,b.indexOf('.'))»TextView= root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
				«ELSE»
				«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
				«ENDIF»«ENDIF»«ENDFOR»
				
				«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
		
				create«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
				create«entityName»Button.setOnClickListener(this)
		
				cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
				cancel«entityName»Button.setOnClickListener(this)
				
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
				buttonPick.setOnClickListener(this)
		
				buttonCapture = root.findViewById(R.id.buttonTakePhoto)
				buttonCapture.setOnClickListener(this)		
				
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
						myContext,
						Manifest.permission.READ_EXTERNAL_STORAGE
					) != PackageManager.PERMISSION_GRANTED
				) {
					requestPermissions(
						arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
						requestReadExternalStorage
					)
			}
			
		«ENDIF»«ENDIF»«ENDFOR»
			} else {
			    val «entityName.toLowerCase» = model.get«entityName»()
			
			    if («entityName.toLowerCase» != null) {	
				«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
				    d«b.substring(0, b.indexOf('.'))» = try {
							   // convert base64 to bitmap android
							   val decodedString: ByteArray = Base64.decode(selectedItem.get«b.substring(0, b.indexOf('.')).toFirstUpper»().toString(), Base64.DEFAULT)
							   val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
							   decodedByte
							}
							catch (e: Exception) {
					           e.message
					           null
					        }
			«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
			«b.substring(0,b.indexOf('.'))»View.Text = «entityName.toLowerCase».get«b.substring(0,b.indexOf('.'))»()«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Bitmap" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "String" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Date"».toString()«ENDIF»
			«ELSE»
			«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
			«b.substring(0,b.indexOf('.'))»TextField.setText(«entityName.toLowerCase».get«b.substring(0,b.indexOf('.'))»()«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Bitmap" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "String" || b.substring(b.indexOf('.')+1,b.indexOf('@')) != "Date"».toString()«ENDIF»)
			«ENDIF»«ENDIF»«ENDFOR»
				
				«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
		
				create«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
				create«entityName»Button.setOnClickListener(this)
		
				cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
				cancel«entityName»Button.setOnClickListener(this)
				
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
				buttonPick.setOnClickListener(this)
		
				buttonCapture = root.findViewById(R.id.buttonTakePhoto)
				buttonCapture.setOnClickListener(this)		
				
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
						myContext,
						Manifest.permission.READ_EXTERNAL_STORAGE
					) != PackageManager.PERMISSION_GRANTED
				) {
					requestPermissions(
						arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
						requestReadExternalStorage
					)
			}
			
		«ENDIF»«ENDIF»«ENDFOR»
			        }
			  }
			    return root
			}
		
			override fun onClick(v: View?) {
				val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
				try {
					imm.hideSoftInputFromWindow(v?.windowToken, 0)
				} catch (e: Exception) {
					 e.message
				}
				when (v?.id) {
					R.id.«useCaseName»OK-> {
						«useCaseName»OK()
					}
					R.id.«useCaseName»Cancel-> {
						«useCaseName»Cancel()
					}
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		R.id.buttonPickPhoto-> {
						onPickImage()
					}
					R.id.buttonTakePhoto-> {
						onTakeImage()
					}
		«ENDIF»«ENDIF»«ENDFOR»
				}
			}
		
			private fun «useCaseName»OK () {
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	if («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() != null) {
						//Convert image to bitmap
						val bitmap = («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() as BitmapDrawable).getBitmap()
						val stream = ByteArrayOutputStream()
						bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
						val image = stream.toByteArray()
			
						// Android Bitmap to Base64 String
						val encoded = Base64.encodeToString(image, Base64.DEFAULT)
		
		«ENDIF»«ENDIF»«ENDFOR»
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0, b.indexOf('.'))»Data = encoded
					«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
		«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextView.text.toString()
					«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
		«ELSE»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextField.text.toString()
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
		«ENDIF»«ENDIF»«ENDFOR»
	
					if («entityName.toFirstLower»Bean.isCreate«entityName»Error()) {
						Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
						Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
					} else {
						viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	
							«entityName.toFirstLower»Bean.create«entityName»()
							Toast.makeText(myContext, "«entityName» created!", Toast.LENGTH_LONG).show()
							
						}
					}
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		} else {
					Toast.makeText(myContext, "Please select or take an image!", Toast.LENGTH_SHORT).show()
				}
		«ENDIF»«ENDIF»«ENDFOR»
			}
		
			private fun «useCaseName»Cancel () {
				«entityName.toFirstLower»Bean.resetData()
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
		«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»TextView.text = "" 
		«ELSE»		«b.substring(0, b.indexOf('.'))»TextField.setText("")
		«ENDIF»«ENDIF»«ENDFOR»
			}
			
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		fun onTakeImage() {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
				// Create a File reference for future access
				photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
		
				// wrap File object into a content provider
				// required for API >= 24
				// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
				val fileProvider = FileProvider.getUriForFile(
					myContext, "com.example.«appName»",
					photoFile)
				intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(myContext.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					activity?.startActivityForResult(intent, captureImageActivityRequestCode)
				}
			}
		
			// Returns the File for a photo stored on disk given the fileName
			fun getPhotoFileUri(fileName: String): File {
				// Get safe storage directory for photos
				// Use `getExternalFilesDir` on Context to access package-specific directories.
				// This way, we don't need to request external read/write runtime permissions.
				val mediaStorageDir: File =
					File(myContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
		
				// Create the storage directory if it does not exist
				if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
					Log.d(logTag, "failed to create directory")
				}
		
				// Return the file target for the photo based on filename
				return File(mediaStorageDir.path + File.separator + fileName)
			}
		
			/**
			 * getCapturedImage():
			 * Decodes and crops the captured image from camera.
			 */
			private fun getCapturedImage(): Bitmap {
				// Get the dimensions of the View
				val targetW = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».width
				val targetH = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».height
		
				var bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = true
		
				BitmapFactory.decodeFile(photoFile.absolutePath)
				val photoW = bmOptions.outWidth
				val photoH = bmOptions.outHeight
				val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
		
				bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = false
				bmOptions.inSampleSize = scaleFactor
				bmOptions.inMutable = true
				return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
			}
		
			private fun rotateIfRequired(bitmap: Bitmap) {
				try {
					val exifInterface = ExifInterface(
						photoFile.absolutePath
					)
					val orientation = exifInterface.getAttributeInt(
						ExifInterface.TAG_ORIENTATION,
						ExifInterface.ORIENTATION_UNDEFINED
					)
					if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
						rotateImage(bitmap, 90f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
						rotateImage(bitmap, 180f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
						rotateImage(bitmap, 270f)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
			}
		
			/**
			 * Rotate the given bitmap.
			 */
			private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
				val matrix = Matrix()
				matrix.postRotate(angle)
				return Bitmap.createBitmap(
					source, 0, 0, source.width, source.height,
					matrix, true
				)
			}
		
			fun onPickImage() {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(Intent.ACTION_GET_CONTENT)
				intent.type = "image/*"
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(myContext.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					startActivityForResult(intent, pickImageActivityRequestCode)
				}
			}
		
			protected fun loadFromUri(photoUri: Uri?): Bitmap? {
				var image: Bitmap? = null
				try {
					image = if (Build.VERSION.SDK_INT > 27) {
						val source = ImageDecoder.createSource(
							myContext.getContentResolver(),
							photoUri!!
						)
						ImageDecoder.decodeBitmap(source)
					} else {
						MediaStore.Images.Media.getBitmap(myContext.getContentResolver(), photoUri)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
				return image
			}
		
			override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
				super.onActivityResult(requestCode, resultCode, data)
				if (requestCode == captureImageActivityRequestCode) {
					if (resultCode == Activity.RESULT_OK) {
						val bitmap = getCapturedImage()
						rotateIfRequired(bitmap)
						«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(bitmap)
					} else { // Result was a failure
						Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
					}
				} else if (requestCode == pickImageActivityRequestCode) {
					if (resultCode == Activity.RESULT_OK) {
						val takenImage = loadFromUri(data?.data)
						«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(takenImage)
					} else { // Result was a failure
						Toast.makeText(myContext, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
					}
				}
			}
		«ENDIF»«ENDIF»«ENDFOR»
	
				
		}
	'''
	}
	
	def edit (String appName, List<String> usecaseParameterList, String useCaseName, String fragmentName, String entityName, String id, List<String> derivedList, String screen, List<String> classNameCloud){
	'''
	package com.example.«appName»
		
		import android.content.Context
		import android.os.Bundle
		import android.util.Log
		import android.widget.*
		import android.view.View
		import android.view.ViewGroup
		import android.view.LayoutInflater
		import android.view.inputmethod.InputMethodManager
		import androidx.fragment.app.Fragment
		import androidx.lifecycle.lifecycleScope
		import java.lang.Exception
		import java.util.ArrayList
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»
		import android.Manifest
		import android.app.Activity
		import android.content.Intent
		import android.content.pm.PackageManager
		import android.graphics.Bitmap
		import android.graphics.BitmapFactory
		import android.graphics.ImageDecoder
		import android.graphics.Matrix
		import android.graphics.drawable.BitmapDrawable
		import android.icu.text.SimpleDateFormat
		import android.media.ExifInterface
		import android.net.Uri
		import android.os.Build
		import android.util.Base64
		import java.io.ByteArrayOutputStream
		import android.os.Environment
		import android.provider.MediaStore
		import java.io.File
		import java.io.IOException
		import androidx.core.content.ContextCompat
		import androidx.core.content.FileProvider
		import androidx.lifecycle.lifecycleScope
		import java.util.*
		«ENDIF»«ENDIF»«ENDFOR»
	
		class «fragmentName» : Fragment(), View.OnClickListener, AdapterView.OnItemSelectedListener {
			private lateinit var root: View
			private lateinit var myContext: Context
			private lateinit var model: ModelFacade
			
			private lateinit var «entityName.toFirstLower»Bean: «entityName»Bean
			
			private lateinit var edit«entityName»Spinner: Spinner
			private var all«entityName»«id»s: List<String> = ArrayList()
			private lateinit var search«entityName»Button : Button
			private lateinit var edit«entityName»Button : Button
			private lateinit var cancel«entityName»Button : Button	
			
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	private lateinit var «b.substring(0,b.indexOf('.'))»ImageView: ImageView
				private var «b.substring(0,b.indexOf('.'))»Data = ""
				var d«b.substring(0,b.indexOf('.'))»: Bitmap? = null
		«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»	private lateinit var «b.substring(0,b.indexOf('.'))»TextView: TextView
			private var «b.substring(0,b.indexOf('.'))»Data = ""
		«ELSE»	  private lateinit var «b.substring(0,b.indexOf('.'))»TextField: EditText
			private var «b.substring(0,b.indexOf('.'))»Data = ""
		«ENDIF»«ENDIF»«ENDFOR»
		
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	val logTag = "MLImageHelper"
		val captureImageActivityRequestCode = 1034
		val pickImageActivityRequestCode = 1064
		val requestReadExternalStorage = 2031
		lateinit var photoFile: File
	
		lateinit var buttonPick: Button
		lateinit var buttonCapture: Button
		
		«ENDIF»«ENDIF»«ENDFOR»
		
		    companion object {
		        fun newInstance(c: Context): «fragmentName» {
		            val fragment = «fragmentName»()
		            val args = Bundle()
		            fragment.arguments = args
		            fragment.myContext = c
		            return fragment
		        }
		    }
		
		    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
				root = inflater.inflate(R.layout.«screen», container, false)
				model = ModelFacade.getInstance(myContext)
	«««			val selectedItem: «entityName»Entity? = model.getSelected«entityName»()
				«entityName.toFirstLower»Bean = «entityName»Bean(myContext)
				edit«entityName»Spinner = root.findViewById(R.id.«useCaseName»Spinner)
		
		«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
				Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())
		
				all«entityName»«id»s = model.all«entityName»«id.toFirstUpper»s()
				val edit«entityName»Adapter =
				ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
				edit«entityName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
				edit«entityName»Spinner.adapter = edit«entityName»Adapter
				edit«entityName»Spinner.onItemSelectedListener = this
		«ELSE»		model.all«entityName»«id.toFirstUpper»s.observe( viewLifecycleOwner, androidx.lifecycle.Observer { «entityName.toFirstLower»Id ->
					«entityName.toFirstLower»Id.let {
					all«entityName»«id»s = «entityName.toFirstLower»Id
					val edit«entityName»Adapter =
					ArrayAdapter(myContext, android.R.layout.simple_spinner_item, all«entityName»«id»s)
					edit«entityName»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
					edit«entityName»Spinner.adapter = edit«entityName»Adapter
					edit«entityName»Spinner.onItemSelectedListener = this
				}
			})
		«ENDIF»
				
	«««			«id»TextField = root.findViewById(R.id.edit«entityName»«id»Field)	    
	«««			«id»TextField.setText(selectedItem?.get«id.toFirstUpper»())	
				search«entityName»Button = root.findViewById(R.id.«useCaseName»Search)
				search«entityName»Button.setOnClickListener(this)
				edit«entityName»Button = root.findViewById(R.id.«useCaseName»OK)
				edit«entityName»Button.setOnClickListener(this)
				cancel«entityName»Button = root.findViewById(R.id.«useCaseName»Cancel)
				cancel«entityName»Button.setOnClickListener(this)
				
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	«b.substring(0,b.indexOf('.'))»ImageView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»ImageView)
		«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»			«b.substring(0,b.indexOf('.'))»TextView = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»View)
		«ELSE»		«b.substring(0,b.indexOf('.'))»TextField = root.findViewById(R.id.«useCaseName»«b.substring(0,b.indexOf('.'))»Field)
		«ENDIF»«ENDIF»«ENDFOR»
	
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		buttonPick = root.findViewById(R.id.buttonPickPhoto)
				buttonPick.setOnClickListener(this)
		
				buttonCapture = root.findViewById(R.id.buttonTakePhoto)
				buttonCapture.setOnClickListener(this)		
				
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(
						myContext,
						Manifest.permission.READ_EXTERNAL_STORAGE
					) != PackageManager.PERMISSION_GRANTED
				) {
					requestPermissions(
						arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
						requestReadExternalStorage
					)
			}
			
		«ENDIF»«ENDIF»«ENDFOR»
				return root
			}
			
			override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
				if (parent === edit«entityName»Spinner) {
					«id»TextField.setText(all«entityName»«id»s[position])
				}
			}
	
			override fun onNothingSelected(parent: AdapterView<*>?) {
				//onNothingSelected
			}
	
			override fun onClick(v: View?) {
			val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			try {
				imm.hideSoftInputFromWindow(v?.windowToken, 0)
				} catch (e: Exception) {
					 e.message
				}
	
			when (v?.id) {
				R.id.«useCaseName»Search-> {
					editSearch()
				}
				R.id.«useCaseName»OK-> {
					editOK()
				}
				R.id.«useCaseName»Cancel-> {
					editCancel()
				}
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		R.id.buttonPickPhoto-> {
					onPickImage()
				}
				R.id.buttonTakePhoto-> {
					onTakeImage()
				}
		«ENDIF»«ENDIF»«ENDFOR»
			  }
		    }
		    
			private fun editSearch() {
				«id»Data = «id»TextField.text.toString()
				«entityName.toFirstLower»Bean.set«id.toFirstUpper»(«id»Data)
				
				if («entityName.toFirstLower»Bean.isSearch«entityName»IdError(all«entityName»«id»s)) {
					Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
					Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
					viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	
	«««					«entityName.toFirstLower»Bean.search«entityName»()
		«IF classNameCloud.contains(entityName)»				val selectedItem = model.get«entityName»ByPK(«id»Data)
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»				«b.substring(0, b.indexOf('.'))»TextView.text = selectedItem?.«b.substring(0, b.indexOf('.'))».toString()
		«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»      d«b.substring(0, b.indexOf('.'))» = try {
					                // convert base64 to bitmap android
					                val decodedString: ByteArray = Base64.decode(selectedItem?.«b.substring(0, b.indexOf('.'))».toString(), Base64.DEFAULT)
					                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					                decodedByte
					            }
					            catch (e: Exception) {
					                e.message
					                null
					            }
					viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					    «b.substring(0, b.indexOf('.'))»ImageView.setImageBitmap(d«b.substring(0, b.indexOf('.'))»)
					    }
		«ELSE»				«b.substring(0, b.indexOf('.'))»TextField.setText(selectedItem?.«b.substring(0, b.indexOf('.'))».toString())
		«ENDIF»«ENDIF»«ENDFOR»
		«ELSE»				val selectedItem = model.get«entityName»ByPK2(«id»Data)
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»				«b.substring(0, b.indexOf('.'))»TextView.text = selectedItem?.«b.substring(0, b.indexOf('.'))».toString()
		«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»      d«b.substring(0, b.indexOf('.'))» = try {
					                // convert base64 to bitmap android
					                val decodedString: ByteArray = Base64.decode(selectedItem?.«b.substring(0, b.indexOf('.'))», Base64.DEFAULT)
					                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)
					                decodedByte
					            }
					            catch (e: Exception) {
					                e.message
					                null
					            }
					 viewLifecycleOwner.lifecycleScope.launchWhenStarted {
					    «b.substring(0, b.indexOf('.'))»ImageView.setImageBitmap(d«b.substring(0, b.indexOf('.'))»)
					    }
		«ELSE»				«b.substring(0, b.indexOf('.'))»TextField.setText(selectedItem?.«b.substring(0, b.indexOf('.'))».toString())«ENDIF»
		«ENDIF»«ENDFOR»
		«ENDIF»
	
						Toast.makeText(myContext, "search «entityName» done!", Toast.LENGTH_LONG).show()
						
					}
				}
			}
	
			private fun editOK() {
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»	if («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() != null) {
					//Convert image to bitmap
					val bitmap = («b.substring(0,b.indexOf('.'))»ImageView.getDrawable() as BitmapDrawable).getBitmap()
					val stream = ByteArrayOutputStream()
					bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
					val image = stream.toByteArray()
		
					// Android Bitmap to Base64 String
					val encoded = Base64.encodeToString(image, Base64.DEFAULT)
		
		«ENDIF»«ENDIF»«ENDFOR»
	«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextView.text.toString()
					«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSEIF b.substring(b.indexOf('.')+1,b.indexOf('@')) == 'Bitmap'»		«b.substring(0, b.indexOf('.'))»Data = encoded
				«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
	«ELSE»		«b.substring(0, b.indexOf('.'))»Data = «b.substring(0, b.indexOf('.'))»TextField.text.toString()
					«entityName.toFirstLower»Bean.set«b.substring(0, b.indexOf('.')).toFirstUpper»(«b.substring(0, b.indexOf('.'))»Data)
		«ENDIF»«ENDIF»«ENDFOR»
			
				if («entityName.toFirstLower»Bean.isEdit«entityName»Error(all«entityName»«id»s)) {
					Log.w(javaClass.name, «entityName.toFirstLower»Bean.errors())
					Toast.makeText(myContext, "Errors: " + «entityName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
				} else {
					viewLifecycleOwner.lifecycleScope.launchWhenStarted  {	
						«entityName.toFirstLower»Bean.edit«entityName»()
						Toast.makeText(myContext, "«entityName» editd!", Toast.LENGTH_LONG).show()
						
					}
				}
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		} else {
						Toast.makeText(myContext, "Please select or take an image!", Toast.LENGTH_SHORT).show()
					}
		«ENDIF»«ENDIF»«ENDFOR»
			}
	
			private fun editCancel() {
				«entityName.toFirstLower»Bean.resetData()
	«««			«id»TextField.setText("")
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		«b.substring(0,b.indexOf('.'))»ImageView.setImageResource(0)
		«ELSEIF derivedList.contains(b.substring(0,b.indexOf('.'))+"."+entityName+'@'+b.substring(b.indexOf('.')+1, b.indexOf('@')))»		«b.substring(0, b.indexOf('.'))»TextView.text = "" 
		«ELSE»		«b.substring(0, b.indexOf('.'))»TextField.setText("")
		«ENDIF»«ENDIF»«ENDFOR»
			}
			
		«FOR b: usecaseParameterList»«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»		fun onTakeImage() {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
				// Create a File reference for future access
				photoFile = getPhotoFileUri(SimpleDateFormat("yyyyMMdd_HHmmss").format(Date()) + ".jpg")
		
				// wrap File object into a content provider
				// required for API >= 24
				// See https://guides.codepath.com/android/Sharing-Content-with-Intents#sharing-files-with-api-24-or-higher
				val fileProvider = FileProvider.getUriForFile(
					myContext, "com.example.«appName»",
					photoFile)
				intent.putExtra(MediaStore.EXTRA_OUTPUT, fileProvider)
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(myContext.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					activity?.startActivityForResult(intent, captureImageActivityRequestCode)
				}
			}
		
			// Returns the File for a photo stored on disk given the fileName
			fun getPhotoFileUri(fileName: String): File {
				// Get safe storage directory for photos
				// Use `getExternalFilesDir` on Context to access package-specific directories.
				// This way, we don't need to request external read/write runtime permissions.
				val mediaStorageDir: File =
					File(myContext.getExternalFilesDir(Environment.DIRECTORY_PICTURES), logTag)
		
				// Create the storage directory if it does not exist
				if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
					Log.d(logTag, "failed to create directory")
				}
		
				// Return the file target for the photo based on filename
				return File(mediaStorageDir.path + File.separator + fileName)
			}
		
			/**
			 * getCapturedImage():
			 * Decodes and crops the captured image from camera.
			 */
			private fun getCapturedImage(): Bitmap {
				// Get the dimensions of the View
				val targetW = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».width
				val targetH = «IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».height
		
				var bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = true
		
				BitmapFactory.decodeFile(photoFile.absolutePath)
				val photoW = bmOptions.outWidth
				val photoH = bmOptions.outHeight
				val scaleFactor = Math.max(1, Math.min(photoW / targetW, photoH / targetH))
		
				bmOptions = BitmapFactory.Options()
				bmOptions.inJustDecodeBounds = false
				bmOptions.inSampleSize = scaleFactor
				bmOptions.inMutable = true
				return BitmapFactory.decodeFile(photoFile.absolutePath, bmOptions)
			}
		
			private fun rotateIfRequired(bitmap: Bitmap) {
				try {
					val exifInterface = ExifInterface(
						photoFile.absolutePath
					)
					val orientation = exifInterface.getAttributeInt(
						ExifInterface.TAG_ORIENTATION,
						ExifInterface.ORIENTATION_UNDEFINED
					)
					if (orientation == ExifInterface.ORIENTATION_ROTATE_90) {
						rotateImage(bitmap, 90f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_180) {
						rotateImage(bitmap, 180f)
					} else if (orientation == ExifInterface.ORIENTATION_ROTATE_270) {
						rotateImage(bitmap, 270f)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
			}
		
			/**
			 * Rotate the given bitmap.
			 */
			private fun rotateImage(source: Bitmap, angle: Float): Bitmap? {
				val matrix = Matrix()
				matrix.postRotate(angle)
				return Bitmap.createBitmap(
					source, 0, 0, source.width, source.height,
					matrix, true
				)
			}
		
			fun onPickImage() {
				// create Intent to take a picture and return control to the calling application
				val intent = Intent(Intent.ACTION_GET_CONTENT)
				intent.type = "image/*"
		
				// If you call startActivityForResult() using an intent that no app can handle, your app will crash.
				// So as long as the result is not null, it's safe to use the intent.
				if (intent.resolveActivity(myContext.getPackageManager()) != null) {
					// Start the image capture intent to take photo
					startActivityForResult(intent, pickImageActivityRequestCode)
				}
			}
		
			protected fun loadFromUri(photoUri: Uri?): Bitmap? {
				var image: Bitmap? = null
				try {
					image = if (Build.VERSION.SDK_INT > 27) {
						val source = ImageDecoder.createSource(
							myContext.getContentResolver(),
							photoUri!!
						)
						ImageDecoder.decodeBitmap(source)
					} else {
						MediaStore.Images.Media.getBitmap(myContext.getContentResolver(), photoUri)
					}
				} catch (e: IOException) {
					e.printStackTrace()
				}
				return image
			}
		
			override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
				super.onActivityResult(requestCode, resultCode, data)
				if (requestCode == captureImageActivityRequestCode) {
					if (resultCode == Activity.RESULT_OK) {
						val bitmap = getCapturedImage()
						rotateIfRequired(bitmap)
						«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(bitmap)
					} else { // Result was a failure
						Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
					}
				} else if (requestCode == pickImageActivityRequestCode) {
					if (resultCode == Activity.RESULT_OK) {
						val takenImage = loadFromUri(data?.data)
						«IF b.substring(b.indexOf('@')+1) == useCaseName.toFirstUpper»«IF b.substring(b.indexOf('.')+1,b.indexOf('@')) == "Bitmap"»«b.substring(0,b.indexOf('.'))»ImageView«ENDIF»«ENDIF».setImageBitmap(takenImage)
					} else { // Result was a failure
						Toast.makeText(myContext, "Picture wasn't selected!", Toast.LENGTH_SHORT).show()
					}
				}
			}
		«ENDIF»«ENDIF»«ENDFOR»
				 
		}	
	'''
	}
	
	def String getAudio(String appName, String fragmentName, String useCaseName, Usecase usecase) {
		'''
			package com.example.«appName»
			
			import android.Manifest
			import android.app.Activity
			import android.content.Context
			import android.content.Intent
			import android.content.pm.PackageManager
			import android.graphics.Bitmap
			import android.graphics.drawable.BitmapDrawable
			import android.media.MediaPlayer
			import android.media.MediaRecorder
			import android.os.Build
			import android.os.Bundle
			import android.util.Base64
			import android.util.Log
			import android.widget.*
			import android.view.View
			import android.view.ViewGroup
			import android.view.LayoutInflater
			import androidx.core.content.ContextCompat
			import androidx.core.content.PermissionChecker.checkSelfPermission
			import androidx.fragment.app.Fragment
			import java.io.ByteArrayOutputStream
			import java.io.File
			
			class «fragmentName» : Fragment(), View.OnClickListener {
				//Object declaration
				lateinit var root: View
				lateinit var myContext: Context
			
				var mediaRecorder: MediaRecorder? = null
				var mediaPlayer: MediaPlayer? = null
			
				lateinit  var «useCaseName.toFirstLower»Bean : «useCaseName.toFirstUpper»Bean
			
				var fileRecording = ""
			
				val permissionGranted = PackageManager.PERMISSION_GRANTED
				val audioPermission = Manifest.permission.RECORD_AUDIO
				val permissionRequestCode = 100
			
				lateinit var file : File
			
				lateinit var buttonPlaying : Button
				lateinit var buttonRecording : Button
				lateinit var buttonAnalysing : Button
			
				lateinit var outputTextView : TextView
			
				companion object {
					fun newInstance(c: Context): RecordingFragment {
						val fragment = RecordingFragment()
						val args = Bundle()
						fragment.arguments = args
						fragment.myContext = c
						return fragment
					}
				}
			
				override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
					root = inflater.inflate(R.layout.record_layout, container, false)
					super.onViewCreated(root, savedInstanceState)
			
					«useCaseName.toFirstLower»Bean = «useCaseName.toFirstUpper»Bean (myContext)
			
					//UI components declaration
					fileRecording = "${requireActivity().externalCacheDir?.absolutePath}/recorder.aac"
			
					buttonPlaying = root.findViewById(R.id.buttonPlayRecording)
					buttonPlaying.setOnClickListener(this)
					buttonRecording = root.findViewById(R.id.buttonRecord)
					buttonRecording.setOnClickListener(this)
					buttonAnalysing = root.findViewById(R.id.buttonAnalysing)
					buttonAnalysing.setOnClickListener(this)
			
					outputTextView = root.findViewById(R.id.outputTextView)
			
					enableDisableButtonPlayRecording()
			
					if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && ContextCompat.checkSelfPermission(myContext, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
							requestPermissions(
								arrayOf(Manifest.permission.RECORD_AUDIO), permissionRequestCode)
					}
			
					return root
				}
			
				override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
					super.onActivityResult(requestCode, resultCode, data)
					if (requestCode == permissionRequestCode && resultCode == Activity.RESULT_OK) {
							//record()
						} else { // Result was a failure
							Toast.makeText(myContext, "Picture wasn't taken!", Toast.LENGTH_SHORT).show()
						}
				}
			
				private fun isPermissionGranted(): Boolean{
					return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) checkSelfPermission(myContext,audioPermission) == permissionGranted
					else return true
			
				}
			
				private fun requestaudioPermission(){
					if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M){
						requestPermissions(arrayOf(audioPermission), permissionRequestCode)
					}
				}
			
				private fun enableDisableButtonPlayRecording(){
					buttonPlaying.isEnabled = doesFileExist()
				}
			
				private fun doesFileExist(): Boolean{
					file = File(fileRecording)
					return file.exists()
				}
			
				override fun onClick(v: View?) {
			
					when (v?.id) {
						R.id.buttonRecord-> {
							if(buttonRecording.text.toString().equals(getString(R.string.record), true)){
								record()
							}else{
								stopRecording()
								enableDisableButtonPlayRecording()
								buttonRecording.text = getString(R.string.record)
							}
						}
						R.id.buttonPlayRecording-> {
							if(buttonPlaying.text.toString().equals(getString(R.string.playRecord), true)){
								buttonPlaying.text = getString(R.string.stopPlayingRecord)
								playRecording()
							}else{
								buttonPlaying.text = getString(R.string.playRecord)
								stopPlayingRecording()
							}
			
						}
						R.id.buttonAnalysing-> {
								analysing()
						}
			
					}
				}
			
				private fun record(){
					if(!isPermissionGranted()){
						requestaudioPermission()
						return
					}
					buttonRecording.text = getString(R.string.stopRecording)
					mediaRecorder = MediaRecorder()
					mediaRecorder!!.setAudioSource(MediaRecorder.AudioSource.MIC)
					mediaRecorder!!.setOutputFormat(MediaRecorder.OutputFormat.AAC_ADTS)
					mediaRecorder!!.setOutputFile(fileRecording)
					mediaRecorder!!.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
					mediaRecorder!!.prepare()
					mediaRecorder!!.start()
				}
			
				private fun stopRecording(){
					mediaRecorder?.stop()
					mediaRecorder?.release()
					mediaRecorder = null
				}
			
				private fun playRecording(){
					buttonRecording.isEnabled = false
					mediaPlayer = MediaPlayer()
					mediaPlayer!!.setDataSource(fileRecording)
					mediaPlayer!!.prepare()
					mediaPlayer!!.start()
					mediaPlayer!!.setOnCompletionListener {
						buttonPlaying.text = getString(R.string.playRecord)
						buttonRecording.isEnabled = true
					}
				}
			
				private fun stopPlayingRecording(){
			
					mediaPlayer?.stop()
					mediaPlayer?.release()
					mediaPlayer = null
				}
			
				fun «useCaseName.toFirstLower» () {
					if (doesFileExist()) {
			«FOR par:  usecase.params»«IF par.type.get.toString =='File'»			«useCaseName.toFirstLower»Bean.set«par.name.toFirstUpper»(«par.name.toFirstLower»)«ENDIF»«ENDFOR»
			
						if («useCaseName.toFirstLower»Bean.is«useCaseName.toFirstUpper»Error()) {
							Log.w(javaClass.name, «useCaseName.toFirstLower»Bean.errors())
							Toast.makeText(requireContext(), "Errors: " + «useCaseName.toFirstLower»Bean.errors(), Toast.LENGTH_LONG).show()
						} else {
							outputTextView.setText(«useCaseName.toFirstLower»Bean.«useCaseName.toFirstLower»())
						}
					} else {
						Toast.makeText(myContext, "Please register your voice!", Toast.LENGTH_SHORT).show()
					}
			
				}
			}
		'''
	}
	
	def String add (String appName, String fragmentName, String entityName, String entityName2, String screen, String id, String id2, String useCaseName, List<String> classNameCloud  ) {
		'''
			package com.example.«appName»
			
			import android.content.Context
			import android.os.Bundle
			import android.util.Log
			import android.view.LayoutInflater
			import android.view.View
			import android.view.ViewGroup
			import android.view.inputmethod.InputMethodManager
			import android.widget.*
			import androidx.fragment.app.Fragment
			import java.util.*
			
			class «fragmentName» : Fragment() , View.OnClickListener, AdapterView.OnItemSelectedListener {
			    private lateinit var root: View
			    private lateinit var myContext: Context
			    private lateinit var model: ModelFacade
			    
			    private lateinit var «entityName2.toLowerCase»Bean: «entityName2.toFirstUpper»Bean
			
			    private lateinit var «id»Spinner: Spinner
			    private lateinit var «id2»Spinner: Spinner
			
			    private var all«entityName.toFirstUpper»«id»s: List<String> = ArrayList()
			    private var all«entityName2.toFirstUpper»«id2»s: List<String> = ArrayList()
			
			    private lateinit var «id»TextField: EditText
			    private var «id»Data = ""
			    private lateinit var «id2»TextField: EditText
			    private var «id2»Data = ""
			    
			    private lateinit var okButton: Button
			    private lateinit var cancelButton: Button
			
			    companion object {
			        fun newInstance(c: Context): «fragmentName» {
			            val fragment = «fragmentName»()
			            val args = Bundle()
			            fragment.arguments = args
			            fragment.myContext = c
			            return fragment
			        }
			    }
			
			    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
			        root = inflater.inflate(R.layout.«screen», container, false)
			        super.onViewCreated(root, savedInstanceState)
			        return root
			    }
			
			    override fun onResume() {
			        super.onResume()
			        model = ModelFacade.getInstance(myContext)
			«IF classNameCloud.contains(entityName)»		Log.i("model",model.list«entityName»().toString())
					Log.i("model",model.all«entityName»«id.toFirstUpper»s().toString())«ENDIF»
			        
			        all«entityName.toFirstUpper»«id»s = model.all«entityName.toFirstUpper»«id.toFirstUpper»s()
			        «id»TextField = root.findViewById<View>(R.id.«useCaseName»«id»Field) as EditText
			        «id»Spinner = root.findViewById<View>(R.id.«useCaseName»«id»Spinner) as Spinner
			        val «id»Adapter: ArrayAdapter<String> =
			            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName.toFirstUpper»«id»s)
			        «id»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			        «id»Spinner.setAdapter(«id»Adapter)
			        «id»Spinner.setOnItemSelectedListener(this)
			       
			«IF classNameCloud.contains(entityName2)»		Log.i("model",model.list«entityName2»().toString())
					Log.i("model",model.all«entityName2»«id2.toFirstUpper»s().toString())«ENDIF»
					
					all«entityName2.toFirstUpper»«id2»s = model.all«entityName2.toFirstUpper»«id2.toFirstUpper»s()
			        «id2»TextField = root.findViewById<View>(R.id.«useCaseName»«id2»Field) as EditText
			        «id2»Spinner = root.findViewById<View>(R.id.«useCaseName»«id2»Spinner) as Spinner
			        val «id2»Adapter: ArrayAdapter<String> =
			            ArrayAdapter<String>(myContext, android.R.layout.simple_spinner_item, all«entityName2.toFirstUpper»«id2»s)
			        «id2»Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
			        «id2»Spinner.setAdapter(«id2»Adapter)
			        «id2»Spinner.setOnItemSelectedListener(this)
		
			        «entityName2.toLowerCase»Bean = «entityName2.toFirstUpper»Bean(myContext)
			
			        okButton = root.findViewById(R.id.«useCaseName»OK)
			        okButton.setOnClickListener(this)
			        cancelButton = root.findViewById(R.id.«useCaseName»Cancel)
			        cancelButton.setOnClickListener(this)
			    }
			
			    override fun onItemSelected(parent: AdapterView<*>, v: View?, position: Int, id: Long) {
			        if (parent === «id»Spinner) {
			            «id»TextField.setText(all«entityName.toFirstUpper»«id»s.get(position))
			        }
			        if (parent ==«id2»Spinner) {
			            «id2»TextField.setText(all«entityName2.toFirstUpper»«id2»s.get(position))
			        }
			    }
			
			    override fun onNothingSelected(parent: AdapterView<*>?) {
			    	//onNothingSelected
			    }
			
			    override fun onClick(v: View?) {
			        val imm = myContext.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
			        try {
			            imm.hideSoftInputFromWindow(v?.windowToken, 0)
			        } catch (e: Exception) {
			        	 e.message
			        }
			
			        when (v?.id) {
			            R.id.«useCaseName»OK -> {
			                «useCaseName»OK()
			            }
			            R.id.«useCaseName»Cancel -> {
			                «useCaseName»Cancel()
			            }
			        }
			    }
			
			    private fun «useCaseName»OK() {
			        «id»Data = «id»TextField.getText().toString() + ""
			        «entityName2.toLowerCase»Bean.set«id.toFirstUpper»(«id»Data)
			        «id2»Data = «id2»TextField.getText().toString() + ""
			        «entityName2.toLowerCase»Bean.set«id2.toFirstUpper»(«id2»Data)
			        if («entityName2.toLowerCase»Bean.is«useCaseName.toFirstUpper»Error()) {
			            Log.w(javaClass.name, «entityName2.toLowerCase»Bean.errors())
			            Toast.makeText(myContext, "Errors: " + «entityName2.toLowerCase»Bean.errors(), Toast.LENGTH_LONG).show()
			        } else {
			            «entityName2.toLowerCase»Bean.«useCaseName»()
			            Toast.makeText(myContext, "added!", Toast.LENGTH_LONG).show()
			            
			        }
			    }
			
			    private fun «useCaseName»Cancel() {
			        «entityName2.toLowerCase»Bean.resetData()
			        «id»TextField.setText("")
			        «id2»TextField.setText("")
			    }
			}
		'''
	}
	
	def String changeTyped(Boolean written) {
		typed = true
		return ""
	}
	
	def String changeTyped2(Boolean written) {
		typed2 = true
		return ""
	}
	
	def String changeTyped3(Boolean written) {
		typed3 = true
		return ""
	}

}