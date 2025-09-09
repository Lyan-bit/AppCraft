package org.xtext.example.generator

import java.util.ArrayList
import java.util.List
import java.util.regex.Pattern
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.xtext.example.mobile.Bar
import org.xtext.example.mobile.Button
import org.xtext.example.mobile.CheckBox
import org.xtext.example.mobile.HexColorDef
import org.xtext.example.mobile.Image
import org.xtext.example.mobile.ItemMenu
import org.xtext.example.mobile.Menu
import org.xtext.example.mobile.NamedColorDef
import org.xtext.example.mobile.RadioButton
import org.xtext.example.mobile.RadioGroup
import org.xtext.example.mobile.Screen
import org.xtext.example.mobile.Scroll
import org.xtext.example.mobile.Spinner
import org.xtext.example.mobile.Style
import org.xtext.example.mobile.StyleAssignment
import org.xtext.example.mobile.StyleBody
import org.xtext.example.mobile.Switch
import org.xtext.example.mobile.TextInput
import org.xtext.example.mobile.TextView

class KotlinScreens { 

	var nameID = "" 
	var List<String> stringNameList = new ArrayList<String>()

	
/**
 *    
 * Tab Screen Kotlin
 * 
 */
 
	def Object generateTabScreenKotlin(Screen screen) {
		var fragmentName = "todo"
		'''<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
            xmlns:tools="http://schemas.android.com/tools"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:stretchColumns="1"
            tools:context=".«fragmentName»">
											             
		«FOR element : screen.viewGUIElements»«IF element instanceof Image»«element.generate»«ELSE»            <TableRow>
					     «element.generate»
		            </TableRow>
							«ENDIF»
					«ENDFOR»
					  
</TableLayout>
		'''
	}
	
/**
 *    
 * UI components Kotlin (RadioGroup)
 * 
 */
	
	//Generate RadioGroup
	def dispatch Object generate(RadioGroup r) {
	'''
		<TextView
		     android:id="@+id/«r.name.replaceAll(" ","_")»RadioGroupLabel"
		«IF r.hint !== null »     android:hint="«r.hint»"
		«ENDIF»
		«IF r.style === null »    android:textStyle="bold"
		     android:background="#EEFFBB"
		«ELSEIF  r.style !== null »     «r.style.generate»
		«ENDIF»
		«IF r.label != "" && r.label !== null»     android:text="@string/«checkName(r.label)»"
				     «updateStringName(nameID,r.label)»
		«ENDIF»
		/>
		
		<RadioGroup
		      android:id="@+id/«r.name.replaceAll(" ","_")»"
		      android:orientation="«r.ore»"
		      android:layout_span="4"
		      android:layout_width="fill_parent"	
		      android:layout_height="wrap_content" >
		                         
		«FOR i : r.items»     «i.generate»
		«ENDFOR»
		</RadioGroup>
	'''}

/**
 *    
 * UI components Kotlin (RadioButton)
 * 
 */
	//Generate RadioButton
	def dispatch Object generate(RadioButton r) {
	''' 
	<RadioButton
		  android:id="@+id/«r.label.replaceAll(" ","_")»"
		  android:layout_width="wrap_content"
		  android:layout_height="wrap_content"
		  «IF r.label != "" && r.label !== null»
		  android:text="@string/«checkName(r.label)»"
		  		     «updateStringName(nameID,r.label)»
		  «ENDIF»
	«IF r.checked.toString == "true" || r.checked.toString == "True"  »     android:checked="true"
	«ELSEIF r.checked.toString == "false" || r.checked.toString == "False"  »      android:checked="false"
	«ENDIF»
	/>
	'''}
	
/**
 *    
 * UI components Kotlin (Spinner)
 * 
 */
	
