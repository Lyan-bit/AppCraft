package org.xtext.example.generator;

import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;
import org.eclipse.xtext.xbase.lib.Conversions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.xtext.example.mobile.Activity;
import org.xtext.example.mobile.Attribute;
import org.xtext.example.mobile.BasicExpression;
import org.xtext.example.mobile.BasicStatements;
import org.xtext.example.mobile.BoundedLoopStatement;
import org.xtext.example.mobile.BractedStatement;
import org.xtext.example.mobile.Break;
import org.xtext.example.mobile.ClassBodyElement;
import org.xtext.example.mobile.Classifier;
import org.xtext.example.mobile.ConditionalExpression;
import org.xtext.example.mobile.ConditionalStatement;
import org.xtext.example.mobile.Continue;
import org.xtext.example.mobile.CreationStatement;
import org.xtext.example.mobile.DataType;
import org.xtext.example.mobile.Enumeration;
import org.xtext.example.mobile.EvaluationStatement;
import org.xtext.example.mobile.ExecuteExpression;
import org.xtext.example.mobile.ExecutionStatement;
import org.xtext.example.mobile.Expression;
import org.xtext.example.mobile.ExtendedBy;
import org.xtext.example.mobile.Extends;
import org.xtext.example.mobile.FullStatement;
import org.xtext.example.mobile.FunctionExpression;
import org.xtext.example.mobile.Invariant;
import org.xtext.example.mobile.LambdaExpression;
import org.xtext.example.mobile.LetExpression;
import org.xtext.example.mobile.MachineLearning;
import org.xtext.example.mobile.OperationDeclaration;
import org.xtext.example.mobile.Par;
import org.xtext.example.mobile.Parameter;
import org.xtext.example.mobile.ParameterDeclaration;
import org.xtext.example.mobile.Precondition;
import org.xtext.example.mobile.Ref;
import org.xtext.example.mobile.ReturnStatement;
import org.xtext.example.mobile.SkipStatement;
import org.xtext.example.mobile.Statement;
import org.xtext.example.mobile.Stereotype;
import org.xtext.example.mobile.Type;
import org.xtext.example.mobile.UnBoundedLoopStatement;
import org.xtext.example.mobile.Usage;
import org.xtext.example.mobile.Usecase;
import org.xtext.example.mobile.UsecaseBodyElement;
import org.xtext.example.mobile.UsecaseExpression;

@SuppressWarnings("all")
public class KotlinClassifierElements {
  @Inject
  @Extension
  private MobileExpressionsInterpreterKotlin _mobileExpressionsInterpreterKotlin;

  @Inject
  @Extension
  private IQualifiedNameProvider _iQualifiedNameProvider;

  @Inject
  @Extension
  private KotlinClassifier _kotlinClassifier;

  @Inject
  @Extension
  private MobileGenerator _mobileGenerator;

  private boolean returnStatement = false;

