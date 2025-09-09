package org.xtext.example.generator;

import com.google.common.base.Objects;
import com.google.inject.Inject;
import java.util.Arrays;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.xbase.lib.Extension;
import org.xtext.example.mobile.Attribute;
import org.xtext.example.mobile.BasicExpression;
import org.xtext.example.mobile.BoolConstant;
import org.xtext.example.mobile.BractedExpression;
import org.xtext.example.mobile.Call;
import org.xtext.example.mobile.Classifier;
import org.xtext.example.mobile.Collection;
import org.xtext.example.mobile.CreationStatement;
import org.xtext.example.mobile.DataType;
import org.xtext.example.mobile.Datatypes;
import org.xtext.example.mobile.DotExpression;
import org.xtext.example.mobile.DoubleConstant;
import org.xtext.example.mobile.EntityRef;
import org.xtext.example.mobile.EnumLiteral;
import org.xtext.example.mobile.Enumeration;
import org.xtext.example.mobile.EqualityExpression;
import org.xtext.example.mobile.Expression;
import org.xtext.example.mobile.Factor2Expression;
import org.xtext.example.mobile.Factor2Expression1;
import org.xtext.example.mobile.Factor2Expression2;
import org.xtext.example.mobile.Factor2Expression3;
import org.xtext.example.mobile.Factor2Expression4;
import org.xtext.example.mobile.Factor2ExpressionRef;
import org.xtext.example.mobile.FactorExpression;
import org.xtext.example.mobile.Feature;
import org.xtext.example.mobile.Function;
import org.xtext.example.mobile.IntegerConstant;
import org.xtext.example.mobile.LogicalExpression;
import org.xtext.example.mobile.Map;
import org.xtext.example.mobile.Not;
import org.xtext.example.mobile.OCLFun;
import org.xtext.example.mobile.OCLFunction;
import org.xtext.example.mobile.OperationDeclaration;
import org.xtext.example.mobile.OperationExpression;
import org.xtext.example.mobile.Par;
import org.xtext.example.mobile.Parameter;
import org.xtext.example.mobile.ParameterDeclaration;
import org.xtext.example.mobile.Ref;
import org.xtext.example.mobile.RefExpression;
import org.xtext.example.mobile.ReferenceExpression;
import org.xtext.example.mobile.ReferenceExpressionElement;
import org.xtext.example.mobile.Result;
import org.xtext.example.mobile.Sequence;
import org.xtext.example.mobile.Set;
import org.xtext.example.mobile.SignedDouble;
import org.xtext.example.mobile.SignedINT;
import org.xtext.example.mobile.StringConstant;
import org.xtext.example.mobile.Type;
import org.xtext.example.mobile.UnBoundedLoopStatement;
import org.xtext.example.mobile.Usage;
import org.xtext.example.mobile.Usecase;
import org.xtext.example.mobile.UsecaseBodyElement;
import org.xtext.example.mobile.VariableRef;

@SuppressWarnings("all")
public class MobileExpressionsInterpreterKotlin {
  @Inject
  @Extension
  private IQualifiedNameProvider _iQualifiedNameProvider;