	//Generate Spinner
	def dispatch Object generate(Spinner s){
	'''
				<TextView
				    android:id="@+id/«s.name.replaceAll(" ","_")»SpinnerLabel"
					 «IF s.hint !== null »
					 android:hint="«s.hint»"
					 «ENDIF»
					 «IF s.style === null »
					 android:textStyle="bold"
					 android:background="#EEFFBB"
					 «ELSEIF  s.style !== null »
					 «s.style.generate»
					 «ENDIF»
					 android:textStyle="bold"
					 android:background="#EEFFBB"
					 «IF s.label !== null && s.label != "" »
					 android:text="@string/«checkName(s.label)»"
					 		     «updateStringName(nameID,s.label)»
					 «ENDIF»
				/>
					
				<Spinner
				     android:id="@+id/«s.name»"
				     android:layout_width="fill_parent"
				     android:layout_height="wrap_content"
				     android:layout_span="4"
				/>
	'''}
	
/**
 *    
 * UI components Kotlin (TextInput)
 * 
 */
	
	//Generate TextInput
	def dispatch Object generate(TextInput t) {
	'''
		<TextView
			 android:id="@+id/«t.name.replaceAll(" ","_")»TextInputLabel"
			«IF t.hint !== null »
			android:hint="«t.hint»"
			«ENDIF»
			«IF t.style === null »
			android:textStyle="bold"
			android:background="#EEFFBB"
			«ELSEIF  t.style !== null »
			«t.style.generate»
			«ENDIF»
			«IF t.label !== null && t.label != "" »
			android:text="@string/«checkName(t.label)»"
					     «updateStringName(nameID,t.label)»
			«ENDIF»
		/>
		
		<EditText
			 android:id="@+id/«t.name»"
			 «IF t.type !== null »
			 android:inputType="«t.type»"
			 «ELSEIF t.type == "textMultiLine" »
			 android:gravity="start|top"
			 «ENDIF»
			 android:layout_span="4"
		/>
	'''}
	
/**
 *    
 * UI components Kotlin (Button)
 * 
 */
	 
	//Generate Button
	def dispatch Object generate(Button b) { 
	var operationName = ""
		'''
			<Button
			      android:id="@+id/«b.name.replaceAll(" ","_")»"
				   android:layout_width="wrap_content"
				   android:layout_height="wrap_content"
				   «IF b.style !== null »
				   «b.style.generate»
				   «ENDIF»
				   android:background="#AAAAFF"
				   android:layout_column="1"
			
				   «IF b.label !== null && b.label != ""»
				   android:text="@string/«checkName(b.label)»"
				   		     «updateStringName(nameID,b.label)»
				   «ENDIF»
				   «IF operationName != "" »
				   android:onClick="«operationName»"
				   «ENDIF» 
			/>
		    ''' 
	}
	
/**
 *    
 * UI components Kotlin (TextView)
 * 
 */
	
	//Generate TextView
	def dispatch Object generate(TextView l) {
	'''
	<TextView
	     android:id="@+id/«l.name.replaceAll(" ","_")»TextViewLabel"
	«IF l.hint !== null »     android:hint="«l.hint»"
	«ENDIF»
	«IF l.style === null »    android:textStyle="bold"
	     android:background="#EEFFBB"
	«ELSEIF l.style !== null »     «l.style.generate»
	«ENDIF»
	«IF l.label !== null && l.label != ""»     android:text="@string/«checkName(l.label)»"
			     «updateStringName(nameID,l.label)»
	«ENDIF»
	/>
	
	<TextView
	     android:id="@+id/«l.name.replaceAll(" ","_")»"
	«IF l.style !== null »     «l.style.generate»
	«ENDIF»
	     android:layout_span="4"
	/>
	'''}
	
/**
 *    
 * UI components Kotlin (Image)
 * 
 */
	
	//Generate Image
	def dispatch Object generate(Image i) 
	{'''
		<ImageView
		      android:id="@+id/«i.name.replaceAll(" ","_")»"
		      android:src="@drawable/«i.src»"
		«IF i.height != 0 && i.width != 0»     android:layout_height="«i.height»dp"
		     android:layout_width="«i.width»dp"
		«ENDIF»/>
	'''}
	
/**
 *    
 * UI components Kotlin (CheckBox)
 * 
 */
	
