package org.xtext.example.generator;

import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.xbase.lib.Conversions;
import org.xtext.example.mobile.Bar;
import org.xtext.example.mobile.Button;
import org.xtext.example.mobile.CheckBox;
import org.xtext.example.mobile.Color;
import org.xtext.example.mobile.HexColorDef;
import org.xtext.example.mobile.Image;
import org.xtext.example.mobile.ItemMenu;
import org.xtext.example.mobile.Menu;
import org.xtext.example.mobile.NamedColor;
import org.xtext.example.mobile.NamedColorDef;
import org.xtext.example.mobile.Orientation;
import org.xtext.example.mobile.RadioButton;
import org.xtext.example.mobile.RadioGroup;
import org.xtext.example.mobile.Screen;
import org.xtext.example.mobile.Scroll;
import org.xtext.example.mobile.Spinner;
import org.xtext.example.mobile.Status;
import org.xtext.example.mobile.Style;
import org.xtext.example.mobile.StyleAssignment;
import org.xtext.example.mobile.StyleBody;
import org.xtext.example.mobile.Switch;
import org.xtext.example.mobile.TextInput;
import org.xtext.example.mobile.TextInputType;
import org.xtext.example.mobile.TextView;
import org.xtext.example.mobile.ViewGUIElement;

@SuppressWarnings("all")
public class KotlinScreens {
  private String nameID = "";

  private List<String> stringNameList = new ArrayList<String>();

