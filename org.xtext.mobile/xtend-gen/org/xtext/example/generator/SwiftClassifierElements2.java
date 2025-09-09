package org.xtext.example.generator;

import com.google.common.base.Objects;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.xbase.lib.Conversions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.StringExtensions;
import org.xtext.example.mobile.Activity;
import org.xtext.example.mobile.Attribute;
import org.xtext.example.mobile.BasicExpression;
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
import org.xtext.example.mobile.ReturnStatement;
import org.xtext.example.mobile.SkipStatement;
import org.xtext.example.mobile.Statement;
import org.xtext.example.mobile.Stereotype;
import org.xtext.example.mobile.Type;
import org.xtext.example.mobile.UnBoundedLoopStatement;
import org.xtext.example.mobile.Usage;
import org.xtext.example.mobile.UsecaseBodyElement;
import org.xtext.example.mobile.UsecaseExpression;

@SuppressWarnings("all")
public class SwiftClassifierElements2 {
  @Inject
  @Extension
  private MobileExpressionsInterpreterSwift _mobileExpressionsInterpreterSwift;

  @Inject
  @Extension
  private IQualifiedNameProvider _iQualifiedNameProvider;

  private boolean returnStatement = false;

  public String getValueofDataType2(final String type) {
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

  public Object generateParameterDeclaration2(final ParameterDeclaration parameter) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public Object generateParameterDeclaration2(final Par parameter) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = parameter.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(parameter.getType());
    _builder.append(_get);
    return _builder;
  }

  public Object generateActivity2(final Activity activity) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<Statement> _statements = activity.getStatements();
      for(final Statement statement : _statements) {
        Object _generateStatements2 = this.generateStatements2(statement);
        _builder.append(_generateStatements2);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  public Object generateStatements2(final Statement statement) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateStatement2 = this.generateStatement2(statement);
    _builder.append(_generateStatement2);
    return _builder;
  }

  protected Object _generateStatement2(final UnBoundedLoopStatement loop) {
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
    Object _generateStatements2 = this.generateStatements2(loop.getStatement());
    _builder.append(_generateStatements2, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    return _builder;
  }

  protected Object _generateStatement2(final BoundedLoopStatement loop) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("while ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(loop.getCondition());
    _builder.append(_get);
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t");
    Object _generateStatements2 = this.generateStatements2(loop.getStatement());
    _builder.append(_generateStatements2, "\t");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    return _builder;
  }

  protected Object _generateStatement2(final ConditionalStatement conditional) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("if ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(conditional.getCondition());
    _builder.append(_get);
    _builder.append(" {");
    _builder.newLineIfNotEmpty();
    _builder.append("\t  ");
    Object _generateStatements2 = this.generateStatements2(conditional.getThen());
    _builder.append(_generateStatements2, "\t  ");
    _builder.newLineIfNotEmpty();
    _builder.append("}");
    {
      Statement _elses = conditional.getElses();
      boolean _tripleNotEquals = (_elses != null);
      if (_tripleNotEquals) {
        _builder.append(" else {");
        _builder.newLineIfNotEmpty();
        _builder.append("      ");
        Object _generateStatements2_1 = this.generateStatements2(conditional.getElses());
        _builder.append(_generateStatements2_1, "      ");
        _builder.newLineIfNotEmpty();
        _builder.append("}");
        _builder.newLine();
      }
    }
    return _builder;
  }

  protected Object _generateStatement2(final CreationStatement creation) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("var ");
    String _name = creation.getName();
    _builder.append(_name);
    _builder.append(": ");
    Object _get = this._mobileExpressionsInterpreterSwift.get(creation.getType());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateStatement2(final ExecuteExpression execute) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateExecuteExpression2 = this.generateExecuteExpression2(execute);
    _builder.append(_generateExecuteExpression2);
    return _builder;
  }

  protected Object _generateExecuteExpression2(final EvaluationStatement execute) {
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
    Object _generateExpressions2 = this.generateExpressions2(execute.getRight());
    _builder.append(_generateExpressions2);
    return _builder;
  }

  protected Object _generateExecuteExpression2(final SkipStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Skip");
    return _builder;
  }