  public String getValueofDataType(final String type) {
    String returning = "";
    boolean _equals = Objects.equal(type, "String");
    if (_equals) {
      returning = "\"\"";
    } else {
      boolean _equals_1 = Objects.equal(type, "Boolean");
      if (_equals_1) {
        returning = "false";
      } else {
        boolean _equals_2 = Objects.equal(type, "Int");
        if (_equals_2) {
          returning = "0";
        } else {
          boolean _equals_3 = Objects.equal(type, "Double");
          if (_equals_3) {
            returning = "0.0";
          } else {
            boolean _equals_4 = Objects.equal(type, "Float");
            if (_equals_4) {
              returning = "0.0F";
            } else {
              boolean _equals_5 = Objects.equal(type, "Date");
              if (_equals_5) {
                returning = "\"\"";
              } else {
                boolean _equals_6 = Objects.equal(type, "Bitmap");
                if (_equals_6) {
                  returning = "\"\"";
                } else {
                  boolean _contains = type.contains("ArrayList");
                  if (_contains) {
                    returning = (type + "()");
                  } else {
                    boolean _contains_1 = type.contains("List");
                    if (_contains_1) {
                      returning = (type + "()");
                    } else {
                      boolean _contains_2 = type.contains("HashMap");
                      if (_contains_2) {
                        returning = (type + "()");
                      } else {
                        returning = "";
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
    return returning;
  }

  public int parameterNumber = 0;

  public String printConstantDataBase(final List<String> list, final String name) {
    String returning = "";
    this.parameterNumber = 0;
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      String _string = list.get(i).toString();
      int _indexOf = list.get(i).toString().indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _string.substring(_plus);
      boolean _equals = Objects.equal(_substring, name);
      if (_equals) {
        int _parameterNumber = this.parameterNumber;
        this.parameterNumber = (_parameterNumber + 1);
        String _returning = returning;
        String _firstLower = StringExtensions.toFirstLower(name);
        String _plus_1 = ("        const val " + _firstLower);
        String _plus_2 = (_plus_1 + "Col");
        String _firstUpper = StringExtensions.toFirstUpper(list.get(i).toString().substring(0, list.get(i).toString().indexOf(".")));
        String _plus_3 = (_plus_2 + _firstUpper);
        String _plus_4 = (_plus_3 + " = ");
        String _plus_5 = (_plus_4 + Integer.valueOf(this.parameterNumber));
        String _plus_6 = (_plus_5 + "\n");
        returning = (_returning + _plus_6);
      }
    }
    return returning;
  }

  public String printParameterStringDataBase(final List<String> list, final String name) {
    String returning = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      String _string = list.get(i).toString();
      int _indexOf = list.get(i).toString().indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _string.substring(_plus);
      boolean _equals = Objects.equal(_substring, name);
      if (_equals) {
        String _returning = returning;
        String _substring_1 = list.get(i).toString().substring(0, list.get(i).toString().indexOf("."));
        String _plus_1 = ("\"" + _substring_1);
        String _plus_2 = (_plus_1 + "\"");
        returning = (_returning + _plus_2);
        if ((((i + 1) < ((Object[])Conversions.unwrapArray(list, Object.class)).length) && Objects.equal(list.get((i + 1)).toString().substring((list.get((i + 1)).toString().indexOf("&") + 1)), name))) {
          String _returning_1 = returning;
          returning = (_returning_1 + ", ");
        }
      }
    }
    return returning;
  }

  public String printParameterDataBase(final List<String> list, final String name) {
    String returning = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      String _string = list.get(i).toString();
      int _indexOf = list.get(i).toString().indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _string.substring(_plus);
      boolean _equals = Objects.equal(_substring, name);
      if (_equals) {
        String _returning = returning;
        String _substring_1 = list.get(i).toString().substring(0, list.get(i).toString().indexOf("."));
        returning = (_returning + _substring_1);
        if ((((i + 1) < ((Object[])Conversions.unwrapArray(list, Object.class)).length) && Objects.equal(list.get((i + 1)).toString().substring((list.get((i + 1)).toString().indexOf("&") + 1)), name))) {
          String _returning_1 = returning;
          returning = (_returning_1 + ", ");
        }
      }
    }
    return returning;
  }

  public String printParameterPersist(final String name, final List<String> list) {
    String returning = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      String _string = list.get(i).toString();
      int _indexOf = list.get(i).toString().indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _string.substring(_plus);
      boolean _equals = Objects.equal(_substring, name);
      if (_equals) {
        String _returning = returning;
        String _substring_1 = list.get(i).toString().substring(0, list.get(i).toString().indexOf("."));
        String _plus_1 = ("x." + _substring_1);
        returning = (_returning + _plus_1);
        if ((((i + 1) < ((Object[])Conversions.unwrapArray(list, Object.class)).length) && Objects.equal(list.get((i + 1)).toString().substring((list.get((i + 1)).toString().indexOf("&") + 1)), name))) {
          String _returning_1 = returning;
          returning = (_returning_1 + ", ");
        }
      }
    }
    return returning;
  }

  public Object generateParameterDeclaration(final ParameterDeclaration parameter) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public Object generateParameterDeclaration(final Par parameter) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public Object generateActivity(final Activity activity) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<Statement> _statements = activity.getStatements();
      for(final Statement statement : _statements) {
        Object _generateStatements = this.generateStatements(statement);
        _builder.append(_generateStatements);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  public Object generateStatements(final Statement statement) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateStatement = this.generateStatement(statement);
    _builder.append(_generateStatement);
    return _builder;
  }

  protected Object _generateStatement(final UnBoundedLoopStatement loop) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("        ");
    _builder.append("for (");
    String _name = loop.getPar().getName();
    _builder.append(_name, "        ");
    _builder.append(" in ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(loop.getCondition());
    _builder.append(_get, "        ");
    _builder.append(") {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _generateStatements = this.generateStatements(loop.getStatement());
    _builder.append(_generateStatements, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("}");
    return _builder;
  }

  protected Object _generateStatement(final BoundedLoopStatement loop) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("        ");
    _builder.append("while (");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(loop.getCondition());
    _builder.append(_get, "        ");
    _builder.append(") {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _generateStatements = this.generateStatements(loop.getStatement());
    _builder.append(_generateStatements, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    _builder.append("}");
    return _builder;
  }

  protected Object _generateStatement(final ConditionalStatement conditional) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("        ");
    _builder.append("if (");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(conditional.getCondition());
    _builder.append(_get, "        ");
    _builder.append(") {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t  ");
    Object _generateStatements = this.generateStatements(conditional.getThen());
    _builder.append(_generateStatements, "\t  ");
    _builder.newLineIfNotEmpty();
    _builder.append("        ");
    _builder.append("}");
    {
      Statement _elses = conditional.getElses();
      boolean _tripleNotEquals = (_elses != null);
      if (_tripleNotEquals) {
        _builder.append(" else {");
        _builder.newLineIfNotEmpty();
        _builder.append("      ");
        Object _generateStatements_1 = this.generateStatements(conditional.getElses());
        _builder.append(_generateStatements_1, "      ");
        _builder.newLineIfNotEmpty();
        _builder.append("        ");
        _builder.append("}");
        _builder.newLine();
      }
    }
    return _builder;
  }

  protected Object _generateStatement(final CreationStatement creation) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("        ");
    _builder.append("var ");
    String _name = creation.getName();
    _builder.append(_name, "        ");
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(creation.getType());
    _builder.append(_get, "        ");
    return _builder;
  }

  protected Object _generateStatement(final ExecuteExpression execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("        ");
    Object _generateExecuteExpression = this.generateExecuteExpression(execute);
    _builder.append(_generateExecuteExpression, "        ");
    return _builder;
  }

  protected Object _generateExecuteExpression(final EvaluationStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    {
      CreationStatement _create = execute.getCreate();
      boolean _tripleNotEquals = (_create != null);
      if (_tripleNotEquals) {
        _builder.append("  ");
        String _name = execute.getCreate().getName();
        _builder.append(_name);
        _builder.append(" ");
      } else {
        Usage _sfRef = execute.getSfRef();
        boolean _tripleNotEquals_1 = (_sfRef != null);
        if (_tripleNotEquals_1) {
          _builder.append("  ");
          Object _get = this._mobileExpressionsInterpreterKotlin.get(execute.getSfRef());
          _builder.append(_get);
          _builder.append(" ");
        } else {
          String _result = execute.getResult();
          boolean _tripleNotEquals_2 = (_result != null);
          if (_tripleNotEquals_2) {
            _builder.append("  result ");
          }
        }
      }
    }
    _builder.append(" = ");
    Object _generateExpressions = this.generateExpressions(execute.getRight());
    _builder.append(_generateExpressions);
    return _builder;
  }

  protected Object _generateExecuteExpression(final SkipStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Skip");
    return _builder;
  }

  protected Object _generateExecuteExpression(final Continue execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Continue");
    return _builder;
  }

  protected Object _generateExecuteExpression(final Break execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Break");
    return _builder;
  }

  protected Object _generateExecuteExpression(final FullStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("var ");
    String _name = execute.getName();
    _builder.append(_name);
    _builder.append(" : ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(execute.getType());
    _builder.append(_get);
    _builder.append(" = ");
    Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(execute.getExpression1());
    _builder.append(_get_1);
    return _builder;
  }

  protected Object _generateExecuteExpression(final ExecutionStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterKotlin.get(execute.getExpression2());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateExecuteExpression(final ReturnStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("return ");
    {
      Object _get = this._mobileExpressionsInterpreterKotlin.get(execute.getExpression3());
      boolean _tripleNotEquals = (_get != null);
      if (_tripleNotEquals) {
        Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(execute.getExpression3());
        _builder.append(_get_1);
      }
    }
    return _builder;
  }

  protected Object _generateExecuteExpression(final BractedStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("(");
    Object _generateStatements = this.generateStatements(execute.getStatement());
    _builder.append(_generateStatements);
    _builder.append(")");
    return _builder;
  }

  protected Object _generateExecuteExpression(final FunctionExpression execute) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = execute.getName();
    _builder.append(_name);
    _builder.append(" (");
    {
      EList<Expression> _params = execute.getParams();
      boolean _hasElements = false;
      for(final Expression par : _params) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(", ", "");
        }
        Object _get = this._mobileExpressionsInterpreterKotlin.get(par);
        _builder.append(_get);
      }
    }
    _builder.append(")");
    return _builder;
  }

  public Object getStructuralFeatureReference(final Usage ref) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterKotlin.get(ref.getRef());
    _builder.append(_get);
    return _builder;
  }

  public Object generateExpressions(final Expression e) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateExpression = this.generateExpression(e);
    _builder.append(_generateExpression);
    return _builder;
  }

  protected Object _generateExpression(final BasicExpression be) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterKotlin.get(be);
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateExpression(final ConditionalExpression ce) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("if (");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(ce.getExpression());
    _builder.append(_get);
    _builder.append(") {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(ce.getExpression1());
    _builder.append(_get_1, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("\t\t\t");
    _builder.append("}");
    _builder.newLine();
    _builder.append("\t");
    _builder.append("else {");
    _builder.newLine();
    _builder.append("\t");
    Object _get_2 = this._mobileExpressionsInterpreterKotlin.get(ce.getExpression2());
    _builder.append(_get_2, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("\t\t\t");
    _builder.append("}");
    return _builder;
  }

  protected Object _generateExpression(final LambdaExpression la) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("lambda ");
    String _name = la.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(la.getType());
    _builder.append(_get);
    _builder.append(" in ");
    Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(la.getExpression());
    _builder.append(_get_1);
    return _builder;
  }

  protected Object _generateExpression(final LetExpression le) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("let ");
    String _name = le.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(le.getType());
    _builder.append(_get);
    _builder.append(" = ");
    Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(le.getExpression());
    _builder.append(_get_1);
    _builder.append(" in ");
    Object _get_2 = this._mobileExpressionsInterpreterKotlin.get(le.getExpression1());
    _builder.append(_get_2);
    return _builder;
  }

  public Object generateUsecaseBodyElement(final UsecaseBodyElement body) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateUsecaseElements = this.generateUsecaseElements(body);
    _builder.append(_generateUsecaseElements);
    return _builder;
  }

  protected Object _generateUsecaseElements(final MachineLearning ml) {
    StringConcatenation _builder = new StringConcatenation();
    return _builder;
  }

  protected Object _generateUsecaseElements(final Parameter parameter) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("private var ");
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public Object generateParamsDeclaration(final ParameterDeclaration parameter) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("private var ");
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public String printParameter(final List<String> enumes, final String name) {
    String returning = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(enumes, Object.class)).length); i++) {
      String _substring = enumes.get(i).substring(0, enumes.get(i).indexOf("."));
      boolean _equals = Objects.equal(_substring, name);
      if (_equals) {
        String _returning = returning;
        String _get = enumes.get(i);
        int _indexOf = enumes.get(i).indexOf(".");
        int _plus = (_indexOf + 1);
        String _substring_1 = _get.substring(_plus);
        String _plus_1 = ("\"" + _substring_1);
        String _plus_2 = (_plus_1 + "\"");
        returning = (_returning + _plus_2);
        if ((((i + 1) < ((Object[])Conversions.unwrapArray(enumes, Object.class)).length) && Objects.equal(enumes.get((i + 1)).substring(0, enumes.get((i + 1)).indexOf(".")), name))) {
          String _returning_1 = returning;
          returning = (_returning_1 + ", ");
        }
      }
    }
    return returning;
  }

  public CharSequence generateUsecaseParameter(final UsecaseBodyElement par) {
    CharSequence _xifexpression = null;
    if ((par instanceof Parameter)) {
      StringConcatenation _builder = new StringConcatenation();
      String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(par).getLastSegment();
      _builder.append(_lastSegment);
      _builder.append(": ");
      Object _get = this._mobileExpressionsInterpreterKotlin.get(((Parameter)par).getType());
      _builder.append(_get);
      _xifexpression = _builder;
    }
    return _xifexpression;
  }

  public CharSequence generateUsecaseParameterX(final UsecaseBodyElement par) {
    CharSequence _xifexpression = null;
    if ((par instanceof Parameter)) {
      StringConcatenation _builder = new StringConcatenation();
      String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(par).getLastSegment();
      _builder.append(_lastSegment);
      _builder.append("x: ");
      Object _get = this._mobileExpressionsInterpreterKotlin.get(((Parameter)par).getType());
      _builder.append(_get);
      _xifexpression = _builder;
    }
    return _xifexpression;
  }