  /**
   * Tab Screen Kotlin
   */
  public Object generateTabScreenKotlin(final Screen screen) {
    CharSequence _xblockexpression = null;
    {
      String fragmentName = "todo";
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("<TableLayout xmlns:android=\"http://schemas.android.com/apk/res/android\"");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("xmlns:tools=\"http://schemas.android.com/tools\"");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("android:layout_width=\"match_parent\"");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("android:layout_height=\"match_parent\"");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("android:stretchColumns=\"1\"");
      _builder.newLine();
      _builder.append("            ");
      _builder.append("tools:context=\".");
      _builder.append(fragmentName, "            ");
      _builder.append("\">");
      _builder.newLineIfNotEmpty();
      _builder.append("\t\t\t\t\t\t\t\t\t\t\t             ");
      _builder.newLine();
      _builder.append("\t\t");
      {
        EList<ViewGUIElement> _viewGUIElements = screen.getViewGUIElements();
        for(final ViewGUIElement element : _viewGUIElements) {
          {
            if ((element instanceof Image)) {
              Object _generate = this.generate(element);
              _builder.append(_generate, "\t\t");
            } else {
              _builder.append("            <TableRow>");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("\t\t\t     ");
              Object _generate_1 = this.generate(element);
              _builder.append(_generate_1, "\t\t\t\t\t     ");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("            ");
              _builder.append("</TableRow>");
              _builder.newLine();
            }
          }
        }
      }
      _builder.append("\t\t\t\t\t  ");
      _builder.newLine();
      _builder.append("</TableLayout>");
      _builder.newLine();
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  /**
   * UI components Kotlin (RadioGroup)
   */
  protected Object _generate(final RadioGroup r) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = r.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "     ");
    _builder.append("RadioGroupLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = r.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("     android:hint=\"");
        String _hint_1 = r.getHint();
        _builder.append(_hint_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = r.getStyle();
      boolean _tripleEquals = (_style == null);
      if (_tripleEquals) {
        _builder.append("    android:textStyle=\"bold\"");
        _builder.newLineIfNotEmpty();
        _builder.append("     ");
        _builder.append("android:background=\"#EEFFBB\"");
        _builder.newLine();
      } else {
        StyleAssignment _style_1 = r.getStyle();
        boolean _tripleNotEquals_1 = (_style_1 != null);
        if (_tripleNotEquals_1) {
          _builder.append("     ");
          Object _generate = this.generate(r.getStyle());
          _builder.append(_generate);
          _builder.newLineIfNotEmpty();
        }
      }
    }
    {
      if (((!Objects.equal(r.getLabel(), "")) && (r.getLabel() != null))) {
        _builder.append("     android:text=\"@string/");
        String _checkName = this.checkName(r.getLabel());
        _builder.append(_checkName);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, r.getLabel());
        _builder.append(_updateStringName, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.newLine();
    _builder.append("<RadioGroup");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll_1 = r.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll_1, "      ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    _builder.append("android:orientation=\"");
    Orientation _ore = r.getOre();
    _builder.append(_ore, "      ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    _builder.append("android:layout_span=\"4\"");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("android:layout_width=\"fill_parent\"\t");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("android:layout_height=\"wrap_content\" >");
    _builder.newLine();
    _builder.append("                         ");
    _builder.newLine();
    {
      EList<RadioButton> _items = r.getItems();
      for(final RadioButton i : _items) {
        _builder.append("     ");
        Object _generate_1 = this.generate(i);
        _builder.append(_generate_1);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("</RadioGroup>");
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (RadioButton)
   */
  protected Object _generate(final RadioButton r) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<RadioButton");
    _builder.newLine();
    _builder.append("\t  ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = r.getLabel().replaceAll(" ", "_");
    _builder.append(_replaceAll, "\t  ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("\t  ");
    _builder.append("android:layout_width=\"wrap_content\"");
    _builder.newLine();
    _builder.append("\t  ");
    _builder.append("android:layout_height=\"wrap_content\"");
    _builder.newLine();
    {
      if (((!Objects.equal(r.getLabel(), "")) && (r.getLabel() != null))) {
        _builder.append("\t  ");
        _builder.append("android:text=\"@string/");
        String _checkName = this.checkName(r.getLabel());
        _builder.append(_checkName, "\t  ");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t  ");
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, r.getLabel());
        _builder.append(_updateStringName, "\t  \t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((Objects.equal(r.getChecked().toString(), "true") || Objects.equal(r.getChecked().toString(), "True"))) {
        _builder.append("     android:checked=\"true\"");
        _builder.newLineIfNotEmpty();
      } else {
        if ((Objects.equal(r.getChecked().toString(), "false") || Objects.equal(r.getChecked().toString(), "False"))) {
          _builder.append("      android:checked=\"false\"");
          _builder.newLineIfNotEmpty();
        }
      }
    }
    _builder.append("/>");
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (Spinner)
   */
  protected Object _generate(final Spinner s) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = s.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "    ");
    _builder.append("SpinnerLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = s.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("\t ");
        _builder.append("android:hint=\"");
        String _hint_1 = s.getHint();
        _builder.append(_hint_1, "\t ");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = s.getStyle();
      boolean _tripleEquals = (_style == null);
      if (_tripleEquals) {
        _builder.append("\t ");
        _builder.append("android:textStyle=\"bold\"");
        _builder.newLine();
        _builder.append("\t ");
        _builder.append("android:background=\"#EEFFBB\"");
        _builder.newLine();
      } else {
        StyleAssignment _style_1 = s.getStyle();
        boolean _tripleNotEquals_1 = (_style_1 != null);
        if (_tripleNotEquals_1) {
          _builder.append("\t ");
          Object _generate = this.generate(s.getStyle());
          _builder.append(_generate, "\t ");
          _builder.newLineIfNotEmpty();
        }
      }
    }
    _builder.append("\t ");
    _builder.append("android:textStyle=\"bold\"");
    _builder.newLine();
    _builder.append("\t ");
    _builder.append("android:background=\"#EEFFBB\"");
    _builder.newLine();
    {
      if (((s.getLabel() != null) && (!Objects.equal(s.getLabel(), "")))) {
        _builder.append("\t ");
        _builder.append("android:text=\"@string/");
        String _checkName = this.checkName(s.getLabel());
        _builder.append(_checkName, "\t ");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t ");
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, s.getLabel());
        _builder.append(_updateStringName, "\t \t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.append("\t");
    _builder.newLine();
    _builder.append("<Spinner");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _name = s.getName();
    _builder.append(_name, "     ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("     ");
    _builder.append("android:layout_width=\"fill_parent\"");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:layout_height=\"wrap_content\"");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:layout_span=\"4\"");
    _builder.newLine();
    _builder.append("/>");
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (TextInput)
   */
  protected Object _generate(final TextInput t) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("\t ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = t.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "\t ");
    _builder.append("TextInputLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = t.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("\t");
        _builder.append("android:hint=\"");
        String _hint_1 = t.getHint();
        _builder.append(_hint_1, "\t");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = t.getStyle();
      boolean _tripleEquals = (_style == null);
      if (_tripleEquals) {
        _builder.append("\t");
        _builder.append("android:textStyle=\"bold\"");
        _builder.newLine();
        _builder.append("\t");
        _builder.append("android:background=\"#EEFFBB\"");
        _builder.newLine();
      } else {
        StyleAssignment _style_1 = t.getStyle();
        boolean _tripleNotEquals_1 = (_style_1 != null);
        if (_tripleNotEquals_1) {
          _builder.append("\t");
          Object _generate = this.generate(t.getStyle());
          _builder.append(_generate, "\t");
          _builder.newLineIfNotEmpty();
        }
      }
    }
    {
      if (((t.getLabel() != null) && (!Objects.equal(t.getLabel(), "")))) {
        _builder.append("\t");
        _builder.append("android:text=\"@string/");
        String _checkName = this.checkName(t.getLabel());
        _builder.append(_checkName, "\t");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t");
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, t.getLabel());
        _builder.append(_updateStringName, "\t\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.newLine();
    _builder.append("<EditText");
    _builder.newLine();
    _builder.append("\t ");
    _builder.append("android:id=\"@+id/");
    String _name = t.getName();
    _builder.append(_name, "\t ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    {
      TextInputType _type = t.getType();
      boolean _tripleNotEquals_2 = (_type != null);
      if (_tripleNotEquals_2) {
        _builder.append("\t ");
        _builder.append("android:inputType=\"");
        TextInputType _type_1 = t.getType();
        _builder.append(_type_1, "\t ");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      } else {
        TextInputType _type_2 = t.getType();
        boolean _equals = Objects.equal(_type_2, "textMultiLine");
        if (_equals) {
          _builder.append("\t ");
          _builder.append("android:gravity=\"start|top\"");
          _builder.newLine();
        }
      }
    }
    _builder.append("\t ");
    _builder.append("android:layout_span=\"4\"");
    _builder.newLine();
    _builder.append("/>");
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (Button)
   */
  protected Object _generate(final Button b) {
    CharSequence _xblockexpression = null;
    {
      String operationName = "";
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("<Button");
      _builder.newLine();
      _builder.append("      ");
      _builder.append("android:id=\"@+id/");
      String _replaceAll = b.getName().replaceAll(" ", "_");
      _builder.append(_replaceAll, "      ");
      _builder.append("\"");
      _builder.newLineIfNotEmpty();
      _builder.append("\t   ");
      _builder.append("android:layout_width=\"wrap_content\"");
      _builder.newLine();
      _builder.append("\t   ");
      _builder.append("android:layout_height=\"wrap_content\"");
      _builder.newLine();
      {
        StyleAssignment _style = b.getStyle();
        boolean _tripleNotEquals = (_style != null);
        if (_tripleNotEquals) {
          _builder.append("\t   ");
          Object _generate = this.generate(b.getStyle());
          _builder.append(_generate, "\t   ");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("\t   ");
      _builder.append("android:background=\"#AAAAFF\"");
      _builder.newLine();
      _builder.append("\t   ");
      _builder.append("android:layout_column=\"1\"");
      _builder.newLine();
      _builder.newLine();
      {
        if (((b.getLabel() != null) && (!Objects.equal(b.getLabel(), "")))) {
          _builder.append("\t   ");
          _builder.append("android:text=\"@string/");
          String _checkName = this.checkName(b.getLabel());
          _builder.append(_checkName, "\t   ");
          _builder.append("\"");
          _builder.newLineIfNotEmpty();
          _builder.append("\t   ");
          _builder.append("\t\t     ");
          String _updateStringName = this.updateStringName(this.nameID, b.getLabel());
          _builder.append(_updateStringName, "\t   \t\t     ");
          _builder.newLineIfNotEmpty();
        }
      }
      {
        boolean _notEquals = (!Objects.equal(operationName, ""));
        if (_notEquals) {
          _builder.append("\t   ");
          _builder.append("android:onClick=\"");
          _builder.append(operationName, "\t   ");
          _builder.append("\"");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("/>");
      _builder.newLine();
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  /**
   * UI components Kotlin (TextView)
   */
  protected Object _generate(final TextView l) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = l.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "     ");
    _builder.append("TextViewLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = l.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("     android:hint=\"");
        String _hint_1 = l.getHint();
        _builder.append(_hint_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = l.getStyle();
      boolean _tripleEquals = (_style == null);
      if (_tripleEquals) {
        _builder.append("    android:textStyle=\"bold\"");
        _builder.newLineIfNotEmpty();
        _builder.append("     ");
        _builder.append("android:background=\"#EEFFBB\"");
        _builder.newLine();
      } else {
        StyleAssignment _style_1 = l.getStyle();
        boolean _tripleNotEquals_1 = (_style_1 != null);
        if (_tripleNotEquals_1) {
          _builder.append("     ");
          Object _generate = this.generate(l.getStyle());
          _builder.append(_generate);
          _builder.newLineIfNotEmpty();
        }
      }
    }
    {
      if (((l.getLabel() != null) && (!Objects.equal(l.getLabel(), "")))) {
        _builder.append("     android:text=\"@string/");
        String _checkName = this.checkName(l.getLabel());
        _builder.append(_checkName);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, l.getLabel());
        _builder.append(_updateStringName, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.newLine();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll_1 = l.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll_1, "     ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    {
      StyleAssignment _style_2 = l.getStyle();
      boolean _tripleNotEquals_2 = (_style_2 != null);
      if (_tripleNotEquals_2) {
        _builder.append("     ");
        Object _generate_1 = this.generate(l.getStyle());
        _builder.append(_generate_1);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("     ");
    _builder.append("android:layout_span=\"4\"");
    _builder.newLine();
    _builder.append("/>");
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (Image)
   */
  protected Object _generate(final Image i) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<ImageView");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = i.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "      ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    _builder.append("android:src=\"@drawable/");
    String _src = i.getSrc();
    _builder.append(_src, "      ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    {
      if (((i.getHeight() != 0) && (i.getWidth() != 0))) {
        _builder.append("     android:layout_height=\"");
        int _height = i.getHeight();
        _builder.append(_height);
        _builder.append("dp\"");
        _builder.newLineIfNotEmpty();
        _builder.append("     ");
        _builder.append("android:layout_width=\"");
        int _width = i.getWidth();
        _builder.append(_width, "     ");
        _builder.append("dp\"");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  /**
   * UI components Kotlin (CheckBox)
   */
  protected Object _generate(final CheckBox c) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = c.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "     ");
    _builder.append("CheckBoxLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = c.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("     android:hint=\"");
        String _hint_1 = c.getHint();
        _builder.append(_hint_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = c.getStyle();
      boolean _tripleEquals = (_style == null);
      if (_tripleEquals) {
        _builder.append("    android:textStyle=\"bold\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t ");
        _builder.append("android:background=\"#EEFFBB\"");
        _builder.newLine();
      } else {
        StyleAssignment _style_1 = c.getStyle();
        boolean _tripleNotEquals_1 = (_style_1 != null);
        if (_tripleNotEquals_1) {
          _builder.append("     ");
          Object _generate = this.generate(c.getStyle());
          _builder.append(_generate);
          _builder.newLineIfNotEmpty();
        }
      }
    }
    {
      if (((c.getLabel() != null) && (!Objects.equal(c.getLabel(), "")))) {
        _builder.append("     android:text=\"@string/");
        String _checkName = this.checkName(c.getLabel());
        _builder.append(_checkName);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, c.getLabel());
        _builder.append(_updateStringName, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.append("<CheckBox");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll_1 = c.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll_1, "     ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    {
      if (((c.getLabel() != null) && (!Objects.equal(c.getLabel(), "")))) {
        _builder.append("     android:text=\"@string/");
        String _checkName_1 = this.checkName(c.getLabel());
        _builder.append(_checkName_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName_1 = this.updateStringName(this.nameID, c.getLabel());
        _builder.append(_updateStringName_1, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      String _checked = c.getChecked();
      boolean _equals = Objects.equal(_checked, Boolean.valueOf(true));
      if (_equals) {
        _builder.append("     android:checked=\"true\"");
        _builder.newLineIfNotEmpty();
      } else {
        String _checked_1 = c.getChecked();
        boolean _equals_1 = Objects.equal(_checked_1, Boolean.valueOf(false));
        if (_equals_1) {
          _builder.append("     android:checked=\"false\"");
          _builder.newLineIfNotEmpty();
        }
      }
    }
    _builder.append("/>");
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (Bar)
   */
  protected Object _generate(final Bar b) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = b.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "     ");
    _builder.append("BarLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = b.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("     android:hint=\"");
        String _hint_1 = b.getHint();
        _builder.append(_hint_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = b.getStyle();
      boolean _tripleNotEquals_1 = (_style != null);
      if (_tripleNotEquals_1) {
        _builder.append("     ");
        Object _generate = this.generate(b.getStyle());
        _builder.append(_generate);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if (((b.getLabel() != null) && (!Objects.equal(b.getLabel(), "")))) {
        _builder.append("     android:text=\"@string/");
        String _checkName = this.checkName(b.getLabel());
        _builder.append(_checkName);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, b.getLabel());
        _builder.append(_updateStringName, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.append("\t\t\t\t       ");
    _builder.newLine();
    _builder.newLine();
    {
      String _type = b.getType();
      boolean _equals = Objects.equal(_type, "loadingBar");
      if (_equals) {
        _builder.append("<ProgressBar");
        _builder.newLine();
        _builder.append("     ");
        _builder.append("android:id=\"@+id/");
        String _replaceAll_1 = b.getName().replaceAll(" ", "_");
        _builder.append(_replaceAll_1, "     ");
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("     ");
        _builder.append("style=\"?android:attr/progressBarStyle\" />");
        _builder.newLine();
      } else {
        String _type_1 = b.getType();
        boolean _equals_1 = Objects.equal(_type_1, "horizontalBar");
        if (_equals_1) {
          _builder.append("<ProgressBar");
          _builder.newLine();
          _builder.append("\t ");
          _builder.append("android:id=\"@+id/");
          String _replaceAll_2 = b.getName().replaceAll(" ", "_");
          _builder.append(_replaceAll_2, "\t ");
          _builder.append("\"");
          _builder.newLineIfNotEmpty();
          _builder.append("\t ");
          _builder.append("style=\"?android:attr/progressBarStyleHorizontal\" />");
          _builder.newLine();
        } else {
          String _type_2 = b.getType();
          boolean _equals_2 = Objects.equal(_type_2, "seekBar");
          if (_equals_2) {
            _builder.append("<SeekBar");
            _builder.newLine();
            _builder.append("     ");
            _builder.append("android:id=\"@+id/");
            String _replaceAll_3 = b.getName().replaceAll(" ", "_");
            _builder.append(_replaceAll_3, "     ");
            _builder.append("\" />");
            _builder.newLineIfNotEmpty();
          } else {
            String _type_3 = b.getType();
            boolean _equals_3 = Objects.equal(_type_3, "seekBarDiscrete");
            if (_equals_3) {
              _builder.append("<SeekBar");
              _builder.newLine();
              _builder.append("     ");
              _builder.append("android:id=\"@+id/");
              String _replaceAll_4 = b.getName().replaceAll(" ", "_");
              _builder.append(_replaceAll_4, "     ");
              _builder.append("\"");
              _builder.newLineIfNotEmpty();
              _builder.append("     ");
              _builder.append("style=\"@style/Widget.AppCompat.SeekBar.Discrete\"");
              _builder.newLine();
              _builder.append("     ");
              _builder.append("android:max=\"10\"");
              _builder.newLine();
              _builder.append("     ");
              _builder.append("android:progress=\"3\" />");
              _builder.newLine();
            } else {
              String _type_4 = b.getType();
              boolean _equals_4 = Objects.equal(_type_4, "ratingBar");
              if (_equals_4) {
                _builder.append("<RatingBar");
                _builder.newLine();
                _builder.append("     ");
                _builder.append("android:id=\"@+id/");
                String _replaceAll_5 = b.getName().replaceAll(" ", "_");
                _builder.append(_replaceAll_5, "     ");
                _builder.append("\" />");
                _builder.newLineIfNotEmpty();
              }
            }
          }
        }
      }
    }
    _builder.newLine();
    return _builder;
  }

  /**
   * UI components Kotlin (Switch)
   */
  protected Object _generate(final Switch s) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<TextView");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll = s.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll, "     ");
    _builder.append("SwitchLabel\"");
    _builder.newLineIfNotEmpty();
    {
      String _hint = s.getHint();
      boolean _tripleNotEquals = (_hint != null);
      if (_tripleNotEquals) {
        _builder.append("     android:hint=\"");
        String _hint_1 = s.getHint();
        _builder.append(_hint_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      StyleAssignment _style = s.getStyle();
      boolean _tripleNotEquals_1 = (_style != null);
      if (_tripleNotEquals_1) {
        _builder.append("     ");
        Object _generate = this.generate(s.getStyle());
        _builder.append(_generate);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if (((s.getLabel() != null) && (!Objects.equal(s.getLabel(), "")))) {
        _builder.append("     android:text=\"@string/");
        String _checkName = this.checkName(s.getLabel());
        _builder.append(_checkName);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName = this.updateStringName(this.nameID, s.getLabel());
        _builder.append(_updateStringName, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("/>");
    _builder.newLine();
    _builder.append("\t\t\t\t\t       ");
    _builder.newLine();
    _builder.append("<Switch");
    _builder.newLine();
    _builder.append("     ");
    _builder.append("android:id=\"@+id/");
    String _replaceAll_1 = s.getName().replaceAll(" ", "_");
    _builder.append(_replaceAll_1, "     ");
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    {
      if (((s.getLabel() != null) && (!Objects.equal(s.getLabel(), "")))) {
        _builder.append("     android:text=\"@string/");
        String _checkName_1 = this.checkName(s.getLabel());
        _builder.append(_checkName_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t     ");
        String _updateStringName_1 = this.updateStringName(this.nameID, s.getLabel());
        _builder.append(_updateStringName_1, "\t\t     ");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      String _checked = s.getChecked();
      boolean _equals = Objects.equal(_checked, Boolean.valueOf(true));
      if (_equals) {
        _builder.append("     android:checked=\"true\"");
        _builder.newLineIfNotEmpty();
      } else {
        String _checked_1 = s.getChecked();
        boolean _equals_1 = Objects.equal(_checked_1, Boolean.valueOf(false));
        if (_equals_1) {
          _builder.append("     android:checked=\"false\"");
          _builder.newLineIfNotEmpty();
        }
      }
    }
    _builder.append("/>");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  /**
   * UI components Kotlin (Scroll)
   */
  protected Object _generate(final Scroll s) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<ScrollView");
    _builder.newLine();
    _builder.append("       ");
    _builder.append("android:layout_width=\"match_parent\"");
    _builder.newLine();
    _builder.append("\t   ");
    _builder.append("android:layout_height=\"match_parent\"");
    _builder.newLine();
    _builder.append("\t   ");
    _builder.append("android:id=\"@+id/bio_scroll\">");
    _builder.newLine();
    {
      EList<ViewGUIElement> _views = s.getViews();
      for(final ViewGUIElement v : _views) {
        _builder.append("     ");
        Object _generate = this.generate(v);
        _builder.append(_generate);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("</ScrollView>");
    _builder.newLine();
    return _builder;
  }

  protected Object _generate(final StyleAssignment sa) {
    StringConcatenation _builder = new StringConcatenation();
    {
      StyleBody _definition = sa.getDefinition();
      boolean _tripleNotEquals = (_definition != null);
      if (_tripleNotEquals) {
        Object _generate = this.generate(sa.getDefinition());
        _builder.append(_generate);
        _builder.newLineIfNotEmpty();
      } else {
        Object _generate_1 = this.generate(sa.getReference());
        _builder.append(_generate_1);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  /**
   * UI Style Kotlin
   */
  protected Object _generate(final Style s) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generate = this.generate(s.getBody());
    _builder.append(_generate);
    return _builder;
  }

  protected Object _generate(final StyleBody sb) {
    StringConcatenation _builder = new StringConcatenation();
    {
      int _fontSize = sb.getFontSize();
      boolean _notEquals = (_fontSize != 0);
      if (_notEquals) {
        _builder.append("\t android:textSize=\"");
        int _fontSize_1 = sb.getFontSize();
        _builder.append(_fontSize_1);
        _builder.append("sp\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Color _textColor = sb.getTextColor();
      boolean _tripleNotEquals = (_textColor != null);
      if (_tripleNotEquals) {
        _builder.append("\t   android:textColor=\"");
        Object _generate = this.generate(sb.getTextColor());
        _builder.append(_generate);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Color _backgroundColor = sb.getBackgroundColor();
      boolean _tripleNotEquals_1 = (_backgroundColor != null);
      if (_tripleNotEquals_1) {
        _builder.append("\t android:background=\"");
        Object _generate_1 = this.generate(sb.getBackgroundColor());
        _builder.append(_generate_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((Objects.equal(sb.getBold(), Boolean.valueOf(true)) && Objects.equal(sb.getItalic(), Boolean.valueOf(true)))) {
        _builder.append("\t android:textStyle=\"bold|italic\"");
        _builder.newLineIfNotEmpty();
      } else {
        if ((Objects.equal(sb.getBold(), Boolean.valueOf(true)) && Objects.equal(sb.getItalic(), Boolean.valueOf(false)))) {
          _builder.append("\t android:textStyle=\"bold\"");
          _builder.newLineIfNotEmpty();
        } else {
          if ((Objects.equal(sb.getBold(), Boolean.valueOf(false)) && Objects.equal(sb.getItalic(), Boolean.valueOf(true)))) {
            _builder.append("\t android:textStyle=\"italic\"");
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    return _builder;
  }

  protected Object _generate(final HexColorDef c) {
    StringConcatenation _builder = new StringConcatenation();
    String _color = c.getColor();
    _builder.append(_color);
    return _builder;
  }

  protected Object _generate(final NamedColorDef s) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("@android:color/");
    NamedColor _color = s.getColor();
    _builder.append(_color);
    return _builder;
  }

  public void GenerateResourceStringValue(final Resource resource, final IFileSystemAccess2 fsa, final String appName) {
    String _printStringName = this.printStringName();
    String _plus = (((("<resources> \n" + "<string name=\"app_name\">") + appName) + "</string> \n") + _printStringName);
    String _plus_1 = (_plus + "</resources> \n");
    fsa.generateFile((appName + "/Kotlin/values/strings.xml"), _plus_1);
  }

  public String checkName(final String name) {
    this.nameID = "";
    boolean _contains = name.contains(" ");
    if (_contains) {
      this.nameID = name.substring(0, name.indexOf(" "));
    } else {
      boolean _find = Pattern.compile("[:!@#\\$%&*()_+=|<>?{}~-]").matcher(name).find();
      if (_find) {
        this.nameID = Pattern.compile("[:!@#\\$%&*()_+=|<>?{}~-]").matcher(name).replaceFirst("");
      } else {
        this.nameID = name;
      }
    }
    return this.nameID;
  }

  public String printStringName() {
    String value = "";
    for (final String s : this.stringNameList) {
      String _substring = s.substring(0, s.indexOf("&"));
      String _plus = ((value + "<string name=\"") + _substring);
      String _plus_1 = (_plus + "\">");
      int _indexOf = s.indexOf("&");
      int _plus_2 = (_indexOf + 1);
      String _substring_1 = s.substring(_plus_2, s.length());
      String _plus_3 = (_plus_1 + _substring_1);
      String _plus_4 = (_plus_3 + "</string>");
      String _plus_5 = (_plus_4 + "\n");
      value = _plus_5;
    }
    return value;
  }

  public String updateStringName(final String id, final String name) {
    String ids = "";
    if ((((!this.stringNameList.contains(((id + "&") + name))) && (!Objects.equal(this.stringNameList, ""))) && (!ids.contains(id)))) {
      this.stringNameList.add(((id + "&") + name));
      ids = (ids + id);
    }
    return "";
  }

  public Object generateMenuScreenKotlin(final Menu m) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<menu xmlns:app=\"http://schemas.android.com/apk/res-auto\" ");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("xmlns:android=\"http://schemas.android.com/apk/res/android\">");
    _builder.newLine();
    _builder.append("      ");
    _builder.newLine();
    {
      EList<ItemMenu> _items = m.getItems();
      for(final ItemMenu i : _items) {
        _builder.append("\t  ");
        Object _generate = this.generate(i);
        _builder.append(_generate, "\t  ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("\t  ");
    _builder.newLine();
    _builder.append("</menu>");
    _builder.newLine();
    return _builder;
  }

  protected Object _generate(final Menu m) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<menu xmlns:app=\"http://schemas.android.com/apk/res-auto\" ");
    _builder.newLine();
    _builder.append("\t  ");
    _builder.append("xmlns:android=\"http://schemas.android.com/apk/res/android\">");
    _builder.newLine();
    _builder.append("\t          ");
    _builder.newLine();
    {
      EList<ItemMenu> _items = m.getItems();
      for(final ItemMenu i : _items) {
        Object _generate = this.generate(i);
        _builder.append(_generate);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("\t    \t  ");
    _builder.newLine();
    _builder.append("</menu>");
    return _builder;
  }

  protected Object _generate(final ItemMenu i) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("<item android:id=\"@+id/");
    String _replaceAll = i.getText().replaceAll(" ", "_");
    _builder.append(_replaceAll);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    {
      if (((i.getText() != null) && (!Objects.equal(i.getText(), "")))) {
        _builder.append("      android:title=\"@string/");
        String _checkName = this.checkName(i.getText());
        _builder.append(_checkName);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        String _updateStringName = this.updateStringName(this.nameID, i.getText());
        _builder.append(_updateStringName);
      }
    }
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    {
      Status _show = i.getShow();
      boolean _tripleNotEquals = (_show != null);
      if (_tripleNotEquals) {
        _builder.append("app:showAsAction=\"");
        Status _show_1 = i.getShow();
        _builder.append(_show_1, "      ");
        _builder.append("\"");
      }
    }
    _builder.newLineIfNotEmpty();
    {
      int _length = ((Object[])Conversions.unwrapArray(i.getSubMenu(), Object.class)).length;
      boolean _notEquals = (_length != 0);
      if (_notEquals) {
        _builder.append(">");
        _builder.newLineIfNotEmpty();
        _builder.append("                            ");
        _builder.newLine();
        _builder.append("\t  ");
        _builder.append("<menu xmlns:app=\"http://schemas.android.com/apk/res-auto\" ");
        _builder.newLine();
        _builder.append("\t  \t\t");
        _builder.append("xmlns:android=\"http://schemas.android.com/apk/res/android\">");
        _builder.newLine();
        {
          EList<ItemMenu> _subMenu = i.getSubMenu();
          for(final ItemMenu s : _subMenu) {
            _builder.append("\t  ");
            Object _generate = this.generate(s);
            _builder.append(_generate, "\t  ");
            _builder.newLineIfNotEmpty();
          }
        }
        _builder.append("\t  ");
        _builder.append("</menu>");
        _builder.newLine();
        _builder.append("\t  ");
        _builder.append("</item>");
        _builder.newLine();
      } else {
        _builder.append("/>");
        _builder.newLineIfNotEmpty();
        _builder.append("                             ");
        _builder.newLine();
      }
    }
    return _builder;
  }

  public Object generate(final EObject m) {
    if (m instanceof Menu) {
      return _generate((Menu)m);
    } else if (m instanceof Bar) {
      return _generate((Bar)m);
    } else if (m instanceof Button) {
      return _generate((Button)m);
    } else if (m instanceof CheckBox) {
      return _generate((CheckBox)m);
    } else if (m instanceof HexColorDef) {
      return _generate((HexColorDef)m);
    } else if (m instanceof Image) {
      return _generate((Image)m);
    } else if (m instanceof NamedColorDef) {
      return _generate((NamedColorDef)m);
    } else if (m instanceof RadioGroup) {
      return _generate((RadioGroup)m);
    } else if (m instanceof Scroll) {
      return _generate((Scroll)m);
    } else if (m instanceof Spinner) {
      return _generate((Spinner)m);
    } else if (m instanceof Switch) {
      return _generate((Switch)m);
    } else if (m instanceof TextInput) {
      return _generate((TextInput)m);
    } else if (m instanceof TextView) {
      return _generate((TextView)m);
    } else if (m instanceof ItemMenu) {
      return _generate((ItemMenu)m);
    } else if (m instanceof RadioButton) {
      return _generate((RadioButton)m);
    } else if (m instanceof Style) {
      return _generate((Style)m);
    } else if (m instanceof StyleAssignment) {
      return _generate((StyleAssignment)m);
    } else if (m instanceof StyleBody) {
      return _generate((StyleBody)m);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(m).toString());
    }
  }
}