	//Generate CheckBox
	def dispatch Object generate(CheckBox c) 
	{'''
		<TextView
		     android:id="@+id/«c.name.replaceAll(" ","_")»CheckBoxLabel"
		«IF c.hint !== null »     android:hint="«c.hint»"
		«ENDIF»
		«IF c.style === null »    android:textStyle="bold"
			 android:background="#EEFFBB"
		«ELSEIF  c.style !== null »     «c.style.generate»
		«ENDIF»
		«IF c.label !== null && c.label != "" »     android:text="@string/«checkName(c.label)»"
				     «updateStringName(nameID,c.label)»
		«ENDIF»
		/>
		<CheckBox
		     android:id="@+id/«c.name.replaceAll(" ","_")»"
		«IF c.label !== null && c.label != "" »     android:text="@string/«checkName(c.label)»"
				     «updateStringName(nameID,c.label)»
		«ENDIF»
		«IF c.checked == true »     android:checked="true"
«ELSEIF c.checked == false»     android:checked="false"
		«ENDIF»
		/>
	'''}
	
/**
 *    
 * UI components Kotlin (Bar)
 * 
 */

	// Generate Bar
	def dispatch Object generate(Bar b) {
	'''
	<TextView
	     android:id="@+id/«b.name.replaceAll(" ","_")»BarLabel"
	«IF b.hint !== null »     android:hint="«b.hint»"
    «ENDIF»
	«IF b.style !== null »     «b.style.generate»
	«ENDIF»
	«IF b.label !== null && b.label != ""»     android:text="@string/«checkName(b.label)»"
			     «updateStringName(nameID,b.label)»
	«ENDIF»
	/>
					       
	
	«IF b.type == "loadingBar" »
	<ProgressBar
	     android:id="@+id/«b.name.replaceAll(" ","_")»"
	     style="?android:attr/progressBarStyle" />
	«ELSEIF b.type == "horizontalBar"»
	<ProgressBar
		 android:id="@+id/«b.name.replaceAll(" ","_")»"
		 style="?android:attr/progressBarStyleHorizontal" />
	«ELSEIF b.type == "seekBar"»
	<SeekBar
	     android:id="@+id/«b.name.replaceAll(" ","_")»" />
	«ELSEIF b.type == "seekBarDiscrete"»
	<SeekBar
	     android:id="@+id/«b.name.replaceAll(" ","_")»"
	     style="@style/Widget.AppCompat.SeekBar.Discrete"
	     android:max="10"
	     android:progress="3" />
	«ELSEIF b.type == "ratingBar"»
	<RatingBar
	     android:id="@+id/«b.name.replaceAll(" ","_")»" />
	«ENDIF»
	
	'''}
	
/**
 *    
 * UI components Kotlin (Switch)
 * 
 */
	
	// Generate Switch
	def dispatch Object generate(Switch s) {
	'''
		<TextView
		     android:id="@+id/«s.name.replaceAll(" ","_")»SwitchLabel"
		«IF s.hint !== null »     android:hint="«s.hint»"
		«ENDIF»
		«IF s.style !== null »     «s.style.generate»
		«ENDIF»
		«IF s.label !== null && s.label != ""»     android:text="@string/«checkName(s.label)»"
				     «updateStringName(nameID,s.label)»
		«ENDIF»
		/>
							       
		<Switch
		     android:id="@+id/«s.name.replaceAll(" ","_")»"
		«IF s.label !== null && s.label != "" »     android:text="@string/«checkName(s.label)»"
				     «updateStringName(nameID,s.label)»
		«ENDIF»
		«IF s.checked == true »     android:checked="true"
		«ELSEIF s.checked == false»     android:checked="false"
		«ENDIF»/>
	'''}
	
/**
 *    
 * UI components Kotlin (Scroll)
 * 
 */
	
	// Generate Scroll
	def dispatch Object generate(Scroll s) {
	'''
		<ScrollView
		       android:layout_width="match_parent"
			   android:layout_height="match_parent"
			   android:id="@+id/bio_scroll">
		«FOR v : s.views»     «v.generate»
	    «ENDFOR»	    	    	  
		</ScrollView>
	'''}
	
	//Generate Style
	def dispatch Object generate(StyleAssignment sa) {
	'''
		«IF sa.definition !== null »
			«sa.definition.generate»
		   «ELSE»
			«sa.reference.generate»
		   «ENDIF»	    
	'''}
	
/**
 *    
 * UI Style Kotlin
 * 
 */

