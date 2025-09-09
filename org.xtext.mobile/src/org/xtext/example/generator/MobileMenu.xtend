//package org.xtext.example.generator
//
//import org.xtext.example.mobile.Menu
//import org.xtext.example.mobile.ItemMenu
//
//class MobileMenu { 
//		 
//	//Generate Kotlin Menu
//	def String generateMenuKotlin(Menu m, String menuName){ 
//	'''
//	       	    override fun onCreateOptionsMenu(menu: Menu): Boolean {
//	       	             menuInflater.inflate(R.menu.«menuName», menu)
//	       	             return true
//	       	        }
//	       	                     
//	       	    override fun onOptionsItemSelected(item: MenuItem): Boolean {
//	       	        	return when (item.itemId) {
//	       	        		«FOR i : m.items»
//	       	        		R.id.«i.text.replaceAll(" ", "_")» -> {
//	       	        		        	Toast.makeText(applicationContext, "click on «i.text»", Toast.LENGTH_LONG).show()
//	       	        		        	return true
//	       	        		        	} 
//	       	        		«ENDFOR»
//	       	            	else -> super.onOptionsItemSelected(item)
//	       	        }
//	       	   }
//	'''}
//	
//	//Generate Swift menu
//	def String generateMenuSwift(Menu m) 
//	{'''
//		 .toolbar {
//		     ToolbarItem(placement: .primaryAction) {
//		         Menu {
//		               
//					  «FOR i : m.items»
//					  	«i.generateItems»
//					  «ENDFOR»
//		               }
//		           label: {
//		               Label("Add", systemImage: "plus")
//		           }
//		        }
//		     }
//	'''}
//
//	//Generate menu items
//	def Object generateItems(ItemMenu i) {
//	'''
//	«IF i.subMenu.length != 0»
//	Menu("«i.text»") {
//		  «FOR s : i.subMenu»
//		  «s.generateItems»
//		  «ENDFOR»
//	}
//	«ELSE»   
//	Button(action: {}) {
//	    Text("«i.text»")
//	}
//	«ENDIF»
//	'''}
//}
