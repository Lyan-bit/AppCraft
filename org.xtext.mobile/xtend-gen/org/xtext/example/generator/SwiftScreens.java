package org.xtext.example.generator;

import com.google.common.base.Objects;
import com.google.inject.Inject;
import java.util.List;
import org.eclipse.emf.common.util.EList;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.xbase.lib.Conversions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IntegerRange;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.xtext.example.mobile.Classifier;
import org.xtext.example.mobile.DataType;
import org.xtext.example.mobile.Enumeration;
import org.xtext.example.mobile.ExtendedBy;
import org.xtext.example.mobile.MachineLearning;
import org.xtext.example.mobile.Parameter;
import org.xtext.example.mobile.ParameterDeclaration;
import org.xtext.example.mobile.Precondition;
import org.xtext.example.mobile.Stereotype;
import org.xtext.example.mobile.Type;
import org.xtext.example.mobile.Usecase;
import org.xtext.example.mobile.UsecaseBodyElement;

@SuppressWarnings("all")
public class SwiftScreens {
  @Inject
  @Extension
  private IQualifiedNameProvider _iQualifiedNameProvider;

  @Inject
  @Extension
  private SwiftClassifierElements _swiftClassifierElements;

  @Inject
  @Extension
  private MobileExpressionsInterpreterSwift _mobileExpressionsInterpreterSwift;

  @Inject
  @Extension
  private ExpressionNumDataSwift _expressionNumDataSwift;

  @Inject
  @Extension
  private SwiftClassifier _swiftClassifier;

  private boolean enter = false;