  protected Object _interpret(final OperationExpression oe) {
    CharSequence _xifexpression = null;
    String _op = oe.getOp();
    boolean _equals = Objects.equal(_op, "->");
    if (_equals) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(oe.getLeft());
      _builder.append(_get);
      _builder.append(" -> ");
      Object _get_1 = this.get(oe.getRight());
      _builder.append(_get_1);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      String _op_1 = oe.getOp();
      boolean _equals_1 = Objects.equal(_op_1, "..");
      if (_equals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        Object _get_2 = this.get(oe.getLeft());
        _builder_1.append(_get_2);
        _builder_1.append(" .. ");
        Object _get_3 = this.get(oe.getRight());
        _builder_1.append(_get_3);
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _interpret(final LogicalExpression a) {
    CharSequence _xifexpression = null;
    String _op = a.getOp();
    boolean _equals = Objects.equal(_op, "&&");
    if (_equals) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(a.getLeft());
      _builder.append(_get);
      _builder.append(" && ");
      Object _get_1 = this.get(a.getRight());
      _builder.append(_get_1);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      String _op_1 = a.getOp();
      boolean _equals_1 = Objects.equal(_op_1, "||");
      if (_equals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        Object _get_2 = this.get(a.getLeft());
        _builder_1.append(_get_2);
        _builder_1.append(" || ");
        Object _get_3 = this.get(a.getRight());
        _builder_1.append(_get_3);
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _interpret(final EqualityExpression e) {
    CharSequence _xifexpression = null;
    String _op = e.getOp();
    boolean _equals = Objects.equal(_op, ">");
    if (_equals) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(e.getLeft());
      _builder.append(_get);
      _builder.append(" > ");
      Object _get_1 = this.get(e.getRight());
      _builder.append(_get_1);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      String _op_1 = e.getOp();
      boolean _equals_1 = Objects.equal(_op_1, "<");
      if (_equals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        Object _get_2 = this.get(e.getLeft());
        _builder_1.append(_get_2);
        _builder_1.append(" < ");
        Object _get_3 = this.get(e.getRight());
        _builder_1.append(_get_3);
        _xifexpression_1 = _builder_1;
      } else {
        CharSequence _xifexpression_2 = null;
        String _op_2 = e.getOp();
        boolean _equals_2 = Objects.equal(_op_2, "<=");
        if (_equals_2) {
          StringConcatenation _builder_2 = new StringConcatenation();
          Object _get_4 = this.get(e.getLeft());
          _builder_2.append(_get_4);
          _builder_2.append(" <= ");
          Object _get_5 = this.get(e.getRight());
          _builder_2.append(_get_5);
          _xifexpression_2 = _builder_2;
        } else {
          CharSequence _xifexpression_3 = null;
          String _op_3 = e.getOp();
          boolean _equals_3 = Objects.equal(_op_3, ">=");
          if (_equals_3) {
            StringConcatenation _builder_3 = new StringConcatenation();
            Object _get_6 = this.get(e.getLeft());
            _builder_3.append(_get_6);
            _builder_3.append(" >= ");
            Object _get_7 = this.get(e.getRight());
            _builder_3.append(_get_7);
            _xifexpression_3 = _builder_3;
          } else {
            CharSequence _xifexpression_4 = null;
            String _op_4 = e.getOp();
            boolean _equals_4 = Objects.equal(_op_4, "==");
            if (_equals_4) {
              StringConcatenation _builder_4 = new StringConcatenation();
              Object _get_8 = this.get(e.getLeft());
              _builder_4.append(_get_8);
              _builder_4.append(" == ");
              Object _get_9 = this.get(e.getRight());
              _builder_4.append(_get_9);
              _xifexpression_4 = _builder_4;
            } else {
              CharSequence _xifexpression_5 = null;
              String _op_5 = e.getOp();
              boolean _equals_5 = Objects.equal(_op_5, "!=");
              if (_equals_5) {
                StringConcatenation _builder_5 = new StringConcatenation();
                Object _get_10 = this.get(e.getLeft());
                _builder_5.append(_get_10);
                _builder_5.append(" != ");
                Object _get_11 = this.get(e.getRight());
                _builder_5.append(_get_11);
                _xifexpression_5 = _builder_5;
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
    return _xifexpression;
  }

  protected Object _interpret(final FactorExpression m) {
    CharSequence _xifexpression = null;
    String _op = m.getOp();
    boolean _equals = Objects.equal(_op, "*");
    if (_equals) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(m.getLeft());
      _builder.append(_get);
      _builder.append(" * ");
      Object _get_1 = this.get(m.getRight());
      _builder.append(_get_1);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      String _op_1 = m.getOp();
      boolean _equals_1 = Objects.equal(_op_1, "/");
      if (_equals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        Object _get_2 = this.get(m.getLeft());
        _builder_1.append(_get_2);
        _builder_1.append(" / ");
        Object _get_3 = this.get(m.getRight());
        _builder_1.append(_get_3);
        _xifexpression_1 = _builder_1;
      } else {
        CharSequence _xifexpression_2 = null;
        String _op_2 = m.getOp();
        boolean _equals_2 = Objects.equal(_op_2, "+");
        if (_equals_2) {
          StringConcatenation _builder_2 = new StringConcatenation();
          Object _get_4 = this.get(m.getLeft());
          _builder_2.append(_get_4);
          _builder_2.append(" + ");
          Object _interpret = this.interpret(m.getRight());
          _builder_2.append(_interpret);
          _xifexpression_2 = _builder_2;
        } else {
          CharSequence _xifexpression_3 = null;
          String _op_3 = m.getOp();
          boolean _equals_3 = Objects.equal(_op_3, "-");
          if (_equals_3) {
            StringConcatenation _builder_3 = new StringConcatenation();
            Object _get_5 = this.get(m.getLeft());
            _builder_3.append(_get_5);
            _builder_3.append(" - ");
            Object _get_6 = this.get(m.getRight());
            _builder_3.append(_get_6);
            _xifexpression_3 = _builder_3;
          }
          _xifexpression_2 = _xifexpression_3;
        }
        _xifexpression_1 = _xifexpression_2;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _interpret(final BractedExpression e) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("(");
    Object _get = this.get(e.getExpression());
    _builder.append(_get);
    _builder.append(")");
    return _builder;
  }

  protected Object _interpret(final Not e) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("!(");
    Object _get = this.get(e.getExpression());
    _builder.append(_get);
    _builder.append(")");
    return _builder;
  }

  protected Object _get(final BasicExpression e) {
    StringConcatenation _builder = new StringConcatenation();
    Object _interpret = this.interpret(e);
    _builder.append(_interpret);
    return _builder;
  }

  protected Object _get(final Expression e) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this.get(e);
    _builder.append(_get);
    return _builder;
  }

  protected Object _get(final SignedINT i) {
    CharSequence _xifexpression = null;
    String _sign = i.getValue().getSign();
    boolean _equals = Objects.equal(_sign, "-");
    if (_equals) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("- ");
      int _digit = i.getValue().getDigit();
      _builder.append(_digit);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      String _sign_1 = i.getValue().getSign();
      boolean _equals_1 = Objects.equal(_sign_1, "+");
      if (_equals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("+ ");
        int _digit_1 = i.getValue().getDigit();
        _builder_1.append(_digit_1);
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final SignedDouble i) {
    CharSequence _xifexpression = null;
    String _sign = i.getValue().getSign();
    boolean _equals = Objects.equal(_sign, "-");
    if (_equals) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("- ");
      int _digit = i.getValue().getDigit();
      _builder.append(_digit);
      _builder.append(".");
      int _digit2 = i.getValue().getDigit2();
      _builder.append(_digit2);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      String _sign_1 = i.getValue().getSign();
      boolean _equals_1 = Objects.equal(_sign_1, "+");
      if (_equals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("+ ");
        int _digit_1 = i.getValue().getDigit();
        _builder_1.append(_digit_1);
        _builder_1.append(".");
        int _digit2_1 = i.getValue().getDigit2();
        _builder_1.append(_digit2_1);
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final IntegerConstant i) {
    StringConcatenation _builder = new StringConcatenation();
    int _value = i.getValue();
    _builder.append(_value);
    return _builder;
  }

  protected Object _get(final DoubleConstant n) {
    StringConcatenation _builder = new StringConcatenation();
    int _value = n.getValue();
    _builder.append(_value);
    _builder.append(".");
    int _value2 = n.getValue2();
    _builder.append(_value2);
    return _builder;
  }

  protected Object _get(final StringConstant s) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("\"");
    String _value = s.getValue();
    _builder.append(_value);
    _builder.append("\"");
    return _builder;
  }

  protected Object _get(final BoolConstant b) {
    StringConcatenation _builder = new StringConcatenation();
    String _value = b.getValue();
    _builder.append(_value);
    return _builder;
  }

  protected Object _interpret(final VariableRef varRef) {
    CharSequence _xifexpression = null;
    ReferenceExpression _ref = varRef.getVariable().getRef();
    boolean _tripleNotEquals = (_ref != null);
    if (_tripleNotEquals) {
      StringConcatenation _builder = new StringConcatenation();
      String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(varRef.getVariable().getRef()).getLastSegment();
      _builder.append(_lastSegment);
      _xifexpression = _builder;
    }
    return _xifexpression;
  }

  protected Object _interpret(final Ref ref) {
    CharSequence _xifexpression = null;
    RefExpression _ref = ref.getVariable().getRef();
    boolean _tripleNotEquals = (_ref != null);
    if (_tripleNotEquals) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(ref.getVariable());
      _builder.append(_get);
      _xifexpression = _builder;
    }
    return _xifexpression;
  }

  protected Object _get(final VariableRef varRef) {
    CharSequence _xifexpression = null;
    ReferenceExpression _ref = varRef.getVariable().getRef();
    boolean _tripleNotEquals = (_ref != null);
    if (_tripleNotEquals) {
      CharSequence _xifexpression_1 = null;
      ReferenceExpression _ref_1 = varRef.getVariable().getRef();
      if ((_ref_1 instanceof EnumLiteral)) {
        StringConcatenation _builder = new StringConcatenation();
        _builder.append("\"");
        String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(varRef.getVariable().getRef()).getLastSegment();
        _builder.append(_lastSegment);
        _builder.append("\"");
        _xifexpression_1 = _builder;
      } else {
        StringConcatenation _builder_1 = new StringConcatenation();
        String _lastSegment_1 = this._iQualifiedNameProvider.getFullyQualifiedName(varRef.getVariable().getRef()).getLastSegment();
        _builder_1.append(_lastSegment_1);
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final Ref ref) {
    CharSequence _xifexpression = null;
    RefExpression _ref = ref.getVariable().getRef();
    boolean _tripleNotEquals = (_ref != null);
    if (_tripleNotEquals) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(ref.getVariable());
      _builder.append(_get);
      _xifexpression = _builder;
    }
    return _xifexpression;
  }

  protected Object _interpret(final Factor2ExpressionRef fe) {
    StringConcatenation _builder = new StringConcatenation();
    Object _ting = this.getting(fe.getVariable());
    _builder.append(_ting);
    return _builder;
  }

  protected Object _get(final Factor2ExpressionRef fe) {
    StringConcatenation _builder = new StringConcatenation();
    Object _ting = this.getting(fe.getVariable());
    _builder.append(_ting);
    return _builder;
  }

  protected Object _getting(final Factor2Expression1 factor) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this.get(factor.getFunction());
    _builder.append(_get);
    _builder.append("(");
    Object _get_1 = this.get(factor.getExpression());
    _builder.append(_get_1);
    _builder.append(")");
    return _builder;
  }

  protected Object _get(final OCLFunction factor) {
    CharSequence _switchResult = null;
    if (factor != null) {
      switch (factor) {
        case POW:
          StringConcatenation _builder = new StringConcatenation();
          _builder.append("pow");
          _switchResult = _builder;
          break;
        case GCD:
          StringConcatenation _builder_1 = new StringConcatenation();
          _builder_1.append("gcd");
          _switchResult = _builder_1;
          break;
        case AT:
          StringConcatenation _builder_2 = new StringConcatenation();
          _builder_2.append("at");
          _switchResult = _builder_2;
          break;
        case UNION:
          StringConcatenation _builder_3 = new StringConcatenation();
          _builder_3.append("union");
          _switchResult = _builder_3;
          break;
        case INTERSECTION:
          StringConcatenation _builder_4 = new StringConcatenation();
          _builder_4.append("intersection");
          _switchResult = _builder_4;
          break;
        case INCLUDES:
          StringConcatenation _builder_5 = new StringConcatenation();
          _builder_5.append("includes");
          _switchResult = _builder_5;
          break;
        case EXCLUDES:
          StringConcatenation _builder_6 = new StringConcatenation();
          _builder_6.append("excludes");
          _switchResult = _builder_6;
          break;
        case INCLUDING:
          StringConcatenation _builder_7 = new StringConcatenation();
          _builder_7.append("including");
          _switchResult = _builder_7;
          break;
        case EXCLUDING:
          StringConcatenation _builder_8 = new StringConcatenation();
          _builder_8.append("excluding");
          _switchResult = _builder_8;
          break;
        case APPLY:
          StringConcatenation _builder_9 = new StringConcatenation();
          _builder_9.append("apply");
          _switchResult = _builder_9;
          break;
        case OCLISTYPEOF:
          StringConcatenation _builder_10 = new StringConcatenation();
          _builder_10.append("oclIsTypeOf");
          _switchResult = _builder_10;
          break;
        case OCLISKINDOF:
          StringConcatenation _builder_11 = new StringConcatenation();
          _builder_11.append("oclIsKindOf");
          _switchResult = _builder_11;
          break;
        case COLLECT:
          StringConcatenation _builder_12 = new StringConcatenation();
          _builder_12.append("collect");
          _switchResult = _builder_12;
          break;
        case SELECT:
          StringConcatenation _builder_13 = new StringConcatenation();
          _builder_13.append("select");
          _switchResult = _builder_13;
          break;
        case REJECT:
          StringConcatenation _builder_14 = new StringConcatenation();
          _builder_14.append("reject");
          _switchResult = _builder_14;
          break;
        case FORALL:
          StringConcatenation _builder_15 = new StringConcatenation();
          _builder_15.append("forAll");
          _switchResult = _builder_15;
          break;
        case EXISTS:
          StringConcatenation _builder_16 = new StringConcatenation();
          _builder_16.append("exists");
          _switchResult = _builder_16;
          break;
        case EXISTS1:
          StringConcatenation _builder_17 = new StringConcatenation();
          _builder_17.append("exists1");
          _switchResult = _builder_17;
          break;
        case ONE:
          StringConcatenation _builder_18 = new StringConcatenation();
          _builder_18.append("one");
          _switchResult = _builder_18;
          break;
        default:
          break;
      }
    }
    return _switchResult;
  }

  protected Object _getting(final Factor2Expression2 factor) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("oclAsType (");
    Object _get = this.get(factor.getType());
    _builder.append(_get);
    _builder.append(")");
    return _builder;
  }

  protected Object _getting(final Factor2Expression3 factor) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this.get(factor.getFun());
    _builder.append(_get);
    return _builder;
  }

  protected Object _get(final OCLFun factor) {
    CharSequence _switchResult = null;
    if (factor != null) {
      switch (factor) {
        case SIZE:
          StringConcatenation _builder = new StringConcatenation();
          _builder.append("size()");
          _switchResult = _builder;
          break;
        case ISEMPTY:
          StringConcatenation _builder_1 = new StringConcatenation();
          _builder_1.append("isEmpty()");
          _switchResult = _builder_1;
          break;
        case NOTEMPTY:
          StringConcatenation _builder_2 = new StringConcatenation();
          _builder_2.append("notEmpty()");
          _switchResult = _builder_2;
          break;
        case ANY:
          StringConcatenation _builder_3 = new StringConcatenation();
          _builder_3.append("any()");
          _switchResult = _builder_3;
          break;
        case LOG:
          StringConcatenation _builder_4 = new StringConcatenation();
          _builder_4.append("log()");
          _switchResult = _builder_4;
          break;
        case EXP:
          StringConcatenation _builder_5 = new StringConcatenation();
          _builder_5.append("exp()");
          _switchResult = _builder_5;
          break;
        case SIN:
          StringConcatenation _builder_6 = new StringConcatenation();
          _builder_6.append("sin()");
          _switchResult = _builder_6;
          break;
        case COS:
          StringConcatenation _builder_7 = new StringConcatenation();
          _builder_7.append("cos()");
          _switchResult = _builder_7;
          break;
        case TAN:
          StringConcatenation _builder_8 = new StringConcatenation();
          _builder_8.append("tan()");
          _switchResult = _builder_8;
          break;
        case ASIN:
          StringConcatenation _builder_9 = new StringConcatenation();
          _builder_9.append("asin()");
          _switchResult = _builder_9;
          break;
        case ACOS:
          StringConcatenation _builder_10 = new StringConcatenation();
          _builder_10.append("acos()");
          _switchResult = _builder_10;
          break;
        case ATAN:
          StringConcatenation _builder_11 = new StringConcatenation();
          _builder_11.append("atan()");
          _switchResult = _builder_11;
          break;
        case LOG10:
          StringConcatenation _builder_12 = new StringConcatenation();
          _builder_12.append("log10()");
          _switchResult = _builder_12;
          break;
        case FIRST:
          StringConcatenation _builder_13 = new StringConcatenation();
          _builder_13.append("first()");
          _switchResult = _builder_13;
          break;
        case LAST:
          StringConcatenation _builder_14 = new StringConcatenation();
          _builder_14.append("last()");
          _switchResult = _builder_14;
          break;
        case FRONT:
          StringConcatenation _builder_15 = new StringConcatenation();
          _builder_15.append("front()");
          _switchResult = _builder_15;
          break;
        case TAIL:
          StringConcatenation _builder_16 = new StringConcatenation();
          _builder_16.append("tail()");
          _switchResult = _builder_16;
          break;
        case COSH:
          StringConcatenation _builder_17 = new StringConcatenation();
          _builder_17.append("cosh()");
          _switchResult = _builder_17;
          break;
        case TANH:
          StringConcatenation _builder_18 = new StringConcatenation();
          _builder_18.append("tanh()");
          _switchResult = _builder_18;
          break;
        case SINH:
          StringConcatenation _builder_19 = new StringConcatenation();
          _builder_19.append("sinh()");
          _switchResult = _builder_19;
          break;
        case FLOOR:
          StringConcatenation _builder_20 = new StringConcatenation();
          _builder_20.append("floor()");
          _switchResult = _builder_20;
          break;
        case CEIL:
          StringConcatenation _builder_21 = new StringConcatenation();
          _builder_21.append("ceil()");
          _switchResult = _builder_21;
          break;
        case ROUND:
          StringConcatenation _builder_22 = new StringConcatenation();
          _builder_22.append("round()");
          _switchResult = _builder_22;
          break;
        case ABS:
          StringConcatenation _builder_23 = new StringConcatenation();
          _builder_23.append("abs()");
          _switchResult = _builder_23;
          break;
        case OCLTYPE:
          StringConcatenation _builder_24 = new StringConcatenation();
          _builder_24.append("oclType()");
          _switchResult = _builder_24;
          break;
        case OCLISUNDEFINED:
          StringConcatenation _builder_25 = new StringConcatenation();
          _builder_25.append("oclIsUndefined()");
          _switchResult = _builder_25;
          break;
        case OCLISINVALID:
          StringConcatenation _builder_26 = new StringConcatenation();
          _builder_26.append("oclIsInvalid()");
          _switchResult = _builder_26;
          break;
        case SUM:
          StringConcatenation _builder_27 = new StringConcatenation();
          _builder_27.append("sum()");
          _switchResult = _builder_27;
          break;
        case PRD:
          StringConcatenation _builder_28 = new StringConcatenation();
          _builder_28.append("prd()");
          _switchResult = _builder_28;
          break;
        case MAX:
          StringConcatenation _builder_29 = new StringConcatenation();
          _builder_29.append("max()");
          _switchResult = _builder_29;
          break;
        case MIN:
          StringConcatenation _builder_30 = new StringConcatenation();
          _builder_30.append("min()");
          _switchResult = _builder_30;
          break;
        case SQRT:
          StringConcatenation _builder_31 = new StringConcatenation();
          _builder_31.append("sqrt()");
          _switchResult = _builder_31;
          break;
        case CBRT:
          StringConcatenation _builder_32 = new StringConcatenation();
          _builder_32.append("cbrt()");
          _switchResult = _builder_32;
          break;
        case SQR:
          StringConcatenation _builder_33 = new StringConcatenation();
          _builder_33.append("sqr()");
          _switchResult = _builder_33;
          break;
        default:
          break;
      }
    }
    return _switchResult;
  }

  protected Object _getting(final Factor2Expression4 factor) {
    CharSequence _xifexpression = null;
    Call _call = factor.getCall();
    boolean _tripleNotEquals = (_call != null);
    if (_tripleNotEquals) {
      StringConcatenation _builder = new StringConcatenation();
      String _name = factor.getCall().getName();
      _builder.append(_name);
      _builder.append("(");
      {
        EList<BasicExpression> _params = factor.getParams();
        boolean _hasElements = false;
        for(final BasicExpression par : _params) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(", ", "");
          }
          Object _get = this.get(par);
          _builder.append(_get);
        }
      }
      _builder.append(")");
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      Usage _op2 = factor.getOp2();
      boolean _tripleNotEquals_1 = (_op2 != null);
      if (_tripleNotEquals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        Object _get_1 = this.get(factor.getOp2());
        _builder_1.append(_get_1);
        _builder_1.append("(");
        {
          EList<BasicExpression> _params_1 = factor.getParams();
          boolean _hasElements_1 = false;
          for(final BasicExpression par_1 : _params_1) {
            if (!_hasElements_1) {
              _hasElements_1 = true;
            } else {
              _builder_1.appendImmediate(", ", "");
            }
            Object _get_2 = this.get(par_1);
            _builder_1.append(_get_2);
          }
        }
        _builder_1.append(")");
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final Result result) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("result");
    return _builder;
  }

  protected Object _get(final CreationStatement c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final ParameterDeclaration c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Par c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final UsecaseBodyElement c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Attribute c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final EnumLiteral c) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("\"");
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    _builder.append("\"");
    return _builder;
  }

  protected Object _get(final UnBoundedLoopStatement c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _interpret(final Par c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _interpret(final Parameter c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Parameter c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Type d) {
    CharSequence _xifexpression = null;
    if ((d instanceof DataType)) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(((DataType)d).getDataType());
      _builder.append(_get);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      Classifier _ref = d.getRef();
      boolean _tripleNotEquals = (_ref != null);
      if (_tripleNotEquals) {
        StringConcatenation _builder_1 = new StringConcatenation();
        String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(d.getRef()).getLastSegment();
        _builder_1.append(_lastSegment);
        _xifexpression_1 = _builder_1;
      } else {
        CharSequence _xifexpression_2 = null;
        if ((d instanceof Collection)) {
          StringConcatenation _builder_2 = new StringConcatenation();
          Object _get_1 = this.get(d);
          _builder_2.append(_get_1);
          _xifexpression_2 = _builder_2;
        }
        _xifexpression_1 = _xifexpression_2;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _interpret(final Type d) {
    CharSequence _xifexpression = null;
    if ((d instanceof DataType)) {
      StringConcatenation _builder = new StringConcatenation();
      Object _get = this.get(((DataType)d).getDataType());
      _builder.append(_get);
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      Classifier _ref = d.getRef();
      boolean _tripleNotEquals = (_ref != null);
      if (_tripleNotEquals) {
        StringConcatenation _builder_1 = new StringConcatenation();
        String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(d.getRef()).getLastSegment();
        _builder_1.append(_lastSegment);
        _xifexpression_1 = _builder_1;
      } else {
        CharSequence _xifexpression_2 = null;
        if ((d instanceof Collection)) {
          StringConcatenation _builder_2 = new StringConcatenation();
          Object _get_1 = this.get(d);
          _builder_2.append(_get_1);
          _xifexpression_2 = _builder_2;
        }
        _xifexpression_1 = _xifexpression_2;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final Datatypes d) {
    CharSequence _switchResult = null;
    if (d != null) {
      switch (d) {
        case STRING:
          StringConcatenation _builder = new StringConcatenation();
          _builder.append("String");
          _switchResult = _builder;
          break;
        case BOOLEAN:
          StringConcatenation _builder_1 = new StringConcatenation();
          _builder_1.append("Boolean");
          _switchResult = _builder_1;
          break;
        case INTEGER:
          StringConcatenation _builder_2 = new StringConcatenation();
          _builder_2.append("Int");
          _switchResult = _builder_2;
          break;
        case DOUBLE:
          StringConcatenation _builder_3 = new StringConcatenation();
          _builder_3.append("Double");
          _switchResult = _builder_3;
          break;
        case FLOAT:
          StringConcatenation _builder_4 = new StringConcatenation();
          _builder_4.append("Float");
          _switchResult = _builder_4;
          break;
        case IMAGE:
          StringConcatenation _builder_5 = new StringConcatenation();
          _builder_5.append("Bitmap");
          _switchResult = _builder_5;
          break;
        case FILE:
          StringConcatenation _builder_6 = new StringConcatenation();
          _builder_6.append("File");
          _switchResult = _builder_6;
          break;
        case DATE:
          StringConcatenation _builder_7 = new StringConcatenation();
          _builder_7.append("Date");
          _switchResult = _builder_7;
          break;
        case VOID:
          StringConcatenation _builder_8 = new StringConcatenation();
          _switchResult = _builder_8;
          break;
        default:
          break;
      }
    }
    return _switchResult;
  }

  protected Object _iterpret(final Datatypes d) {
    CharSequence _switchResult = null;
    if (d != null) {
      switch (d) {
        case STRING:
          StringConcatenation _builder = new StringConcatenation();
          _builder.append("String");
          _switchResult = _builder;
          break;
        case BOOLEAN:
          StringConcatenation _builder_1 = new StringConcatenation();
          _builder_1.append("Boolean");
          _switchResult = _builder_1;
          break;
        case INTEGER:
          StringConcatenation _builder_2 = new StringConcatenation();
          _builder_2.append("Int");
          _switchResult = _builder_2;
          break;
        case DOUBLE:
          StringConcatenation _builder_3 = new StringConcatenation();
          _builder_3.append("Double");
          _switchResult = _builder_3;
          break;
        case FLOAT:
          StringConcatenation _builder_4 = new StringConcatenation();
          _builder_4.append("Float");
          _switchResult = _builder_4;
          break;
        case IMAGE:
          StringConcatenation _builder_5 = new StringConcatenation();
          _builder_5.append("Bitmap");
          _switchResult = _builder_5;
          break;
        case FILE:
          StringConcatenation _builder_6 = new StringConcatenation();
          _builder_6.append("File");
          _switchResult = _builder_6;
          break;
        case DATE:
          StringConcatenation _builder_7 = new StringConcatenation();
          _builder_7.append("Date");
          _switchResult = _builder_7;
          break;
        case VOID:
          StringConcatenation _builder_8 = new StringConcatenation();
          _switchResult = _builder_8;
          break;
        default:
          break;
      }
    }
    return _switchResult;
  }

  protected Object _get(final Classifier c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final org.xtext.example.mobile.Class c) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Enumeration e) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(e).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Usecase u) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(u).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final Collection c) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((c instanceof Sequence)) {
        _builder.newLineIfNotEmpty();
        {
          Classifier _ref = ((Sequence)c).getRef();
          boolean _tripleNotEquals = (_ref != null);
          if (_tripleNotEquals) {
            _builder.append("ArrayList <");
            Object _get = this.get(((Sequence)c).getRef());
            _builder.append(_get);
            _builder.append(">");
            _builder.newLineIfNotEmpty();
          } else {
            Datatypes _dataType = ((Sequence)c).getDataType();
            boolean _tripleNotEquals_1 = (_dataType != null);
            if (_tripleNotEquals_1) {
              _builder.append("ArrayList <");
              Object _get_1 = this.get(((Sequence)c).getDataType());
              _builder.append(_get_1);
              _builder.append(">");
              _builder.newLineIfNotEmpty();
            }
          }
        }
      } else {
        if ((c instanceof Set)) {
          {
            Classifier _ref_1 = ((Set)c).getRef();
            boolean _tripleNotEquals_2 = (_ref_1 != null);
            if (_tripleNotEquals_2) {
              _builder.append("List <");
              Object _get_2 = this.get(((Set)c).getRef());
              _builder.append(_get_2);
              _builder.append(">");
              _builder.newLineIfNotEmpty();
            } else {
              Datatypes _dataType_1 = ((Set)c).getDataType();
              boolean _tripleNotEquals_3 = (_dataType_1 != null);
              if (_tripleNotEquals_3) {
                _builder.append("List <");
                Object _get_3 = this.get(((Set)c).getDataType());
                _builder.append(_get_3);
                _builder.append(">");
                _builder.newLineIfNotEmpty();
              }
            }
          }
        } else {
          if ((c instanceof Map)) {
            {
              Datatypes _dataType_2 = ((Map)c).getDataType();
              boolean _tripleNotEquals_4 = (_dataType_2 != null);
              if (_tripleNotEquals_4) {
                _builder.append("Map<");
                Object _get_4 = this.get(((Map)c).getDataType());
                _builder.append(_get_4);
                _builder.append(", <");
                Object _get_5 = this.get(((Map)c).getRef());
                _builder.append(_get_5);
                _builder.append(">");
                _builder.newLineIfNotEmpty();
              } else {
                _builder.append("Map<");
                Object _get_6 = this.get(((Map)c).getDataType());
                _builder.append(_get_6);
                _builder.append(", <");
                Object _get_7 = this.get(((Map)c).getDataType2());
                _builder.append(_get_7);
                _builder.append(">");
                _builder.newLineIfNotEmpty();
              }
            }
          }
        }
      }
    }
    return _builder;
  }

  protected Object _get(final Sequence c) {
    CharSequence _xifexpression = null;
    Classifier _ref = c.getRef();
    boolean _tripleNotEquals = (_ref != null);
    if (_tripleNotEquals) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("ArrayList<");
      String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef()).getLastSegment();
      _builder.append(_lastSegment);
      _builder.append(">");
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      Datatypes _dataType = c.getDataType();
      boolean _tripleNotEquals_1 = (_dataType != null);
      if (_tripleNotEquals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("ArrayList<");
        Object _get = this.get(c.getDataType());
        _builder_1.append(_get);
        _builder_1.append(">");
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final Set c) {
    CharSequence _xifexpression = null;
    Classifier _ref = c.getRef();
    boolean _tripleNotEquals = (_ref != null);
    if (_tripleNotEquals) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("List<");
      String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef()).getLastSegment();
      _builder.append(_lastSegment);
      _builder.append(">");
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      Datatypes _dataType = c.getDataType();
      boolean _tripleNotEquals_1 = (_dataType != null);
      if (_tripleNotEquals_1) {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("List<");
        Object _get = this.get(c.getDataType());
        _builder_1.append(_get);
        _builder_1.append(">");
        _xifexpression_1 = _builder_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final Map c) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Map<");
    Object _get = this.get(c.getDataType());
    _builder.append(_get);
    _builder.append(" ,");
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef()).getLastSegment();
    _builder.append(_lastSegment);
    _builder.append(">");
    return _builder;
  }

  protected Object _get(final Function c) {
    CharSequence _xifexpression = null;
    if (((c.getDataType() != null) && (c.getDataType2() != null))) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("fun (");
      Object _get = this.get(c.getDataType());
      _builder.append(_get);
      _builder.append(", ");
      Object _get_1 = this.get(c.getDataType2());
      _builder.append(_get_1);
      _builder.append(")");
      _xifexpression = _builder;
    } else {
      CharSequence _xifexpression_1 = null;
      if (((c.getDataType() != null) && (c.getRef2() != null))) {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("fun (");
        Object _get_2 = this.get(c.getDataType());
        _builder_1.append(_get_2);
        _builder_1.append(", ");
        String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef2()).getLastSegment();
        _builder_1.append(_lastSegment);
        _builder_1.append(")");
        _xifexpression_1 = _builder_1;
      } else {
        CharSequence _xifexpression_2 = null;
        if (((c.getRef() != null) && (c.getDataType2() != null))) {
          StringConcatenation _builder_2 = new StringConcatenation();
          _builder_2.append("fun (");
          String _lastSegment_1 = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef()).getLastSegment();
          _builder_2.append(_lastSegment_1);
          _builder_2.append(", ");
          Object _get_3 = this.get(c.getDataType2());
          _builder_2.append(_get_3);
          _builder_2.append(")");
          _xifexpression_2 = _builder_2;
        } else {
          CharSequence _xifexpression_3 = null;
          if (((c.getRef() != null) && (c.getRef2() != null))) {
            StringConcatenation _builder_3 = new StringConcatenation();
            _builder_3.append("fun (");
            String _lastSegment_2 = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef()).getLastSegment();
            _builder_3.append(_lastSegment_2);
            _builder_3.append(", ");
            String _lastSegment_3 = this._iQualifiedNameProvider.getFullyQualifiedName(c.getRef2()).getLastSegment();
            _builder_3.append(_lastSegment_3);
            _builder_3.append(")");
            _xifexpression_3 = _builder_3;
          }
          _xifexpression_2 = _xifexpression_3;
        }
        _xifexpression_1 = _xifexpression_2;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected Object _get(final Usage use) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this.get(use.getRef());
    _builder.append(_get);
    return _builder;
  }

  protected Object _get(final RefExpression ref) {
    StringConcatenation _builder = new StringConcatenation();
    Object _get = this.get(ref);
    _builder.append(_get);
    return _builder;
  }

  protected Object _get(final DotExpression exp) {
    StringConcatenation _builder = new StringConcatenation();
    {
      RefExpression _head = exp.getHead();
      boolean _tripleNotEquals = (_head != null);
      if (_tripleNotEquals) {
        Object _get = this.get(exp.getHead());
        _builder.append(_get);
      }
    }
    {
      Feature _tail = exp.getTail();
      boolean _tripleNotEquals_1 = (_tail != null);
      if (_tripleNotEquals_1) {
        _builder.append(".");
        String _string = this.get(exp.getTail()).toString();
        _builder.append(_string);
        {
          String _op = exp.getOp();
          boolean _tripleNotEquals_2 = (_op != null);
          if (_tripleNotEquals_2) {
            _builder.append("()");
          }
        }
      }
    }
    return _builder;
  }

  protected Object _get(final EntityRef entity) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(entity.getEntity()).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final ReferenceExpressionElement ref) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(ref.getRef()).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  protected Object _get(final OperationDeclaration ref) {
    StringConcatenation _builder = new StringConcatenation();
    String _lastSegment = this._iQualifiedNameProvider.getFullyQualifiedName(ref).getLastSegment();
    _builder.append(_lastSegment);
    return _builder;
  }

