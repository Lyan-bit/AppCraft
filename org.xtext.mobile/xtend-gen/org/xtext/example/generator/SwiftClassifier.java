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
import org.xtext.example.mobile.Activity;
import org.xtext.example.mobile.BasicStatements;
import org.xtext.example.mobile.ClassBodyElement;
import org.xtext.example.mobile.Classifier;
import org.xtext.example.mobile.Collection;
import org.xtext.example.mobile.DataType;
import org.xtext.example.mobile.EnumLiteral;
import org.xtext.example.mobile.Enumeration;
import org.xtext.example.mobile.ExecuteExpression;
import org.xtext.example.mobile.Invariant;
import org.xtext.example.mobile.MachineLearning;
import org.xtext.example.mobile.OperationDeclaration;
import org.xtext.example.mobile.Parameter;
import org.xtext.example.mobile.ParameterDeclaration;
import org.xtext.example.mobile.Precondition;
import org.xtext.example.mobile.ReturnStatement;
import org.xtext.example.mobile.Statement;
import org.xtext.example.mobile.Type;
import org.xtext.example.mobile.Usecase;
import org.xtext.example.mobile.UsecaseBodyElement;

@SuppressWarnings("all")
public class SwiftClassifier {
  @Inject
  @Extension
  private MobileExpressionsInterpreterSwift _mobileExpressionsInterpreterSwift;

  @Inject
  @Extension
  private IQualifiedNameProvider _iQualifiedNameProvider;

  @Inject
  @Extension
  private SwiftClassifierElements _swiftClassifierElements;

  @Inject
  @Extension
  private SwiftClassifierElements2 _swiftClassifierElements2;

  @Inject
  @Extension
  private ExpressionNumDataSwift _expressionNumDataSwift;

  private boolean returnStatement = false;