	def dispatch Object generate(Style s) 
	'''«s.body.generate»'''

	def dispatch Object generate(StyleBody sb) {
	'''
		«IF sb.fontSize != 0»	 android:textSize="«sb.fontSize»sp"
		«ENDIF»
		«IF sb.textColor !== null »	   android:textColor="«sb.textColor.generate»"
		«ENDIF»
		«IF sb.backgroundColor !== null »	 android:background="«sb.backgroundColor.generate»"
		«ENDIF»
		«IF sb.bold == true && sb.italic == true»	 android:textStyle="bold|italic"
		«ELSEIF sb.bold == true && sb.italic == false»	 android:textStyle="bold"
		«ELSEIF sb.bold == false && sb.italic == true»	 android:textStyle="italic"
		«ENDIF»		
	'''}

	def dispatch Object generate(HexColorDef c) 
	'''«c.color»'''

	def dispatch Object generate(NamedColorDef s) 
	'''@android:color/«s.color»'''
	
	
	// Generate strings file that contains values' name of (GUI, App name, Menu)  string.xml
	def GenerateResourceStringValue(Resource resource, IFileSystemAccess2 fsa, String appName) {
		fsa.generateFile(appName+"/Kotlin/values/strings.xml", '<resources> \n' +  "<string name=\"app_name\">" + appName + "</string> \n" + printStringName + '</resources> \n')
	}

	//For string.xml file
	//To ensure that name confirms UI components rules
	def String checkName (String name) {
		nameID = "" 
		
		if ( name.contains(" ") )
			 nameID = name.substring(0,name.indexOf(" "))
			 
		else if ( Pattern.compile("[:!@#\\$%&*()_+=|<>?{}~-]").matcher(name).find() )
		          nameID = Pattern.compile("[:!@#\\$%&*()_+=|<>?{}~-]").matcher(name).replaceFirst("")
		else 
		     nameID = name
		     
		return nameID
	}

	//For string.xml file	
	def String printStringName () {
		var value = ""
		for (s : stringNameList) 
			value = value + "<string name=\"" + s.substring(0,s.indexOf('&')) + "\">" + s.substring(s.indexOf('&')+1,s.length) + "</string>" + '\n'
		return value
	}
	

	//For string.xml file
	def String updateStringName (String id, String name) {
		var ids = ""
		if (! stringNameList.contains(id+"&"+name) && stringNameList != "" && !ids.contains(id))
			 { stringNameList.add(id + "&" + name)   
			   ids = ids + id
			 }  
		return ""
	}

	//Generate menu
	def Object generateMenuScreenKotlin(Menu m) {
	'''
		<menu xmlns:app="http://schemas.android.com/apk/res-auto" 
		      xmlns:android="http://schemas.android.com/apk/res/android">
		      
			  «FOR i : m.items»
			  	«i.generate»
			  «ENDFOR»
			  
		</menu>
	'''}

	//For menu inside menu
	def dispatch Object generate(Menu m) {
	'''
	<menu xmlns:app="http://schemas.android.com/apk/res-auto" 
		  xmlns:android="http://schemas.android.com/apk/res/android">
		          
	«FOR i : m.items»
		«i.generate»
	«ENDFOR» 
		    	  
	</menu>''' }

	//Generate menu items
	def dispatch Object generate(ItemMenu i) {
	'''
	<item android:id="@+id/«i.text.replaceAll(" ","_")»"
	«IF i.text !== null && i.text != ""»      android:title="@string/«checkName(i.text)»"
	«updateStringName(nameID,i.text)»«ENDIF»
	      «IF i.show !== null »app:showAsAction="«i.show»"«ENDIF»
	«IF i.subMenu.length != 0»>
	                            
		  <menu xmlns:app="http://schemas.android.com/apk/res-auto" 
		  		xmlns:android="http://schemas.android.com/apk/res/android">
		  «FOR s : i.subMenu»
		  «s.generate»
		  «ENDFOR»
		  </menu>
		  </item>
	«ELSE»/>
	                             
		  «ENDIF»
	'''}
	
}