  public Object interpret(final EObject c) {
    if (c instanceof Par) {
      return _interpret((Par)c);
    } else if (c instanceof Parameter) {
      return _interpret((Parameter)c);
    } else if (c instanceof BractedExpression) {
      return _interpret((BractedExpression)c);
    } else if (c instanceof EqualityExpression) {
      return _interpret((EqualityExpression)c);
    } else if (c instanceof Factor2ExpressionRef) {
      return _interpret((Factor2ExpressionRef)c);
    } else if (c instanceof FactorExpression) {
      return _interpret((FactorExpression)c);
    } else if (c instanceof LogicalExpression) {
      return _interpret((LogicalExpression)c);
    } else if (c instanceof Not) {
      return _interpret((Not)c);
    } else if (c instanceof OperationExpression) {
      return _interpret((OperationExpression)c);
    } else if (c instanceof Ref) {
      return _interpret((Ref)c);
    } else if (c instanceof VariableRef) {
      return _interpret((VariableRef)c);
    } else if (c instanceof Type) {
      return _interpret((Type)c);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(c).toString());
    }
  }

  public Object get(final Object c) {
    if (c instanceof org.xtext.example.mobile.Class) {
      return _get((org.xtext.example.mobile.Class)c);
    } else if (c instanceof Enumeration) {
      return _get((Enumeration)c);
    } else if (c instanceof Par) {
      return _get((Par)c);
    } else if (c instanceof Parameter) {
      return _get((Parameter)c);
    } else if (c instanceof ParameterDeclaration) {
      return _get((ParameterDeclaration)c);
    } else if (c instanceof Usecase) {
      return _get((Usecase)c);
    } else if (c instanceof BoolConstant) {
      return _get((BoolConstant)c);
    } else if (c instanceof DoubleConstant) {
      return _get((DoubleConstant)c);
    } else if (c instanceof Factor2ExpressionRef) {
      return _get((Factor2ExpressionRef)c);
    } else if (c instanceof Function) {
      return _get((Function)c);
    } else if (c instanceof IntegerConstant) {
      return _get((IntegerConstant)c);
    } else if (c instanceof Map) {
      return _get((Map)c);
    } else if (c instanceof Ref) {
      return _get((Ref)c);
    } else if (c instanceof Result) {
      return _get((Result)c);
    } else if (c instanceof Sequence) {
      return _get((Sequence)c);
    } else if (c instanceof Set) {
      return _get((Set)c);
    } else if (c instanceof SignedDouble) {
      return _get((SignedDouble)c);
    } else if (c instanceof SignedINT) {
      return _get((SignedINT)c);
    } else if (c instanceof StringConstant) {
      return _get((StringConstant)c);
    } else if (c instanceof UnBoundedLoopStatement) {
      return _get((UnBoundedLoopStatement)c);
    } else if (c instanceof VariableRef) {
      return _get((VariableRef)c);
    } else if (c instanceof Attribute) {
      return _get((Attribute)c);
    } else if (c instanceof BasicExpression) {
      return _get((BasicExpression)c);
    } else if (c instanceof Classifier) {
      return _get((Classifier)c);
    } else if (c instanceof Collection) {
      return _get((Collection)c);
    } else if (c instanceof CreationStatement) {
      return _get((CreationStatement)c);
    } else if (c instanceof DotExpression) {
      return _get((DotExpression)c);
    } else if (c instanceof EntityRef) {
      return _get((EntityRef)c);
    } else if (c instanceof EnumLiteral) {
      return _get((EnumLiteral)c);
    } else if (c instanceof OperationDeclaration) {
      return _get((OperationDeclaration)c);
    } else if (c instanceof UsecaseBodyElement) {
      return _get((UsecaseBodyElement)c);
    } else if (c instanceof Datatypes) {
      return _get((Datatypes)c);
    } else if (c instanceof Expression) {
      return _get((Expression)c);
    } else if (c instanceof OCLFun) {
      return _get((OCLFun)c);
    } else if (c instanceof OCLFunction) {
      return _get((OCLFunction)c);
    } else if (c instanceof RefExpression) {
      return _get((RefExpression)c);
    } else if (c instanceof ReferenceExpressionElement) {
      return _get((ReferenceExpressionElement)c);
    } else if (c instanceof Type) {
      return _get((Type)c);
    } else if (c instanceof Usage) {
      return _get((Usage)c);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(c).toString());
    }
  }

  public Object getting(final Factor2Expression factor) {
    if (factor instanceof Factor2Expression1) {
      return _getting((Factor2Expression1)factor);
    } else if (factor instanceof Factor2Expression2) {
      return _getting((Factor2Expression2)factor);
    } else if (factor instanceof Factor2Expression3) {
      return _getting((Factor2Expression3)factor);
    } else if (factor instanceof Factor2Expression4) {
      return _getting((Factor2Expression4)factor);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(factor).toString());
    }
  }

  public Object iterpret(final Datatypes d) {
    return _iterpret(d);
  }
}