  protected Object _generateUsecaseElements(final Precondition pre) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterKotlin.get(pre.getExpression());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateUsecaseElements(final Extends extend) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(extend.getExtends()).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _generateUsecaseElements(final ExtendedBy extend) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(extend.getExtendby()).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _generateUsecaseElements(final Activity activity) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<Statement> _statements = activity.getStatements();
      for(final Statement statement : _statements) {
        Object _generateStatements = this.generateStatements(statement);
        _builder.append(_generateStatements);
      }
    }
    return _builder;
  }

  protected Object _generateUsecaseElements(final UsecaseExpression usecaseExpression) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterKotlin.get(usecaseExpression.getExpression());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateUsecaseElements(final Stereotype stereotype) {
    StringConcatenation _builder = new StringConcatenation();
    return _builder;
  }

  public Object generateClassBody(final ClassBodyElement body) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateClassElements = this.generateClassElements(body);
    _builder.append(_generateClassElements);
    return _builder;
  }

  protected Object _generateClassElements(final Attribute attribute) {
    StringConcatenation _builder = new StringConcatenation();
    {
      Classifier _ref = attribute.getType().getRef();
      if ((_ref instanceof org.xtext.example.mobile.Class)) {
        _builder.append("    private lateinit var ");
        Object _get = this._mobileExpressionsInterpreterKotlin.get(attribute.getType().getRef());
        _builder.append(_get);
        _builder.append("Bean: ");
        Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(attribute.getType().getRef());
        _builder.append(_get_1);
        _builder.append("Bean");
        _builder.newLineIfNotEmpty();
      } else {
        Classifier _ref_1 = attribute.getType().getRef();
        if ((_ref_1 instanceof Enumeration)) {
          _builder.append("   var ");
          String _name = attribute.getName();
          _builder.append(_name);
          _builder.append(" = \"\"");
          {
            String _kind = attribute.getKind();
            boolean _tripleNotEquals = (_kind != null);
            if (_tripleNotEquals) {
              _builder.append(" /* ");
              String _kind_1 = attribute.getKind();
              _builder.append(_kind_1);
              _builder.append(" */");
            }
          }
          _builder.newLineIfNotEmpty();
        } else {
          Type _type = attribute.getType();
          if ((_type instanceof DataType)) {
            _builder.append("    var ");
            String _name_1 = attribute.getName();
            _builder.append(_name_1);
            _builder.append(" = ");
            String _valueofDataType = this.getValueofDataType(this._mobileExpressionsInterpreterKotlin.get(attribute.getType()).toString());
            _builder.append(_valueofDataType);
            _builder.append(" ");
            {
              String _kind_2 = attribute.getKind();
              boolean _tripleNotEquals_1 = (_kind_2 != null);
              if (_tripleNotEquals_1) {
                _builder.append(" /* ");
                String _kind_3 = attribute.getKind();
                _builder.append(_kind_3);
                _builder.append(" */");
              }
            }
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    return _builder;
  }

  protected Object _generateClassElements(final OperationDeclaration operation) {
    CharSequence _xblockexpression = null;
    {
      String operationName = operation.getName();
      this.returnStatement = false;
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("\t    ");
      _builder.append("fun ");
      _builder.append(operationName, "\t    ");
      _builder.append("(");
      {
        EList<ParameterDeclaration> _params = operation.getParams();
        boolean _hasElements = false;
        for(final ParameterDeclaration par : _params) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "\t    ");
          }
          Object _generateParameterDeclaration = this.generateParameterDeclaration(par);
          _builder.append(_generateParameterDeclaration, "\t    ");
        }
      }
      _builder.append(") ");
      {
        Type _type = operation.getType();
        boolean _tripleNotEquals = (_type != null);
        if (_tripleNotEquals) {
          _builder.append(": ");
          Object _get = this._mobileExpressionsInterpreterKotlin.get(operation.getType());
          _builder.append(_get, "\t    ");
        }
      }
      _builder.append(" {");
      _builder.newLineIfNotEmpty();
      {
        Activity _activity = operation.getActivity();
        if ((_activity instanceof Activity)) {
          {
            EList<Statement> _statements = operation.getActivity().getStatements();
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
      _builder.append("\t\t");
      _builder.newLine();
      _builder.append("\t\t");
      {
        if (this.returnStatement) {
          String _changereturnStatement_1 = this.changereturnStatement(Boolean.valueOf(this.returnStatement));
          _builder.append(_changereturnStatement_1, "\t\t");
          Object _generateActivity = this.generateActivity(operation.getActivity());
          _builder.append(_generateActivity, "\t\t");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
        } else {
          _builder.append("var result = ");
          {
            Type _type_1 = operation.getType();
            boolean _tripleNotEquals_1 = (_type_1 != null);
            if (_tripleNotEquals_1) {
              String _valueofDataType = this.getValueofDataType(this._mobileExpressionsInterpreterKotlin.get(operation.getType()).toString());
              _builder.append(_valueofDataType, "\t\t");
            } else {
              _builder.append("\"\"");
            }
          }
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("\t\t");
          Object _generateActivity_1 = this.generateActivity(operation.getActivity());
          _builder.append(_generateActivity_1, "\t\t\t\t");
          _builder.newLineIfNotEmpty();
          _builder.append("\t\t");
          _builder.append("return result");
          _builder.newLine();
        }
      }
      _builder.append("\t\t             ");
      _builder.newLine();
      _builder.append("}\t\t\t");
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  protected Object _generateClassElements(final Invariant invariant) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("if (d");
    Object _get = this._mobileExpressionsInterpreterKotlin.get(invariant);
    _builder.append(_get);
    _builder.append(") {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t        ");
    _builder.append("} else {");
    _builder.newLine();
    _builder.append("\t            ");
    _builder.append("errors.add(\"Constraint: d");
    Object _get_1 = this._mobileExpressionsInterpreterKotlin.get(invariant);
    _builder.append(_get_1, "\t            ");
    _builder.append(" failed\")");
    _builder.newLineIfNotEmpty();
    _builder.append("\t        ");
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  protected Object _generateClassElements(final Stereotype stereotype) {
    StringConcatenation _builder = new StringConcatenation();
    return _builder;
  }

  public String printParameterXList(final List<UsecaseBodyElement> list, final String name) {
    String returning = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      QualifiedName _fullyQualifiedName = this._iQualifiedNameProvider.getFullyQualifiedName(list.get(i));
      int _segmentCount = this._iQualifiedNameProvider.getFullyQualifiedName(list.get(i)).getSegmentCount();
      int _minus = (_segmentCount - 2);
      String _segment = _fullyQualifiedName.getSegment(_minus);
      boolean _equals = Objects.equal(_segment, name);
      if (_equals) {
        String _returning = returning;
        CharSequence _generateUsecaseParameterX = this.generateUsecaseParameterX(list.get(i));
        returning = (_returning + _generateUsecaseParameterX);
        if ((((i + 1) < ((Object[])Conversions.unwrapArray(list, Object.class)).length) && Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(list.get((i + 1))).getSegment((this._iQualifiedNameProvider.getFullyQualifiedName(list.get(i)).getSegmentCount() - 2)), name))) {
          String _returning_1 = returning;
          returning = (_returning_1 + ", ");
        }
      }
    }
    return returning;
  }

  public String printPagerAdapter(final List<String> list) {
    String returning = "    ";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      {
        String _returning = returning;
        String _get = list.get(i);
        String _plus = ((((("if (position == " + Integer.valueOf(i)) + ") {") + "\n") + 
          "        return ") + _get);
        String _plus_1 = (_plus + "Fragment.newInstance(mContext)");
        String _plus_2 = (_plus_1 + 
          "    } \n");
        returning = (_returning + _plus_2);
        int _length = ((Object[])Conversions.unwrapArray(list, Object.class)).length;
        boolean _lessThan = ((i + 1) < _length);
        if (_lessThan) {
          String _returning_1 = returning;
          returning = (_returning_1 + "    else ");
        } else {
          String _returning_2 = returning;
          String _get_1 = list.get(0);
          String _plus_3 = ("    return " + _get_1);
          String _plus_4 = (_plus_3 + "Fragment.newInstance(mContext) \n");
          returning = (_returning_2 + _plus_4);
        }
      }
    }
    return returning;
  }

  public String getEntity(final Usecase usecase) {
    String returning = "";
    EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
    for (final UsecaseBodyElement element : _usecaseBodyElement) {
      if ((element instanceof Stereotype)) {
        Ref _ref = ((Stereotype)element).getRef();
        boolean _tripleNotEquals = (_ref != null);
        if (_tripleNotEquals) {
          Ref _ref_1 = ((Stereotype)element).getRef();
          if ((_ref_1 instanceof Ref)) {
            Ref _ref_2 = ((Stereotype)element).getRef();
            if ((_ref_2 instanceof Classifier)) {
              returning = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment();
            }
          }
        }
      }
    }
    return returning;
  }

  public String getSecondEntity(final Usecase usecase, final String entityName) {
    String returning = "";
    EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
    for (final UsecaseBodyElement element : _usecaseBodyElement) {
      if ((element instanceof Stereotype)) {
        Ref _ref = ((Stereotype)element).getRef();
        boolean _tripleNotEquals = (_ref != null);
        if (_tripleNotEquals) {
          Ref _ref_1 = ((Stereotype)element).getRef();
          if ((_ref_1 instanceof Ref)) {
            Ref _ref_2 = ((Stereotype)element).getRef();
            if ((_ref_2 instanceof Classifier)) {
              String _string = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment().toString();
              boolean _notEquals = (!Objects.equal(_string, entityName));
              if (_notEquals) {
                returning = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment();
              }
            }
          }
        }
      }
    }
    return returning;
  }

  public String getEntity(final Usecase usecase, final String par) {
    String returning = "";
    int i = (-1);
    EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
    for (final UsecaseBodyElement element : _usecaseBodyElement) {
      {
        int _i = i;
        i = (_i + 1);
        if ((element instanceof Stereotype)) {
          Ref _ref = ((Stereotype)element).getRef();
          boolean _tripleNotEquals = (_ref != null);
          if (_tripleNotEquals) {
            Ref _ref_1 = ((Stereotype)element).getRef();
            if ((_ref_1 instanceof Ref)) {
              if ((((((Stereotype)element).getRef() instanceof ParameterDeclaration) && Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment().toString(), par)) || ((((Stereotype)element).getRef() instanceof Parameter) && Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment().toString(), par)))) {
                final UsecaseBodyElement x = usecase.getUsecaseBodyElement().get((i + 1));
                if ((x instanceof Stereotype)) {
                  Ref _ref_2 = ((Stereotype)x).getRef();
                  boolean _tripleNotEquals_1 = (_ref_2 != null);
                  if (_tripleNotEquals_1) {
                    Ref _ref_3 = ((Stereotype)x).getRef();
                    if ((_ref_3 instanceof Classifier)) {
                      returning = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)x).getRef()).getLastSegment();
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    return returning;
  }

  public String getEntityFromParameter(final Usecase usecase) {
    String returning = "";
    EList<ParameterDeclaration> _params = usecase.getParams();
    for (final ParameterDeclaration element : _params) {
      Classifier _ref = element.getType().getRef();
      if ((_ref instanceof org.xtext.example.mobile.Class)) {
        returning = this._iQualifiedNameProvider.getFullyQualifiedName(element.getType().getRef()).getLastSegment();
      }
    }
    return returning;
  }

  public String getID(final String entityName, final List<String> idList) {
    StringConcatenation _builder = new StringConcatenation();
    {
      for(final String element : idList) {
        {
          int _indexOf = element.indexOf(".");
          int _plus = (_indexOf + 1);
          String _substring = element.substring(_plus, element.indexOf("@"));
          boolean _equals = Objects.equal(_substring, entityName);
          if (_equals) {
            String _substring_1 = element.substring(0, element.indexOf("."));
            _builder.append(_substring_1);
          }
        }
      }
    }
    return _builder.toString();
  }

  public String getIDType(final String id, final List<String> idList) {
    StringConcatenation _builder = new StringConcatenation();
    {
      for(final String element : idList) {
        {
          String _substring = element.substring(0, element.indexOf("."));
          boolean _equals = Objects.equal(_substring, id);
          if (_equals) {
            int _indexOf = element.indexOf("@");
            int _plus = (_indexOf + 1);
            String _substring_1 = element.substring(_plus);
            _builder.append(_substring_1);
          }
        }
      }
    }
    return _builder.toString();
  }

  public String getDerived(final String entityName, final List<String> derivedList) {
    StringConcatenation _builder = new StringConcatenation();
    {
      for(final String element : derivedList) {
        {
          int _indexOf = element.indexOf(".");
          int _plus = (_indexOf + 1);
          String _substring = element.substring(_plus, element.indexOf("@"));
          boolean _equals = Objects.equal(_substring, entityName);
          if (_equals) {
            String _substring_1 = element.substring(0, element.indexOf("."));
            _builder.append(_substring_1);
          }
        }
      }
    }
    return _builder.toString();
  }

  public String getTask(final Usecase usecase) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
      for(final UsecaseBodyElement element : _usecaseBodyElement) {
        {
          if ((element instanceof Stereotype)) {
            String _str = ((Stereotype)element).getStr();
            _builder.append(_str);
          }
        }
      }
    }
    return _builder.toString();
  }

  public String getSearchName(final Usecase usecase) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
      for(final UsecaseBodyElement element : _usecaseBodyElement) {
        {
          if ((element instanceof Stereotype)) {
            {
              if ((Objects.equal(((Stereotype)element).getStr(), "searchBy") && (((Stereotype)element).getRef() != null))) {
                String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment();
                _builder.append(_lastSegment);
              }
            }
          }
        }
      }
    }
    return _builder.toString();
  }

  public List<String> getParameterList(final String entityName, final List<String> allClassParameterList) {
    List<String> parameterList = new ArrayList<String>();
    for (final String element : allClassParameterList) {
      int _indexOf = element.indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = element.substring(_plus);
      boolean _equals = Objects.equal(_substring, entityName);
      if (_equals) {
        parameterList.add(element.substring(0, element.indexOf(".")));
      }
    }
    return parameterList;
  }

  public List<String> getParameterwithTypeList(final String entityName, final List<String> allClassParameterList) {
    List<String> parameterList = new ArrayList<String>();
    for (final String element : allClassParameterList) {
      int _indexOf = element.indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = element.substring(_plus);
      boolean _equals = Objects.equal(_substring, entityName);
      if (_equals) {
        parameterList.add(element.substring(0, element.indexOf("&")));
      }
    }
    return parameterList;
  }

  public Boolean checkID(final List<String> idList, final String classNameCloud) {
    boolean returning = false;
    for (final String i : idList) {
      int _indexOf = i.indexOf(".");
      int _plus = (_indexOf + 1);
      String _substring = i.substring(_plus, i.indexOf("@"));
      boolean _equals = Objects.equal(_substring, classNameCloud);
      if (_equals) {
        returning = true;
      }
    }
    return Boolean.valueOf(returning);
  }

  public String getParameter(final List<String> parameterList, final String useCaseName) {
    String returning = "";
    boolean _isEmpty = parameterList.isEmpty();
    boolean _not = (!_isEmpty);
    if (_not) {
      for (int i = 0; (i < ((Object[])Conversions.unwrapArray(parameterList, Object.class)).length); i++) {
        {
          String _get = parameterList.get(i);
          int _indexOf = parameterList.get(i).indexOf("@");
          int _plus = (_indexOf + 1);
          String _substring = _get.substring(_plus);
          String _firstUpper = StringExtensions.toFirstUpper(useCaseName);
          boolean _equals = Objects.equal(_substring, _firstUpper);
          if (_equals) {
            String _returning = returning;
            String _substring_1 = parameterList.get(i).substring(0, parameterList.get(i).indexOf("."));
            String _plus_1 = (_substring_1 + "x: ");
            String _get_1 = parameterList.get(i);
            int _indexOf_1 = parameterList.get(i).indexOf(".");
            int _plus_2 = (_indexOf_1 + 1);
            String _substring_2 = _get_1.substring(_plus_2, parameterList.get(i).indexOf("@"));
            String _plus_3 = (_plus_1 + _substring_2);
            returning = (_returning + _plus_3);
          }
          if (((((i + 1) < ((Object[])Conversions.unwrapArray(parameterList, Object.class)).length) && Objects.equal(parameterList.get((i + 1)).substring((parameterList.get((i + 1)).indexOf("@") + 1)), StringExtensions.toFirstUpper(useCaseName))) && (!Objects.equal(returning, "")))) {
            String _returning_1 = returning;
            returning = (_returning_1 + ", ");
          }
        }
      }
    }
    return returning;
  }

  public String getParameterd(final List<String> parameterList, final String useCaseName) {
    String returning = "";
    boolean _isEmpty = parameterList.isEmpty();
    boolean _not = (!_isEmpty);
    if (_not) {
      for (int i = 0; (i < ((Object[])Conversions.unwrapArray(parameterList, Object.class)).length); i++) {
        {
          if ((Objects.equal(parameterList.get(i).substring((parameterList.get(i).indexOf("@") + 1)), StringExtensions.toFirstUpper(useCaseName)) && Objects.equal(parameterList.get(i).substring((parameterList.get(i).indexOf(".") + 1), parameterList.get(i).indexOf("@")), "Bitmap"))) {
            String _returning = returning;
            String _substring = parameterList.get(i).substring(0, parameterList.get(i).indexOf("."));
            String _plus = ("d" + _substring);
            String _plus_1 = (_plus + "!!");
            returning = (_returning + _plus_1);
          } else {
            String _get = parameterList.get(i);
            int _indexOf = parameterList.get(i).indexOf("@");
            int _plus_2 = (_indexOf + 1);
            String _substring_1 = _get.substring(_plus_2);
            String _firstUpper = StringExtensions.toFirstUpper(useCaseName);
            boolean _equals = Objects.equal(_substring_1, _firstUpper);
            if (_equals) {
              String _returning_1 = returning;
              String _substring_2 = parameterList.get(i).substring(0, parameterList.get(i).indexOf("."));
              String _plus_3 = ("d" + _substring_2);
              returning = (_returning_1 + _plus_3);
            }
          }
          if (((((i + 1) < ((Object[])Conversions.unwrapArray(parameterList, Object.class)).length) && Objects.equal(parameterList.get((i + 1)).substring((parameterList.get((i + 1)).indexOf("@") + 1)), StringExtensions.toFirstUpper(useCaseName))) && (!Objects.equal(returning, "")))) {
            String _returning_2 = returning;
            returning = (_returning_2 + ", ");
          }
        }
      }
    }
    return returning;
  }

  public String getParameters(final List<ParameterDeclaration> parameterList, final List<UsecaseBodyElement> bodyList) {
    String returning = "";
    int x = 0;
    for (final UsecaseBodyElement body : bodyList) {
      {
        if ((body instanceof Parameter)) {
          String _returning = returning;
          String _name = ((Parameter)body).getName();
          String _plus = (_name + ": ");
          Object _xifexpression = null;
          if ((((((Parameter)body).getType().getRef() instanceof Enumeration) || Objects.equal(this._mobileExpressionsInterpreterKotlin.get(((Parameter)body).getType()).toString(), "Date")) || Objects.equal(this._mobileExpressionsInterpreterKotlin.get(((Parameter)body).getType()).toString(), "Bitmap"))) {
            _xifexpression = "String";
          } else {
            _xifexpression = this._mobileExpressionsInterpreterKotlin.get(((Parameter)body).getType());
          }
          String _plus_1 = (_plus + _xifexpression);
          returning = (_returning + _plus_1);
          if ((((x + 1) < ((Object[])Conversions.unwrapArray(bodyList, Object.class)).length) && (bodyList.get((x + 1)) instanceof Parameter))) {
            String _returning_1 = returning;
            returning = (_returning_1 + ", ");
          }
        }
        int _x = x;
        x = (_x + 1);
      }
    }
    if (((!parameterList.isEmpty()) && (!Objects.equal(returning, "")))) {
      returning = ", ";
    }
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(parameterList, Object.class)).length); i++) {
      {
        String _returning = returning;
        String _name = parameterList.get(i).getName();
        String _plus = (_name + ": ");
        Object _xifexpression = null;
        if ((((parameterList.get(i).getType().getRef() instanceof Enumeration) || Objects.equal(this._mobileExpressionsInterpreterKotlin.get(parameterList.get(i).getType()).toString(), "Date")) || Objects.equal(this._mobileExpressionsInterpreterKotlin.get(parameterList.get(i).getType()).toString(), "Bitmap"))) {
          _xifexpression = "String";
        } else {
          _xifexpression = this._mobileExpressionsInterpreterKotlin.get(parameterList.get(i).getType());
        }
        String _plus_1 = (_plus + _xifexpression);
        returning = (_returning + _plus_1);
        int _length = ((Object[])Conversions.unwrapArray(parameterList, Object.class)).length;
        boolean _lessThan = ((i + 1) < _length);
        if (_lessThan) {
          String _returning_1 = returning;
          returning = (_returning_1 + ", ");
        }
      }
    }
    return returning;
  }

  public String changereturnStatement(final Boolean statement) {
    if ((!(statement).booleanValue())) {
      this.returnStatement = true;
    } else {
      this.returnStatement = false;
    }
    return "";
  }

  public String getScreenELement(final Parameter element, final String usecaseName, final List<String> enumerationList) {
    String returning = "";
    boolean done = false;
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length); i++) {
      if ((((!done) && Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(element.getType().getRef()).getLastSegment(), enumerationList.get(i).substring(0, enumerationList.get(i).indexOf(".")))) && Objects.equal(enumerationList.get(i).substring((enumerationList.get(i).indexOf("@") + 1)), "2"))) {
        String _firstUpper = StringExtensions.toFirstUpper(element.getName());
        String _plus = (((("\t\t    <TableRow>" + "\n") + 
          "\t\t\t\t<TextView    android:id=\"@+id/") + usecaseName) + _firstUpper);
        String _plus_1 = (_plus + "Label\"");
        String _plus_2 = (_plus_1 + "\n");
        String _plus_3 = (_plus_2 + 
          "\t\t\t\t             android:textStyle=\"bold\"");
        String _plus_4 = (_plus_3 + "\n");
        String _plus_5 = (_plus_4 + 
          "\t\t\t\t             android:background=\"#EEFFBB\"");
        String _plus_6 = (_plus_5 + "\n");
        String _plus_7 = (_plus_6 + 
          "\t\t\t\t             android:text=\"");
        String _firstUpper_1 = StringExtensions.toFirstUpper(element.getName());
        String _plus_8 = (_plus_7 + _firstUpper_1);
        String _plus_9 = (_plus_8 + ":\" />");
        String _plus_10 = (_plus_9 + "\n");
        String _plus_11 = (_plus_10 + 
          "\t\t\t\t<RadioGroup");
        String _plus_12 = (_plus_11 + "\n");
        String _plus_13 = (_plus_12 + 
          "\t\t\t\t             android:id=\"@+id/");
        String _plus_14 = (_plus_13 + usecaseName);
        String _firstUpper_2 = StringExtensions.toFirstUpper(element.getName());
        String _plus_15 = (_plus_14 + _firstUpper_2);
        String _plus_16 = (_plus_15 + "Group\"");
        String _plus_17 = (_plus_16 + "\n");
        String _plus_18 = (_plus_17 + 
          "\t\t\t\t             android:orientation=\"horizontal\"");
        String _plus_19 = (_plus_18 + "\n");
        String _plus_20 = (_plus_19 + 
          "\t\t\t\t             android:layout_span=\"4\"");
        String _plus_21 = (_plus_20 + "\n");
        String _plus_22 = (_plus_21 + 
          "\t\t\t\t             android:layout_width=\"fill_parent\"");
        String _plus_23 = (_plus_22 + "\n");
        String _plus_24 = (_plus_23 + 
          "\t\t\t\t             android:layout_height=\"wrap_content\" >");
        String _plus_25 = (_plus_24 + "\n");
        String _plus_26 = (_plus_25 + 
          "\t\t\t\t");
        String _plus_27 = (_plus_26 + "\n");
        String _plus_28 = (_plus_27 + 
          "\t\t\t\t<RadioButton android:id=\"@+id/");
        String _plus_29 = (_plus_28 + usecaseName);
        String _firstUpper_3 = StringExtensions.toFirstUpper(element.getName());
        String _plus_30 = (_plus_29 + _firstUpper_3);
        String _get = enumerationList.get(i);
        int _indexOf = enumerationList.get(i).indexOf(".");
        int _plus_31 = (_indexOf + 1);
        String _firstUpper_4 = StringExtensions.toFirstUpper(_get.substring(_plus_31, enumerationList.get(i).indexOf("@")));
        String _plus_32 = (_plus_30 + _firstUpper_4);
        String _plus_33 = (_plus_32 + "\"");
        String _plus_34 = (_plus_33 + "\n");
        String _plus_35 = (_plus_34 + 
          "\t\t\t\t             android:layout_width=\"wrap_content\"");
        String _plus_36 = (_plus_35 + "\n");
        String _plus_37 = (_plus_36 + 
          "\t\t\t\t             android:layout_height=\"wrap_content\"");
        String _plus_38 = (_plus_37 + "\n");
        String _plus_39 = (_plus_38 + 
          "\t\t\t\t             android:text=\"");
        String _get_1 = enumerationList.get(i);
        int _indexOf_1 = enumerationList.get(i).indexOf(".");
        int _plus_40 = (_indexOf_1 + 1);
        String _firstUpper_5 = StringExtensions.toFirstUpper(_get_1.substring(_plus_40, enumerationList.get(i).indexOf("@")));
        String _plus_41 = (_plus_39 + _firstUpper_5);
        String _plus_42 = (_plus_41 + "\" />");
        String _plus_43 = (_plus_42 + "\n");
        String _plus_44 = (_plus_43 + 
          "\t\t\t\t");
        String _plus_45 = (_plus_44 + "\n");
        String _plus_46 = (_plus_45 + 
          "\t\t\t\t<RadioButton android:id=\"@+id/");
        String _plus_47 = (_plus_46 + usecaseName);
        String _firstUpper_6 = StringExtensions.toFirstUpper(element.getName());
        String _plus_48 = (_plus_47 + _firstUpper_6);
        String _get_2 = enumerationList.get((i + 1));
        int _indexOf_2 = enumerationList.get((i + 1)).indexOf(".");
        int _plus_49 = (_indexOf_2 + 1);
        String _firstUpper_7 = StringExtensions.toFirstUpper(_get_2.substring(_plus_49, enumerationList.get((i + 1)).indexOf("@")));
        String _plus_50 = (_plus_48 + _firstUpper_7);
        String _plus_51 = (_plus_50 + "\"");
        String _plus_52 = (_plus_51 + "\n");
        String _plus_53 = (_plus_52 + 
          "\t\t\t\t             android:layout_width=\"wrap_content\"");
        String _plus_54 = (_plus_53 + "\n");
        String _plus_55 = (_plus_54 + 
          "\t\t\t\t             android:layout_height=\"wrap_content\"");
        String _plus_56 = (_plus_55 + "\n");
        String _plus_57 = (_plus_56 + 
          "\t\t\t\t             android:text=\"");
        String _get_3 = enumerationList.get((i + 1));
        int _indexOf_3 = enumerationList.get((i + 1)).indexOf(".");
        int _plus_58 = (_indexOf_3 + 1);
        String _firstUpper_8 = StringExtensions.toFirstUpper(_get_3.substring(_plus_58, enumerationList.get((i + 1)).indexOf("@")));
        String _plus_59 = (_plus_57 + _firstUpper_8);
        String _plus_60 = (_plus_59 + "\" />");
        String _plus_61 = (_plus_60 + "\n");
        String _plus_62 = (_plus_61 + 
          "\t\t\t\t");
        String _plus_63 = (_plus_62 + "\n");
        String _plus_64 = (_plus_63 + 
          "\t\t\t\t</RadioGroup>");
        String _plus_65 = (_plus_64 + "\n");
        String _plus_66 = (_plus_65 + 
          "\t\t    </TableRow>");
        String _plus_67 = (_plus_66 + "\n\n");
        returning = _plus_67;
        done = true;
      } else {
        if ((Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(element.getType().getRef()).getLastSegment(), enumerationList.get(i).substring(0, enumerationList.get(i).indexOf("."))) && (!Objects.equal(enumerationList.get(i).substring((enumerationList.get(i).indexOf("@") + 1)), "2")))) {
          String _firstUpper_9 = StringExtensions.toFirstUpper(element.getName());
          String _plus_68 = (((((("\t\t    <TableRow>" + "\n") + 
            "\t\t\t\t <TextView") + "\n") + 
            "\t\t\t\t             android:id=\"@+id/") + usecaseName) + _firstUpper_9);
          String _plus_69 = (_plus_68 + "Label\"");
          String _plus_70 = (_plus_69 + "\n");
          String _plus_71 = (_plus_70 + 
            "\t\t\t\t             android:textStyle=\"bold\"");
          String _plus_72 = (_plus_71 + "\n");
          String _plus_73 = (_plus_72 + 
            "\t\t\t\t             android:background=\"#EEFFBB\"");
          String _plus_74 = (_plus_73 + "\n");
          String _plus_75 = (_plus_74 + 
            "\t\t\t\t             android:text=\"");
          String _firstUpper_10 = StringExtensions.toFirstUpper(element.getName());
          String _plus_76 = (_plus_75 + _firstUpper_10);
          String _plus_77 = (_plus_76 + ":\" />");
          String _plus_78 = (_plus_77 + "\n");
          String _plus_79 = (_plus_78 + 
            "\t\t\t\t <Spinner");
          String _plus_80 = (_plus_79 + "\n");
          String _plus_81 = (_plus_80 + 
            "\t\t\t\t             android:id=\"@+id/");
          String _plus_82 = (_plus_81 + usecaseName);
          String _firstUpper_11 = StringExtensions.toFirstUpper(element.getName());
          String _plus_83 = (_plus_82 + _firstUpper_11);
          String _plus_84 = (_plus_83 + "Spinner\"");
          String _plus_85 = (_plus_84 + "\n");
          String _plus_86 = (_plus_85 + 
            "\t\t\t\t             android:layout_width=\"fill_parent\"");
          String _plus_87 = (_plus_86 + "\n");
          String _plus_88 = (_plus_87 + 
            "\t\t\t\t             android:layout_height=\"wrap_content\"");
          String _plus_89 = (_plus_88 + "\n");
          String _plus_90 = (_plus_89 + 
            "\t\t\t\t             android:layout_span=\"4\" />");
          String _plus_91 = (_plus_90 + "\n");
          String _plus_92 = (_plus_91 + 
            "\t\t\t</TableRow>");
          String _plus_93 = (_plus_92 + "\n\n");
          returning = _plus_93;
        }
      }
    }
    return returning;
  }

  public String getScreenELement(final ParameterDeclaration element, final String usecaseName, final List<String> enumerationList) {
    String returning = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(enumerationList, Object.class)).length); i++) {
      if ((Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(element.getType().getRef()).getLastSegment(), enumerationList.get(i).substring(0, enumerationList.get(i).indexOf("."))) && Objects.equal(enumerationList.get(i).substring((enumerationList.get(i).indexOf("@") + 1)), "2"))) {
        String _firstUpper = StringExtensions.toFirstUpper(element.getName());
        String _plus = (((("\t\t    <TableRow>" + "\n") + 
          "\t\t\t\t<TextView    android:id=\"@+id/") + usecaseName) + _firstUpper);
        String _plus_1 = (_plus + "Label\"");
        String _plus_2 = (_plus_1 + "\n");
        String _plus_3 = (_plus_2 + 
          "\t\t\t\t             android:textStyle=\"bold\"");
        String _plus_4 = (_plus_3 + "\n");
        String _plus_5 = (_plus_4 + 
          "\t\t\t\t             android:background=\"#EEFFBB\"");
        String _plus_6 = (_plus_5 + "\n");
        String _plus_7 = (_plus_6 + 
          "\t\t\t\t             android:text=\"");
        String _firstUpper_1 = StringExtensions.toFirstUpper(element.getName());
        String _plus_8 = (_plus_7 + _firstUpper_1);
        String _plus_9 = (_plus_8 + ":\" />");
        String _plus_10 = (_plus_9 + "\n");
        String _plus_11 = (_plus_10 + 
          "\t\t\t\t<RadioGroup");
        String _plus_12 = (_plus_11 + "\n");
        String _plus_13 = (_plus_12 + 
          "\t\t\t\t             android:id=\"@+id/");
        String _plus_14 = (_plus_13 + usecaseName);
        String _firstUpper_2 = StringExtensions.toFirstUpper(element.getName());
        String _plus_15 = (_plus_14 + _firstUpper_2);
        String _plus_16 = (_plus_15 + "Group\"");
        String _plus_17 = (_plus_16 + "\n");
        String _plus_18 = (_plus_17 + 
          "\t\t\t\t             android:orientation=\"horizontal\"");
        String _plus_19 = (_plus_18 + "\n");
        String _plus_20 = (_plus_19 + 
          "\t\t\t\t             android:layout_span=\"4\"");
        String _plus_21 = (_plus_20 + "\n");
        String _plus_22 = (_plus_21 + 
          "\t\t\t\t             android:layout_width=\"fill_parent\"");
        String _plus_23 = (_plus_22 + "\n");
        String _plus_24 = (_plus_23 + 
          "\t\t\t\t             android:layout_height=\"wrap_content\" >");
        String _plus_25 = (_plus_24 + "\n");
        String _plus_26 = (_plus_25 + 
          "\t\t\t\t");
        String _plus_27 = (_plus_26 + "\n");
        String _plus_28 = (_plus_27 + 
          "\t\t\t\t<RadioButton android:id=\"@+id/");
        String _plus_29 = (_plus_28 + usecaseName);
        String _firstUpper_3 = StringExtensions.toFirstUpper(element.getName());
        String _plus_30 = (_plus_29 + _firstUpper_3);
        String _get = enumerationList.get(i);
        int _indexOf = enumerationList.get(i).indexOf(".");
        int _plus_31 = (_indexOf + 1);
        String _firstUpper_4 = StringExtensions.toFirstUpper(_get.substring(_plus_31, enumerationList.get(i).indexOf("@")));
        String _plus_32 = (_plus_30 + _firstUpper_4);
        String _plus_33 = (_plus_32 + "\"");
        String _plus_34 = (_plus_33 + "\n");
        String _plus_35 = (_plus_34 + 
          "\t\t\t\t             android:layout_width=\"wrap_content\"");
        String _plus_36 = (_plus_35 + "\n");
        String _plus_37 = (_plus_36 + 
          "\t\t\t\t             android:layout_height=\"wrap_content\"");
        String _plus_38 = (_plus_37 + "\n");
        String _plus_39 = (_plus_38 + 
          "\t\t\t\t             android:text=\"");
        String _get_1 = enumerationList.get(i);
        int _indexOf_1 = enumerationList.get(i).indexOf(".");
        int _plus_40 = (_indexOf_1 + 1);
        String _firstUpper_5 = StringExtensions.toFirstUpper(_get_1.substring(_plus_40, enumerationList.get(i).indexOf("@")));
        String _plus_41 = (_plus_39 + _firstUpper_5);
        String _plus_42 = (_plus_41 + "\" />");
        String _plus_43 = (_plus_42 + "\n");
        String _plus_44 = (_plus_43 + 
          "\t\t\t\t");
        String _plus_45 = (_plus_44 + "\n");
        String _plus_46 = (_plus_45 + 
          "\t\t\t\t<RadioButton android:id=\"@+id/");
        String _plus_47 = (_plus_46 + usecaseName);
        String _firstUpper_6 = StringExtensions.toFirstUpper(element.getName());
        String _plus_48 = (_plus_47 + _firstUpper_6);
        String _get_2 = enumerationList.get((i + 1));
        int _indexOf_2 = enumerationList.get((i + 1)).indexOf(".");
        int _plus_49 = (_indexOf_2 + 1);
        String _firstUpper_7 = StringExtensions.toFirstUpper(_get_2.substring(_plus_49, enumerationList.get((i + 1)).indexOf("@")));
        String _plus_50 = (_plus_48 + _firstUpper_7);
        String _plus_51 = (_plus_50 + "\"");
        String _plus_52 = (_plus_51 + "\n");
        String _plus_53 = (_plus_52 + 
          "\t\t\t\t             android:layout_width=\"wrap_content\"");
        String _plus_54 = (_plus_53 + "\n");
        String _plus_55 = (_plus_54 + 
          "\t\t\t\t             android:layout_height=\"wrap_content\"");
        String _plus_56 = (_plus_55 + "\n");
        String _plus_57 = (_plus_56 + 
          "\t\t\t\t             android:text=\"");
        String _get_3 = enumerationList.get((i + 1));
        int _indexOf_3 = enumerationList.get((i + 1)).indexOf(".");
        int _plus_58 = (_indexOf_3 + 1);
        String _firstUpper_8 = StringExtensions.toFirstUpper(_get_3.substring(_plus_58, enumerationList.get((i + 1)).indexOf("@")));
        String _plus_59 = (_plus_57 + _firstUpper_8);
        String _plus_60 = (_plus_59 + "\" />");
        String _plus_61 = (_plus_60 + "\n");
        String _plus_62 = (_plus_61 + 
          "\t\t\t\t");
        String _plus_63 = (_plus_62 + "\n");
        String _plus_64 = (_plus_63 + 
          "\t\t\t\t</RadioGroup>");
        String _plus_65 = (_plus_64 + "\n");
        String _plus_66 = (_plus_65 + 
          "\t\t    </TableRow>");
        String _plus_67 = (_plus_66 + "\n\n");
        returning = _plus_67;
      } else {
        if ((Objects.equal(this._iQualifiedNameProvider.getFullyQualifiedName(element.getType().getRef()).getLastSegment(), enumerationList.get(i).substring(0, enumerationList.get(i).indexOf("."))) && (!Objects.equal(enumerationList.get(i).substring((enumerationList.get(i).indexOf("@") + 1)), "2")))) {
          String _firstUpper_9 = StringExtensions.toFirstUpper(element.getName());
          String _plus_68 = (((((("\t\t    <TableRow>" + "\n") + 
            "\t\t\t\t <TextView") + "\n") + 
            "\t\t\t\t             android:id=\"@+id/") + usecaseName) + _firstUpper_9);
          String _plus_69 = (_plus_68 + "Label\"");
          String _plus_70 = (_plus_69 + "\n");
          String _plus_71 = (_plus_70 + 
            "\t\t\t\t             android:textStyle=\"bold\"");
          String _plus_72 = (_plus_71 + "\n");
          String _plus_73 = (_plus_72 + 
            "\t\t\t\t             android:background=\"#EEFFBB\"");
          String _plus_74 = (_plus_73 + "\n");
          String _plus_75 = (_plus_74 + 
            "\t\t\t\t             android:text=\"");
          String _firstUpper_10 = StringExtensions.toFirstUpper(element.getName());
          String _plus_76 = (_plus_75 + _firstUpper_10);
          String _plus_77 = (_plus_76 + ":\" />");
          String _plus_78 = (_plus_77 + "\n");
          String _plus_79 = (_plus_78 + 
            "\t\t\t\t <Spinner");
          String _plus_80 = (_plus_79 + "\n");
          String _plus_81 = (_plus_80 + 
            "\t\t\t\t             android:id=\"@+id/");
          String _plus_82 = (_plus_81 + usecaseName);
          String _firstUpper_11 = StringExtensions.toFirstUpper(element.getName());
          String _plus_83 = (_plus_82 + _firstUpper_11);
          String _plus_84 = (_plus_83 + "Spinner\"");
          String _plus_85 = (_plus_84 + "\n");
          String _plus_86 = (_plus_85 + 
            "\t\t\t\t             android:layout_width=\"fill_parent\"");
          String _plus_87 = (_plus_86 + "\n");
          String _plus_88 = (_plus_87 + 
            "\t\t\t\t             android:layout_height=\"wrap_content\"");
          String _plus_89 = (_plus_88 + "\n");
          String _plus_90 = (_plus_89 + 
            "\t\t\t\t             android:layout_span=\"4\" />");
          String _plus_91 = (_plus_90 + "\n");
          String _plus_92 = (_plus_91 + 
            "\t\t\t</TableRow>");
          String _plus_93 = (_plus_92 + "\n\n");
          returning = _plus_93;
        }
      }
    }
    return returning;
  }

  public String getScreenELement(final ParameterDeclaration element, final String usecaseName) {
    String returning = "";
    String _firstUpper = StringExtensions.toFirstUpper(element.getName());
    String _plus = (((((("\t\t    <TableRow>" + "\n") + 
      "\t\t\t\t <TextView") + "\n") + 
      "\t\t\t\t             android:id=\"@+id/") + usecaseName) + _firstUpper);
    String _plus_1 = (_plus + "Label\"");
    String _plus_2 = (_plus_1 + "\n");
    String _plus_3 = (_plus_2 + 
      "\t\t\t\t             android:textStyle=\"bold\"");
    String _plus_4 = (_plus_3 + "\n");
    String _plus_5 = (_plus_4 + 
      "\t\t\t\t             android:background=\"#EEFFBB\"");
    String _plus_6 = (_plus_5 + "\n");
    String _plus_7 = (_plus_6 + 
      "\t\t\t\t             android:text=\"");
    String _firstUpper_1 = StringExtensions.toFirstUpper(element.getName());
    String _plus_8 = (_plus_7 + _firstUpper_1);
    String _plus_9 = (_plus_8 + ":\" />");
    String _plus_10 = (_plus_9 + "\n");
    String _plus_11 = (_plus_10 + 
      "\t\t\t\t <Spinner");
    String _plus_12 = (_plus_11 + "\n");
    String _plus_13 = (_plus_12 + 
      "\t\t\t\t             android:id=\"@+id/");
    String _plus_14 = (_plus_13 + usecaseName);
    String _firstUpper_2 = StringExtensions.toFirstUpper(element.getName());
    String _plus_15 = (_plus_14 + _firstUpper_2);
    String _plus_16 = (_plus_15 + "Spinner\"");
    String _plus_17 = (_plus_16 + "\n");
    String _plus_18 = (_plus_17 + 
      "\t\t\t\t             android:layout_width=\"fill_parent\"");
    String _plus_19 = (_plus_18 + "\n");
    String _plus_20 = (_plus_19 + 
      "\t\t\t\t             android:layout_height=\"wrap_content\"");
    String _plus_21 = (_plus_20 + "\n");
    String _plus_22 = (_plus_21 + 
      "\t\t\t\t             android:layout_span=\"4\" />");
    String _plus_23 = (_plus_22 + "\n");
    String _plus_24 = (_plus_23 + 
      "\t\t\t</TableRow>");
    String _plus_25 = (_plus_24 + "\n\n");
    returning = _plus_25;
    return returning;
  }

  public String getScreenELement(final Parameter element, final String usecaseName) {
    String returning = "";
    String _firstUpper = StringExtensions.toFirstUpper(element.getName());
    String _plus = (((((("\t\t    <TableRow>" + "\n") + 
      "\t\t\t\t <TextView") + "\n") + 
      "\t\t\t\t             android:id=\"@+id/") + usecaseName) + _firstUpper);
    String _plus_1 = (_plus + "Label\"");
    String _plus_2 = (_plus_1 + "\n");
    String _plus_3 = (_plus_2 + 
      "\t\t\t\t             android:textStyle=\"bold\"");
    String _plus_4 = (_plus_3 + "\n");
    String _plus_5 = (_plus_4 + 
      "\t\t\t\t             android:background=\"#EEFFBB\"");
    String _plus_6 = (_plus_5 + "\n");
    String _plus_7 = (_plus_6 + 
      "\t\t\t\t             android:text=\"");
    String _firstUpper_1 = StringExtensions.toFirstUpper(element.getName());
    String _plus_8 = (_plus_7 + _firstUpper_1);
    String _plus_9 = (_plus_8 + ":\" />");
    String _plus_10 = (_plus_9 + "\n");
    String _plus_11 = (_plus_10 + 
      "\t\t\t\t <Spinner");
    String _plus_12 = (_plus_11 + "\n");
    String _plus_13 = (_plus_12 + 
      "\t\t\t\t             android:id=\"@+id/");
    String _plus_14 = (_plus_13 + usecaseName);
    String _firstUpper_2 = StringExtensions.toFirstUpper(element.getName());
    String _plus_15 = (_plus_14 + _firstUpper_2);
    String _plus_16 = (_plus_15 + "Spinner\"");
    String _plus_17 = (_plus_16 + "\n");
    String _plus_18 = (_plus_17 + 
      "\t\t\t\t             android:layout_width=\"fill_parent\"");
    String _plus_19 = (_plus_18 + "\n");
    String _plus_20 = (_plus_19 + 
      "\t\t\t\t             android:layout_height=\"wrap_content\"");
    String _plus_21 = (_plus_20 + "\n");
    String _plus_22 = (_plus_21 + 
      "\t\t\t\t             android:layout_span=\"4\" />");
    String _plus_23 = (_plus_22 + "\n");
    String _plus_24 = (_plus_23 + 
      "\t\t\t</TableRow>");
    String _plus_25 = (_plus_24 + "\n\n");
    returning = _plus_25;
    return returning;
  }

  public String getParamater(final Usecase usecase) {
    boolean written = false;
    String result = "";
    int x = 1;
    EList<UsecaseBodyElement> _usecaseBodyElement = usecase.getUsecaseBodyElement();
    for (final UsecaseBodyElement i : _usecaseBodyElement) {
      {
        if ((i instanceof Parameter)) {
          if (((((Object[])Conversions.unwrapArray(usecase.getParams(), Object.class)).length > 0) && (!written))) {
            String _result = result;
            result = (_result + ", ");
            this.changeWritten(Boolean.valueOf(written));
          }
          Classifier _ref = ((Parameter)i).getType().getRef();
          if ((_ref instanceof org.xtext.example.mobile.Class)) {
            String _result_1 = result;
            String _string = this._mobileExpressionsInterpreterKotlin.get(((Parameter)i).getType().getRef()).toString();
            String _plus = ("instance" + _string);
            result = (_result_1 + _plus);
            String _result_2 = result;
            result = (_result_2 + "!!");
          } else {
            String _string_1 = this._mobileExpressionsInterpreterKotlin.get(((Parameter)i).getType()).toString();
            boolean _equals = Objects.equal(_string_1, "Bitmap");
            if (_equals) {
              String _result_3 = result;
              String _name = ((Parameter)i).getName();
              String _plus_1 = ("d" + _name);
              String _plus_2 = (_plus_1 + "!!");
              result = (_result_3 + _plus_2);
            } else {
              String _result_4 = result;
              String _name_1 = ((Parameter)i).getName();
              String _plus_3 = ("d" + _name_1);
              result = (_result_4 + _plus_3);
            }
          }
          int _length = ((Object[])Conversions.unwrapArray(usecase.getUsecaseBodyElement(), Object.class)).length;
          boolean _lessThan = (x < _length);
          if (_lessThan) {
            UsecaseBodyElement _get = usecase.getUsecaseBodyElement().get(x);
            if ((_get instanceof Parameter)) {
              String _result_5 = result;
              result = (_result_5 + ", ");
            }
          }
        }
        int _x = x;
        x = (_x + 1);
      }
    }
    return result;
  }

  public Boolean changeWritten(final Boolean written) {
    if ((!(written).booleanValue())) {
      return Boolean.valueOf(true);
    } else {
      return Boolean.valueOf(false);
    }
  }

  public Object generateStatement(final Statement loop) {
    if (loop instanceof BoundedLoopStatement) {
      return _generateStatement((BoundedLoopStatement)loop);
    } else if (loop instanceof UnBoundedLoopStatement) {
      return _generateStatement((UnBoundedLoopStatement)loop);
    } else if (loop instanceof ConditionalStatement) {
      return _generateStatement((ConditionalStatement)loop);
    } else if (loop instanceof CreationStatement) {
      return _generateStatement((CreationStatement)loop);
    } else if (loop instanceof ExecuteExpression) {
      return _generateStatement((ExecuteExpression)loop);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(loop).toString());
    }
  }

  public Object generateExecuteExpression(final ExecuteExpression execute) {
    if (execute instanceof BractedStatement) {
      return _generateExecuteExpression((BractedStatement)execute);
    } else if (execute instanceof Break) {
      return _generateExecuteExpression((Break)execute);
    } else if (execute instanceof Continue) {
      return _generateExecuteExpression((Continue)execute);
    } else if (execute instanceof ExecutionStatement) {
      return _generateExecuteExpression((ExecutionStatement)execute);
    } else if (execute instanceof FullStatement) {
      return _generateExecuteExpression((FullStatement)execute);
    } else if (execute instanceof FunctionExpression) {
      return _generateExecuteExpression((FunctionExpression)execute);
    } else if (execute instanceof ReturnStatement) {
      return _generateExecuteExpression((ReturnStatement)execute);
    } else if (execute instanceof SkipStatement) {
      return _generateExecuteExpression((SkipStatement)execute);
    } else if (execute instanceof EvaluationStatement) {
      return _generateExecuteExpression((EvaluationStatement)execute);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(execute).toString());
    }
  }

  public Object generateExpression(final Expression be) {
    if (be instanceof BasicExpression) {
      return _generateExpression((BasicExpression)be);
    } else if (be instanceof ConditionalExpression) {
      return _generateExpression((ConditionalExpression)be);
    } else if (be instanceof LambdaExpression) {
      return _generateExpression((LambdaExpression)be);
    } else if (be instanceof LetExpression) {
      return _generateExpression((LetExpression)be);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(be).toString());
    }
  }

  public Object generateUsecaseElements(final EObject parameter) {
    if (parameter instanceof Parameter) {
      return _generateUsecaseElements((Parameter)parameter);
    } else if (parameter instanceof ExtendedBy) {
      return _generateUsecaseElements((ExtendedBy)parameter);
    } else if (parameter instanceof Extends) {
      return _generateUsecaseElements((Extends)parameter);
    } else if (parameter instanceof MachineLearning) {
      return _generateUsecaseElements((MachineLearning)parameter);
    } else if (parameter instanceof Precondition) {
      return _generateUsecaseElements((Precondition)parameter);
    } else if (parameter instanceof Stereotype) {
      return _generateUsecaseElements((Stereotype)parameter);
    } else if (parameter instanceof UsecaseExpression) {
      return _generateUsecaseElements((UsecaseExpression)parameter);
    } else if (parameter instanceof Activity) {
      return _generateUsecaseElements((Activity)parameter);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(parameter).toString());
    }
  }

  public Object generateClassElements(final ClassBodyElement stereotype) {
    if (stereotype instanceof Stereotype) {
      return _generateClassElements((Stereotype)stereotype);
    } else if (stereotype instanceof Attribute) {
      return _generateClassElements((Attribute)stereotype);
    } else if (stereotype instanceof Invariant) {
      return _generateClassElements((Invariant)stereotype);
    } else if (stereotype instanceof OperationDeclaration) {
      return _generateClassElements((OperationDeclaration)stereotype);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(stereotype).toString());
    }
  }
}
