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
import org.eclipse.xtext.xbase.lib.Conversions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IntegerRange;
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
public class SwiftClassifierElements {
  @Inject
  @Extension
  private MobileExpressionsInterpreterSwift _mobileExpressionsInterpreterSwift;

  @Inject
  @Extension
  private IQualifiedNameProvider _iQualifiedNameProvider;

  private boolean returnStatement = false;

  public String getValueofDataType(final String type) {
    String returning = "";
    boolean _equals = Objects.equal(type, "String");
    if (_equals) {
      returning = "\"\"";
    } else {
      boolean _equals_1 = Objects.equal(type, "Bool");
      if (_equals_1) {
        returning = "false";
      } else {
        boolean _equals_2 = Objects.equal(type, "Int");
        if (_equals_2) {
          returning = "0";
        } else {
          if ((Objects.equal(type, "Double") || Objects.equal(type, "Float"))) {
            returning = "0.0";
          } else {
            returning = "nil";
          }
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
    Object _get = this._mobileExpressionsInterpreterSwift.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public Object generateParameterDeclaration(final Par parameter) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(parameter.getType());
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
    _builder.append("for (_,");
    String _name = loop.getPar().getName();
    _builder.append(_name);
    _builder.append(") in ");
    {
      Classifier _ref = loop.getPar().getType().getRef();
      if ((_ref instanceof Classifier)) {
        _builder.append("x.get");
        String _firstUpper = StringExtensions.toFirstUpper(this._mobileExpressionsInterpreterSwift.get(loop.getCondition()).toString());
        _builder.append(_firstUpper);
        _builder.append("()");
      } else {
        Object _get = this._mobileExpressionsInterpreterSwift.get(loop.getCondition());
        _builder.append(_get);
      }
    }
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _generateStatements = this.generateStatements(loop.getStatement());
    _builder.append(_generateStatements, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    return _builder;
  }

  protected Object _generateStatement(final BoundedLoopStatement loop) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("while ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(loop.getCondition());
    _builder.append(_get);
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _generateStatements = this.generateStatements(loop.getStatement());
    _builder.append(_generateStatements, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    return _builder;
  }

  protected Object _generateStatement(final ConditionalStatement conditional) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("if ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(conditional.getCondition());
    _builder.append(_get);
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t  ");
    Object _generateStatements = this.generateStatements(conditional.getThen());
    _builder.append(_generateStatements, "\t  ");
    _builder.newLineIfNotEmpty();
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
        _builder.append("}");
        _builder.newLine();
      }
    }
    return _builder;
  }

  protected Object _generateStatement(final CreationStatement creation) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("var ");
    String _name = creation.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(creation.getType());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateStatement(final ExecuteExpression execute) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateExecuteExpression = this.generateExecuteExpression(execute);
    _builder.append(_generateExecuteExpression);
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
          Object _get = this._mobileExpressionsInterpreterSwift.get(execute.getSfRef());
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
    Object _get = this._mobileExpressionsInterpreterSwift.get(execute.getType());
    _builder.append(_get);
    _builder.append(" = ");
    Object _get_1 = this._mobileExpressionsInterpreterSwift.get(execute.getExpression1());
    _builder.append(_get_1);
    return _builder;
  }

  protected Object _generateExecuteExpression(final ExecutionStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(execute.getExpression2());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateExecuteExpression(final ReturnStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("return ");
    {
      Object _get = this._mobileExpressionsInterpreterSwift.get(execute.getExpression3());
      boolean _tripleNotEquals = (_get != null);
      if (_tripleNotEquals) {
        Object _get_1 = this._mobileExpressionsInterpreterSwift.get(execute.getExpression3());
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
    CharSequence _xifexpression = null;
    boolean _contains = execute.getName().contains("persist");
    if (_contains) {
      StringConcatenation _builder = new StringConcatenation();
      String _name = execute.getName();
      _builder.append(_name);
      _builder.append(" (x: x.get");
      {
        EList<Expression> _params = execute.getParams();
        boolean _hasElements = false;
        for(final Expression par : _params) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "");
          }
          String _firstUpper = StringExtensions.toFirstUpper(this._mobileExpressionsInterpreterSwift.get(par).toString());
          _builder.append(_firstUpper);
        }
      }
      _builder.append("())");
      _xifexpression = _builder;
    } else {
      StringConcatenation _builder_1 = new StringConcatenation();
      String _name_1 = execute.getName();
      _builder_1.append(_name_1);
      _builder_1.append(" (");
      {
        EList<Expression> _params_1 = execute.getParams();
        boolean _hasElements_1 = false;
        for(final Expression par_1 : _params_1) {
          if (!_hasElements_1) {
            _hasElements_1 = true;
          } else {
            _builder_1.appendImmediate(", ", "");
          }
          Object _get = this._mobileExpressionsInterpreterSwift.get(par_1);
          _builder_1.append(_get);
        }
      }
      _builder_1.append(")");
      _xifexpression = _builder_1;
    }
    return _xifexpression;
  }

  public Object getStructuralFeatureReference(final Usage ref) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(ref.getRef());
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
    Object _get = this._mobileExpressionsInterpreterSwift.get(be);
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateExpression(final ConditionalExpression ce) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("if ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(ce.getExpression());
    _builder.append(_get);
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _get_1 = this._mobileExpressionsInterpreterSwift.get(ce.getExpression1());
    _builder.append(_get_1, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("} else {");
    _builder.newLine();
    _builder.append("\t");
    Object _get_2 = this._mobileExpressionsInterpreterSwift.get(ce.getExpression2());
    _builder.append(_get_2, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    return _builder;
  }

  protected Object _generateExpression(final LambdaExpression la) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("lambda ");
    String _name = la.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(la.getType());
    _builder.append(_get);
    _builder.append(" in ");
    Object _get_1 = this._mobileExpressionsInterpreterSwift.get(la.getExpression());
    _builder.append(_get_1);
    return _builder;
  }

  protected Object _generateExpression(final LetExpression le) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("let ");
    String _name = le.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(le.getType());
    _builder.append(_get);
    _builder.append(" = ");
    Object _get_1 = this._mobileExpressionsInterpreterSwift.get(le.getExpression());
    _builder.append(_get_1);
    _builder.append(" in ");
    Object _get_2 = this._mobileExpressionsInterpreterSwift.get(le.getExpression1());
    _builder.append(_get_2);
    return _builder;
  }

  public Object generateUsecaseBodyElement(final UsecaseBodyElement body) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateUsecaseElements = this.generateUsecaseElements(body);
    _builder.append(_generateUsecaseElements);
    return _builder;
  }

  protected Object _generateUsecaseElements(final Parameter parameter) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("let ");
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(parameter.getType());
    _builder.append(_get);
    _builder.append(" = ");
    {
      Classifier _ref = parameter.getType().getRef();
      if ((_ref instanceof Classifier)) {
        _builder.append("x.get");
        String _firstUpper = StringExtensions.toFirstUpper(parameter.getName());
        _builder.append(_firstUpper);
        _builder.append("()");
      } else {
        String _name_1 = parameter.getName();
        _builder.append(_name_1);
      }
    }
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
        String _substring_1 = _get.substring(_plus, enumes.get(i).indexOf("@"));
        returning = (_returning + _substring_1);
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
      Object _get = this._mobileExpressionsInterpreterSwift.get(((Parameter)par).getType());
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
      Object _get = this._mobileExpressionsInterpreterSwift.get(((Parameter)par).getType());
      _builder.append(_get);
      _xifexpression = _builder;
    }
    return _xifexpression;
  }

  protected Object _generateUsecaseElements(final Precondition pre) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(pre.getExpression());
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
    Object _get = this._mobileExpressionsInterpreterSwift.get(usecaseExpression.getExpression());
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
    _builder.append("let ");
    String _name = attribute.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(attribute.getType());
    _builder.append(_get);
    _builder.append(" = ");
    {
      Classifier _ref = attribute.getType().getRef();
      if ((_ref instanceof Classifier)) {
        _builder.append("x.get");
        String _firstUpper = StringExtensions.toFirstUpper(attribute.getName());
        _builder.append(_firstUpper);
      } else {
        String _name_1 = attribute.getName();
        _builder.append(_name_1);
      }
    }
    _builder.append("()");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected Object _generateClassElements(final OperationDeclaration operation) {
    CharSequence _xblockexpression = null;
    {
      String operationName = operation.getName();
      this.returnStatement = false;
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("func ");
      _builder.append(operationName);
      _builder.append("(");
      {
        EList<ParameterDeclaration> _params = operation.getParams();
        boolean _hasElements = false;
        for(final ParameterDeclaration par : _params) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "");
          }
          Object _generateParameterDeclaration = this.generateParameterDeclaration(par);
          _builder.append(_generateParameterDeclaration);
        }
      }
      _builder.append(") ");
      {
        Type _type = operation.getType();
        boolean _tripleNotEquals = (_type != null);
        if (_tripleNotEquals) {
          _builder.append("-> ");
          Object _get = this._mobileExpressionsInterpreterSwift.get(operation.getType());
          _builder.append(_get);
        }
      }
      _builder.append(" {");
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
      _builder.newLine();
      {
        if (this.returnStatement) {
          String _changereturnStatement_1 = this.changereturnStatement(Boolean.valueOf(this.returnStatement));
          _builder.append(_changereturnStatement_1);
          _builder.newLineIfNotEmpty();
          _builder.append("\t");
          _builder.append("var result = ");
          {
            Type _type_1 = operation.getType();
            boolean _tripleNotEquals_1 = (_type_1 != null);
            if (_tripleNotEquals_1) {
              String _valueofDataType = this.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(operation.getType()).toString());
              _builder.append(_valueofDataType, "\t");
            } else {
              _builder.append("\"\"");
            }
          }
          _builder.newLineIfNotEmpty();
          _builder.newLine();
          _builder.append("\t");
          _builder.append("if x.is");
          String _firstUpper = StringExtensions.toFirstUpper(operation.getName());
          _builder.append(_firstUpper, "\t");
          _builder.append("Error()");
          _builder.newLineIfNotEmpty();
          _builder.append("\t   ");
          _builder.append("{  ");
          {
            Type _type_2 = operation.getType();
            boolean _tripleNotEquals_2 = (_type_2 != null);
            if (_tripleNotEquals_2) {
              _builder.append(" return result ");
            }
          }
          _builder.append("}");
          _builder.newLineIfNotEmpty();
          Object _generateActivity = this.generateActivity(operation.getActivity());
          _builder.append(_generateActivity);
          _builder.newLineIfNotEmpty();
        } else {
          _builder.append("var result = ");
          {
            Type _type_3 = operation.getType();
            boolean _tripleNotEquals_3 = (_type_3 != null);
            if (_tripleNotEquals_3) {
              String _valueofDataType_1 = this.getValueofDataType(this._mobileExpressionsInterpreterSwift.get(operation.getType()).toString());
              _builder.append(_valueofDataType_1);
            } else {
              _builder.append("\"\"");
            }
          }
          _builder.newLineIfNotEmpty();
          _builder.append("        ");
          _builder.newLine();
          _builder.append("if x.is");
          String _firstUpper_1 = StringExtensions.toFirstUpper(operation.getName());
          _builder.append(_firstUpper_1);
          _builder.append("Error()");
          _builder.newLineIfNotEmpty();
          _builder.append("   ");
          _builder.append("{ ");
          {
            Type _type_4 = operation.getType();
            boolean _tripleNotEquals_4 = (_type_4 != null);
            if (_tripleNotEquals_4) {
              _builder.append(" return result ");
            }
          }
          _builder.append("}");
          _builder.newLineIfNotEmpty();
          Object _generateActivity_1 = this.generateActivity(operation.getActivity());
          _builder.append(_generateActivity_1);
          _builder.newLineIfNotEmpty();
          {
            Type _type_5 = operation.getType();
            boolean _tripleNotEquals_5 = (_type_5 != null);
            if (_tripleNotEquals_5) {
              _builder.append("  return result ");
            }
          }
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("}");
      _builder.newLine();
      _builder.append("\t\t");
      _builder.newLine();
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  protected Object _generateClassElements(final Invariant invariant) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("if (");
    Object _get = this._mobileExpressionsInterpreterSwift.get(invariant);
    _builder.append(_get);
    _builder.append(") { } ");
    _builder.newLineIfNotEmpty();
    _builder.append("else {");
    _builder.newLine();
    _builder.append("\t  ");
    _builder.append("errorList.append(\"Invariant ");
    Object _get_1 = this._mobileExpressionsInterpreterSwift.get(invariant);
    _builder.append(_get_1, "\t  ");
    _builder.append(" failed\")");
    _builder.newLineIfNotEmpty();
    _builder.append("\t ");
    _builder.append("}");
    _builder.newLine();
    return _builder;
  }

  protected Object _generateClassElements(final Stereotype stereotype) {
    StringConcatenation _builder = new StringConcatenation();
    return _builder;
  }

  public String printEnumeration(final List<String> strings, final String str) {
    String returning = "";
    int _length = ((Object[])Conversions.unwrapArray(strings, Object.class)).length;
    int _minus = (_length - 1);
    IntegerRange _upTo = new IntegerRange(0, _minus);
    for (final Integer i : _upTo) {
      String _substring = strings.get((i).intValue()).substring(0, strings.get((i).intValue()).indexOf("."));
      boolean _equals = Objects.equal(_substring, str);
      if (_equals) {
        String _get = strings.get((i).intValue());
        int _indexOf = strings.get((i).intValue()).indexOf(".");
        int _plus = (_indexOf + 1);
        String _substring_1 = _get.substring(_plus);
        String _plus_1 = ((str + ".") + _substring_1);
        returning = _plus_1;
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
          returning = this._iQualifiedNameProvider.getFullyQualifiedName(((Stereotype)element).getRef()).getLastSegment();
        }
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

  public List<String> getParameterList(final String entityName, final List<String> allClassParameterList) {
    List<String> parameterList = new ArrayList<String>();
    for (final String element : allClassParameterList) {
      int _indexOf = element.indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = element.substring(_plus);
      boolean _equals = Objects.equal(_substring, entityName);
      if (_equals) {
        String _substring_1 = element.substring(0, element.indexOf("."));
        String _substring_2 = element.substring(element.indexOf("."), element.indexOf("&"));
        String _plus_1 = (_substring_1 + _substring_2);
        parameterList.add(_plus_1);
      }
    }
    return parameterList;
  }

  public Boolean checkID(final List<String> idList, final String classNameCloud) {
    boolean returning = false;
    for (final String i : idList) {
      int _indexOf = i.indexOf(".");
      int _plus = (_indexOf + 1);
      String _substring = i.substring(_plus);
      boolean _equals = Objects.equal(_substring, classNameCloud);
      if (_equals) {
        returning = true;
      }
    }
    return Boolean.valueOf(returning);
  }

  public int parameterNumberSwift = 0;

  public String printConstantDataBase(final List<String> list, final String name) {
    String returning = "";
    this.parameterNumberSwift = 0;
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(list, Object.class)).length); i++) {
      String _string = list.get(i).toString();
      int _indexOf = list.get(i).toString().indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _string.substring(_plus);
      boolean _equals = Objects.equal(_substring, name);
      if (_equals) {
        String _returning = returning;
        String _firstUpper = StringExtensions.toFirstUpper(list.get(i).toString().substring(0, list.get(i).toString().indexOf(".")));
        String _plus_1 = ((("  static let " + name) + "Col") + _firstUpper);
        String _plus_2 = (_plus_1 + " = ");
        String _plus_3 = (_plus_2 + Integer.valueOf(this.parameterNumberSwift));
        String _plus_4 = (_plus_3 + "\n");
        returning = (_returning + _plus_4);
        int _parameterNumberSwift = this.parameterNumberSwift;
        this.parameterNumberSwift = (_parameterNumberSwift + 1);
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

  public String printCreate(final List<String> allClassParameterList, final String className, final List<String> idList) {
    String x = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length); i++) {
      String _get = allClassParameterList.get(i);
      int _indexOf = allClassParameterList.get(i).indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _get.substring(_plus);
      boolean _equals = Objects.equal(_substring, className);
      if (_equals) {
        if (((Objects.equal(allClassParameterList.get(i).substring((allClassParameterList.get(i).indexOf(".") + 1), allClassParameterList.get(i).indexOf("&")), "Double") || Objects.equal(allClassParameterList.get(i).substring((allClassParameterList.get(i).indexOf(".") + 1), allClassParameterList.get(i).indexOf("&")), "Int")) || Objects.equal(allClassParameterList.get(i).substring((allClassParameterList.get(i).indexOf(".") + 1), allClassParameterList.get(i).indexOf("&")), "Float"))) {
          String _x = x;
          String _firstLower = StringExtensions.toFirstLower(className);
          String _plus_1 = (("     + " + "String(") + _firstLower);
          String _plus_2 = (_plus_1 + "vo.get");
          String _firstUpper = StringExtensions.toFirstUpper(allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf(".")));
          String _plus_3 = (_plus_2 + _firstUpper);
          String _plus_4 = (_plus_3 + "())");
          x = (_x + _plus_4);
        } else {
          String _x_1 = x;
          String _firstLower_1 = StringExtensions.toFirstLower(className);
          String _plus_5 = ("     + \"\'\" + " + _firstLower_1);
          String _plus_6 = (_plus_5 + "vo.get");
          String _firstUpper_1 = StringExtensions.toFirstUpper(allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf(".")));
          String _plus_7 = (_plus_6 + _firstUpper_1);
          String _plus_8 = (_plus_7 + "() + \"\'\"");
          x = (_x_1 + _plus_8);
        }
        if ((((i + 1) < ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length) && Objects.equal(allClassParameterList.get((i + 1)).substring((allClassParameterList.get((i + 1)).indexOf("&") + 1)), className))) {
          String _x_2 = x;
          x = (_x_2 + " + \",\" \n");
        }
      }
    }
    return x;
  }

  public String printEdit(final List<String> allClassParameterList, final String className, final List<String> idList) {
    String x = "";
    for (int i = 0; (i < ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length); i++) {
      String _get = allClassParameterList.get(i);
      int _indexOf = allClassParameterList.get(i).indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _get.substring(_plus);
      boolean _equals = Objects.equal(_substring, className);
      if (_equals) {
        String _substring_1 = allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf("."));
        String _iD = this.getID(className, idList);
        boolean _notEquals = (!Objects.equal(_substring_1, _iD));
        if (_notEquals) {
          if (((Objects.equal(allClassParameterList.get(i).substring((allClassParameterList.get(i).indexOf(".") + 1), allClassParameterList.get(i).indexOf("&")), "Int") || Objects.equal(allClassParameterList.get(i).substring((allClassParameterList.get(i).indexOf(".") + 1), allClassParameterList.get(i).indexOf("&")), "Double")) || Objects.equal(allClassParameterList.get(i).substring((allClassParameterList.get(i).indexOf(".") + 1), allClassParameterList.get(i).indexOf("&")), "Float"))) {
            String _x = x;
            String _substring_2 = allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf("."));
            String _plus_1 = ("    + \" " + _substring_2);
            String _plus_2 = (_plus_1 + " = \" + String(");
            String _firstLower = StringExtensions.toFirstLower(className);
            String _plus_3 = (_plus_2 + _firstLower);
            String _plus_4 = (_plus_3 + "vo.get");
            String _firstUpper = StringExtensions.toFirstUpper(allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf(".")));
            String _plus_5 = (_plus_4 + _firstUpper);
            String _plus_6 = (_plus_5 + "()) \n");
            x = (_x + _plus_6);
          } else {
            String _x_1 = x;
            String _substring_3 = allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf("."));
            String _plus_7 = ("    + \" " + _substring_3);
            String _plus_8 = (_plus_7 + " = \'\"+");
            String _firstLower_1 = StringExtensions.toFirstLower(className);
            String _plus_9 = (_plus_8 + _firstLower_1);
            String _plus_10 = (_plus_9 + "vo.get");
            String _firstUpper_1 = StringExtensions.toFirstUpper(allClassParameterList.get(i).substring(0, allClassParameterList.get(i).indexOf(".")));
            String _plus_11 = (_plus_10 + _firstUpper_1);
            String _plus_12 = (_plus_11 + "() + \"\'\" \n");
            x = (_x_1 + _plus_12);
          }
          if ((((i + 1) < ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length) && Objects.equal(allClassParameterList.get((i + 1)).substring((allClassParameterList.get((i + 1)).indexOf("&") + 1)), className))) {
            String _x_2 = x;
            x = (_x_2 + "    + \",\" \n");
          }
        }
      }
    }
    if (((Objects.equal(this.getIDType(className, idList), "Int") || Objects.equal(this.getIDType(className, idList), "Double")) || Objects.equal(this.getIDType(className, idList), "Float"))) {
      String _x = x;
      String _iD = this.getID(className, idList);
      String _plus = ("    + \" WHERE " + _iD);
      String _plus_1 = (_plus + " = \" + String(");
      String _firstLower = StringExtensions.toFirstLower(className);
      String _plus_2 = (_plus_1 + _firstLower);
      String _plus_3 = (_plus_2 + "vo.get");
      String _firstUpper = StringExtensions.toFirstUpper(this.getID(className, idList));
      String _plus_4 = (_plus_3 + _firstUpper);
      String _plus_5 = (_plus_4 + "()) \n");
      x = (_x + _plus_5);
    } else {
      String _x_1 = x;
      String _iD_1 = this.getID(className, idList);
      String _plus_6 = ("    + \" WHERE " + _iD_1);
      String _plus_7 = (_plus_6 + " = \'\" + ");
      String _firstLower_1 = StringExtensions.toFirstLower(className);
      String _plus_8 = (_plus_7 + _firstLower_1);
      String _plus_9 = (_plus_8 + "vo.get");
      String _firstUpper_1 = StringExtensions.toFirstUpper(this.getID(className, idList));
      String _plus_10 = (_plus_9 + _firstUpper_1);
      String _plus_11 = (_plus_10 + "() + \"\'\" \n");
      x = (_x_1 + _plus_11);
    }
    return x;
  }

  public String printList(final List<String> allClassParameterList, final String className) {
    int x = 0;
    String all = "";
    int _length = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
    int _minus = (_length - 1);
    IntegerRange _upTo = new IntegerRange(0, _minus);
    for (final Integer i : _upTo) {
      String _get = allClassParameterList.get((i).intValue());
      int _indexOf = allClassParameterList.get((i).intValue()).indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _get.substring(_plus);
      boolean _equals = Objects.equal(_substring, className);
      if (_equals) {
        int _x = x;
        x = (_x + 1);
        if ((Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "Int") || Objects.equal(allClassParameterList.get((i).intValue()).substring((allClassParameterList.get((i).intValue()).indexOf(".") + 1), allClassParameterList.get((i).intValue()).indexOf("&")), "Double"))) {
          String _all = all;
          String _upperCase = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")).toUpperCase();
          String _plus_1 = ((("    let queryResult" + className) + "COL") + _upperCase);
          String _plus_2 = (_plus_1 + " = sqlite3_column_");
          String _get_1 = allClassParameterList.get((i).intValue());
          int _indexOf_1 = allClassParameterList.get((i).intValue()).indexOf(".");
          int _plus_3 = (_indexOf_1 + 1);
          String _lowerCase = _get_1.substring(_plus_3, allClassParameterList.get((i).intValue()).indexOf("&")).toLowerCase();
          String _plus_4 = (_plus_2 + _lowerCase);
          String _plus_5 = (_plus_4 + "(queryStatement, ");
          String _plus_6 = (_plus_5 + Integer.valueOf(x));
          String _plus_7 = (_plus_6 + ") \n");
          all = (_all + _plus_7);
          String _all_1 = all;
          String _substring_1 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
          String _plus_8 = ("    let " + _substring_1);
          String _plus_9 = (_plus_8 + " = ");
          String _get_2 = allClassParameterList.get((i).intValue());
          int _indexOf_2 = allClassParameterList.get((i).intValue()).indexOf(".");
          int _plus_10 = (_indexOf_2 + 1);
          String _substring_2 = _get_2.substring(_plus_10, allClassParameterList.get((i).intValue()).indexOf("&"));
          String _plus_11 = (_plus_9 + _substring_2);
          String _plus_12 = (_plus_11 + "(queryResult");
          String _plus_13 = (_plus_12 + className);
          String _plus_14 = (_plus_13 + "COL");
          String _upperCase_1 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")).toUpperCase();
          String _plus_15 = (_plus_14 + _upperCase_1);
          String _plus_16 = (_plus_15 + ") \n");
          all = (_all_1 + _plus_16);
          String _all_2 = all;
          String _firstLower = StringExtensions.toFirstLower(className);
          String _plus_17 = ("    " + _firstLower);
          String _plus_18 = (_plus_17 + "vo.set");
          String _firstUpper = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
          String _plus_19 = (_plus_18 + _firstUpper);
          String _plus_20 = (_plus_19 + "(x: ");
          String _substring_3 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
          String _plus_21 = (_plus_20 + _substring_3);
          String _plus_22 = (_plus_21 + ") \n");
          all = (_all_2 + _plus_22);
          String _all_3 = all;
          all = (_all_3 + "\n");
        } else {
          String _get_3 = allClassParameterList.get((i).intValue());
          int _indexOf_3 = allClassParameterList.get((i).intValue()).indexOf(".");
          int _plus_23 = (_indexOf_3 + 1);
          String _substring_4 = _get_3.substring(_plus_23, allClassParameterList.get((i).intValue()).indexOf("&"));
          boolean _equals_1 = Objects.equal(_substring_4, "Float");
          if (_equals_1) {
            String _all_4 = all;
            String _upperCase_2 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")).toUpperCase();
            String _plus_24 = ((("    let queryResult" + className) + "COL") + _upperCase_2);
            String _plus_25 = (_plus_24 + " = sqlite3_column_double(queryStatement, ");
            String _plus_26 = (_plus_25 + Integer.valueOf(x));
            String _plus_27 = (_plus_26 + ") \n");
            all = (_all_4 + _plus_27);
            String _all_5 = all;
            String _substring_5 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
            String _plus_28 = ("    let " + _substring_5);
            String _plus_29 = (_plus_28 + " = Float(queryResult");
            String _plus_30 = (_plus_29 + className);
            String _plus_31 = (_plus_30 + "COL");
            String _upperCase_3 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")).toUpperCase();
            String _plus_32 = (_plus_31 + _upperCase_3);
            String _plus_33 = (_plus_32 + ") \n");
            all = (_all_5 + _plus_33);
            String _all_6 = all;
            String _firstLower_1 = StringExtensions.toFirstLower(className);
            String _plus_34 = ("    " + _firstLower_1);
            String _plus_35 = (_plus_34 + "vo.set");
            String _firstUpper_1 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
            String _plus_36 = (_plus_35 + _firstUpper_1);
            String _plus_37 = (_plus_36 + "(x: ");
            String _substring_6 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
            String _plus_38 = (_plus_37 + _substring_6);
            String _plus_39 = (_plus_38 + ") \n");
            all = (_all_6 + _plus_39);
            String _all_7 = all;
            all = (_all_7 + "\n");
          } else {
            String _all_8 = all;
            String _upperCase_4 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")).toUpperCase();
            String _plus_40 = ((("    guard let queryResult" + className) + "COL") + _upperCase_4);
            String _plus_41 = (_plus_40 + " = sqlite3_column_text(queryStatement, ");
            String _plus_42 = (_plus_41 + Integer.valueOf(x));
            String _plus_43 = (_plus_42 + ") \n");
            all = (_all_8 + _plus_43);
            String _all_9 = all;
            all = (_all_9 + "    else { return res } \n");
            String _all_10 = all;
            String _substring_7 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
            String _plus_44 = ("    let " + _substring_7);
            String _plus_45 = (_plus_44 + " = String(cString: queryResult");
            String _plus_46 = (_plus_45 + className);
            String _plus_47 = (_plus_46 + "COL");
            String _upperCase_5 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")).toUpperCase();
            String _plus_48 = (_plus_47 + _upperCase_5);
            String _plus_49 = (_plus_48 + ") \n");
            all = (_all_10 + _plus_49);
            String _all_11 = all;
            String _firstLower_2 = StringExtensions.toFirstLower(className);
            String _plus_50 = ("    " + _firstLower_2);
            String _plus_51 = (_plus_50 + "vo.set");
            String _firstUpper_2 = StringExtensions.toFirstUpper(allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf(".")));
            String _plus_52 = (_plus_51 + _firstUpper_2);
            String _plus_53 = (_plus_52 + "(x: ");
            String _substring_8 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
            String _plus_54 = (_plus_53 + _substring_8);
            String _plus_55 = (_plus_54 + ") \n");
            all = (_all_11 + _plus_55);
            String _all_12 = all;
            all = (_all_12 + "\n");
          }
        }
      }
    }
    return all;
  }

  public String printCounter(final List<String> allClassParameterList, final String className) {
    int num = 0;
    String x = "";
    int _length = ((Object[])Conversions.unwrapArray(allClassParameterList, Object.class)).length;
    int _minus = (_length - 1);
    IntegerRange _upTo = new IntegerRange(0, _minus);
    for (final Integer i : _upTo) {
      String _get = allClassParameterList.get((i).intValue());
      int _indexOf = allClassParameterList.get((i).intValue()).indexOf("&");
      int _plus = (_indexOf + 1);
      String _substring = _get.substring(_plus);
      boolean _equals = Objects.equal(_substring, className);
      if (_equals) {
        String _x = x;
        String _substring_1 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
        String _plus_1 = (("\t\t  " + "res!.") + _substring_1);
        String _plus_2 = (_plus_1 + " = list[");
        String _plus_3 = (_plus_2 + Integer.valueOf(num));
        String _plus_4 = (_plus_3 + "].");
        String _substring_2 = allClassParameterList.get((i).intValue()).substring(0, allClassParameterList.get((i).intValue()).indexOf("."));
        String _plus_5 = (_plus_4 + _substring_2);
        x = (_x + _plus_5);
        int _num = num;
        num = (_num + 1);
      }
    }
    return null;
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

  public String changereturnStatement(final Boolean statement) {
    if ((!(statement).booleanValue())) {
      this.returnStatement = true;
    } else {
      this.returnStatement = false;
    }
    return "";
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