  /**
   * Main Screen Class
   */
  public CharSequence generateMainClassSwift(final String appName, final List<String> classNameCloud) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("              ");
    _builder.newLine();
    _builder.append("              ");
    _builder.newLine();
    _builder.append("import SwiftUI");
    _builder.newLine();
    {
      int _length = ((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length;
      boolean _greaterThan = (_length > 0);
      if (_greaterThan) {
        _builder.append("import Firebase");
        _builder.newLineIfNotEmpty();
        _builder.newLine();
        _builder.append("@main ");
        _builder.newLine();
        _builder.append("struct ");
        _builder.append(appName);
        _builder.append("Main : App {");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t");
        _builder.newLine();
        _builder.append("\t");
        _builder.append("init() {");
        _builder.newLine();
        _builder.append("\t    ");
        _builder.append("FirebaseApp.configure()");
        _builder.newLine();
        _builder.append("\t       ");
        _builder.append("}");
        _builder.newLine();
      } else {
        _builder.newLine();
        _builder.append("@main ");
        _builder.newLine();
        _builder.append("struct ");
        _builder.append(appName);
        _builder.append("Main : App {");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.newLine();
    _builder.append("\t");
    _builder.append("var body: some Scene {");
    _builder.newLine();
    _builder.append("\t        ");
    _builder.append("WindowGroup {");
    _builder.newLine();
    _builder.append("\t            ");
    _builder.append("ContentView(model: ModelFacade.getInstance())");
    _builder.newLine();
    _builder.append("\t        ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("\t    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("\t");
    _builder.append("} ");
    _builder.newLine();
    return _builder;
  }

  /**
   * ContentView Class
   */
  public String generateContentViewClassSwift(final List<String> fragmentList, final String usecaseName) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("              ");
    _builder.newLine();
    _builder.append("              ");
    _builder.newLine();
    _builder.append("              ");
    _builder.newLine();
    _builder.append("import SwiftUI");
    _builder.newLine();
    _builder.newLine();
    _builder.append("struct ContentView : View {");
    _builder.newLine();
    _builder.append("\t");
    _builder.newLine();
    _builder.append("\t");
    _builder.append("@ObservedObject var model : ModelFacade");
    _builder.newLine();
    _builder.append("\t                                       ");
    _builder.newLine();
    _builder.append("\t");
    _builder.append("var body: some View {");
    _builder.newLine();
    {
      int _length = ((Object[])Conversions.unwrapArray(fragmentList, Object.class)).length;
      boolean _greaterThan = (_length > 1);
      if (_greaterThan) {
        _builder.append("\t\t");
        _builder.append("TabView {");
        _builder.newLine();
        String _tabsName = this.getTabsName(fragmentList);
        _builder.append(_tabsName);
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t\t");
        _builder.append("}.font(.headline)");
        _builder.newLine();
        _builder.append("\t\t");
        _builder.append("}");
        _builder.newLine();
      } else {
        _builder.append("\t\t");
        _builder.append(usecaseName);
        _builder.append("Screen (model: model)");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t");
        _builder.append("}");
        _builder.newLine();
      }
    }
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("struct ContentView_Previews: PreviewProvider {");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("static var previews: some View {");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("ContentView(model: ModelFacade.getInstance())");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    return _builder.toString();
  }

  public String getTabsName(final List<String> fragmentList) {
    String tabsName = "            ";
    String name = "";
    int i = 0;
    for (i = 0; (i < ((Object[])Conversions.unwrapArray(fragmentList, Object.class)).length); i++) {
      {
        name = fragmentList.get(i);
        String _xifexpression = null;
        boolean _contains = name.contains("CreateProfile");
        if (_contains) {
          _xifexpression = name.replace("CreateProfile", "+");
        } else {
          String _xifexpression_1 = null;
          boolean _contains_1 = name.contains("Create");
          if (_contains_1) {
            _xifexpression_1 = name.replace("Create", "+");
          } else {
            String _xifexpression_2 = null;
            boolean _contains_2 = name.contains("Delete");
            if (_contains_2) {
              _xifexpression_2 = name.replace("Delete", "-");
            } else {
              String _xifexpression_3 = null;
              boolean _contains_3 = name.contains("List");
              if (_contains_3) {
                String _replace = name.replace("List", "");
                _xifexpression_3 = (_replace + "s");
              } else {
                String _xifexpression_4 = null;
                boolean _contains_4 = name.contains("Screen");
                if (_contains_4) {
                  _xifexpression_4 = name.replace("Screen", "");
                } else {
                  _xifexpression_4 = name;
                }
                _xifexpression_3 = _xifexpression_4;
              }
              _xifexpression_2 = _xifexpression_3;
            }
            _xifexpression_1 = _xifexpression_2;
          }
          _xifexpression = _xifexpression_1;
        }
        String _plus = (((((tabsName + name) + "Screen (model: model).tabItem { \n                        Image(systemName: \"") + Integer.valueOf((i + 1))) + ".square.fill\")\n\t                    Text(\"") + _xifexpression);
        String _plus_1 = (_plus + "\")");
        String _plus_2 = (_plus_1 + "} \n            ");
        tabsName = _plus_2;
      }
    }
    return tabsName;
  }

  public String generateUseCaseScreenSwift(final Usecase u, final String screenName, final List<Usecase> usecase, final List<String> idList, final String task, final String classPreference, final List<String> sensorList, final List<String> enumerationList) {
    String _xblockexpression = null;
    {
      boolean extendedBy = false;
      String uscaseName = StringExtensions.toFirstUpper(u.getName());
      String usecaseTask = this._swiftClassifierElements.getTask(u);
      String searchBy = this._swiftClassifierElements.getSearchName(u);
      this.enter = false;
      String entityName = "";
      String id = "";
      entityName = this._swiftClassifierElements.getEntity(u);
      id = this._swiftClassifierElements.getID(entityName, idList);
      String entityName2 = "";
      if ((usecaseTask.toLowerCase().contains("remove") || usecaseTask.toLowerCase().contains("add"))) {
        EList<UsecaseBodyElement> _usecaseBodyElement = u.getUsecaseBodyElement();
        for (final UsecaseBodyElement element : _usecaseBodyElement) {
          if ((element instanceof Stereotype)) {
            String _str = ((Stereotype)element).getStr();
            boolean _equals = Objects.equal(_str, "feature");
            if (_equals) {
              entityName = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef1()).getLastSegment();
              entityName2 = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef2()).getLastSegment();
            }
          }
        }
      }
      String _xifexpression = null;
      if ((usecaseTask.contains("create") || Objects.equal(task, "create"))) {
        StringConcatenation _builder = new StringConcatenation();
        _builder.newLine();
        _builder.append("import SwiftUI");
        _builder.newLine();
        _builder.newLine();
        _builder.append("struct ");
        _builder.append(screenName);
        _builder.append("Screen: View {");
        _builder.newLineIfNotEmpty();
        _builder.append(" ");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("@State var bean : ");
        Object _get = this._mobileExpressionsInterpreterSwift.get(u.getType());
        _builder.append(_get, "  ");
        _builder.append("VO = ");
        Object _get_1 = this._mobileExpressionsInterpreterSwift.get(u.getType());
        _builder.append(_get_1, "  ");
        _builder.append("VO()");
        _builder.newLineIfNotEmpty();
        _builder.append("  ");
        _builder.append("@ObservedObject var model : ModelFacade");
        _builder.newLine();
        _builder.newLine();
        {
          EList<ParameterDeclaration> _params = u.getParams();
          for(final ParameterDeclaration element_1 : _params) {
            {
              String _string = this._mobileExpressionsInterpreterSwift.get(element_1.getType()).toString();
              boolean _equals_1 = Objects.equal(_string, "Bitmap");
              if (_equals_1) {
                _builder.append("  @State var showSheet = false");
                _builder.newLineIfNotEmpty();
                _builder.append("  ");
                _builder.append("@State var image = UIImage()");
                _builder.newLine();
                _builder.append("  ");
                _builder.append("@State var sourceType:");
                _builder.newLine();
                _builder.append("  ");
                _builder.append("UIImagePickerController.SourceType = .photoLibrary");
                _builder.newLine();
                _builder.append("  ");
                _builder.newLine();
              }
            }
          }
        }
        _builder.append("  ");
        _builder.append("var body: some View {");
        _builder.newLine();
        _builder.append("  \t");
        _builder.append("NavigationView {");
        _builder.newLine();
        _builder.append("  \t\t");
        _builder.append("ScrollView {");
        _builder.newLine();
        _builder.append("  \t");
        _builder.append("VStack(spacing: 20) {");
        _builder.newLine();
        _builder.newLine();
        {
          int _length = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
          boolean _greaterThan = (_length > 8);
          if (_greaterThan) {
            _builder.append("  VStack(spacing: 20) {");
            _builder.newLineIfNotEmpty();
            {
              int _length_1 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
              int _divide = (_length_1 / 2);
              IntegerRange _upTo = new IntegerRange(0, _divide);
              for(final Integer i : _upTo) {
                {
                  String _string_1 = this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString();
                  boolean _equals_2 = Objects.equal(_string_1, "Bitmap");
                  if (_equals_2) {
                    _builder.append("\t\t\tImage(uiImage: self.image)");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t");
                    _builder.append(".resizable()");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append(".scaledToFit()");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append(".frame(width: 150, height: 150, alignment: .center)");
                    _builder.newLine();
                    _builder.append("\t\t                ");
                    _builder.newLine();
                    _builder.append("\t");
                    _builder.append("HStack (spacing: 20) {");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("Button(\"Pick Photo\") {");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("showSheet = true");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("sourceType = .photoLibrary");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("\t\t                                    ");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("Button(\"Take Photo\"){");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("showSheet = true");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("sourceType = .camera");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("    ");
                    _builder.append("}.buttonStyle(.bordered)");
                    _builder.newLine();
                  } else {
                    if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString(), "Int"))) {
                      _builder.append("\t\tHStack (spacing: 20) {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("Text(\"");
                      String _firstUpper = StringExtensions.toFirstUpper(u.getParams().get((i).intValue()).getName());
                      _builder.append(_firstUpper, "\t\t");
                      _builder.append(":\").bold()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("TextField(\"");
                      String _firstUpper_1 = StringExtensions.toFirstUpper(u.getParams().get((i).intValue()).getName());
                      _builder.append(_firstUpper_1, "\t\t");
                      _builder.append("\", value: $bean.");
                      String _name = u.getParams().get((i).intValue()).getName();
                      _builder.append(_name, "\t\t");
                      _builder.append(", format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t");
                      _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                      _builder.newLine();
                      _builder.newLine();
                    } else {
                      String _valueofDataType = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString());
                      boolean _equals_3 = Objects.equal(_valueofDataType, "nil");
                      if (_equals_3) {
                        _builder.append("\t\tHStack (spacing: 20) {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t\t ");
                        _builder.append("Text(\"");
                        String _firstUpper_2 = StringExtensions.toFirstUpper(u.getParams().get((i).intValue()).getName());
                        _builder.append(_firstUpper_2, "\t\t\t\t ");
                        _builder.append(":\").bold()");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t\t ");
                        _builder.append("TextField(\"");
                        {
                          boolean _isEmpty = enumerationList.isEmpty();
                          boolean _not = (!_isEmpty);
                          if (_not) {
                            {
                              int _length_2 = ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length;
                              int _minus = (_length_2 - 1);
                              IntegerRange _upTo_1 = new IntegerRange(0, _minus);
                              for(final Integer item : _upTo_1) {
                                {
                                  boolean _contains = enumerationList.get((item).intValue()).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString());
                                  if (_contains) {
                                    String _get_2 = enumerationList.get((item).intValue());
                                    int _indexOf = enumerationList.get((item).intValue()).indexOf(".");
                                    int _plus = (_indexOf + 1);
                                    String _substring = _get_2.substring(_plus);
                                    _builder.append(_substring, "\t\t\t\t ");
                                    {
                                      if (((((item).intValue() + 1) < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length) && enumerationList.get(((item).intValue() + 1)).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i).intValue()).getType()).toString()))) {
                                        _builder.append("/");
                                      }
                                    }
                                  }
                                }
                              }
                            }
                            String _firstUpper_3 = StringExtensions.toFirstUpper(u.getParams().get((i).intValue()).getName());
                            _builder.append(_firstUpper_3, "\t\t\t\t ");
                          }
                        }
                        _builder.append("\", text: $bean.");
                        String _name_1 = u.getParams().get((i).intValue()).getName();
                        _builder.append(_name_1, "\t\t\t\t ");
                        _builder.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t");
                        _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                        _builder.newLine();
                        _builder.append("\t\t");
                        _builder.newLine();
                      } else {
                        _builder.append("\t\tHStack (spacing: 20) {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t ");
                        _builder.append("Text(\"");
                        String _firstUpper_4 = StringExtensions.toFirstUpper(u.getParams().get((i).intValue()).getName());
                        _builder.append(_firstUpper_4, "\t\t ");
                        _builder.append(":\").bold()");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t ");
                        _builder.append("TextField(\"");
                        String _firstUpper_5 = StringExtensions.toFirstUpper(u.getParams().get((i).intValue()).getName());
                        _builder.append(_firstUpper_5, "\t\t ");
                        _builder.append("\", text: $bean.");
                        String _name_2 = u.getParams().get((i).intValue()).getName();
                        _builder.append(_name_2, "\t\t ");
                        _builder.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t");
                        _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                        _builder.newLine();
                        _builder.newLine();
                      }
                    }
                  }
                }
              }
            }
            _builder.append("\t");
            _builder.append("}");
            _builder.newLine();
            _builder.append("\t");
            _builder.append("VStack(spacing: 20) {");
            _builder.newLine();
            {
              int _length_3 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
              int _divide_1 = (_length_3 / 2);
              int _plus_1 = (_divide_1 + 1);
              int _length_4 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
              int _minus_1 = (_length_4 - 1);
              IntegerRange _upTo_2 = new IntegerRange(_plus_1, _minus_1);
              for(final Integer i_1 : _upTo_2) {
                {
                  String _string_2 = this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString();
                  boolean _equals_4 = Objects.equal(_string_2, "Bitmap");
                  if (_equals_4) {
                    _builder.append("\t\t\tImage(uiImage: self.image)");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t");
                    _builder.append(".resizable()");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append(".scaledToFit()");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append(".frame(width: 150, height: 150, alignment: .center)");
                    _builder.newLine();
                    _builder.append("\t\t                ");
                    _builder.newLine();
                    _builder.append("\t");
                    _builder.append("HStack (spacing: 20) {");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("Button(\"Pick Photo\") {");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("showSheet = true");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("sourceType = .photoLibrary");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("\t\t                                    ");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("Button(\"Take Photo\"){");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("showSheet = true");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("sourceType = .camera");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("    ");
                    _builder.append("}.buttonStyle(.bordered)");
                    _builder.newLine();
                  } else {
                    if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString(), "Int"))) {
                      _builder.append("\t\tHStack (spacing: 20) {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t ");
                      _builder.append("Text(\"");
                      String _firstUpper_6 = StringExtensions.toFirstUpper(u.getParams().get((i_1).intValue()).getName());
                      _builder.append(_firstUpper_6, "\t\t ");
                      _builder.append(":\").bold()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t ");
                      _builder.append("TextField(\"");
                      String _firstUpper_7 = StringExtensions.toFirstUpper(u.getParams().get((i_1).intValue()).getName());
                      _builder.append(_firstUpper_7, "\t\t ");
                      _builder.append("\", value: $bean.");
                      String _name_3 = u.getParams().get((i_1).intValue()).getName();
                      _builder.append(_name_3, "\t\t ");
                      _builder.append(", format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t ");
                      _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                      _builder.newLine();
                      _builder.newLine();
                    } else {
                      String _valueofDataType_1 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString());
                      boolean _equals_5 = Objects.equal(_valueofDataType_1, "nil");
                      if (_equals_5) {
                        _builder.append("\t\tHStack (spacing: 20) {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t\t ");
                        _builder.append("Text(\"");
                        String _firstUpper_8 = StringExtensions.toFirstUpper(u.getParams().get((i_1).intValue()).getName());
                        _builder.append(_firstUpper_8, "\t\t\t\t ");
                        _builder.append(":\").bold()");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t\t ");
                        _builder.append("TextField(\"");
                        {
                          boolean _isEmpty_1 = enumerationList.isEmpty();
                          boolean _not_1 = (!_isEmpty_1);
                          if (_not_1) {
                            {
                              int _length_5 = ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length;
                              int _minus_2 = (_length_5 - 1);
                              IntegerRange _upTo_3 = new IntegerRange(0, _minus_2);
                              for(final Integer item_1 : _upTo_3) {
                                {
                                  boolean _contains_1 = enumerationList.get((item_1).intValue()).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString());
                                  if (_contains_1) {
                                    String _get_3 = enumerationList.get((item_1).intValue());
                                    int _indexOf_1 = enumerationList.get((item_1).intValue()).indexOf(".");
                                    int _plus_2 = (_indexOf_1 + 1);
                                    String _substring_1 = _get_3.substring(_plus_2);
                                    _builder.append(_substring_1, "\t\t\t\t ");
                                    {
                                      if (((((item_1).intValue() + 1) < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length) && enumerationList.get(((item_1).intValue() + 1)).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_1).intValue()).getType()).toString()))) {
                                        _builder.append("/");
                                      }
                                    }
                                  }
                                }
                              }
                            }
                            String _firstUpper_9 = StringExtensions.toFirstUpper(u.getParams().get((i_1).intValue()).getName());
                            _builder.append(_firstUpper_9, "\t\t\t\t ");
                          }
                        }
                        _builder.append("\", text: $bean.");
                        String _name_4 = u.getParams().get((i_1).intValue()).getName();
                        _builder.append(_name_4, "\t\t\t\t ");
                        _builder.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t");
                        _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                        _builder.newLine();
                        _builder.append("\t\t");
                        _builder.newLine();
                      } else {
                        _builder.append("\t\tHStack (spacing: 20)  {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("Text(\"");
                        String _firstUpper_10 = StringExtensions.toFirstUpper(u.getParams().get((i_1).intValue()).getName());
                        _builder.append(_firstUpper_10, "\t\t  ");
                        _builder.append(":\").bold()");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("TextField(\"");
                        String _firstUpper_11 = StringExtensions.toFirstUpper(u.getParams().get((i_1).intValue()).getName());
                        _builder.append(_firstUpper_11, "\t\t  ");
                        _builder.append("\", text: $bean.");
                        String _name_5 = u.getParams().get((i_1).intValue()).getName();
                        _builder.append(_name_5, "\t\t  ");
                        _builder.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                        _builder.newLine();
                        _builder.newLine();
                      }
                    }
                  }
                }
              }
            }
            _builder.append("}");
            _builder.newLine();
          } else {
            {
              EList<ParameterDeclaration> _params_1 = u.getParams();
              for(final ParameterDeclaration element_2 : _params_1) {
                {
                  String _string_3 = this._mobileExpressionsInterpreterSwift.get(element_2.getType()).toString();
                  boolean _equals_6 = Objects.equal(_string_3, "Bitmap");
                  if (_equals_6) {
                    _builder.append("\t\tImage(uiImage: self.image)");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t");
                    _builder.append(".resizable()");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append(".scaledToFit()");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append(".frame(width: 150, height: 150, alignment: .center)");
                    _builder.newLine();
                    _builder.append("\t\t                ");
                    _builder.newLine();
                    _builder.append("\t");
                    _builder.append("HStack (spacing: 20) {");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("Button(\"Pick Photo\") {");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("showSheet = true");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("sourceType = .photoLibrary");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("\t\t                                    ");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("Button(\"Take Photo\"){");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("showSheet = true");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("sourceType = .camera");
                    _builder.newLine();
                    _builder.append("\t\t");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("    ");
                    _builder.append("}.buttonStyle(.bordered)");
                    _builder.newLine();
                  } else {
                    if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_2.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_2.getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_2.getType()).toString(), "Int"))) {
                      _builder.append("\t\tHStack (spacing: 20) {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("Text(\"");
                      String _firstUpper_12 = StringExtensions.toFirstUpper(element_2.getName());
                      _builder.append(_firstUpper_12, "\t\t");
                      _builder.append(":\").bold()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("TextField(\"");
                      String _firstUpper_13 = StringExtensions.toFirstUpper(element_2.getName());
                      _builder.append(_firstUpper_13, "\t\t");
                      _builder.append("\", value: $bean.");
                      String _name_6 = element_2.getName();
                      _builder.append(_name_6, "\t\t");
                      _builder.append(", format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                      _builder.newLine();
                      _builder.newLine();
                    } else {
                      _builder.append("\t\tHStack (spacing: 20) {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("Text(\"");
                      String _firstUpper_14 = StringExtensions.toFirstUpper(element_2.getName());
                      _builder.append(_firstUpper_14, "\t\t");
                      _builder.append(":\").bold()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("TextField(\"");
                      String _firstUpper_15 = StringExtensions.toFirstUpper(element_2.getName());
                      _builder.append(_firstUpper_15, "\t\t");
                      _builder.append("\", text: $bean.");
                      String _name_7 = element_2.getName();
                      _builder.append(_name_7, "\t\t");
                      _builder.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                      _builder.newLine();
                      _builder.newLine();
                    }
                  }
                }
              }
            }
          }
        }
        _builder.newLine();
        _builder.append("      ");
        _builder.append("HStack(spacing: 20) {");
        _builder.newLine();
        _builder.append("        ");
        _builder.append("Button(action: { ");
        _builder.newLine();
        {
          EList<ParameterDeclaration> _params_2 = u.getParams();
          for(final ParameterDeclaration element_3 : _params_2) {
            {
              String _string_4 = this._mobileExpressionsInterpreterSwift.get(element_3.getType()).toString();
              boolean _equals_7 = Objects.equal(_string_4, "Bitmap");
              if (_equals_7) {
                _builder.append("        \tlet img : UIImage = image");
                _builder.newLineIfNotEmpty();
                _builder.append("        ");
                _builder.append("if img.pngData() != nil {");
                _builder.newLine();
                _builder.append("        \t");
                _builder.append("let imageData:NSData = img.pngData()! as NSData");
                _builder.newLine();
                _builder.append("        \t");
                _builder.append("let strBase64 = imageData.base64EncodedString(options: .lineLength64Characters)");
                _builder.newLine();
                _builder.append("        \t");
                _builder.append("bean.");
                String _name_8 = element_3.getName();
                _builder.append(_name_8, "        \t");
                _builder.append(" = strBase64 ");
                _builder.newLineIfNotEmpty();
                _builder.append("        ");
                _builder.append("} else { bean.");
                String _name_9 = element_3.getName();
                _builder.append(_name_9, "        ");
                _builder.append(" = \"\"}");
                _builder.newLineIfNotEmpty();
              }
            }
          }
        }
        _builder.append("        \t");
        _builder.append("self.model.create");
        _builder.append(entityName, "        \t");
        _builder.append("(x: bean)");
        _builder.newLineIfNotEmpty();
        _builder.append("        ");
        _builder.append("} ) { ");
        {
          boolean _equals_8 = Objects.equal(classPreference, entityName);
          if (_equals_8) {
            _builder.append("if (bean.");
            _builder.append(id, "        ");
            _builder.append("  == \"\") { ");
            _builder.newLineIfNotEmpty();
            _builder.append("        ");
            _builder.append("\t");
            _builder.append("Text(\"Create\")");
            _builder.newLine();
            _builder.append("        ");
            _builder.append("} else { ");
            _builder.newLine();
            _builder.append("        ");
            _builder.append("\t");
            _builder.append("Text(\"Edit\")");
            _builder.newLine();
            _builder.append("        ");
            _builder.append("}");
          } else {
            _builder.append("Text(\"Create\")");
          }
        }
        _builder.append(" }");
        _builder.newLineIfNotEmpty();
        _builder.append("        ");
        _builder.append("Button(action: { self.model.cancelCreate");
        _builder.append(entityName, "        ");
        _builder.append("() } ) { Text(\"Cancel\") }");
        _builder.newLineIfNotEmpty();
        _builder.append("      ");
        _builder.append("}.buttonStyle(.bordered)");
        _builder.newLine();
        _builder.append("    ");
        _builder.append("}.padding(.top)");
        {
          EList<ParameterDeclaration> _params_3 = u.getParams();
          for(final ParameterDeclaration element_4 : _params_3) {
            {
              String _string_5 = this._mobileExpressionsInterpreterSwift.get(element_4.getType()).toString();
              boolean _equals_9 = Objects.equal(_string_5, "Bitmap");
              if (_equals_9) {
                _builder.append(".sheet(isPresented: $showSheet) {");
                _builder.newLineIfNotEmpty();
                _builder.append("    ");
                _builder.append("\t");
                _builder.append("ImagePicker(sourceType: sourceType, chosenImage: $image)");
                _builder.newLine();
                _builder.append("    ");
                _builder.append("}");
              }
            }
          }
        }
        _builder.newLineIfNotEmpty();
        {
          if (((classPreference.length() > 0) && Objects.equal(entityName, classPreference))) {
            _builder.append("    .onAppear() {");
            _builder.newLineIfNotEmpty();
            _builder.append("         ");
            _builder.append("bean = model.get");
            _builder.append(classPreference, "         ");
            _builder.append("() ?? bean");
            _builder.newLineIfNotEmpty();
            _builder.append("     ");
            _builder.append("}");
          }
        }
        _builder.newLineIfNotEmpty();
        _builder.append("     ");
        _builder.append("}.navigationTitle(\"Create ");
        _builder.append(entityName, "     ");
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("}");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("}");
        _builder.newLine();
        _builder.append("}");
        _builder.newLine();
        _builder.newLine();
        _builder.append("struct ");
        _builder.append(screenName);
        _builder.append("Screen_Previews: PreviewProvider {");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("static var previews: some View {");
        _builder.newLine();
        _builder.append("        ");
        _builder.append(screenName, "        ");
        _builder.append("Screen(model: ModelFacade.getInstance())");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("}");
        _builder.newLine();
        _builder.append("}");
        _builder.newLine();
        _builder.newLine();
        _xifexpression = _builder.toString();
      } else {
        String _xifexpression_1 = null;
        if ((usecaseTask.contains("delete") || Objects.equal(task, "delete"))) {
          StringConcatenation _builder_1 = new StringConcatenation();
          _builder_1.newLine();
          _builder_1.append("import SwiftUI");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("struct ");
          _builder_1.append(screenName);
          _builder_1.append("Screen: View {");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("@State var objectId: ");
          String _iDType = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList);
          _builder_1.append(_iDType, "    ");
          _builder_1.append(" = ");
          String _valueofDataType_2 = this._swiftClassifierElements.getValueofDataType(this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList));
          _builder_1.append(_valueofDataType_2, "    ");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("@ObservedObject var model : ModelFacade");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("var body: some View {");
          _builder_1.newLine();
          _builder_1.append("  \t");
          _builder_1.append("NavigationView {");
          _builder_1.newLine();
          _builder_1.append("  \t\t");
          _builder_1.append("ScrollView {");
          _builder_1.newLine();
          _builder_1.append("      ");
          _builder_1.append("VStack(spacing: 20) {");
          _builder_1.newLine();
          _builder_1.append("            ");
          _builder_1.append("HStack (spacing: 20) {");
          _builder_1.newLine();
          _builder_1.append("             \t");
          _builder_1.append("Text(\"");
          _builder_1.append(id, "             \t");
          _builder_1.append(":\").bold()");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("             \t");
          _builder_1.append("Divider()");
          _builder_1.newLine();
          _builder_1.append("\t\t        ");
          _builder_1.append("Picker(\"");
          _builder_1.append(entityName, "\t\t        ");
          _builder_1.append("\", selection: $objectId) { ");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("\t\t        \t");
          _builder_1.append("ForEach(model.current");
          _builder_1.append(entityName, "\t\t        \t");
          _builder_1.append("s) { Text($0.");
          _builder_1.append(id, "\t\t        \t");
          _builder_1.append(").tag($0.");
          _builder_1.append(id, "\t\t        \t");
          _builder_1.append(") }");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("\t\t        ");
          _builder_1.append("}.pickerStyle(.menu)");
          _builder_1.newLine();
          _builder_1.append("\t\t    ");
          _builder_1.append("}.frame(width: 300, height: 30).border(Color.gray)");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("        ");
          _builder_1.append("HStack(spacing: 20) {");
          _builder_1.newLine();
          _builder_1.append("            ");
          _builder_1.append("Button(action: { self.model.delete");
          _builder_1.append(entityName, "            ");
          _builder_1.append("(id: objectId) } ) { Text(\"Delete\") }");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("\t\t\t");
          _builder_1.append("Button(action: { self.model.cancelDelete");
          _builder_1.append(entityName, "\t\t\t");
          _builder_1.append("() } ) { Text(\"Cancel\") }");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("        ");
          _builder_1.append("}.buttonStyle(.bordered)");
          _builder_1.newLine();
          _builder_1.append("      ");
          _builder_1.append("}.padding(.top).onAppear(perform:");
          _builder_1.newLine();
          _builder_1.append("        ");
          _builder_1.append("{   objectId = model.current");
          _builder_1.append(entityName, "        ");
          _builder_1.append("?.");
          _builder_1.append(id, "        ");
          _builder_1.append(" ?? \"");
          _builder_1.append(id, "        ");
          _builder_1.append("\" ");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("        \t");
          _builder_1.append("model.list");
          _builder_1.append(entityName, "        \t");
          _builder_1.append("()");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("        ");
          _builder_1.append("})");
          _builder_1.newLine();
          _builder_1.append("        ");
          _builder_1.append("}.navigationTitle(\"Delete ");
          _builder_1.append(entityName, "        ");
          _builder_1.append("\")");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("       ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("} ");
          _builder_1.newLine();
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("struct ");
          _builder_1.append(screenName);
          _builder_1.append("Screen_Previews: PreviewProvider {");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("static var previews: some View {");
          _builder_1.newLine();
          _builder_1.append("        ");
          _builder_1.append(screenName, "        ");
          _builder_1.append("Screen(model: ModelFacade.getInstance())");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.newLine();
          _xifexpression_1 = _builder_1.toString();
        } else {
          String _xifexpression_2 = null;
          if ((usecaseTask.contains("list") || Objects.equal(task, "list"))) {
            StringConcatenation _builder_2 = new StringConcatenation();
            _builder_2.newLine();
            _builder_2.append("import SwiftUI");
            _builder_2.newLine();
            _builder_2.newLine();
            _builder_2.append("struct ");
            _builder_2.append(screenName);
            _builder_2.append("Screen: View {");
            _builder_2.newLineIfNotEmpty();
            _builder_2.append("    ");
            _builder_2.append("@ObservedObject var model : ModelFacade = ModelFacade.getInstance()");
            _builder_2.newLine();
            _builder_2.newLine();
            _builder_2.append("     ");
            _builder_2.append("var body: some View");
            _builder_2.newLine();
            _builder_2.append("     ");
            _builder_2.append("{ List(model.current");
            _builder_2.append(entityName, "     ");
            _builder_2.append("s){ instance in ");
            _builder_2.newLineIfNotEmpty();
            _builder_2.append("     \t");
            _builder_2.append("List");
            _builder_2.append(entityName, "     \t");
            _builder_2.append("RowScreen(instance: instance) }");
            _builder_2.newLineIfNotEmpty();
            _builder_2.append("       ");
            _builder_2.append(".onAppear(perform: { model.list");
            _builder_2.append(entityName, "       ");
            _builder_2.append("() })");
            _builder_2.newLineIfNotEmpty();
            _builder_2.append("     ");
            _builder_2.append("}");
            _builder_2.newLine();
            _builder_2.append("    ");
            _builder_2.newLine();
            _builder_2.append("}");
            _builder_2.newLine();
            _builder_2.newLine();
            _builder_2.append("struct ");
            _builder_2.append(screenName);
            _builder_2.append("Screen_Previews: PreviewProvider {");
            _builder_2.newLineIfNotEmpty();
            _builder_2.append("    ");
            _builder_2.append("static var previews: some View {");
            _builder_2.newLine();
            _builder_2.append("        ");
            _builder_2.append(screenName, "        ");
            _builder_2.append("Screen(model: ModelFacade.getInstance())");
            _builder_2.newLineIfNotEmpty();
            _builder_2.append("    ");
            _builder_2.append("}");
            _builder_2.newLine();
            _builder_2.append("}");
            _builder_2.newLine();
            _builder_2.newLine();
            _xifexpression_2 = _builder_2.toString();
          } else {
            String _xifexpression_3 = null;
            if ((usecaseTask.contains("edit") || Objects.equal(task, "edit"))) {
              StringConcatenation _builder_3 = new StringConcatenation();
              _builder_3.newLine();
              _builder_3.append("import SwiftUI");
              _builder_3.newLine();
              _builder_3.newLine();
              _builder_3.append("struct ");
              _builder_3.append(screenName);
              _builder_3.append("Screen: View {");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("    ");
              _builder_3.append("@State var objectId: ");
              String _iDType_1 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList);
              _builder_3.append(_iDType_1, "    ");
              _builder_3.append(" = ");
              String _valueofDataType_3 = this._swiftClassifierElements.getValueofDataType(this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList));
              _builder_3.append(_valueofDataType_3, "    ");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("    ");
              _builder_3.append("@ObservedObject var model : ModelFacade");
              _builder_3.newLine();
              _builder_3.append("    ");
              _builder_3.append("@State var bean : ");
              Object _get_4 = this._mobileExpressionsInterpreterSwift.get(u.getType());
              _builder_3.append(_get_4, "    ");
              _builder_3.append(" = ");
              Object _get_5 = this._mobileExpressionsInterpreterSwift.get(u.getType());
              _builder_3.append(_get_5, "    ");
              _builder_3.append("()");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("    ");
              _builder_3.newLine();
              {
                EList<ParameterDeclaration> _params_4 = u.getParams();
                for(final ParameterDeclaration element_5 : _params_4) {
                  {
                    String _string_6 = this._mobileExpressionsInterpreterSwift.get(element_5.getType()).toString();
                    boolean _equals_10 = Objects.equal(_string_6, "Bitmap");
                    if (_equals_10) {
                      _builder_3.append("    @State var showSheet = false");
                      _builder_3.newLineIfNotEmpty();
                      _builder_3.append("    ");
                      _builder_3.append("@State var image = UIImage()");
                      _builder_3.newLine();
                      _builder_3.append("    ");
                      _builder_3.append("@State var sourceType:");
                      _builder_3.newLine();
                      _builder_3.append("    ");
                      _builder_3.append("UIImagePickerController.SourceType = .photoLibrary");
                      _builder_3.newLine();
                      _builder_3.append("  ");
                      _builder_3.newLine();
                    }
                  }
                }
              }
              _builder_3.append("    ");
              _builder_3.append("var body: some View {");
              _builder_3.newLine();
              _builder_3.append("  \t");
              _builder_3.append("NavigationView {");
              _builder_3.newLine();
              _builder_3.append("  \t\t");
              _builder_3.append("ScrollView {");
              _builder_3.newLine();
              _builder_3.append("      ");
              _builder_3.append("VStack(spacing: 20) {");
              _builder_3.newLine();
              _builder_3.append("      \t");
              _builder_3.append("HStack (spacing: 20) {");
              _builder_3.newLine();
              _builder_3.append("      \t");
              _builder_3.append("Text(\"");
              _builder_3.append(id, "      \t");
              _builder_3.append(":\")");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("      \t");
              _builder_3.append("Divider()");
              _builder_3.newLine();
              _builder_3.append("        ");
              _builder_3.append("Picker(\"");
              _builder_3.append(entityName, "        ");
              _builder_3.append("\", selection: $objectId) { ");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("        \t");
              _builder_3.append("ForEach(model.current");
              _builder_3.append(entityName, "        \t");
              _builder_3.append("s) { Text($0.");
              _builder_3.append(id, "        \t");
              _builder_3.append(").tag($0.");
              _builder_3.append(id, "        \t");
              _builder_3.append(") }");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("        ");
              _builder_3.append("}.pickerStyle(.menu)");
              _builder_3.newLine();
              _builder_3.append("        ");
              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
              _builder_3.newLine();
              {
                int _length_6 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                boolean _greaterThan_1 = (_length_6 > 8);
                if (_greaterThan_1) {
                  _builder_3.append("VStack(spacing: 20) {");
                  _builder_3.newLine();
                  {
                    int _length_7 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                    int _divide_2 = (_length_7 / 2);
                    IntegerRange _upTo_4 = new IntegerRange(0, _divide_2);
                    for(final Integer i_2 : _upTo_4) {
                      {
                        String _string_7 = this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString();
                        boolean _equals_11 = Objects.equal(_string_7, "Bitmap");
                        if (_equals_11) {
                          _builder_3.append("\tImage(uiImage: self.image)");
                          _builder_3.newLineIfNotEmpty();
                          _builder_3.append("\t\t");
                          _builder_3.append(".resizable()");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.append(".scaledToFit()");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.append(".frame(width: 150, height: 150, alignment: .center)");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.newLine();
                          _builder_3.append("\t");
                          _builder_3.append("HStack (spacing: 20) {");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("Button(\"Pick Photo\") {");
                          _builder_3.newLine();
                          _builder_3.append("\t\t   ");
                          _builder_3.append("showSheet = true");
                          _builder_3.newLine();
                          _builder_3.append("\t\t   ");
                          _builder_3.append("sourceType = .photoLibrary");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("}");
                          _builder_3.newLine();
                          _builder_3.append("\t\t                                    ");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("Button(\"Take Photo\"){");
                          _builder_3.newLine();
                          _builder_3.append("\t\t    ");
                          _builder_3.append("showSheet = true");
                          _builder_3.newLine();
                          _builder_3.append("\t\t    ");
                          _builder_3.append("sourceType = .camera");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("}");
                          _builder_3.newLine();
                          _builder_3.append("    ");
                          _builder_3.append("}.buttonStyle(.bordered)");
                          _builder_3.newLine();
                          _builder_3.append("\t\t\t\t\t\t                ");
                          _builder_3.newLine();
                        } else {
                          if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString(), "Int"))) {
                            _builder_3.append("\t\tHStack (spacing: 20) {");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t ");
                            _builder_3.append("Text(\"");
                            String _firstUpper_16 = StringExtensions.toFirstUpper(u.getParams().get((i_2).intValue()).getName());
                            _builder_3.append(_firstUpper_16, "\t\t ");
                            _builder_3.append(":\").bold()");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t ");
                            _builder_3.append("TextField(\"");
                            String _firstUpper_17 = StringExtensions.toFirstUpper(u.getParams().get((i_2).intValue()).getName());
                            _builder_3.append(_firstUpper_17, "\t\t ");
                            _builder_3.append("\", value: $bean.");
                            String _name_10 = u.getParams().get((i_2).intValue()).getName();
                            _builder_3.append(_name_10, "\t\t ");
                            _builder_3.append(", format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t");
                            _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                            _builder_3.newLine();
                            _builder_3.newLine();
                          } else {
                            String _valueofDataType_4 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString());
                            boolean _equals_12 = Objects.equal(_valueofDataType_4, "nil");
                            if (_equals_12) {
                              _builder_3.append("\t\tHStack (spacing: 20) {");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t\t ");
                              _builder_3.append("Text(\"");
                              String _firstUpper_18 = StringExtensions.toFirstUpper(u.getParams().get((i_2).intValue()).getName());
                              _builder_3.append(_firstUpper_18, "\t\t\t\t ");
                              _builder_3.append(":\").bold()");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t\t ");
                              _builder_3.append("TextField(\"");
                              {
                                boolean _isEmpty_2 = enumerationList.isEmpty();
                                boolean _not_2 = (!_isEmpty_2);
                                if (_not_2) {
                                  {
                                    int _length_8 = ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length;
                                    int _minus_3 = (_length_8 - 1);
                                    IntegerRange _upTo_5 = new IntegerRange(0, _minus_3);
                                    for(final Integer item_2 : _upTo_5) {
                                      {
                                        boolean _contains_2 = enumerationList.get((item_2).intValue()).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString());
                                        if (_contains_2) {
                                          String _get_6 = enumerationList.get((item_2).intValue());
                                          int _indexOf_2 = enumerationList.get((item_2).intValue()).indexOf(".");
                                          int _plus_3 = (_indexOf_2 + 1);
                                          String _substring_2 = _get_6.substring(_plus_3);
                                          _builder_3.append(_substring_2, "\t\t\t\t ");
                                          {
                                            if (((((item_2).intValue() + 1) < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length) && enumerationList.get(((item_2).intValue() + 1)).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_2).intValue()).getType()).toString()))) {
                                              _builder_3.append("/");
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                  String _firstUpper_19 = StringExtensions.toFirstUpper(u.getParams().get((i_2).intValue()).getName());
                                  _builder_3.append(_firstUpper_19, "\t\t\t\t ");
                                }
                              }
                              _builder_3.append("\", text: $bean.");
                              String _name_11 = u.getParams().get((i_2).intValue()).getName();
                              _builder_3.append(_name_11, "\t\t\t\t ");
                              _builder_3.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t");
                              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                              _builder_3.newLine();
                              _builder_3.append("\t\t");
                              _builder_3.newLine();
                            } else {
                              _builder_3.append("\t\t      HStack (spacing: 20) {");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t        ");
                              _builder_3.append("Text(\"");
                              String _firstUpper_20 = StringExtensions.toFirstUpper(u.getParams().get((i_2).intValue()).getName());
                              _builder_3.append(_firstUpper_20, "\t\t        ");
                              _builder_3.append(":\").bold()");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t        ");
                              _builder_3.append("TextField(\"");
                              String _firstUpper_21 = StringExtensions.toFirstUpper(u.getParams().get((i_2).intValue()).getName());
                              _builder_3.append(_firstUpper_21, "\t\t        ");
                              _builder_3.append("\", text: $bean.");
                              String _name_12 = u.getParams().get((i_2).intValue()).getName();
                              _builder_3.append(_name_12, "\t\t        ");
                              _builder_3.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t");
                              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                              _builder_3.newLine();
                              _builder_3.newLine();
                            }
                          }
                        }
                      }
                    }
                  }
                  _builder_3.append("}");
                  _builder_3.newLine();
                  _builder_3.append("VStack(spacing: 20) {");
                  _builder_3.newLine();
                  {
                    int _length_9 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                    int _divide_3 = (_length_9 / 2);
                    int _plus_4 = (_divide_3 + 1);
                    int _length_10 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                    int _minus_4 = (_length_10 - 1);
                    IntegerRange _upTo_6 = new IntegerRange(_plus_4, _minus_4);
                    for(final Integer i_3 : _upTo_6) {
                      {
                        String _string_8 = this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString();
                        boolean _equals_13 = Objects.equal(_string_8, "Bitmap");
                        if (_equals_13) {
                          _builder_3.append("    Image(uiImage: self.image)");
                          _builder_3.newLineIfNotEmpty();
                          _builder_3.append("\t\t");
                          _builder_3.append(".resizable()");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.append(".scaledToFit()");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.append(".frame(width: 150, height: 150, alignment: .center)");
                          _builder_3.newLine();
                          _builder_3.append("\t\t\t\t\t\t                ");
                          _builder_3.newLine();
                          _builder_3.append("\t");
                          _builder_3.append("HStack (spacing: 20) {");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("Button(\"Pick Photo\") {");
                          _builder_3.newLine();
                          _builder_3.append("\t\t   ");
                          _builder_3.append("showSheet = true");
                          _builder_3.newLine();
                          _builder_3.append("\t\t   ");
                          _builder_3.append("sourceType = .photoLibrary");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("}");
                          _builder_3.newLine();
                          _builder_3.append("\t\t                                    ");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("Button(\"Take Photo\"){");
                          _builder_3.newLine();
                          _builder_3.append("\t\t    ");
                          _builder_3.append("showSheet = true");
                          _builder_3.newLine();
                          _builder_3.append("\t\t    ");
                          _builder_3.append("sourceType = .camera");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("}");
                          _builder_3.newLine();
                          _builder_3.append("    ");
                          _builder_3.append("}.buttonStyle(.bordered)");
                          _builder_3.newLine();
                        } else {
                          if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString(), "Int"))) {
                            _builder_3.append("\t\t      HStack (spacing: 20) {");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t        ");
                            _builder_3.append("Text(\"");
                            String _firstUpper_22 = StringExtensions.toFirstUpper(u.getParams().get((i_3).intValue()).getName());
                            _builder_3.append(_firstUpper_22, "\t\t        ");
                            _builder_3.append(":\").bold()");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t        ");
                            _builder_3.append("TextField(\"");
                            String _firstUpper_23 = StringExtensions.toFirstUpper(u.getParams().get((i_3).intValue()).getName());
                            _builder_3.append(_firstUpper_23, "\t\t        ");
                            _builder_3.append("\", value: $bean.");
                            String _name_13 = u.getParams().get((i_3).intValue()).getName();
                            _builder_3.append(_name_13, "\t\t        ");
                            _builder_3.append(", format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t      ");
                            _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                            _builder_3.newLine();
                            _builder_3.newLine();
                          } else {
                            String _valueofDataType_5 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString());
                            boolean _equals_14 = Objects.equal(_valueofDataType_5, "nil");
                            if (_equals_14) {
                              _builder_3.append("\t\tHStack (spacing: 20) {");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t\t ");
                              _builder_3.append("Text(\"");
                              String _firstUpper_24 = StringExtensions.toFirstUpper(u.getParams().get((i_3).intValue()).getName());
                              _builder_3.append(_firstUpper_24, "\t\t\t\t ");
                              _builder_3.append(":\").bold()");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t\t ");
                              _builder_3.append("TextField(\"");
                              {
                                boolean _isEmpty_3 = enumerationList.isEmpty();
                                boolean _not_3 = (!_isEmpty_3);
                                if (_not_3) {
                                  {
                                    int _length_11 = ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length;
                                    int _minus_5 = (_length_11 - 1);
                                    IntegerRange _upTo_7 = new IntegerRange(0, _minus_5);
                                    for(final Integer item_3 : _upTo_7) {
                                      {
                                        boolean _contains_3 = enumerationList.get((item_3).intValue()).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString());
                                        if (_contains_3) {
                                          String _get_7 = enumerationList.get((item_3).intValue());
                                          int _indexOf_3 = enumerationList.get((item_3).intValue()).indexOf(".");
                                          int _plus_5 = (_indexOf_3 + 1);
                                          String _substring_3 = _get_7.substring(_plus_5);
                                          _builder_3.append(_substring_3, "\t\t\t\t ");
                                          {
                                            if (((((item_3).intValue() + 1) < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length) && enumerationList.get(((item_3).intValue() + 1)).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_3).intValue()).getType()).toString()))) {
                                              _builder_3.append("/");
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                  String _firstUpper_25 = StringExtensions.toFirstUpper(u.getParams().get((i_3).intValue()).getName());
                                  _builder_3.append(_firstUpper_25, "\t\t\t\t ");
                                }
                              }
                              _builder_3.append("\", text: $bean.");
                              String _name_14 = u.getParams().get((i_3).intValue()).getName();
                              _builder_3.append(_name_14, "\t\t\t\t ");
                              _builder_3.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t");
                              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                              _builder_3.newLine();
                              _builder_3.append("\t\t");
                              _builder_3.newLine();
                            } else {
                              _builder_3.append("\t\t      HStack (spacing: 20) {");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t        ");
                              _builder_3.append("Text(\"");
                              String _firstUpper_26 = StringExtensions.toFirstUpper(u.getParams().get((i_3).intValue()).getName());
                              _builder_3.append(_firstUpper_26, "\t\t        ");
                              _builder_3.append(":\").bold()");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t        ");
                              _builder_3.append("TextField(\"");
                              String _firstUpper_27 = StringExtensions.toFirstUpper(u.getParams().get((i_3).intValue()).getName());
                              _builder_3.append(_firstUpper_27, "\t\t        ");
                              _builder_3.append("\", text: $bean.");
                              String _name_15 = u.getParams().get((i_3).intValue()).getName();
                              _builder_3.append(_name_15, "\t\t        ");
                              _builder_3.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t      ");
                              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                              _builder_3.newLine();
                              _builder_3.newLine();
                            }
                          }
                        }
                      }
                    }
                  }
                  _builder_3.append("}");
                  _builder_3.newLine();
                } else {
                  {
                    int _length_12 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                    int _minus_6 = (_length_12 - 1);
                    IntegerRange _upTo_8 = new IntegerRange(0, _minus_6);
                    for(final Integer i_4 : _upTo_8) {
                      {
                        String _string_9 = this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString();
                        boolean _equals_15 = Objects.equal(_string_9, "Bitmap");
                        if (_equals_15) {
                          _builder_3.append("    Image(uiImage: self.image)");
                          _builder_3.newLineIfNotEmpty();
                          _builder_3.append("\t\t");
                          _builder_3.append(".resizable()");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.append(".scaledToFit()");
                          _builder_3.newLine();
                          _builder_3.append("\t\t");
                          _builder_3.append(".frame(width: 150, height: 150, alignment: .center)");
                          _builder_3.newLine();
                          _builder_3.append("\t\t\t\t\t\t                ");
                          _builder_3.newLine();
                          _builder_3.append("\t");
                          _builder_3.append("HStack (spacing: 20) {");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("Button(\"Pick Photo\") {");
                          _builder_3.newLine();
                          _builder_3.append("\t\t   ");
                          _builder_3.append("showSheet = true");
                          _builder_3.newLine();
                          _builder_3.append("\t\t   ");
                          _builder_3.append("sourceType = .photoLibrary");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("}");
                          _builder_3.newLine();
                          _builder_3.append("\t\t                                    ");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("Button(\"Take Photo\"){");
                          _builder_3.newLine();
                          _builder_3.append("\t\t    ");
                          _builder_3.append("showSheet = true");
                          _builder_3.newLine();
                          _builder_3.append("\t\t    ");
                          _builder_3.append("sourceType = .camera");
                          _builder_3.newLine();
                          _builder_3.append("\t\t ");
                          _builder_3.append("}");
                          _builder_3.newLine();
                          _builder_3.append("    ");
                          _builder_3.append("}.buttonStyle(.bordered)");
                          _builder_3.newLine();
                          _builder_3.append("\t\t\t\t\t\t                ");
                          _builder_3.newLine();
                        } else {
                          if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString(), "Int"))) {
                            _builder_3.append("\t\t      HStack (spacing: 20) {");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t        ");
                            _builder_3.append("Text(\"");
                            String _firstUpper_28 = StringExtensions.toFirstUpper(u.getParams().get((i_4).intValue()).getName());
                            _builder_3.append(_firstUpper_28, "\t\t        ");
                            _builder_3.append(":\").bold()");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t        ");
                            _builder_3.append("TextField(\"");
                            String _firstUpper_29 = StringExtensions.toFirstUpper(u.getParams().get((i_4).intValue()).getName());
                            _builder_3.append(_firstUpper_29, "\t\t        ");
                            _builder_3.append("\", value: $bean.");
                            String _name_16 = u.getParams().get((i_4).intValue()).getName();
                            _builder_3.append(_name_16, "\t\t        ");
                            _builder_3.append(", format: .number).keyboardType(.decimalPad).textFieldStyle(RoundedBorderTextFieldStyle())");
                            _builder_3.newLineIfNotEmpty();
                            _builder_3.append("\t\t      ");
                            _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                            _builder_3.newLine();
                            _builder_3.newLine();
                          } else {
                            String _valueofDataType_6 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString());
                            boolean _equals_16 = Objects.equal(_valueofDataType_6, "nil");
                            if (_equals_16) {
                              _builder_3.append("\t\tHStack (spacing: 20) {");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t\t ");
                              _builder_3.append("Text(\"");
                              String _firstUpper_30 = StringExtensions.toFirstUpper(u.getParams().get((i_4).intValue()).getName());
                              _builder_3.append(_firstUpper_30, "\t\t\t\t ");
                              _builder_3.append(":\").bold()");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t\t ");
                              _builder_3.append("TextField(\"");
                              {
                                boolean _isEmpty_4 = enumerationList.isEmpty();
                                boolean _not_4 = (!_isEmpty_4);
                                if (_not_4) {
                                  {
                                    int _length_13 = ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length;
                                    int _minus_7 = (_length_13 - 1);
                                    IntegerRange _upTo_9 = new IntegerRange(0, _minus_7);
                                    for(final Integer item_4 : _upTo_9) {
                                      {
                                        boolean _contains_4 = enumerationList.get((item_4).intValue()).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString());
                                        if (_contains_4) {
                                          String _get_8 = enumerationList.get((item_4).intValue());
                                          int _indexOf_4 = enumerationList.get((item_4).intValue()).indexOf(".");
                                          int _plus_6 = (_indexOf_4 + 1);
                                          String _substring_4 = _get_8.substring(_plus_6);
                                          _builder_3.append(_substring_4, "\t\t\t\t ");
                                          {
                                            if (((((item_4).intValue() + 1) < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length) && enumerationList.get(((item_4).intValue() + 1)).contains(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_4).intValue()).getType()).toString()))) {
                                              _builder_3.append("/");
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                } else {
                                  String _firstUpper_31 = StringExtensions.toFirstUpper(u.getParams().get((i_4).intValue()).getName());
                                  _builder_3.append(_firstUpper_31, "\t\t\t\t ");
                                }
                              }
                              _builder_3.append("\", text: $bean.");
                              String _name_17 = u.getParams().get((i_4).intValue()).getName();
                              _builder_3.append(_name_17, "\t\t\t\t ");
                              _builder_3.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t\t");
                              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                              _builder_3.newLine();
                              _builder_3.append("\t\t");
                              _builder_3.newLine();
                            } else {
                              _builder_3.append("\t\t      HStack (spacing: 20) {");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t        ");
                              _builder_3.append("Text(\"");
                              String _firstUpper_32 = StringExtensions.toFirstUpper(u.getParams().get((i_4).intValue()).getName());
                              _builder_3.append(_firstUpper_32, "\t\t        ");
                              _builder_3.append(":\").bold()");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t        ");
                              _builder_3.append("TextField(\"");
                              String _firstUpper_33 = StringExtensions.toFirstUpper(u.getParams().get((i_4).intValue()).getName());
                              _builder_3.append(_firstUpper_33, "\t\t        ");
                              _builder_3.append("\", text: $bean.");
                              String _name_18 = u.getParams().get((i_4).intValue()).getName();
                              _builder_3.append(_name_18, "\t\t        ");
                              _builder_3.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                              _builder_3.newLineIfNotEmpty();
                              _builder_3.append("\t\t      ");
                              _builder_3.append("}.frame(width: 300, height: 30).border(Color.gray)");
                              _builder_3.newLine();
                              _builder_3.newLine();
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
              _builder_3.newLine();
              _builder_3.append("HStack (spacing: 20) {");
              _builder_3.newLine();
              _builder_3.append("\t\t");
              _builder_3.append("Button(action: { ");
              _builder_3.newLine();
              _builder_3.append("\t");
              _builder_3.append("bean = model.get");
              _builder_3.append(entityName, "\t");
              _builder_3.append("ByPK(val: objectId) ?? bean");
              _builder_3.newLineIfNotEmpty();
              {
                EList<ParameterDeclaration> _params_5 = u.getParams();
                for(final ParameterDeclaration element_6 : _params_5) {
                  {
                    String _string_10 = this._mobileExpressionsInterpreterSwift.get(element_6.getType()).toString();
                    boolean _equals_17 = Objects.equal(_string_10, "Bitmap");
                    if (_equals_17) {
                      _builder_3.append("\t\t\tlet dataDecoded = Data(base64Encoded: bean.");
                      {
                        EList<ParameterDeclaration> _params_6 = u.getParams();
                        for(final ParameterDeclaration par : _params_6) {
                          {
                            String _string_11 = this._mobileExpressionsInterpreterSwift.get(par.getType()).toString();
                            boolean _equals_18 = Objects.equal(_string_11, "Bitmap");
                            if (_equals_18) {
                              String _name_19 = par.getName();
                              _builder_3.append(_name_19);
                            }
                          }
                        }
                      }
                      _builder_3.append(", options: .ignoreUnknownCharacters)");
                      _builder_3.newLineIfNotEmpty();
                      _builder_3.append("\t\t\t");
                      _builder_3.append("guard let decodedimage:UIImage = UIImage(data: dataDecoded! as Data) else { return }");
                      _builder_3.newLine();
                      _builder_3.append("\t\t\t");
                      _builder_3.append("image = decodedimage");
                    }
                  }
                }
              }
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("\t\t");
              _builder_3.append("} ) { Text(\"Search\") }");
              _builder_3.newLine();
              _builder_3.append("        ");
              _builder_3.append("Button(action: { ");
              _builder_3.newLine();
              {
                EList<ParameterDeclaration> _params_7 = u.getParams();
                for(final ParameterDeclaration element_7 : _params_7) {
                  {
                    String _string_12 = this._mobileExpressionsInterpreterSwift.get(element_7.getType()).toString();
                    boolean _equals_19 = Objects.equal(_string_12, "Bitmap");
                    if (_equals_19) {
                      _builder_3.append("        \tlet img : UIImage = image");
                      _builder_3.newLineIfNotEmpty();
                      _builder_3.append("        ");
                      _builder_3.append("if img.pngData() != nil {");
                      _builder_3.newLine();
                      _builder_3.append("        \t");
                      _builder_3.append("let imageData:NSData = img.pngData()! as NSData");
                      _builder_3.newLine();
                      _builder_3.append("        \t");
                      _builder_3.append("let strBase64 = imageData.base64EncodedString(options: .lineLength64Characters)");
                      _builder_3.newLine();
                      _builder_3.append("        \t");
                      _builder_3.append("bean.");
                      String _name_20 = element_7.getName();
                      _builder_3.append(_name_20, "        \t");
                      _builder_3.append(" = strBase64 ");
                      _builder_3.newLineIfNotEmpty();
                      _builder_3.append("        ");
                      _builder_3.append("} else { bean.");
                      String _name_21 = element_7.getName();
                      _builder_3.append(_name_21, "        ");
                      _builder_3.append(" = \"\"}");
                      _builder_3.newLineIfNotEmpty();
                    }
                  }
                }
              }
              _builder_3.append("        \t");
              _builder_3.append("self.model.edit");
              _builder_3.append(entityName, "        \t");
              _builder_3.append("(x: ");
              _builder_3.append(entityName, "        \t");
              _builder_3.append("VO(x: bean))");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("        ");
              _builder_3.append("} ) { Text(\"Edit\") }");
              _builder_3.newLine();
              _builder_3.append("        ");
              _builder_3.append("Button(action: { self.model.cancelEdit");
              _builder_3.append(entityName, "        ");
              _builder_3.append("() } ) { Text(\"Cancel\") }");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("      ");
              _builder_3.append("}.buttonStyle(.bordered)");
              _builder_3.newLine();
              _builder_3.append("    ");
              _builder_3.append("}.padding(.top)");
              {
                EList<ParameterDeclaration> _params_8 = u.getParams();
                for(final ParameterDeclaration element_8 : _params_8) {
                  {
                    String _string_13 = this._mobileExpressionsInterpreterSwift.get(element_8.getType()).toString();
                    boolean _equals_20 = Objects.equal(_string_13, "Bitmap");
                    if (_equals_20) {
                      _builder_3.append(".sheet(isPresented: $showSheet) {");
                      _builder_3.newLineIfNotEmpty();
                      _builder_3.append("    ");
                      _builder_3.append("\t");
                      _builder_3.append("ImagePicker(sourceType: sourceType, chosenImage: $image)");
                      _builder_3.newLine();
                      _builder_3.append("    ");
                      _builder_3.append("}");
                    }
                  }
                }
              }
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("    ");
              _builder_3.append(".onAppear(perform:");
              _builder_3.newLine();
              _builder_3.append("            ");
              _builder_3.append("{   objectId = model.current");
              _builder_3.append(entityName, "            ");
              _builder_3.append("?.");
              _builder_3.append(id, "            ");
              _builder_3.append(" ?? \"id\" ");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("            \t");
              _builder_3.append("model.list");
              _builder_3.append(entityName, "            \t");
              _builder_3.append("()");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("            ");
              _builder_3.append("})");
              _builder_3.newLine();
              _builder_3.append("    \t");
              _builder_3.append("}.navigationTitle(\"Edit ");
              _builder_3.append(entityName, "    \t");
              _builder_3.append("\")");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("     ");
              _builder_3.append("}");
              _builder_3.newLine();
              _builder_3.append("  ");
              _builder_3.append("}");
              _builder_3.newLine();
              _builder_3.append("}");
              _builder_3.newLine();
              _builder_3.newLine();
              _builder_3.append("struct ");
              _builder_3.append(screenName);
              _builder_3.append("Screen_Previews: PreviewProvider {");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("    ");
              _builder_3.append("static var previews: some View {");
              _builder_3.newLine();
              _builder_3.append("        ");
              _builder_3.append(screenName, "        ");
              _builder_3.append("Screen(model: ModelFacade.getInstance())");
              _builder_3.newLineIfNotEmpty();
              _builder_3.append("    ");
              _builder_3.append("}");
              _builder_3.newLine();
              _builder_3.append("}");
              _builder_3.newLine();
              _xifexpression_3 = _builder_3.toString();
            } else {
              String _xifexpression_4 = null;
              boolean _contains_5 = usecaseTask.contains("searchBy");
              if (_contains_5) {
                StringConcatenation _builder_4 = new StringConcatenation();
                _builder_4.newLine();
                _builder_4.append("import SwiftUI");
                _builder_4.newLine();
                _builder_4.newLine();
                _builder_4.append("struct ");
                _builder_4.append(screenName);
                _builder_4.append("Screen: View {");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    ");
                _builder_4.append("@State var ");
                _builder_4.append(searchBy, "    ");
                _builder_4.append(": ");
                {
                  EList<ParameterDeclaration> _params_9 = u.getParams();
                  for(final ParameterDeclaration element_9 : _params_9) {
                    {
                      String _name_22 = element_9.getName();
                      boolean _equals_21 = Objects.equal(searchBy, _name_22);
                      if (_equals_21) {
                        {
                          if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_9.getType()).toString(), "Date") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_9.getType()).toString(), "Bitmap"))) {
                            _builder_4.append(" String = \"\" ");
                          } else {
                            Object _get_9 = this._mobileExpressionsInterpreterSwift.get(element_9.getType());
                            _builder_4.append(_get_9, "    ");
                            _builder_4.append(" = ");
                            String _valueofDataType_7 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(element_9.getType()).toString());
                            _builder_4.append(_valueofDataType_7, "    ");
                          }
                        }
                      }
                    }
                  }
                }
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    ");
                _builder_4.append("@ObservedObject var model : ModelFacade");
                _builder_4.newLine();
                _builder_4.append("    ");
                _builder_4.append("@State var bean : ");
                Object _get_10 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                _builder_4.append(_get_10, "    ");
                _builder_4.append(" = ");
                Object _get_11 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                _builder_4.append(_get_11, "    ");
                _builder_4.append(" ()\t\t    ");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    ");
                _builder_4.append("var body: some View {");
                _builder_4.newLine();
                _builder_4.append("  \t");
                _builder_4.append("NavigationView { ");
                _builder_4.newLine();
                _builder_4.append("      ");
                _builder_4.append("VStack(alignment: HorizontalAlignment.center, spacing: 20) {");
                _builder_4.newLine();
                _builder_4.append("      \t ");
                _builder_4.append("Spacer()");
                _builder_4.newLine();
                _builder_4.append("      \t");
                _builder_4.newLine();
                _builder_4.append("\t\t ");
                _builder_4.append("HStack (spacing: 20) {");
                _builder_4.newLine();
                _builder_4.append("\t\t  \t");
                _builder_4.append("Text(\"");
                _builder_4.append(searchBy, "\t\t  \t");
                _builder_4.append(":\").bold()");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("\t\t  \t");
                _builder_4.append("Divider()");
                _builder_4.newLine();
                _builder_4.append("\t        ");
                _builder_4.append("Picker(\"");
                _builder_4.append(entityName, "\t        ");
                _builder_4.append("\", selection: $");
                _builder_4.append(searchBy, "\t        ");
                _builder_4.append(") { ");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("\t        \t");
                _builder_4.append("ForEach(model.current");
                _builder_4.append(entityName, "\t        \t");
                _builder_4.append("s) { ");
                {
                  int _length_14 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                  int _minus_8 = (_length_14 - 1);
                  IntegerRange _upTo_10 = new IntegerRange(0, _minus_8);
                  for(final Integer i_5 : _upTo_10) {
                    {
                      if ((Objects.equal(u.getParams().get((i_5).intValue()).getName(), searchBy) && ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_5).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_5).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_5).intValue()).getType()).toString(), "Int")))) {
                        _builder_4.append("Text(String($0.");
                        _builder_4.append(searchBy, "\t        \t");
                        _builder_4.append("))");
                      } else {
                        String _name_23 = u.getParams().get((i_5).intValue()).getName();
                        boolean _equals_22 = Objects.equal(_name_23, searchBy);
                        if (_equals_22) {
                          _builder_4.append("Text($0.");
                          _builder_4.append(searchBy, "\t        \t");
                          _builder_4.append(")");
                        }
                      }
                    }
                  }
                }
                {
                  int _length_15 = ((Object[])Conversions.unwrapArray(u.getParams(), Object.class)).length;
                  int _minus_9 = (_length_15 - 1);
                  IntegerRange _upTo_11 = new IntegerRange(0, _minus_9);
                  for(final Integer i_6 : _upTo_11) {
                    {
                      if ((Objects.equal(u.getParams().get((i_6).intValue()).getName(), searchBy) && ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_6).intValue()).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_6).intValue()).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getParams().get((i_6).intValue()).getType()).toString(), "Int")))) {
                        _builder_4.append(".tag(String($0.");
                        _builder_4.append(searchBy, "\t        \t");
                        _builder_4.append("))");
                      } else {
                        String _name_24 = u.getParams().get((i_6).intValue()).getName();
                        boolean _equals_23 = Objects.equal(_name_24, searchBy);
                        if (_equals_23) {
                          _builder_4.append(".tag($0.");
                          _builder_4.append(searchBy, "\t        \t");
                          _builder_4.append(")");
                        }
                      }
                    }
                  }
                }
                _builder_4.append(" }");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("\t        ");
                _builder_4.append("}.pickerStyle(.menu)");
                _builder_4.newLine();
                _builder_4.append("\t \t ");
                _builder_4.append("}.frame(width: 300, height: 30).border(Color.gray)");
                _builder_4.newLine();
                _builder_4.append("       ");
                _builder_4.newLine();
                _builder_4.append("\t\t");
                _builder_4.append("HStack(spacing: 20) {");
                _builder_4.newLine();
                _builder_4.append("\t        ");
                _builder_4.append("Button(action: { bean = self.model.searchBy");
                _builder_4.append(entityName, "\t        ");
                _builder_4.append(searchBy, "\t        ");
                _builder_4.append("(val: ");
                _builder_4.append(searchBy, "\t        ");
                _builder_4.append(") } ) { Text(\"Search\") }");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("\t        ");
                _builder_4.append("Button(action: { self.model.cancel");
                String _firstUpper_34 = StringExtensions.toFirstUpper(uscaseName);
                _builder_4.append(_firstUpper_34, "\t        ");
                _builder_4.append("() } ) { Text(\"Cancel\") }");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("\t      ");
                _builder_4.append("}.buttonStyle(.bordered)");
                _builder_4.newLine();
                _builder_4.append("    ");
                _builder_4.newLine();
                _builder_4.append("\t\t");
                _builder_4.append("List(bean) { instance in ");
                _builder_4.newLine();
                _builder_4.append("\t\t\t");
                _builder_4.append("List");
                _builder_4.append(entityName, "\t\t\t");
                _builder_4.append("RowScreen(instance: instance) }");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("\t\t    ");
                _builder_4.newLine();
                _builder_4.append("\t\t");
                _builder_4.append("Spacer()");
                _builder_4.newLine();
                _builder_4.append("\t");
                _builder_4.newLine();
                _builder_4.append("    ");
                _builder_4.append("}.onAppear(perform:");
                _builder_4.newLine();
                _builder_4.append("    \t");
                _builder_4.append("{   ");
                _builder_4.append(searchBy, "    \t");
                _builder_4.append(" = model.current");
                _builder_4.append(entityName, "    \t");
                _builder_4.append("?.");
                _builder_4.append(searchBy, "    \t");
                _builder_4.append(" ?? ");
                _builder_4.append(searchBy, "    \t");
                _builder_4.append(" ");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    \t\t");
                _builder_4.append("model.list");
                _builder_4.append(entityName, "    \t\t");
                _builder_4.append("()");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    \t");
                _builder_4.append("})");
                _builder_4.newLine();
                _builder_4.append("     ");
                _builder_4.append(".navigationTitle(\"Search by ");
                _builder_4.append(searchBy, "     ");
                _builder_4.append("\")");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    ");
                _builder_4.append("}");
                _builder_4.newLine();
                _builder_4.append("  ");
                _builder_4.append("}");
                _builder_4.newLine();
                _builder_4.append("}");
                _builder_4.newLine();
                _builder_4.newLine();
                _builder_4.append("struct ");
                _builder_4.append(screenName);
                _builder_4.append("Screen_Previews: PreviewProvider {");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    ");
                _builder_4.append("static var previews: some View {");
                _builder_4.newLine();
                _builder_4.append("        ");
                _builder_4.append(screenName, "        ");
                _builder_4.append("Screen(model: ModelFacade.getInstance())");
                _builder_4.newLineIfNotEmpty();
                _builder_4.append("    ");
                _builder_4.append("}");
                _builder_4.newLine();
                _builder_4.append("}");
                _builder_4.newLine();
                _xifexpression_4 = _builder_4.toString();
              } else {
                String _xifexpression_5 = null;
                if ((usecaseTask.contains("add") || usecaseTask.contains("remove"))) {
                  StringConcatenation _builder_5 = new StringConcatenation();
                  _builder_5.newLine();
                  _builder_5.append("import SwiftUI");
                  _builder_5.newLine();
                  _builder_5.newLine();
                  _builder_5.append("struct ");
                  _builder_5.append(screenName);
                  _builder_5.append("Screen: View { ");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t");
                  _builder_5.append("@State var x :");
                  String _iDType_2 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList);
                  _builder_5.append(_iDType_2, "\t");
                  _builder_5.append(" = ");
                  String _valueofDataType_8 = this._swiftClassifierElements.getValueofDataType(this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList));
                  _builder_5.append(_valueofDataType_8, "\t");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("  \t");
                  _builder_5.append("@State var y :");
                  String _iDType_3 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName2, idList), idList);
                  _builder_5.append(_iDType_3, "  \t");
                  _builder_5.append(" = ");
                  String _valueofDataType_9 = this._swiftClassifierElements.getValueofDataType(this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName2, idList), idList));
                  _builder_5.append(_valueofDataType_9, "  \t");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.newLine();
                  _builder_5.append("  \t");
                  _builder_5.append("@ObservedObject var model : ModelFacade");
                  _builder_5.newLine();
                  _builder_5.newLine();
                  _builder_5.append("  ");
                  _builder_5.append("var body: some View {");
                  _builder_5.newLine();
                  _builder_5.append("\t  \t");
                  _builder_5.append("NavigationView {");
                  _builder_5.newLine();
                  _builder_5.append("\t  \t\t");
                  _builder_5.append("ScrollView {");
                  _builder_5.newLine();
                  _builder_5.append("    ");
                  _builder_5.append("VStack(spacing: 20) {");
                  _builder_5.newLine();
                  _builder_5.append("\t   ");
                  _builder_5.append("HStack (spacing: 20) {");
                  _builder_5.newLine();
                  _builder_5.append("\t\t  ");
                  _builder_5.append("Text(\"");
                  String _iD = this._swiftClassifierElements.getID(entityName, idList);
                  _builder_5.append(_iD, "\t\t  ");
                  _builder_5.append(":\").bold()");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t\t  ");
                  _builder_5.append("Divider()");
                  _builder_5.newLine();
                  _builder_5.append("\t      ");
                  _builder_5.append("Picker(\"");
                  _builder_5.append(entityName, "\t      ");
                  _builder_5.append("\", selection: $y) { ");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t      \t");
                  _builder_5.append("ForEach(model.current");
                  _builder_5.append(entityName, "\t      \t");
                  _builder_5.append("s) { Text($0.");
                  String _iD_1 = this._swiftClassifierElements.getID(entityName, idList);
                  _builder_5.append(_iD_1, "\t      \t");
                  _builder_5.append(").tag($0.");
                  String _iD_2 = this._swiftClassifierElements.getID(entityName, idList);
                  _builder_5.append(_iD_2, "\t      \t");
                  _builder_5.append(")}");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t      ");
                  _builder_5.append("}.pickerStyle(.menu)");
                  _builder_5.newLine();
                  _builder_5.append("\t   ");
                  _builder_5.append("}.frame(width: 300, height: 30).border(Color.gray)");
                  _builder_5.newLine();
                  _builder_5.newLine();
                  _builder_5.append("\t   ");
                  _builder_5.append("HStack (spacing: 20) {");
                  _builder_5.newLine();
                  _builder_5.append("\t\t  ");
                  _builder_5.append("Text(\"");
                  String _iD_3 = this._swiftClassifierElements.getID(entityName2, idList);
                  _builder_5.append(_iD_3, "\t\t  ");
                  _builder_5.append(":\").bold()");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t\t  ");
                  _builder_5.append("Divider()");
                  _builder_5.newLine();
                  _builder_5.append("\t      ");
                  _builder_5.append("Picker(\"");
                  _builder_5.append(entityName2, "\t      ");
                  _builder_5.append(":\", selection: $x) { ");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t      \t");
                  _builder_5.append("ForEach(model.current");
                  _builder_5.append(entityName2, "\t      \t");
                  _builder_5.append("s) { Text($0.");
                  String _iD_4 = this._swiftClassifierElements.getID(entityName2, idList);
                  _builder_5.append(_iD_4, "\t      \t");
                  _builder_5.append(").tag($0.");
                  String _iD_5 = this._swiftClassifierElements.getID(entityName2, idList);
                  _builder_5.append(_iD_5, "\t      \t");
                  _builder_5.append(")}");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("\t      ");
                  _builder_5.append("}.pickerStyle(.menu)");
                  _builder_5.newLine();
                  _builder_5.append("\t   ");
                  _builder_5.append("}.frame(width: 300, height: 30).border(Color.gray)");
                  _builder_5.newLine();
                  _builder_5.newLine();
                  _builder_5.append("      ");
                  _builder_5.append("HStack(spacing: 20) {");
                  _builder_5.newLine();
                  _builder_5.append("        ");
                  _builder_5.append("Button(action: { self.model.");
                  String _firstLower = StringExtensions.toFirstLower(uscaseName);
                  _builder_5.append(_firstLower, "        ");
                  _builder_5.append("(x: x, y: y) } ) { Text(\"");
                  {
                    boolean _contains_6 = usecaseTask.contains("add");
                    if (_contains_6) {
                      _builder_5.append("Add");
                    } else {
                      _builder_5.append("Remove");
                    }
                  }
                  _builder_5.append("\") }");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("        ");
                  _builder_5.append("Button(action: { self.model.cancel");
                  String _firstUpper_35 = StringExtensions.toFirstUpper(uscaseName);
                  _builder_5.append(_firstUpper_35, "        ");
                  _builder_5.append("() } ) { Text(\"Cancel\") }");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("      ");
                  _builder_5.append("}.buttonStyle(.bordered)");
                  _builder_5.newLine();
                  _builder_5.append("    ");
                  _builder_5.append("}.padding(.top).onAppear(perform: ");
                  _builder_5.newLine();
                  _builder_5.append("                ");
                  _builder_5.append("{");
                  _builder_5.newLine();
                  _builder_5.append("                \t");
                  _builder_5.append("model.list");
                  _builder_5.append(entityName, "                \t");
                  _builder_5.append("()");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("                \t");
                  _builder_5.append("model.list");
                  _builder_5.append(entityName2, "                \t");
                  _builder_5.append("()");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("                  ");
                  _builder_5.append("y = model.current");
                  _builder_5.append(entityName, "                  ");
                  _builder_5.append("?.");
                  String _iD_6 = this._swiftClassifierElements.getID(entityName, idList);
                  _builder_5.append(_iD_6, "                  ");
                  _builder_5.append(" ?? \"id\"");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("                  ");
                  _builder_5.append("x = model.current");
                  _builder_5.append(entityName2, "                  ");
                  _builder_5.append("?.");
                  String _iD_7 = this._swiftClassifierElements.getID(entityName2, idList);
                  _builder_5.append(_iD_7, "                  ");
                  _builder_5.append(" ?? \"id\"})");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("     ");
                  _builder_5.append("}.navigationTitle(\"");
                  String _firstLower_1 = StringExtensions.toFirstLower(uscaseName);
                  _builder_5.append(_firstLower_1, "     ");
                  _builder_5.append("\")");
                  _builder_5.newLineIfNotEmpty();
                  _builder_5.append("    ");
                  _builder_5.append("}");
                  _builder_5.newLine();
                  _builder_5.append("  ");
                  _builder_5.append("}");
                  _builder_5.newLine();
                  _builder_5.append("}");
                  _builder_5.newLine();
                  _xifexpression_5 = _builder_5.toString();
                } else {
                  String _xifexpression_6 = null;
                  boolean _contains_7 = usecaseTask.contains("classify");
                  if (_contains_7) {
                    StringConcatenation _builder_6 = new StringConcatenation();
                    {
                      EList<UsecaseBodyElement> _usecaseBodyElement_1 = u.getUsecaseBodyElement();
                      for(final UsecaseBodyElement item_5 : _usecaseBodyElement_1) {
                        {
                          if ((item_5 instanceof MachineLearning)) {
                            {
                              String _string_14 = ((MachineLearning)item_5).getType().toString();
                              boolean _equals_24 = Objects.equal(_string_14, "image");
                              if (_equals_24) {
                                _builder_6.newLine();
                                _builder_6.append("import SwiftUI");
                                _builder_6.newLine();
                                _builder_6.newLine();
                                _builder_6.append("struct ");
                                _builder_6.append(screenName);
                                _builder_6.append("Screen: View {");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("    ");
                                _builder_6.append("@State var objectId: ");
                                String _iDType_4 = this._swiftClassifierElements.getIDType(id, idList);
                                _builder_6.append(_iDType_4, "    ");
                                _builder_6.append(" = ");
                                String _valueofDataType_10 = this._swiftClassifierElements.getValueofDataType(this._swiftClassifierElements.getIDType(id, idList));
                                _builder_6.append(_valueofDataType_10, "    ");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("    ");
                                _builder_6.append("@ObservedObject var model : ModelFacade");
                                _builder_6.newLine();
                                _builder_6.append("    ");
                                _builder_6.newLine();
                                _builder_6.append("    ");
                                _builder_6.append("@State var result : String = \"\"");
                                _builder_6.newLine();
                                _builder_6.append("    ");
                                _builder_6.newLine();
                                _builder_6.append("    ");
                                _builder_6.append("var body: some View {");
                                _builder_6.newLine();
                                _builder_6.append("  \t");
                                _builder_6.append("NavigationView {");
                                _builder_6.newLine();
                                _builder_6.append("  \t\t");
                                _builder_6.append("ScrollView {");
                                _builder_6.newLine();
                                _builder_6.append("        ");
                                _builder_6.append("VStack {");
                                _builder_6.newLine();
                                _builder_6.append("            ");
                                _builder_6.append("HStack (spacing: 20) {");
                                _builder_6.newLine();
                                _builder_6.append("             \t");
                                _builder_6.append("Text(\"");
                                _builder_6.append(id, "             \t");
                                _builder_6.append(":\").bold()");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("             \t");
                                _builder_6.append("Divider()");
                                _builder_6.newLine();
                                _builder_6.append("                ");
                                _builder_6.append("Picker(\"Select a object\", selection: $objectId) {");
                                _builder_6.newLine();
                                _builder_6.append("                  ");
                                _builder_6.append("ForEach(model.current");
                                _builder_6.append(entityName, "                  ");
                                _builder_6.append("s) { Text($0.");
                                _builder_6.append(id, "                  ");
                                _builder_6.append(").tag($0.");
                                _builder_6.append(id, "                  ");
                                _builder_6.append(") }");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("                ");
                                _builder_6.append("}.pickerStyle(.menu)");
                                _builder_6.newLine();
                                _builder_6.append("            ");
                                _builder_6.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                _builder_6.newLine();
                                _builder_6.newLine();
                                _builder_6.append("            ");
                                _builder_6.append("VStack (spacing: 20) {");
                                _builder_6.newLine();
                                _builder_6.append("             \t");
                                _builder_6.append("Text(\"Result:\").bold()");
                                _builder_6.newLine();
                                _builder_6.append("                ");
                                _builder_6.append("Text(\"\\(result)\")");
                                _builder_6.newLine();
                                _builder_6.append("            ");
                                _builder_6.append("}.frame(width: 300, height: 60).border(Color.gray)");
                                _builder_6.newLine();
                                _builder_6.append("                ");
                                _builder_6.newLine();
                                _builder_6.append("            ");
                                _builder_6.append("HStack (spacing: 20) {");
                                _builder_6.newLine();
                                _builder_6.append("                ");
                                _builder_6.append("Button(action: {result = self.model.");
                                String _name_25 = u.getName();
                                _builder_6.append(_name_25, "                ");
                                _builder_6.append("(x: objectId) } ) { Text(\"Classify\") }");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("\t\t\t\t");
                                _builder_6.append("Button(action: {self.model.cancel");
                                String _firstUpper_36 = StringExtensions.toFirstUpper(u.getName());
                                _builder_6.append(_firstUpper_36, "\t\t\t\t");
                                _builder_6.append("() } ) { Text(\"Cancel\") }");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("\t\t    ");
                                _builder_6.append("}.buttonStyle(.bordered)");
                                _builder_6.newLine();
                                _builder_6.append("                        ");
                                _builder_6.newLine();
                                _builder_6.append("        ");
                                _builder_6.append("}.onAppear(perform:");
                                _builder_6.newLine();
                                _builder_6.append("        \t");
                                _builder_6.append("{ objectId = model.current");
                                _builder_6.append(entityName, "        \t");
                                _builder_6.append("?.");
                                _builder_6.append(id, "        \t");
                                _builder_6.append(" ?? \"id\" ");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("        \t  ");
                                _builder_6.append("model.list");
                                _builder_6.append(entityName, "        \t  ");
                                _builder_6.append("()");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("        \t");
                                _builder_6.append("})");
                                _builder_6.newLine();
                                _builder_6.append("         ");
                                _builder_6.append("}.navigationTitle(\"");
                                String _firstLower_2 = StringExtensions.toFirstLower(uscaseName);
                                _builder_6.append(_firstLower_2, "         ");
                                _builder_6.append("\")");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("        ");
                                _builder_6.append("}");
                                _builder_6.newLine();
                                _builder_6.append("      ");
                                _builder_6.append("}");
                                _builder_6.newLine();
                                _builder_6.append("    ");
                                _builder_6.append("}");
                                _builder_6.newLine();
                                _builder_6.newLine();
                                _builder_6.append("struct ");
                                _builder_6.append(screenName);
                                _builder_6.append("Screen_Previews: PreviewProvider {");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("    ");
                                _builder_6.append("static var previews: some View {");
                                _builder_6.newLine();
                                _builder_6.append("        ");
                                _builder_6.append(screenName, "        ");
                                _builder_6.append("Screen(model: ModelFacade.getInstance())");
                                _builder_6.newLineIfNotEmpty();
                                _builder_6.append("    ");
                                _builder_6.append("}");
                                _builder_6.newLine();
                                _builder_6.append("}");
                                _builder_6.newLine();
                                _builder_6.newLine();
                              } else {
                                String _string_15 = ((MachineLearning)item_5).getType().toString();
                                boolean _equals_25 = Objects.equal(_string_15, "numData");
                                if (_equals_25) {
                                  {
                                    EList<UsecaseBodyElement> _usecaseBodyElement_2 = u.getUsecaseBodyElement();
                                    for(final UsecaseBodyElement element_10 : _usecaseBodyElement_2) {
                                      {
                                        if ((element_10 instanceof MachineLearning)) {
                                          _builder_6.append("import Foundation");
                                          _builder_6.newLine();
                                          _builder_6.append("import SwiftUI");
                                          _builder_6.newLine();
                                          _builder_6.newLine();
                                          _builder_6.append("struct ");
                                          _builder_6.append(screenName);
                                          _builder_6.append("Screen: View {");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("    ");
                                          _builder_6.append("@State var objectId: ");
                                          String _iDType_5 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList);
                                          _builder_6.append(_iDType_5, "    ");
                                          _builder_6.append(" = ");
                                          String _valueofDataType_11 = this._swiftClassifierElements.getValueofDataType(this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(entityName, idList), idList));
                                          _builder_6.append(_valueofDataType_11, "    ");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("    ");
                                          _builder_6.append("@ObservedObject var model : ModelFacade");
                                          _builder_6.newLine();
                                          _builder_6.append("    ");
                                          _builder_6.newLine();
                                          _builder_6.append("    ");
                                          _builder_6.append("@State var result = \"\"");
                                          _builder_6.newLine();
                                          _builder_6.newLine();
                                          _builder_6.append("    ");
                                          _builder_6.append("var body: some View {");
                                          _builder_6.newLine();
                                          _builder_6.append("  \t");
                                          _builder_6.append("NavigationView {");
                                          _builder_6.newLine();
                                          _builder_6.append("  \t\t");
                                          _builder_6.append("ScrollView {");
                                          _builder_6.newLine();
                                          _builder_6.append("        ");
                                          _builder_6.append("VStack {");
                                          _builder_6.newLine();
                                          _builder_6.append("             ");
                                          _builder_6.append("HStack (spacing: 20) {");
                                          _builder_6.newLine();
                                          _builder_6.append("             \t");
                                          _builder_6.append("Text(\"");
                                          _builder_6.append(id, "             \t");
                                          _builder_6.append(":\").bold()");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("             \t");
                                          _builder_6.append("Divider()");
                                          _builder_6.newLine();
                                          _builder_6.append("                ");
                                          _builder_6.append("Picker(\"Select a object\", selection: $objectId) {");
                                          _builder_6.newLine();
                                          _builder_6.append("                  ");
                                          _builder_6.append("ForEach(model.current");
                                          _builder_6.append(entityName, "                  ");
                                          _builder_6.append("s) { Text($0.id).tag($0.id) }");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("                ");
                                          _builder_6.append("}.pickerStyle(.menu)");
                                          _builder_6.newLine();
                                          _builder_6.append("             ");
                                          _builder_6.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                          _builder_6.newLine();
                                          _builder_6.append("                        ");
                                          _builder_6.newLine();
                                          _builder_6.append("             ");
                                          _builder_6.append("VStack (spacing: 20) {");
                                          _builder_6.newLine();
                                          _builder_6.append("             \t");
                                          _builder_6.append("Text(\"Result:\").bold()");
                                          _builder_6.newLine();
                                          _builder_6.append("                ");
                                          _builder_6.append("Text(\"\\(result)\")");
                                          _builder_6.newLine();
                                          _builder_6.append("             ");
                                          _builder_6.append("}.frame(width: 300, height: 60).border(Color.gray)");
                                          _builder_6.newLine();
                                          _builder_6.append("             ");
                                          _builder_6.newLine();
                                          _builder_6.append("             ");
                                          _builder_6.append("HStack (spacing: 20) {");
                                          _builder_6.newLine();
                                          _builder_6.append("                ");
                                          _builder_6.append("Button(action: { result = self.model.");
                                          String _name_26 = u.getName();
                                          _builder_6.append(_name_26, "                ");
                                          _builder_6.append("(x: objectId) } ) { Text(\"Classify\") }");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("\t\t\t\t");
                                          _builder_6.append("Button(action: {self.model.cancel");
                                          String _firstUpper_37 = StringExtensions.toFirstUpper(u.getName());
                                          _builder_6.append(_firstUpper_37, "\t\t\t\t");
                                          _builder_6.append("() } ) { Text(\"Cancel\") }");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("\t\t     ");
                                          _builder_6.append("}.buttonStyle(.bordered)");
                                          _builder_6.newLine();
                                          _builder_6.append("        ");
                                          _builder_6.append("}.onAppear(perform:");
                                          _builder_6.newLine();
                                          _builder_6.append("        \t");
                                          _builder_6.append("{ objectId = model.current");
                                          _builder_6.append(entityName, "        \t");
                                          _builder_6.append("?.");
                                          _builder_6.append(id, "        \t");
                                          _builder_6.append(" ?? \"id\" ");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("        \t  ");
                                          _builder_6.append("model.list");
                                          _builder_6.append(entityName, "        \t  ");
                                          _builder_6.append("()");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("        \t");
                                          _builder_6.append("})");
                                          _builder_6.newLine();
                                          _builder_6.append("        ");
                                          _builder_6.append("}.navigationTitle(\"");
                                          String _firstLower_3 = StringExtensions.toFirstLower(uscaseName);
                                          _builder_6.append(_firstLower_3, "        ");
                                          _builder_6.append("\")");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("      ");
                                          _builder_6.append("}");
                                          _builder_6.newLine();
                                          _builder_6.append("    ");
                                          _builder_6.append("}");
                                          _builder_6.newLine();
                                          _builder_6.append("}");
                                          _builder_6.newLine();
                                          _builder_6.newLine();
                                          _builder_6.append("struct ");
                                          _builder_6.append(screenName);
                                          _builder_6.append("Screen_Previews: PreviewProvider {");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("    ");
                                          _builder_6.append("static var previews: some View {");
                                          _builder_6.newLine();
                                          _builder_6.append("        ");
                                          _builder_6.append(screenName, "        ");
                                          _builder_6.append("Screen(model: ModelFacade.getInstance())");
                                          _builder_6.newLineIfNotEmpty();
                                          _builder_6.append("    ");
                                          _builder_6.append("}");
                                          _builder_6.newLine();
                                          _builder_6.append("}");
                                          _builder_6.newLine();
                                          _builder_6.newLine();
                                        }
                                      }
                                    }
                                  }
                                } else {
                                  String _string_16 = ((MachineLearning)item_5).getType().toString();
                                  boolean _equals_26 = Objects.equal(_string_16, "sensorData");
                                  if (_equals_26) {
                                    {
                                      EList<UsecaseBodyElement> _usecaseBodyElement_3 = u.getUsecaseBodyElement();
                                      for(final UsecaseBodyElement element_11 : _usecaseBodyElement_3) {
                                        {
                                          if ((element_11 instanceof MachineLearning)) {
                                            _builder_6.append("import SwiftUI");
                                            _builder_6.newLine();
                                            _builder_6.append("import CoreMotion");
                                            _builder_6.newLine();
                                            _builder_6.newLine();
                                            _builder_6.append("struct ");
                                            _builder_6.append(screenName);
                                            _builder_6.append("Screen: View {");
                                            _builder_6.newLineIfNotEmpty();
                                            _builder_6.append("    ");
                                            _builder_6.newLine();
                                            _builder_6.append("    ");
                                            _builder_6.append("@ObservedObject var model : ModelFacade");
                                            _builder_6.newLine();
                                            _builder_6.append("    ");
                                            _builder_6.newLine();
                                            _builder_6.append("    ");
                                            _builder_6.append("var body: some View {");
                                            _builder_6.newLine();
                                            _builder_6.append("\t  \t");
                                            _builder_6.append("NavigationView {");
                                            _builder_6.newLine();
                                            _builder_6.append("\t  \t\t");
                                            _builder_6.append("ScrollView {");
                                            _builder_6.newLine();
                                            _builder_6.append("        ");
                                            _builder_6.append("VStack{");
                                            _builder_6.newLine();
                                            {
                                              boolean _contains_8 = usecaseTask.contains("accelerometer");
                                              if (_contains_8) {
                                                _builder_6.append("        \tHStack (spacing: 20) {");
                                                _builder_6.newLineIfNotEmpty();
                                                _builder_6.append("            ");
                                                _builder_6.append("Text(\"Accelemeter:\").bold()");
                                                _builder_6.newLine();
                                                _builder_6.append("\t\t\t");
                                                _builder_6.append("VStack {");
                                                _builder_6.newLine();
                                                _builder_6.append("\t            ");
                                                _builder_6.append("Text(\"x: \\(model.xAccelerometer)\")");
                                                _builder_6.newLine();
                                                _builder_6.append("\t            ");
                                                _builder_6.append("Text(\"y: \\(model.yAccelerometer)\")");
                                                _builder_6.newLine();
                                                _builder_6.append("\t            ");
                                                _builder_6.append("Text(\"z: \\(model.zAccelerometer)\")");
                                                _builder_6.newLine();
                                                _builder_6.append("\t        ");
                                                _builder_6.append("}");
                                                _builder_6.newLine();
                                                _builder_6.append("            ");
                                                _builder_6.append("}.frame(width: 250, height: 90).border(Color.gray)");
                                                _builder_6.newLine();
                                                _builder_6.append("            ");
                                                _builder_6.newLine();
                                                _builder_6.append("            ");
                                                _builder_6.append("HStack (spacing: 20) {");
                                                _builder_6.newLine();
                                                _builder_6.append("                ");
                                                _builder_6.append("Text(\"Result:\").bold()");
                                                _builder_6.newLine();
                                                _builder_6.append("                ");
                                                _builder_6.append("Text(\"\\(model.resultAccelerometer)\")");
                                                _builder_6.newLine();
                                                _builder_6.append("            ");
                                                _builder_6.append("}.frame(width: 250, height: 60).border(Color.gray)");
                                                _builder_6.newLine();
                                                _builder_6.append("     ");
                                                _builder_6.newLine();
                                              }
                                            }
                                            _builder_6.newLine();
                                            _builder_6.append("        ");
                                            _builder_6.append("}.onAppear {");
                                            _builder_6.newLine();
                                            {
                                              boolean _contains_9 = this._swiftClassifierElements.getTask(u).contains("accelerometer");
                                              if (_contains_9) {
                                                _builder_6.append("\t            self.model.getAccelerometer");
                                                String _firstLower_4 = StringExtensions.toFirstLower(uscaseName);
                                                _builder_6.append(_firstLower_4);
                                                _builder_6.append("()");
                                                _builder_6.newLineIfNotEmpty();
                                              }
                                            }
                                            _builder_6.append("        ");
                                            _builder_6.append("}");
                                            _builder_6.newLine();
                                            _builder_6.append("       ");
                                            _builder_6.append("}.navigationTitle(\"");
                                            String _firstLower_5 = StringExtensions.toFirstLower(uscaseName);
                                            _builder_6.append(_firstLower_5, "       ");
                                            _builder_6.append("\")");
                                            _builder_6.newLineIfNotEmpty();
                                            _builder_6.append("      ");
                                            _builder_6.append("}");
                                            _builder_6.newLine();
                                            _builder_6.append("    ");
                                            _builder_6.append("}");
                                            _builder_6.newLine();
                                            _builder_6.append("}");
                                            _builder_6.newLine();
                                            _builder_6.newLine();
                                            _builder_6.append("struct ");
                                            _builder_6.append(screenName);
                                            _builder_6.append("Screen_Previews: PreviewProvider {");
                                            _builder_6.newLineIfNotEmpty();
                                            _builder_6.append("    ");
                                            _builder_6.append("static var previews: some View {");
                                            _builder_6.newLine();
                                            _builder_6.append("        ");
                                            _builder_6.append(screenName, "        ");
                                            _builder_6.append("Screen(model: ModelFacade.getInstance())");
                                            _builder_6.newLineIfNotEmpty();
                                            _builder_6.append("    ");
                                            _builder_6.append("}");
                                            _builder_6.newLine();
                                            _builder_6.append("}");
                                            _builder_6.newLine();
                                            _builder_6.newLine();
                                          }
                                        }
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                    _xifexpression_6 = _builder_6.toString();
                  } else {
                    String _xifexpression_7 = null;
                    if ((usecaseTask.contains("accelerometer") || usecaseTask.contains("step_counter"))) {
                      StringConcatenation _builder_7 = new StringConcatenation();
                      _builder_7.append("import SwiftUI");
                      _builder_7.newLine();
                      _builder_7.append("import CoreMotion");
                      _builder_7.newLine();
                      _builder_7.newLine();
                      _builder_7.append("struct ");
                      _builder_7.append(screenName);
                      _builder_7.append("Screen: View {");
                      _builder_7.newLineIfNotEmpty();
                      _builder_7.append("    ");
                      _builder_7.newLine();
                      _builder_7.append("    ");
                      _builder_7.append("@ObservedObject var model : ModelFacade");
                      _builder_7.newLine();
                      _builder_7.append("    ");
                      _builder_7.newLine();
                      _builder_7.append("    ");
                      _builder_7.append("var body: some View {");
                      _builder_7.newLine();
                      _builder_7.append("\t  \t");
                      _builder_7.append("NavigationView {");
                      _builder_7.newLine();
                      _builder_7.append("\t  \t\t");
                      _builder_7.append("ScrollView {");
                      _builder_7.newLine();
                      _builder_7.append("        ");
                      _builder_7.append("VStack{");
                      _builder_7.newLine();
                      {
                        boolean _contains_10 = usecaseTask.contains("accelerometer");
                        if (_contains_10) {
                          _builder_7.append("        \tHStack (spacing: 20) {");
                          _builder_7.newLineIfNotEmpty();
                          _builder_7.append("        \t");
                          _builder_7.append("Text(\"Accelerometer:\").bold()");
                          _builder_7.newLine();
                          _builder_7.append("\t\t\t");
                          _builder_7.append("VStack{");
                          _builder_7.newLine();
                          _builder_7.append("\t            ");
                          _builder_7.append("Text(\"x: \\(model.xAccelerometer)\")");
                          _builder_7.newLine();
                          _builder_7.append("\t            ");
                          _builder_7.append("Text(\"y: \\(model.yAccelerometer)\")");
                          _builder_7.newLine();
                          _builder_7.append("\t            ");
                          _builder_7.append("Text(\"z: \\(model.zAccelerometer)\")");
                          _builder_7.newLine();
                          _builder_7.append("\t        ");
                          _builder_7.append("}");
                          _builder_7.newLine();
                          _builder_7.append("            ");
                          _builder_7.append("}.frame(width: 300, height: 30).border(Color.gray)");
                          _builder_7.newLine();
                        } else {
                          boolean _contains_11 = usecaseTask.contains("step_counter");
                          if (_contains_11) {
                            _builder_7.append("                 HStack (spacing: 20) {");
                            _builder_7.newLineIfNotEmpty();
                            _builder_7.append("\t\t\t\t\t ");
                            _builder_7.append("Text(\"Number of steps:\").bold()");
                            _builder_7.newLine();
                            _builder_7.append("\t\t             ");
                            _builder_7.append("Text(\"\\(model.resultStepCounter)\")");
                            _builder_7.newLine();
                            _builder_7.append("\t\t         ");
                            _builder_7.append("}.frame(width: 300, height: 30).border(Color.gray)       ");
                            _builder_7.newLine();
                          }
                        }
                      }
                      _builder_7.newLine();
                      _builder_7.append("        ");
                      _builder_7.append("}.onAppear {");
                      _builder_7.newLine();
                      {
                        boolean _contains_12 = usecaseTask.contains("accelerometer");
                        if (_contains_12) {
                          _builder_7.append("\t            self.model.getAccelerometer()");
                          _builder_7.newLineIfNotEmpty();
                        } else {
                          boolean _contains_13 = usecaseTask.contains("step_counter");
                          if (_contains_13) {
                            _builder_7.append("\t            self.model.getStepCounter()");
                            _builder_7.newLineIfNotEmpty();
                          }
                        }
                      }
                      _builder_7.append("        ");
                      _builder_7.append("}");
                      _builder_7.newLine();
                      _builder_7.append("\t  ");
                      _builder_7.append("}.navigationTitle(\"");
                      String _name_27 = u.getName();
                      _builder_7.append(_name_27, "\t  ");
                      _builder_7.append("\")");
                      _builder_7.newLineIfNotEmpty();
                      _builder_7.append("\t");
                      _builder_7.append("}");
                      _builder_7.newLine();
                      _builder_7.append("  ");
                      _builder_7.append("}");
                      _builder_7.newLine();
                      _builder_7.append("}");
                      _builder_7.newLine();
                      _builder_7.newLine();
                      _builder_7.append("struct ");
                      _builder_7.append(screenName);
                      _builder_7.append("Screen_Previews: PreviewProvider {");
                      _builder_7.newLineIfNotEmpty();
                      _builder_7.append("    ");
                      _builder_7.append("static var previews: some View {");
                      _builder_7.newLine();
                      _builder_7.append("        ");
                      _builder_7.append(screenName, "        ");
                      _builder_7.append("Screen(model: ModelFacade.getInstance())");
                      _builder_7.newLineIfNotEmpty();
                      _builder_7.append("    ");
                      _builder_7.append("}");
                      _builder_7.newLine();
                      _builder_7.append("}");
                      _builder_7.newLine();
                      _builder_7.newLine();
                      _xifexpression_7 = _builder_7.toString();
                    } else {
                      String _xifexpression_8 = null;
                      boolean _contains_14 = usecaseTask.contains("circleProgressBar");
                      if (_contains_14) {
                        StringConcatenation _builder_8 = new StringConcatenation();
                        _builder_8.append("import SwiftUI");
                        _builder_8.newLine();
                        _builder_8.newLine();
                        _builder_8.append("struct ");
                        _builder_8.append(screenName);
                        _builder_8.append("Screen: View {");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("    ");
                        _builder_8.append("@ObservedObject var model : ModelFacade");
                        _builder_8.newLine();
                        _builder_8.append("    ");
                        _builder_8.newLine();
                        _builder_8.append("\t");
                        _builder_8.append("@State var ");
                        String _name_28 = u.getName();
                        _builder_8.append(_name_28, "\t");
                        _builder_8.append("Bean : ");
                        String _firstUpper_38 = StringExtensions.toFirstUpper(u.getName());
                        _builder_8.append(_firstUpper_38, "\t");
                        _builder_8.append("VO = ");
                        String _firstUpper_39 = StringExtensions.toFirstUpper(u.getName());
                        _builder_8.append(_firstUpper_39, "\t");
                        _builder_8.append("VO()");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("\t");
                        _builder_8.append("@State var ");
                        String _name_29 = u.getName();
                        _builder_8.append(_name_29, "\t");
                        _builder_8.append("Result ");
                        {
                          Type _type = u.getType();
                          boolean _tripleNotEquals = (_type != null);
                          if (_tripleNotEquals) {
                            _builder_8.append(": ");
                            Object _get_12 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                            _builder_8.append(_get_12, "\t");
                            _builder_8.append(" = ");
                            String _valueofDataType_12 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString());
                            _builder_8.append(_valueofDataType_12, "\t");
                          }
                        }
                        _builder_8.newLineIfNotEmpty();
                        {
                          EList<UsecaseBodyElement> _usecaseBodyElement_4 = u.getUsecaseBodyElement();
                          for(final UsecaseBodyElement element_12 : _usecaseBodyElement_4) {
                            _builder_8.append(" ");
                            {
                              if ((element_12 instanceof ExtendedBy)) {
                                {
                                  if (extendedBy = (!extendedBy)) {
                                    _builder_8.append("\t\t@State var ");
                                    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_12).getExtendby()).getLastSegment();
                                    _builder_8.append(_lastSegment);
                                    _builder_8.append("Bean : ");
                                    String _lastSegment_1 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_12).getExtendby()).getLastSegment();
                                    _builder_8.append(_lastSegment_1);
                                    _builder_8.append("VO = ");
                                    String _lastSegment_2 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_12).getExtendby()).getLastSegment();
                                    _builder_8.append(_lastSegment_2);
                                    _builder_8.append("VO()");
                                    _builder_8.newLineIfNotEmpty();
                                    _builder_8.append("\t");
                                    _builder_8.append("@State var ");
                                    String _lastSegment_3 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_12).getExtendby()).getLastSegment();
                                    _builder_8.append(_lastSegment_3, "\t");
                                    _builder_8.append("Result ");
                                    {
                                      Type _type_1 = u.getType();
                                      boolean _tripleNotEquals_1 = (_type_1 != null);
                                      if (_tripleNotEquals_1) {
                                        _builder_8.append(": ");
                                        Object _get_13 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                                        _builder_8.append(_get_13, "\t");
                                        _builder_8.append(" = ");
                                        String _valueofDataType_13 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString());
                                        _builder_8.append(_valueofDataType_13, "\t");
                                      }
                                    }
                                    _builder_8.newLineIfNotEmpty();
                                  }
                                }
                              }
                            }
                          }
                        }
                        _builder_8.append("    \t    ");
                        _builder_8.newLine();
                        _builder_8.append("    ");
                        _builder_8.append("var body: some View {");
                        _builder_8.newLine();
                        _builder_8.append("\t  \t");
                        _builder_8.append("NavigationView {");
                        _builder_8.newLine();
                        _builder_8.append("\t  \t\t");
                        _builder_8.append("ScrollView {");
                        _builder_8.newLine();
                        _builder_8.append("\t\t");
                        _builder_8.append("VStack {");
                        _builder_8.newLine();
                        _builder_8.append("                   ");
                        _builder_8.newLine();
                        {
                          EList<ParameterDeclaration> _params_10 = u.getParams();
                          for(final ParameterDeclaration element_13 : _params_10) {
                            {
                              if ((element_13 instanceof ParameterDeclaration)) {
                                {
                                  Type _type_2 = element_13.getType();
                                  if ((_type_2 instanceof DataType)) {
                                    _builder_8.append("\t       HStack(spacing: 20) {");
                                    _builder_8.newLineIfNotEmpty();
                                    _builder_8.append("\t          ");
                                    _builder_8.append("Text(\"");
                                    String _firstUpper_40 = StringExtensions.toFirstUpper(element_13.getName());
                                    _builder_8.append(_firstUpper_40, "\t          ");
                                    _builder_8.append(":\").bold()");
                                    _builder_8.newLineIfNotEmpty();
                                    {
                                      if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_13.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_13.getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_13.getType()).toString(), "Int"))) {
                                        _builder_8.append("\t          TextField(\"");
                                        String _firstUpper_41 = StringExtensions.toFirstUpper(element_13.getName());
                                        _builder_8.append(_firstUpper_41);
                                        _builder_8.append(":\", value: $");
                                        String _name_30 = u.getName();
                                        _builder_8.append(_name_30);
                                        _builder_8.append("Bean.");
                                        String _firstLower_6 = StringExtensions.toFirstLower(element_13.getName());
                                        _builder_8.append(_firstLower_6);
                                        _builder_8.append(", format: .number).textFieldStyle(RoundedBorderTextFieldStyle())");
                                        _builder_8.newLineIfNotEmpty();
                                        _builder_8.append("\t                  ");
                                        _builder_8.append(".keyboardType(.decimalPad)");
                                        _builder_8.newLine();
                                        _builder_8.append("\t          ");
                                        _builder_8.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_8.newLine();
                                      } else {
                                        _builder_8.append("\t\t  TextField(\"");
                                        String _firstUpper_42 = StringExtensions.toFirstUpper(element_13.getName());
                                        _builder_8.append(_firstUpper_42);
                                        _builder_8.append("\", text: $");
                                        String _name_31 = u.getName();
                                        _builder_8.append(_name_31);
                                        _builder_8.append("Bean.");
                                        String _firstLower_7 = StringExtensions.toFirstLower(element_13.getName());
                                        _builder_8.append(_firstLower_7);
                                        _builder_8.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                                        _builder_8.newLineIfNotEmpty();
                                        _builder_8.append("\t          ");
                                        _builder_8.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_8.newLine();
                                      }
                                    }
                                  } else {
                                    Classifier _ref = element_13.getType().getRef();
                                    if ((_ref instanceof Enumeration)) {
                                      _builder_8.append("\t\t       HStack (spacing: 20) {");
                                      _builder_8.newLineIfNotEmpty();
                                      _builder_8.append("\t\t\t  ");
                                      _builder_8.append("Text(\"");
                                      String _firstUpper_43 = StringExtensions.toFirstUpper(element_13.getName());
                                      _builder_8.append(_firstUpper_43, "\t\t\t  ");
                                      _builder_8.append(":\").bold()");
                                      _builder_8.newLineIfNotEmpty();
                                      _builder_8.append("\t\t\t  ");
                                      _builder_8.append("Divider()");
                                      _builder_8.newLine();
                                      _builder_8.append("\t\t\t  ");
                                      _builder_8.append("Picker(\"");
                                      String _firstUpper_44 = StringExtensions.toFirstUpper(element_13.getName());
                                      _builder_8.append(_firstUpper_44, "\t\t\t  ");
                                      _builder_8.append("\", selection: $");
                                      String _name_32 = u.getName();
                                      _builder_8.append(_name_32, "\t\t\t  ");
                                      _builder_8.append("Bean.");
                                      String _firstLower_8 = StringExtensions.toFirstLower(element_13.getName());
                                      _builder_8.append(_firstLower_8, "\t\t\t  ");
                                      _builder_8.append(") {");
                                      _builder_8.newLineIfNotEmpty();
                                      _builder_8.append("\t\t\t  \t");
                                      _builder_8.append("ForEach( ");
                                      Object _get_14 = this._mobileExpressionsInterpreterSwift.get(element_13.getType().getRef());
                                      _builder_8.append(_get_14, "\t\t\t  \t");
                                      _builder_8.append(".allCases, id:\\.self) { item in");
                                      _builder_8.newLineIfNotEmpty();
                                      _builder_8.append("\t\t\t  \t\t");
                                      _builder_8.append("Text(\"\\(item.rawValue)\").tag(item.rawValue)");
                                      _builder_8.newLine();
                                      _builder_8.append("\t\t\t  \t");
                                      _builder_8.append("}");
                                      _builder_8.newLine();
                                      _builder_8.append("\t\t\t  ");
                                      _builder_8.append("}.pickerStyle(.menu)");
                                      _builder_8.newLine();
                                      _builder_8.append("\t\t      ");
                                      _builder_8.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                      _builder_8.newLine();
                                    } else {
                                      Classifier _ref_1 = element_13.getType().getRef();
                                      if ((_ref_1 instanceof org.xtext.example.mobile.Class)) {
                                        _builder_8.append("\t\t       HStack (spacing: 20) {");
                                        _builder_8.newLineIfNotEmpty();
                                        _builder_8.append("\t\t       ");
                                        _builder_8.append("Text(\"");
                                        String _firstUpper_45 = StringExtensions.toFirstUpper(element_13.getName());
                                        _builder_8.append(_firstUpper_45, "\t\t       ");
                                        _builder_8.append(":\").bold()");
                                        _builder_8.newLineIfNotEmpty();
                                        _builder_8.append("\t\t       ");
                                        _builder_8.append("Divider()");
                                        _builder_8.newLine();
                                        _builder_8.append("\t\t       ");
                                        _builder_8.append("Picker(\"");
                                        String _firstUpper_46 = StringExtensions.toFirstUpper(element_13.getName());
                                        _builder_8.append(_firstUpper_46, "\t\t       ");
                                        _builder_8.append("\", selection: $");
                                        String _name_33 = u.getName();
                                        _builder_8.append(_name_33, "\t\t       ");
                                        _builder_8.append("Bean.");
                                        String _firstLower_9 = StringExtensions.toFirstLower(element_13.getName());
                                        _builder_8.append(_firstLower_9, "\t\t       ");
                                        _builder_8.append(") { ForEach(model.current");
                                        String _lastSegment_4 = this._iQualifiedNameProvider.getFullyQualifiedName(element_13.getType().getRef()).getLastSegment();
                                        _builder_8.append(_lastSegment_4, "\t\t       ");
                                        _builder_8.append("s) { Text($0.");
                                        String _iD_8 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(element_13.getType().getRef()).getLastSegment(), idList);
                                        _builder_8.append(_iD_8, "\t\t       ");
                                        _builder_8.append(").tag($0.");
                                        String _iD_9 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(element_13.getType().getRef()).getLastSegment(), idList);
                                        _builder_8.append(_iD_9, "\t\t       ");
                                        _builder_8.append(") } ");
                                        _builder_8.newLineIfNotEmpty();
                                        _builder_8.append("\t\t       ");
                                        _builder_8.append("}.pickerStyle(.menu)");
                                        _builder_8.newLine();
                                        _builder_8.append("\t\t       ");
                                        _builder_8.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_8.newLine();
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                        _builder_8.append("\t       ");
                        _builder_8.append("HStack (spacing: 20){");
                        _builder_8.newLine();
                        _builder_8.append("\t           ");
                        _builder_8.append("Text(\"Result:\").bold()");
                        _builder_8.newLine();
                        _builder_8.append("\t           ");
                        _builder_8.append("Text(String(");
                        {
                          if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Float"))) {
                            _builder_8.append("format: \"%.2f\", ");
                          }
                        }
                        String _name_34 = u.getName();
                        _builder_8.append(_name_34, "\t           ");
                        _builder_8.append("Result))");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("\t       ");
                        _builder_8.append("}.frame(width: 300, height: 60).border(Color.gray)");
                        _builder_8.newLine();
                        _builder_8.append("\t                    ");
                        _builder_8.newLine();
                        _builder_8.append("\t");
                        _builder_8.append("HStack (spacing: 20){");
                        _builder_8.newLine();
                        _builder_8.append("\t           ");
                        _builder_8.append("Button(action: { ");
                        String _name_35 = u.getName();
                        _builder_8.append(_name_35, "\t           ");
                        _builder_8.append("Result = self.model.");
                        String _firstLower_10 = StringExtensions.toFirstLower(u.getName());
                        _builder_8.append(_firstLower_10, "\t           ");
                        _builder_8.append("(x: ");
                        String _name_36 = u.getName();
                        _builder_8.append(_name_36, "\t           ");
                        _builder_8.append("Bean");
                        {
                          EList<ParameterDeclaration> _params_11 = u.getParams();
                          for(final ParameterDeclaration par_1 : _params_11) {
                            {
                              Type _type_3 = par_1.getType();
                              if ((_type_3 instanceof DataType)) {
                                _builder_8.append(", ");
                                String _name_37 = par_1.getName();
                                _builder_8.append(_name_37, "\t           ");
                                _builder_8.append(": ");
                                String _name_38 = u.getName();
                                _builder_8.append(_name_38, "\t           ");
                                _builder_8.append("Bean.");
                                String _name_39 = par_1.getName();
                                _builder_8.append(_name_39, "\t           ");
                              }
                            }
                          }
                        }
                        _builder_8.append(") }) { Text(\"OK\")}");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("\t                        ");
                        _builder_8.newLine();
                        _builder_8.append("\t           ");
                        _builder_8.append("Button(action: { self.model.cancel");
                        String _firstUpper_47 = StringExtensions.toFirstUpper(u.getName());
                        _builder_8.append(_firstUpper_47, "\t           ");
                        _builder_8.append("() }) { Text(\"Cancel\") }");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("\t       ");
                        _builder_8.append("}.buttonStyle(.bordered)");
                        _builder_8.newLine();
                        _builder_8.append("\t       ");
                        _builder_8.newLine();
                        _builder_8.append("            ");
                        _builder_8.append("ZStack  (alignment: .center) {");
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.append("Circle()");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append(".stroke(lineWidth: 20.0)");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append(".opacity(0.3)");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append(".foregroundColor(Color.green)");
                        _builder_8.newLine();
                        _builder_8.append("               ");
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.append("Circle()");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append(".trim(from: 0.0, to:  ");
                        String _name_40 = u.getName();
                        _builder_8.append(_name_40, "                    ");
                        _builder_8.append("Result/100)");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("                    ");
                        _builder_8.append(".stroke(style: StrokeStyle(lineWidth: 20.0, lineCap: .round, lineJoin: .round))");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append(".foregroundColor(Color.green)");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append(".rotationEffect(Angle(degrees: 270.0))");
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.append("if ( ");
                        String _name_41 = u.getName();
                        _builder_8.append(_name_41, "                ");
                        _builder_8.append("Result/100 > 1.0) {");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("                    ");
                        _builder_8.append("Circle()");
                        _builder_8.newLine();
                        _builder_8.append("                        ");
                        _builder_8.append(".trim(from: 0, to: ");
                        String _name_42 = u.getName();
                        _builder_8.append(_name_42, "                        ");
                        _builder_8.append("Result/100 - floor( ");
                        String _name_43 = u.getName();
                        _builder_8.append(_name_43, "                        ");
                        _builder_8.append("Result/100))");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("                        ");
                        _builder_8.append(".stroke(");
                        _builder_8.newLine();
                        _builder_8.append("                            ");
                        _builder_8.append("Color.red,");
                        _builder_8.newLine();
                        _builder_8.append("                            ");
                        _builder_8.append("style: StrokeStyle(lineWidth: 20, lineCap: .round))");
                        _builder_8.newLine();
                        _builder_8.append("                        ");
                        _builder_8.append(".rotationEffect (Angle (degrees: -90))");
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.append("VStack{");
                        _builder_8.newLine();
                        _builder_8.append("                    ");
                        _builder_8.append("Text(String(format: \"%.0f %%\", ");
                        String _name_44 = u.getName();
                        _builder_8.append(_name_44, "                    ");
                        _builder_8.append("Result))");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("                        ");
                        _builder_8.append(".font(.largeTitle)");
                        _builder_8.newLine();
                        _builder_8.append("                        ");
                        _builder_8.append(".bold()");
                        _builder_8.newLine();
                        _builder_8.append("                ");
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.append("            ");
                        _builder_8.append("}//z");
                        _builder_8.newLine();
                        _builder_8.append("            ");
                        _builder_8.append(".frame(width: 150.0, height: 150.0)");
                        _builder_8.newLine();
                        _builder_8.append("            ");
                        _builder_8.append(".padding(40.0)");
                        _builder_8.newLine();
                        _builder_8.append("        ");
                        _builder_8.append("}//v");
                        _builder_8.newLine();
                        _builder_8.append("\t\t");
                        _builder_8.append(".onAppear() {");
                        _builder_8.newLine();
                        {
                          EList<ParameterDeclaration> _params_12 = u.getParams();
                          for(final ParameterDeclaration par_2 : _params_12) {
                            {
                              if (((par_2.getType().getRef() != null) && (par_2.getType().getRef() instanceof org.xtext.example.mobile.Class))) {
                                _builder_8.append("\t        model.load");
                                Object _get_15 = this._mobileExpressionsInterpreterSwift.get(par_2.getType().getRef());
                                _builder_8.append(_get_15);
                                _builder_8.append("()");
                                _builder_8.newLineIfNotEmpty();
                                _builder_8.append("\t\t\t");
                                String _name_45 = u.getName();
                                _builder_8.append(_name_45, "\t\t\t");
                                _builder_8.append("Bean.");
                                String _firstLower_11 = StringExtensions.toFirstLower(par_2.getName());
                                _builder_8.append(_firstLower_11, "\t\t\t");
                                _builder_8.append(" = model.current");
                                Object _get_16 = this._mobileExpressionsInterpreterSwift.get(par_2.getType().getRef());
                                _builder_8.append(_get_16, "\t\t\t");
                                _builder_8.append("?.");
                                String _iD_10 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(par_2.getType().getRef()).getLastSegment(), idList);
                                _builder_8.append(_iD_10, "\t\t\t");
                                _builder_8.append(" ?? \"");
                                String _iD_11 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(par_2.getType().getRef()).getLastSegment(), idList);
                                _builder_8.append(_iD_11, "\t\t\t");
                                _builder_8.append("\"");
                                _builder_8.newLineIfNotEmpty();
                              }
                            }
                          }
                        }
                        _builder_8.append("\t\t");
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.append("        ");
                        _builder_8.append("}.navigationTitle(\"");
                        String _name_46 = u.getName();
                        _builder_8.append(_name_46, "        ");
                        _builder_8.append("\")");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("      ");
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.append("    ");
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.newLine();
                        _builder_8.append("struct ");
                        _builder_8.append(screenName);
                        _builder_8.append("Screen_Previews: PreviewProvider {");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("    ");
                        _builder_8.append("static var previews: some View {");
                        _builder_8.newLine();
                        _builder_8.append("        ");
                        _builder_8.append(screenName, "        ");
                        _builder_8.append("Screen(model: ModelFacade.getInstance())");
                        _builder_8.newLineIfNotEmpty();
                        _builder_8.append("    ");
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.append("}");
                        _builder_8.newLine();
                        _builder_8.newLine();
                        _xifexpression_8 = _builder_8.toString();
                      } else {
                        StringConcatenation _builder_9 = new StringConcatenation();
                        _builder_9.append("import SwiftUI");
                        _builder_9.newLine();
                        _builder_9.newLine();
                        _builder_9.append("struct ");
                        _builder_9.append(screenName);
                        _builder_9.append("Screen: View {");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("\t");
                        _builder_9.newLine();
                        _builder_9.append("\t");
                        _builder_9.append("@State var ");
                        String _name_47 = u.getName();
                        _builder_9.append(_name_47, "\t");
                        _builder_9.append("Bean : ");
                        String _firstUpper_48 = StringExtensions.toFirstUpper(u.getName());
                        _builder_9.append(_firstUpper_48, "\t");
                        _builder_9.append("VO = ");
                        String _firstUpper_49 = StringExtensions.toFirstUpper(u.getName());
                        _builder_9.append(_firstUpper_49, "\t");
                        _builder_9.append("VO()");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("\t");
                        _builder_9.append("@State var ");
                        String _name_48 = u.getName();
                        _builder_9.append(_name_48, "\t");
                        _builder_9.append("Result ");
                        {
                          Type _type_4 = u.getType();
                          boolean _tripleNotEquals_2 = (_type_4 != null);
                          if (_tripleNotEquals_2) {
                            _builder_9.append(": ");
                            Object _get_17 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                            _builder_9.append(_get_17, "\t");
                            _builder_9.append(" = ");
                            String _valueofDataType_14 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString());
                            _builder_9.append(_valueofDataType_14, "\t");
                          }
                        }
                        _builder_9.newLineIfNotEmpty();
                        {
                          EList<UsecaseBodyElement> _usecaseBodyElement_5 = u.getUsecaseBodyElement();
                          for(final UsecaseBodyElement element_14 : _usecaseBodyElement_5) {
                            {
                              if ((element_14 instanceof ExtendedBy)) {
                                {
                                  if (extendedBy = (!extendedBy)) {
                                    _builder_9.append("\t\t@State var ");
                                    String _lastSegment_5 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_14).getExtendby()).getLastSegment();
                                    _builder_9.append(_lastSegment_5);
                                    _builder_9.append("Bean : ");
                                    String _lastSegment_6 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_14).getExtendby()).getLastSegment();
                                    _builder_9.append(_lastSegment_6);
                                    _builder_9.append("VO = ");
                                    String _lastSegment_7 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_14).getExtendby()).getLastSegment();
                                    _builder_9.append(_lastSegment_7);
                                    _builder_9.append("VO()");
                                    _builder_9.newLineIfNotEmpty();
                                    _builder_9.append("\t");
                                    _builder_9.append("@State var ");
                                    String _lastSegment_8 = this._iQualifiedNameProvider.getFullyQualifiedName(((ExtendedBy)element_14).getExtendby()).getLastSegment();
                                    _builder_9.append(_lastSegment_8, "\t");
                                    _builder_9.append("Result ");
                                    {
                                      Type _type_5 = u.getType();
                                      boolean _tripleNotEquals_3 = (_type_5 != null);
                                      if (_tripleNotEquals_3) {
                                        _builder_9.append(": ");
                                        Object _get_18 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                                        _builder_9.append(_get_18, "\t");
                                        _builder_9.append(" = ");
                                        String _valueofDataType_15 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString());
                                        _builder_9.append(_valueofDataType_15, "\t");
                                      }
                                    }
                                    _builder_9.newLineIfNotEmpty();
                                  }
                                }
                              }
                            }
                          }
                        }
                        _builder_9.append("\t");
                        _builder_9.newLine();
                        {
                          int _length_16 = ((Object[])Conversions.unwrapArray(u.getUsecaseBodyElement(), Object.class)).length;
                          int _minus_10 = (_length_16 - 1);
                          IntegerRange _upTo_12 = new IntegerRange(0, _minus_10);
                          for(final Integer i_7 : _upTo_12) {
                            {
                              UsecaseBodyElement _get_19 = u.getUsecaseBodyElement().get((i_7).intValue());
                              if ((_get_19 instanceof Precondition)) {
                                _builder_9.append("\t\t@State var isShowingAlert");
                                _builder_9.append(i_7);
                                _builder_9.append(" = false");
                              }
                            }
                            _builder_9.newLineIfNotEmpty();
                          }
                        }
                        _builder_9.append("\t");
                        _builder_9.append("@ObservedObject var model : ModelFacade");
                        _builder_9.newLine();
                        _builder_9.append("\t");
                        _builder_9.newLine();
                        _builder_9.append("\t");
                        _builder_9.append("var body: some View {");
                        _builder_9.newLine();
                        _builder_9.append("\t  \t");
                        _builder_9.append("NavigationView {");
                        _builder_9.newLine();
                        _builder_9.append("\t  \t\t");
                        _builder_9.append("ScrollView {");
                        _builder_9.newLine();
                        _builder_9.append("\t\t");
                        _builder_9.append("VStack {");
                        _builder_9.newLine();
                        _builder_9.append("                   ");
                        _builder_9.newLine();
                        {
                          EList<ParameterDeclaration> _params_13 = u.getParams();
                          for(final ParameterDeclaration element_15 : _params_13) {
                            {
                              if ((element_15 instanceof ParameterDeclaration)) {
                                {
                                  Type _type_6 = element_15.getType();
                                  if ((_type_6 instanceof DataType)) {
                                    _builder_9.append("\t       HStack (spacing: 20) {");
                                    _builder_9.newLineIfNotEmpty();
                                    _builder_9.append("\t          ");
                                    _builder_9.append("Text(\"");
                                    String _firstUpper_50 = StringExtensions.toFirstUpper(element_15.getName());
                                    _builder_9.append(_firstUpper_50, "\t          ");
                                    _builder_9.append(":\").bold()");
                                    _builder_9.newLineIfNotEmpty();
                                    {
                                      if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_15.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_15.getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element_15.getType()).toString(), "Int"))) {
                                        _builder_9.append("\t          TextField(\"");
                                        String _firstUpper_51 = StringExtensions.toFirstUpper(element_15.getName());
                                        _builder_9.append(_firstUpper_51);
                                        _builder_9.append(":\", value: $");
                                        String _name_49 = u.getName();
                                        _builder_9.append(_name_49);
                                        _builder_9.append("Bean.");
                                        String _firstLower_12 = StringExtensions.toFirstLower(element_15.getName());
                                        _builder_9.append(_firstLower_12);
                                        _builder_9.append(", format: .number).textFieldStyle(RoundedBorderTextFieldStyle())");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t                  ");
                                        _builder_9.append(".keyboardType(.decimalPad)");
                                        _builder_9.newLine();
                                        _builder_9.append("\t          ");
                                        _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_9.newLine();
                                      } else {
                                        _builder_9.append("\t\t  TextField(\"");
                                        String _firstUpper_52 = StringExtensions.toFirstUpper(element_15.getName());
                                        _builder_9.append(_firstUpper_52);
                                        _builder_9.append("\", text: $");
                                        String _name_50 = u.getName();
                                        _builder_9.append(_name_50);
                                        _builder_9.append("Bean.");
                                        String _firstLower_13 = StringExtensions.toFirstLower(element_15.getName());
                                        _builder_9.append(_firstLower_13);
                                        _builder_9.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t          ");
                                        _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_9.newLine();
                                      }
                                    }
                                  } else {
                                    Classifier _ref_2 = element_15.getType().getRef();
                                    if ((_ref_2 instanceof Enumeration)) {
                                      _builder_9.append("\t\t       HStack (spacing: 20) {");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("Text(\"");
                                      String _firstUpper_53 = StringExtensions.toFirstUpper(element_15.getName());
                                      _builder_9.append(_firstUpper_53, "\t\t\t  ");
                                      _builder_9.append(":\").bold()");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("Divider()");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("Picker(\"");
                                      String _firstUpper_54 = StringExtensions.toFirstUpper(element_15.getName());
                                      _builder_9.append(_firstUpper_54, "\t\t\t  ");
                                      _builder_9.append("\", selection: $");
                                      String _name_51 = u.getName();
                                      _builder_9.append(_name_51, "\t\t\t  ");
                                      _builder_9.append("Bean.");
                                      String _firstLower_14 = StringExtensions.toFirstLower(element_15.getName());
                                      _builder_9.append(_firstLower_14, "\t\t\t  ");
                                      _builder_9.append(") {");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  \t");
                                      _builder_9.append("ForEach( ");
                                      Object _get_20 = this._mobileExpressionsInterpreterSwift.get(element_15.getType().getRef());
                                      _builder_9.append(_get_20, "\t\t\t  \t");
                                      _builder_9.append(".allCases, id:\\.self) { item in");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  \t\t");
                                      _builder_9.append("Text(\"\\(item.rawValue)\").tag(item.rawValue)");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t\t  \t");
                                      _builder_9.append("}                       ");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("}.pickerStyle(.menu)");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t       ");
                                      _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                      _builder_9.newLine();
                                    } else {
                                      Classifier _ref_3 = element_15.getType().getRef();
                                      if ((_ref_3 instanceof org.xtext.example.mobile.Class)) {
                                        _builder_9.append("\t\t       HStack (spacing: 20) {");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("Text(\"");
                                        String _firstUpper_55 = StringExtensions.toFirstUpper(element_15.getName());
                                        _builder_9.append(_firstUpper_55, "\t\t       ");
                                        _builder_9.append(":\").bold()");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("Divider()");
                                        _builder_9.newLine();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("Picker(\"");
                                        String _firstUpper_56 = StringExtensions.toFirstUpper(element_15.getName());
                                        _builder_9.append(_firstUpper_56, "\t\t       ");
                                        _builder_9.append("\", selection: $");
                                        String _name_52 = u.getName();
                                        _builder_9.append(_name_52, "\t\t       ");
                                        _builder_9.append("Bean.");
                                        String _firstLower_15 = StringExtensions.toFirstLower(element_15.getName());
                                        _builder_9.append(_firstLower_15, "\t\t       ");
                                        _builder_9.append(") { ForEach(model.current");
                                        String _lastSegment_9 = this._iQualifiedNameProvider.getFullyQualifiedName(element_15.getType().getRef()).getLastSegment();
                                        _builder_9.append(_lastSegment_9, "\t\t       ");
                                        _builder_9.append("s) { Text($0.");
                                        String _iD_12 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(element_15.getType().getRef()).getLastSegment(), idList);
                                        _builder_9.append(_iD_12, "\t\t       ");
                                        _builder_9.append(").tag($0.");
                                        String _iD_13 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(element_15.getType().getRef()).getLastSegment(), idList);
                                        _builder_9.append(_iD_13, "\t\t       ");
                                        _builder_9.append(") } ");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("}.pickerStyle(.menu)");
                                        _builder_9.newLine();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_9.newLine();
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                        {
                          EList<UsecaseBodyElement> _usecaseBodyElement_6 = u.getUsecaseBodyElement();
                          for(final UsecaseBodyElement element_16 : _usecaseBodyElement_6) {
                            {
                              if ((element_16 instanceof Parameter)) {
                                {
                                  Type _type_7 = ((Parameter)element_16).getType();
                                  if ((_type_7 instanceof DataType)) {
                                    _builder_9.append("\t       HStack (spacing: 20) {");
                                    _builder_9.newLineIfNotEmpty();
                                    _builder_9.append("\t          ");
                                    _builder_9.append("Text(\"");
                                    String _firstUpper_57 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                    _builder_9.append(_firstUpper_57, "\t          ");
                                    _builder_9.append(":\").bold()");
                                    _builder_9.newLineIfNotEmpty();
                                    {
                                      if (((Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)element_16).getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)element_16).getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)element_16).getType()).toString(), "Int"))) {
                                        _builder_9.append("\t          TextField(\"");
                                        String _firstUpper_58 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                        _builder_9.append(_firstUpper_58);
                                        _builder_9.append(":\", value: $");
                                        String _name_53 = u.getName();
                                        _builder_9.append(_name_53);
                                        _builder_9.append("Bean.");
                                        String _firstLower_16 = StringExtensions.toFirstLower(((Parameter)element_16).getName());
                                        _builder_9.append(_firstLower_16);
                                        _builder_9.append(", format: .number).textFieldStyle(RoundedBorderTextFieldStyle())");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t                  ");
                                        _builder_9.append(".keyboardType(.decimalPad)");
                                        _builder_9.newLine();
                                        _builder_9.append("\t          ");
                                        _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_9.newLine();
                                      } else {
                                        _builder_9.append("\t\t  TextField(\"");
                                        String _firstUpper_59 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                        _builder_9.append(_firstUpper_59);
                                        _builder_9.append("\", text: $");
                                        String _name_54 = u.getName();
                                        _builder_9.append(_name_54);
                                        _builder_9.append("Bean.");
                                        String _firstLower_17 = StringExtensions.toFirstLower(((Parameter)element_16).getName());
                                        _builder_9.append(_firstLower_17);
                                        _builder_9.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t          ");
                                        _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_9.newLine();
                                      }
                                    }
                                  } else {
                                    Classifier _ref_4 = ((Parameter)element_16).getType().getRef();
                                    if ((_ref_4 instanceof Enumeration)) {
                                      _builder_9.append("\t\t       HStack (spacing: 20) {");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("Text(\"");
                                      String _firstUpper_60 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                      _builder_9.append(_firstUpper_60, "\t\t\t  ");
                                      _builder_9.append(":\").bold()");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("Divider()");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("Picker(\"");
                                      String _firstUpper_61 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                      _builder_9.append(_firstUpper_61, "\t\t\t  ");
                                      _builder_9.append("\", selection: $");
                                      String _name_55 = u.getName();
                                      _builder_9.append(_name_55, "\t\t\t  ");
                                      _builder_9.append("Bean.");
                                      String _firstLower_18 = StringExtensions.toFirstLower(((Parameter)element_16).getName());
                                      _builder_9.append(_firstLower_18, "\t\t\t  ");
                                      _builder_9.append(") {");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  \t");
                                      _builder_9.append("ForEach( ");
                                      Object _get_21 = this._mobileExpressionsInterpreterSwift.get(((Parameter)element_16).getType().getRef());
                                      _builder_9.append(_get_21, "\t\t\t  \t");
                                      _builder_9.append(".allCases, id:\\.self) { item in");
                                      _builder_9.newLineIfNotEmpty();
                                      _builder_9.append("\t\t\t  \t\t");
                                      _builder_9.append("Text(\"\\(item.rawValue)\").tag(item.rawValue)");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t\t  \t");
                                      _builder_9.append("}                       ");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t\t  ");
                                      _builder_9.append("}.pickerStyle(.menu)");
                                      _builder_9.newLine();
                                      _builder_9.append("\t\t       ");
                                      _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                      _builder_9.newLine();
                                    } else {
                                      Classifier _ref_5 = ((Parameter)element_16).getType().getRef();
                                      if ((_ref_5 instanceof org.xtext.example.mobile.Class)) {
                                        _builder_9.append("\t\t       HStack (spacing: 20) {");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("Text(\"");
                                        String _firstUpper_62 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                        _builder_9.append(_firstUpper_62, "\t\t       ");
                                        _builder_9.append(":\").bold()");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("Divider()");
                                        _builder_9.newLine();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("Picker(\"");
                                        String _firstUpper_63 = StringExtensions.toFirstUpper(((Parameter)element_16).getName());
                                        _builder_9.append(_firstUpper_63, "\t\t       ");
                                        _builder_9.append("\", selection: $");
                                        String _name_56 = u.getName();
                                        _builder_9.append(_name_56, "\t\t       ");
                                        _builder_9.append("Bean.");
                                        String _firstLower_19 = StringExtensions.toFirstLower(((Parameter)element_16).getName());
                                        _builder_9.append(_firstLower_19, "\t\t       ");
                                        _builder_9.append(") { ForEach(model.current");
                                        String _lastSegment_10 = this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)element_16).getType().getRef()).getLastSegment();
                                        _builder_9.append(_lastSegment_10, "\t\t       ");
                                        _builder_9.append("s) { Text($0.");
                                        String _iD_14 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)element_16).getType().getRef()).getLastSegment(), idList);
                                        _builder_9.append(_iD_14, "\t\t       ");
                                        _builder_9.append(").tag($0.");
                                        String _iD_15 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)element_16).getType().getRef()).getLastSegment(), idList);
                                        _builder_9.append(_iD_15, "\t\t       ");
                                        _builder_9.append(") } ");
                                        _builder_9.newLineIfNotEmpty();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("}.pickerStyle(.menu)");
                                        _builder_9.newLine();
                                        _builder_9.append("\t\t       ");
                                        _builder_9.append("}.frame(width: 300, height: 30).border(Color.gray)");
                                        _builder_9.newLine();
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                        _builder_9.newLine();
                        _builder_9.append("\t       ");
                        _builder_9.append("HStack (spacing: 20) {");
                        _builder_9.newLine();
                        _builder_9.append("\t           ");
                        _builder_9.append("Text(\"Result:\").bold()");
                        _builder_9.newLine();
                        _builder_9.append("\t           ");
                        _builder_9.append("Text(String(");
                        {
                          if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Float"))) {
                            _builder_9.append("format: \"%.2f\", ");
                          }
                        }
                        String _name_57 = u.getName();
                        _builder_9.append(_name_57, "\t           ");
                        _builder_9.append("Result))");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("\t       ");
                        _builder_9.append("}.frame(width: 300, height: 60).border(Color.gray) ");
                        _builder_9.newLine();
                        _builder_9.append("\t                      ");
                        _builder_9.newLine();
                        _builder_9.append("\t\t   ");
                        _builder_9.append("HStack (spacing: 20) {");
                        _builder_9.newLine();
                        _builder_9.append("\t          ");
                        _builder_9.append("Button(action: { ");
                        _builder_9.newLine();
                        _builder_9.append("\t          \t");
                        String _name_58 = u.getName();
                        _builder_9.append(_name_58, "\t          \t");
                        _builder_9.append("Result = self.model.");
                        String _firstLower_20 = StringExtensions.toFirstLower(u.getName());
                        _builder_9.append(_firstLower_20, "\t          \t");
                        _builder_9.append("(x: ");
                        String _name_59 = u.getName();
                        _builder_9.append(_name_59, "\t          \t");
                        _builder_9.append("Bean");
                        {
                          EList<ParameterDeclaration> _params_14 = u.getParams();
                          for(final ParameterDeclaration par_3 : _params_14) {
                            {
                              Type _type_8 = par_3.getType();
                              if ((_type_8 instanceof DataType)) {
                                _builder_9.append(", ");
                                String _name_60 = par_3.getName();
                                _builder_9.append(_name_60, "\t          \t");
                                _builder_9.append(": ");
                                String _name_61 = u.getName();
                                _builder_9.append(_name_61, "\t          \t");
                                _builder_9.append("Bean.");
                                String _name_62 = par_3.getName();
                                _builder_9.append(_name_62, "\t          \t");
                              }
                            }
                          }
                        }
                        _builder_9.append(") ");
                        _builder_9.newLineIfNotEmpty();
                        {
                          int _length_17 = ((Object[])Conversions.unwrapArray(u.getUsecaseBodyElement(), Object.class)).length;
                          int _minus_11 = (_length_17 - 1);
                          IntegerRange _upTo_13 = new IntegerRange(0, _minus_11);
                          for(final Integer i_8 : _upTo_13) {
                            {
                              if (((u.getUsecaseBodyElement().get((i_8).intValue()) instanceof Precondition) && (!this.enter))) {
                                String _change = this.change(Boolean.valueOf(this.enter));
                                _builder_9.append(_change);
                                _builder_9.append("\t          \tif ");
                                String _name_63 = u.getName();
                                _builder_9.append(_name_63);
                                _builder_9.append("Bean.is");
                                String _firstUpper_64 = StringExtensions.toFirstUpper(u.getName());
                                _builder_9.append(_firstUpper_64);
                                _builder_9.append("Error() { ");
                                _builder_9.newLineIfNotEmpty();
                                {
                                  int _length_18 = ((Object[])Conversions.unwrapArray(u.getUsecaseBodyElement(), Object.class)).length;
                                  int _minus_12 = (_length_18 - 1);
                                  IntegerRange _upTo_14 = new IntegerRange(0, _minus_12);
                                  for(final Integer x : _upTo_14) {
                                    {
                                      UsecaseBodyElement _get_22 = u.getUsecaseBodyElement().get((x).intValue());
                                      if ((_get_22 instanceof Precondition)) {
                                        _builder_9.append("\t               isShowingAlert");
                                        _builder_9.append(x);
                                        _builder_9.append(" = true");
                                        _builder_9.newLineIfNotEmpty();
                                      }
                                    }
                                  }
                                }
                                _builder_9.append("}");
                              }
                            }
                            _builder_9.newLineIfNotEmpty();
                          }
                        }
                        _builder_9.append("\t          ");
                        _builder_9.append("}) { Text(\"OK\")}");
                        _builder_9.newLine();
                        _builder_9.append("\t                        ");
                        _builder_9.newLine();
                        _builder_9.append("\t          ");
                        _builder_9.append("Button(action: { self.model.cancel");
                        String _firstUpper_65 = StringExtensions.toFirstUpper(u.getName());
                        _builder_9.append(_firstUpper_65, "\t          ");
                        _builder_9.append("() }) { Text(\"Cancel\") }");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("\t       ");
                        _builder_9.append("}.buttonStyle(.bordered)");
                        _builder_9.newLine();
                        _builder_9.append("\t           ");
                        _builder_9.newLine();
                        _builder_9.append("\t");
                        _builder_9.append("}.onAppear() {");
                        _builder_9.newLine();
                        _builder_9.append("\t\t");
                        _builder_9.append("//onAppear");
                        _builder_9.newLine();
                        {
                          EList<ParameterDeclaration> _params_15 = u.getParams();
                          for(final ParameterDeclaration par_4 : _params_15) {
                            {
                              if (((par_4.getType().getRef() != null) && (par_4.getType().getRef() instanceof org.xtext.example.mobile.Class))) {
                                _builder_9.append("\t        model.load");
                                Object _get_23 = this._mobileExpressionsInterpreterSwift.get(par_4.getType().getRef());
                                _builder_9.append(_get_23);
                                _builder_9.append("()");
                                _builder_9.newLineIfNotEmpty();
                                _builder_9.append("\t\t\t\t");
                                String _name_64 = u.getName();
                                _builder_9.append(_name_64, "\t\t\t\t");
                                _builder_9.append("Bean.");
                                String _firstLower_21 = StringExtensions.toFirstLower(par_4.getName());
                                _builder_9.append(_firstLower_21, "\t\t\t\t");
                                _builder_9.append(" = model.current");
                                Object _get_24 = this._mobileExpressionsInterpreterSwift.get(par_4.getType().getRef());
                                _builder_9.append(_get_24, "\t\t\t\t");
                                _builder_9.append("?.");
                                String _iD_16 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(par_4.getType().getRef()).getLastSegment(), idList);
                                _builder_9.append(_iD_16, "\t\t\t\t");
                                _builder_9.append(" ?? \"");
                                String _iD_17 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(par_4.getType().getRef()).getLastSegment(), idList);
                                _builder_9.append(_iD_17, "\t\t\t\t");
                                _builder_9.append("\"");
                                _builder_9.newLineIfNotEmpty();
                              }
                            }
                          }
                        }
                        _builder_9.append("\t    ");
                        _builder_9.append("}");
                        {
                          int _length_19 = ((Object[])Conversions.unwrapArray(u.getUsecaseBodyElement(), Object.class)).length;
                          int _minus_13 = (_length_19 - 1);
                          IntegerRange _upTo_15 = new IntegerRange(0, _minus_13);
                          for(final Integer i_9 : _upTo_15) {
                            {
                              UsecaseBodyElement _get_25 = u.getUsecaseBodyElement().get((i_9).intValue());
                              if ((_get_25 instanceof Precondition)) {
                                _builder_9.append("\t        .alert(\"Error\", isPresented: $isShowingAlert");
                                _builder_9.append(i_9, "\t    ");
                                _builder_9.append(") {");
                                _builder_9.newLineIfNotEmpty();
                                _builder_9.append("\t    ");
                                _builder_9.append("\t");
                                _builder_9.append("Button(\"Ok\", role: .cancel) { ");
                                _builder_9.newLine();
                                _builder_9.append("\t    ");
                                _builder_9.append("\t");
                                _builder_9.append("//ok");
                                _builder_9.newLine();
                                _builder_9.append("\t    ");
                                _builder_9.append("}");
                                _builder_9.newLine();
                                _builder_9.append("\t    ");
                                _builder_9.append(" ");
                                _builder_9.append("} message: { ForEach (computeBMIBean.errorList, id:\\.self) { item in Text(\"\\(item)\")} }");
                              }
                            }
                            _builder_9.newLineIfNotEmpty();
                          }
                        }
                        _builder_9.append("\t  ");
                        _builder_9.append("}.navigationTitle(\"");
                        String _name_65 = u.getName();
                        _builder_9.append(_name_65, "\t  ");
                        _builder_9.append("\")");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("\t");
                        _builder_9.append("}");
                        _builder_9.newLine();
                        _builder_9.append("  ");
                        _builder_9.append("}");
                        _builder_9.newLine();
                        _builder_9.append("}");
                        _builder_9.newLine();
                        _builder_9.newLine();
                        _builder_9.append("struct ");
                        _builder_9.append(screenName);
                        _builder_9.append("Screen_Previews: PreviewProvider {");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("    ");
                        _builder_9.append("static var previews: some View {");
                        _builder_9.newLine();
                        _builder_9.append("        ");
                        _builder_9.append(screenName, "        ");
                        _builder_9.append("Screen(model: ModelFacade.getInstance())");
                        _builder_9.newLineIfNotEmpty();
                        _builder_9.append("    ");
                        _builder_9.append("}");
                        _builder_9.newLine();
                        _builder_9.append("}");
                        _builder_9.newLine();
                        _builder_9.newLine();
                        _xifexpression_8 = _builder_9.toString();
                      }
                      _xifexpression_7 = _xifexpression_8;
                    }
                    _xifexpression_6 = _xifexpression_7;
                  }
                  _xifexpression_5 = _xifexpression_6;
                }
                _xifexpression_4 = _xifexpression_5;
              }
              _xifexpression_3 = _xifexpression_4;
            }
            _xifexpression_2 = _xifexpression_3;
          }
          _xifexpression_1 = _xifexpression_2;
        }
        _xifexpression = _xifexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public String generateListRowScreenSwift(final Usecase u, final List<String> idList, final List<String> allClassParameterList) {
    String _xblockexpression = null;
    {
      String uscaseName = StringExtensions.toFirstUpper(u.getName());
      String entityName = this._swiftClassifierElements.getEntity(u);
      String id = this._swiftClassifierElements.getID(entityName, idList);
      List<String> parameterList = this._swiftClassifierElements.getParameterList(entityName, allClassParameterList);
      StringConcatenation _builder = new StringConcatenation();
      _builder.newLine();
      _builder.append("import SwiftUI");
      _builder.newLine();
      _builder.newLine();
      _builder.append("struct List");
      _builder.append(entityName);
      _builder.append("RowScreen: View {");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("var instance : ");
      _builder.append(entityName, "    ");
      _builder.append("VO");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("@ObservedObject var model : ModelFacade = ModelFacade.getInstance()");
      _builder.newLine();
      {
        EList<ParameterDeclaration> _params = u.getParams();
        for(final ParameterDeclaration element : _params) {
          {
            String _string = this._mobileExpressionsInterpreterSwift.get(element.getType()).toString();
            boolean _equals = Objects.equal(_string, "Bitmap");
            if (_equals) {
              _builder.append("    @State var image = UIImage()");
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.newLine();
      _builder.append("      ");
      _builder.append("var body: some View { ");
      _builder.newLine();
      _builder.append("      \t");
      _builder.append("ScrollView {");
      _builder.newLine();
      {
        final List<String> _converted_parameterList = (List<String>)parameterList;
        int _length = ((Object[])Conversions.unwrapArray(_converted_parameterList, Object.class)).length;
        boolean _greaterThan = (_length > 7);
        if (_greaterThan) {
          _builder.append("    ");
          _builder.append("VStack {");
          _builder.newLine();
          _builder.append("        ");
          _builder.append("HStack  {");
          _builder.newLine();
          {
            final List<String> _converted_parameterList_1 = (List<String>)parameterList;
            int _length_1 = ((Object[])Conversions.unwrapArray(_converted_parameterList_1, Object.class)).length;
            int _divide = (_length_1 / 2);
            IntegerRange _upTo = new IntegerRange(0, _divide);
            for(final Integer i : _upTo) {
              {
                String _get = parameterList.get((i).intValue());
                int _indexOf = parameterList.get((i).intValue()).indexOf(".");
                int _plus = (_indexOf + 1);
                String _substring = _get.substring(_plus);
                boolean _equals_1 = Objects.equal(_substring, "Bitmap");
                if (_equals_1) {
                  _builder.append("\t\t\tImage(uiImage: self.image)");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t\t\t");
                  _builder.append(".resizable()");
                  _builder.newLine();
                  _builder.append("\t\t\t\t");
                  _builder.append(".scaledToFit()");
                  _builder.newLine();
                  _builder.append("\t\t\t\t");
                  _builder.append(".frame(width: 50, height: 50, alignment: .center)");
                  _builder.newLine();
                  _builder.append("\t\t\t\t\t\t\t\t                ");
                  _builder.newLine();
                } else {
                  _builder.append("          Text(String(instance.");
                  String _substring_1 = parameterList.get((i).intValue()).substring(0, parameterList.get((i).intValue()).indexOf("."));
                  _builder.append(_substring_1);
                  _builder.append("))");
                  {
                    String _substring_2 = parameterList.get((i).intValue()).substring(0, parameterList.get((i).intValue()).indexOf("."));
                    boolean _equals_2 = Objects.equal(_substring_2, id);
                    if (_equals_2) {
                      _builder.append(".bold()");
                    }
                  }
                  _builder.newLineIfNotEmpty();
                }
              }
            }
          }
          _builder.append("\t    ");
          _builder.append("}");
          _builder.newLine();
          _builder.append("        ");
          _builder.append("HStack {");
          _builder.newLine();
          {
            final List<String> _converted_parameterList_2 = (List<String>)parameterList;
            int _length_2 = ((Object[])Conversions.unwrapArray(_converted_parameterList_2, Object.class)).length;
            int _divide_1 = (_length_2 / 2);
            int _plus_1 = (_divide_1 + 1);
            final List<String> _converted_parameterList_3 = (List<String>)parameterList;
            int _length_3 = ((Object[])Conversions.unwrapArray(_converted_parameterList_3, Object.class)).length;
            int _minus = (_length_3 - 1);
            IntegerRange _upTo_1 = new IntegerRange(_plus_1, _minus);
            for(final Integer i_1 : _upTo_1) {
              {
                String _get_1 = parameterList.get((i_1).intValue());
                int _indexOf_1 = parameterList.get((i_1).intValue()).indexOf(".");
                int _plus_2 = (_indexOf_1 + 1);
                String _substring_3 = _get_1.substring(_plus_2);
                boolean _equals_3 = Objects.equal(_substring_3, "Bitmap");
                if (_equals_3) {
                  _builder.append("\t\t\t  Image(uiImage: self.image)");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t\t\t");
                  _builder.append(".resizable()");
                  _builder.newLine();
                  _builder.append("\t\t\t\t");
                  _builder.append(".scaledToFit()");
                  _builder.newLine();
                  _builder.append("\t\t\t\t");
                  _builder.append(".frame(width: 50, height: 50, alignment: .center)");
                  _builder.newLine();
                  _builder.append("\t\t\t\t\t\t\t\t                ");
                  _builder.newLine();
                } else {
                  _builder.append("          Text(String(");
                  {
                    if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Float"))) {
                      _builder.append("format: \"%.2f\", ");
                    }
                  }
                  _builder.append("instance.");
                  String _substring_4 = parameterList.get((i_1).intValue()).substring(0, parameterList.get((i_1).intValue()).indexOf("."));
                  _builder.append(_substring_4);
                  _builder.append("))");
                  {
                    String _substring_5 = parameterList.get((i_1).intValue()).substring(0, parameterList.get((i_1).intValue()).indexOf("."));
                    boolean _equals_4 = Objects.equal(_substring_5, id);
                    if (_equals_4) {
                      _builder.append(".bold()");
                    }
                  }
                  _builder.newLineIfNotEmpty();
                }
              }
            }
          }
          _builder.append("        ");
          _builder.append("}");
          _builder.newLine();
          _builder.append("}.onAppear()");
          _builder.newLine();
        } else {
          _builder.append("    ");
          _builder.append("HStack  {");
          _builder.newLine();
          {
            for(final String element_1 : parameterList) {
              {
                int _indexOf_2 = element_1.indexOf(".");
                int _plus_3 = (_indexOf_2 + 1);
                String _substring_6 = element_1.substring(_plus_3);
                boolean _equals_5 = Objects.equal(_substring_6, "Bitmap");
                if (_equals_5) {
                  _builder.append("\t\t\tImage(uiImage: self.image)");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t\t\t");
                  _builder.append(".resizable()");
                  _builder.newLine();
                  _builder.append("\t\t\t\t");
                  _builder.append(".scaledToFit()");
                  _builder.newLine();
                  _builder.append("\t\t\t\t");
                  _builder.append(".frame(width: 50, height: 50, alignment: .center)");
                  _builder.newLine();
                  _builder.append("\t\t\t\t\t\t\t\t                ");
                  _builder.newLine();
                } else {
                  _builder.append("          Text(String(");
                  {
                    if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString(), "Float"))) {
                      _builder.append("format: \"%.2f\", ");
                    }
                  }
                  _builder.append("instance.");
                  String _substring_7 = element_1.substring(0, element_1.indexOf("."));
                  _builder.append(_substring_7);
                  _builder.append("))");
                  {
                    String _substring_8 = element_1.substring(0, element_1.indexOf("."));
                    boolean _equals_6 = Objects.equal(_substring_8, id);
                    if (_equals_6) {
                      _builder.append(".bold()");
                    }
                  }
                  _builder.newLineIfNotEmpty();
                }
              }
            }
          }
          _builder.append("    ");
          _builder.append("}.onAppear()");
          _builder.newLine();
        }
      }
      _builder.append("          ");
      _builder.append("{ model.setSelected");
      _builder.append(entityName, "          ");
      _builder.append("(x: instance) ");
      _builder.newLineIfNotEmpty();
      {
        EList<ParameterDeclaration> _params_1 = u.getParams();
        for(final ParameterDeclaration element_2 : _params_1) {
          {
            String _string_1 = this._mobileExpressionsInterpreterSwift.get(element_2.getType()).toString();
            boolean _equals_7 = Objects.equal(_string_1, "Bitmap");
            if (_equals_7) {
              _builder.append("            let dataDecoded = Data(base64Encoded: instance.");
              String _name = element_2.getName();
              _builder.append(_name);
              _builder.append(", options: .ignoreUnknownCharacters)");
              _builder.newLineIfNotEmpty();
              _builder.append("            ");
              _builder.append("guard let decodedimage:UIImage = UIImage(data: dataDecoded! as Data) else { return }");
              _builder.newLine();
              _builder.append("            ");
              _builder.append("image = decodedimage");
              _builder.newLine();
            }
          }
        }
      }
      _builder.append("          ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("        ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("      ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("    ");
      _builder.append("struct List");
      _builder.append(entityName, "    ");
      _builder.append("RowScreen_Previews: PreviewProvider {");
      _builder.newLineIfNotEmpty();
      _builder.append("      ");
      _builder.append("static var previews: some View {");
      _builder.newLine();
      _builder.append("        ");
      _builder.append("List");
      _builder.append(entityName, "        ");
      _builder.append("RowScreen(instance: ");
      _builder.append(entityName, "        ");
      _builder.append("VO(x: ");
      String _firstLower = StringExtensions.toFirstLower(entityName);
      _builder.append(_firstLower, "        ");
      _builder.append("AllInstances[0]))");
      _builder.newLineIfNotEmpty();
      _builder.append("      ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  public String generateUseCaseSingleScreenSwift(final List<Usecase> usecase, final String usecaseName, final List<String> enumerationList) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.newLine();
    _builder.append("import SwiftUI");
    _builder.newLine();
    _builder.newLine();
    _builder.append("struct ");
    _builder.append(usecaseName);
    _builder.append("Screen: View {");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("@StateObject var model : ModelFacade");
    _builder.newLine();
    _builder.newLine();
    {
      for(final Usecase use : usecase) {
        _builder.append("    @StateObject var ");
        String _name = use.getName();
        _builder.append(_name);
        _builder.append("Bean : ");
        String _firstLower = StringExtensions.toFirstLower(use.getName());
        _builder.append(_firstLower);
        _builder.append("VO = ");
        String _firstLower_1 = StringExtensions.toFirstLower(use.getName());
        _builder.append(_firstLower_1);
        _builder.append("VO()");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("\t");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("var body: some View {");
    _builder.newLine();
    _builder.append("           ");
    _builder.append("NavigationView {");
    _builder.newLine();
    _builder.append("                 ");
    _builder.append("ScrollView {");
    _builder.newLine();
    _builder.append("                       ");
    _builder.append("VStack {");
    _builder.newLine();
    {
      for(final Usecase use_1 : usecase) {
        _builder.append("                        GroupBox (");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t                        ");
        _builder.append("label: Text(\"");
        String _name_1 = use_1.getName();
        _builder.append(_name_1, "\t\t\t                        ");
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t                        ");
        _builder.append(") {");
        {
          EList<ParameterDeclaration> _params = use_1.getParams();
          for(final ParameterDeclaration element : _params) {
            {
              if ((element instanceof ParameterDeclaration)) {
                _builder.newLineIfNotEmpty();
                {
                  if (((element.getType().getRef() instanceof Enumeration) || (element.getType().getRef() instanceof org.xtext.example.mobile.Class))) {
                    _builder.append("\t                HStack (spacing: 20) {");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t\t  ");
                    _builder.append("Text(\"");
                    String _firstUpper = StringExtensions.toFirstUpper(element.getName());
                    _builder.append(_firstUpper, "\t\t\t  ");
                    _builder.append(":\").bold()");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t\t  ");
                    _builder.append("Divider()");
                    _builder.newLine();
                    _builder.append("\t\t      ");
                    _builder.append("Picker(\"");
                    String _firstUpper_1 = StringExtensions.toFirstUpper(element.getName());
                    _builder.append(_firstUpper_1, "\t\t      ");
                    _builder.append("\", selection: $");
                    String _name_2 = use_1.getName();
                    _builder.append(_name_2, "\t\t      ");
                    _builder.append("Bean.");
                    String _firstLower_2 = StringExtensions.toFirstLower(element.getName());
                    _builder.append(_firstLower_2, "\t\t      ");
                    _builder.append(") {");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t\t  \t");
                    _builder.append("ForEach( ");
                    Object _get = this._mobileExpressionsInterpreterSwift.get(element.getType().getRef());
                    _builder.append(_get, "\t\t\t  \t");
                    _builder.append(".allCases, id:\\.self) { item in");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t\t\t  \t\t");
                    _builder.append("Text(\"\\(item.rawValue)\").tag(item.rawValue)");
                    _builder.newLine();
                    _builder.append("\t\t\t  \t");
                    _builder.append("}                     ");
                    _builder.newLine();
                    _builder.append("\t\t      ");
                    _builder.append("}.pickerStyle(.menu)");
                    _builder.newLine();
                    _builder.append("\t\t     ");
                    _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                    _builder.newLine();
                    _builder.append("\t                    ");
                    _builder.newLine();
                  } else {
                    if (((element.getType() instanceof DataType) && ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(element.getType()).toString(), "Double") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element.getType()).toString(), "Float")) || Objects.equal(this._mobileExpressionsInterpreterSwift.get(element.getType()).toString(), "Int")))) {
                      _builder.append("                        HStack (spacing: 20) {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t                                ");
                      _builder.append("Text(\"");
                      String _firstUpper_2 = StringExtensions.toFirstUpper(element.getName());
                      _builder.append(_firstUpper_2, "\t                                ");
                      _builder.append(":\").bold()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t                                ");
                      _builder.append("TextField(");
                      String _firstUpper_3 = StringExtensions.toFirstUpper(element.getName());
                      _builder.append(_firstUpper_3, "\t                                ");
                      _builder.append("\", value: $");
                      String _name_3 = use_1.getName();
                      _builder.append(_name_3, "\t                                ");
                      _builder.append("Bean.");
                      String _firstLower_3 = StringExtensions.toFirstLower(use_1.getName());
                      _builder.append(_firstLower_3, "\t                                ");
                      _builder.append(", format: .number).textFieldStyle(RoundedBorderTextFieldStyle())");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t                                            ");
                      _builder.append(".keyboardType(.decimalPad)");
                      _builder.newLine();
                      _builder.append("\t                                ");
                      _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                      _builder.newLine();
                      _builder.append("\t                    ");
                      _builder.newLine();
                    } else {
                      if (((element.getType() instanceof DataType) && Objects.equal(this._mobileExpressionsInterpreterSwift.get(element.getType()).toString(), "String"))) {
                        _builder.append("\t                        HStack (spacing: 20) {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t                                 ");
                        _builder.append("Text(\"");
                        String _firstUpper_4 = StringExtensions.toFirstUpper(element.getName());
                        _builder.append(_firstUpper_4, "\t\t                                 ");
                        _builder.append(":\").bold()");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t                                 ");
                        _builder.append("TextField(\"");
                        String _firstUpper_5 = StringExtensions.toFirstUpper(element.getName());
                        _builder.append(_firstUpper_5, "\t\t                                 ");
                        _builder.append(":\", text: $");
                        String _name_4 = use_1.getName();
                        _builder.append(_name_4, "\t\t                                 ");
                        _builder.append("Bean.");
                        String _firstLower_4 = StringExtensions.toFirstLower(use_1.getName());
                        _builder.append(_firstLower_4, "\t\t                                 ");
                        _builder.append(").textFieldStyle(RoundedBorderTextFieldStyle())");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t                                ");
                        _builder.append("}.frame(width: 300, height: 30).border(Color.gray)");
                        _builder.newLine();
                      }
                    }
                  }
                }
              }
            }
          }
        }
        _builder.append("HStack (spacing: 20) {");
        _builder.newLine();
        _builder.append("\t                    ");
        _builder.append("Button {");
        _builder.newLine();
        _builder.append("\t\t\t                 ");
        String _name_5 = use_1.getName();
        _builder.append(_name_5, "\t\t\t                 ");
        _builder.append("Bean.");
        String _name_6 = use_1.getName();
        _builder.append(_name_6, "\t\t\t                 ");
        _builder.append("Result = self.model.");
        String _name_7 = use_1.getName();
        _builder.append(_name_7, "\t\t\t                 ");
        _builder.append("(x: ");
        String _name_8 = use_1.getName();
        _builder.append(_name_8, "\t\t\t                 ");
        _builder.append("Bean)");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t                   ");
        _builder.append("} label: {");
        _builder.newLine();
        _builder.append("\t\t\t                 ");
        _builder.append("Text(\"");
        String _name_9 = use_1.getName();
        _builder.append(_name_9, "\t\t\t                 ");
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t                       ");
        _builder.append(".font(.title3)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".fontWeight(.semibold)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".frame(width: 120, height: 40)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".foregroundColor(.white)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".background(Color.gray)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".cornerRadius(10)");
        _builder.newLine();
        _builder.append("\t\t\t                            ");
        _builder.append("}.padding()");
        _builder.newLine();
        _builder.append("\t\t\t                                               ");
        _builder.newLine();
        _builder.append("\t\t\t            ");
        _builder.append("Button {");
        _builder.newLine();
        _builder.append("\t\t\t                 ");
        _builder.append("self.model.cancel(x: ");
        String _name_10 = use_1.getName();
        _builder.append(_name_10, "\t\t\t                 ");
        _builder.append("Bean)");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t                  ");
        _builder.append("} label: {");
        _builder.newLine();
        _builder.append("\t\t\t                 ");
        _builder.append("Text(\"Cancel\")");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".font(.title3)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".fontWeight(.semibold)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".frame(width: 120, height: 40)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".foregroundColor(.white)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".background(Color.gray)");
        _builder.newLine();
        _builder.append("\t\t\t                       ");
        _builder.append(".cornerRadius(10)");
        _builder.newLine();
        _builder.append("\t\t\t                            ");
        _builder.append("}.padding()");
        _builder.newLine();
        _builder.append("\t\t\t      ");
        _builder.append("}");
        _builder.newLine();
        _builder.append("\t\t\t            ");
        _builder.append("HStack (spacing: 20) {  ");
        _builder.newLine();
        _builder.append("\t\t\t            ");
        _builder.append("Text(\"Result:\").bold()          ");
        _builder.newLine();
        _builder.append("\t\t\t            ");
        _builder.append("Text(\"\\(");
        String _name_11 = use_1.getName();
        _builder.append(_name_11, "\t\t\t            ");
        _builder.append("Bean.");
        String _name_12 = use_1.getName();
        _builder.append(_name_12, "\t\t\t            ");
        _builder.append("Result, specifier: \"%.4f\")\").bold()");
        _builder.newLineIfNotEmpty();
        _builder.append("\t\t\t            ");
        _builder.append("}.frame(width: 300, height: 60).border(Color.gray)");
        _builder.newLine();
        _builder.append("\t\t\t           ");
        _builder.append("}");
        _builder.newLine();
        _builder.append("\t\t\t        ");
        _builder.append("}");
        _builder.newLine();
        _builder.append("\t\t\t                     ");
        _builder.newLine();
      }
    }
    _builder.append("\t\t\t");
    _builder.append("}");
    _builder.newLine();
    _builder.append("     \t");
    _builder.append("}.navigationTitle(\"");
    _builder.append(usecaseName, "     \t");
    _builder.append("\")");
    _builder.newLineIfNotEmpty();
    _builder.append("     ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("   ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("struct ");
    _builder.append(usecaseName);
    _builder.append("Screen_Previews: PreviewProvider {");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("static var previews: some View {");
    _builder.newLine();
    _builder.append("        ");
    _builder.append(usecaseName, "        ");
    _builder.append("Screen (model: ModelFacade.getInstance())");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.newLine();
    return _builder.toString();
  }

  public String change(final Boolean statement) {
    if (((statement).booleanValue() == false)) {
      this.enter = true;
    } else {
      this.enter = false;
    }
    return "";
  }
}