  /**
   * Class (Entity)
   */
  public String generateClassSwift(final org.xtext.example.mobile.Class classes, final List<String> parameterList, final String id, final List<String> classNameCloud, final List<String> classNamePersistent, final List<String> featureClassName) {
    String _xblockexpression = null;
    {
      String className = StringExtensions.toFirstUpper(classes.getName());
      StringConcatenation _builder = new StringConcatenation();
      _builder.newLine();
      _builder.append("import Foundation");
      _builder.newLine();
      _builder.newLine();
      _builder.append("class ");
      _builder.append(className);
      _builder.append(" ");
      {
        int _length = ((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length;
        boolean _greaterThan = (_length > 0);
        if (_greaterThan) {
          _builder.append(": Decodable");
        }
      }
      _builder.append(" {");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("private static var instance : ");
      _builder.append(className, "  ");
      _builder.append("? = nil\t");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init() { ");
      _builder.newLine();
      _builder.append("  \t");
      _builder.append("//init");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init(copyFrom: ");
      _builder.append(className, "  ");
      _builder.append(") {");
      _builder.newLineIfNotEmpty();
      {
        for(final String bean : parameterList) {
          _builder.append("  \tself.");
          String _substring = bean.substring(0, bean.indexOf("."));
          _builder.append(_substring);
          _builder.append(" = ");
          {
            String _substring_1 = bean.substring(0, bean.indexOf("."));
            boolean _equals = Objects.equal(_substring_1, id);
            if (_equals) {
              _builder.append("\"copy\" + ");
            }
          }
          _builder.append("copyFrom.");
          String _substring_2 = bean.substring(0, bean.indexOf("."));
          _builder.append(_substring_2);
          _builder.newLineIfNotEmpty();
        }
      }
      {
        int _length_1 = ((Object[])Conversions.unwrapArray(featureClassName, Object.class)).length;
        boolean _greaterThan_1 = (_length_1 > 2);
        if (_greaterThan_1) {
          {
            String _get = featureClassName.get(0);
            boolean _equals_1 = Objects.equal(className, _get);
            if (_equals_1) {
              _builder.append("  \tself.");
              String _get_1 = featureClassName.get(2);
              _builder.append(_get_1);
              _builder.append(" = copyFrom.");
              String _get_2 = featureClassName.get(2);
              _builder.append(_get_2);
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func copy() -> ");
      _builder.append(className, "  ");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("{ let res : ");
      _builder.append(className, "  ");
      _builder.append(" = ");
      _builder.append(className, "  ");
      _builder.append("(copyFrom: self)");
      _builder.newLineIfNotEmpty();
      _builder.append("  \t");
      _builder.append("add");
      _builder.append(className, "  \t");
      _builder.append("(instance: res)");
      _builder.newLineIfNotEmpty();
      _builder.append("  \t");
      _builder.append("return res");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      {
        if (((((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length > 0) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 0))) {
          _builder.append("static func defaultInstance");
          _builder.append(className);
          _builder.append("() -> ");
          _builder.append(className);
          _builder.newLineIfNotEmpty();
          _builder.append("    ");
          _builder.append("{ if (instance == nil)");
          _builder.newLine();
          _builder.append("    ");
          _builder.append("{ instance = create");
          _builder.append(className, "    ");
          _builder.append("() }");
          _builder.newLineIfNotEmpty();
          _builder.append("    ");
          _builder.append("return instance!");
          _builder.newLine();
          _builder.append("}");
          _builder.newLine();
          _builder.newLine();
          _builder.append("deinit");
          _builder.newLine();
          _builder.append("{ kill");
          _builder.append(className);
          _builder.append("(obj: self) }\t");
          _builder.newLineIfNotEmpty();
          _builder.newLine();
        }
      }
      _builder.newLine();
      {
        for(final String par : parameterList) {
          _builder.append("  var ");
          String _substring_3 = par.substring(0, par.indexOf("."));
          _builder.append(_substring_3);
          _builder.append(": ");
          {
            if ((Objects.equal(par.substring((par.indexOf(".") + 1)), "Bitmap") || Objects.equal(par.substring((par.indexOf(".") + 1)), "Date"))) {
              _builder.append("String = \"\"");
            } else {
              int _indexOf = par.indexOf(".");
              int _plus = (_indexOf + 1);
              String _valueofDataType = this._swiftClassifierElements.getValueofDataType(par.substring(_plus));
              boolean _equals_2 = Objects.equal(_valueofDataType, "nil");
              if (_equals_2) {
                _builder.append("String = \"\"");
              } else {
                int _indexOf_1 = par.indexOf(".");
                int _plus_1 = (_indexOf_1 + 1);
                String _substring_4 = par.substring(_plus_1);
                _builder.append(_substring_4);
                _builder.append(" = ");
                int _indexOf_2 = par.indexOf(".");
                int _plus_2 = (_indexOf_2 + 1);
                String _valueofDataType_1 = this._swiftClassifierElements.getValueofDataType(par.substring(_plus_2));
                _builder.append(_valueofDataType_1);
              }
            }
          }
          _builder.append(" ");
          {
            String _substring_5 = par.substring(0, par.indexOf("."));
            boolean _equals_3 = Objects.equal(_substring_5, id);
            if (_equals_3) {
              _builder.append(" /* primary key */");
            }
          }
          _builder.newLineIfNotEmpty();
        }
      }
      {
        int _length_2 = ((Object[])Conversions.unwrapArray(featureClassName, Object.class)).length;
        boolean _greaterThan_2 = (_length_2 > 2);
        if (_greaterThan_2) {
          {
            String _get_3 = featureClassName.get(0);
            boolean _equals_4 = Objects.equal(className, _get_3);
            if (_equals_4) {
              _builder.append("    var ");
              String _firstLower = StringExtensions.toFirstLower(featureClassName.get(2));
              _builder.append(_firstLower);
              _builder.append(" : ");
              String _firstUpper = StringExtensions.toFirstUpper(featureClassName.get(1));
              _builder.append(_firstUpper);
              _builder.append(" = ");
              String _firstUpper_1 = StringExtensions.toFirstUpper(featureClassName.get(1));
              _builder.append(_firstUpper_1);
              _builder.append(".defaultInstance");
              String _firstUpper_2 = StringExtensions.toFirstUpper(featureClassName.get(1));
              _builder.append(_firstUpper_2);
              _builder.append("()");
              _builder.newLineIfNotEmpty();
            } else {
              String _get_4 = featureClassName.get(1);
              boolean _equals_5 = Objects.equal(className, _get_4);
              if (_equals_5) {
                _builder.append("    var ");
                String _firstLower_1 = StringExtensions.toFirstLower(featureClassName.get(0));
                _builder.append(_firstLower_1);
                _builder.append("s : Set<");
                String _firstUpper_3 = StringExtensions.toFirstUpper(featureClassName.get(0));
                _builder.append(_firstUpper_3);
                _builder.append("> = []");
                _builder.newLineIfNotEmpty();
              }
            }
          }
        }
      }
      _builder.newLine();
      _builder.append("  ");
      _builder.append("static var ");
      String _firstLower_2 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_2, "  ");
      _builder.append("Index : Dictionary<String,");
      _builder.append(className, "  ");
      _builder.append("> = [String:");
      _builder.append(className, "  ");
      _builder.append("]()");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("static func getByPK");
      _builder.append(className, "  ");
      _builder.append("(index : String) -> ");
      _builder.append(className, "  ");
      _builder.append("?");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("{ return ");
      String _firstLower_3 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_3, "  ");
      _builder.append("Index[index] }");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      {
        EList<ClassBodyElement> _classBodyElement = classes.getClassBodyElement();
        for(final ClassBodyElement body : _classBodyElement) {
          {
            if ((body instanceof OperationDeclaration)) {
              _builder.append("  ");
              Object _generateClassBody2 = this._swiftClassifierElements2.generateClassBody2(body);
              _builder.append(_generateClassBody2);
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.newLine();
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("var ");
      String _firstLower_4 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_4, "  ");
      _builder.append("AllInstances : [");
      _builder.append(className, "  ");
      _builder.append("] = [");
      _builder.append(className, "  ");
      _builder.append("]()");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func create");
      _builder.append(className, "  ");
      _builder.append("() -> ");
      _builder.append(className, "  ");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("{ let result : ");
      _builder.append(className, "\t");
      _builder.append(" = ");
      _builder.append(className, "\t");
      _builder.append("()");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      String _firstLower_5 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_5, "\t  ");
      _builder.append("AllInstances.append(result)");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      _builder.append("return result }");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func add");
      _builder.append(className, "  ");
      _builder.append("(instance : ");
      _builder.append(className, "  ");
      _builder.append(")");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("{ ");
      String _firstLower_6 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_6, "\t");
      _builder.append("AllInstances.append(instance) }");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func kill");
      _builder.append(className, "  ");
      _builder.append("(obj: ");
      _builder.append(className, "  ");
      _builder.append(")");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("{ ");
      String _firstLower_7 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_7, "\t");
      _builder.append("AllInstances = ");
      String _firstLower_8 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_8, "\t");
      _builder.append("AllInstances.filter{ $0 !== obj } }");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func createByPK");
      _builder.append(className, "  ");
      _builder.append("(key : String) -> ");
      _builder.append(className, "  ");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("{ var result : ");
      _builder.append(className, "\t");
      _builder.append("? = ");
      _builder.append(className, "\t");
      _builder.append(".getByPK");
      _builder.append(className, "\t");
      _builder.append("(index: key)");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      _builder.append("if result != nil { ");
      _builder.newLine();
      _builder.append("\t  \t");
      _builder.append("return result!");
      _builder.newLine();
      _builder.append("\t  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t  ");
      _builder.append("result = ");
      _builder.append(className, "\t  ");
      _builder.append("()");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      String _firstLower_9 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_9, "\t  ");
      _builder.append("AllInstances.append(result!)");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      _builder.append(className, "\t  ");
      _builder.append(".");
      String _firstLower_10 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_10, "\t  ");
      _builder.append("Index[key] = result!");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      _builder.append("result!.");
      _builder.append(id, "\t  ");
      _builder.append(" = key");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      _builder.append("return result! }");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func kill");
      _builder.append(className, "  ");
      _builder.append("(key : String)");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("{ ");
      _builder.append(className, "\t");
      _builder.append(".");
      String _firstLower_11 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_11, "\t");
      _builder.append("Index[key] = nil");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      String _firstLower_12 = StringExtensions.toFirstLower(className);
      _builder.append(_firstLower_12, "\t  ");
      _builder.append("AllInstances.removeAll(where: { $0.");
      _builder.append(id, "\t  ");
      _builder.append(" == key })");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("extension ");
      _builder.append(className, "\t");
      _builder.append(" : Hashable, Identifiable");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.append("{ ");
      _builder.newLine();
      _builder.append("\t  ");
      _builder.append("static func == (lhs: ");
      _builder.append(className, "\t  ");
      _builder.append(", rhs: ");
      _builder.append(className, "\t  ");
      _builder.append(") -> Bool");
      _builder.newLineIfNotEmpty();
      _builder.append("\t  ");
      _builder.append("{ ");
      {
        boolean _hasElements = false;
        for(final String bean_1 : parameterList) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(" &&", "\t  ");
          }
          _builder.append("      lhs.");
          String _substring_6 = bean_1.substring(0, bean_1.indexOf("."));
          _builder.append(_substring_6, "\t  ");
          _builder.append(" == rhs.");
          String _substring_7 = bean_1.substring(0, bean_1.indexOf("."));
          _builder.append(_substring_7, "\t  ");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("\t  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t");
      _builder.newLine();
      _builder.append("\t  ");
      _builder.append("func hash(into hasher: inout Hasher) {");
      _builder.newLine();
      {
        for(final String bean_2 : parameterList) {
          _builder.append("    \thasher.combine(");
          String _substring_8 = bean_2.substring(0, bean_2.indexOf("."));
          _builder.append(_substring_8);
          _builder.append(")");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("\t  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t");
      _builder.newLine();
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  /**
   * Bean Class (Entity)
   */
  public String generateBeanClassSwift(final org.xtext.example.mobile.Class c, final List<String> parameterList) {
    String _xblockexpression = null;
    {
      String className = StringExtensions.toFirstUpper(c.getName());
      StringConcatenation _builder = new StringConcatenation();
      _builder.newLine();
      _builder.append("import Foundation");
      _builder.newLine();
      _builder.newLine();
      _builder.append("class ");
      _builder.append(className);
      _builder.append("Bean {");
      _builder.newLineIfNotEmpty();
      _builder.append("\t");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("var errorList : [String] = [String]()");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init() {");
      _builder.newLine();
      _builder.append("  \t ");
      _builder.append("//init");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func resetData() { ");
      _builder.newLine();
      _builder.append("  \t");
      _builder.append("errorList = [String]()");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func isCreate");
      _builder.append(className, "  ");
      _builder.append("Error(");
      {
        boolean _hasElements = false;
        for(final String bean : parameterList) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "  ");
          }
          String _substring = bean.substring(0, bean.indexOf("."));
          _builder.append(_substring, "  ");
          _builder.append(": ");
          {
            if (((Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Date") || Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Bitmap")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(bean.substring((bean.indexOf(".") + 1))), "nil"))) {
              _builder.append("String");
            } else {
              int _indexOf = bean.indexOf(".");
              int _plus = (_indexOf + 1);
              String _substring_1 = bean.substring(_plus);
              _builder.append(_substring_1, "  ");
            }
          }
        }
      }
      _builder.append(") -> Bool { ");
      _builder.newLineIfNotEmpty();
      _builder.append("  \t");
      _builder.append("resetData() ");
      _builder.newLine();
      {
        for(final String bean_1 : parameterList) {
          {
            if ((((Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Date") || Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Bitmap")) || Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "String")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(bean_1.substring((bean_1.indexOf(".") + 1))), "nil"))) {
              _builder.append("  \tif ");
              String _substring_2 = bean_1.substring(0, bean_1.indexOf("."));
              _builder.append(_substring_2);
              _builder.append(" == \"\" {");
              _builder.newLineIfNotEmpty();
              _builder.append("  \t\t");
              _builder.append("errorList.append(\"");
              String _substring_3 = bean_1.substring(0, bean_1.indexOf("."));
              _builder.append(_substring_3, "  \t\t");
              _builder.append(" cannot be empty\")");
              _builder.newLineIfNotEmpty();
              _builder.append("  \t");
              _builder.append("}");
              _builder.newLine();
            } else {
              _builder.append("  \tif ");
              String _substring_4 = bean_1.substring(0, bean_1.indexOf("."));
              _builder.append(_substring_4);
              _builder.append(" != 0 {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t  \t\t");
              _builder.append("errorList.append(\"");
              String _substring_5 = bean_1.substring(0, bean_1.indexOf("."));
              _builder.append(_substring_5, "\t  \t\t");
              _builder.append(" cannot be zero\")");
              _builder.newLineIfNotEmpty();
              _builder.append("\t  \t");
              _builder.append("}");
              _builder.newLine();
            }
          }
        }
      }
      {
        EList<ClassBodyElement> _classBodyElement = c.getClassBodyElement();
        for(final ClassBodyElement body : _classBodyElement) {
          {
            if ((body instanceof Invariant)) {
              _builder.append("  \t");
              Object _generateClassElements = this._swiftClassifierElements.generateClassElements(body);
              _builder.append(_generateClassElements);
            }
          }
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      _builder.append("    ");
      _builder.append("return errorList.count > 0");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func isEdit");
      _builder.append(className, "  ");
      _builder.append("Error() -> Bool");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("{ return false }");
      _builder.newLine();
      _builder.append("          ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func isList");
      _builder.append(className, "  ");
      _builder.append("Error() -> Bool {");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("resetData() ");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("return false");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      _builder.append("   ");
      _builder.append("func isDelete");
      _builder.append(className, "   ");
      _builder.append("error() -> Bool");
      _builder.newLineIfNotEmpty();
      _builder.append("     ");
      _builder.append("{ return false }");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func errors() -> String {");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("var res : String = \"\"");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("for (_,x) in errorList.enumerated()");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("{ res = res + x + \", \" }");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("return res");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("}");
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  /**
   * VO Class (Entity)
   */
  public String generateVOClassSwift(final org.xtext.example.mobile.Class c, final List<String> parameterList) {
    String _xblockexpression = null;
    {
      String className = StringExtensions.toFirstUpper(c.getName());
      StringConcatenation _builder = new StringConcatenation();
      _builder.newLine();
      _builder.append("import Foundation");
      _builder.newLine();
      _builder.newLine();
      _builder.append("class ");
      _builder.append(className);
      _builder.append("VO : Identifiable, Decodable, Encodable {");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      {
        for(final String bean : parameterList) {
          _builder.append("  var ");
          String _substring = bean.substring(0, bean.indexOf("."));
          _builder.append(_substring);
          _builder.append(": ");
          {
            if ((Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Date") || Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Bitmap"))) {
              _builder.append("String = \"\" ");
            } else {
              int _indexOf = bean.indexOf(".");
              int _plus = (_indexOf + 1);
              String _valueofDataType = this._swiftClassifierElements.getValueofDataType(bean.substring(_plus));
              boolean _equals = Objects.equal(_valueofDataType, "nil");
              if (_equals) {
                _builder.append("String = \"\"");
              } else {
                int _indexOf_1 = bean.indexOf(".");
                int _plus_1 = (_indexOf_1 + 1);
                String _substring_1 = bean.substring(_plus_1);
                _builder.append(_substring_1);
                _builder.append(" = ");
                int _indexOf_2 = bean.indexOf(".");
                int _plus_2 = (_indexOf_2 + 1);
                String _valueofDataType_1 = this._swiftClassifierElements.getValueofDataType(bean.substring(_plus_2));
                _builder.append(_valueofDataType_1);
              }
            }
          }
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      _builder.append("  ");
      _builder.append("static var defaultInstance : ");
      _builder.append(className, "  ");
      _builder.append("VO? = nil");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("var errorList : [String] = [String]()");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init() {");
      _builder.newLine();
      _builder.append("  \t");
      _builder.append("//init");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("static func default");
      _builder.append(className, "  ");
      _builder.append("VO() -> ");
      _builder.append(className, "  ");
      _builder.append("VO");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("{ if defaultInstance == nil");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("{ defaultInstance = ");
      _builder.append(className, "    ");
      _builder.append("VO() }");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("return defaultInstance!");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init(");
      {
        boolean _hasElements = false;
        for(final String bean_1 : parameterList) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "  ");
          }
          String _substring_2 = bean_1.substring(0, bean_1.indexOf("."));
          _builder.append(_substring_2, "  ");
          _builder.append("x: ");
          {
            if ((Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Date") || Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Bitmap"))) {
              _builder.append("String");
            } else {
              int _indexOf_3 = bean_1.indexOf(".");
              int _plus_3 = (_indexOf_3 + 1);
              String _valueofDataType_2 = this._swiftClassifierElements.getValueofDataType(bean_1.substring(_plus_3));
              boolean _equals_1 = Objects.equal(_valueofDataType_2, "nil");
              if (_equals_1) {
                _builder.append("String");
              } else {
                int _indexOf_4 = bean_1.indexOf(".");
                int _plus_4 = (_indexOf_4 + 1);
                String _substring_3 = bean_1.substring(_plus_4);
                _builder.append(_substring_3, "  ");
              }
            }
          }
        }
      }
      _builder.append(")  {");
      _builder.newLineIfNotEmpty();
      {
        for(final String bean_2 : parameterList) {
          _builder.append("    ");
          String _substring_4 = bean_2.substring(0, bean_2.indexOf("."));
          _builder.append(_substring_4);
          _builder.append(" = ");
          String _substring_5 = bean_2.substring(0, bean_2.indexOf("."));
          _builder.append(_substring_5);
          _builder.append("x");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init(x : ");
      _builder.append(className, "  ");
      _builder.append(")  {");
      _builder.newLineIfNotEmpty();
      {
        for(final String bean_3 : parameterList) {
          _builder.append("    ");
          String _substring_6 = bean_3.substring(0, bean_3.indexOf("."));
          _builder.append(_substring_6);
          _builder.append(" = x.");
          String _substring_7 = bean_3.substring(0, bean_3.indexOf("."));
          _builder.append(_substring_7);
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func toString() -> String");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("{ return \"");
      {
        boolean _hasElements_1 = false;
        for(final String bean_4 : parameterList) {
          if (!_hasElements_1) {
            _hasElements_1 = true;
          } else {
            _builder.appendImmediate(",", "  ");
          }
          _builder.append(" ");
          String _substring_8 = bean_4.substring(0, bean_4.indexOf("."));
          _builder.append(_substring_8, "  ");
          _builder.append("= \\(");
          String _substring_9 = bean_4.substring(0, bean_4.indexOf("."));
          _builder.append(_substring_9, "  ");
          _builder.append(")");
        }
      }
      _builder.append(" \"");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      {
        for(final String bean_5 : parameterList) {
          _builder.append("  func get");
          String _firstUpper = StringExtensions.toFirstUpper(bean_5.substring(0, bean_5.indexOf(".")));
          _builder.append(_firstUpper);
          _builder.append("() -> ");
          {
            if ((Objects.equal(bean_5.substring((bean_5.indexOf(".") + 1)), "Date") || Objects.equal(bean_5.substring((bean_5.indexOf(".") + 1)), "Bitmap"))) {
              _builder.append("String");
            } else {
              int _indexOf_5 = bean_5.indexOf(".");
              int _plus_5 = (_indexOf_5 + 1);
              String _valueofDataType_3 = this._swiftClassifierElements.getValueofDataType(bean_5.substring(_plus_5));
              boolean _equals_2 = Objects.equal(_valueofDataType_3, "nil");
              if (_equals_2) {
                _builder.append("String");
              } else {
                int _indexOf_6 = bean_5.indexOf(".");
                int _plus_6 = (_indexOf_6 + 1);
                String _substring_10 = bean_5.substring(_plus_6);
                _builder.append(_substring_10);
              }
            }
          }
          _builder.newLineIfNotEmpty();
          _builder.append("\t  ");
          _builder.append("{ return ");
          String _substring_11 = bean_5.substring(0, bean_5.indexOf("."));
          _builder.append(_substring_11, "\t  ");
          _builder.append(" }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("func set");
          String _firstUpper_1 = StringExtensions.toFirstUpper(bean_5.substring(0, bean_5.indexOf(".")));
          _builder.append(_firstUpper_1, "  ");
          _builder.append("(x : ");
          {
            if ((Objects.equal(bean_5.substring((bean_5.indexOf(".") + 1)), "Date") || Objects.equal(bean_5.substring((bean_5.indexOf(".") + 1)), "Bitmap"))) {
              _builder.append("String");
            } else {
              int _indexOf_7 = bean_5.indexOf(".");
              int _plus_7 = (_indexOf_7 + 1);
              String _valueofDataType_4 = this._swiftClassifierElements.getValueofDataType(bean_5.substring(_plus_7));
              boolean _equals_3 = Objects.equal(_valueofDataType_4, "nil");
              if (_equals_3) {
                _builder.append("String");
              } else {
                int _indexOf_8 = bean_5.indexOf(".");
                int _plus_8 = (_indexOf_8 + 1);
                String _substring_12 = bean_5.substring(_plus_8);
                _builder.append(_substring_12, "  ");
              }
            }
          }
          _builder.append(")");
          _builder.newLineIfNotEmpty();
          _builder.append("\t  ");
          _builder.append("{ ");
          String _substring_13 = bean_5.substring(0, bean_5.indexOf("."));
          _builder.append(_substring_13, "\t  ");
          _builder.append(" = x }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t  ");
          _builder.newLine();
        }
      }
      _builder.newLine();
      _builder.append("}");
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  /**
   * Usecase VO Class
   */
  public String generateVOClassSwift(final Usecase usecase, final List<String> usecaseParameterList, final List<String> idList) {
    String _xblockexpression = null;
    {
      String useCaseName = StringExtensions.toFirstUpper(usecase.getName());
      StringConcatenation _builder = new StringConcatenation();
      _builder.newLine();
      _builder.append("import Foundation");
      _builder.newLine();
      _builder.newLine();
      _builder.append("class ");
      _builder.append(useCaseName);
      _builder.append("VO {");
      _builder.newLineIfNotEmpty();
      {
        EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
        for(final UsecaseBodyElement element : _usecaseBodyElement) {
          {
            if ((element instanceof Parameter)) {
              _builder.append("  var ");
              String _name = ((Parameter)element).getName();
              _builder.append(_name);
              {
                Classifier _ref = ((Parameter)element).getType().getRef();
                if ((_ref instanceof Enumeration)) {
                  _builder.append(": String = \"\" ");
                } else {
                  Type _type = ((Parameter)element).getType();
                  if ((_type instanceof DataType)) {
                    _builder.append(": ");
                    Object _get = this._mobileExpressionsInterpreterSwift.get(((Parameter)element).getType());
                    _builder.append(_get);
                    _builder.append(" = ");
                    String _valueofDataType = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(((Parameter)element).getType()).toString());
                    _builder.append(_valueofDataType);
                  }
                }
              }
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      {
        EList<ParameterDeclaration> _params = usecase.getParams();
        for(final ParameterDeclaration par : _params) {
          _builder.append("  var ");
          String _name_1 = par.getName();
          _builder.append(_name_1);
          _builder.append(" : String = \"\"");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      _builder.append("  ");
      _builder.append("static var defaultInstance : ");
      _builder.append(useCaseName, "  ");
      _builder.append("VO? = nil");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("var errorList : [String] = [String]()");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("var result : ");
      Object _get_1 = this._mobileExpressionsInterpreterSwift.get(usecase.getType());
      _builder.append(_get_1, "  ");
      _builder.append(" = ");
      String _valueofDataType_1 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(usecase.getType()).toString());
      _builder.append(_valueofDataType_1, "  ");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init() {");
      _builder.newLine();
      _builder.append("  \t");
      _builder.append("//init");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("static func default");
      _builder.append(useCaseName, "  ");
      _builder.append("VO() -> ");
      _builder.append(useCaseName, "  ");
      _builder.append("VO");
      _builder.newLineIfNotEmpty();
      _builder.append("  ");
      _builder.append("{ if defaultInstance == nil");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("{ defaultInstance = ");
      _builder.append(useCaseName, "    ");
      _builder.append("VO() }");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("return defaultInstance!");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("init(");
      {
        boolean _hasElements = false;
        for(final String u : usecaseParameterList) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "  ");
          }
          String _substring = u.substring(0, u.indexOf("."));
          _builder.append(_substring, "  ");
          _builder.append("x: ");
          {
            if (((Objects.equal(u.substring((u.indexOf(".") + 1), u.indexOf("@")), "Double") || Objects.equal(u.substring((u.indexOf(".") + 1), u.indexOf("@")), "Float")) || Objects.equal(u.substring((u.indexOf(".") + 1), u.indexOf("@")), "Int"))) {
              int _indexOf = u.indexOf(".");
              int _plus = (_indexOf + 1);
              String _substring_1 = u.substring(_plus, u.indexOf("@"));
              _builder.append(_substring_1, "  ");
            } else {
              _builder.append("String");
            }
          }
        }
      }
      _builder.append(")  {");
      _builder.newLineIfNotEmpty();
      {
        for(final String u_1 : usecaseParameterList) {
          _builder.append("  ");
          String _substring_2 = u_1.substring(0, u_1.indexOf("."));
          _builder.append(_substring_2);
          _builder.append(" = ");
          String _substring_3 = u_1.substring(0, u_1.indexOf("."));
          _builder.append(_substring_3);
          _builder.append("x");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func toString() -> String");
      _builder.newLine();
      _builder.append("  \t");
      _builder.append("{ return \"\" + ");
      {
        boolean _hasElements_1 = false;
        for(final String u_2 : usecaseParameterList) {
          if (!_hasElements_1) {
            _hasElements_1 = true;
          } else {
            _builder.appendImmediate(" + ", "  \t");
          }
          _builder.append("\"");
          String _substring_4 = u_2.substring(0, u_2.indexOf("."));
          _builder.append(_substring_4, "  \t");
          _builder.append(" = \" + ");
          {
            if (((Objects.equal(u_2.substring((u_2.indexOf(".") + 1), u_2.indexOf("@")), "Double") || Objects.equal(u_2.substring((u_2.indexOf(".") + 1), u_2.indexOf("@")), "Float")) || Objects.equal(u_2.substring((u_2.indexOf(".") + 1), u_2.indexOf("@")), "Int"))) {
              _builder.append("String(");
              String _substring_5 = u_2.substring(0, u_2.indexOf("."));
              _builder.append(_substring_5, "  \t");
              _builder.append(")");
            } else {
              String _substring_6 = u_2.substring(0, u_2.indexOf("."));
              _builder.append(_substring_6, "  \t");
            }
          }
        }
      }
      _builder.append(" }");
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      {
        EList<ParameterDeclaration> _params_1 = usecase.getParams();
        for(final ParameterDeclaration par_1 : _params_1) {
          {
            Classifier _ref_1 = par_1.getType().getRef();
            if ((_ref_1 instanceof org.xtext.example.mobile.Class)) {
              _builder.append("  func get");
              String _firstUpper = StringExtensions.toFirstUpper(par_1.getName());
              _builder.append(_firstUpper);
              _builder.append("() -> ");
              {
                Type _type_1 = par_1.getType();
                if ((_type_1 instanceof Collection)) {
                  _builder.append("[String:");
                  String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment();
                  _builder.append(_lastSegment);
                  _builder.append("]");
                } else {
                  String _lastSegment_1 = this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment();
                  _builder.append(_lastSegment_1);
                }
              }
              _builder.newLineIfNotEmpty();
              _builder.append("  \t");
              _builder.append("{ return ");
              {
                Type _type_2 = par_1.getType();
                if ((_type_2 instanceof Collection)) {
                  String _lastSegment_2 = this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment();
                  _builder.append(_lastSegment_2, "  \t");
                  _builder.append(".");
                  String _firstLower = StringExtensions.toFirstLower(this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment());
                  _builder.append(_firstLower, "  \t");
                  _builder.append("Index");
                } else {
                  String _lastSegment_3 = this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment();
                  _builder.append(_lastSegment_3, "  \t");
                  _builder.append(".");
                  String _firstLower_1 = StringExtensions.toFirstLower(this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment());
                  _builder.append(_firstLower_1, "  \t");
                  _builder.append("Index[");
                  String _name_2 = par_1.getName();
                  _builder.append(_name_2, "  \t");
                  _builder.append("]!");
                }
              }
              _builder.append(" }");
              _builder.newLineIfNotEmpty();
              _builder.append("  \t");
              _builder.newLine();
              _builder.append("  ");
              _builder.append("func set");
              String _firstUpper_1 = StringExtensions.toFirstUpper(this._iQualifiedNameProvider.getFullyQualifiedName(par_1).getLastSegment());
              _builder.append(_firstUpper_1, "  ");
              _builder.append("(x : ");
              String _lastSegment_4 = this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment();
              _builder.append(_lastSegment_4, "  ");
              _builder.append(")");
              _builder.newLineIfNotEmpty();
              _builder.append("  \t");
              _builder.append("{ ");
              String _name_3 = par_1.getName();
              _builder.append(_name_3, "  \t");
              _builder.append(" = x.");
              String _iD = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(par_1.getType().getRef()).getLastSegment(), idList);
              _builder.append(_iD, "  \t");
              _builder.append(" }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t  ");
              _builder.newLine();
            } else {
              Type _type_3 = par_1.getType();
              if ((_type_3 instanceof DataType)) {
                _builder.append("  func get");
                String _firstUpper_2 = StringExtensions.toFirstUpper(par_1.getName());
                _builder.append(_firstUpper_2);
                _builder.append("() -> ");
                {
                  if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(par_1.getType()).toString(), "Bitmap") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(par_1.getType()).toString(), "Date"))) {
                    _builder.append("String");
                  } else {
                    Object _get_2 = this._mobileExpressionsInterpreterSwift.get(par_1.getType());
                    _builder.append(_get_2);
                  }
                }
                _builder.newLineIfNotEmpty();
                _builder.append("  \t");
                _builder.append("{ return ");
                String _name_4 = par_1.getName();
                _builder.append(_name_4, "  \t");
                _builder.append(" }");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.newLine();
                _builder.append("  ");
                _builder.append("func set");
                String _firstUpper_3 = StringExtensions.toFirstUpper(par_1.getName());
                _builder.append(_firstUpper_3, "  ");
                _builder.append("(x : ");
                {
                  if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(par_1.getType()).toString(), "Bitmap") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(par_1.getType()).toString(), "Date"))) {
                    _builder.append("String");
                  } else {
                    Object _get_3 = this._mobileExpressionsInterpreterSwift.get(par_1.getType());
                    _builder.append(_get_3, "  ");
                  }
                }
                _builder.append(")");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.append("{ ");
                String _name_5 = par_1.getName();
                _builder.append(_name_5, "\t");
                _builder.append(" = x }");
                _builder.newLineIfNotEmpty();
                _builder.append("\t  ");
                _builder.newLine();
              } else {
                Classifier _ref_2 = par_1.getType().getRef();
                if ((_ref_2 instanceof Enumeration)) {
                  _builder.append("  func get");
                  String _firstUpper_4 = StringExtensions.toFirstUpper(par_1.getName());
                  _builder.append(_firstUpper_4);
                  _builder.append("() -> String");
                  _builder.newLineIfNotEmpty();
                  _builder.append("  \t");
                  _builder.append("{ return ");
                  String _name_6 = par_1.getName();
                  _builder.append(_name_6, "  \t");
                  _builder.append(" }");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t");
                  _builder.newLine();
                  _builder.append("  ");
                  _builder.append("func set");
                  String _firstUpper_5 = StringExtensions.toFirstUpper(par_1.getName());
                  _builder.append(_firstUpper_5, "  ");
                  _builder.append("(x : String)");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t");
                  _builder.append("{ ");
                  String _name_7 = par_1.getName();
                  _builder.append(_name_7, "\t");
                  _builder.append(" = x }");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t  ");
                  _builder.newLine();
                }
              }
            }
          }
        }
      }
      {
        EList<UsecaseBodyElement> _usecaseBodyElement_1 = usecase.getUsecaseBodyElement();
        for(final UsecaseBodyElement par_2 : _usecaseBodyElement_1) {
          {
            if ((par_2 instanceof Parameter)) {
              {
                Classifier _ref_3 = ((Parameter)par_2).getType().getRef();
                if ((_ref_3 instanceof org.xtext.example.mobile.Class)) {
                  _builder.append("  func get");
                  String _firstUpper_6 = StringExtensions.toFirstUpper(((Parameter)par_2).getName());
                  _builder.append(_firstUpper_6);
                  _builder.append("() -> ");
                  {
                    Type _type_4 = ((Parameter)par_2).getType();
                    if ((_type_4 instanceof Collection)) {
                      _builder.append("[String:");
                      String _lastSegment_5 = this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment();
                      _builder.append(_lastSegment_5);
                      _builder.append("]");
                    } else {
                      String _lastSegment_6 = this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment();
                      _builder.append(_lastSegment_6);
                    }
                  }
                  _builder.newLineIfNotEmpty();
                  _builder.append("  \t");
                  _builder.append("{ return ");
                  {
                    Type _type_5 = ((Parameter)par_2).getType();
                    if ((_type_5 instanceof Collection)) {
                      String _lastSegment_7 = this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment();
                      _builder.append(_lastSegment_7, "  \t");
                      _builder.append(".");
                      String _firstLower_2 = StringExtensions.toFirstLower(this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment());
                      _builder.append(_firstLower_2, "  \t");
                      _builder.append("Index");
                    } else {
                      String _lastSegment_8 = this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment();
                      _builder.append(_lastSegment_8, "  \t");
                      _builder.append(".");
                      String _firstLower_3 = StringExtensions.toFirstLower(this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment());
                      _builder.append(_firstLower_3, "  \t");
                      _builder.append("Index[");
                      String _name_8 = ((Parameter)par_2).getName();
                      _builder.append(_name_8, "  \t");
                      _builder.append("]!");
                    }
                  }
                  _builder.append(" }");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t\t");
                  _builder.newLine();
                  _builder.append("  ");
                  _builder.append("func set");
                  String _firstUpper_7 = StringExtensions.toFirstUpper(this._iQualifiedNameProvider.getFullyQualifiedName(par_2).getLastSegment());
                  _builder.append(_firstUpper_7, "  ");
                  _builder.append("(x : ");
                  String _lastSegment_9 = this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment();
                  _builder.append(_lastSegment_9, "  ");
                  _builder.append(")");
                  _builder.newLineIfNotEmpty();
                  _builder.append("  \t");
                  _builder.append("{ ");
                  String _name_9 = ((Parameter)par_2).getName();
                  _builder.append(_name_9, "  \t");
                  _builder.append(" = x.");
                  String _iD_1 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(((Parameter)par_2).getType().getRef()).getLastSegment(), idList);
                  _builder.append(_iD_1, "  \t");
                  _builder.append(" }");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t\t  ");
                  _builder.newLine();
                } else {
                  Type _type_6 = ((Parameter)par_2).getType();
                  if ((_type_6 instanceof DataType)) {
                    _builder.append("  func get");
                    String _firstUpper_8 = StringExtensions.toFirstUpper(((Parameter)par_2).getName());
                    _builder.append(_firstUpper_8);
                    _builder.append("() -> ");
                    {
                      if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)par_2).getType()).toString(), "Bitmap") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)par_2).getType()).toString(), "Date"))) {
                        _builder.append("String");
                      } else {
                        Object _get_4 = this._mobileExpressionsInterpreterSwift.get(((Parameter)par_2).getType());
                        _builder.append(_get_4);
                      }
                    }
                    _builder.newLineIfNotEmpty();
                    _builder.append("  \t");
                    _builder.append("{ return ");
                    String _name_10 = ((Parameter)par_2).getName();
                    _builder.append(_name_10, "  \t");
                    _builder.append(" }");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t");
                    _builder.newLine();
                    _builder.append("  ");
                    _builder.append("func set");
                    String _firstUpper_9 = StringExtensions.toFirstUpper(((Parameter)par_2).getName());
                    _builder.append(_firstUpper_9, "  ");
                    _builder.append("(x : ");
                    {
                      if ((Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)par_2).getType()).toString(), "Bitmap") || Objects.equal(this._mobileExpressionsInterpreterSwift.get(((Parameter)par_2).getType()).toString(), "Date"))) {
                        _builder.append("String");
                      } else {
                        Object _get_5 = this._mobileExpressionsInterpreterSwift.get(((Parameter)par_2).getType());
                        _builder.append(_get_5, "  ");
                      }
                    }
                    _builder.append(")");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t");
                    _builder.append("{ ");
                    String _name_11 = ((Parameter)par_2).getName();
                    _builder.append(_name_11, "\t");
                    _builder.append(" = x }");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t  ");
                    _builder.newLine();
                  } else {
                    Classifier _ref_4 = ((Parameter)par_2).getType().getRef();
                    if ((_ref_4 instanceof Enumeration)) {
                      _builder.append("  func get");
                      String _firstUpper_10 = StringExtensions.toFirstUpper(((Parameter)par_2).getName());
                      _builder.append(_firstUpper_10);
                      _builder.append("() -> String");
                      _builder.newLineIfNotEmpty();
                      _builder.append("  \t");
                      _builder.append("{ return ");
                      String _name_12 = ((Parameter)par_2).getName();
                      _builder.append(_name_12, "  \t");
                      _builder.append(" }");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t");
                      _builder.newLine();
                      _builder.append("  ");
                      _builder.append("func set");
                      String _firstUpper_11 = StringExtensions.toFirstUpper(((Parameter)par_2).getName());
                      _builder.append(_firstUpper_11, "  ");
                      _builder.append("(x : String)");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t");
                      _builder.append("{ ");
                      String _name_13 = ((Parameter)par_2).getName();
                      _builder.append(_name_13, "\t");
                      _builder.append(" = x }");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t  ");
                      _builder.newLine();
                    }
                  }
                }
              }
            }
          }
        }
      }
      _builder.append("  ");
      _builder.append("func setResult (x: ");
      Object _get_6 = this._mobileExpressionsInterpreterSwift.get(usecase.getType());
      _builder.append(_get_6, "  ");
      _builder.append(") {");
      _builder.newLineIfNotEmpty();
      _builder.append("    ");
      _builder.append("result = x }");
      _builder.newLine();
      _builder.append("          ");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func resetData()");
      _builder.newLine();
      _builder.append("  \t");
      _builder.append("{ errorList = [String]() }");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func is");
      _builder.append(useCaseName, "  ");
      _builder.append("Error() -> Bool");
      _builder.newLineIfNotEmpty();
      _builder.append("  \t");
      _builder.append("{ resetData()");
      _builder.newLine();
      _builder.append("  ");
      _builder.newLine();
      {
        EList<ParameterDeclaration> _params_2 = usecase.getParams();
        for(final ParameterDeclaration par_3 : _params_2) {
          {
            Classifier _ref_5 = par_3.getType().getRef();
            if ((_ref_5 instanceof org.xtext.example.mobile.Class)) {
              _builder.append(" if ");
              String _lastSegment_10 = this._iQualifiedNameProvider.getFullyQualifiedName(par_3.getType().getRef()).getLastSegment();
              _builder.append(_lastSegment_10);
              _builder.append(".");
              String _firstLower_4 = StringExtensions.toFirstLower(this._iQualifiedNameProvider.getFullyQualifiedName(par_3.getType().getRef()).getLastSegment());
              _builder.append(_firstLower_4);
              _builder.append("Index[");
              String _name_14 = par_3.getName();
              _builder.append(_name_14);
              _builder.append("] == nil");
              _builder.newLineIfNotEmpty();
              _builder.append("\t");
              _builder.append("{ errorList.append(\"Invalid ");
              String _name_15 = par_3.getName();
              _builder.append(_name_15, "\t");
              _builder.append(" ");
              String _iD_2 = this._swiftClassifierElements.getID(this._iQualifiedNameProvider.getFullyQualifiedName(par_3.getType().getRef()).getLastSegment(), idList);
              _builder.append(_iD_2, "\t");
              _builder.append(": \" + ");
              String _name_16 = par_3.getName();
              _builder.append(_name_16, "\t");
              _builder.append(") }");
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.newLine();
      {
        EList<UsecaseBodyElement> _usecaseBodyElement_2 = usecase.getUsecaseBodyElement();
        for(final UsecaseBodyElement pre : _usecaseBodyElement_2) {
          {
            if ((pre instanceof Precondition)) {
              _builder.append("\tif ");
              Object _get_7 = this._mobileExpressionsInterpreterSwift.get(((Precondition)pre).getExpression());
              _builder.append(_get_7);
              _builder.append(" { ");
              _builder.newLineIfNotEmpty();
              _builder.append("\t");
              _builder.append("//check");
              _builder.newLine();
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("else { errorList.append(\"");
              _builder.append(useCaseName, "\t");
              _builder.append(": ");
              Object _get_8 = this._mobileExpressionsInterpreterSwift.get(((Precondition)pre).getExpression());
              _builder.append(_get_8, "\t");
              _builder.append("\") }");
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.newLine();
      _builder.append("    ");
      _builder.append("if errorList.count > 0");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("{ return true }");
      _builder.newLine();
      _builder.append("    ");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("return false");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("  ");
      _builder.append("func errors() -> String");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("{ var res : String = \"\"");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("for (_,x) in errorList.enumerated()");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("{ res = res + x + \", \" }");
      _builder.newLine();
      _builder.append("    ");
      _builder.append("return res");
      _builder.newLine();
      _builder.append("  ");
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _builder.append("}");
      _builder.newLine();
      _builder.newLine();
      _xblockexpression = _builder.toString();
    }
    return _xblockexpression;
  }

  /**
   * ModelFacade Class
   */
  public CharSequence generateModelFacadeClassSwift(final List<Usecase> useCaseList, final List<String> classNameList, final List<String> classNameCloud, final List<String> classNamePersistent, final List<String> allClassParameterList, final List<String> idList, final List<String> featureClassName, final List<String> derivedList, final String mlTask, final String classPreference, final List<String> sensorList) {
    CharSequence _xblockexpression = null;
    {
      this.returnStatement = false;
      String getReturn = "";
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("\t                  ");
      _builder.newLine();
      _builder.append("import Foundation");
      _builder.newLine();
      _builder.append("import SwiftUI");
      _builder.newLine();
      {
        int _length = ((Object[])Conversions.unwrapArray(sensorList, Object.class)).length;
        boolean _greaterThan = (_length > 0);
        if (_greaterThan) {
          _builder.append("import CoreMotion");
        }
      }
      _builder.newLineIfNotEmpty();
      _builder.newLine();
      {
        if (((((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length > 0) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 0))) {
          _builder.append("/* This code requires OclFile.swift */");
          _builder.newLine();
          _builder.newLine();
          _builder.append("func initialiseOclFile()");
          _builder.newLine();
          _builder.append("{ ");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("createByPKOclFile(key: \"System.in\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("createByPKOclFile(key: \"System.out\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("createByPKOclFile(key: \"System.err\")");
          _builder.newLine();
          _builder.append("}");
          _builder.newLine();
          _builder.newLine();
          _builder.append("/* This metatype code requires OclType.swift */");
          _builder.newLine();
          _builder.newLine();
          _builder.append("func initialiseOclType()");
          _builder.newLine();
          _builder.append("{ let intOclType = createByPKOclType(key: \"int\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("intOclType.actualMetatype = Int.self");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let doubleOclType = createByPKOclType(key: \"double\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("doubleOclType.actualMetatype = Double.self");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let longOclType = createByPKOclType(key: \"long\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("longOclType.actualMetatype = Int64.self");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let stringOclType = createByPKOclType(key: \"String\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("stringOclType.actualMetatype = String.self");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let sequenceOclType = createByPKOclType(key: \"Sequence\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("sequenceOclType.actualMetatype = type(of: [])");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let anyset : Set<AnyHashable> = Set<AnyHashable>()");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let setOclType = createByPKOclType(key: \"Set\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("setOclType.actualMetatype = type(of: anyset)");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let mapOclType = createByPKOclType(key: \"Map\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("mapOclType.actualMetatype = type(of: [:])");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("let voidOclType = createByPKOclType(key: \"void\")");
          _builder.newLine();
          _builder.append("  ");
          _builder.append("voidOclType.actualMetatype = Void.self");
          _builder.newLine();
          _builder.append("\t");
          _builder.newLine();
          {
            for(final String name : classNameList) {
              _builder.append("  let ");
              String _firstLower = StringExtensions.toFirstLower(name);
              _builder.append(_firstLower);
              _builder.append("OclType = createByPKOclType(key: \"");
              _builder.append(name);
              _builder.append("\")");
              _builder.newLineIfNotEmpty();
              _builder.append("  ");
              String _firstLower_1 = StringExtensions.toFirstLower(name);
              _builder.append(_firstLower_1, "  ");
              _builder.append("OclType.actualMetatype = ");
              _builder.append(name, "  ");
              _builder.append(".self");
              _builder.newLineIfNotEmpty();
              _builder.newLine();
              {
                for(final String bean : allClassParameterList) {
                  {
                    int _indexOf = bean.indexOf("&");
                    int _plus = (_indexOf + 1);
                    String _substring = bean.substring(_plus);
                    boolean _equals = Objects.equal(_substring, name);
                    if (_equals) {
                      _builder.append("  let ");
                      String _firstLower_2 = StringExtensions.toFirstLower(name);
                      _builder.append(_firstLower_2);
                      String _firstUpper = StringExtensions.toFirstUpper(bean.substring(0, bean.indexOf(".")));
                      _builder.append(_firstUpper);
                      _builder.append(" = createOclAttribute()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("  \t  ");
                      String _firstLower_3 = StringExtensions.toFirstLower(name);
                      _builder.append(_firstLower_3, "  \t  ");
                      String _firstUpper_1 = StringExtensions.toFirstUpper(bean.substring(0, bean.indexOf(".")));
                      _builder.append(_firstUpper_1, "  \t  ");
                      _builder.append(".name = \"");
                      String _substring_1 = bean.substring(0, bean.indexOf("."));
                      _builder.append(_substring_1, "  \t  ");
                      _builder.append("\"");
                      _builder.newLineIfNotEmpty();
                      _builder.append("  \t  ");
                      String _firstLower_4 = StringExtensions.toFirstLower(name);
                      _builder.append(_firstLower_4, "  \t  ");
                      String _firstUpper_2 = StringExtensions.toFirstUpper(bean.substring(0, bean.indexOf(".")));
                      _builder.append(_firstUpper_2, "  \t  ");
                      _builder.append(".type = ");
                      {
                        int _indexOf_1 = bean.indexOf(".");
                        int _plus_1 = (_indexOf_1 + 1);
                        String _substring_2 = bean.substring(_plus_1, bean.indexOf("&"));
                        boolean _equals_1 = Objects.equal(_substring_2, "Float");
                        if (_equals_1) {
                          _builder.append("double");
                        } else {
                          if (((Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Bitmap") || Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Date")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(bean.substring((bean.indexOf(".") + 1))), "nil"))) {
                            _builder.append("string");
                          } else {
                            int _indexOf_2 = bean.indexOf(".");
                            int _plus_2 = (_indexOf_2 + 1);
                            String _firstLower_5 = StringExtensions.toFirstLower(bean.substring(_plus_2, bean.indexOf("&")));
                            _builder.append(_firstLower_5, "  \t  ");
                          }
                        }
                      }
                      _builder.append("OclType");
                      _builder.newLineIfNotEmpty();
                      _builder.append("  \t  ");
                      String _firstLower_6 = StringExtensions.toFirstLower(name);
                      _builder.append(_firstLower_6, "  \t  ");
                      _builder.append("OclType.attributes.append(");
                      int _indexOf_3 = bean.indexOf("&");
                      int _plus_3 = (_indexOf_3 + 1);
                      String _firstLower_7 = StringExtensions.toFirstLower(bean.substring(_plus_3));
                      _builder.append(_firstLower_7, "  \t  ");
                      String _firstUpper_3 = StringExtensions.toFirstUpper(bean.substring(0, bean.indexOf(".")));
                      _builder.append(_firstUpper_3, "  \t  ");
                      _builder.append(")");
                      _builder.newLineIfNotEmpty();
                    }
                  }
                }
              }
            }
          }
          _builder.append("}");
          _builder.newLine();
          _builder.newLine();
          _builder.append("func instanceFromJSON(typeName: String, json: String) -> AnyObject?");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("{ let jdata = json.data(using: .utf8)!");
          _builder.newLine();
          _builder.append("\t  ");
          _builder.append("let decoder = JSONDecoder()");
          _builder.newLine();
          _builder.append("\t  ");
          _builder.append("if typeName == \"String\"");
          _builder.newLine();
          _builder.append("\t  ");
          _builder.append("{ let x = try? decoder.decode(String.self, from: jdata)");
          _builder.newLine();
          _builder.append("\t      ");
          _builder.append("return x as AnyObject");
          _builder.newLine();
          _builder.append("\t  ");
          _builder.append("}");
          _builder.newLine();
          {
            int _length_1 = ((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length;
            boolean _greaterThan_1 = (_length_1 > 0);
            if (_greaterThan_1) {
              {
                for(final String name_1 : classNameList) {
                  _builder.append("if typeName == \"");
                  _builder.append(name_1);
                  _builder.append("\"");
                  _builder.newLineIfNotEmpty();
                  _builder.append("  ");
                  _builder.append("{ let x = try? decoder.decode(");
                  _builder.append(name_1, "  ");
                  _builder.append(".self, from: jdata) ");
                  _builder.newLineIfNotEmpty();
                  _builder.append("  ");
                  _builder.append("return x");
                  _builder.newLine();
                  _builder.append("}");
                  _builder.newLine();
                }
              }
            }
          }
          _builder.append("  ");
          _builder.append("return nil");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
        }
      }
      _builder.newLine();
      _builder.append("class ModelFacade : ObservableObject {");
      _builder.newLine();
      _builder.append("\t\t                      ");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("static var instance : ModelFacade? = nil");
      _builder.newLine();
      {
        int _length_2 = ((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length;
        boolean _greaterThan_2 = (_length_2 > 0);
        if (_greaterThan_2) {
          _builder.append("\tvar cdb : FirebaseDB = FirebaseDB.getInstance()");
          _builder.newLineIfNotEmpty();
        }
      }
      {
        if (((!Objects.equal(mlTask, "")) && (!Objects.equal(mlTask, "createProfile")))) {
          _builder.append("\tprivate var modelParser : ModelParser? = ModelParser(modelFileInfo: ModelFile.modelInfo)");
          _builder.newLineIfNotEmpty();
        }
      }
      {
        if ((((((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length == 1) && (!Objects.equal(classPreference, classNamePersistent.get(0)))) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 1))) {
          _builder.append("\tvar db : DB?");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("// path of document directory for SQLite database (absolute path of db)");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("let dbpath: String = NSSearchPathForDirectoriesInDomains(.documentDirectory, .userDomainMask, true).first ?? \"\"");
          _builder.newLine();
        }
      }
      {
        if (((((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 0) || (((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length > 0))) {
          _builder.append("\tvar fileSystem : FileAccessor = FileAccessor()");
          _builder.newLineIfNotEmpty();
        }
      }
      {
        boolean _contains = mlTask.contains("accelerometer");
        if (_contains) {
          _builder.append("\t@Published var resultAccelerometer : String = \"\"\t");
          _builder.newLineIfNotEmpty();
          _builder.newLine();
        }
      }
      {
        for(final String sensor : sensorList) {
          _builder.newLine();
          {
            String _lowerCase = sensor.toLowerCase();
            boolean _equals_2 = Objects.equal(_lowerCase, "step_counter");
            if (_equals_2) {
              _builder.append("\tprivate let pedometer = CMPedometer()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t");
              _builder.append("@Published var resultStepCounter : String = \"\"");
              _builder.newLine();
            } else {
              String _lowerCase_1 = sensor.toLowerCase();
              boolean _equals_3 = Objects.equal(_lowerCase_1, "accelerometer");
              if (_equals_3) {
                _builder.append("\tlet motionManager = CMMotionManager()");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.append("let queue = OperationQueue()");
                _builder.newLine();
                _builder.append("\t");
                _builder.append("@Published var x");
                String _firstUpper_4 = StringExtensions.toFirstUpper(sensor.toLowerCase());
                _builder.append(_firstUpper_4, "\t");
                _builder.append(": Double = 0.0");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.append("@Published var y");
                String _firstUpper_5 = StringExtensions.toFirstUpper(sensor.toLowerCase());
                _builder.append(_firstUpper_5, "\t");
                _builder.append(": Double = 0.0");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.append("@Published var z");
                String _firstUpper_6 = StringExtensions.toFirstUpper(sensor.toLowerCase());
                _builder.append(_firstUpper_6, "\t");
                _builder.append(": Double = 0.0");
                _builder.newLineIfNotEmpty();
              }
            }
          }
        }
      }
      _builder.newLine();
      _builder.append("\t");
      _builder.append("static func getInstance() -> ModelFacade { ");
      _builder.newLine();
      _builder.append("\t\t");
      _builder.append("if instance == nil");
      _builder.newLine();
      _builder.append("\t     ");
      _builder.append("{ instance = ModelFacade() ");
      _builder.newLine();
      _builder.append("\t       ");
      {
        if (((((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length > 0) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 0))) {
          _builder.append("initialiseOclFile()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t       ");
          _builder.append("initialiseOclType()");
        }
      }
      _builder.append(" }");
      _builder.newLineIfNotEmpty();
      _builder.append("\t    ");
      _builder.append("return instance! }");
      _builder.newLine();
      _builder.append("\t                          ");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("init() { ");
      _builder.newLine();
      _builder.append("\t\t");
      _builder.append("// init");
      _builder.newLine();
      {
        if ((((((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length == 1) && (!Objects.equal(classPreference, classNamePersistent.get(0)))) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 1))) {
          _builder.append("\t\tdb = DB.obtainDatabase(path: \"\\(dbpath)/myDatabase.sqlite3\")");
          _builder.newLineIfNotEmpty();
          {
            for(final String className : classNamePersistent) {
              {
                boolean _equals_4 = Objects.equal(className, classPreference);
                if (_equals_4) {
                  _builder.append("\t\tcurrent");
                  _builder.append(className);
                  _builder.append(" = get");
                  _builder.append(className);
                  _builder.append("()");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t");
                  _builder.append("load");
                  _builder.append(className, "\t\t");
                  _builder.append("()");
                  _builder.newLineIfNotEmpty();
                } else {
                  _builder.append("\t\tload");
                  _builder.append(className);
                  _builder.append("()");
                  _builder.newLineIfNotEmpty();
                }
              }
            }
          }
        }
      }
      _builder.append("\t");
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t      ");
      _builder.newLine();
      {
        for(final String name_2 : classNameList) {
          {
            boolean _equals_5 = Objects.equal(name_2, classPreference);
            if (_equals_5) {
              _builder.append("\t@Published private var preference = ModelPreferencesManager()");
            }
          }
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("@Published var current");
          _builder.append(name_2, "\t");
          _builder.append(" : ");
          _builder.append(name_2, "\t");
          _builder.append("VO? = ");
          _builder.append(name_2, "\t");
          _builder.append("VO.default");
          _builder.append(name_2, "\t");
          _builder.append("VO()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("@Published var current");
          _builder.append(name_2, "\t");
          _builder.append("s : [");
          _builder.append(name_2, "\t");
          _builder.append("VO] = [");
          _builder.append(name_2, "\t");
          _builder.append("VO]()");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.newLine();
      {
        for(final Usecase u : useCaseList) {
          {
            if ((this._swiftClassifierElements.getTask(u).contains("createProfile") && classPreference.contains(this._swiftClassifierElements.getEntity(u)))) {
              _builder.append("    func create");
              _builder.append(classPreference);
              _builder.append("(x : ");
              _builder.append(classPreference);
              _builder.append("VO) {");
              _builder.newLineIfNotEmpty();
              _builder.append("        ");
              _builder.append("let res : ");
              _builder.append(classPreference, "        ");
              _builder.append(" = createByPK");
              _builder.append(classPreference, "        ");
              _builder.append("(key: x.");
              String _iD = this._swiftClassifierElements.getID(classPreference, idList);
              _builder.append(_iD, "        ");
              _builder.append(")");
              _builder.newLineIfNotEmpty();
              {
                for(final String par : allClassParameterList) {
                  {
                    int _indexOf_4 = par.indexOf("&");
                    int _plus_4 = (_indexOf_4 + 1);
                    String _substring_3 = par.substring(_plus_4);
                    boolean _equals_6 = Objects.equal(classPreference, _substring_3);
                    if (_equals_6) {
                      _builder.append("        res.");
                      String _substring_4 = par.substring(0, par.indexOf("."));
                      _builder.append(_substring_4);
                      _builder.append(" = x.");
                      String _substring_5 = par.substring(0, par.indexOf("."));
                      _builder.append(_substring_5);
                    }
                  }
                  _builder.newLineIfNotEmpty();
                }
              }
              _builder.newLine();
              _builder.append("        ");
              _builder.append("current");
              _builder.append(classPreference, "        ");
              _builder.append(" = x");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    ");
              _builder.append("current");
              String _entity = this._swiftClassifierElements.getEntity(u);
              _builder.append(_entity, "\t    ");
              _builder.append("s = [");
              String _entity_1 = this._swiftClassifierElements.getEntity(u);
              _builder.append(_entity_1, "\t    ");
              _builder.append("VO] ()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    ");
              _builder.append("current");
              String _entity_2 = this._swiftClassifierElements.getEntity(u);
              _builder.append(_entity_2, "\t    ");
              _builder.append("s.append(x)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    ");
              _builder.newLine();
              _builder.append("        ");
              _builder.append("preference.");
              String _lowerCase_2 = classPreference.toLowerCase();
              _builder.append(_lowerCase_2, "        ");
              _builder.append(" = x");
              _builder.newLineIfNotEmpty();
              _builder.append("    ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("    ");
              _builder.newLine();
              _builder.append("    ");
              _builder.append("func get");
              _builder.append(classPreference, "    ");
              _builder.append(" () -> ");
              _builder.append(classPreference, "    ");
              _builder.append("VO? {");
              _builder.newLineIfNotEmpty();
              _builder.append("    \t");
              _builder.append("current");
              _builder.append(classPreference, "    \t");
              _builder.append(" = preference.");
              String _lowerCase_3 = classPreference.toLowerCase();
              _builder.append(_lowerCase_3, "    \t");
              _builder.newLineIfNotEmpty();
              _builder.append("    \t");
              _builder.append("if (current");
              _builder.append(classPreference, "    \t");
              _builder.append(" != nil) {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    ");
              _builder.append("current");
              _builder.append(classPreference, "\t    ");
              _builder.append("s = [");
              _builder.append(classPreference, "\t    ");
              _builder.append("VO] ()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    ");
              _builder.append("current");
              _builder.append(classPreference, "\t    ");
              _builder.append("s.append(current");
              _builder.append(classPreference, "\t    ");
              _builder.append("!)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("        ");
              _builder.append("return current");
              _builder.append(classPreference, "        ");
              _builder.newLineIfNotEmpty();
              _builder.append("    ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("    ");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func cancelCreate");
              _builder.append(classPreference, "\t");
              _builder.append("() {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("//cancel function");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t");
              _builder.newLine();
            } else {
              if ((this._swiftClassifierElements.getTask(u).contains("create") && classNamePersistent.contains(this._swiftClassifierElements.getEntity(u)))) {
                _builder.append("\tfunc create");
                String _entity_3 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_3);
                _builder.append("(x : ");
                String _entity_4 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_4);
                _builder.append("VO) {");
                _builder.newLineIfNotEmpty();
                _builder.append("\t\t");
                _builder.append("let res : ");
                String _entity_5 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_5, "\t\t");
                _builder.append(" = createByPK");
                String _entity_6 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_6, "\t\t");
                _builder.append("(key: x.");
                String _iD_1 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                _builder.append(_iD_1, "\t\t");
                _builder.append(")");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                {
                  int _length_3 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
                  int _minus = (_length_3 - 1);
                  IntegerRange _upTo = new IntegerRange(0, _minus);
                  for(final Integer i : _upTo) {
                    {
                      String _get = allClassParameterList.get((i).intValue());
                      int _indexOf_5 = allClassParameterList.get((i).intValue()).indexOf("&");
                      int _plus_5 = (_indexOf_5 + 1);
                      String _substring_6 = _get.substring(_plus_5);
                      String _entity_7 = this._swiftClassifierElements.getEntity(u);
                      boolean _equals_7 = Objects.equal(_substring_6, _entity_7);
                      if (_equals_7) {
                        _builder.append("\t\tres.");
                        String _substring_7 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                        _builder.append(_substring_7, "\t");
                        _builder.append(" = x.");
                        String _substring_8 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                        _builder.append(_substring_8, "\t");
                        _builder.newLineIfNotEmpty();
                      }
                    }
                  }
                }
                _builder.append("\t    ");
                _builder.append("current");
                String _entity_8 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_8, "\t    ");
                _builder.append(" = x");
                _builder.newLineIfNotEmpty();
                _builder.newLine();
                _builder.append("\t    ");
                _builder.append("do { try db?.");
                String _firstLower_8 = StringExtensions.toFirstLower(u.getName());
                _builder.append(_firstLower_8, "\t    ");
                _builder.append("(");
                String _firstLower_9 = StringExtensions.toFirstLower(this._swiftClassifierElements.getEntity(u));
                _builder.append(_firstLower_9, "\t    ");
                _builder.append("vo: x) }");
                _builder.newLineIfNotEmpty();
                _builder.append("\t    ");
                _builder.append("catch { print(\"Error creating ");
                String _entity_9 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_9, "\t    ");
                _builder.append("\") }");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.append("}");
                _builder.newLine();
                _builder.append("\t");
                _builder.newLine();
                _builder.append("\t");
                _builder.append("func cancelCreate");
                String _entity_10 = this._swiftClassifierElements.getEntity(u);
                _builder.append(_entity_10, "\t");
                _builder.append("() {");
                _builder.newLineIfNotEmpty();
                _builder.append("\t\t");
                _builder.append("//cancel function");
                _builder.newLine();
                _builder.append("\t");
                _builder.append("}");
                _builder.newLine();
                _builder.newLine();
              } else {
                if ((this._swiftClassifierElements.getTask(u).contains("delete") && classNamePersistent.contains(this._swiftClassifierElements.getEntity(u)))) {
                  _builder.append("\tfunc delete");
                  String _entity_11 = this._swiftClassifierElements.getEntity(u);
                  _builder.append(_entity_11);
                  _builder.append("(id : ");
                  String _iDType = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList), idList);
                  _builder.append(_iDType);
                  _builder.append(") {");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t ");
                  _builder.append("if db != nil");
                  _builder.newLine();
                  _builder.append("\t      ");
                  _builder.append("{ db!.");
                  String _firstLower_10 = StringExtensions.toFirstLower(u.getName());
                  _builder.append(_firstLower_10, "\t      ");
                  _builder.append("(val: id) }");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t     \t");
                  _builder.append("current");
                  String _entity_12 = this._swiftClassifierElements.getEntity(u);
                  _builder.append(_entity_12, "\t     \t");
                  _builder.append(" = nil");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t");
                  _builder.append("}");
                  _builder.newLine();
                  _builder.append("\t\t");
                  _builder.newLine();
                  _builder.append("\t");
                  _builder.append("func cancelDelete");
                  String _entity_13 = this._swiftClassifierElements.getEntity(u);
                  _builder.append(_entity_13, "\t");
                  _builder.append("() {");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t\t");
                  _builder.append("//cancel function");
                  _builder.newLine();
                  _builder.append("\t");
                  _builder.append("}");
                  _builder.newLine();
                  _builder.append("\t");
                  _builder.newLine();
                } else {
                  if ((this._swiftClassifierElements.getTask(u).contains("list") && classNamePersistent.contains(this._swiftClassifierElements.getEntity(u)))) {
                  } else {
                    if ((this._swiftClassifierElements.getTask(u).contains("edit") && classNamePersistent.contains(this._swiftClassifierElements.getEntity(u)))) {
                      _builder.append("\tfunc cancelEdit");
                      String _entity_14 = this._swiftClassifierElements.getEntity(u);
                      _builder.append(_entity_14);
                      _builder.append("() {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t");
                      _builder.append("//cancel function");
                      _builder.newLine();
                      _builder.append("}");
                      _builder.newLine();
                      _builder.newLine();
                    } else {
                      if ((this._swiftClassifierElements.getTask(u).contains("CRUD") && classNamePersistent.contains(this._swiftClassifierElements.getEntity(u)))) {
                        _builder.append("\tfunc create");
                        String _entity_15 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_15);
                        _builder.append("(x : ");
                        String _entity_16 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_16);
                        _builder.append("VO) {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("let res : ");
                        String _entity_17 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_17, "\t\t  ");
                        _builder.append(" = createByPK");
                        String _entity_18 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_18, "\t\t  ");
                        _builder.append("(key: x.");
                        String _iD_2 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                        _builder.append(_iD_2, "\t\t  ");
                        _builder.append(")");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t");
                        {
                          int _length_4 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
                          int _minus_1 = (_length_4 - 1);
                          IntegerRange _upTo_1 = new IntegerRange(0, _minus_1);
                          for(final Integer i_1 : _upTo_1) {
                            {
                              String _get_1 = allClassParameterList.get((i_1).intValue());
                              int _indexOf_6 = allClassParameterList.get((i_1).intValue()).indexOf("&");
                              int _plus_6 = (_indexOf_6 + 1);
                              String _substring_9 = _get_1.substring(_plus_6);
                              String _entity_19 = this._swiftClassifierElements.getEntity(u);
                              boolean _equals_8 = Objects.equal(_substring_9, _entity_19);
                              if (_equals_8) {
                                _builder.append("\t\tres.");
                                String _substring_10 = allClassParameterList.get((i_1).intValue()).substring(0, allClassParameterList.get((i_1).intValue()).indexOf("."));
                                _builder.append(_substring_10, "\t\t");
                                _builder.append(" = x.");
                                String _substring_11 = allClassParameterList.get((i_1).intValue()).substring(0, allClassParameterList.get((i_1).intValue()).indexOf("."));
                                _builder.append(_substring_11, "\t\t");
                                _builder.newLineIfNotEmpty();
                              }
                            }
                          }
                        }
                        _builder.append("\t\t  ");
                        _builder.append("current");
                        String _entity_20 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_20, "\t\t  ");
                        _builder.append(" = x");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("do { try db?.create");
                        String _entity_21 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_21, "\t\t  ");
                        _builder.append("(");
                        String _firstLower_11 = StringExtensions.toFirstLower(this._swiftClassifierElements.getEntity(u));
                        _builder.append(_firstLower_11, "\t\t  ");
                        _builder.append("vo: x) }");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("catch { print(\"Error creating ");
                        String _entity_22 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_22, "\t\t  ");
                        _builder.append("\") }");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t");
                        _builder.append("}");
                        _builder.newLine();
                        _builder.append("\t\t");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("func cancelCreate");
                        String _entity_23 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_23, "\t");
                        _builder.append("() {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t");
                        _builder.append("//cancel function");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("}");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("func delete");
                        String _entity_24 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_24, "\t");
                        _builder.append("(id : ");
                        String _iDType_1 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList), idList);
                        _builder.append(_iDType_1, "\t");
                        _builder.append(") {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t  ");
                        _builder.append("if db != nil");
                        _builder.newLine();
                        _builder.append("\t      ");
                        _builder.append("{ db!.delete");
                        String _entity_25 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_25, "\t      ");
                        _builder.append("(val: id) }");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t     \t");
                        _builder.append("current");
                        String _entity_26 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_26, "\t     \t");
                        _builder.append(" = nil");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t");
                        _builder.append("}");
                        _builder.newLine();
                        _builder.append("\t\t");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("func cancelDelete");
                        String _entity_27 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_27, "\t");
                        _builder.append("() {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t");
                        _builder.append("//cancel function");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("}");
                        _builder.newLine();
                        _builder.append("\t\t\t");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("func cancelEdit");
                        String _entity_28 = this._swiftClassifierElements.getEntity(u);
                        _builder.append(_entity_28, "\t");
                        _builder.append("() {");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t");
                        _builder.append("//cancel function");
                        _builder.newLine();
                        _builder.append("\t");
                        _builder.append("}");
                        _builder.newLine();
                        _builder.newLine();
                      } else {
                        if ((this._swiftClassifierElements.getTask(u).contains("searchBy") && classNamePersistent.contains(this._swiftClassifierElements.getEntity(u)))) {
                          _builder.append("\tfunc cancel");
                          String _firstUpper_7 = StringExtensions.toFirstUpper(u.getName());
                          _builder.append(_firstUpper_7);
                          _builder.append("() {");
                          _builder.newLineIfNotEmpty();
                          _builder.append("\t");
                          _builder.append("//cancel function");
                          _builder.newLine();
                          _builder.append("}");
                          _builder.newLine();
                          _builder.newLine();
                        } else {
                          if ((((this._swiftClassifierElements.getTask(u).contains("add") || this._swiftClassifierElements.getTask(u).contains("remove")) && (!featureClassName.isEmpty())) && classNamePersistent.contains(featureClassName.get(0)))) {
                            _builder.append("  func ");
                            String _name = u.getName();
                            _builder.append(_name);
                            _builder.append("(x: ");
                            String _iDType_2 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(1), idList), idList);
                            _builder.append(_iDType_2);
                            _builder.append(", y: ");
                            String _iDType_3 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(0), idList), idList);
                            _builder.append(_iDType_3);
                            _builder.append(") {");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t\t  ");
                            _builder.append("if db != nil");
                            _builder.newLine();
                            _builder.append("\t      ");
                            _builder.append("{ db!.");
                            String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
                            _builder.append(_lastSegment, "\t      ");
                            _builder.append("(");
                            {
                              boolean _contains_1 = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment().contains("add");
                              if (_contains_1) {
                                String _iD_3 = this._swiftClassifierElements.getID(featureClassName.get(1), idList);
                                _builder.append(_iD_3, "\t      ");
                                _builder.append(" : x, ");
                              }
                            }
                            String _iD_4 = this._swiftClassifierElements.getID(featureClassName.get(0), idList);
                            _builder.append(_iD_4, "\t      ");
                            _builder.append(" : y) }");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t    \t");
                            _builder.append("let ");
                            String _firstLower_12 = StringExtensions.toFirstLower(featureClassName.get(1));
                            _builder.append(_firstLower_12, "\t    \t");
                            _builder.append("obj : ");
                            String _get_2 = featureClassName.get(1);
                            _builder.append(_get_2, "\t    \t");
                            _builder.append("? = ");
                            String _get_3 = featureClassName.get(1);
                            _builder.append(_get_3, "\t    \t");
                            _builder.append(".getByPK");
                            String _get_4 = featureClassName.get(1);
                            _builder.append(_get_4, "\t    \t");
                            _builder.append("(index : x)");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t    \t");
                            _builder.append("let ");
                            String _firstLower_13 = StringExtensions.toFirstLower(featureClassName.get(0));
                            _builder.append(_firstLower_13, "\t    \t");
                            _builder.append("obj : ");
                            String _get_5 = featureClassName.get(0);
                            _builder.append(_get_5, "\t    \t");
                            _builder.append("? = ");
                            String _get_6 = featureClassName.get(0);
                            _builder.append(_get_6, "\t    \t");
                            _builder.append(".getByPK");
                            String _get_7 = featureClassName.get(0);
                            _builder.append(_get_7, "\t    \t");
                            _builder.append("(index : y)");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t      ");
                            _builder.append("if ");
                            String _firstLower_14 = StringExtensions.toFirstLower(featureClassName.get(1));
                            _builder.append(_firstLower_14, "\t      ");
                            _builder.append("obj != nil");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t      ");
                            _builder.append("{ current");
                            String _get_8 = featureClassName.get(1);
                            _builder.append(_get_8, "\t      ");
                            _builder.append(" = ");
                            String _get_9 = featureClassName.get(1);
                            _builder.append(_get_9, "\t      ");
                            _builder.append("VO(x : ");
                            String _firstLower_15 = StringExtensions.toFirstLower(featureClassName.get(1));
                            _builder.append(_firstLower_15, "\t      ");
                            _builder.append("obj!) ");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t      \t");
                            _builder.append("current");
                            String _get_10 = featureClassName.get(0);
                            _builder.append(_get_10, "\t      \t");
                            _builder.append(" = ");
                            String _get_11 = featureClassName.get(0);
                            _builder.append(_get_11, "\t      \t");
                            _builder.append("VO(x : ");
                            String _firstLower_16 = StringExtensions.toFirstLower(featureClassName.get(0));
                            _builder.append(_firstLower_16, "\t      \t");
                            _builder.append("obj!) ");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t      ");
                            _builder.append("}");
                            _builder.newLine();
                            _builder.append("\t");
                            _builder.append("}");
                            _builder.newLine();
                            _builder.append("\t  ");
                            _builder.newLine();
                            _builder.append("\t");
                            _builder.append("func cancel");
                            String _firstUpper_8 = StringExtensions.toFirstUpper(u.getName());
                            _builder.append(_firstUpper_8, "\t");
                            _builder.append("() {");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t\t");
                            _builder.append("//cancel function");
                            _builder.newLine();
                            _builder.append("\t");
                            _builder.append("}");
                            _builder.newLine();
                            _builder.newLine();
                          } else {
                            if ((this._swiftClassifierElements.getTask(u).contains("create") && classNameCloud.contains(this._swiftClassifierElements.getEntity(u)))) {
                              _builder.append("\tfunc create");
                              String _entity_29 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_29);
                              _builder.append("(x : ");
                              String _entity_30 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_30);
                              _builder.append("VO) {");
                              _builder.newLineIfNotEmpty();
                              _builder.append("\t\t   ");
                              _builder.append("if let obj = get");
                              String _entity_31 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_31, "\t\t   ");
                              _builder.append("ByPK(val: x.");
                              String _iD_5 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                              _builder.append(_iD_5, "\t\t   ");
                              _builder.append(")");
                              _builder.newLineIfNotEmpty();
                              _builder.append("\t\t   ");
                              _builder.append("{ cdb.persist");
                              String _entity_32 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_32, "\t\t   ");
                              _builder.append("(x: obj) }");
                              _builder.newLineIfNotEmpty();
                              _builder.append("\t\t   ");
                              _builder.append("else {");
                              _builder.newLine();
                              _builder.append("\t\t   ");
                              _builder.append("let item : ");
                              String _entity_33 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_33, "\t\t   ");
                              _builder.append(" = createByPK");
                              String _entity_34 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_34, "\t\t   ");
                              _builder.append("(key: x.");
                              String _iD_6 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                              _builder.append(_iD_6, "\t\t   ");
                              _builder.append(")");
                              _builder.newLineIfNotEmpty();
                              {
                                for(final String bean_1 : allClassParameterList) {
                                  {
                                    int _indexOf_7 = bean_1.indexOf("&");
                                    int _plus_7 = (_indexOf_7 + 1);
                                    String _substring_12 = bean_1.substring(_plus_7);
                                    String _entity_35 = this._swiftClassifierElements.getEntity(u);
                                    boolean _equals_9 = Objects.equal(_substring_12, _entity_35);
                                    if (_equals_9) {
                                      {
                                        String _substring_13 = bean_1.substring(0, bean_1.indexOf("."));
                                        Boolean _checkID = this._swiftClassifierElements.checkID(idList, this._swiftClassifierElements.getEntity(u));
                                        boolean _notEquals = (!Objects.equal(_substring_13, _checkID));
                                        if (_notEquals) {
                                          _builder.append("\t\t item.");
                                          String _substring_14 = bean_1.substring(0, bean_1.indexOf("."));
                                          _builder.append(_substring_14);
                                          _builder.append(" = x.get");
                                          String _firstUpper_9 = StringExtensions.toFirstUpper(bean_1.substring(0, bean_1.indexOf(".")));
                                          _builder.append(_firstUpper_9);
                                          _builder.append("()");
                                        }
                                      }
                                    }
                                  }
                                  _builder.newLineIfNotEmpty();
                                }
                              }
                              _builder.append("\t\t   ");
                              _builder.append("cdb.persist");
                              String _entity_36 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_36, "\t\t   ");
                              _builder.append("(x: item)");
                              _builder.newLineIfNotEmpty();
                              _builder.append("\t\t   ");
                              _builder.append("}");
                              _builder.newLine();
                              _builder.append("\t     ");
                              _builder.append("current");
                              String _entity_37 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_37, "\t     ");
                              _builder.append(" = x");
                              _builder.newLineIfNotEmpty();
                              _builder.append("\t");
                              _builder.append("}");
                              _builder.newLine();
                              _builder.newLine();
                              _builder.append("\t");
                              _builder.append("func cancelCreate");
                              String _entity_38 = this._swiftClassifierElements.getEntity(u);
                              _builder.append(_entity_38, "\t");
                              _builder.append("() {");
                              _builder.newLineIfNotEmpty();
                              _builder.append("\t\t");
                              _builder.append("//cancel function");
                              _builder.newLine();
                              _builder.append("\t");
                              _builder.append("}");
                              _builder.newLine();
                              _builder.newLine();
                            } else {
                              if ((this._swiftClassifierElements.getTask(u).contains("delete") && classNameCloud.contains(this._swiftClassifierElements.getEntity(u)))) {
                                _builder.append("\tfunc delete");
                                String _entity_39 = this._swiftClassifierElements.getEntity(u);
                                _builder.append(_entity_39);
                                _builder.append("(id : String) {");
                                _builder.newLineIfNotEmpty();
                                _builder.append("\t  \t  ");
                                _builder.append("if let obj = get");
                                String _entity_40 = this._swiftClassifierElements.getEntity(u);
                                _builder.append(_entity_40, "\t  \t  ");
                                _builder.append("ByPK(val: id)");
                                _builder.newLineIfNotEmpty();
                                _builder.append("\t      ");
                                _builder.append("{ cdb.delete");
                                String _entity_41 = this._swiftClassifierElements.getEntity(u);
                                _builder.append(_entity_41, "\t      ");
                                _builder.append("(x: obj) }");
                                _builder.newLineIfNotEmpty();
                                _builder.append("\t");
                                _builder.append("}");
                                _builder.newLine();
                                _builder.append("\t\t");
                                _builder.newLine();
                                _builder.append("\t");
                                _builder.append("func cancelDelete");
                                String _entity_42 = this._swiftClassifierElements.getEntity(u);
                                _builder.append(_entity_42, "\t");
                                _builder.append("() {");
                                _builder.newLineIfNotEmpty();
                                _builder.append("\t\t");
                                _builder.newLine();
                                _builder.append("\t");
                                _builder.append("}");
                                _builder.newLine();
                                _builder.newLine();
                              } else {
                                if ((this._swiftClassifierElements.getTask(u).contains("list") && classNameCloud.contains(this._swiftClassifierElements.getEntity(u)))) {
                                } else {
                                  if ((this._swiftClassifierElements.getTask(u).contains("edit") && classNameCloud.contains(this._swiftClassifierElements.getEntity(u)))) {
                                    _builder.append("\t\tfunc cancelEdit");
                                    String _entity_43 = this._swiftClassifierElements.getEntity(u);
                                    _builder.append(_entity_43);
                                    _builder.append("() {");
                                    _builder.newLineIfNotEmpty();
                                    _builder.append("\t");
                                    _builder.append("//cancel function");
                                    _builder.newLine();
                                    _builder.append("}");
                                    _builder.newLine();
                                    _builder.newLine();
                                  } else {
                                    if ((this._swiftClassifierElements.getTask(u).contains("CRUD") && classNameCloud.contains(this._swiftClassifierElements.getEntity(u)))) {
                                      _builder.append("\t\tfunc create");
                                      String _entity_44 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_44);
                                      _builder.append("(x : ");
                                      String _entity_45 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_45);
                                      _builder.append("VO) {");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t    ");
                                      _builder.append("if let obj = get");
                                      String _entity_46 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_46, "\t\t    ");
                                      _builder.append("ByPK(val: x.");
                                      String _iD_7 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                                      _builder.append(_iD_7, "\t\t    ");
                                      _builder.append(")");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t\t");
                                      _builder.append("{ cdb.persist");
                                      String _entity_47 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_47, "\t\t\t");
                                      _builder.append("(x: obj) }");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t\t");
                                      _builder.append("else {");
                                      _builder.newLine();
                                      _builder.append("\t\t\t");
                                      _builder.append("let item : ");
                                      String _entity_48 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_48, "\t\t\t");
                                      _builder.append(" = createByPK");
                                      String _entity_49 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_49, "\t\t\t");
                                      _builder.append("(key: x.");
                                      String _iD_8 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                                      _builder.append(_iD_8, "\t\t\t");
                                      _builder.append(")");
                                      _builder.newLineIfNotEmpty();
                                      {
                                        for(final String bean_2 : allClassParameterList) {
                                          {
                                            int _indexOf_8 = bean_2.indexOf("&");
                                            int _plus_8 = (_indexOf_8 + 1);
                                            String _substring_15 = bean_2.substring(_plus_8);
                                            String _entity_50 = this._swiftClassifierElements.getEntity(u);
                                            boolean _equals_10 = Objects.equal(_substring_15, _entity_50);
                                            if (_equals_10) {
                                              {
                                                String _substring_16 = bean_2.substring(0, bean_2.indexOf("."));
                                                Boolean _checkID_1 = this._swiftClassifierElements.checkID(idList, this._swiftClassifierElements.getEntity(u));
                                                boolean _notEquals_1 = (!Objects.equal(_substring_16, _checkID_1));
                                                if (_notEquals_1) {
                                                  _builder.append("\t\t      item.");
                                                  String _substring_17 = bean_2.substring(0, bean_2.indexOf("."));
                                                  _builder.append(_substring_17);
                                                  _builder.append(" = x.get");
                                                  String _firstUpper_10 = StringExtensions.toFirstUpper(bean_2.substring(0, bean_2.indexOf(".")));
                                                  _builder.append(_firstUpper_10);
                                                  _builder.append("()");
                                                }
                                              }
                                            }
                                          }
                                          _builder.newLineIfNotEmpty();
                                        }
                                      }
                                      _builder.append("\t\t\t");
                                      _builder.append("cdb.persist");
                                      String _entity_51 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_51, "\t\t\t");
                                      _builder.append("(x: item)");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t\t");
                                      _builder.append("}");
                                      _builder.newLine();
                                      _builder.append("\t\t\t");
                                      _builder.append("current");
                                      String _entity_52 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_52, "\t\t\t");
                                      _builder.append(" = x");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t");
                                      _builder.append("}");
                                      _builder.newLine();
                                      _builder.append("\t\t\t");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("func cancelCreate");
                                      String _entity_53 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_53, "\t");
                                      _builder.append("() {");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t");
                                      _builder.append("//cancel function");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("}");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("func delete");
                                      String _entity_54 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_54, "\t");
                                      _builder.append("(id : String) {");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t");
                                      _builder.append("if let obj = get");
                                      String _entity_55 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_55, "\t\t");
                                      _builder.append("ByPK(val: id)");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t");
                                      _builder.append("{ cdb.delete");
                                      String _entity_56 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_56, "\t\t");
                                      _builder.append("(x: obj) }");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t");
                                      _builder.append("}");
                                      _builder.newLine();
                                      _builder.append("\t\t");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("func cancelDelete");
                                      String _entity_57 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_57, "\t");
                                      _builder.append("() {");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t");
                                      _builder.append("//cancel function");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("}");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("func cancelEdit");
                                      String _entity_58 = this._swiftClassifierElements.getEntity(u);
                                      _builder.append(_entity_58, "\t");
                                      _builder.append("() {");
                                      _builder.newLineIfNotEmpty();
                                      _builder.append("\t\t");
                                      _builder.append("//cancel function");
                                      _builder.newLine();
                                      _builder.append("\t");
                                      _builder.append("}");
                                      _builder.newLine();
                                      _builder.newLine();
                                    } else {
                                      if ((this._swiftClassifierElements.getTask(u).contains("searchBy") && classNameCloud.contains(this._swiftClassifierElements.getEntity(u)))) {
                                        _builder.append("\t\tfunc cancel");
                                        String _firstUpper_11 = StringExtensions.toFirstUpper(u.getName());
                                        _builder.append(_firstUpper_11);
                                        _builder.append("() {");
                                        _builder.newLineIfNotEmpty();
                                        _builder.append("\t");
                                        _builder.append("//cancel function");
                                        _builder.newLine();
                                        _builder.append("}");
                                        _builder.newLine();
                                        _builder.newLine();
                                      } else {
                                        if (((this._swiftClassifierElements.getTask(u).contains("add") && (!featureClassName.isEmpty())) && classNameCloud.contains(featureClassName.get(0)))) {
                                          _builder.append("  func ");
                                          String _firstLower_17 = StringExtensions.toFirstLower(u.getName());
                                          _builder.append(_firstLower_17);
                                          _builder.append("(x: ");
                                          String _iDType_4 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(1), idList), idList);
                                          _builder.append(_iDType_4);
                                          _builder.append(", y: ");
                                          String _iDType_5 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(0), idList), idList);
                                          _builder.append(_iDType_5);
                                          _builder.append(") {");
                                          _builder.newLineIfNotEmpty();
                                          _builder.append("\t\t");
                                          _builder.append("if let obj = get");
                                          String _get_12 = featureClassName.get(0);
                                          _builder.append(_get_12, "\t\t");
                                          _builder.append("ByPK(val: y) {");
                                          _builder.newLineIfNotEmpty();
                                          _builder.append("\t\t");
                                          _builder.append("obj.");
                                          String _iD_9 = this._swiftClassifierElements.getID(featureClassName.get(1), idList);
                                          _builder.append(_iD_9, "\t\t");
                                          _builder.append(" = x");
                                          _builder.newLineIfNotEmpty();
                                          _builder.append("\t\t");
                                          _builder.append("cdb.persist");
                                          String _get_13 = featureClassName.get(0);
                                          _builder.append(_get_13, "\t\t");
                                          _builder.append("(x: obj)");
                                          _builder.newLineIfNotEmpty();
                                          _builder.append("\t\t");
                                          _builder.append("}");
                                          _builder.newLine();
                                          {
                                            boolean _contains_2 = classNameCloud.contains(featureClassName.get(1));
                                            if (_contains_2) {
                                              _builder.append("\t\tif let obj2 = get");
                                              String _get_14 = featureClassName.get(1);
                                              _builder.append(_get_14);
                                              _builder.append("ByPK(val: x) {");
                                              _builder.newLineIfNotEmpty();
                                              _builder.append("\t\t\t");
                                              _builder.append("cdb.persist");
                                              String _get_15 = featureClassName.get(1);
                                              _builder.append(_get_15, "\t\t\t");
                                              _builder.append("(x: obj2)");
                                              _builder.newLineIfNotEmpty();
                                              _builder.append("\t\t");
                                              _builder.append("}");
                                              _builder.newLine();
                                            }
                                          }
                                          _builder.append("\t");
                                          _builder.append("}");
                                          _builder.newLine();
                                          _builder.append("\t");
                                          _builder.newLine();
                                          _builder.append("\t");
                                          _builder.append("func cancel");
                                          String _firstUpper_12 = StringExtensions.toFirstUpper(u.getName());
                                          _builder.append(_firstUpper_12, "\t");
                                          _builder.append("() {");
                                          _builder.newLineIfNotEmpty();
                                          _builder.append("\t\t");
                                          _builder.append("//cancel function");
                                          _builder.newLine();
                                          _builder.append("\t");
                                          _builder.append("}");
                                          _builder.newLine();
                                          _builder.append("\t");
                                          _builder.newLine();
                                        } else {
                                          if (((this._swiftClassifierElements.getTask(u).contains("remove") && (!featureClassName.isEmpty())) && classNameCloud.contains(featureClassName.get(0)))) {
                                            _builder.append("  func ");
                                            String _firstLower_18 = StringExtensions.toFirstLower(u.getName());
                                            _builder.append(_firstLower_18);
                                            _builder.append("(x: ");
                                            String _iDType_6 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(1), idList), idList);
                                            _builder.append(_iDType_6);
                                            _builder.append(", y: ");
                                            String _iDType_7 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(0), idList), idList);
                                            _builder.append(_iDType_7);
                                            _builder.append(") {");
                                            _builder.newLineIfNotEmpty();
                                            _builder.append("\t\t");
                                            _builder.append("if let obj = get");
                                            String _get_16 = featureClassName.get(0);
                                            _builder.append(_get_16, "\t\t");
                                            _builder.append("ByPK(val: y) {");
                                            _builder.newLineIfNotEmpty();
                                            _builder.append("\t\t");
                                            _builder.append("obj.");
                                            String _iD_10 = this._swiftClassifierElements.getID(featureClassName.get(1), idList);
                                            _builder.append(_iD_10, "\t\t");
                                            _builder.append(" = \"NULL\"");
                                            _builder.newLineIfNotEmpty();
                                            _builder.append("\t\t");
                                            _builder.append("cdb.persist");
                                            String _get_17 = featureClassName.get(0);
                                            _builder.append(_get_17, "\t\t");
                                            _builder.append("(x: obj)");
                                            _builder.newLineIfNotEmpty();
                                            _builder.append("\t\t");
                                            _builder.append("}");
                                            _builder.newLine();
                                            {
                                              boolean _contains_3 = classNameCloud.contains(featureClassName.get(1));
                                              if (_contains_3) {
                                                _builder.append("\t\tif let obj2 = get");
                                                String _get_18 = featureClassName.get(1);
                                                _builder.append(_get_18);
                                                _builder.append("ByPK(val: x) {");
                                                _builder.newLineIfNotEmpty();
                                                _builder.append("\t\t");
                                                _builder.append("cdb.persist");
                                                String _get_19 = featureClassName.get(1);
                                                _builder.append(_get_19, "\t\t");
                                                _builder.append("(x: obj2)");
                                                _builder.newLineIfNotEmpty();
                                                _builder.append("\t\t");
                                                _builder.append("}");
                                                _builder.newLine();
                                              }
                                            }
                                            _builder.append("\t");
                                            _builder.append("}");
                                            _builder.newLine();
                                            _builder.append("\t\t");
                                            _builder.newLine();
                                            _builder.append("\t");
                                            _builder.append("func cancel");
                                            String _firstUpper_13 = StringExtensions.toFirstUpper(u.getName());
                                            _builder.append(_firstUpper_13, "\t");
                                            _builder.append("() {");
                                            _builder.newLineIfNotEmpty();
                                            _builder.append("\t\t");
                                            _builder.append("//cancel function");
                                            _builder.newLine();
                                            _builder.append("\t");
                                            _builder.append("}");
                                            _builder.newLine();
                                            _builder.newLine();
                                          } else {
                                            boolean _contains_4 = this._swiftClassifierElements.getTask(u).contains("classify");
                                            if (_contains_4) {
                                              {
                                                EList<UsecaseBodyElement> _usecaseBodyElement = u.getUsecaseBodyElement();
                                                for(final UsecaseBodyElement item : _usecaseBodyElement) {
                                                  {
                                                    if ((item instanceof MachineLearning)) {
                                                      {
                                                        String _string = ((MachineLearning)item).getType().toString();
                                                        boolean _equals_11 = Objects.equal(_string, "image");
                                                        if (_equals_11) {
                                                          _builder.append("    func ");
                                                          String _lastSegment_1 = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
                                                          _builder.append(_lastSegment_1);
                                                          _builder.append("(x : ");
                                                          String _iDType_8 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList), idList);
                                                          _builder.append(_iDType_8);
                                                          _builder.append(") -> String {");
                                                          _builder.newLineIfNotEmpty();
                                                          _builder.append("        ");
                                                          _builder.append("guard let obj = get");
                                                          String _entity_59 = this._swiftClassifierElements.getEntity(u);
                                                          _builder.append(_entity_59, "        ");
                                                          _builder.append("ByPK(val: x)");
                                                          _builder.newLineIfNotEmpty();
                                                          _builder.append("        ");
                                                          _builder.append("else {");
                                                          _builder.newLine();
                                                          _builder.append("            ");
                                                          _builder.append("return \"Please selsect valid ");
                                                          String _iD_11 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                                                          _builder.append(_iD_11, "            ");
                                                          _builder.append("\"");
                                                          _builder.newLineIfNotEmpty();
                                                          _builder.append("        ");
                                                          _builder.append("}");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.newLine();
                                                          _builder.append("\t\t");
                                                          _builder.append("let dataDecoded = Data(base64Encoded: obj.");
                                                          {
                                                            for(final String element : allClassParameterList) {
                                                              {
                                                                int _indexOf_9 = element.indexOf("&");
                                                                int _plus_9 = (_indexOf_9 + 1);
                                                                String _substring_18 = element.substring(_plus_9);
                                                                String _entity_60 = this._swiftClassifierElements.getEntity(u);
                                                                boolean _equals_12 = Objects.equal(_substring_18, _entity_60);
                                                                if (_equals_12) {
                                                                  {
                                                                    int _indexOf_10 = element.indexOf(".");
                                                                    int _plus_10 = (_indexOf_10 + 1);
                                                                    String _substring_19 = element.substring(_plus_10, element.indexOf("&"));
                                                                    boolean _equals_13 = Objects.equal(_substring_19, "Bitmap");
                                                                    if (_equals_13) {
                                                                      String _substring_20 = element.substring(0, element.indexOf("."));
                                                                      _builder.append(_substring_20, "\t\t");
                                                                    }
                                                                  }
                                                                }
                                                              }
                                                            }
                                                          }
                                                          _builder.append(", options: .ignoreUnknownCharacters)");
                                                          _builder.newLineIfNotEmpty();
                                                          _builder.append("\t\t");
                                                          _builder.append("let decodedimage:UIImage = UIImage(data: dataDecoded! as Data)!");
                                                          _builder.newLine();
                                                          _builder.append("        \t\t");
                                                          _builder.newLine();
                                                          _builder.append("    \t");
                                                          _builder.append("guard let pixelBuffer = decodedimage.pixelBuffer() else {");
                                                          _builder.newLine();
                                                          _builder.append("        \t");
                                                          _builder.append("return \"Error\"");
                                                          _builder.newLine();
                                                          _builder.append("    \t");
                                                          _builder.append("}");
                                                          _builder.newLine();
                                                          _builder.append("    ");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("// Hands over the pixel buffer to ModelDatahandler to perform inference");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("let inferencesResults = modelParser?.runModel(onFrame: pixelBuffer)");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("// Formats inferences and resturns the results");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("guard let firstInference = inferencesResults else {");
                                                          _builder.newLine();
                                                          _builder.append("          ");
                                                          _builder.append("return \"Error\"");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("}");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("obj.");
                                                          String _derived = this._swiftClassifierElements.getDerived(this._swiftClassifierElements.getEntity(u), derivedList);
                                                          _builder.append(_derived, "        ");
                                                          _builder.append(" = firstInference[0].label");
                                                          _builder.newLineIfNotEmpty();
                                                          _builder.append("        ");
                                                          _builder.append("persist");
                                                          String _entity_61 = this._swiftClassifierElements.getEntity(u);
                                                          _builder.append(_entity_61, "        ");
                                                          _builder.append("(x: obj)");
                                                          _builder.newLineIfNotEmpty();
                                                          _builder.append("        ");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.append("return firstInference[0].label");
                                                          _builder.newLine();
                                                          _builder.append("        ");
                                                          _builder.newLine();
                                                          _builder.append("    ");
                                                          _builder.append("}");
                                                          _builder.newLine();
                                                          _builder.append("    ");
                                                          _builder.newLine();
                                                        } else {
                                                          String _string_1 = ((MachineLearning)item).getType().toString();
                                                          boolean _equals_14 = Objects.equal(_string_1, "numData");
                                                          if (_equals_14) {
                                                            {
                                                              EList<UsecaseBodyElement> _usecaseBodyElement_1 = u.getUsecaseBodyElement();
                                                              for(final UsecaseBodyElement element_1 : _usecaseBodyElement_1) {
                                                                {
                                                                  if ((element_1 instanceof MachineLearning)) {
                                                                    _builder.append("    func ");
                                                                    String _lastSegment_2 = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
                                                                    _builder.append(_lastSegment_2);
                                                                    _builder.append("(x : ");
                                                                    String _iDType_9 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList), idList);
                                                                    _builder.append(_iDType_9);
                                                                    _builder.append(") -> String {");
                                                                    _builder.newLineIfNotEmpty();
                                                                    _builder.append("        ");
                                                                    _builder.append("guard let ");
                                                                    {
                                                                      EList<ParameterDeclaration> _params = u.getParams();
                                                                      for(final ParameterDeclaration par_1 : _params) {
                                                                        {
                                                                          Classifier _ref = par_1.getType().getRef();
                                                                          if ((_ref instanceof org.xtext.example.mobile.Class)) {
                                                                            String _name_1 = par_1.getName();
                                                                            _builder.append(_name_1, "        ");
                                                                          }
                                                                        }
                                                                      }
                                                                    }
                                                                    _builder.append(" = get");
                                                                    String _entity_62 = this._swiftClassifierElements.getEntity(u);
                                                                    _builder.append(_entity_62, "        ");
                                                                    _builder.append("ByPK(val: x)");
                                                                    _builder.newLineIfNotEmpty();
                                                                    _builder.append("        ");
                                                                    _builder.append("else {");
                                                                    _builder.newLine();
                                                                    _builder.append("            ");
                                                                    _builder.append("return \"Please selsect valid ");
                                                                    String _iD_12 = this._swiftClassifierElements.getID(this._swiftClassifierElements.getEntity(u), idList);
                                                                    _builder.append(_iD_12, "            ");
                                                                    _builder.append("\"");
                                                                    _builder.newLineIfNotEmpty();
                                                                    _builder.append("        ");
                                                                    _builder.append("}");
                                                                    _builder.newLine();
                                                                    _builder.append("        ");
                                                                    _builder.newLine();
                                                                    _builder.append("        ");
                                                                    _builder.append("guard let result = self.modelParser?.runModel(");
                                                                    _builder.newLine();
                                                                    {
                                                                      int _length_5 = ((Object[])Conversions.unwrapArray(((MachineLearning)element_1).getInputs(), Object.class)).length;
                                                                      int _minus_2 = (_length_5 - 1);
                                                                      IntegerRange _upTo_2 = new IntegerRange(0, _minus_2);
                                                                      boolean _hasElements = false;
                                                                      for(final Integer i_2 : _upTo_2) {
                                                                        if (!_hasElements) {
                                                                          _hasElements = true;
                                                                        } else {
                                                                          _builder.appendImmediate(",", "");
                                                                        }
                                                                        _builder.append("          input");
                                                                        _builder.append(i_2);
                                                                        _builder.append(": Float(");
                                                                        Object _bring = this._expressionNumDataSwift.bring(((MachineLearning)element_1).getInputs().get((i_2).intValue()));
                                                                        _builder.append(_bring);
                                                                        _builder.append(")");
                                                                        _builder.newLineIfNotEmpty();
                                                                      }
                                                                    }
                                                                    _builder.append("        ");
                                                                    _builder.append(") else{");
                                                                    _builder.newLine();
                                                                    _builder.append("            ");
                                                                    _builder.append("return \"Error\"");
                                                                    _builder.newLine();
                                                                    _builder.append("        ");
                                                                    _builder.append("}");
                                                                    _builder.newLine();
                                                                    _builder.append("        ");
                                                                    _builder.newLine();
                                                                    _builder.append("        ");
                                                                    {
                                                                      EList<ParameterDeclaration> _params_1 = u.getParams();
                                                                      for(final ParameterDeclaration par_2 : _params_1) {
                                                                        {
                                                                          Classifier _ref_1 = par_2.getType().getRef();
                                                                          if ((_ref_1 instanceof org.xtext.example.mobile.Class)) {
                                                                            String _name_2 = par_2.getName();
                                                                            _builder.append(_name_2, "        ");
                                                                          }
                                                                        }
                                                                      }
                                                                    }
                                                                    _builder.append(".");
                                                                    String _derived_1 = this._swiftClassifierElements.getDerived(this._swiftClassifierElements.getEntity(u), derivedList);
                                                                    _builder.append(_derived_1, "        ");
                                                                    _builder.append(" = result");
                                                                    _builder.newLineIfNotEmpty();
                                                                    _builder.append("        ");
                                                                    _builder.append("persist");
                                                                    String _entity_63 = this._swiftClassifierElements.getEntity(u);
                                                                    _builder.append(_entity_63, "        ");
                                                                    _builder.append("(x: ");
                                                                    {
                                                                      EList<ParameterDeclaration> _params_2 = u.getParams();
                                                                      for(final ParameterDeclaration par_3 : _params_2) {
                                                                        {
                                                                          Classifier _ref_2 = par_3.getType().getRef();
                                                                          if ((_ref_2 instanceof org.xtext.example.mobile.Class)) {
                                                                            String _name_3 = par_3.getName();
                                                                            _builder.append(_name_3, "        ");
                                                                          }
                                                                        }
                                                                      }
                                                                    }
                                                                    _builder.append(")");
                                                                    _builder.newLineIfNotEmpty();
                                                                    _builder.append("        ");
                                                                    _builder.newLine();
                                                                    _builder.append("        ");
                                                                    _builder.append("return result");
                                                                    _builder.newLine();
                                                                    _builder.append("\t");
                                                                    _builder.append("}");
                                                                    _builder.newLine();
                                                                    _builder.append("\t");
                                                                    _builder.newLine();
                                                                  }
                                                                }
                                                              }
                                                            }
                                                          } else {
                                                            String _string_2 = ((MachineLearning)item).getType().toString();
                                                            boolean _equals_15 = Objects.equal(_string_2, "sensorData");
                                                            if (_equals_15) {
                                                              {
                                                                EList<UsecaseBodyElement> _usecaseBodyElement_2 = u.getUsecaseBodyElement();
                                                                for(final UsecaseBodyElement element_2 : _usecaseBodyElement_2) {
                                                                  {
                                                                    if ((element_2 instanceof MachineLearning)) {
                                                                      _builder.append("    func ");
                                                                      String _lastSegment_3 = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
                                                                      _builder.append(_lastSegment_3);
                                                                      _builder.append("(obj : [[Float]]) -> String? {");
                                                                      _builder.newLineIfNotEmpty();
                                                                      _builder.append("\t\t");
                                                                      _builder.append("guard let result = self.modelParser?.runModel(input: obj)");
                                                                      _builder.newLine();
                                                                      _builder.append("\t\t");
                                                                      _builder.append("else { return \"Classification Error\" }");
                                                                      _builder.newLine();
                                                                      _builder.append("\t\t");
                                                                      _builder.append("return result");
                                                                      _builder.newLine();
                                                                      _builder.append("\t");
                                                                      _builder.append("}");
                                                                      _builder.newLine();
                                                                      _builder.append("\t");
                                                                      _builder.newLine();
                                                                      _builder.append("\t");
                                                                      _builder.append("func getAccelerometer");
                                                                      String _lastSegment_4 = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
                                                                      _builder.append(_lastSegment_4, "\t");
                                                                      _builder.append(" () {");
                                                                      _builder.newLineIfNotEmpty();
                                                                      _builder.append("        ");
                                                                      _builder.append("var accelerometerArray: [[Float]] = [[Float]]()");
                                                                      _builder.newLine();
                                                                      _builder.append("        ");
                                                                      _builder.append("motionManager.startAccelerometerUpdates(to: queue) {");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("(data: CMAccelerometerData?, error: Error?) in");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("guard let data = data else {");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("print(\"Error: \\(error!)\")");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("return");
                                                                      _builder.newLine();
                                                                      _builder.append("        ");
                                                                      _builder.append("} ");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("let trackMotion: CMAcceleration = data.acceleration");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("self.motionManager.accelerometerUpdateInterval = 0.2");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("DispatchQueue.main.async { [self] in");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("self.xAccelerometer = trackMotion.x");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("self.yAccelerometer = trackMotion.y");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("self.zAccelerometer = trackMotion.z");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("let xyzArray : [Float] = [Float] ([Float(trackMotion.x)/4000, Float(trackMotion.y)/4000, Float(trackMotion.z)/4000])");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("accelerometerArray.append(xyzArray)");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("if accelerometerArray.count == ");
                                                                      int _size1 = ((MachineLearning)item).getSize1();
                                                                      _builder.append(_size1, "                ");
                                                                      _builder.append(" {");
                                                                      _builder.newLineIfNotEmpty();
                                                                      _builder.append("                    ");
                                                                      _builder.append("resultAccelerometer = ");
                                                                      String _lastSegment_5 = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
                                                                      _builder.append(_lastSegment_5, "                    ");
                                                                      _builder.append("(obj: accelerometerArray) ?? \"\"");
                                                                      _builder.newLineIfNotEmpty();
                                                                      _builder.append("                    ");
                                                                      _builder.append("accelerometerArray.removeAll()");
                                                                      _builder.newLine();
                                                                      _builder.append("                ");
                                                                      _builder.append("}\t\t");
                                                                      _builder.newLine();
                                                                      _builder.append("            ");
                                                                      _builder.append("}\t\t");
                                                                      _builder.newLine();
                                                                      _builder.append("        ");
                                                                      _builder.append("}");
                                                                      _builder.newLine();
                                                                      _builder.append("    ");
                                                                      _builder.append("}");
                                                                      _builder.newLine();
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
                                              _builder.append("\t");
                                              _builder.append("func cancel");
                                              String _firstUpper_14 = StringExtensions.toFirstUpper(this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment());
                                              _builder.append(_firstUpper_14, "\t");
                                              _builder.append("() {");
                                              _builder.newLineIfNotEmpty();
                                              _builder.append("\t\t");
                                              _builder.append("//cancel function");
                                              _builder.newLine();
                                              _builder.append("\t");
                                              _builder.append("}");
                                              _builder.newLine();
                                              _builder.append("\t    ");
                                              _builder.newLine();
                                            } else {
                                              boolean _contains_5 = this._swiftClassifierElements.getTask(u).contains("accelerometer");
                                              if (_contains_5) {
                                                _builder.append("    func getAccelerometer () {");
                                                _builder.newLineIfNotEmpty();
                                                _builder.append("        ");
                                                _builder.append("var accelerometerArray: [[Float]] = [[Float]]()");
                                                _builder.newLine();
                                                _builder.append("        ");
                                                _builder.append("motionManager.startAccelerometerUpdates(to: queue) {");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("(data: CMAccelerometerData?, error: Error?) in");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("guard let data = data else {");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("print(\"Error: \\(error!)\")");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("return");
                                                _builder.newLine();
                                                _builder.append("        ");
                                                _builder.append("} ");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("let trackMotion: CMAcceleration = data.acceleration");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("self.motionManager.accelerometerUpdateInterval = 0.2");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("DispatchQueue.main.async { [self] in");
                                                _builder.newLine();
                                                _builder.append("                ");
                                                _builder.append("self.xAccelerometer = trackMotion.x");
                                                _builder.newLine();
                                                _builder.append("                ");
                                                _builder.append("self.yAccelerometer = trackMotion.y");
                                                _builder.newLine();
                                                _builder.append("                ");
                                                _builder.append("self.zAccelerometer = trackMotion.z\t");
                                                _builder.newLine();
                                                _builder.append("            ");
                                                _builder.append("}");
                                                _builder.newLine();
                                                _builder.append("        ");
                                                _builder.append("}");
                                                _builder.newLine();
                                                _builder.append("    ");
                                                _builder.append("}");
                                                _builder.newLine();
                                              } else {
                                                boolean _contains_6 = this._swiftClassifierElements.getTask(u).contains("step_counter");
                                                if (_contains_6) {
                                                  _builder.append("    func getStepCounter () {");
                                                  _builder.newLineIfNotEmpty();
                                                  _builder.append("\t\t");
                                                  _builder.append("print(\"getSteps1\")");
                                                  _builder.newLine();
                                                  _builder.append("        ");
                                                  _builder.append("if CMPedometer.isStepCountingAvailable() {");
                                                  _builder.newLine();
                                                  _builder.append("        \t");
                                                  _builder.append("print(\"getSteps2\")");
                                                  _builder.newLine();
                                                  _builder.append("            ");
                                                  _builder.append("pedometer.startUpdates(from: Date()) { pedometerData, error in");
                                                  _builder.newLine();
                                                  _builder.append("            \t");
                                                  _builder.append("print(\"getSteps3\")");
                                                  _builder.newLine();
                                                  _builder.append("                ");
                                                  _builder.append("guard let pedometerData = pedometerData, error == nil else { return }");
                                                  _builder.newLine();
                                                  _builder.append("                ");
                                                  _builder.append("print(\"getSteps4\")");
                                                  _builder.newLine();
                                                  _builder.append("                ");
                                                  _builder.append("DispatchQueue.main.async {");
                                                  _builder.newLine();
                                                  _builder.append("                \t");
                                                  _builder.append("print(pedometerData.numberOfSteps.intValue)");
                                                  _builder.newLine();
                                                  _builder.append("                    ");
                                                  _builder.append("self.resultStepCounter = String(pedometerData.numberOfSteps.intValue)");
                                                  _builder.newLine();
                                                  _builder.append("                ");
                                                  _builder.append("}");
                                                  _builder.newLine();
                                                  _builder.append("            ");
                                                  _builder.append("}");
                                                  _builder.newLine();
                                                  _builder.append("        ");
                                                  _builder.append("}");
                                                  _builder.newLine();
                                                  _builder.append("    ");
                                                  _builder.append("}");
                                                  _builder.newLine();
                                                } else {
                                                  _builder.append("\t\tfunc ");
                                                  String _firstLower_19 = StringExtensions.toFirstLower(u.getName());
                                                  _builder.append(_firstLower_19);
                                                  _builder.append(" (x: ");
                                                  String _firstUpper_15 = StringExtensions.toFirstUpper(this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment());
                                                  _builder.append(_firstUpper_15);
                                                  _builder.append("VO");
                                                  {
                                                    EList<ParameterDeclaration> _params_3 = u.getParams();
                                                    for(final ParameterDeclaration par_4 : _params_3) {
                                                      {
                                                        if (((!(par_4.getType().getRef() instanceof org.xtext.example.mobile.Class)) && (!(par_4.getType() instanceof Collection)))) {
                                                          _builder.append(", ");
                                                          String _name_4 = par_4.getName();
                                                          _builder.append(_name_4);
                                                          _builder.append(": ");
                                                          Object _get_20 = this._mobileExpressionsInterpreterSwift.get(par_4.getType());
                                                          _builder.append(_get_20);
                                                        }
                                                      }
                                                    }
                                                  }
                                                  _builder.append(")");
                                                  {
                                                    Type _type = u.getType();
                                                    boolean _tripleNotEquals = (_type != null);
                                                    if (_tripleNotEquals) {
                                                      _builder.append(" -> ");
                                                      Object _get_21 = this._mobileExpressionsInterpreterSwift.get(u.getType());
                                                      _builder.append(_get_21);
                                                    }
                                                  }
                                                  _builder.append(" {");
                                                  _builder.newLineIfNotEmpty();
                                                  {
                                                    EList<UsecaseBodyElement> _usecaseBodyElement_3 = u.getUsecaseBodyElement();
                                                    for(final UsecaseBodyElement e : _usecaseBodyElement_3) {
                                                      {
                                                        Activity _activity = e.getActivity();
                                                        if ((_activity instanceof Activity)) {
                                                          {
                                                            EList<Statement> _statements = e.getActivity().getStatements();
                                                            for(final Statement s : _statements) {
                                                              {
                                                                if ((s instanceof ExecuteExpression)) {
                                                                  {
                                                                    if ((s instanceof BasicStatements)) {
                                                                      {
                                                                        if ((s instanceof ReturnStatement)) {
                                                                          String _changereturnStatement = this.changereturnStatement(Boolean.valueOf(this.returnStatement));
                                                                          _builder.append(_changereturnStatement);
                                                                          _builder.newLineIfNotEmpty();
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
                                                  {
                                                    if (this.returnStatement) {
                                                      String _changereturnStatement_1 = this.changereturnStatement(Boolean.valueOf(this.returnStatement));
                                                      _builder.append(_changereturnStatement_1);
                                                      _builder.newLineIfNotEmpty();
                                                      _builder.append("\t");
                                                      _builder.append("let result = ");
                                                      {
                                                        Type _type_1 = u.getType();
                                                        boolean _tripleNotEquals_1 = (_type_1 != null);
                                                        if (_tripleNotEquals_1) {
                                                          String _valueofDataType = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString());
                                                          _builder.append(_valueofDataType, "\t");
                                                        } else {
                                                          _builder.append("\"\"");
                                                        }
                                                      }
                                                      _builder.newLineIfNotEmpty();
                                                      _builder.newLine();
                                                      {
                                                        EList<UsecaseBodyElement> _usecaseBodyElement_4 = u.getUsecaseBodyElement();
                                                        for(final UsecaseBodyElement element_3 : _usecaseBodyElement_4) {
                                                          {
                                                            Activity _activity_1 = element_3.getActivity();
                                                            if ((_activity_1 instanceof Activity)) {
                                                              Object _generateActivity = this._swiftClassifierElements.generateActivity(element_3.getActivity());
                                                              _builder.append(_generateActivity);
                                                            } else {
                                                              if ((element_3 instanceof Parameter)) {
                                                                _builder.append(" let ");
                                                                String _name_5 = ((Parameter)element_3).getName();
                                                                _builder.append(_name_5);
                                                                _builder.append(": ");
                                                                {
                                                                  Classifier _ref_3 = ((Parameter)element_3).getType().getRef();
                                                                  if ((_ref_3 instanceof Enumeration)) {
                                                                    _builder.append("String  = x.get");
                                                                    String _firstUpper_16 = StringExtensions.toFirstUpper(((Parameter)element_3).getName());
                                                                    _builder.append(_firstUpper_16);
                                                                    _builder.append("()");
                                                                  } else {
                                                                    Object _get_22 = this._mobileExpressionsInterpreterSwift.get(((Parameter)element_3).getType());
                                                                    _builder.append(_get_22);
                                                                    _builder.append("  = x.get");
                                                                    String _firstUpper_17 = StringExtensions.toFirstUpper(((Parameter)element_3).getName());
                                                                    _builder.append(_firstUpper_17);
                                                                    _builder.append("()");
                                                                  }
                                                                }
                                                              }
                                                            }
                                                          }
                                                          _builder.newLineIfNotEmpty();
                                                        }
                                                      }
                                                      _builder.append("\t");
                                                      _builder.append("if x.is");
                                                      String _firstUpper_18 = StringExtensions.toFirstUpper(u.getName());
                                                      _builder.append(_firstUpper_18, "\t");
                                                      _builder.append("Error()");
                                                      _builder.newLineIfNotEmpty();
                                                      _builder.append("\t   ");
                                                      _builder.append("{  ");
                                                      {
                                                        Type _type_2 = u.getType();
                                                        boolean _tripleNotEquals_2 = (_type_2 != null);
                                                        if (_tripleNotEquals_2) {
                                                          _builder.append(" return result ");
                                                        }
                                                      }
                                                      _builder.append("}");
                                                      _builder.newLineIfNotEmpty();
                                                      {
                                                        if (((((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length > 0) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 0))) {
                                                          _builder.append("        x.setResult(x: result )");
                                                          _builder.newLineIfNotEmpty();
                                                        }
                                                      }
                                                    } else {
                                                      _builder.append("\t      var result = ");
                                                      {
                                                        Type _type_3 = u.getType();
                                                        boolean _tripleNotEquals_3 = (_type_3 != null);
                                                        if (_tripleNotEquals_3) {
                                                          String _valueofDataType_1 = this._swiftClassifierElements.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(u.getType()).toString());
                                                          _builder.append(_valueofDataType_1);
                                                        } else {
                                                          _builder.append("\"\"");
                                                        }
                                                      }
                                                      _builder.newLineIfNotEmpty();
                                                      _builder.newLine();
                                                      {
                                                        EList<UsecaseBodyElement> _usecaseBodyElement_5 = u.getUsecaseBodyElement();
                                                        for(final UsecaseBodyElement element_4 : _usecaseBodyElement_5) {
                                                          {
                                                            Activity _activity_2 = element_4.getActivity();
                                                            if ((_activity_2 instanceof Activity)) {
                                                              Object _generateActivity_1 = this._swiftClassifierElements.generateActivity(element_4.getActivity());
                                                              _builder.append(_generateActivity_1);
                                                            } else {
                                                              if ((element_4 instanceof Parameter)) {
                                                                _builder.append(" let ");
                                                                String _name_6 = ((Parameter)element_4).getName();
                                                                _builder.append(_name_6);
                                                                _builder.append(": ");
                                                                {
                                                                  Classifier _ref_4 = ((Parameter)element_4).getType().getRef();
                                                                  if ((_ref_4 instanceof Enumeration)) {
                                                                    _builder.append("String  = x.get");
                                                                    String _firstUpper_19 = StringExtensions.toFirstUpper(((Parameter)element_4).getName());
                                                                    _builder.append(_firstUpper_19);
                                                                    _builder.append("()");
                                                                  } else {
                                                                    Object _get_23 = this._mobileExpressionsInterpreterSwift.get(((Parameter)element_4).getType());
                                                                    _builder.append(_get_23);
                                                                    _builder.append("  = x.get");
                                                                    String _firstUpper_20 = StringExtensions.toFirstUpper(((Parameter)element_4).getName());
                                                                    _builder.append(_firstUpper_20);
                                                                    _builder.append("()");
                                                                  }
                                                                }
                                                              }
                                                            }
                                                          }
                                                          _builder.newLineIfNotEmpty();
                                                        }
                                                      }
                                                      _builder.append("\t");
                                                      _builder.append("if x.is");
                                                      String _firstUpper_21 = StringExtensions.toFirstUpper(u.getName());
                                                      _builder.append(_firstUpper_21, "\t");
                                                      _builder.append("Error()");
                                                      _builder.newLineIfNotEmpty();
                                                      _builder.append("\t   ");
                                                      _builder.append("{  ");
                                                      {
                                                        Type _type_4 = u.getType();
                                                        boolean _tripleNotEquals_4 = (_type_4 != null);
                                                        if (_tripleNotEquals_4) {
                                                          _builder.append(" return result ");
                                                        }
                                                      }
                                                      _builder.append("}");
                                                      _builder.newLineIfNotEmpty();
                                                      {
                                                        if (((((Object[])Conversions.unwrapArray(classNameCloud, Object.class)).length > 0) || (((Object[])Conversions.unwrapArray(classNamePersistent, Object.class)).length > 0))) {
                                                          _builder.append("        x.setResult(x: result )");
                                                          _builder.newLineIfNotEmpty();
                                                        }
                                                      }
                                                      _builder.append("\t   ");
                                                      _builder.newLine();
                                                      _builder.append("\t");
                                                      _builder.append("return result");
                                                      _builder.newLine();
                                                    }
                                                  }
                                                  _builder.append("        ");
                                                  _builder.newLine();
                                                  _builder.append("    ");
                                                  _builder.append("}");
                                                  _builder.newLine();
                                                  _builder.append("       ");
                                                  _builder.newLine();
                                                  _builder.append("\t");
                                                  _builder.append("func cancel");
                                                  String _firstUpper_22 = StringExtensions.toFirstUpper(u.getName());
                                                  _builder.append(_firstUpper_22, "\t");
                                                  _builder.append("() {");
                                                  _builder.newLineIfNotEmpty();
                                                  _builder.append("\t\t");
                                                  _builder.append("//cancel function");
                                                  _builder.newLine();
                                                  _builder.append("\t");
                                                  _builder.append("}");
                                                  _builder.newLine();
                                                  _builder.append("\t          ");
                                                  _builder.newLine();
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
      _builder.newLine();
      {
        for(final String className_1 : classNamePersistent) {
          {
            boolean _notEquals_2 = (!Objects.equal(classPreference, className_1));
            if (_notEquals_2) {
              _builder.append("\tfunc load");
              _builder.append(className_1);
              _builder.append("() {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("let res : [");
              _builder.append(className_1, "\t\t");
              _builder.append("VO] = list");
              _builder.append(className_1, "\t\t");
              _builder.append("()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("for (_,x) in res.enumerated() {");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("let obj = createByPK");
              _builder.append(className_1, "\t\t\t");
              _builder.append("(key: x.");
              String _iD_13 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_13, "\t\t\t");
              _builder.append(")");
              _builder.newLineIfNotEmpty();
              _builder.append("\t");
              {
                for(final String bean_3 : allClassParameterList) {
                  {
                    int _indexOf_11 = bean_3.indexOf("&");
                    int _plus_11 = (_indexOf_11 + 1);
                    String _substring_21 = bean_3.substring(_plus_11);
                    boolean _equals_16 = Objects.equal(_substring_21, className_1);
                    if (_equals_16) {
                      _builder.append("        obj.");
                      String _substring_22 = bean_3.substring(0, bean_3.indexOf("."));
                      _builder.append(_substring_22, "\t");
                      _builder.append(" = x.get");
                      String _firstUpper_23 = StringExtensions.toFirstUpper(bean_3.substring(0, bean_3.indexOf(".")));
                      _builder.append(_firstUpper_23, "\t");
                      _builder.append("()");
                      _builder.newLineIfNotEmpty();
                    }
                  }
                }
              }
              _builder.append("\t\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t ");
              _builder.append("current");
              _builder.append(className_1, "\t\t ");
              _builder.append(" = res.first");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t ");
              _builder.append("current");
              _builder.append(className_1, "\t\t ");
              _builder.append("s = res");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.newLine();
              _builder.append("  \t\t");
              _builder.append("func list");
              _builder.append(className_1, "  \t\t");
              _builder.append("() -> [");
              _builder.append(className_1, "  \t\t");
              _builder.append("VO] {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("if db != nil");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("{ current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s = (db?.list");
              _builder.append(className_1, "\t\t\t");
              _builder.append("())!");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t  ");
              _builder.append("return current");
              _builder.append(className_1, "\t\t\t  ");
              _builder.append("s");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s = [");
              _builder.append(className_1, "\t\t\t");
              _builder.append("VO]()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("let list : [");
              _builder.append(className_1, "\t\t\t");
              _builder.append("] = ");
              String _firstLower_20 = StringExtensions.toFirstLower(className_1);
              _builder.append(_firstLower_20, "\t\t\t");
              _builder.append("AllInstances");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("for (_,x) in list.enumerated()");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("{ current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s.append(");
              _builder.append(className_1, "\t\t\t");
              _builder.append("VO(x: x)) }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("return current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func stringList");
              _builder.append(className_1, "\t\t");
              _builder.append("() -> [String] { ");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s = list");
              _builder.append(className_1, "\t\t\t");
              _builder.append("()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("var res : [String] = [String]()");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("for (_,obj) in current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s.enumerated()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("{ res.append(obj.toString()) }");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("return res");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func get");
              _builder.append(className_1, "\t\t");
              _builder.append("ByPK(val: String) -> ");
              _builder.append(className_1, "\t\t");
              _builder.append("? {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("var res : ");
              _builder.append(className_1, "\t\t\t");
              _builder.append("? = ");
              _builder.append(className_1, "\t\t\t");
              _builder.append(".getByPK");
              _builder.append(className_1, "\t\t\t");
              _builder.append("(index: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("if res == nil && db != nil");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("{ let list = db!.searchBy");
              _builder.append(className_1, "\t\t\t");
              String _iD_14 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_14, "\t\t\t");
              _builder.append("(val: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("if list.count > 0");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("{ res = createByPK");
              _builder.append(className_1, "\t\t\t");
              _builder.append("(key: val)");
              _builder.newLineIfNotEmpty();
              String _printCounter = this._swiftClassifierElements.printCounter(allClassParameterList, className_1);
              _builder.append(_printCounter);
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t  ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t  ");
              _builder.append("return res");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func retrieve");
              _builder.append(className_1, "\t\t");
              _builder.append("(val: String) -> ");
              _builder.append(className_1, "\t\t");
              _builder.append("? {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("let res : ");
              _builder.append(className_1, "\t\t\t");
              _builder.append("? = get");
              _builder.append(className_1, "\t\t\t");
              _builder.append("ByPK(val: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("return res ");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func all");
              _builder.append(className_1, "\t\t");
              _builder.append("ids() -> [String] {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("var res : [String] = [String]()");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("for (_,item) in current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s.enumerated()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("{ res.append(item.");
              String _iD_15 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_15, "\t\t\t");
              _builder.append(" + \"\") }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("return res");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func setSelected");
              _builder.append(className_1, "\t\t");
              _builder.append("(x : ");
              _builder.append(className_1, "\t\t");
              _builder.append("VO)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("{ current");
              _builder.append(className_1, "\t\t\t");
              _builder.append(" = x }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func setSelected");
              _builder.append(className_1, "\t\t");
              _builder.append("(i : Int) {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("if 0 <= i && i < current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s.count");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("{ current");
              _builder.append(className_1, "\t\t\t");
              _builder.append(" = current");
              _builder.append(className_1, "\t\t\t");
              _builder.append("s[i] }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func getSelected");
              _builder.append(className_1, "\t\t");
              _builder.append("() -> ");
              _builder.append(className_1, "\t\t");
              _builder.append("VO?");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("{ return current");
              _builder.append(className_1, "\t\t\t");
              _builder.append(" }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func persist");
              _builder.append(className_1, "\t\t");
              _builder.append("(x : ");
              _builder.append(className_1, "\t\t");
              _builder.append(") {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("let vo : ");
              _builder.append(className_1, "\t\t\t");
              _builder.append("VO = ");
              _builder.append(className_1, "\t\t\t");
              _builder.append("VO(x: x)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("edit");
              _builder.append(className_1, "\t\t\t");
              _builder.append("(x: vo)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func edit");
              _builder.append(className_1, "\t\t");
              _builder.append("(x : ");
              _builder.append(className_1, "\t\t");
              _builder.append("VO) {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("let val : String = x.");
              String _iD_16 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_16, "\t\t\t");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("let res : ");
              _builder.append(className_1, "\t\t\t");
              _builder.append("? = ");
              _builder.append(className_1, "\t\t\t");
              _builder.append(".getByPK");
              _builder.append(className_1, "\t\t\t");
              _builder.append("(index: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("if res != nil {");
              _builder.newLine();
              _builder.append("\t");
              {
                int _length_6 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
                int _minus_3 = (_length_6 - 1);
                IntegerRange _upTo_3 = new IntegerRange(0, _minus_3);
                for(final Integer i_3 : _upTo_3) {
                  {
                    String _get_24 = allClassParameterList.get((i_3).intValue());
                    int _indexOf_12 = allClassParameterList.get((i_3).intValue()).indexOf("&");
                    int _plus_12 = (_indexOf_12 + 1);
                    String _substring_23 = _get_24.substring(_plus_12);
                    boolean _equals_17 = Objects.equal(_substring_23, className_1);
                    if (_equals_17) {
                      _builder.append("\t\tres!.");
                      String _substring_24 = allClassParameterList.get((i_3).intValue()).substring(0, allClassParameterList.get((i_3).intValue()).indexOf("."));
                      _builder.append(_substring_24, "\t");
                      _builder.append(" = x.");
                      String _substring_25 = allClassParameterList.get((i_3).intValue()).substring(0, allClassParameterList.get((i_3).intValue()).indexOf("."));
                      _builder.append(_substring_25, "\t");
                      _builder.newLineIfNotEmpty();
                    }
                  }
                }
              }
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("current");
              _builder.append(className_1, "\t\t");
              _builder.append(" = x");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("if db != nil");
              _builder.newLine();
              _builder.append("\t\t\t ");
              _builder.append("{ db!.edit");
              _builder.append(className_1, "\t\t\t ");
              _builder.append("(");
              String _firstLower_21 = StringExtensions.toFirstLower(className_1);
              _builder.append(_firstLower_21, "\t\t\t ");
              _builder.append("vo: x) }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t    ");
              _builder.append("func cancel");
              _builder.append(className_1, "\t    ");
              _builder.append("Edit() {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t    \t");
              _builder.append("//cancel function");
              _builder.newLine();
              _builder.append("\t    ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t    ");
              _builder.newLine();
              {
                int _length_7 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
                int _minus_4 = (_length_7 - 1);
                IntegerRange _upTo_4 = new IntegerRange(0, _minus_4);
                for(final Integer i_4 : _upTo_4) {
                  {
                    String _get_25 = allClassParameterList.get((i_4).intValue());
                    int _indexOf_13 = allClassParameterList.get((i_4).intValue()).indexOf("&");
                    int _plus_13 = (_indexOf_13 + 1);
                    String _substring_26 = _get_25.substring(_plus_13);
                    boolean _equals_18 = Objects.equal(_substring_26, className_1);
                    if (_equals_18) {
                      _builder.append(" \tfunc searchBy");
                      _builder.append(className_1);
                      String _substring_27 = allClassParameterList.get((i_4).intValue()).substring(0, allClassParameterList.get((i_4).intValue()).indexOf("."));
                      _builder.append(_substring_27);
                      _builder.append("(val : ");
                      {
                        if (((Objects.equal(allClassParameterList.get((i_4).intValue()).substring((allClassParameterList.get((i_4).intValue()).indexOf(".") + 1), allClassParameterList.get((i_4).intValue()).indexOf("&")), "Bitmap") || Objects.equal(allClassParameterList.get((i_4).intValue()).substring((allClassParameterList.get((i_4).intValue()).indexOf(".") + 1), allClassParameterList.get((i_4).intValue()).indexOf("&")), "Date")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(allClassParameterList.get((i_4).intValue()).substring((allClassParameterList.get((i_4).intValue()).indexOf(".") + 1), allClassParameterList.get((i_4).intValue()).indexOf("&"))), "nil"))) {
                          _builder.append("String");
                        } else {
                          String _get_26 = allClassParameterList.get((i_4).intValue());
                          int _indexOf_14 = allClassParameterList.get((i_4).intValue()).indexOf(".");
                          int _plus_14 = (_indexOf_14 + 1);
                          String _substring_28 = _get_26.substring(_plus_14, allClassParameterList.get((i_4).intValue()).indexOf("&"));
                          _builder.append(_substring_28);
                        }
                      }
                      _builder.append(") -> [");
                      _builder.append(className_1);
                      _builder.append("VO]");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t  ");
                      _builder.append("{ ");
                      _builder.newLine();
                      _builder.append("\t\t      ");
                      _builder.append("if db != nil");
                      _builder.newLine();
                      _builder.append("\t\t        ");
                      _builder.append("{ let res = (db?.searchBy");
                      _builder.append(className_1, "\t\t        ");
                      String _substring_29 = allClassParameterList.get((i_4).intValue()).substring(0, allClassParameterList.get((i_4).intValue()).indexOf("."));
                      _builder.append(_substring_29, "\t\t        ");
                      _builder.append("(val: val))!");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t          ");
                      _builder.append("return res");
                      _builder.newLine();
                      _builder.append("\t\t        ");
                      _builder.append("}");
                      _builder.newLine();
                      _builder.append("\t\t    ");
                      _builder.append("current");
                      _builder.append(className_1, "\t\t    ");
                      _builder.append("s = [");
                      _builder.append(className_1, "\t\t    ");
                      _builder.append("VO]()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t    ");
                      _builder.append("let list : [");
                      _builder.append(className_1, "\t\t    ");
                      _builder.append("] = ");
                      String _firstLower_22 = StringExtensions.toFirstLower(className_1);
                      _builder.append(_firstLower_22, "\t\t    ");
                      _builder.append("AllInstances");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t    ");
                      _builder.append("for (_,x) in list.enumerated()");
                      _builder.newLine();
                      _builder.append("\t\t    ");
                      _builder.append("{ if x.");
                      String _substring_30 = allClassParameterList.get((i_4).intValue()).substring(0, allClassParameterList.get((i_4).intValue()).indexOf("."));
                      _builder.append(_substring_30, "\t\t    ");
                      _builder.append(" == val");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t      ");
                      _builder.append("{ current");
                      _builder.append(className_1, "\t\t      ");
                      _builder.append("s.append(");
                      _builder.append(className_1, "\t\t      ");
                      _builder.append("VO(x: x)) }");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t    ");
                      _builder.append("}");
                      _builder.newLine();
                      _builder.append("\t\t    ");
                      _builder.append("return current");
                      _builder.append(className_1, "\t\t    ");
                      _builder.append("s");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t  ");
                      _builder.append("}");
                      _builder.newLine();
                      _builder.append("\t\t  ");
                      _builder.newLine();
                    }
                  }
                }
              }
            } else {
              _builder.append("\tfunc load");
              _builder.append(className_1);
              _builder.append("() {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("let res : [");
              _builder.append(className_1, "\t\t\t");
              _builder.append("VO] = list");
              _builder.append(className_1, "\t\t\t");
              _builder.append("()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.append("for (_,x) in res.enumerated() {");
              _builder.newLine();
              _builder.append("\t\t\t\t");
              _builder.append("let obj = createByPK");
              _builder.append(className_1, "\t\t\t\t");
              _builder.append("(key: x.");
              String _iD_17 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_17, "\t\t\t\t");
              _builder.append(")");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              {
                for(final String bean_4 : allClassParameterList) {
                  {
                    int _indexOf_15 = bean_4.indexOf("&");
                    int _plus_15 = (_indexOf_15 + 1);
                    String _substring_31 = bean_4.substring(_plus_15);
                    boolean _equals_19 = Objects.equal(_substring_31, className_1);
                    if (_equals_19) {
                      _builder.append("        obj.");
                      String _substring_32 = bean_4.substring(0, bean_4.indexOf("."));
                      _builder.append(_substring_32, "\t\t");
                      _builder.append(" = x.get");
                      String _firstUpper_24 = StringExtensions.toFirstUpper(bean_4.substring(0, bean_4.indexOf(".")));
                      _builder.append(_firstUpper_24, "\t\t");
                      _builder.append("()");
                      _builder.newLineIfNotEmpty();
                    }
                  }
                }
              }
              _builder.append("\t\t\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t ");
              _builder.append("current");
              _builder.append(className_1, "\t\t\t ");
              _builder.append(" = res.first");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t ");
              _builder.append("current");
              _builder.append(className_1, "\t\t\t ");
              _builder.append("s = res");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("func list");
              _builder.append(className_1, "\t\t");
              _builder.append("() -> [");
              _builder.append(className_1, "\t\t");
              _builder.append("VO] {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.append("current");
              _builder.append(className_1, "\t\t\t");
              _builder.append(" = get");
              _builder.append(className_1, "\t\t\t");
              _builder.append("()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t            ");
              _builder.append("if current");
              _builder.append(className_1, "\t            ");
              _builder.append(" != nil {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t                ");
              _builder.append("current");
              _builder.append(className_1, "\t                ");
              _builder.append("s = [");
              _builder.append(className_1, "\t                ");
              _builder.append("VO]()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t                ");
              _builder.append("current");
              _builder.append(className_1, "\t                ");
              _builder.append("s.append(current");
              _builder.append(className_1, "\t                ");
              _builder.append("!)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t            ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("            ");
              _builder.append("return current");
              _builder.append(className_1, "            ");
              _builder.append("s");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func stringList");
              _builder.append(className_1, "\t");
              _builder.append("() -> [String] { ");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("current");
              _builder.append(className_1, "\t\t");
              _builder.append("s = list");
              _builder.append(className_1, "\t\t");
              _builder.append("()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("var res : [String] = [String]()");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("for (_,obj) in current");
              _builder.append(className_1, "\t\t");
              _builder.append("s.enumerated()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("{ res.append(obj.toString()) }");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("return res");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func get");
              _builder.append(className_1, "\t");
              _builder.append("ByPK(val: String) -> ");
              _builder.append(className_1, "\t");
              _builder.append("? {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("var res : ");
              _builder.append(className_1, "\t\t");
              _builder.append("? = ");
              _builder.append(className_1, "\t\t");
              _builder.append(".getByPK");
              _builder.append(className_1, "\t\t");
              _builder.append("(index: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("if res == nil {");
              _builder.newLine();
              _builder.append("\t\t   ");
              _builder.append("res = createByPK");
              _builder.append(className_1, "\t\t   ");
              _builder.append("(key: preference.");
              String _lowerCase_4 = className_1.toLowerCase();
              _builder.append(_lowerCase_4, "\t\t   ");
              _builder.append(".");
              String _iD_18 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_18, "\t\t   ");
              _builder.append(")");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("return res ");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func retrieve");
              _builder.append(className_1, "\t");
              _builder.append("(val: String) -> ");
              _builder.append(className_1, "\t");
              _builder.append("? {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("let res : ");
              _builder.append(className_1, "\t\t");
              _builder.append("? = get");
              _builder.append(className_1, "\t\t");
              _builder.append("ByPK(val: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("return res ");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func all");
              _builder.append(className_1, "\t");
              _builder.append("ids() -> [String] {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("var res : [String] = [String]()");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("for (_,item) in current");
              _builder.append(className_1, "\t\t");
              _builder.append("s.enumerated()");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("{ res.append(item.");
              String _iD_19 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_19, "\t\t");
              _builder.append(" + \"\") }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("return res");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func setSelected");
              _builder.append(className_1, "\t");
              _builder.append("(x : ");
              _builder.append(className_1, "\t");
              _builder.append("VO)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("{ current");
              _builder.append(className_1, "\t\t");
              _builder.append(" = x }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func setSelected");
              _builder.append(className_1, "\t");
              _builder.append("(i : Int) {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("if 0 <= i && i < current");
              _builder.append(className_1, "\t\t");
              _builder.append("s.count");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("{ current");
              _builder.append(className_1, "\t\t");
              _builder.append(" = current");
              _builder.append(className_1, "\t\t");
              _builder.append("s[i] }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func getSelected");
              _builder.append(className_1, "\t");
              _builder.append("() -> ");
              _builder.append(className_1, "\t");
              _builder.append("VO?");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("{ return current");
              _builder.append(className_1, "\t\t");
              _builder.append(" }");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func persist");
              _builder.append(className_1, "\t");
              _builder.append("(x : ");
              _builder.append(className_1, "\t");
              _builder.append(") {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("let vo : ");
              _builder.append(className_1, "\t\t");
              _builder.append("VO = ");
              _builder.append(className_1, "\t\t");
              _builder.append("VO(x: x)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("edit");
              _builder.append(className_1, "\t\t");
              _builder.append("(x: vo)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.newLine();
              _builder.append("\t");
              _builder.append("func edit");
              _builder.append(className_1, "\t");
              _builder.append("(x : ");
              _builder.append(className_1, "\t");
              _builder.append("VO) {");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("let val : String = x.");
              String _iD_20 = this._swiftClassifierElements.getID(className_1, idList);
              _builder.append(_iD_20, "\t\t");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("let res : ");
              _builder.append(className_1, "\t\t");
              _builder.append("? = ");
              _builder.append(className_1, "\t\t");
              _builder.append(".getByPK");
              _builder.append(className_1, "\t\t");
              _builder.append("(index: val)");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("if res != nil {");
              _builder.newLine();
              {
                int _length_8 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
                int _minus_5 = (_length_8 - 1);
                IntegerRange _upTo_5 = new IntegerRange(0, _minus_5);
                for(final Integer i_5 : _upTo_5) {
                  {
                    String _get_27 = allClassParameterList.get((i_5).intValue());
                    int _indexOf_16 = allClassParameterList.get((i_5).intValue()).indexOf("&");
                    int _plus_16 = (_indexOf_16 + 1);
                    String _substring_33 = _get_27.substring(_plus_16);
                    boolean _equals_20 = Objects.equal(_substring_33, className_1);
                    if (_equals_20) {
                      _builder.append("\t\tres!.");
                      String _substring_34 = allClassParameterList.get((i_5).intValue()).substring(0, allClassParameterList.get((i_5).intValue()).indexOf("."));
                      _builder.append(_substring_34);
                      _builder.append(" = x.");
                      String _substring_35 = allClassParameterList.get((i_5).intValue()).substring(0, allClassParameterList.get((i_5).intValue()).indexOf("."));
                      _builder.append(_substring_35);
                      _builder.newLineIfNotEmpty();
                    }
                  }
                }
              }
              _builder.append("\t\t");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.append("current");
              _builder.append(className_1, "\t\t");
              _builder.append(" = x");
              _builder.newLineIfNotEmpty();
              _builder.append("\t\t");
              _builder.append("preference.");
              String _lowerCase_5 = className_1.toLowerCase();
              _builder.append(_lowerCase_5, "\t\t");
              _builder.append(" = x");
              _builder.newLineIfNotEmpty();
              _builder.append("\t ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("\t\t");
              _builder.newLine();
              _builder.append("    ");
              _builder.append("func cancel");
              _builder.append(className_1, "    ");
              _builder.append("Edit() {");
              _builder.newLineIfNotEmpty();
              _builder.append("    \t");
              _builder.append("//cancel function");
              _builder.newLine();
              _builder.append("    ");
              _builder.append("}");
              _builder.newLine();
              _builder.append("    ");
              _builder.newLine();
              {
                int _length_9 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
                int _minus_6 = (_length_9 - 1);
                IntegerRange _upTo_6 = new IntegerRange(0, _minus_6);
                for(final Integer i_6 : _upTo_6) {
                  {
                    String _get_28 = allClassParameterList.get((i_6).intValue());
                    int _indexOf_17 = allClassParameterList.get((i_6).intValue()).indexOf("&");
                    int _plus_17 = (_indexOf_17 + 1);
                    String _substring_36 = _get_28.substring(_plus_17);
                    boolean _equals_21 = Objects.equal(_substring_36, className_1);
                    if (_equals_21) {
                      _builder.append(" \tfunc searchBy");
                      _builder.append(className_1);
                      String _substring_37 = allClassParameterList.get((i_6).intValue()).substring(0, allClassParameterList.get((i_6).intValue()).indexOf("."));
                      _builder.append(_substring_37);
                      _builder.append("(val : ");
                      {
                        if (((Objects.equal(allClassParameterList.get((i_6).intValue()).substring((allClassParameterList.get((i_6).intValue()).indexOf(".") + 1), allClassParameterList.get((i_6).intValue()).indexOf("&")), "Bitmap") || Objects.equal(allClassParameterList.get((i_6).intValue()).substring((allClassParameterList.get((i_6).intValue()).indexOf(".") + 1), allClassParameterList.get((i_6).intValue()).indexOf("&")), "Date")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(allClassParameterList.get((i_6).intValue()).substring((allClassParameterList.get((i_6).intValue()).indexOf(".") + 1), allClassParameterList.get((i_6).intValue()).indexOf("&"))), "nil"))) {
                          _builder.append("String");
                        } else {
                          String _get_29 = allClassParameterList.get((i_6).intValue());
                          int _indexOf_18 = allClassParameterList.get((i_6).intValue()).indexOf(".");
                          int _plus_18 = (_indexOf_18 + 1);
                          String _substring_38 = _get_29.substring(_plus_18, allClassParameterList.get((i_6).intValue()).indexOf("&"));
                          _builder.append(_substring_38);
                        }
                      }
                      _builder.append(") -> [");
                      _builder.append(className_1);
                      _builder.append("VO] {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("current");
                      _builder.append(className_1, "\t\t");
                      _builder.append(" = get");
                      _builder.append(className_1, "\t\t");
                      _builder.append("()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("        ");
                      _builder.append("if current");
                      _builder.append(className_1, "        ");
                      _builder.append(" != nil && current");
                      _builder.append(className_1, "        ");
                      _builder.append("?.");
                      String _substring_39 = allClassParameterList.get((i_6).intValue()).substring(0, allClassParameterList.get((i_6).intValue()).indexOf("."));
                      _builder.append(_substring_39, "        ");
                      _builder.append(" == val {");
                      _builder.newLineIfNotEmpty();
                      _builder.append("           ");
                      _builder.append("current");
                      _builder.append(className_1, "           ");
                      _builder.append("s = [");
                      _builder.append(className_1, "           ");
                      _builder.append("VO]()");
                      _builder.newLineIfNotEmpty();
                      _builder.append("           ");
                      _builder.append("current");
                      _builder.append(className_1, "           ");
                      _builder.append("s.append(current");
                      _builder.append(className_1, "           ");
                      _builder.append("!)");
                      _builder.newLineIfNotEmpty();
                      _builder.append("        ");
                      _builder.append("}");
                      _builder.newLine();
                      _builder.append("        ");
                      _builder.append("return current");
                      _builder.append(className_1, "        ");
                      _builder.append("s");
                      _builder.newLineIfNotEmpty();
                      _builder.append("\t\t");
                      _builder.append("}");
                      _builder.newLine();
                      _builder.append("\t\t");
                      _builder.newLine();
                    }
                  }
                }
              }
            }
          }
        }
      }
      _builder.newLine();
      {
        for(final String className_2 : classNameCloud) {
          _builder.append("    func list");
          _builder.append(className_2);
          _builder.append("() -> [");
          _builder.append(className_2);
          _builder.append("VO] {");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("current");
          _builder.append(className_2, "\t\t");
          _builder.append("s = [");
          _builder.append(className_2, "\t\t");
          _builder.append("VO]()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("let list : [");
          _builder.append(className_2, "\t\t");
          _builder.append("] = ");
          String _firstLower_23 = StringExtensions.toFirstLower(className_2);
          _builder.append(_firstLower_23, "\t\t");
          _builder.append("AllInstances");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("for (_,x) in list.enumerated()");
          _builder.newLine();
          _builder.append("\t\t");
          _builder.append("{ current");
          _builder.append(className_2, "\t\t");
          _builder.append("s.append(");
          _builder.append(className_2, "\t\t");
          _builder.append("VO(x: x)) }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("return current");
          _builder.append(className_2, "\t\t");
          _builder.append("s");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func load");
          _builder.append(className_2, "\t");
          _builder.append("() {");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("let res : [");
          _builder.append(className_2, "\t\t");
          _builder.append("VO] = list");
          _builder.append(className_2, "\t\t");
          _builder.append("()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.newLine();
          _builder.append("\t\t");
          _builder.append("for (_,x) in res.enumerated() {");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.append("let obj = createByPK");
          _builder.append(className_2, "\t\t\t");
          _builder.append("(key: x.");
          String _iD_21 = this._swiftClassifierElements.getID(className_2, idList);
          _builder.append(_iD_21, "\t\t\t");
          _builder.append(")");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          {
            for(final String bean_5 : allClassParameterList) {
              {
                int _indexOf_19 = bean_5.indexOf("&");
                int _plus_19 = (_indexOf_19 + 1);
                String _substring_40 = bean_5.substring(_plus_19);
                boolean _equals_22 = Objects.equal(_substring_40, className_2);
                if (_equals_22) {
                  _builder.append("        obj.");
                  String _substring_41 = bean_5.substring(0, bean_5.indexOf("."));
                  _builder.append(_substring_41, "\t");
                  _builder.append(" = x.get");
                  String _firstUpper_25 = StringExtensions.toFirstUpper(bean_5.substring(0, bean_5.indexOf(".")));
                  _builder.append(_firstUpper_25, "\t");
                  _builder.append("()");
                  _builder.newLineIfNotEmpty();
                }
              }
            }
          }
          _builder.append("\t\t\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t ");
          _builder.append("current");
          _builder.append(className_2, "\t\t ");
          _builder.append(" = res.first");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t ");
          _builder.append("current");
          _builder.append(className_2, "\t\t ");
          _builder.append("s = res");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func stringList");
          _builder.append(className_2, "\t");
          _builder.append("() -> [String] { ");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("var res : [String] = [String]()");
          _builder.newLine();
          _builder.append("\t\t");
          _builder.append("for (_,obj) in current");
          _builder.append(className_2, "\t\t");
          _builder.append("s.enumerated()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("{ res.append(obj.toString()) }");
          _builder.newLine();
          _builder.append("\t\t");
          _builder.append("return res");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.newLine();
          {
            for(final String element_5 : allClassParameterList) {
              {
                int _indexOf_20 = element_5.indexOf("&");
                int _plus_20 = (_indexOf_20 + 1);
                String _substring_42 = element_5.substring(_plus_20);
                boolean _equals_23 = Objects.equal(_substring_42, className_2);
                if (_equals_23) {
                  _builder.append("    func searchBy");
                  _builder.append(className_2);
                  String _substring_43 = element_5.substring(0, element_5.indexOf("."));
                  _builder.append(_substring_43);
                  _builder.append("(val : ");
                  {
                    if (((Objects.equal(element_5.substring((element_5.indexOf(".") + 1), element_5.indexOf("&")), "Date") || Objects.equal(element_5.substring((element_5.indexOf(".") + 1), element_5.indexOf("&")), "Bitmap")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(element_5.substring((element_5.indexOf(".") + 1), element_5.indexOf("&"))), "nil"))) {
                      _builder.append("String");
                    } else {
                      int _indexOf_21 = element_5.indexOf(".");
                      int _plus_21 = (_indexOf_21 + 1);
                      String _substring_44 = element_5.substring(_plus_21, element_5.indexOf("&"));
                      _builder.append(_substring_44);
                    }
                  }
                  _builder.append(") -> [");
                  _builder.append(className_2);
                  _builder.append("VO] {");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t    ");
                  _builder.append("var resultList: [");
                  _builder.append(className_2, "\t    ");
                  _builder.append("VO] = [");
                  _builder.append(className_2, "\t    ");
                  _builder.append("VO]()");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t    ");
                  _builder.append("let list : [");
                  _builder.append(className_2, "\t    ");
                  _builder.append("] = ");
                  String _firstLower_24 = StringExtensions.toFirstLower(className_2);
                  _builder.append(_firstLower_24, "\t    ");
                  _builder.append("AllInstances");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t    ");
                  _builder.append("for (_,x) in list.enumerated() {");
                  _builder.newLine();
                  _builder.append("\t    \t");
                  _builder.append("if (x.");
                  String _substring_45 = element_5.substring(0, element_5.indexOf("."));
                  _builder.append(_substring_45, "\t    \t");
                  _builder.append(" == val) {");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t    \t\t");
                  _builder.append("resultList.append(");
                  _builder.append(className_2, "\t    \t\t");
                  _builder.append("VO(x: x))");
                  _builder.newLineIfNotEmpty();
                  _builder.append("\t    \t");
                  _builder.append("}");
                  _builder.newLine();
                  _builder.append("\t    ");
                  _builder.append("}");
                  _builder.newLine();
                  _builder.append("\t  ");
                  _builder.append("return resultList");
                  _builder.newLine();
                  _builder.append("\t");
                  _builder.append("}");
                  _builder.newLine();
                  _builder.append("\t");
                  _builder.newLine();
                }
              }
            }
          }
          _builder.append("\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func get");
          _builder.append(className_2, "\t");
          _builder.append("ByPK(val: String) -> ");
          _builder.append(className_2, "\t");
          _builder.append("?");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("{ return ");
          _builder.append(className_2, "\t\t");
          _builder.append(".");
          String _firstLower_25 = StringExtensions.toFirstLower(className_2);
          _builder.append(_firstLower_25, "\t\t");
          _builder.append("Index[val] }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func retrieve");
          _builder.append(className_2, "\t");
          _builder.append("(val: String) -> ");
          _builder.append(className_2, "\t");
          _builder.append("?");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.append("{ return ");
          _builder.append(className_2, "\t\t\t");
          _builder.append(".");
          String _firstLower_26 = StringExtensions.toFirstLower(className_2);
          _builder.append(_firstLower_26, "\t\t\t");
          _builder.append("Index[val] }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func all");
          _builder.append(className_2, "\t");
          _builder.append("ids() -> [String] {");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.append("var res : [String] = [String]()");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.append("for (_,item) in current");
          _builder.append(className_2, "\t\t\t");
          _builder.append("s.enumerated()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.append("{ res.append(item.");
          String _iD_22 = this._swiftClassifierElements.getID(className_2, idList);
          _builder.append(_iD_22, "\t\t\t");
          _builder.append(" + \"\") }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.append("return res");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func setSelected");
          _builder.append(className_2, "\t");
          _builder.append("(x : ");
          _builder.append(className_2, "\t");
          _builder.append("VO)");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("{ current");
          _builder.append(className_2, "\t\t");
          _builder.append(" = x }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func setSelected");
          _builder.append(className_2, "\t");
          _builder.append("(i : Int) {");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("if i < current");
          _builder.append(className_2, "\t\t");
          _builder.append("s.count");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("{ current");
          _builder.append(className_2, "\t\t");
          _builder.append(" = current");
          _builder.append(className_2, "\t\t");
          _builder.append("s[i] }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func getSelected");
          _builder.append(className_2, "\t");
          _builder.append("() -> ");
          _builder.append(className_2, "\t");
          _builder.append("VO?");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("{ return current");
          _builder.append(className_2, "\t\t");
          _builder.append(" }");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func persist");
          _builder.append(className_2, "\t");
          _builder.append("(x : ");
          _builder.append(className_2, "\t");
          _builder.append(") {");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("let vo : ");
          _builder.append(className_2, "\t\t");
          _builder.append("VO = ");
          _builder.append(className_2, "\t\t");
          _builder.append("VO(x: x)");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("cdb.persist");
          _builder.append(className_2, "\t\t");
          _builder.append("(x: x)");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("current");
          _builder.append(className_2, "\t\t");
          _builder.append(" = vo");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t");
          _builder.newLine();
          _builder.append("\t");
          _builder.append("func edit");
          _builder.append(className_2, "\t");
          _builder.append("(x : ");
          _builder.append(className_2, "\t");
          _builder.append("VO) {");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("if let obj = get");
          _builder.append(className_2, "\t\t");
          _builder.append("ByPK(val: x.");
          String _iD_23 = this._swiftClassifierElements.getID(className_2, idList);
          _builder.append(_iD_23, "\t\t");
          _builder.append(") {");
          _builder.newLineIfNotEmpty();
          {
            for(final String bean_6 : allClassParameterList) {
              {
                int _indexOf_22 = bean_6.indexOf("&");
                int _plus_22 = (_indexOf_22 + 1);
                String _substring_46 = bean_6.substring(_plus_22);
                boolean _equals_24 = Objects.equal(_substring_46, className_2);
                if (_equals_24) {
                  {
                    String _substring_47 = bean_6.substring(0, bean_6.indexOf("."));
                    Boolean _checkID_2 = this._swiftClassifierElements.checkID(idList, className_2);
                    boolean _notEquals_3 = (!Objects.equal(_substring_47, _checkID_2));
                    if (_notEquals_3) {
                      _builder.append("\t\t obj.");
                      String _substring_48 = bean_6.substring(0, bean_6.indexOf("."));
                      _builder.append(_substring_48);
                      _builder.append(" = x.get");
                      String _firstUpper_26 = StringExtensions.toFirstUpper(bean_6.substring(0, bean_6.indexOf(".")));
                      _builder.append(_firstUpper_26);
                      _builder.append("()");
                    }
                  }
                }
              }
              _builder.newLineIfNotEmpty();
            }
          }
          _builder.append("\t\t");
          _builder.append("cdb.persist");
          _builder.append(className_2, "\t\t");
          _builder.append("(x: obj)");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t    ");
          _builder.append("current");
          _builder.append(className_2, "\t    ");
          _builder.append(" = x");
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("}");
          _builder.newLine();
          _builder.append("\t\t\t");
          _builder.newLine();
        }
      }
      _builder.append("\t");
      _builder.append("}");
      _builder.newLine();
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  /**
   * EnumerationLiteral
   */
  public CharSequence generateEnumerationClassSwift(final Enumeration e) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.newLine();
    _builder.append("import Foundation");
    _builder.newLine();
    _builder.newLine();
    _builder.append("enum ");
    String _name = e.getName();
    _builder.append(_name);
    {
      Type _type = e.getType();
      boolean _tripleNotEquals = (_type != null);
      if (_tripleNotEquals) {
        _builder.append(" : ");
        String _string = this._mobileExpressionsInterpreterSwift.get(e.getType()).toString();
        _builder.append(_string);
      } else {
        _builder.append(" : String");
      }
    }
    _builder.append(", CaseIterable  {");
    _builder.newLineIfNotEmpty();
    {
      EList<EnumLiteral> _literals = e.getLiterals();
      for(final EnumLiteral l : _literals) {
        _builder.append("       case ");
        CharSequence _generateEnumerationSwift = this.generateEnumerationSwift(l);
        _builder.append(_generateEnumerationSwift);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("}");
    return _builder;
  }

  /**
   * EnumerationLiteral
   */
  public CharSequence generateEnumerationSwift(final EnumLiteral el) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = el.getName();
    _builder.append(_name);
    return _builder;
  }

  /**
   * Database Class
   */
  public String generateDataBaseClassSwift(final String appName, final List<String> featurePersistentClassName, final List<String> allClassParameterList, final List<String> idList, final List<String> featureUsecaseName, final List<String> featureClassName, final List<String> classNameCloud, final String classPreference) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("import Foundation");
    _builder.newLine();
    _builder.append("import SQLite3");
    _builder.newLine();
    _builder.newLine();
    _builder.append("/* Code adapted from https://www.raywenderlich.com/6620276-sqlite-with-swift-tutorial-getting-started */");
    _builder.newLine();
    _builder.newLine();
    _builder.append("class DB {");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("let dbPointer : OpaquePointer?");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static let dbName = \"");
    _builder.append(appName, "  ");
    _builder.append("App.db\"");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("static let dbVersion = 1");
    _builder.newLine();
    _builder.newLine();
    {
      for(final String className : featurePersistentClassName) {
        {
          boolean _notEquals = (!Objects.equal(classPreference, className));
          if (_notEquals) {
            _builder.append("  ");
            _builder.append("static let ");
            String _firstLower = StringExtensions.toFirstLower(className);
            _builder.append(_firstLower, "  ");
            _builder.append("TableName = \"");
            _builder.append(className, "  ");
            _builder.append("\"");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("static let ");
            String _firstLower_1 = StringExtensions.toFirstLower(className);
            _builder.append(_firstLower_1, "  ");
            _builder.append("ID = 0");
            _builder.newLineIfNotEmpty();
            String _printConstantDataBase = this._swiftClassifierElements.printConstantDataBase(allClassParameterList, StringExtensions.toFirstLower(className));
            _builder.append(_printConstantDataBase);
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("static let ");
            String _firstLower_2 = StringExtensions.toFirstLower(className);
            _builder.append(_firstLower_2, "  ");
            _builder.append("Cols : [String] = [\"TableId\", ");
            String _printParameterStringDataBase = this._swiftClassifierElements.printParameterStringDataBase(allClassParameterList, className);
            _builder.append(_printParameterStringDataBase, "  ");
            _builder.append("]");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("static let ");
            String _firstLower_3 = StringExtensions.toFirstLower(className);
            _builder.append(_firstLower_3, "  ");
            _builder.append("NumberCols = ");
            _builder.append(this._swiftClassifierElements.parameterNumberSwift, "  ");
            _builder.newLineIfNotEmpty();
            _builder.newLine();
            _builder.append("  ");
            _builder.append("static let ");
            String _firstLower_4 = StringExtensions.toFirstLower(className);
            _builder.append(_firstLower_4, "  ");
            _builder.append("CreateSchema =");
            _builder.newLineIfNotEmpty();
            _builder.append("    ");
            _builder.append("\"create table ");
            _builder.append(className, "    ");
            _builder.append(" (TableId integer primary key autoincrement\" + ");
            _builder.newLineIfNotEmpty();
            {
              for(final String b : allClassParameterList) {
                {
                  int _indexOf = b.indexOf("&");
                  int _plus = (_indexOf + 1);
                  String _substring = b.substring(_plus);
                  boolean _equals = Objects.equal(_substring, className);
                  if (_equals) {
                    _builder.append("        \", ");
                    String _substring_1 = b.substring(0, b.indexOf("."));
                    _builder.append(_substring_1);
                    {
                      if (((((!Objects.equal(b.substring((b.indexOf(".") + 1), b.indexOf("&")), "Double")) && (!Objects.equal(b.substring((b.indexOf(".") + 1), b.indexOf("&")), "Int"))) && (!Objects.equal(b.substring((b.indexOf(".") + 1), b.indexOf("&")), "Float"))) && (!Objects.equal(b.substring((b.indexOf(".") + 1), b.indexOf("&")), "Boolean")))) {
                        _builder.append(" VARCHAR(50) not null");
                      } else {
                        int _indexOf_1 = b.indexOf(".");
                        int _plus_1 = (_indexOf_1 + 1);
                        String _substring_2 = b.substring(_plus_1, b.indexOf("&"));
                        boolean _equals_1 = Objects.equal(_substring_2, "Double");
                        if (_equals_1) {
                          _builder.append(" double not null");
                        } else {
                          int _indexOf_2 = b.indexOf(".");
                          int _plus_2 = (_indexOf_2 + 1);
                          String _substring_3 = b.substring(_plus_2, b.indexOf("&"));
                          boolean _equals_2 = Objects.equal(_substring_3, "Int");
                          if (_equals_2) {
                            _builder.append(" integer not null");
                          } else {
                            int _indexOf_3 = b.indexOf(".");
                            int _plus_3 = (_indexOf_3 + 1);
                            String _substring_4 = b.substring(_plus_3, b.indexOf("&"));
                            boolean _equals_3 = Objects.equal(_substring_4, "Float");
                            if (_equals_3) {
                              _builder.append(" float not null");
                            }
                          }
                        }
                      }
                    }
                    _builder.append("\"  +");
                    _builder.newLineIfNotEmpty();
                  }
                }
              }
            }
            _builder.append("\t");
            _builder.append("\"\" + \")\"");
            _builder.newLine();
            _builder.append("\t");
            _builder.newLine();
          }
        }
      }
    }
    _builder.append("  ");
    _builder.append("private init(dbPointer: OpaquePointer?)");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ self.dbPointer = dbPointer }");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("func createDatabase() throws");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ do ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ ");
    {
      for(final String className_1 : featurePersistentClassName) {
        {
          boolean _notEquals_1 = (!Objects.equal(classPreference, className_1));
          if (_notEquals_1) {
            _builder.newLineIfNotEmpty();
            _builder.append("    ");
            _builder.append("try createTable(table: DB.");
            String _firstLower_5 = StringExtensions.toFirstLower(className_1);
            _builder.append(_firstLower_5, "    ");
            _builder.append("CreateSchema)");
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    _builder.append("      ");
    _builder.append("print(\"Created database\")");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("catch { print(\"Errors: \" + errorMessage) }");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func obtainDatabase(path: String) -> DB?");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("var db : DB? = nil");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("if FileAccessor.fileExistsAbsolutePath(filename: path)");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ print(\"Database already exists\")");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("do");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ try db = DB.open(path: path)");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("if db != nil");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("{ print(\"Opened database\") }");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("else");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("{ print(\"Failed to open existing database\") }");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("catch { print(\"Error opening existing database\") ");
    _builder.newLine();
    _builder.append("              ");
    _builder.append("return nil ");
    _builder.newLine();
    _builder.append("            ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("else");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ print(\"New database will be created\")");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("do");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ try db = DB.open(path: path)");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("if db != nil");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("{ print(\"Opened new database\") ");
    _builder.newLine();
    _builder.append("          ");
    _builder.append("try db!.createDatabase() ");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("else");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("{ print(\"Failed to open new database\") }");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("catch { print(\"Error opening new database\")  ");
    _builder.newLine();
    _builder.append("              ");
    _builder.append("return nil }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return db");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("fileprivate var errorMessage: String");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ if let errorPointer = sqlite3_errmsg(dbPointer)");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ let eMessage = String(cString: errorPointer)");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("return eMessage");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("} ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("else ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return \"Unknown error from sqlite.\" }");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("  ");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("func prepareStatement(sql: String) throws -> OpaquePointer?   ");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ var statement: OpaquePointer?");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("guard sqlite3_prepare_v2(dbPointer, sql, -1, &statement, nil) ");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("== SQLITE_OK");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("else ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return nil }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return statement");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("  ");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func open(path: String) throws -> DB? ");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ var db: OpaquePointer?");
    _builder.newLine();
    _builder.append("  ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("if sqlite3_open(path, &db) == SQLITE_OK ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return DB(dbPointer: db) }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("else ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ defer ");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ if db != nil ");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("{ sqlite3_close(db) }");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("  ");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("if let errorPointer = sqlite3_errmsg(db)");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ let message = String(cString: errorPointer)");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("print(\"Error opening database: \" + message)");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("} ");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("else ");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ print(\"Unknown error opening database\") }");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("return nil");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("  ");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("func createTable(table: String) throws");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ let createTableStatement = try prepareStatement(sql: table)");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("defer ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ sqlite3_finalize(createTableStatement) }");
    _builder.newLine();
    _builder.append("    ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("guard sqlite3_step(createTableStatement) == SQLITE_DONE ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("else");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ print(\"Error creating table\") ");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("return");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("print(\"table \" + table + \" created.\")");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    {
      for(final String className_2 : featurePersistentClassName) {
        {
          boolean _notEquals_2 = (!Objects.equal(classPreference, className_2));
          if (_notEquals_2) {
            _builder.append("  ");
            _builder.append("func list");
            _builder.append(className_2, "  ");
            _builder.append("() -> [");
            _builder.append(className_2, "  ");
            _builder.append("VO]");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("{ ");
            _builder.newLine();
            _builder.append("  \t");
            _builder.append("let statement = \"SELECT * FROM ");
            _builder.append(className_2, "  \t");
            _builder.append(" \"");
            _builder.newLineIfNotEmpty();
            _builder.append("  \t");
            _builder.append("return setData");
            _builder.append(className_2, "  \t");
            _builder.append("(statement: statement)");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("}");
            _builder.newLine();
            _builder.newLine();
            _builder.append("  ");
            _builder.append("func create");
            _builder.append(className_2, "  ");
            _builder.append("(");
            String _firstLower_6 = StringExtensions.toFirstLower(className_2);
            _builder.append(_firstLower_6, "  ");
            _builder.append("vo : ");
            _builder.append(className_2, "  ");
            _builder.append("VO) throws");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("{ let insertSQL : String = \"INSERT INTO ");
            _builder.append(className_2, "  ");
            _builder.append(" (");
            String _printParameterDataBase = this._swiftClassifierElements.printParameterDataBase(allClassParameterList, className_2);
            _builder.append(_printParameterDataBase, "  ");
            _builder.append(") VALUES (\" ");
            _builder.newLineIfNotEmpty();
            _builder.newLine();
            String _printCreate = this._swiftClassifierElements.printCreate(allClassParameterList, className_2, idList);
            _builder.append(_printCreate);
            _builder.newLineIfNotEmpty();
            _builder.append("      ");
            _builder.append("+ \")\"");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("let insertStatement = try prepareStatement(sql: insertSQL)");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("defer ");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("{ sqlite3_finalize(insertStatement)");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("}");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("sqlite3_step(insertStatement)");
            _builder.newLine();
            _builder.append("  ");
            _builder.append("}");
            _builder.newLine();
            _builder.newLine();
            {
              for(final String bean : allClassParameterList) {
                {
                  int _indexOf_4 = bean.indexOf("&");
                  int _plus_4 = (_indexOf_4 + 1);
                  String _substring_5 = bean.substring(_plus_4);
                  boolean _equals_4 = Objects.equal(_substring_5, className_2);
                  if (_equals_4) {
                    _builder.append("  func searchBy");
                    _builder.append(className_2);
                    String _substring_6 = bean.substring(0, bean.indexOf("."));
                    _builder.append(_substring_6);
                    _builder.append("(val : ");
                    {
                      if (((Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Date") || Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Bitmap")) || Objects.equal(this._swiftClassifierElements.getValueofDataType(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&"))), "nil"))) {
                        _builder.append("String");
                      } else {
                        int _indexOf_5 = bean.indexOf(".");
                        int _plus_5 = (_indexOf_5 + 1);
                        String _substring_7 = bean.substring(_plus_5, bean.indexOf("&"));
                        _builder.append(_substring_7);
                      }
                    }
                    _builder.append(") -> [");
                    _builder.append(className_2);
                    _builder.append("VO]");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t  ");
                    _builder.append("{ ");
                    _builder.newLine();
                    _builder.append("\t  \t");
                    _builder.append("let statement : String = \"SELECT * FROM ");
                    _builder.append(className_2, "\t  \t");
                    _builder.append(" WHERE ");
                    String _substring_8 = bean.substring(0, bean.indexOf("."));
                    _builder.append(_substring_8, "\t  \t");
                    _builder.append(" = \" + ");
                    {
                      if (((Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Int") || Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Double")) || Objects.equal(bean.substring((bean.indexOf(".") + 1), bean.indexOf("&")), "Float"))) {
                        _builder.append("String( val )");
                      } else {
                        _builder.append("\"\'\" + val + \"\'\" ");
                      }
                    }
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t  \t");
                    _builder.append("return setData");
                    _builder.append(className_2, "\t  \t");
                    _builder.append("(statement: statement)");
                    _builder.newLineIfNotEmpty();
                    _builder.append("\t  ");
                    _builder.append("}");
                    _builder.newLine();
                    _builder.append("\t  ");
                    _builder.newLine();
                  }
                }
              }
            }
            _builder.newLine();
            _builder.append("  ");
            _builder.append("func edit");
            _builder.append(className_2, "  ");
            _builder.append("(");
            String _firstLower_7 = StringExtensions.toFirstLower(className_2);
            _builder.append(_firstLower_7, "  ");
            _builder.append("vo : ");
            _builder.append(className_2, "  ");
            _builder.append("VO)");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("{ var updateStatement: OpaquePointer?");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("let statement : String = \"UPDATE ");
            _builder.append(className_2, "    ");
            _builder.append(" SET \" ");
            _builder.newLineIfNotEmpty();
            String _printEdit = this._swiftClassifierElements.printEdit(allClassParameterList, className_2, idList);
            _builder.append(_printEdit);
            _builder.newLineIfNotEmpty();
            _builder.newLine();
            _builder.append("    ");
            _builder.append("if sqlite3_prepare_v2(dbPointer, statement, -1, &updateStatement, nil) == SQLITE_OK");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("{ sqlite3_step(updateStatement) }");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("sqlite3_finalize(updateStatement)");
            _builder.newLine();
            _builder.append("  ");
            _builder.append("}");
            _builder.newLine();
            _builder.newLine();
            _builder.append("  ");
            _builder.append("func delete");
            _builder.append(className_2, "  ");
            _builder.append("(val : ");
            String _iDType = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(className_2, idList), idList);
            _builder.append(_iDType, "  ");
            _builder.append(")");
            _builder.newLineIfNotEmpty();
            _builder.append("  ");
            _builder.append("{ let deleteStatementString = \"DELETE FROM ");
            _builder.append(className_2, "  ");
            _builder.append(" WHERE ");
            String _iD = this._swiftClassifierElements.getID(className_2, idList);
            _builder.append(_iD, "  ");
            _builder.append(" = \'\" + val + \"\'\"");
            _builder.newLineIfNotEmpty();
            _builder.append("    ");
            _builder.append("var deleteStatement: OpaquePointer?");
            _builder.newLine();
            _builder.append("    ");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("if sqlite3_prepare_v2(dbPointer, deleteStatementString, -1, &deleteStatement, nil) == SQLITE_OK");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("{ sqlite3_step(deleteStatement) }");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("sqlite3_finalize(deleteStatement)");
            _builder.newLine();
            _builder.append("  ");
            _builder.append("}");
            _builder.newLine();
          }
        }
      }
    }
    _builder.newLine();
    {
      int _length = ((Object[])Conversions.unwrapArray(featureClassName, Object.class)).length;
      boolean _greaterThan = (_length > 2);
      if (_greaterThan) {
        {
          boolean _contains = classNameCloud.contains(featureClassName.get(0));
          boolean _not = (!_contains);
          if (_not) {
            {
              for(final String use : featureUsecaseName) {
                _builder.append("  func ");
                _builder.append(use);
                _builder.append("(");
                {
                  boolean _contains_1 = use.contains("add");
                  if (_contains_1) {
                    String _iD_1 = this._swiftClassifierElements.getID(featureClassName.get(1), idList);
                    _builder.append(_iD_1);
                    _builder.append(": ");
                    String _iDType_1 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(1), idList), idList);
                    _builder.append(_iDType_1);
                    _builder.append(", ");
                  }
                }
                String _iD_2 = this._swiftClassifierElements.getID(featureClassName.get(0), idList);
                _builder.append(_iD_2);
                _builder.append(": ");
                String _iDType_2 = this._swiftClassifierElements.getIDType(this._swiftClassifierElements.getID(featureClassName.get(0), idList), idList);
                _builder.append(_iDType_2);
                _builder.append(")");
                _builder.newLineIfNotEmpty();
                _builder.append("  ");
                _builder.append("{ var updateStatement : OpaquePointer?");
                _builder.newLine();
                _builder.append("\t");
                _builder.append("let statement : String = \"UPDATE ");
                String _get = featureClassName.get(0);
                _builder.append(_get, "\t");
                _builder.append(" SET ");
                String _iD_3 = this._swiftClassifierElements.getID(featureClassName.get(1), idList);
                _builder.append(_iD_3, "\t");
                _builder.append(" = \'");
                {
                  boolean _contains_2 = use.contains("remove");
                  if (_contains_2) {
                    _builder.append("NULL ");
                  } else {
                    _builder.append("\" + ");
                    String _iD_4 = this._swiftClassifierElements.getID(featureClassName.get(1), idList);
                    _builder.append(_iD_4, "\t");
                    _builder.append(" + \"");
                  }
                }
                _builder.append("\' WHERE ");
                String _iD_5 = this._swiftClassifierElements.getID(featureClassName.get(0), idList);
                _builder.append(_iD_5, "\t");
                _builder.append(" = \'\" + ");
                String _iD_6 = this._swiftClassifierElements.getID(featureClassName.get(0), idList);
                _builder.append(_iD_6, "\t");
                _builder.append(" + \"\'\"");
                _builder.newLineIfNotEmpty();
                _builder.append("\t");
                _builder.append("if sqlite3_prepare_v2(dbPointer, statement, -1, &updateStatement, nil) == SQLITE_OK");
                _builder.newLine();
                _builder.append("\t");
                _builder.append("{ sqlite3_step(updateStatement) }");
                _builder.newLine();
                _builder.append("\t  ");
                _builder.append("sqlite3_finalize(updateStatement)");
                _builder.newLine();
                _builder.append("\t");
                _builder.append("}");
                _builder.newLine();
                _builder.append("\t");
                _builder.newLine();
              }
            }
          }
        }
      }
    }
    _builder.newLine();
    _builder.append("  ");
    _builder.append("deinit");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ sqlite3_close(self.dbPointer) }");
    _builder.newLine();
    _builder.newLine();
    {
      for(final String className_3 : featurePersistentClassName) {
        {
          boolean _notEquals_3 = (!Objects.equal(classPreference, className_3));
          if (_notEquals_3) {
            _builder.append("  func setData");
            _builder.append(className_3);
            _builder.append("(statement: String) -> [");
            _builder.append(className_3);
            _builder.append("VO] {");
            _builder.newLineIfNotEmpty();
            _builder.append("          ");
            _builder.append("var res : [");
            _builder.append(className_3, "          ");
            _builder.append("VO] = [");
            _builder.append(className_3, "          ");
            _builder.append("VO]()");
            _builder.newLineIfNotEmpty();
            _builder.append("          ");
            _builder.append("let queryStatement = try? prepareStatement(sql: statement)");
            _builder.newLine();
            _builder.append("          ");
            _builder.newLine();
            _builder.append("          ");
            _builder.append("while (sqlite3_step(queryStatement) == SQLITE_ROW)");
            _builder.newLine();
            _builder.append("          ");
            _builder.append("{ ");
            _builder.newLine();
            _builder.append("            ");
            _builder.append("let ");
            String _firstLower_8 = StringExtensions.toFirstLower(className_3);
            _builder.append(_firstLower_8, "            ");
            _builder.append("vo = ");
            _builder.append(className_3, "            ");
            _builder.append("VO()");
            _builder.newLineIfNotEmpty();
            _builder.append("            ");
            _builder.newLine();
            {
              int _length_1 = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
              int _minus = (_length_1 - 1);
              IntegerRange _upTo = new IntegerRange(0, _minus);
              for(final Integer i : _upTo) {
                {
                  String _get_1 = allClassParameterList.get((i).intValue());
                  int _indexOf_6 = allClassParameterList.get((i).intValue()).indexOf("&");
                  int _plus_6 = (_indexOf_6 + 1);
                  String _substring_9 = _get_1.substring(_plus_6);
                  boolean _equals_5 = Objects.equal(_substring_9, className_3);
                  if (_equals_5) {
                    {
                      if (((Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "Date") || Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "Bitmap")) || Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "String"))) {
                        _builder.append("\t      guard let queryResult");
                        _builder.append(className_3);
                        _builder.append("Col");
                        String _firstUpper = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                        _builder.append(_firstUpper);
                        _builder.append(" = sqlite3_column_text(queryStatement, ");
                        _builder.append(((i).intValue() + 1));
                        _builder.append(")");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t      ");
                        _builder.append("else { return res }\t      ");
                        _builder.newLine();
                        _builder.append("\t\t\t      ");
                        _builder.append("let ");
                        String _substring_10 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                        _builder.append(_substring_10, "\t\t\t      ");
                        _builder.append(" = String(cString: queryResult");
                        _builder.append(className_3, "\t\t\t      ");
                        _builder.append("Col");
                        String _firstUpper_1 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                        _builder.append(_firstUpper_1, "\t\t\t      ");
                        _builder.append(")");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t      ");
                        String _firstLower_9 = StringExtensions.toFirstLower(className_3);
                        _builder.append(_firstLower_9, "\t\t\t      ");
                        _builder.append("vo.set");
                        String _firstUpper_2 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                        _builder.append(_firstUpper_2, "\t\t\t      ");
                        _builder.append("(x: ");
                        String _substring_11 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                        _builder.append(_substring_11, "\t\t\t      ");
                        _builder.append(")");
                        _builder.newLineIfNotEmpty();
                        _builder.append("\t\t\t      ");
                      } else {
                        if ((Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "Int") || Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "Double"))) {
                          _builder.append("\t      let queryResult");
                          _builder.append(className_3);
                          _builder.append("Col");
                          String _firstUpper_3 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                          _builder.append(_firstUpper_3);
                          _builder.append(" = sqlite3_column_");
                          String _get_2 = allClassParameterList.get((i).intValue());
                          int _indexOf_7 = allClassParameterList.get((i).intValue()).indexOf(".");
                          int _plus_7 = (_indexOf_7 + 1);
                          String _lowerCase = _get_2.substring(_plus_7, allClassParameterList.get((i).intValue()).indexOf("&")).toLowerCase();
                          _builder.append(_lowerCase);
                          _builder.append("(queryStatement, ");
                          _builder.append(((i).intValue() + 1));
                          _builder.append(")");
                          _builder.newLineIfNotEmpty();
                          _builder.append("\t\t\t      ");
                          _builder.append("let ");
                          String _substring_12 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                          _builder.append(_substring_12, "\t\t\t      ");
                          _builder.append(" = ");
                          String _get_3 = allClassParameterList.get((i).intValue());
                          int _indexOf_8 = allClassParameterList.get((i).intValue()).indexOf(".");
                          int _plus_8 = (_indexOf_8 + 1);
                          String _substring_13 = _get_3.substring(_plus_8, allClassParameterList.get((i).intValue()).indexOf("&"));
                          _builder.append(_substring_13, "\t\t\t      ");
                          _builder.append("(queryResult");
                          _builder.append(className_3, "\t\t\t      ");
                          _builder.append("Col");
                          String _firstUpper_4 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                          _builder.append(_firstUpper_4, "\t\t\t      ");
                          _builder.append(")");
                          _builder.newLineIfNotEmpty();
                          _builder.append("\t\t\t      ");
                          String _firstLower_10 = StringExtensions.toFirstLower(className_3);
                          _builder.append(_firstLower_10, "\t\t\t      ");
                          _builder.append("vo.set");
                          String _firstUpper_5 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                          _builder.append(_firstUpper_5, "\t\t\t      ");
                          _builder.append("(x: ");
                          String _substring_14 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                          _builder.append(_substring_14, "\t\t\t      ");
                          _builder.append(")");
                          _builder.newLineIfNotEmpty();
                          _builder.append("\t\t\t\t  ");
                        } else {
                          String _get_4 = allClassParameterList.get((i).intValue());
                          int _indexOf_9 = allClassParameterList.get((i).intValue()).indexOf(".");
                          int _plus_9 = (_indexOf_9 + 1);
                          String _substring_15 = _get_4.substring(_plus_9, allClassParameterList.get((i).intValue()).indexOf("&"));
                          boolean _equals_6 = Objects.equal(_substring_15, "Float");
                          if (_equals_6) {
                            _builder.append("\t      let queryResult");
                            _builder.append(className_3);
                            _builder.append("Col");
                            String _firstUpper_6 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                            _builder.append(_firstUpper_6);
                            _builder.append(" = sqlite3_column_double(queryStatement, ");
                            _builder.append(((i).intValue() + 1));
                            _builder.append(")");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t\t\t      ");
                            _builder.append("let ");
                            String _substring_16 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                            _builder.append(_substring_16, "\t\t\t      ");
                            _builder.append(" = ");
                            String _get_5 = allClassParameterList.get((i).intValue());
                            int _indexOf_10 = allClassParameterList.get((i).intValue()).indexOf(".");
                            int _plus_10 = (_indexOf_10 + 1);
                            String _substring_17 = _get_5.substring(_plus_10, allClassParameterList.get((i).intValue()).indexOf("&"));
                            _builder.append(_substring_17, "\t\t\t      ");
                            _builder.append("(queryResult");
                            _builder.append(className_3, "\t\t\t      ");
                            _builder.append("Col");
                            String _firstUpper_7 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                            _builder.append(_firstUpper_7, "\t\t\t      ");
                            _builder.append(")");
                            _builder.newLineIfNotEmpty();
                            _builder.append("\t\t\t      ");
                            String _firstLower_11 = StringExtensions.toFirstLower(className_3);
                            _builder.append(_firstLower_11, "\t\t\t      ");
                            _builder.append("vo.set");
                            String _firstUpper_8 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
                            _builder.append(_firstUpper_8, "\t\t\t      ");
                            _builder.append("(x: ");
                            String _substring_18 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
                            _builder.append(_substring_18, "\t\t\t      ");
                            _builder.append(")");
                          }
                        }
                      }
                    }
                    _builder.newLineIfNotEmpty();
                  }
                }
              }
            }
            _builder.append("  ");
            _builder.newLine();
            _builder.append("            ");
            _builder.append("res.append(");
            String _firstLower_12 = StringExtensions.toFirstLower(className_3);
            _builder.append(_firstLower_12, "            ");
            _builder.append("vo)");
            _builder.newLineIfNotEmpty();
            _builder.append("          ");
            _builder.append("}");
            _builder.newLine();
            _builder.append("          ");
            _builder.append("sqlite3_finalize(queryStatement)");
            _builder.newLine();
            _builder.append("          ");
            _builder.append("return res");
            _builder.newLine();
            _builder.append("      ");
            _builder.append("}");
            _builder.newLine();
            _builder.append("      ");
            _builder.newLine();
          }
        }
      }
    }
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    return _builder.toString();
  }

  /**
   * DAO Class
   */
  public String generateDAOClassSwift(final String appName, final String className, final List<String> classParameterList, final List<String> idList) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("import Foundation");
    _builder.newLine();
    _builder.newLine();
    _builder.append("class ");
    _builder.append(className);
    _builder.append("DAO");
    _builder.newLineIfNotEmpty();
    _builder.append("{ static func getURL(command : String?, pars : [String], values : [String]) -> String");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("{ var res : String = \"base url for the data source\"");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("if command != nil");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ res = res + command! }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("if pars.count == 0");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return res }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("res = res + \"?\"");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("for (i,v) in pars.enumerated()");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ res = res + v + \"=\" + values[i]");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("if i < pars.count - 1");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ res = res + \"&\" }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return res");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func isCached(id : String) -> Bool");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ let x : ");
    _builder.append(className, "    ");
    _builder.append("? = ");
    _builder.append(className, "    ");
    _builder.append(".");
    String _firstLower = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower, "    ");
    _builder.append("Index[id]");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("if x == nil ");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return false }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return true");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func getCachedInstance(id : String) -> ");
    _builder.append(className, "  ");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("{ return ");
    _builder.append(className, "    ");
    _builder.append(".");
    String _firstLower_1 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_1, "    ");
    _builder.append("Index[id]! }");
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func parseCSV(line: String) -> ");
    _builder.append(className, "  ");
    _builder.append("?");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("{ if line.count == 0");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return nil }");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("let line1vals : [String] = Ocl.tokeniseCSV(line: line)");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("var ");
    String _firstLower_2 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_2, "    ");
    _builder.append("x : ");
    _builder.append(className, "    ");
    _builder.append("? = nil");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    String _firstLower_3 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_3, "      ");
    _builder.append("x = ");
    _builder.append(className, "      ");
    _builder.append(".");
    String _firstLower_4 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_4, "      ");
    _builder.append("Index[line1vals[0]]");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("if ");
    String _firstLower_5 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_5, "    ");
    _builder.append("x == nil");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("{ ");
    String _firstLower_6 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_6, "    ");
    _builder.append("x = createByPK");
    _builder.append(className, "    ");
    _builder.append("(key: line1vals[0]) }");
    _builder.newLineIfNotEmpty();
    {
      int _length = ((Object[])Conversions.unwrapArray(classParameterList, Object.class)).length;
      int _minus = (_length - 1);
      IntegerRange _upTo = new IntegerRange(0, _minus);
      for(final Integer i : _upTo) {
        {
          if (((Objects.equal(classParameterList.get((i).intValue()).substring((classParameterList.get((i).intValue()).indexOf(".") + 1)), "Int") || Objects.equal(classParameterList.get((i).intValue()).substring((classParameterList.get((i).intValue()).indexOf(".") + 1)), "Double")) || Objects.equal(classParameterList.get((i).intValue()).substring((classParameterList.get((i).intValue()).indexOf(".") + 1)), "Float"))) {
            _builder.append("    ");
            String _firstLower_7 = StringExtensions.toFirstLower(className);
            _builder.append(_firstLower_7);
            _builder.append("x!.");
            String _substring = classParameterList.get((i).intValue()).substring(0, classParameterList.get((i).intValue()).indexOf("."));
            _builder.append(_substring);
            _builder.append(" = ");
            String _get = classParameterList.get((i).intValue());
            int _indexOf = classParameterList.get((i).intValue()).indexOf(".");
            int _plus = (_indexOf + 1);
            String _substring_1 = _get.substring(_plus);
            _builder.append(_substring_1);
            _builder.append("(line1vals[");
            _builder.append(i);
            _builder.append("]) ?? 0");
            _builder.newLineIfNotEmpty();
          } else {
            if (((Objects.equal(classParameterList.get((i).intValue()).substring((classParameterList.get((i).intValue()).indexOf(".") + 1)), "String") || Objects.equal(classParameterList.get((i).intValue()).substring((classParameterList.get((i).intValue()).indexOf(".") + 1)), "Bitmap")) || Objects.equal(classParameterList.get((i).intValue()).substring((classParameterList.get((i).intValue()).indexOf(".") + 1)), "Date"))) {
              _builder.append("    ");
              String _firstLower_8 = StringExtensions.toFirstLower(className);
              _builder.append(_firstLower_8);
              _builder.append("x!.");
              String _substring_2 = classParameterList.get((i).intValue()).substring(0, classParameterList.get((i).intValue()).indexOf("."));
              _builder.append(_substring_2);
              _builder.append(" = line1vals[");
              _builder.append(i);
              _builder.append("]");
              _builder.newLineIfNotEmpty();
            } else {
              String _get_1 = classParameterList.get((i).intValue());
              int _indexOf_1 = classParameterList.get((i).intValue()).indexOf(".");
              int _plus_1 = (_indexOf_1 + 1);
              String _substring_3 = _get_1.substring(_plus_1);
              boolean _equals = Objects.equal(_substring_3, "Bool");
              if (_equals) {
                String _get_2 = classParameterList.get((i).intValue());
                int _indexOf_2 = classParameterList.get((i).intValue()).indexOf(".");
                int _plus_2 = (_indexOf_2 + 1);
                String _substring_4 = _get_2.substring(_plus_2);
                _builder.append(_substring_4);
                _builder.append("(line1vals[");
                _builder.append(i);
                _builder.append("]) ?? false");
              }
            }
          }
        }
      }
    }
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return ");
    String _firstLower_9 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_9, "    ");
    _builder.append("x");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func parseJSON(obj : [String : AnyObject]?) -> ");
    _builder.append(className, "  ");
    _builder.append("?");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("{");
    _builder.newLine();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("if let jsonObj = obj");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ let id : String? = jsonObj[\"");
    String _iD = this._swiftClassifierElements.getID(className, idList);
    _builder.append(_iD, "    ");
    _builder.append("\"] as! String?");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    _builder.append("var ");
    String _firstLower_10 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_10, "      ");
    _builder.append("x : ");
    _builder.append(className, "      ");
    _builder.append("? = ");
    _builder.append(className, "      ");
    _builder.append(".");
    String _firstLower_11 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_11, "      ");
    _builder.append("Index[id!]");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    _builder.append("if (");
    String _firstLower_12 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_12, "      ");
    _builder.append("x == nil)");
    _builder.newLineIfNotEmpty();
    _builder.append("      ");
    _builder.append("{ ");
    String _firstLower_13 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_13, "      ");
    _builder.append("x = createByPK");
    _builder.append(className, "      ");
    _builder.append("(key: id!) }");
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    {
      for(final String bean : classParameterList) {
        _builder.append("       ");
        String _firstLower_14 = StringExtensions.toFirstLower(className);
        _builder.append(_firstLower_14);
        _builder.append("x!.");
        String _substring_5 = bean.substring(0, bean.indexOf("."));
        _builder.append(_substring_5);
        _builder.append(" = jsonObj[\"");
        String _substring_6 = bean.substring(0, bean.indexOf("."));
        _builder.append(_substring_6);
        _builder.append("\"] as! ");
        {
          if (((Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Int") || Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Double")) || Objects.equal(bean.substring((bean.indexOf(".") + 1)), "Float"))) {
            int _indexOf_3 = bean.indexOf(".");
            int _plus_3 = (_indexOf_3 + 1);
            String _substring_7 = bean.substring(_plus_3);
            _builder.append(_substring_7);
          } else {
            _builder.append("String");
          }
        }
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("      ");
    _builder.append("return ");
    String _firstLower_15 = StringExtensions.toFirstLower(className);
    _builder.append(_firstLower_15, "      ");
    _builder.append("x!");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return nil");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func writeJSON(x : ");
    _builder.append(className, "  ");
    _builder.append(") -> NSDictionary");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("{ return [    ");
    _builder.newLine();
    {
      boolean _hasElements = false;
      for(final String bean_1 : classParameterList) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(", ", "");
        }
        _builder.append("       \"");
        String _substring_8 = bean_1.substring(0, bean_1.indexOf("."));
        _builder.append(_substring_8);
        _builder.append("\": ");
        {
          if (((Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Int") || Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Double")) || Objects.equal(bean_1.substring((bean_1.indexOf(".") + 1)), "Float"))) {
            _builder.append("NSNumber(value: x.");
            String _substring_9 = bean_1.substring(0, bean_1.indexOf("."));
            _builder.append(_substring_9);
            _builder.append(")");
          } else {
            _builder.append("x.");
            String _substring_10 = bean_1.substring(0, bean_1.indexOf("."));
            _builder.append(_substring_10);
            _builder.append(" as NSString");
          }
        }
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("     ]");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("} ");
    _builder.newLine();
    _builder.newLine();
    _builder.append("  ");
    _builder.append("static func makeFromCSV(lines: String) -> [");
    _builder.append(className, "  ");
    _builder.append("]");
    _builder.newLineIfNotEmpty();
    _builder.append("  ");
    _builder.append("{ var res : [");
    _builder.append(className, "  ");
    _builder.append("] = [");
    _builder.append(className, "  ");
    _builder.append("]()");
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("if lines.count == 0");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ return res }");
    _builder.newLine();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("let rows : [String] = Ocl.parseCSVtable(rows: lines)");
    _builder.newLine();
    _builder.newLine();
    _builder.append("    ");
    _builder.append("for (_,row) in rows.enumerated()");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("{ if row.count == 0 {");
    _builder.newLine();
    _builder.append("    \t");
    _builder.append("//check");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("else");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("{ let x : ");
    _builder.append(className, "      ");
    _builder.append("? = parseCSV(line: row)");
    _builder.newLineIfNotEmpty();
    _builder.append("        ");
    _builder.append("if (x != nil)");
    _builder.newLine();
    _builder.append("        ");
    _builder.append("{ res.append(x!) }");
    _builder.newLine();
    _builder.append("      ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("    ");
    _builder.append("return res");
    _builder.newLine();
    _builder.append("  ");
    _builder.append("}");
    _builder.newLine();
    _builder.append("}");
    _builder.newLine();
    _builder.newLine();
    return _builder.toString();
  }

  /**
   * View Controller Class
   */
  public CharSequence generateClassViewControllerSwift(final Usecase u, final List<String> usecaseParameterList) {
    CharSequence _xblockexpression = null;
    {
      String usecaseName = StringExtensions.toFirstUpper(u.getName());
      String entityName = StringExtensions.toFirstUpper(this._swiftClassifierElements.getEntity(u));
      CharSequence _xifexpression = null;
      boolean _contains = usecaseName.contains("Create");
      if (_contains) {
        StringConcatenation _builder = new StringConcatenation();
        _builder.append("import UIKit");
        _builder.newLine();
        _builder.newLine();
        _builder.append("class ");
        _builder.append(usecaseName);
        _builder.append("ViewController : UIViewController");
        _builder.newLineIfNotEmpty();
        _builder.append("{");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("var modelfacade : ModelFacade = ModelFacade.getInstance()");
        _builder.newLine();
        {
          EList<ParameterDeclaration> _params = u.getParams();
          for(final ParameterDeclaration par : _params) {
            _builder.append("  var validator");
            Object _get = this._mobileExpressionsInterpreterSwift.get(par.getType());
            _builder.append(_get);
            _builder.append(" : ");
            Object _get_1 = this._mobileExpressionsInterpreterSwift.get(par.getType());
            _builder.append(_get_1);
            _builder.append("Bean = ");
            Object _get_2 = this._mobileExpressionsInterpreterSwift.get(par.getType());
            _builder.append(_get_2);
            _builder.append("Bean()");
          }
        }
        _builder.newLineIfNotEmpty();
        _builder.newLine();
        {
          for(final String bean : usecaseParameterList) {
            _builder.append("  @IBOutlet weak var ");
            String _substring = bean.substring(0, bean.indexOf("."));
            _builder.append(_substring);
            _builder.append("Input: UITextField!");
            _builder.newLineIfNotEmpty();
          }
        }
        _builder.newLine();
        _builder.append("  ");
        _builder.append("override func viewDidLoad()");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("{ super.viewDidLoad()");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("}");
        _builder.newLine();
        _builder.newLine();
        _builder.append("  ");
        _builder.append("@IBAction func ");
        _builder.append(usecaseName, "  ");
        _builder.append("(_ sender: Any) {");
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("guard  ");
        {
          boolean _hasElements = false;
          for(final String bean_1 : usecaseParameterList) {
            if (!_hasElements) {
              _hasElements = true;
            } else {
              _builder.appendImmediate(", \n", "    ");
            }
            _builder.append(" let ");
            String _substring_1 = bean_1.substring(0, bean_1.indexOf("."));
            _builder.append(_substring_1, "    ");
            _builder.append(" = ");
            String _substring_2 = bean_1.substring(0, bean_1.indexOf("."));
            _builder.append(_substring_2, "    ");
            _builder.append("Input.text");
          }
        }
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
        _builder.append("else { return }");
        _builder.newLine();
        _builder.newLine();
        _builder.append("    ");
        _builder.append("modelfacade.");
        _builder.append(usecaseName, "    ");
        _builder.append("(x: ");
        {
          EList<ParameterDeclaration> _params_1 = u.getParams();
          for(final ParameterDeclaration par_1 : _params_1) {
            Object _get_3 = this._mobileExpressionsInterpreterSwift.get(par_1.getType());
            _builder.append(_get_3, "    ");
          }
        }
        _builder.append("VO(");
        {
          EList<ParameterDeclaration> _params_2 = u.getParams();
          boolean _hasElements_1 = false;
          for(final ParameterDeclaration par_2 : _params_2) {
            if (!_hasElements_1) {
              _hasElements_1 = true;
            } else {
              _builder.appendImmediate(",", "    ");
            }
            String _name = par_2.getName();
            _builder.append(_name, "    ");
            _builder.append("x: ");
            Object _get_4 = this._mobileExpressionsInterpreterSwift.get(par_2.getType());
            _builder.append(_get_4, "    ");
          }
        }
        _builder.append("))");
        _builder.newLineIfNotEmpty();
        _builder.append("  ");
        _builder.append("}");
        _builder.newLine();
        _builder.newLine();
        _builder.append("  ");
        _builder.append("override func didReceiveMemoryWarning()");
        _builder.newLine();
        _builder.append("  ");
        _builder.append("{ super.didReceiveMemoryWarning() }");
        _builder.newLine();
        _builder.newLine();
        _builder.append("}");
        _builder.newLine();
        _xifexpression = _builder;
      } else {
        CharSequence _xifexpression_1 = null;
        boolean _contains_1 = usecaseName.contains("List");
        if (_contains_1) {
          StringConcatenation _builder_1 = new StringConcatenation();
          _builder_1.append("import Foundation");
          _builder_1.newLine();
          _builder_1.append("import UIKit");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("class ");
          _builder_1.append(usecaseName);
          _builder_1.append("ViewController : UIViewController, UITableViewDataSource, UITableViewDelegate");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("{");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("var model : ModelFacade = ModelFacade.getInstance()");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("@IBOutlet weak var tableView: UITableView!");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("var ");
          String _firstLower = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower, "  ");
          _builder_1.append("List : [");
          _builder_1.append(entityName, "  ");
          _builder_1.append("VO] = [");
          _builder_1.append(entityName, "  ");
          _builder_1.append("VO]()");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("  ");
          _builder_1.append("{ didSet");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("{ DispatchQueue.main.async { self.tableView.reloadData() } }");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("override func viewDidLoad()");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("{ super.viewDidLoad()");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("self.tableView.delegate = self");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("self.tableView.dataSource = self");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("self.");
          String _firstLower_1 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_1, "    ");
          _builder_1.append("List = model.list");
          _builder_1.append(entityName, "    ");
          _builder_1.append("()");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("  ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("override func didReceiveMemoryWarning()");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("{ super.didReceiveMemoryWarning() }");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("func numberOfSections(in tableView: UITableView) -> Int");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("{ return 1 }");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("func tableView(_ tableView: UITableView, numberOfRowsInSection section: Int) -> Int");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("{ return self.");
          String _firstLower_2 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_2, "  ");
          _builder_1.append("List.count }");
          _builder_1.newLineIfNotEmpty();
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("func tableView(_ tableView: UITableView, cellForRowAt indexPath: IndexPath) -> UITableViewCell");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("{ let cell = self.tableView.dequeueReusableCell(withIdentifier: \"Cell\", for: indexPath)");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("self.");
          String _firstLower_3 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_3, "    ");
          _builder_1.append("List = model.list");
          _builder_1.append(entityName, "    ");
          _builder_1.append("()");
          _builder_1.newLineIfNotEmpty();
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("if indexPath.row < self.");
          String _firstLower_4 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_4, "    ");
          _builder_1.append("List.count");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("{ let item = self.");
          String _firstLower_5 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_5, "    ");
          _builder_1.append("List[indexPath.row]");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("      ");
          _builder_1.append("cell.textLabel?.text = item.toString()");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("else");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("{ cell.textLabel?.text = \"\" }");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.newLine();
          _builder_1.append("    ");
          _builder_1.append("return cell");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("func tableView(_ tableView: UITableView, didSelectRowAt indexPath : IndexPath)");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("{ if indexPath.row < ");
          String _firstLower_6 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_6, "  ");
          _builder_1.append("List.count");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("{ let item = ");
          String _firstLower_7 = StringExtensions.toFirstLower(entityName);
          _builder_1.append(_firstLower_7, "    ");
          _builder_1.append("List[indexPath.row]");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("      ");
          _builder_1.append("model.setSelected");
          _builder_1.append(entityName, "      ");
          _builder_1.append("(x: item)");
          _builder_1.newLineIfNotEmpty();
          _builder_1.append("    ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.append("  ");
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.append("}");
          _builder_1.newLine();
          _builder_1.newLine();
          _builder_1.newLine();
          _xifexpression_1 = _builder_1;
        }
        _xifexpression = _xifexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public String changereturnStatement(final Boolean statement) {
    if (((statement).booleanValue() == false)) {
      this.returnStatement = true;
    } else {
      this.returnStatement = false;
    }
    return "";
  }

  public String getReturn(final String s) {
    this.getReturn(s);
    return "";
  }
}