  protected Object _generateExecuteExpression2(final Continue execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Continue");
    return _builder;
  }

  protected Object _generateExecuteExpression2(final Break execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Break");
    return _builder;
  }

  protected Object _generateExecuteExpression2(final FullStatement execute) {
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

  protected Object _generateExecuteExpression2(final ExecutionStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(execute.getExpression2());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateExecuteExpression2(final ReturnStatement execute) {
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

  protected Object _generateExecuteExpression2(final BractedStatement execute) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("(");
    Object _generateStatements2 = this.generateStatements2(execute.getStatement());
    _builder.append(_generateStatements2);
    _builder.append(")");
    return _builder;
  }

  protected Object _generateExecuteExpression2(final FunctionExpression execute) {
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

  public Object getStructuralFeatureReference2(final Usage ref) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(ref.getRef());
    _builder.append(_get);
    return _builder;
  }

  public Object generateExpressions2(final Expression e) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateExpression2 = this.generateExpression2(e);
    _builder.append(_generateExpression2);
    return _builder;
  }

  protected Object _generateExpression2(final BasicExpression be) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(be);
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateExpression2(final ConditionalExpression ce) {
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

  protected Object _generateExpression2(final LambdaExpression la) {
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

  protected Object _generateExpression2(final LetExpression le) {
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

  public Object generateUsecaseBodyElement2(final UsecaseBodyElement body) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateUsecaseElements2 = this.generateUsecaseElements2(body);
    _builder.append(_generateUsecaseElements2);
    return _builder;
  }

  protected Object _generateUsecaseElements2(final Parameter parameter) {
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

  public String printParameter2(final List<String> enumes, final String name) {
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

  public CharSequence generateUsecaseParameter2(final UsecaseBodyElement par) {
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

  public CharSequence generateUsecaseParameterX2(final UsecaseBodyElement par) {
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

  protected Object _generateUsecaseElements2(final Precondition pre) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(pre.getExpression());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateUsecaseElements2(final Extends extend) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(extend.getExtends()).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _generateUsecaseElements2(final ExtendedBy extend) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(extend.getExtendby()).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _generateUsecaseElements2(final Activity activity) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<Statement> _statements = activity.getStatements();
      for(final Statement statement : _statements) {
        Object _generateStatements2 = this.generateStatements2(statement);
        _builder.append(_generateStatements2);
      }
    }
    return _builder;
  }

  protected Object _generateUsecaseElements2(final UsecaseExpression usecaseExpression) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this._mobileExpressionsInterpreterSwift.get(usecaseExpression.getExpression());
    _builder.append(_get);
    return _builder;
  }

  protected Object _generateUsecaseElements2(final Stereotype stereotype) {
    StringConcatenation _builder = new StringConcatenation();
    return _builder;
  }

  public Object generateClassBody2(final ClassBodyElement body) {
    StringConcatenation _builder = new StringConcatenation();
    Object _generateClassElements2 = this.generateClassElements2(body);
    _builder.append(_generateClassElements2);
    return _builder;
  }

  protected Object _generateClassElements2(final Attribute attribute) {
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

  protected Object _generateClassElements2(final OperationDeclaration operation) {
    CharSequence _xblockexpression = null;
    {
      String operationName = operation.getName();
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
          Object _generateParameterDeclaration2 = this.generateParameterDeclaration2(par);
          _builder.append(_generateParameterDeclaration2);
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
      _builder.newLineIfNotEmpty();
      _builder.append("\t\t\t");
      _builder.append("var result = ");
      {
        Type _type_1 = operation.getType();
        boolean _tripleNotEquals_1 = (_type_1 != null);
        if (_tripleNotEquals_1) {
          String _valueofDataType2 = this.getValueofDataType2(this._mobileExpressionsInterpreterSwift.get(operation.getType()).toString());
          _builder.append(_valueofDataType2, "\t\t\t");
        } else {
          _builder.append("\"\"");
        }
      }
      _builder.newLineIfNotEmpty();
      _builder.append("\t\t\t");
      Object _generateActivity2 = this.generateActivity2(operation.getActivity());
      _builder.append(_generateActivity2, "\t\t\t");
      _builder.newLineIfNotEmpty();
      _builder.append("\t\t\t");
      _builder.append("return result");
      _builder.newLine();
      _builder.append("\t\t\t");
      _builder.append("}");
      _builder.newLine();
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  protected Object _generateClassElements2(final Invariant invariant) {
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

  protected Object _generateClassElements2(final Stereotype stereotype) {
    StringConcatenation _builder = new StringConcatenation();
    return _builder;
  }

  public Object generateStatement2(final Statement loop) {
    if (loop instanceof BoundedLoopStatement) {
      return _generateStatement2((BoundedLoopStatement)loop);
    } else if (loop instanceof UnBoundedLoopStatement) {
      return _generateStatement2((UnBoundedLoopStatement)loop);
    } else if (loop instanceof ConditionalStatement) {
      return _generateStatement2((ConditionalStatement)loop);
    } else if (loop instanceof CreationStatement) {
      return _generateStatement2((CreationStatement)loop);
    } else if (loop instanceof ExecuteExpression) {
      return _generateStatement2((ExecuteExpression)loop);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(loop).toString());
    }
  }

  public Object generateExecuteExpression2(final ExecuteExpression execute) {
    if (execute instanceof BractedStatement) {
      return _generateExecuteExpression2((BractedStatement)execute);
    } else if (execute instanceof Break) {
      return _generateExecuteExpression2((Break)execute);
    } else if (execute instanceof Continue) {
      return _generateExecuteExpression2((Continue)execute);
    } else if (execute instanceof ExecutionStatement) {
      return _generateExecuteExpression2((ExecutionStatement)execute);
    } else if (execute instanceof FullStatement) {
      return _generateExecuteExpression2((FullStatement)execute);
    } else if (execute instanceof FunctionExpression) {
      return _generateExecuteExpression2((FunctionExpression)execute);
    } else if (execute instanceof ReturnStatement) {
      return _generateExecuteExpression2((ReturnStatement)execute);
    } else if (execute instanceof SkipStatement) {
      return _generateExecuteExpression2((SkipStatement)execute);
    } else if (execute instanceof EvaluationStatement) {
      return _generateExecuteExpression2((EvaluationStatement)execute);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(execute).toString());
    }
  }

  public Object generateExpression2(final Expression be) {
    if (be instanceof BasicExpression) {
      return _generateExpression2((BasicExpression)be);
    } else if (be instanceof ConditionalExpression) {
      return _generateExpression2((ConditionalExpression)be);
    } else if (be instanceof LambdaExpression) {
      return _generateExpression2((LambdaExpression)be);
    } else if (be instanceof LetExpression) {
      return _generateExpression2((LetExpression)be);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(be).toString());
    }
  }

  public Object generateUsecaseElements2(final EObject parameter) {
    if (parameter instanceof Parameter) {
      return _generateUsecaseElements2((Parameter)parameter);
    } else if (parameter instanceof ExtendedBy) {
      return _generateUsecaseElements2((ExtendedBy)parameter);
    } else if (parameter instanceof Extends) {
      return _generateUsecaseElements2((Extends)parameter);
    } else if (parameter instanceof Precondition) {
      return _generateUsecaseElements2((Precondition)parameter);
    } else if (parameter instanceof Stereotype) {
      return _generateUsecaseElements2((Stereotype)parameter);
    } else if (parameter instanceof UsecaseExpression) {
      return _generateUsecaseElements2((UsecaseExpression)parameter);
    } else if (parameter instanceof Activity) {
      return _generateUsecaseElements2((Activity)parameter);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(parameter).toString());
    }
  }

  public Object generateClassElements2(final ClassBodyElement stereotype) {
    if (stereotype instanceof Stereotype) {
      return _generateClassElements2((Stereotype)stereotype);
    } else if (stereotype instanceof Attribute) {
      return _generateClassElements2((Attribute)stereotype);
    } else if (stereotype instanceof Invariant) {
      return _generateClassElements2((Invariant)stereotype);
    } else if (stereotype instanceof OperationDeclaration) {
      return _generateClassElements2((OperationDeclaration)stereotype);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(stereotype).toString());
    }
  }
}
