package org.xtext.example.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.xtext.example.services.MobileGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
@SuppressWarnings("all")
public class InternalMobileParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_HEX_COLOR", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'.'", "'.*'", "'import'", "';'", "'package'", "'{'", "'}'", "'bind'", "'bindScreen'", "'to'", "'bindOperation'", "'bindProperty'", "'class'", "'extends'", "'enumeration'", "':'", "'usecase'", "'('", "','", "')'", "'attribute'", "'identity'", "'autoIdentity'", "'derived'", "'operation'", "'pre'", "'post'", "'invariant'", "'stereotype'", "'cloud'", "'persistent'", "'application'", "'entity'", "'feature'", "'CRUD'", "'create'", "'createProfile'", "'list'", "'edit'", "'delete'", "'searchBy'", "'add'", "'remove'", "'classify'", "'light'", "'temperature'", "'gyroscope'", "'accelerometer'", "'gravity'", "'step_counter'", "'circleProgressBar'", "'='", "':='", "'machineLearning:'", "'modelName:'", "'type:'", "'audio'", "'image'", "'numData'", "'sensorData'", "'input:'", "'vectorSize:'", "'*'", "'output:'", "'activity:'", "'extendBy'", "'parameter'", "'precondition'", "'::'", "'literal'", "'Sequence'", "'Set'", "'Map'", "'Function'", "'if'", "'then'", "'else'", "'endif'", "'lambda'", "'in'", "'let'", "'..'", "'->'", "'||'", "'&&'", "'=='", "'!='", "'>='", "'<='", "'>'", "'<'", "'/'", "'+'", "'-'", "'!'", "'true'", "'false'", "'result'", "'oclAsType'", "'call'", "'while'", "'do'", "'for'", "'var'", "'skip'", "'continue'", "'break'", "'execute'", "'return'", "'screen'", "'menu'", "'item'", "'radioGroup'", "'hint'", "'orientation'", "'label'", "'style'", "'check'", "'spinner'", "'textInput'", "'type'", "'textView'", "'src'", "'height'", "'width'", "'switch'", "'button'", "'scroll'", "'checkBox'", "'bar'", "'start'", "'end'", "'loadingBar'", "'horizontalBar'", "'seekBar'", "'seekBarDiscrete'", "'ratingBar'", "'fontSize'", "'textColor'", "'backgroundColor'", "'textStyle'", "'bold'", "'italic'", "'normal'", "'ref'", "'()'", "'String'", "'boolean'", "'int'", "'double'", "'float'", "'date'", "'file'", "'void'", "'pow'", "'gcd'", "'at'", "'union'", "'intersection'", "'includes'", "'excludes'", "'including'", "'excluding'", "'apply'", "'oclIsTypeOf'", "'oclIsKindOf'", "'collect'", "'select'", "'reject'", "'forAll'", "'exists'", "'exists1'", "'one'", "'size()'", "'isEmpty()'", "'notEmpty()'", "'any()'", "'log()'", "'exp()'", "'sin()'", "'cos()'", "'tan()'", "'asin()'", "'acos()'", "'atan()'", "'log10()'", "'first()'", "'last()'", "'front()'", "'tail()'", "'cosh()'", "'tanh()'", "'sinh()'", "'floor()'", "'ceil()'", "'round()'", "'abs()'", "'oclType()'", "'oclIsUndefined()'", "'oclIsInvalid()'", "'sum()'", "'prd()'", "'max()'", "'min()'", "'sqrt()'", "'cbrt()'", "'sqr()'", "'relative'", "'table'", "'info'", "'alert'", "'ifRoom'", "'never'", "'always'", "'withText'", "'vertical'", "'horizontal'", "'none'", "'textPersonName'", "'time'", "'number|numberDecimal'", "'textEmailAddress'", "'textPassword'", "'phone'", "'textMultiLine'", "'black'", "'holo_blue_dark'", "'darker_gray'", "'holo_green_dark'", "'holo_purple'", "'holo_red_dark'", "'white'", "'holo_orange_dark'"
    };
    public static final int T__144=144;
    public static final int T__143=143;
    public static final int T__146=146;
    public static final int T__50=50;
    public static final int T__145=145;
    public static final int T__140=140;
    public static final int T__142=142;
    public static final int T__141=141;
    public static final int T__59=59;
    public static final int T__55=55;
    public static final int T__56=56;
    public static final int T__57=57;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__137=137;
    public static final int T__52=52;
    public static final int T__136=136;
    public static final int T__53=53;
    public static final int T__139=139;
    public static final int T__54=54;
    public static final int T__138=138;
    public static final int T__133=133;
    public static final int T__132=132;
    public static final int T__60=60;
    public static final int T__135=135;
    public static final int T__61=61;
    public static final int T__134=134;
    public static final int RULE_ID=4;
    public static final int T__131=131;
    public static final int T__130=130;
    public static final int RULE_INT=5;
    public static final int T__66=66;
    public static final int T__67=67;
    public static final int T__129=129;
    public static final int T__68=68;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__126=126;
    public static final int T__63=63;
    public static final int T__125=125;
    public static final int T__64=64;
    public static final int T__128=128;
    public static final int T__65=65;
    public static final int T__127=127;
    public static final int T__166=166;
    public static final int T__165=165;
    public static final int T__168=168;
    public static final int T__167=167;
    public static final int T__162=162;
    public static final int T__161=161;
    public static final int T__164=164;
    public static final int T__163=163;
    public static final int T__160=160;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int T__159=159;
    public static final int T__30=30;
    public static final int T__158=158;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int T__155=155;
    public static final int T__154=154;
    public static final int T__157=157;
    public static final int T__156=156;
    public static final int T__151=151;
    public static final int T__150=150;
    public static final int T__153=153;
    public static final int T__152=152;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__148=148;
    public static final int T__41=41;
    public static final int T__147=147;
    public static final int T__42=42;
    public static final int T__43=43;
    public static final int T__149=149;
    public static final int T__100=100;
    public static final int T__221=221;
    public static final int T__220=220;
    public static final int T__102=102;
    public static final int T__223=223;
    public static final int T__101=101;
    public static final int T__222=222;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__218=218;
    public static final int T__12=12;
    public static final int T__217=217;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__219=219;
    public static final int T__214=214;
    public static final int T__213=213;
    public static final int T__216=216;
    public static final int T__215=215;
    public static final int T__210=210;
    public static final int T__212=212;
    public static final int T__211=211;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__207=207;
    public static final int T__23=23;
    public static final int T__206=206;
    public static final int T__24=24;
    public static final int T__209=209;
    public static final int T__25=25;
    public static final int T__208=208;
    public static final int T__203=203;
    public static final int T__202=202;
    public static final int T__20=20;
    public static final int T__205=205;
    public static final int T__21=21;
    public static final int T__204=204;
    public static final int T__122=122;
    public static final int T__243=243;
    public static final int T__121=121;
    public static final int T__242=242;
    public static final int T__124=124;
    public static final int T__123=123;
    public static final int T__244=244;
    public static final int T__120=120;
    public static final int T__241=241;
    public static final int T__240=240;
    public static final int RULE_SL_COMMENT=9;
    public static final int T__119=119;
    public static final int T__118=118;
    public static final int T__239=239;
    public static final int T__115=115;
    public static final int T__236=236;
    public static final int EOF=-1;
    public static final int T__114=114;
    public static final int T__235=235;
    public static final int T__117=117;
    public static final int T__238=238;
    public static final int T__116=116;
    public static final int T__237=237;
    public static final int T__111=111;
    public static final int T__232=232;
    public static final int T__110=110;
    public static final int T__231=231;
    public static final int T__113=113;
    public static final int T__234=234;
    public static final int T__112=112;
    public static final int T__233=233;
    public static final int T__230=230;
    public static final int T__108=108;
    public static final int T__229=229;
    public static final int T__107=107;
    public static final int T__228=228;
    public static final int T__109=109;
    public static final int T__104=104;
    public static final int T__225=225;
    public static final int T__103=103;
    public static final int T__224=224;
    public static final int T__106=106;
    public static final int T__227=227;
    public static final int T__105=105;
    public static final int T__226=226;
    public static final int RULE_ML_COMMENT=8;
    public static final int T__201=201;
    public static final int T__200=200;
    public static final int RULE_HEX_COLOR=7;
    public static final int T__91=91;
    public static final int T__188=188;
    public static final int T__92=92;
    public static final int T__187=187;
    public static final int T__93=93;
    public static final int T__94=94;
    public static final int T__189=189;
    public static final int T__184=184;
    public static final int T__183=183;
    public static final int T__186=186;
    public static final int T__90=90;
    public static final int T__185=185;
    public static final int T__180=180;
    public static final int T__182=182;
    public static final int T__181=181;
    public static final int T__99=99;
    public static final int T__95=95;
    public static final int T__96=96;
    public static final int T__97=97;
    public static final int T__98=98;
    public static final int T__177=177;
    public static final int T__176=176;
    public static final int T__179=179;
    public static final int T__178=178;
    public static final int T__173=173;
    public static final int T__172=172;
    public static final int T__175=175;
    public static final int T__174=174;
    public static final int T__171=171;
    public static final int T__170=170;
    public static final int T__169=169;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=6;
    public static final int T__77=77;
    public static final int T__78=78;
    public static final int T__79=79;
    public static final int T__73=73;
    public static final int T__74=74;
    public static final int T__75=75;
    public static final int T__76=76;
    public static final int T__80=80;
    public static final int T__199=199;
    public static final int T__81=81;
    public static final int T__198=198;
    public static final int T__82=82;
    public static final int T__83=83;
    public static final int T__195=195;
    public static final int T__194=194;
    public static final int RULE_WS=10;
    public static final int T__197=197;
    public static final int T__196=196;
    public static final int T__191=191;
    public static final int T__190=190;
    public static final int T__193=193;
    public static final int T__192=192;
    public static final int RULE_ANY_OTHER=11;
    public static final int T__88=88;
    public static final int T__89=89;
    public static final int T__84=84;
    public static final int T__85=85;
    public static final int T__86=86;
    public static final int T__87=87;

    // delegates
    // delegators


        public InternalMobileParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalMobileParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalMobileParser.tokenNames; }
    public String getGrammarFileName() { return "InternalMobile.g"; }



     	private MobileGrammarAccess grammarAccess;

        public InternalMobileParser(TokenStream input, MobileGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Metamodel";
       	}

       	@Override
       	protected MobileGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleMetamodel"
    // InternalMobile.g:65:1: entryRuleMetamodel returns [EObject current=null] : iv_ruleMetamodel= ruleMetamodel EOF ;
    public final EObject entryRuleMetamodel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMetamodel = null;


        try {
            // InternalMobile.g:65:50: (iv_ruleMetamodel= ruleMetamodel EOF )
            // InternalMobile.g:66:2: iv_ruleMetamodel= ruleMetamodel EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getMetamodelRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleMetamodel=ruleMetamodel();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleMetamodel; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMetamodel"


    // $ANTLR start "ruleMetamodel"
    // InternalMobile.g:72:1: ruleMetamodel returns [EObject current=null] : ( (lv_bases_0_0= ruleBase ) )* ;
    public final EObject ruleMetamodel() throws RecognitionException {
        EObject current = null;

        EObject lv_bases_0_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:78:2: ( ( (lv_bases_0_0= ruleBase ) )* )
            // InternalMobile.g:79:2: ( (lv_bases_0_0= ruleBase ) )*
            {
            // InternalMobile.g:79:2: ( (lv_bases_0_0= ruleBase ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==14||LA1_0==16) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalMobile.g:80:3: (lv_bases_0_0= ruleBase )
            	    {
            	    // InternalMobile.g:80:3: (lv_bases_0_0= ruleBase )
            	    // InternalMobile.g:81:4: lv_bases_0_0= ruleBase
            	    {
            	    if ( state.backtracking==0 ) {

            	      				newCompositeNode(grammarAccess.getMetamodelAccess().getBasesBaseParserRuleCall_0());
            	      			
            	    }
            	    pushFollow(FOLLOW_3);
            	    lv_bases_0_0=ruleBase();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				if (current==null) {
            	      					current = createModelElementForParent(grammarAccess.getMetamodelRule());
            	      				}
            	      				add(
            	      					current,
            	      					"bases",
            	      					lv_bases_0_0,
            	      					"org.xtext.example.Mobile.Base");
            	      				afterParserOrEnumRuleCall();
            	      			
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMetamodel"


    // $ANTLR start "entryRuleBase"
    // InternalMobile.g:101:1: entryRuleBase returns [EObject current=null] : iv_ruleBase= ruleBase EOF ;
    public final EObject entryRuleBase() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBase = null;


        try {
            // InternalMobile.g:101:45: (iv_ruleBase= ruleBase EOF )
            // InternalMobile.g:102:2: iv_ruleBase= ruleBase EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBaseRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBase=ruleBase();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBase; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBase"


    // $ANTLR start "ruleBase"
    // InternalMobile.g:108:1: ruleBase returns [EObject current=null] : (this_Import_0= ruleImport | this_Package_1= rulePackage ) ;
    public final EObject ruleBase() throws RecognitionException {
        EObject current = null;

        EObject this_Import_0 = null;

        EObject this_Package_1 = null;



        	enterRule();

        try {
            // InternalMobile.g:114:2: ( (this_Import_0= ruleImport | this_Package_1= rulePackage ) )
            // InternalMobile.g:115:2: (this_Import_0= ruleImport | this_Package_1= rulePackage )
            {
            // InternalMobile.g:115:2: (this_Import_0= ruleImport | this_Package_1= rulePackage )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==14) ) {
                alt2=1;
            }
            else if ( (LA2_0==16) ) {
                alt2=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalMobile.g:116:3: this_Import_0= ruleImport
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getBaseAccess().getImportParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Import_0=ruleImport();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Import_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:125:3: this_Package_1= rulePackage
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getBaseAccess().getPackageParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Package_1=rulePackage();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Package_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBase"


    // $ANTLR start "entryRuleQualifiedName"
    // InternalMobile.g:137:1: entryRuleQualifiedName returns [String current=null] : iv_ruleQualifiedName= ruleQualifiedName EOF ;
    public final String entryRuleQualifiedName() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleQualifiedName = null;


        try {
            // InternalMobile.g:137:53: (iv_ruleQualifiedName= ruleQualifiedName EOF )
            // InternalMobile.g:138:2: iv_ruleQualifiedName= ruleQualifiedName EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getQualifiedNameRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleQualifiedName=ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleQualifiedName.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleQualifiedName"


    // $ANTLR start "ruleQualifiedName"
    // InternalMobile.g:144:1: ruleQualifiedName returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* ) ;
    public final AntlrDatatypeRuleToken ruleQualifiedName() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;
        Token kw=null;
        Token this_ID_2=null;


        	enterRule();

        try {
            // InternalMobile.g:150:2: ( (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* ) )
            // InternalMobile.g:151:2: (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* )
            {
            // InternalMobile.g:151:2: (this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )* )
            // InternalMobile.g:152:3: this_ID_0= RULE_ID (kw= '.' this_ID_2= RULE_ID )*
            {
            this_ID_0=(Token)match(input,RULE_ID,FOLLOW_4); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current.merge(this_ID_0);
              		
            }
            if ( state.backtracking==0 ) {

              			newLeafNode(this_ID_0, grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_0());
              		
            }
            // InternalMobile.g:159:3: (kw= '.' this_ID_2= RULE_ID )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==12) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalMobile.g:160:4: kw= '.' this_ID_2= RULE_ID
            	    {
            	    kw=(Token)match(input,12,FOLLOW_5); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				current.merge(kw);
            	      				newLeafNode(kw, grammarAccess.getQualifiedNameAccess().getFullStopKeyword_1_0());
            	      			
            	    }
            	    this_ID_2=(Token)match(input,RULE_ID,FOLLOW_4); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				current.merge(this_ID_2);
            	      			
            	    }
            	    if ( state.backtracking==0 ) {

            	      				newLeafNode(this_ID_2, grammarAccess.getQualifiedNameAccess().getIDTerminalRuleCall_1_1());
            	      			
            	    }

            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleQualifiedName"


    // $ANTLR start "entryRuleQualifiedNameWithWildcard"
    // InternalMobile.g:177:1: entryRuleQualifiedNameWithWildcard returns [String current=null] : iv_ruleQualifiedNameWithWildcard= ruleQualifiedNameWithWildcard EOF ;
    public final String entryRuleQualifiedNameWithWildcard() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleQualifiedNameWithWildcard = null;


        try {
            // InternalMobile.g:177:65: (iv_ruleQualifiedNameWithWildcard= ruleQualifiedNameWithWildcard EOF )
            // InternalMobile.g:178:2: iv_ruleQualifiedNameWithWildcard= ruleQualifiedNameWithWildcard EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getQualifiedNameWithWildcardRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleQualifiedNameWithWildcard=ruleQualifiedNameWithWildcard();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleQualifiedNameWithWildcard.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleQualifiedNameWithWildcard"


    // $ANTLR start "ruleQualifiedNameWithWildcard"
    // InternalMobile.g:184:1: ruleQualifiedNameWithWildcard returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_QualifiedName_0= ruleQualifiedName (kw= '.*' )? ) ;
    public final AntlrDatatypeRuleToken ruleQualifiedNameWithWildcard() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        AntlrDatatypeRuleToken this_QualifiedName_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:190:2: ( (this_QualifiedName_0= ruleQualifiedName (kw= '.*' )? ) )
            // InternalMobile.g:191:2: (this_QualifiedName_0= ruleQualifiedName (kw= '.*' )? )
            {
            // InternalMobile.g:191:2: (this_QualifiedName_0= ruleQualifiedName (kw= '.*' )? )
            // InternalMobile.g:192:3: this_QualifiedName_0= ruleQualifiedName (kw= '.*' )?
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getQualifiedNameWithWildcardAccess().getQualifiedNameParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_6);
            this_QualifiedName_0=ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current.merge(this_QualifiedName_0);
              		
            }
            if ( state.backtracking==0 ) {

              			afterParserOrEnumRuleCall();
              		
            }
            // InternalMobile.g:202:3: (kw= '.*' )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==13) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalMobile.g:203:4: kw= '.*'
                    {
                    kw=(Token)match(input,13,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current.merge(kw);
                      				newLeafNode(kw, grammarAccess.getQualifiedNameWithWildcardAccess().getFullStopAsteriskKeyword_1());
                      			
                    }

                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleQualifiedNameWithWildcard"


    // $ANTLR start "entryRuleImport"
    // InternalMobile.g:213:1: entryRuleImport returns [EObject current=null] : iv_ruleImport= ruleImport EOF ;
    public final EObject entryRuleImport() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleImport = null;


        try {
            // InternalMobile.g:213:47: (iv_ruleImport= ruleImport EOF )
            // InternalMobile.g:214:2: iv_ruleImport= ruleImport EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getImportRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleImport=ruleImport();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleImport; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleImport"


    // $ANTLR start "ruleImport"
    // InternalMobile.g:220:1: ruleImport returns [EObject current=null] : (otherlv_0= 'import' ( (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard ) ) otherlv_2= ';' ) ;
    public final EObject ruleImport() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_importedNamespace_1_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:226:2: ( (otherlv_0= 'import' ( (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard ) ) otherlv_2= ';' ) )
            // InternalMobile.g:227:2: (otherlv_0= 'import' ( (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard ) ) otherlv_2= ';' )
            {
            // InternalMobile.g:227:2: (otherlv_0= 'import' ( (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard ) ) otherlv_2= ';' )
            // InternalMobile.g:228:3: otherlv_0= 'import' ( (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,14,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getImportAccess().getImportKeyword_0());
              		
            }
            // InternalMobile.g:232:3: ( (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard ) )
            // InternalMobile.g:233:4: (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard )
            {
            // InternalMobile.g:233:4: (lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard )
            // InternalMobile.g:234:5: lv_importedNamespace_1_0= ruleQualifiedNameWithWildcard
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getImportAccess().getImportedNamespaceQualifiedNameWithWildcardParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_7);
            lv_importedNamespace_1_0=ruleQualifiedNameWithWildcard();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getImportRule());
              					}
              					set(
              						current,
              						"importedNamespace",
              						lv_importedNamespace_1_0,
              						"org.xtext.example.Mobile.QualifiedNameWithWildcard");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getImportAccess().getSemicolonKeyword_2());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleImport"


    // $ANTLR start "entryRulePackage"
    // InternalMobile.g:259:1: entryRulePackage returns [EObject current=null] : iv_rulePackage= rulePackage EOF ;
    public final EObject entryRulePackage() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePackage = null;


        try {
            // InternalMobile.g:259:48: (iv_rulePackage= rulePackage EOF )
            // InternalMobile.g:260:2: iv_rulePackage= rulePackage EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getPackageRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_rulePackage=rulePackage();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_rulePackage; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePackage"


    // $ANTLR start "rulePackage"
    // InternalMobile.g:266:1: rulePackage returns [EObject current=null] : (otherlv_0= 'package' ( (lv_name_1_0= ruleQualifiedName ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' ) ;
    public final EObject rulePackage() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        AntlrDatatypeRuleToken lv_name_1_0 = null;

        EObject lv_elements_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:272:2: ( (otherlv_0= 'package' ( (lv_name_1_0= ruleQualifiedName ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' ) )
            // InternalMobile.g:273:2: (otherlv_0= 'package' ( (lv_name_1_0= ruleQualifiedName ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' )
            {
            // InternalMobile.g:273:2: (otherlv_0= 'package' ( (lv_name_1_0= ruleQualifiedName ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}' )
            // InternalMobile.g:274:3: otherlv_0= 'package' ( (lv_name_1_0= ruleQualifiedName ) ) otherlv_2= '{' ( (lv_elements_3_0= ruleElement ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,16,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getPackageAccess().getPackageKeyword_0());
              		
            }
            // InternalMobile.g:278:3: ( (lv_name_1_0= ruleQualifiedName ) )
            // InternalMobile.g:279:4: (lv_name_1_0= ruleQualifiedName )
            {
            // InternalMobile.g:279:4: (lv_name_1_0= ruleQualifiedName )
            // InternalMobile.g:280:5: lv_name_1_0= ruleQualifiedName
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getPackageAccess().getNameQualifiedNameParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_8);
            lv_name_1_0=ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getPackageRule());
              					}
              					set(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.xtext.example.Mobile.QualifiedName");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_9); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getPackageAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:301:3: ( (lv_elements_3_0= ruleElement ) )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==19||LA5_0==24||LA5_0==26||LA5_0==28||(LA5_0>=121 && LA5_0<=122)) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalMobile.g:302:4: (lv_elements_3_0= ruleElement )
            	    {
            	    // InternalMobile.g:302:4: (lv_elements_3_0= ruleElement )
            	    // InternalMobile.g:303:5: lv_elements_3_0= ruleElement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getPackageAccess().getElementsElementParserRuleCall_3_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_9);
            	    lv_elements_3_0=ruleElement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getPackageRule());
            	      					}
            	      					add(
            	      						current,
            	      						"elements",
            	      						lv_elements_3_0,
            	      						"org.xtext.example.Mobile.Element");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

            otherlv_4=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getPackageAccess().getRightCurlyBracketKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePackage"


    // $ANTLR start "entryRuleElement"
    // InternalMobile.g:328:1: entryRuleElement returns [EObject current=null] : iv_ruleElement= ruleElement EOF ;
    public final EObject entryRuleElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleElement = null;


        try {
            // InternalMobile.g:328:48: (iv_ruleElement= ruleElement EOF )
            // InternalMobile.g:329:2: iv_ruleElement= ruleElement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getElementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleElement=ruleElement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleElement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleElement"


    // $ANTLR start "ruleElement"
    // InternalMobile.g:335:1: ruleElement returns [EObject current=null] : (this_Classifier_0= ruleClassifier | this_UserInterface_1= ruleUserInterface | this_Binding_2= ruleBinding ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_Classifier_0 = null;

        EObject this_UserInterface_1 = null;

        EObject this_Binding_2 = null;



        	enterRule();

        try {
            // InternalMobile.g:341:2: ( (this_Classifier_0= ruleClassifier | this_UserInterface_1= ruleUserInterface | this_Binding_2= ruleBinding ) )
            // InternalMobile.g:342:2: (this_Classifier_0= ruleClassifier | this_UserInterface_1= ruleUserInterface | this_Binding_2= ruleBinding )
            {
            // InternalMobile.g:342:2: (this_Classifier_0= ruleClassifier | this_UserInterface_1= ruleUserInterface | this_Binding_2= ruleBinding )
            int alt6=3;
            switch ( input.LA(1) ) {
            case 24:
            case 26:
            case 28:
                {
                alt6=1;
                }
                break;
            case 121:
            case 122:
                {
                alt6=2;
                }
                break;
            case 19:
                {
                alt6=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalMobile.g:343:3: this_Classifier_0= ruleClassifier
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getElementAccess().getClassifierParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Classifier_0=ruleClassifier();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Classifier_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:352:3: this_UserInterface_1= ruleUserInterface
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getElementAccess().getUserInterfaceParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_UserInterface_1=ruleUserInterface();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_UserInterface_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:361:3: this_Binding_2= ruleBinding
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getElementAccess().getBindingParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Binding_2=ruleBinding();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Binding_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleElement"


    // $ANTLR start "entryRuleClassifier"
    // InternalMobile.g:373:1: entryRuleClassifier returns [EObject current=null] : iv_ruleClassifier= ruleClassifier EOF ;
    public final EObject entryRuleClassifier() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassifier = null;


        try {
            // InternalMobile.g:373:51: (iv_ruleClassifier= ruleClassifier EOF )
            // InternalMobile.g:374:2: iv_ruleClassifier= ruleClassifier EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getClassifierRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleClassifier=ruleClassifier();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleClassifier; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassifier"


    // $ANTLR start "ruleClassifier"
    // InternalMobile.g:380:1: ruleClassifier returns [EObject current=null] : (this_Class_0= ruleClass | this_Enumeration_1= ruleEnumeration | this_Usecase_2= ruleUsecase ) ;
    public final EObject ruleClassifier() throws RecognitionException {
        EObject current = null;

        EObject this_Class_0 = null;

        EObject this_Enumeration_1 = null;

        EObject this_Usecase_2 = null;



        	enterRule();

        try {
            // InternalMobile.g:386:2: ( (this_Class_0= ruleClass | this_Enumeration_1= ruleEnumeration | this_Usecase_2= ruleUsecase ) )
            // InternalMobile.g:387:2: (this_Class_0= ruleClass | this_Enumeration_1= ruleEnumeration | this_Usecase_2= ruleUsecase )
            {
            // InternalMobile.g:387:2: (this_Class_0= ruleClass | this_Enumeration_1= ruleEnumeration | this_Usecase_2= ruleUsecase )
            int alt7=3;
            switch ( input.LA(1) ) {
            case 24:
                {
                alt7=1;
                }
                break;
            case 26:
                {
                alt7=2;
                }
                break;
            case 28:
                {
                alt7=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }

            switch (alt7) {
                case 1 :
                    // InternalMobile.g:388:3: this_Class_0= ruleClass
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassifierAccess().getClassParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Class_0=ruleClass();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Class_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:397:3: this_Enumeration_1= ruleEnumeration
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassifierAccess().getEnumerationParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Enumeration_1=ruleEnumeration();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Enumeration_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:406:3: this_Usecase_2= ruleUsecase
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassifierAccess().getUsecaseParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Usecase_2=ruleUsecase();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Usecase_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassifier"


    // $ANTLR start "entryRuleUserInterface"
    // InternalMobile.g:418:1: entryRuleUserInterface returns [EObject current=null] : iv_ruleUserInterface= ruleUserInterface EOF ;
    public final EObject entryRuleUserInterface() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUserInterface = null;


        try {
            // InternalMobile.g:418:54: (iv_ruleUserInterface= ruleUserInterface EOF )
            // InternalMobile.g:419:2: iv_ruleUserInterface= ruleUserInterface EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUserInterfaceRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUserInterface=ruleUserInterface();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUserInterface; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUserInterface"


    // $ANTLR start "ruleUserInterface"
    // InternalMobile.g:425:1: ruleUserInterface returns [EObject current=null] : (this_Screen_0= ruleScreen | this_Menu_1= ruleMenu ) ;
    public final EObject ruleUserInterface() throws RecognitionException {
        EObject current = null;

        EObject this_Screen_0 = null;

        EObject this_Menu_1 = null;



        	enterRule();

        try {
            // InternalMobile.g:431:2: ( (this_Screen_0= ruleScreen | this_Menu_1= ruleMenu ) )
            // InternalMobile.g:432:2: (this_Screen_0= ruleScreen | this_Menu_1= ruleMenu )
            {
            // InternalMobile.g:432:2: (this_Screen_0= ruleScreen | this_Menu_1= ruleMenu )
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==121) ) {
                alt8=1;
            }
            else if ( (LA8_0==122) ) {
                alt8=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }
            switch (alt8) {
                case 1 :
                    // InternalMobile.g:433:3: this_Screen_0= ruleScreen
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUserInterfaceAccess().getScreenParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Screen_0=ruleScreen();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Screen_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:442:3: this_Menu_1= ruleMenu
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUserInterfaceAccess().getMenuParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Menu_1=ruleMenu();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Menu_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUserInterface"


    // $ANTLR start "entryRuleBinding"
    // InternalMobile.g:454:1: entryRuleBinding returns [EObject current=null] : iv_ruleBinding= ruleBinding EOF ;
    public final EObject entryRuleBinding() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBinding = null;


        try {
            // InternalMobile.g:454:48: (iv_ruleBinding= ruleBinding EOF )
            // InternalMobile.g:455:2: iv_ruleBinding= ruleBinding EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBindingRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBinding=ruleBinding();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBinding; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBinding"


    // $ANTLR start "ruleBinding"
    // InternalMobile.g:461:1: ruleBinding returns [EObject current=null] : ( () otherlv_1= 'bind' otherlv_2= '{' ( (lv_binds_3_0= ruleBind ) )* otherlv_4= '}' ) ;
    public final EObject ruleBinding() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_binds_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:467:2: ( ( () otherlv_1= 'bind' otherlv_2= '{' ( (lv_binds_3_0= ruleBind ) )* otherlv_4= '}' ) )
            // InternalMobile.g:468:2: ( () otherlv_1= 'bind' otherlv_2= '{' ( (lv_binds_3_0= ruleBind ) )* otherlv_4= '}' )
            {
            // InternalMobile.g:468:2: ( () otherlv_1= 'bind' otherlv_2= '{' ( (lv_binds_3_0= ruleBind ) )* otherlv_4= '}' )
            // InternalMobile.g:469:3: () otherlv_1= 'bind' otherlv_2= '{' ( (lv_binds_3_0= ruleBind ) )* otherlv_4= '}'
            {
            // InternalMobile.g:469:3: ()
            // InternalMobile.g:470:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getBindingAccess().getBindingAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,19,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getBindingAccess().getBindKeyword_1());
              		
            }
            otherlv_2=(Token)match(input,17,FOLLOW_10); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBindingAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:484:3: ( (lv_binds_3_0= ruleBind ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( (LA9_0==20||(LA9_0>=22 && LA9_0<=23)) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalMobile.g:485:4: (lv_binds_3_0= ruleBind )
            	    {
            	    // InternalMobile.g:485:4: (lv_binds_3_0= ruleBind )
            	    // InternalMobile.g:486:5: lv_binds_3_0= ruleBind
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getBindingAccess().getBindsBindParserRuleCall_3_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_10);
            	    lv_binds_3_0=ruleBind();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getBindingRule());
            	      					}
            	      					add(
            	      						current,
            	      						"binds",
            	      						lv_binds_3_0,
            	      						"org.xtext.example.Mobile.Bind");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_4=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getBindingAccess().getRightCurlyBracketKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBinding"


    // $ANTLR start "entryRuleBind"
    // InternalMobile.g:511:1: entryRuleBind returns [EObject current=null] : iv_ruleBind= ruleBind EOF ;
    public final EObject entryRuleBind() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBind = null;


        try {
            // InternalMobile.g:511:45: (iv_ruleBind= ruleBind EOF )
            // InternalMobile.g:512:2: iv_ruleBind= ruleBind EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBindRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBind=ruleBind();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBind; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBind"


    // $ANTLR start "ruleBind"
    // InternalMobile.g:518:1: ruleBind returns [EObject current=null] : (this_BindScreen_0= ruleBindScreen | this_BindOperation_1= ruleBindOperation | this_BindProperty_2= ruleBindProperty ) ;
    public final EObject ruleBind() throws RecognitionException {
        EObject current = null;

        EObject this_BindScreen_0 = null;

        EObject this_BindOperation_1 = null;

        EObject this_BindProperty_2 = null;



        	enterRule();

        try {
            // InternalMobile.g:524:2: ( (this_BindScreen_0= ruleBindScreen | this_BindOperation_1= ruleBindOperation | this_BindProperty_2= ruleBindProperty ) )
            // InternalMobile.g:525:2: (this_BindScreen_0= ruleBindScreen | this_BindOperation_1= ruleBindOperation | this_BindProperty_2= ruleBindProperty )
            {
            // InternalMobile.g:525:2: (this_BindScreen_0= ruleBindScreen | this_BindOperation_1= ruleBindOperation | this_BindProperty_2= ruleBindProperty )
            int alt10=3;
            switch ( input.LA(1) ) {
            case 20:
                {
                alt10=1;
                }
                break;
            case 22:
                {
                alt10=2;
                }
                break;
            case 23:
                {
                alt10=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }

            switch (alt10) {
                case 1 :
                    // InternalMobile.g:526:3: this_BindScreen_0= ruleBindScreen
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getBindAccess().getBindScreenParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BindScreen_0=ruleBindScreen();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BindScreen_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:535:3: this_BindOperation_1= ruleBindOperation
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getBindAccess().getBindOperationParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BindOperation_1=ruleBindOperation();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BindOperation_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:544:3: this_BindProperty_2= ruleBindProperty
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getBindAccess().getBindPropertyParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BindProperty_2=ruleBindProperty();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BindProperty_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBind"


    // $ANTLR start "entryRuleBindScreen"
    // InternalMobile.g:556:1: entryRuleBindScreen returns [EObject current=null] : iv_ruleBindScreen= ruleBindScreen EOF ;
    public final EObject entryRuleBindScreen() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBindScreen = null;


        try {
            // InternalMobile.g:556:51: (iv_ruleBindScreen= ruleBindScreen EOF )
            // InternalMobile.g:557:2: iv_ruleBindScreen= ruleBindScreen EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBindScreenRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBindScreen=ruleBindScreen();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBindScreen; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBindScreen"


    // $ANTLR start "ruleBindScreen"
    // InternalMobile.g:563:1: ruleBindScreen returns [EObject current=null] : (otherlv_0= 'bindScreen' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) otherlv_4= ';' ) ;
    public final EObject ruleBindScreen() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalMobile.g:569:2: ( (otherlv_0= 'bindScreen' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) otherlv_4= ';' ) )
            // InternalMobile.g:570:2: (otherlv_0= 'bindScreen' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) otherlv_4= ';' )
            {
            // InternalMobile.g:570:2: (otherlv_0= 'bindScreen' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) otherlv_4= ';' )
            // InternalMobile.g:571:3: otherlv_0= 'bindScreen' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) otherlv_4= ';'
            {
            otherlv_0=(Token)match(input,20,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getBindScreenAccess().getBindScreenKeyword_0());
              		
            }
            // InternalMobile.g:575:3: ( ( ruleQualifiedName ) )
            // InternalMobile.g:576:4: ( ruleQualifiedName )
            {
            // InternalMobile.g:576:4: ( ruleQualifiedName )
            // InternalMobile.g:577:5: ruleQualifiedName
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBindScreenRule());
              					}
              				
            }
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBindScreenAccess().getScreenScreenCrossReference_1_0());
              				
            }
            pushFollow(FOLLOW_11);
            ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,21,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBindScreenAccess().getToKeyword_2());
              		
            }
            // InternalMobile.g:595:3: ( (otherlv_3= RULE_ID ) )
            // InternalMobile.g:596:4: (otherlv_3= RULE_ID )
            {
            // InternalMobile.g:596:4: (otherlv_3= RULE_ID )
            // InternalMobile.g:597:5: otherlv_3= RULE_ID
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBindScreenRule());
              					}
              				
            }
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(otherlv_3, grammarAccess.getBindScreenAccess().getClassClassCrossReference_3_0());
              				
            }

            }


            }

            otherlv_4=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getBindScreenAccess().getSemicolonKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBindScreen"


    // $ANTLR start "entryRuleBindOperation"
    // InternalMobile.g:616:1: entryRuleBindOperation returns [EObject current=null] : iv_ruleBindOperation= ruleBindOperation EOF ;
    public final EObject entryRuleBindOperation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBindOperation = null;


        try {
            // InternalMobile.g:616:54: (iv_ruleBindOperation= ruleBindOperation EOF )
            // InternalMobile.g:617:2: iv_ruleBindOperation= ruleBindOperation EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBindOperationRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBindOperation=ruleBindOperation();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBindOperation; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBindOperation"


    // $ANTLR start "ruleBindOperation"
    // InternalMobile.g:623:1: ruleBindOperation returns [EObject current=null] : (otherlv_0= 'bindOperation' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' ) ;
    public final EObject ruleBindOperation() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalMobile.g:629:2: ( (otherlv_0= 'bindOperation' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' ) )
            // InternalMobile.g:630:2: (otherlv_0= 'bindOperation' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' )
            {
            // InternalMobile.g:630:2: (otherlv_0= 'bindOperation' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' )
            // InternalMobile.g:631:3: otherlv_0= 'bindOperation' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';'
            {
            otherlv_0=(Token)match(input,22,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getBindOperationAccess().getBindOperationKeyword_0());
              		
            }
            // InternalMobile.g:635:3: ( ( ruleQualifiedName ) )
            // InternalMobile.g:636:4: ( ruleQualifiedName )
            {
            // InternalMobile.g:636:4: ( ruleQualifiedName )
            // InternalMobile.g:637:5: ruleQualifiedName
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBindOperationRule());
              					}
              				
            }
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBindOperationAccess().getButtonButtonCrossReference_1_0());
              				
            }
            pushFollow(FOLLOW_11);
            ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,21,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBindOperationAccess().getToKeyword_2());
              		
            }
            // InternalMobile.g:655:3: ( ( ruleQualifiedName ) )
            // InternalMobile.g:656:4: ( ruleQualifiedName )
            {
            // InternalMobile.g:656:4: ( ruleQualifiedName )
            // InternalMobile.g:657:5: ruleQualifiedName
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBindOperationRule());
              					}
              				
            }
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBindOperationAccess().getOperationUsecaseCrossReference_3_0());
              				
            }
            pushFollow(FOLLOW_7);
            ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getBindOperationAccess().getSemicolonKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBindOperation"


    // $ANTLR start "entryRuleBindProperty"
    // InternalMobile.g:679:1: entryRuleBindProperty returns [EObject current=null] : iv_ruleBindProperty= ruleBindProperty EOF ;
    public final EObject entryRuleBindProperty() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBindProperty = null;


        try {
            // InternalMobile.g:679:53: (iv_ruleBindProperty= ruleBindProperty EOF )
            // InternalMobile.g:680:2: iv_ruleBindProperty= ruleBindProperty EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBindPropertyRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBindProperty=ruleBindProperty();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBindProperty; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBindProperty"


    // $ANTLR start "ruleBindProperty"
    // InternalMobile.g:686:1: ruleBindProperty returns [EObject current=null] : (otherlv_0= 'bindProperty' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' ) ;
    public final EObject ruleBindProperty() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalMobile.g:692:2: ( (otherlv_0= 'bindProperty' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' ) )
            // InternalMobile.g:693:2: (otherlv_0= 'bindProperty' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' )
            {
            // InternalMobile.g:693:2: (otherlv_0= 'bindProperty' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';' )
            // InternalMobile.g:694:3: otherlv_0= 'bindProperty' ( ( ruleQualifiedName ) ) otherlv_2= 'to' ( ( ruleQualifiedName ) ) otherlv_4= ';'
            {
            otherlv_0=(Token)match(input,23,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getBindPropertyAccess().getBindPropertyKeyword_0());
              		
            }
            // InternalMobile.g:698:3: ( ( ruleQualifiedName ) )
            // InternalMobile.g:699:4: ( ruleQualifiedName )
            {
            // InternalMobile.g:699:4: ( ruleQualifiedName )
            // InternalMobile.g:700:5: ruleQualifiedName
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBindPropertyRule());
              					}
              				
            }
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBindPropertyAccess().getViewGUIElementViewGUIElementCrossReference_1_0());
              				
            }
            pushFollow(FOLLOW_11);
            ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,21,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBindPropertyAccess().getToKeyword_2());
              		
            }
            // InternalMobile.g:718:3: ( ( ruleQualifiedName ) )
            // InternalMobile.g:719:4: ( ruleQualifiedName )
            {
            // InternalMobile.g:719:4: ( ruleQualifiedName )
            // InternalMobile.g:720:5: ruleQualifiedName
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBindPropertyRule());
              					}
              				
            }
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBindPropertyAccess().getPropertyParameterCrossReference_3_0());
              				
            }
            pushFollow(FOLLOW_7);
            ruleQualifiedName();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getBindPropertyAccess().getSemicolonKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBindProperty"


    // $ANTLR start "entryRuleClass"
    // InternalMobile.g:742:1: entryRuleClass returns [EObject current=null] : iv_ruleClass= ruleClass EOF ;
    public final EObject entryRuleClass() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClass = null;


        try {
            // InternalMobile.g:742:46: (iv_ruleClass= ruleClass EOF )
            // InternalMobile.g:743:2: iv_ruleClass= ruleClass EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getClassRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleClass=ruleClass();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleClass; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClass"


    // $ANTLR start "ruleClass"
    // InternalMobile.g:749:1: ruleClass returns [EObject current=null] : (otherlv_0= 'class' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) ) )? otherlv_4= '{' ( (lv_classBodyElement_5_0= ruleClassBodyElement ) )* otherlv_6= '}' ) ;
    public final EObject ruleClass() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        EObject lv_classBodyElement_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:755:2: ( (otherlv_0= 'class' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) ) )? otherlv_4= '{' ( (lv_classBodyElement_5_0= ruleClassBodyElement ) )* otherlv_6= '}' ) )
            // InternalMobile.g:756:2: (otherlv_0= 'class' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) ) )? otherlv_4= '{' ( (lv_classBodyElement_5_0= ruleClassBodyElement ) )* otherlv_6= '}' )
            {
            // InternalMobile.g:756:2: (otherlv_0= 'class' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) ) )? otherlv_4= '{' ( (lv_classBodyElement_5_0= ruleClassBodyElement ) )* otherlv_6= '}' )
            // InternalMobile.g:757:3: otherlv_0= 'class' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) ) )? otherlv_4= '{' ( (lv_classBodyElement_5_0= ruleClassBodyElement ) )* otherlv_6= '}'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getClassAccess().getClassKeyword_0());
              		
            }
            // InternalMobile.g:761:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:762:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:762:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:763:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getClassAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getClassRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            // InternalMobile.g:779:3: (otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==25) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalMobile.g:780:4: otherlv_2= 'extends' ( (otherlv_3= RULE_ID ) )
                    {
                    otherlv_2=(Token)match(input,25,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getClassAccess().getExtendsKeyword_2_0());
                      			
                    }
                    // InternalMobile.g:784:4: ( (otherlv_3= RULE_ID ) )
                    // InternalMobile.g:785:5: (otherlv_3= RULE_ID )
                    {
                    // InternalMobile.g:785:5: (otherlv_3= RULE_ID )
                    // InternalMobile.g:786:6: otherlv_3= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getClassRule());
                      						}
                      					
                    }
                    otherlv_3=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_3, grammarAccess.getClassAccess().getSupertypesClassCrossReference_2_1_0());
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_4=(Token)match(input,17,FOLLOW_13); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getClassAccess().getLeftCurlyBracketKeyword_3());
              		
            }
            // InternalMobile.g:802:3: ( (lv_classBodyElement_5_0= ruleClassBodyElement ) )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( (LA12_0==32||LA12_0==36||(LA12_0>=39 && LA12_0<=40)) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // InternalMobile.g:803:4: (lv_classBodyElement_5_0= ruleClassBodyElement )
            	    {
            	    // InternalMobile.g:803:4: (lv_classBodyElement_5_0= ruleClassBodyElement )
            	    // InternalMobile.g:804:5: lv_classBodyElement_5_0= ruleClassBodyElement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getClassAccess().getClassBodyElementClassBodyElementParserRuleCall_4_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_13);
            	    lv_classBodyElement_5_0=ruleClassBodyElement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getClassRule());
            	      					}
            	      					add(
            	      						current,
            	      						"classBodyElement",
            	      						lv_classBodyElement_5_0,
            	      						"org.xtext.example.Mobile.ClassBodyElement");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);

            otherlv_6=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_6, grammarAccess.getClassAccess().getRightCurlyBracketKeyword_5());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClass"


    // $ANTLR start "entryRuleEnumeration"
    // InternalMobile.g:829:1: entryRuleEnumeration returns [EObject current=null] : iv_ruleEnumeration= ruleEnumeration EOF ;
    public final EObject entryRuleEnumeration() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEnumeration = null;


        try {
            // InternalMobile.g:829:52: (iv_ruleEnumeration= ruleEnumeration EOF )
            // InternalMobile.g:830:2: iv_ruleEnumeration= ruleEnumeration EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEnumerationRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEnumeration=ruleEnumeration();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEnumeration; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnumeration"


    // $ANTLR start "ruleEnumeration"
    // InternalMobile.g:836:1: ruleEnumeration returns [EObject current=null] : (otherlv_0= 'enumeration' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )? otherlv_4= '{' ( (lv_literals_5_0= ruleEnumLiteral ) )* otherlv_6= '}' ) ;
    public final EObject ruleEnumeration() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        EObject lv_type_3_0 = null;

        EObject lv_literals_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:842:2: ( (otherlv_0= 'enumeration' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )? otherlv_4= '{' ( (lv_literals_5_0= ruleEnumLiteral ) )* otherlv_6= '}' ) )
            // InternalMobile.g:843:2: (otherlv_0= 'enumeration' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )? otherlv_4= '{' ( (lv_literals_5_0= ruleEnumLiteral ) )* otherlv_6= '}' )
            {
            // InternalMobile.g:843:2: (otherlv_0= 'enumeration' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )? otherlv_4= '{' ( (lv_literals_5_0= ruleEnumLiteral ) )* otherlv_6= '}' )
            // InternalMobile.g:844:3: otherlv_0= 'enumeration' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )? otherlv_4= '{' ( (lv_literals_5_0= ruleEnumLiteral ) )* otherlv_6= '}'
            {
            otherlv_0=(Token)match(input,26,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getEnumerationAccess().getEnumerationKeyword_0());
              		
            }
            // InternalMobile.g:848:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:849:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:849:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:850:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_14); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getEnumerationAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getEnumerationRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            // InternalMobile.g:866:3: (otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==27) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalMobile.g:867:4: otherlv_2= ':' ( (lv_type_3_0= ruleType ) )
                    {
                    otherlv_2=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getEnumerationAccess().getColonKeyword_2_0());
                      			
                    }
                    // InternalMobile.g:871:4: ( (lv_type_3_0= ruleType ) )
                    // InternalMobile.g:872:5: (lv_type_3_0= ruleType )
                    {
                    // InternalMobile.g:872:5: (lv_type_3_0= ruleType )
                    // InternalMobile.g:873:6: lv_type_3_0= ruleType
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getEnumerationAccess().getTypeTypeParserRuleCall_2_1_0());
                      					
                    }
                    pushFollow(FOLLOW_8);
                    lv_type_3_0=ruleType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getEnumerationRule());
                      						}
                      						set(
                      							current,
                      							"type",
                      							lv_type_3_0,
                      							"org.xtext.example.Mobile.Type");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_4=(Token)match(input,17,FOLLOW_16); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getEnumerationAccess().getLeftCurlyBracketKeyword_3());
              		
            }
            // InternalMobile.g:895:3: ( (lv_literals_5_0= ruleEnumLiteral ) )*
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==81) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalMobile.g:896:4: (lv_literals_5_0= ruleEnumLiteral )
            	    {
            	    // InternalMobile.g:896:4: (lv_literals_5_0= ruleEnumLiteral )
            	    // InternalMobile.g:897:5: lv_literals_5_0= ruleEnumLiteral
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getEnumerationAccess().getLiteralsEnumLiteralParserRuleCall_4_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_16);
            	    lv_literals_5_0=ruleEnumLiteral();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getEnumerationRule());
            	      					}
            	      					add(
            	      						current,
            	      						"literals",
            	      						lv_literals_5_0,
            	      						"org.xtext.example.Mobile.EnumLiteral");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop14;
                }
            } while (true);

            otherlv_6=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_6, grammarAccess.getEnumerationAccess().getRightCurlyBracketKeyword_5());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnumeration"


    // $ANTLR start "entryRuleUsecase"
    // InternalMobile.g:922:1: entryRuleUsecase returns [EObject current=null] : iv_ruleUsecase= ruleUsecase EOF ;
    public final EObject entryRuleUsecase() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUsecase = null;


        try {
            // InternalMobile.g:922:48: (iv_ruleUsecase= ruleUsecase EOF )
            // InternalMobile.g:923:2: iv_ruleUsecase= ruleUsecase EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUsecaseRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUsecase=ruleUsecase();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUsecase; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUsecase"


    // $ANTLR start "ruleUsecase"
    // InternalMobile.g:929:1: ruleUsecase returns [EObject current=null] : (otherlv_0= 'usecase' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' )? (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) ) otherlv_9= '{' ( (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement ) )* otherlv_11= '}' ) ;
    public final EObject ruleUsecase() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        EObject lv_params_3_0 = null;

        EObject lv_params_5_0 = null;

        EObject lv_type_8_0 = null;

        EObject lv_usecaseBodyElement_10_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:935:2: ( (otherlv_0= 'usecase' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' )? (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) ) otherlv_9= '{' ( (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement ) )* otherlv_11= '}' ) )
            // InternalMobile.g:936:2: (otherlv_0= 'usecase' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' )? (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) ) otherlv_9= '{' ( (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement ) )* otherlv_11= '}' )
            {
            // InternalMobile.g:936:2: (otherlv_0= 'usecase' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' )? (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) ) otherlv_9= '{' ( (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement ) )* otherlv_11= '}' )
            // InternalMobile.g:937:3: otherlv_0= 'usecase' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' )? (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) ) otherlv_9= '{' ( (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement ) )* otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,28,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getUsecaseAccess().getUsecaseKeyword_0());
              		
            }
            // InternalMobile.g:941:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:942:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:942:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:943:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_17); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getUsecaseAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getUsecaseRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            // InternalMobile.g:959:3: (otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==29) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalMobile.g:960:4: otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')'
                    {
                    otherlv_2=(Token)match(input,29,FOLLOW_18); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getUsecaseAccess().getLeftParenthesisKeyword_2_0());
                      			
                    }
                    // InternalMobile.g:964:4: ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )?
                    int alt16=2;
                    int LA16_0 = input.LA(1);

                    if ( (LA16_0==RULE_ID) ) {
                        alt16=1;
                    }
                    switch (alt16) {
                        case 1 :
                            // InternalMobile.g:965:5: ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )*
                            {
                            // InternalMobile.g:965:5: ( (lv_params_3_0= ruleParameterDeclaration ) )
                            // InternalMobile.g:966:6: (lv_params_3_0= ruleParameterDeclaration )
                            {
                            // InternalMobile.g:966:6: (lv_params_3_0= ruleParameterDeclaration )
                            // InternalMobile.g:967:7: lv_params_3_0= ruleParameterDeclaration
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getUsecaseAccess().getParamsParameterDeclarationParserRuleCall_2_1_0_0());
                              						
                            }
                            pushFollow(FOLLOW_19);
                            lv_params_3_0=ruleParameterDeclaration();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getUsecaseRule());
                              							}
                              							add(
                              								current,
                              								"params",
                              								lv_params_3_0,
                              								"org.xtext.example.Mobile.ParameterDeclaration");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }

                            // InternalMobile.g:984:5: (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )*
                            loop15:
                            do {
                                int alt15=2;
                                int LA15_0 = input.LA(1);

                                if ( (LA15_0==30) ) {
                                    alt15=1;
                                }


                                switch (alt15) {
                            	case 1 :
                            	    // InternalMobile.g:985:6: otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) )
                            	    {
                            	    otherlv_4=(Token)match(input,30,FOLLOW_5); if (state.failed) return current;
                            	    if ( state.backtracking==0 ) {

                            	      						newLeafNode(otherlv_4, grammarAccess.getUsecaseAccess().getCommaKeyword_2_1_1_0());
                            	      					
                            	    }
                            	    // InternalMobile.g:989:6: ( (lv_params_5_0= ruleParameterDeclaration ) )
                            	    // InternalMobile.g:990:7: (lv_params_5_0= ruleParameterDeclaration )
                            	    {
                            	    // InternalMobile.g:990:7: (lv_params_5_0= ruleParameterDeclaration )
                            	    // InternalMobile.g:991:8: lv_params_5_0= ruleParameterDeclaration
                            	    {
                            	    if ( state.backtracking==0 ) {

                            	      								newCompositeNode(grammarAccess.getUsecaseAccess().getParamsParameterDeclarationParserRuleCall_2_1_1_1_0());
                            	      							
                            	    }
                            	    pushFollow(FOLLOW_19);
                            	    lv_params_5_0=ruleParameterDeclaration();

                            	    state._fsp--;
                            	    if (state.failed) return current;
                            	    if ( state.backtracking==0 ) {

                            	      								if (current==null) {
                            	      									current = createModelElementForParent(grammarAccess.getUsecaseRule());
                            	      								}
                            	      								add(
                            	      									current,
                            	      									"params",
                            	      									lv_params_5_0,
                            	      									"org.xtext.example.Mobile.ParameterDeclaration");
                            	      								afterParserOrEnumRuleCall();
                            	      							
                            	    }

                            	    }


                            	    }


                            	    }
                            	    break;

                            	default :
                            	    break loop15;
                                }
                            } while (true);


                            }
                            break;

                    }

                    otherlv_6=(Token)match(input,31,FOLLOW_20); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_6, grammarAccess.getUsecaseAccess().getRightParenthesisKeyword_2_2());
                      			
                    }

                    }
                    break;

            }

            // InternalMobile.g:1015:3: (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )
            // InternalMobile.g:1016:4: otherlv_7= ':' ( (lv_type_8_0= ruleType ) )
            {
            otherlv_7=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				newLeafNode(otherlv_7, grammarAccess.getUsecaseAccess().getColonKeyword_3_0());
              			
            }
            // InternalMobile.g:1020:4: ( (lv_type_8_0= ruleType ) )
            // InternalMobile.g:1021:5: (lv_type_8_0= ruleType )
            {
            // InternalMobile.g:1021:5: (lv_type_8_0= ruleType )
            // InternalMobile.g:1022:6: lv_type_8_0= ruleType
            {
            if ( state.backtracking==0 ) {

              						newCompositeNode(grammarAccess.getUsecaseAccess().getTypeTypeParserRuleCall_3_1_0());
              					
            }
            pushFollow(FOLLOW_8);
            lv_type_8_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              						if (current==null) {
              							current = createModelElementForParent(grammarAccess.getUsecaseRule());
              						}
              						set(
              							current,
              							"type",
              							lv_type_8_0,
              							"org.xtext.example.Mobile.Type");
              						afterParserOrEnumRuleCall();
              					
            }

            }


            }


            }

            otherlv_9=(Token)match(input,17,FOLLOW_21); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_9, grammarAccess.getUsecaseAccess().getLeftCurlyBracketKeyword_4());
              		
            }
            // InternalMobile.g:1044:3: ( (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement ) )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==25||LA18_0==40||LA18_0==65||(LA18_0>=76 && LA18_0<=80)) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalMobile.g:1045:4: (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement )
            	    {
            	    // InternalMobile.g:1045:4: (lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement )
            	    // InternalMobile.g:1046:5: lv_usecaseBodyElement_10_0= ruleUsecaseBodyElement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getUsecaseAccess().getUsecaseBodyElementUsecaseBodyElementParserRuleCall_5_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_21);
            	    lv_usecaseBodyElement_10_0=ruleUsecaseBodyElement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getUsecaseRule());
            	      					}
            	      					add(
            	      						current,
            	      						"usecaseBodyElement",
            	      						lv_usecaseBodyElement_10_0,
            	      						"org.xtext.example.Mobile.UsecaseBodyElement");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

            otherlv_11=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_11, grammarAccess.getUsecaseAccess().getRightCurlyBracketKeyword_6());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUsecase"


    // $ANTLR start "entryRuleClassBodyElement"
    // InternalMobile.g:1071:1: entryRuleClassBodyElement returns [EObject current=null] : iv_ruleClassBodyElement= ruleClassBodyElement EOF ;
    public final EObject entryRuleClassBodyElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleClassBodyElement = null;


        try {
            // InternalMobile.g:1071:57: (iv_ruleClassBodyElement= ruleClassBodyElement EOF )
            // InternalMobile.g:1072:2: iv_ruleClassBodyElement= ruleClassBodyElement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getClassBodyElementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleClassBodyElement=ruleClassBodyElement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleClassBodyElement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleClassBodyElement"


    // $ANTLR start "ruleClassBodyElement"
    // InternalMobile.g:1078:1: ruleClassBodyElement returns [EObject current=null] : (this_Attribute_0= ruleAttribute | this_OperationDeclaration_1= ruleOperationDeclaration | this_Invariant_2= ruleInvariant | this_Stereotype_3= ruleStereotype ) ;
    public final EObject ruleClassBodyElement() throws RecognitionException {
        EObject current = null;

        EObject this_Attribute_0 = null;

        EObject this_OperationDeclaration_1 = null;

        EObject this_Invariant_2 = null;

        EObject this_Stereotype_3 = null;



        	enterRule();

        try {
            // InternalMobile.g:1084:2: ( (this_Attribute_0= ruleAttribute | this_OperationDeclaration_1= ruleOperationDeclaration | this_Invariant_2= ruleInvariant | this_Stereotype_3= ruleStereotype ) )
            // InternalMobile.g:1085:2: (this_Attribute_0= ruleAttribute | this_OperationDeclaration_1= ruleOperationDeclaration | this_Invariant_2= ruleInvariant | this_Stereotype_3= ruleStereotype )
            {
            // InternalMobile.g:1085:2: (this_Attribute_0= ruleAttribute | this_OperationDeclaration_1= ruleOperationDeclaration | this_Invariant_2= ruleInvariant | this_Stereotype_3= ruleStereotype )
            int alt19=4;
            switch ( input.LA(1) ) {
            case 32:
                {
                alt19=1;
                }
                break;
            case 36:
                {
                alt19=2;
                }
                break;
            case 39:
                {
                alt19=3;
                }
                break;
            case 40:
                {
                alt19=4;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }

            switch (alt19) {
                case 1 :
                    // InternalMobile.g:1086:3: this_Attribute_0= ruleAttribute
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassBodyElementAccess().getAttributeParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Attribute_0=ruleAttribute();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Attribute_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:1095:3: this_OperationDeclaration_1= ruleOperationDeclaration
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassBodyElementAccess().getOperationDeclarationParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_OperationDeclaration_1=ruleOperationDeclaration();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_OperationDeclaration_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:1104:3: this_Invariant_2= ruleInvariant
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassBodyElementAccess().getInvariantParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Invariant_2=ruleInvariant();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Invariant_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:1113:3: this_Stereotype_3= ruleStereotype
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getClassBodyElementAccess().getStereotypeParserRuleCall_3());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Stereotype_3=ruleStereotype();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Stereotype_3;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleClassBodyElement"


    // $ANTLR start "entryRuleAttribute"
    // InternalMobile.g:1125:1: entryRuleAttribute returns [EObject current=null] : iv_ruleAttribute= ruleAttribute EOF ;
    public final EObject entryRuleAttribute() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAttribute = null;


        try {
            // InternalMobile.g:1125:50: (iv_ruleAttribute= ruleAttribute EOF )
            // InternalMobile.g:1126:2: iv_ruleAttribute= ruleAttribute EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getAttributeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleAttribute=ruleAttribute();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleAttribute; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAttribute"


    // $ANTLR start "ruleAttribute"
    // InternalMobile.g:1132:1: ruleAttribute returns [EObject current=null] : (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) ( ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) ) )? otherlv_3= ':' ( (lv_type_4_0= ruleType ) ) otherlv_5= ';' ) ;
    public final EObject ruleAttribute() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token lv_kind_2_1=null;
        Token lv_kind_2_2=null;
        Token lv_kind_2_3=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_type_4_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:1138:2: ( (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) ( ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) ) )? otherlv_3= ':' ( (lv_type_4_0= ruleType ) ) otherlv_5= ';' ) )
            // InternalMobile.g:1139:2: (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) ( ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) ) )? otherlv_3= ':' ( (lv_type_4_0= ruleType ) ) otherlv_5= ';' )
            {
            // InternalMobile.g:1139:2: (otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) ( ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) ) )? otherlv_3= ':' ( (lv_type_4_0= ruleType ) ) otherlv_5= ';' )
            // InternalMobile.g:1140:3: otherlv_0= 'attribute' ( (lv_name_1_0= RULE_ID ) ) ( ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) ) )? otherlv_3= ':' ( (lv_type_4_0= ruleType ) ) otherlv_5= ';'
            {
            otherlv_0=(Token)match(input,32,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getAttributeAccess().getAttributeKeyword_0());
              		
            }
            // InternalMobile.g:1144:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:1145:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:1145:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:1146:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_22); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getAttributeAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getAttributeRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            // InternalMobile.g:1162:3: ( ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) ) )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( ((LA21_0>=33 && LA21_0<=35)) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalMobile.g:1163:4: ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) )
                    {
                    // InternalMobile.g:1163:4: ( (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' ) )
                    // InternalMobile.g:1164:5: (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' )
                    {
                    // InternalMobile.g:1164:5: (lv_kind_2_1= 'identity' | lv_kind_2_2= 'autoIdentity' | lv_kind_2_3= 'derived' )
                    int alt20=3;
                    switch ( input.LA(1) ) {
                    case 33:
                        {
                        alt20=1;
                        }
                        break;
                    case 34:
                        {
                        alt20=2;
                        }
                        break;
                    case 35:
                        {
                        alt20=3;
                        }
                        break;
                    default:
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 20, 0, input);

                        throw nvae;
                    }

                    switch (alt20) {
                        case 1 :
                            // InternalMobile.g:1165:6: lv_kind_2_1= 'identity'
                            {
                            lv_kind_2_1=(Token)match(input,33,FOLLOW_20); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              						newLeafNode(lv_kind_2_1, grammarAccess.getAttributeAccess().getKindIdentityKeyword_2_0_0());
                              					
                            }
                            if ( state.backtracking==0 ) {

                              						if (current==null) {
                              							current = createModelElement(grammarAccess.getAttributeRule());
                              						}
                              						setWithLastConsumed(current, "kind", lv_kind_2_1, null);
                              					
                            }

                            }
                            break;
                        case 2 :
                            // InternalMobile.g:1176:6: lv_kind_2_2= 'autoIdentity'
                            {
                            lv_kind_2_2=(Token)match(input,34,FOLLOW_20); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              						newLeafNode(lv_kind_2_2, grammarAccess.getAttributeAccess().getKindAutoIdentityKeyword_2_0_1());
                              					
                            }
                            if ( state.backtracking==0 ) {

                              						if (current==null) {
                              							current = createModelElement(grammarAccess.getAttributeRule());
                              						}
                              						setWithLastConsumed(current, "kind", lv_kind_2_2, null);
                              					
                            }

                            }
                            break;
                        case 3 :
                            // InternalMobile.g:1187:6: lv_kind_2_3= 'derived'
                            {
                            lv_kind_2_3=(Token)match(input,35,FOLLOW_20); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              						newLeafNode(lv_kind_2_3, grammarAccess.getAttributeAccess().getKindDerivedKeyword_2_0_2());
                              					
                            }
                            if ( state.backtracking==0 ) {

                              						if (current==null) {
                              							current = createModelElement(grammarAccess.getAttributeRule());
                              						}
                              						setWithLastConsumed(current, "kind", lv_kind_2_3, null);
                              					
                            }

                            }
                            break;

                    }


                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getAttributeAccess().getColonKeyword_3());
              		
            }
            // InternalMobile.g:1204:3: ( (lv_type_4_0= ruleType ) )
            // InternalMobile.g:1205:4: (lv_type_4_0= ruleType )
            {
            // InternalMobile.g:1205:4: (lv_type_4_0= ruleType )
            // InternalMobile.g:1206:5: lv_type_4_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getAttributeAccess().getTypeTypeParserRuleCall_4_0());
              				
            }
            pushFollow(FOLLOW_7);
            lv_type_4_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getAttributeRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_4_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_5=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getAttributeAccess().getSemicolonKeyword_5());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAttribute"


    // $ANTLR start "entryRuleOperationDeclaration"
    // InternalMobile.g:1231:1: entryRuleOperationDeclaration returns [EObject current=null] : iv_ruleOperationDeclaration= ruleOperationDeclaration EOF ;
    public final EObject entryRuleOperationDeclaration() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOperationDeclaration = null;


        try {
            // InternalMobile.g:1231:61: (iv_ruleOperationDeclaration= ruleOperationDeclaration EOF )
            // InternalMobile.g:1232:2: iv_ruleOperationDeclaration= ruleOperationDeclaration EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getOperationDeclarationRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleOperationDeclaration=ruleOperationDeclaration();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleOperationDeclaration; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleOperationDeclaration"


    // $ANTLR start "ruleOperationDeclaration"
    // InternalMobile.g:1238:1: ruleOperationDeclaration returns [EObject current=null] : (otherlv_0= 'operation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )? (otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) ) ) ) ;
    public final EObject ruleOperationDeclaration() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_12=null;
        Token otherlv_13=null;
        EObject lv_params_3_0 = null;

        EObject lv_params_5_0 = null;

        EObject lv_type_8_0 = null;

        EObject lv_preconditions_11_0 = null;

        EObject lv_postconditions_14_0 = null;

        EObject lv_activity_15_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:1244:2: ( (otherlv_0= 'operation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )? (otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) ) ) ) )
            // InternalMobile.g:1245:2: (otherlv_0= 'operation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )? (otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) ) ) )
            {
            // InternalMobile.g:1245:2: (otherlv_0= 'operation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )? (otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) ) ) )
            // InternalMobile.g:1246:3: otherlv_0= 'operation' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )? otherlv_6= ')' (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )? (otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) ) )
            {
            otherlv_0=(Token)match(input,36,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getOperationDeclarationAccess().getOperationKeyword_0());
              		
            }
            // InternalMobile.g:1250:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:1251:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:1251:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:1252:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_23); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getOperationDeclarationAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getOperationDeclarationRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,29,FOLLOW_18); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getOperationDeclarationAccess().getLeftParenthesisKeyword_2());
              		
            }
            // InternalMobile.g:1272:3: ( ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )* )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==RULE_ID) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalMobile.g:1273:4: ( (lv_params_3_0= ruleParameterDeclaration ) ) (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )*
                    {
                    // InternalMobile.g:1273:4: ( (lv_params_3_0= ruleParameterDeclaration ) )
                    // InternalMobile.g:1274:5: (lv_params_3_0= ruleParameterDeclaration )
                    {
                    // InternalMobile.g:1274:5: (lv_params_3_0= ruleParameterDeclaration )
                    // InternalMobile.g:1275:6: lv_params_3_0= ruleParameterDeclaration
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getOperationDeclarationAccess().getParamsParameterDeclarationParserRuleCall_3_0_0());
                      					
                    }
                    pushFollow(FOLLOW_19);
                    lv_params_3_0=ruleParameterDeclaration();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getOperationDeclarationRule());
                      						}
                      						add(
                      							current,
                      							"params",
                      							lv_params_3_0,
                      							"org.xtext.example.Mobile.ParameterDeclaration");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    // InternalMobile.g:1292:4: (otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) ) )*
                    loop22:
                    do {
                        int alt22=2;
                        int LA22_0 = input.LA(1);

                        if ( (LA22_0==30) ) {
                            alt22=1;
                        }


                        switch (alt22) {
                    	case 1 :
                    	    // InternalMobile.g:1293:5: otherlv_4= ',' ( (lv_params_5_0= ruleParameterDeclaration ) )
                    	    {
                    	    otherlv_4=(Token)match(input,30,FOLLOW_5); if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      					newLeafNode(otherlv_4, grammarAccess.getOperationDeclarationAccess().getCommaKeyword_3_1_0());
                    	      				
                    	    }
                    	    // InternalMobile.g:1297:5: ( (lv_params_5_0= ruleParameterDeclaration ) )
                    	    // InternalMobile.g:1298:6: (lv_params_5_0= ruleParameterDeclaration )
                    	    {
                    	    // InternalMobile.g:1298:6: (lv_params_5_0= ruleParameterDeclaration )
                    	    // InternalMobile.g:1299:7: lv_params_5_0= ruleParameterDeclaration
                    	    {
                    	    if ( state.backtracking==0 ) {

                    	      							newCompositeNode(grammarAccess.getOperationDeclarationAccess().getParamsParameterDeclarationParserRuleCall_3_1_1_0());
                    	      						
                    	    }
                    	    pushFollow(FOLLOW_19);
                    	    lv_params_5_0=ruleParameterDeclaration();

                    	    state._fsp--;
                    	    if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      							if (current==null) {
                    	      								current = createModelElementForParent(grammarAccess.getOperationDeclarationRule());
                    	      							}
                    	      							add(
                    	      								current,
                    	      								"params",
                    	      								lv_params_5_0,
                    	      								"org.xtext.example.Mobile.ParameterDeclaration");
                    	      							afterParserOrEnumRuleCall();
                    	      						
                    	    }

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop22;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_6=(Token)match(input,31,FOLLOW_24); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_6, grammarAccess.getOperationDeclarationAccess().getRightParenthesisKeyword_4());
              		
            }
            // InternalMobile.g:1322:3: (otherlv_7= ':' ( (lv_type_8_0= ruleType ) ) )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==27) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalMobile.g:1323:4: otherlv_7= ':' ( (lv_type_8_0= ruleType ) )
                    {
                    otherlv_7=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getOperationDeclarationAccess().getColonKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:1327:4: ( (lv_type_8_0= ruleType ) )
                    // InternalMobile.g:1328:5: (lv_type_8_0= ruleType )
                    {
                    // InternalMobile.g:1328:5: (lv_type_8_0= ruleType )
                    // InternalMobile.g:1329:6: lv_type_8_0= ruleType
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getOperationDeclarationAccess().getTypeTypeParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_25);
                    lv_type_8_0=ruleType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getOperationDeclarationRule());
                      						}
                      						set(
                      							current,
                      							"type",
                      							lv_type_8_0,
                      							"org.xtext.example.Mobile.Type");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:1347:3: (otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) ) )
            // InternalMobile.g:1348:4: otherlv_9= 'pre' otherlv_10= ':' ( (lv_preconditions_11_0= ruleExpression ) )* otherlv_12= 'post' otherlv_13= ':' ( (lv_postconditions_14_0= ruleExpression ) )* ( (lv_activity_15_0= ruleActivity ) )
            {
            otherlv_9=(Token)match(input,37,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				newLeafNode(otherlv_9, grammarAccess.getOperationDeclarationAccess().getPreKeyword_6_0());
              			
            }
            otherlv_10=(Token)match(input,27,FOLLOW_26); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				newLeafNode(otherlv_10, grammarAccess.getOperationDeclarationAccess().getColonKeyword_6_1());
              			
            }
            // InternalMobile.g:1356:4: ( (lv_preconditions_11_0= ruleExpression ) )*
            loop25:
            do {
                int alt25=2;
                int LA25_0 = input.LA(1);

                if ( ((LA25_0>=RULE_ID && LA25_0<=RULE_STRING)||LA25_0==29||LA25_0==86||LA25_0==90||LA25_0==92||(LA25_0>=106 && LA25_0<=111)||LA25_0==156||(LA25_0>=166 && LA25_0<=218)) ) {
                    alt25=1;
                }


                switch (alt25) {
            	case 1 :
            	    // InternalMobile.g:1357:5: (lv_preconditions_11_0= ruleExpression )
            	    {
            	    // InternalMobile.g:1357:5: (lv_preconditions_11_0= ruleExpression )
            	    // InternalMobile.g:1358:6: lv_preconditions_11_0= ruleExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getOperationDeclarationAccess().getPreconditionsExpressionParserRuleCall_6_2_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_26);
            	    lv_preconditions_11_0=ruleExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getOperationDeclarationRule());
            	      						}
            	      						add(
            	      							current,
            	      							"preconditions",
            	      							lv_preconditions_11_0,
            	      							"org.xtext.example.Mobile.Expression");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop25;
                }
            } while (true);

            otherlv_12=(Token)match(input,38,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				newLeafNode(otherlv_12, grammarAccess.getOperationDeclarationAccess().getPostKeyword_6_3());
              			
            }
            otherlv_13=(Token)match(input,27,FOLLOW_27); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				newLeafNode(otherlv_13, grammarAccess.getOperationDeclarationAccess().getColonKeyword_6_4());
              			
            }
            // InternalMobile.g:1383:4: ( (lv_postconditions_14_0= ruleExpression ) )*
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( ((LA26_0>=RULE_ID && LA26_0<=RULE_STRING)||LA26_0==29||LA26_0==86||LA26_0==90||LA26_0==92||(LA26_0>=106 && LA26_0<=111)||LA26_0==156||(LA26_0>=166 && LA26_0<=218)) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalMobile.g:1384:5: (lv_postconditions_14_0= ruleExpression )
            	    {
            	    // InternalMobile.g:1384:5: (lv_postconditions_14_0= ruleExpression )
            	    // InternalMobile.g:1385:6: lv_postconditions_14_0= ruleExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getOperationDeclarationAccess().getPostconditionsExpressionParserRuleCall_6_5_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_27);
            	    lv_postconditions_14_0=ruleExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getOperationDeclarationRule());
            	      						}
            	      						add(
            	      							current,
            	      							"postconditions",
            	      							lv_postconditions_14_0,
            	      							"org.xtext.example.Mobile.Expression");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);

            // InternalMobile.g:1402:4: ( (lv_activity_15_0= ruleActivity ) )
            // InternalMobile.g:1403:5: (lv_activity_15_0= ruleActivity )
            {
            // InternalMobile.g:1403:5: (lv_activity_15_0= ruleActivity )
            // InternalMobile.g:1404:6: lv_activity_15_0= ruleActivity
            {
            if ( state.backtracking==0 ) {

              						newCompositeNode(grammarAccess.getOperationDeclarationAccess().getActivityActivityParserRuleCall_6_6_0());
              					
            }
            pushFollow(FOLLOW_2);
            lv_activity_15_0=ruleActivity();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              						if (current==null) {
              							current = createModelElementForParent(grammarAccess.getOperationDeclarationRule());
              						}
              						set(
              							current,
              							"activity",
              							lv_activity_15_0,
              							"org.xtext.example.Mobile.Activity");
              						afterParserOrEnumRuleCall();
              					
            }

            }


            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOperationDeclaration"


    // $ANTLR start "entryRuleInvariant"
    // InternalMobile.g:1426:1: entryRuleInvariant returns [EObject current=null] : iv_ruleInvariant= ruleInvariant EOF ;
    public final EObject entryRuleInvariant() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleInvariant = null;


        try {
            // InternalMobile.g:1426:50: (iv_ruleInvariant= ruleInvariant EOF )
            // InternalMobile.g:1427:2: iv_ruleInvariant= ruleInvariant EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getInvariantRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleInvariant=ruleInvariant();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleInvariant; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleInvariant"


    // $ANTLR start "ruleInvariant"
    // InternalMobile.g:1433:1: ruleInvariant returns [EObject current=null] : (otherlv_0= 'invariant' ( (lv_invariant_1_0= ruleExpression ) ) otherlv_2= ';' ) ;
    public final EObject ruleInvariant() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_invariant_1_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:1439:2: ( (otherlv_0= 'invariant' ( (lv_invariant_1_0= ruleExpression ) ) otherlv_2= ';' ) )
            // InternalMobile.g:1440:2: (otherlv_0= 'invariant' ( (lv_invariant_1_0= ruleExpression ) ) otherlv_2= ';' )
            {
            // InternalMobile.g:1440:2: (otherlv_0= 'invariant' ( (lv_invariant_1_0= ruleExpression ) ) otherlv_2= ';' )
            // InternalMobile.g:1441:3: otherlv_0= 'invariant' ( (lv_invariant_1_0= ruleExpression ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,39,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getInvariantAccess().getInvariantKeyword_0());
              		
            }
            // InternalMobile.g:1445:3: ( (lv_invariant_1_0= ruleExpression ) )
            // InternalMobile.g:1446:4: (lv_invariant_1_0= ruleExpression )
            {
            // InternalMobile.g:1446:4: (lv_invariant_1_0= ruleExpression )
            // InternalMobile.g:1447:5: lv_invariant_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getInvariantAccess().getInvariantExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_7);
            lv_invariant_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getInvariantRule());
              					}
              					set(
              						current,
              						"invariant",
              						lv_invariant_1_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getInvariantAccess().getSemicolonKeyword_2());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleInvariant"


    // $ANTLR start "entryRuleStereotype"
    // InternalMobile.g:1472:1: entryRuleStereotype returns [EObject current=null] : iv_ruleStereotype= ruleStereotype EOF ;
    public final EObject entryRuleStereotype() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStereotype = null;


        try {
            // InternalMobile.g:1472:51: (iv_ruleStereotype= ruleStereotype EOF )
            // InternalMobile.g:1473:2: iv_ruleStereotype= ruleStereotype EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getStereotypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleStereotype=ruleStereotype();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleStereotype; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStereotype"


    // $ANTLR start "ruleStereotype"
    // InternalMobile.g:1479:1: ruleStereotype returns [EObject current=null] : (otherlv_0= 'stereotype' ( ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) ) ) (otherlv_2= '=' ( (otherlv_3= RULE_ID ) ) )? (otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) ) )? otherlv_8= ';' ) ;
    public final EObject ruleStereotype() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_str_1_1=null;
        Token lv_str_1_2=null;
        Token lv_str_1_3=null;
        Token lv_str_1_4=null;
        Token lv_str_1_5=null;
        Token lv_str_1_6=null;
        Token lv_str_1_7=null;
        Token lv_str_1_8=null;
        Token lv_str_1_9=null;
        Token lv_str_1_10=null;
        Token lv_str_1_11=null;
        Token lv_str_1_12=null;
        Token lv_str_1_13=null;
        Token lv_str_1_14=null;
        Token lv_str_1_15=null;
        Token lv_str_1_16=null;
        Token lv_str_1_17=null;
        Token lv_str_1_18=null;
        Token lv_str_1_19=null;
        Token lv_str_1_20=null;
        Token lv_str_1_21=null;
        Token lv_str_1_22=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_featureName_6_0=null;
        Token otherlv_7=null;
        Token otherlv_8=null;


        	enterRule();

        try {
            // InternalMobile.g:1485:2: ( (otherlv_0= 'stereotype' ( ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) ) ) (otherlv_2= '=' ( (otherlv_3= RULE_ID ) ) )? (otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) ) )? otherlv_8= ';' ) )
            // InternalMobile.g:1486:2: (otherlv_0= 'stereotype' ( ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) ) ) (otherlv_2= '=' ( (otherlv_3= RULE_ID ) ) )? (otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) ) )? otherlv_8= ';' )
            {
            // InternalMobile.g:1486:2: (otherlv_0= 'stereotype' ( ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) ) ) (otherlv_2= '=' ( (otherlv_3= RULE_ID ) ) )? (otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) ) )? otherlv_8= ';' )
            // InternalMobile.g:1487:3: otherlv_0= 'stereotype' ( ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) ) ) (otherlv_2= '=' ( (otherlv_3= RULE_ID ) ) )? (otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) ) )? otherlv_8= ';'
            {
            otherlv_0=(Token)match(input,40,FOLLOW_29); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getStereotypeAccess().getStereotypeKeyword_0());
              		
            }
            // InternalMobile.g:1491:3: ( ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) ) )
            // InternalMobile.g:1492:4: ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) )
            {
            // InternalMobile.g:1492:4: ( (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' ) )
            // InternalMobile.g:1493:5: (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' )
            {
            // InternalMobile.g:1493:5: (lv_str_1_1= 'cloud' | lv_str_1_2= 'persistent' | lv_str_1_3= 'application' | lv_str_1_4= 'entity' | lv_str_1_5= 'feature' | lv_str_1_6= 'CRUD' | lv_str_1_7= 'create' | lv_str_1_8= 'createProfile' | lv_str_1_9= 'list' | lv_str_1_10= 'edit' | lv_str_1_11= 'delete' | lv_str_1_12= 'searchBy' | lv_str_1_13= 'add' | lv_str_1_14= 'remove' | lv_str_1_15= 'classify' | lv_str_1_16= 'light' | lv_str_1_17= 'temperature' | lv_str_1_18= 'gyroscope' | lv_str_1_19= 'accelerometer' | lv_str_1_20= 'gravity' | lv_str_1_21= 'step_counter' | lv_str_1_22= 'circleProgressBar' )
            int alt27=22;
            switch ( input.LA(1) ) {
            case 41:
                {
                alt27=1;
                }
                break;
            case 42:
                {
                alt27=2;
                }
                break;
            case 43:
                {
                alt27=3;
                }
                break;
            case 44:
                {
                alt27=4;
                }
                break;
            case 45:
                {
                alt27=5;
                }
                break;
            case 46:
                {
                alt27=6;
                }
                break;
            case 47:
                {
                alt27=7;
                }
                break;
            case 48:
                {
                alt27=8;
                }
                break;
            case 49:
                {
                alt27=9;
                }
                break;
            case 50:
                {
                alt27=10;
                }
                break;
            case 51:
                {
                alt27=11;
                }
                break;
            case 52:
                {
                alt27=12;
                }
                break;
            case 53:
                {
                alt27=13;
                }
                break;
            case 54:
                {
                alt27=14;
                }
                break;
            case 55:
                {
                alt27=15;
                }
                break;
            case 56:
                {
                alt27=16;
                }
                break;
            case 57:
                {
                alt27=17;
                }
                break;
            case 58:
                {
                alt27=18;
                }
                break;
            case 59:
                {
                alt27=19;
                }
                break;
            case 60:
                {
                alt27=20;
                }
                break;
            case 61:
                {
                alt27=21;
                }
                break;
            case 62:
                {
                alt27=22;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }

            switch (alt27) {
                case 1 :
                    // InternalMobile.g:1494:6: lv_str_1_1= 'cloud'
                    {
                    lv_str_1_1=(Token)match(input,41,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_1, grammarAccess.getStereotypeAccess().getStrCloudKeyword_1_0_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_1, null);
                      					
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:1505:6: lv_str_1_2= 'persistent'
                    {
                    lv_str_1_2=(Token)match(input,42,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_2, grammarAccess.getStereotypeAccess().getStrPersistentKeyword_1_0_1());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_2, null);
                      					
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:1516:6: lv_str_1_3= 'application'
                    {
                    lv_str_1_3=(Token)match(input,43,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_3, grammarAccess.getStereotypeAccess().getStrApplicationKeyword_1_0_2());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_3, null);
                      					
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:1527:6: lv_str_1_4= 'entity'
                    {
                    lv_str_1_4=(Token)match(input,44,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_4, grammarAccess.getStereotypeAccess().getStrEntityKeyword_1_0_3());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_4, null);
                      					
                    }

                    }
                    break;
                case 5 :
                    // InternalMobile.g:1538:6: lv_str_1_5= 'feature'
                    {
                    lv_str_1_5=(Token)match(input,45,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_5, grammarAccess.getStereotypeAccess().getStrFeatureKeyword_1_0_4());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_5, null);
                      					
                    }

                    }
                    break;
                case 6 :
                    // InternalMobile.g:1549:6: lv_str_1_6= 'CRUD'
                    {
                    lv_str_1_6=(Token)match(input,46,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_6, grammarAccess.getStereotypeAccess().getStrCRUDKeyword_1_0_5());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_6, null);
                      					
                    }

                    }
                    break;
                case 7 :
                    // InternalMobile.g:1560:6: lv_str_1_7= 'create'
                    {
                    lv_str_1_7=(Token)match(input,47,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_7, grammarAccess.getStereotypeAccess().getStrCreateKeyword_1_0_6());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_7, null);
                      					
                    }

                    }
                    break;
                case 8 :
                    // InternalMobile.g:1571:6: lv_str_1_8= 'createProfile'
                    {
                    lv_str_1_8=(Token)match(input,48,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_8, grammarAccess.getStereotypeAccess().getStrCreateProfileKeyword_1_0_7());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_8, null);
                      					
                    }

                    }
                    break;
                case 9 :
                    // InternalMobile.g:1582:6: lv_str_1_9= 'list'
                    {
                    lv_str_1_9=(Token)match(input,49,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_9, grammarAccess.getStereotypeAccess().getStrListKeyword_1_0_8());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_9, null);
                      					
                    }

                    }
                    break;
                case 10 :
                    // InternalMobile.g:1593:6: lv_str_1_10= 'edit'
                    {
                    lv_str_1_10=(Token)match(input,50,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_10, grammarAccess.getStereotypeAccess().getStrEditKeyword_1_0_9());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_10, null);
                      					
                    }

                    }
                    break;
                case 11 :
                    // InternalMobile.g:1604:6: lv_str_1_11= 'delete'
                    {
                    lv_str_1_11=(Token)match(input,51,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_11, grammarAccess.getStereotypeAccess().getStrDeleteKeyword_1_0_10());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_11, null);
                      					
                    }

                    }
                    break;
                case 12 :
                    // InternalMobile.g:1615:6: lv_str_1_12= 'searchBy'
                    {
                    lv_str_1_12=(Token)match(input,52,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_12, grammarAccess.getStereotypeAccess().getStrSearchByKeyword_1_0_11());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_12, null);
                      					
                    }

                    }
                    break;
                case 13 :
                    // InternalMobile.g:1626:6: lv_str_1_13= 'add'
                    {
                    lv_str_1_13=(Token)match(input,53,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_13, grammarAccess.getStereotypeAccess().getStrAddKeyword_1_0_12());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_13, null);
                      					
                    }

                    }
                    break;
                case 14 :
                    // InternalMobile.g:1637:6: lv_str_1_14= 'remove'
                    {
                    lv_str_1_14=(Token)match(input,54,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_14, grammarAccess.getStereotypeAccess().getStrRemoveKeyword_1_0_13());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_14, null);
                      					
                    }

                    }
                    break;
                case 15 :
                    // InternalMobile.g:1648:6: lv_str_1_15= 'classify'
                    {
                    lv_str_1_15=(Token)match(input,55,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_15, grammarAccess.getStereotypeAccess().getStrClassifyKeyword_1_0_14());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_15, null);
                      					
                    }

                    }
                    break;
                case 16 :
                    // InternalMobile.g:1659:6: lv_str_1_16= 'light'
                    {
                    lv_str_1_16=(Token)match(input,56,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_16, grammarAccess.getStereotypeAccess().getStrLightKeyword_1_0_15());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_16, null);
                      					
                    }

                    }
                    break;
                case 17 :
                    // InternalMobile.g:1670:6: lv_str_1_17= 'temperature'
                    {
                    lv_str_1_17=(Token)match(input,57,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_17, grammarAccess.getStereotypeAccess().getStrTemperatureKeyword_1_0_16());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_17, null);
                      					
                    }

                    }
                    break;
                case 18 :
                    // InternalMobile.g:1681:6: lv_str_1_18= 'gyroscope'
                    {
                    lv_str_1_18=(Token)match(input,58,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_18, grammarAccess.getStereotypeAccess().getStrGyroscopeKeyword_1_0_17());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_18, null);
                      					
                    }

                    }
                    break;
                case 19 :
                    // InternalMobile.g:1692:6: lv_str_1_19= 'accelerometer'
                    {
                    lv_str_1_19=(Token)match(input,59,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_19, grammarAccess.getStereotypeAccess().getStrAccelerometerKeyword_1_0_18());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_19, null);
                      					
                    }

                    }
                    break;
                case 20 :
                    // InternalMobile.g:1703:6: lv_str_1_20= 'gravity'
                    {
                    lv_str_1_20=(Token)match(input,60,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_20, grammarAccess.getStereotypeAccess().getStrGravityKeyword_1_0_19());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_20, null);
                      					
                    }

                    }
                    break;
                case 21 :
                    // InternalMobile.g:1714:6: lv_str_1_21= 'step_counter'
                    {
                    lv_str_1_21=(Token)match(input,61,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_21, grammarAccess.getStereotypeAccess().getStrStep_counterKeyword_1_0_20());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_21, null);
                      					
                    }

                    }
                    break;
                case 22 :
                    // InternalMobile.g:1725:6: lv_str_1_22= 'circleProgressBar'
                    {
                    lv_str_1_22=(Token)match(input,62,FOLLOW_30); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_str_1_22, grammarAccess.getStereotypeAccess().getStrCircleProgressBarKeyword_1_0_21());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(current, "str", lv_str_1_22, null);
                      					
                    }

                    }
                    break;

            }


            }


            }

            // InternalMobile.g:1738:3: (otherlv_2= '=' ( (otherlv_3= RULE_ID ) ) )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==63) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalMobile.g:1739:4: otherlv_2= '=' ( (otherlv_3= RULE_ID ) )
                    {
                    otherlv_2=(Token)match(input,63,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getStereotypeAccess().getEqualsSignKeyword_2_0());
                      			
                    }
                    // InternalMobile.g:1743:4: ( (otherlv_3= RULE_ID ) )
                    // InternalMobile.g:1744:5: (otherlv_3= RULE_ID )
                    {
                    // InternalMobile.g:1744:5: (otherlv_3= RULE_ID )
                    // InternalMobile.g:1745:6: otherlv_3= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      					
                    }
                    otherlv_3=(Token)match(input,RULE_ID,FOLLOW_31); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_3, grammarAccess.getStereotypeAccess().getRefRefCrossReference_2_1_0());
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:1757:3: (otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) ) )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==64) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalMobile.g:1758:4: otherlv_4= ':=' ( (otherlv_5= RULE_ID ) ) ( (lv_featureName_6_0= RULE_ID ) ) ( (otherlv_7= RULE_ID ) )
                    {
                    otherlv_4=(Token)match(input,64,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_4, grammarAccess.getStereotypeAccess().getColonEqualsSignKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:1762:4: ( (otherlv_5= RULE_ID ) )
                    // InternalMobile.g:1763:5: (otherlv_5= RULE_ID )
                    {
                    // InternalMobile.g:1763:5: (otherlv_5= RULE_ID )
                    // InternalMobile.g:1764:6: otherlv_5= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      					
                    }
                    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_5, grammarAccess.getStereotypeAccess().getRef1RefCrossReference_3_1_0());
                      					
                    }

                    }


                    }

                    // InternalMobile.g:1775:4: ( (lv_featureName_6_0= RULE_ID ) )
                    // InternalMobile.g:1776:5: (lv_featureName_6_0= RULE_ID )
                    {
                    // InternalMobile.g:1776:5: (lv_featureName_6_0= RULE_ID )
                    // InternalMobile.g:1777:6: lv_featureName_6_0= RULE_ID
                    {
                    lv_featureName_6_0=(Token)match(input,RULE_ID,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_featureName_6_0, grammarAccess.getStereotypeAccess().getFeatureNameIDTerminalRuleCall_3_2_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"featureName",
                      							lv_featureName_6_0,
                      							"org.eclipse.xtext.common.Terminals.ID");
                      					
                    }

                    }


                    }

                    // InternalMobile.g:1793:4: ( (otherlv_7= RULE_ID ) )
                    // InternalMobile.g:1794:5: (otherlv_7= RULE_ID )
                    {
                    // InternalMobile.g:1794:5: (otherlv_7= RULE_ID )
                    // InternalMobile.g:1795:6: otherlv_7= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getStereotypeRule());
                      						}
                      					
                    }
                    otherlv_7=(Token)match(input,RULE_ID,FOLLOW_7); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_7, grammarAccess.getStereotypeAccess().getRef2RefCrossReference_3_3_0());
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_8=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_8, grammarAccess.getStereotypeAccess().getSemicolonKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStereotype"


    // $ANTLR start "entryRuleMachineLearning"
    // InternalMobile.g:1815:1: entryRuleMachineLearning returns [EObject current=null] : iv_ruleMachineLearning= ruleMachineLearning EOF ;
    public final EObject entryRuleMachineLearning() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMachineLearning = null;


        try {
            // InternalMobile.g:1815:56: (iv_ruleMachineLearning= ruleMachineLearning EOF )
            // InternalMobile.g:1816:2: iv_ruleMachineLearning= ruleMachineLearning EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getMachineLearningRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleMachineLearning=ruleMachineLearning();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleMachineLearning; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMachineLearning"


    // $ANTLR start "ruleMachineLearning"
    // InternalMobile.g:1822:1: ruleMachineLearning returns [EObject current=null] : ( () otherlv_1= 'machineLearning:' otherlv_2= 'modelName:' ( (lv_modelName_3_0= RULE_ID ) ) otherlv_4= 'type:' ( ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) ) ) (otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )? )? (otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) ) )? otherlv_14= 'output:' ( ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )* ) otherlv_18= ';' ) ;
    public final EObject ruleMachineLearning() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_modelName_3_0=null;
        Token otherlv_4=null;
        Token lv_type_5_1=null;
        Token lv_type_5_2=null;
        Token lv_type_5_3=null;
        Token lv_type_5_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Token lv_size1_11_0=null;
        Token otherlv_12=null;
        Token lv_size2_13_0=null;
        Token otherlv_14=null;
        Token lv_outputs_15_0=null;
        Token otherlv_16=null;
        Token lv_outputs_17_0=null;
        Token otherlv_18=null;
        EObject lv_inputs_7_0 = null;

        EObject lv_inputs_9_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:1828:2: ( ( () otherlv_1= 'machineLearning:' otherlv_2= 'modelName:' ( (lv_modelName_3_0= RULE_ID ) ) otherlv_4= 'type:' ( ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) ) ) (otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )? )? (otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) ) )? otherlv_14= 'output:' ( ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )* ) otherlv_18= ';' ) )
            // InternalMobile.g:1829:2: ( () otherlv_1= 'machineLearning:' otherlv_2= 'modelName:' ( (lv_modelName_3_0= RULE_ID ) ) otherlv_4= 'type:' ( ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) ) ) (otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )? )? (otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) ) )? otherlv_14= 'output:' ( ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )* ) otherlv_18= ';' )
            {
            // InternalMobile.g:1829:2: ( () otherlv_1= 'machineLearning:' otherlv_2= 'modelName:' ( (lv_modelName_3_0= RULE_ID ) ) otherlv_4= 'type:' ( ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) ) ) (otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )? )? (otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) ) )? otherlv_14= 'output:' ( ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )* ) otherlv_18= ';' )
            // InternalMobile.g:1830:3: () otherlv_1= 'machineLearning:' otherlv_2= 'modelName:' ( (lv_modelName_3_0= RULE_ID ) ) otherlv_4= 'type:' ( ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) ) ) (otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )? )? (otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) ) )? otherlv_14= 'output:' ( ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )* ) otherlv_18= ';'
            {
            // InternalMobile.g:1830:3: ()
            // InternalMobile.g:1831:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getMachineLearningAccess().getMachineLearningAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,65,FOLLOW_32); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getMachineLearningAccess().getMachineLearningKeyword_1());
              		
            }
            otherlv_2=(Token)match(input,66,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getMachineLearningAccess().getModelNameKeyword_2());
              		
            }
            // InternalMobile.g:1845:3: ( (lv_modelName_3_0= RULE_ID ) )
            // InternalMobile.g:1846:4: (lv_modelName_3_0= RULE_ID )
            {
            // InternalMobile.g:1846:4: (lv_modelName_3_0= RULE_ID )
            // InternalMobile.g:1847:5: lv_modelName_3_0= RULE_ID
            {
            lv_modelName_3_0=(Token)match(input,RULE_ID,FOLLOW_33); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_modelName_3_0, grammarAccess.getMachineLearningAccess().getModelNameIDTerminalRuleCall_3_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getMachineLearningRule());
              					}
              					setWithLastConsumed(
              						current,
              						"modelName",
              						lv_modelName_3_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_4=(Token)match(input,67,FOLLOW_34); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getMachineLearningAccess().getTypeKeyword_4());
              		
            }
            // InternalMobile.g:1867:3: ( ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) ) )
            // InternalMobile.g:1868:4: ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) )
            {
            // InternalMobile.g:1868:4: ( (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' ) )
            // InternalMobile.g:1869:5: (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' )
            {
            // InternalMobile.g:1869:5: (lv_type_5_1= 'audio' | lv_type_5_2= 'image' | lv_type_5_3= 'numData' | lv_type_5_4= 'sensorData' )
            int alt30=4;
            switch ( input.LA(1) ) {
            case 68:
                {
                alt30=1;
                }
                break;
            case 69:
                {
                alt30=2;
                }
                break;
            case 70:
                {
                alt30=3;
                }
                break;
            case 71:
                {
                alt30=4;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 30, 0, input);

                throw nvae;
            }

            switch (alt30) {
                case 1 :
                    // InternalMobile.g:1870:6: lv_type_5_1= 'audio'
                    {
                    lv_type_5_1=(Token)match(input,68,FOLLOW_35); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_type_5_1, grammarAccess.getMachineLearningAccess().getTypeAudioKeyword_5_0_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getMachineLearningRule());
                      						}
                      						setWithLastConsumed(current, "type", lv_type_5_1, null);
                      					
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:1881:6: lv_type_5_2= 'image'
                    {
                    lv_type_5_2=(Token)match(input,69,FOLLOW_35); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_type_5_2, grammarAccess.getMachineLearningAccess().getTypeImageKeyword_5_0_1());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getMachineLearningRule());
                      						}
                      						setWithLastConsumed(current, "type", lv_type_5_2, null);
                      					
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:1892:6: lv_type_5_3= 'numData'
                    {
                    lv_type_5_3=(Token)match(input,70,FOLLOW_35); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_type_5_3, grammarAccess.getMachineLearningAccess().getTypeNumDataKeyword_5_0_2());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getMachineLearningRule());
                      						}
                      						setWithLastConsumed(current, "type", lv_type_5_3, null);
                      					
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:1903:6: lv_type_5_4= 'sensorData'
                    {
                    lv_type_5_4=(Token)match(input,71,FOLLOW_35); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_type_5_4, grammarAccess.getMachineLearningAccess().getTypeSensorDataKeyword_5_0_3());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getMachineLearningRule());
                      						}
                      						setWithLastConsumed(current, "type", lv_type_5_4, null);
                      					
                    }

                    }
                    break;

            }


            }


            }

            // InternalMobile.g:1916:3: (otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )? )?
            int alt33=2;
            int LA33_0 = input.LA(1);

            if ( (LA33_0==72) ) {
                alt33=1;
            }
            switch (alt33) {
                case 1 :
                    // InternalMobile.g:1917:4: otherlv_6= 'input:' ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )?
                    {
                    otherlv_6=(Token)match(input,72,FOLLOW_36); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_6, grammarAccess.getMachineLearningAccess().getInputKeyword_6_0());
                      			
                    }
                    // InternalMobile.g:1921:4: ( ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )* )?
                    int alt32=2;
                    int LA32_0 = input.LA(1);

                    if ( ((LA32_0>=RULE_ID && LA32_0<=RULE_STRING)||LA32_0==29||(LA32_0>=106 && LA32_0<=111)||LA32_0==156||(LA32_0>=166 && LA32_0<=218)) ) {
                        alt32=1;
                    }
                    switch (alt32) {
                        case 1 :
                            // InternalMobile.g:1922:5: ( (lv_inputs_7_0= ruleBasicExpression ) ) (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )*
                            {
                            // InternalMobile.g:1922:5: ( (lv_inputs_7_0= ruleBasicExpression ) )
                            // InternalMobile.g:1923:6: (lv_inputs_7_0= ruleBasicExpression )
                            {
                            // InternalMobile.g:1923:6: (lv_inputs_7_0= ruleBasicExpression )
                            // InternalMobile.g:1924:7: lv_inputs_7_0= ruleBasicExpression
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getMachineLearningAccess().getInputsBasicExpressionParserRuleCall_6_1_0_0());
                              						
                            }
                            pushFollow(FOLLOW_37);
                            lv_inputs_7_0=ruleBasicExpression();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getMachineLearningRule());
                              							}
                              							add(
                              								current,
                              								"inputs",
                              								lv_inputs_7_0,
                              								"org.xtext.example.Mobile.BasicExpression");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }

                            // InternalMobile.g:1941:5: (otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) ) )*
                            loop31:
                            do {
                                int alt31=2;
                                int LA31_0 = input.LA(1);

                                if ( (LA31_0==30) ) {
                                    alt31=1;
                                }


                                switch (alt31) {
                            	case 1 :
                            	    // InternalMobile.g:1942:6: otherlv_8= ',' ( (lv_inputs_9_0= ruleBasicExpression ) )
                            	    {
                            	    otherlv_8=(Token)match(input,30,FOLLOW_38); if (state.failed) return current;
                            	    if ( state.backtracking==0 ) {

                            	      						newLeafNode(otherlv_8, grammarAccess.getMachineLearningAccess().getCommaKeyword_6_1_1_0());
                            	      					
                            	    }
                            	    // InternalMobile.g:1946:6: ( (lv_inputs_9_0= ruleBasicExpression ) )
                            	    // InternalMobile.g:1947:7: (lv_inputs_9_0= ruleBasicExpression )
                            	    {
                            	    // InternalMobile.g:1947:7: (lv_inputs_9_0= ruleBasicExpression )
                            	    // InternalMobile.g:1948:8: lv_inputs_9_0= ruleBasicExpression
                            	    {
                            	    if ( state.backtracking==0 ) {

                            	      								newCompositeNode(grammarAccess.getMachineLearningAccess().getInputsBasicExpressionParserRuleCall_6_1_1_1_0());
                            	      							
                            	    }
                            	    pushFollow(FOLLOW_37);
                            	    lv_inputs_9_0=ruleBasicExpression();

                            	    state._fsp--;
                            	    if (state.failed) return current;
                            	    if ( state.backtracking==0 ) {

                            	      								if (current==null) {
                            	      									current = createModelElementForParent(grammarAccess.getMachineLearningRule());
                            	      								}
                            	      								add(
                            	      									current,
                            	      									"inputs",
                            	      									lv_inputs_9_0,
                            	      									"org.xtext.example.Mobile.BasicExpression");
                            	      								afterParserOrEnumRuleCall();
                            	      							
                            	    }

                            	    }


                            	    }


                            	    }
                            	    break;

                            	default :
                            	    break loop31;
                                }
                            } while (true);


                            }
                            break;

                    }


                    }
                    break;

            }

            // InternalMobile.g:1968:3: (otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) ) )?
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==73) ) {
                alt34=1;
            }
            switch (alt34) {
                case 1 :
                    // InternalMobile.g:1969:4: otherlv_10= 'vectorSize:' ( (lv_size1_11_0= RULE_INT ) ) otherlv_12= '*' ( (lv_size2_13_0= RULE_INT ) )
                    {
                    otherlv_10=(Token)match(input,73,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_10, grammarAccess.getMachineLearningAccess().getVectorSizeKeyword_7_0());
                      			
                    }
                    // InternalMobile.g:1973:4: ( (lv_size1_11_0= RULE_INT ) )
                    // InternalMobile.g:1974:5: (lv_size1_11_0= RULE_INT )
                    {
                    // InternalMobile.g:1974:5: (lv_size1_11_0= RULE_INT )
                    // InternalMobile.g:1975:6: lv_size1_11_0= RULE_INT
                    {
                    lv_size1_11_0=(Token)match(input,RULE_INT,FOLLOW_40); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_size1_11_0, grammarAccess.getMachineLearningAccess().getSize1INTTerminalRuleCall_7_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getMachineLearningRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"size1",
                      							lv_size1_11_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }

                    otherlv_12=(Token)match(input,74,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_12, grammarAccess.getMachineLearningAccess().getAsteriskKeyword_7_2());
                      			
                    }
                    // InternalMobile.g:1995:4: ( (lv_size2_13_0= RULE_INT ) )
                    // InternalMobile.g:1996:5: (lv_size2_13_0= RULE_INT )
                    {
                    // InternalMobile.g:1996:5: (lv_size2_13_0= RULE_INT )
                    // InternalMobile.g:1997:6: lv_size2_13_0= RULE_INT
                    {
                    lv_size2_13_0=(Token)match(input,RULE_INT,FOLLOW_41); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_size2_13_0, grammarAccess.getMachineLearningAccess().getSize2INTTerminalRuleCall_7_3_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getMachineLearningRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"size2",
                      							lv_size2_13_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_14=(Token)match(input,75,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_14, grammarAccess.getMachineLearningAccess().getOutputKeyword_8());
              		
            }
            // InternalMobile.g:2018:3: ( ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )* )
            // InternalMobile.g:2019:4: ( (lv_outputs_15_0= RULE_ID ) ) (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )*
            {
            // InternalMobile.g:2019:4: ( (lv_outputs_15_0= RULE_ID ) )
            // InternalMobile.g:2020:5: (lv_outputs_15_0= RULE_ID )
            {
            // InternalMobile.g:2020:5: (lv_outputs_15_0= RULE_ID )
            // InternalMobile.g:2021:6: lv_outputs_15_0= RULE_ID
            {
            lv_outputs_15_0=(Token)match(input,RULE_ID,FOLLOW_42); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              						newLeafNode(lv_outputs_15_0, grammarAccess.getMachineLearningAccess().getOutputsIDTerminalRuleCall_9_0_0());
              					
            }
            if ( state.backtracking==0 ) {

              						if (current==null) {
              							current = createModelElement(grammarAccess.getMachineLearningRule());
              						}
              						addWithLastConsumed(
              							current,
              							"outputs",
              							lv_outputs_15_0,
              							"org.eclipse.xtext.common.Terminals.ID");
              					
            }

            }


            }

            // InternalMobile.g:2037:4: (otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) ) )*
            loop35:
            do {
                int alt35=2;
                int LA35_0 = input.LA(1);

                if ( (LA35_0==30) ) {
                    alt35=1;
                }


                switch (alt35) {
            	case 1 :
            	    // InternalMobile.g:2038:5: otherlv_16= ',' ( (lv_outputs_17_0= RULE_ID ) )
            	    {
            	    otherlv_16=(Token)match(input,30,FOLLOW_5); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(otherlv_16, grammarAccess.getMachineLearningAccess().getCommaKeyword_9_1_0());
            	      				
            	    }
            	    // InternalMobile.g:2042:5: ( (lv_outputs_17_0= RULE_ID ) )
            	    // InternalMobile.g:2043:6: (lv_outputs_17_0= RULE_ID )
            	    {
            	    // InternalMobile.g:2043:6: (lv_outputs_17_0= RULE_ID )
            	    // InternalMobile.g:2044:7: lv_outputs_17_0= RULE_ID
            	    {
            	    lv_outputs_17_0=(Token)match(input,RULE_ID,FOLLOW_42); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      							newLeafNode(lv_outputs_17_0, grammarAccess.getMachineLearningAccess().getOutputsIDTerminalRuleCall_9_1_1_0());
            	      						
            	    }
            	    if ( state.backtracking==0 ) {

            	      							if (current==null) {
            	      								current = createModelElement(grammarAccess.getMachineLearningRule());
            	      							}
            	      							addWithLastConsumed(
            	      								current,
            	      								"outputs",
            	      								lv_outputs_17_0,
            	      								"org.eclipse.xtext.common.Terminals.ID");
            	      						
            	    }

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop35;
                }
            } while (true);


            }

            otherlv_18=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_18, grammarAccess.getMachineLearningAccess().getSemicolonKeyword_10());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMachineLearning"


    // $ANTLR start "entryRuleActivity"
    // InternalMobile.g:2070:1: entryRuleActivity returns [EObject current=null] : iv_ruleActivity= ruleActivity EOF ;
    public final EObject entryRuleActivity() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleActivity = null;


        try {
            // InternalMobile.g:2070:49: (iv_ruleActivity= ruleActivity EOF )
            // InternalMobile.g:2071:2: iv_ruleActivity= ruleActivity EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getActivityRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleActivity=ruleActivity();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleActivity; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleActivity"


    // $ANTLR start "ruleActivity"
    // InternalMobile.g:2077:1: ruleActivity returns [EObject current=null] : ( () otherlv_1= 'activity:' ( ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';' )* ) ;
    public final EObject ruleActivity() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_statements_2_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2083:2: ( ( () otherlv_1= 'activity:' ( ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';' )* ) )
            // InternalMobile.g:2084:2: ( () otherlv_1= 'activity:' ( ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';' )* )
            {
            // InternalMobile.g:2084:2: ( () otherlv_1= 'activity:' ( ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';' )* )
            // InternalMobile.g:2085:3: () otherlv_1= 'activity:' ( ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';' )*
            {
            // InternalMobile.g:2085:3: ()
            // InternalMobile.g:2086:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getActivityAccess().getActivityAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,76,FOLLOW_43); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getActivityAccess().getActivityKeyword_1());
              		
            }
            // InternalMobile.g:2096:3: ( ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';' )*
            loop36:
            do {
                int alt36=2;
                int LA36_0 = input.LA(1);

                if ( (LA36_0==RULE_ID||LA36_0==29||LA36_0==86||LA36_0==109||LA36_0==112||(LA36_0>=114 && LA36_0<=120)||LA36_0==156) ) {
                    alt36=1;
                }


                switch (alt36) {
            	case 1 :
            	    // InternalMobile.g:2097:4: ( (lv_statements_2_0= ruleStatement ) ) otherlv_3= ';'
            	    {
            	    // InternalMobile.g:2097:4: ( (lv_statements_2_0= ruleStatement ) )
            	    // InternalMobile.g:2098:5: (lv_statements_2_0= ruleStatement )
            	    {
            	    // InternalMobile.g:2098:5: (lv_statements_2_0= ruleStatement )
            	    // InternalMobile.g:2099:6: lv_statements_2_0= ruleStatement
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getActivityAccess().getStatementsStatementParserRuleCall_2_0_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_7);
            	    lv_statements_2_0=ruleStatement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getActivityRule());
            	      						}
            	      						add(
            	      							current,
            	      							"statements",
            	      							lv_statements_2_0,
            	      							"org.xtext.example.Mobile.Statement");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }

            	    otherlv_3=(Token)match(input,15,FOLLOW_43); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				newLeafNode(otherlv_3, grammarAccess.getActivityAccess().getSemicolonKeyword_2_1());
            	      			
            	    }

            	    }
            	    break;

            	default :
            	    break loop36;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleActivity"


    // $ANTLR start "entryRuleParameterDeclaration"
    // InternalMobile.g:2125:1: entryRuleParameterDeclaration returns [EObject current=null] : iv_ruleParameterDeclaration= ruleParameterDeclaration EOF ;
    public final EObject entryRuleParameterDeclaration() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParameterDeclaration = null;


        try {
            // InternalMobile.g:2125:61: (iv_ruleParameterDeclaration= ruleParameterDeclaration EOF )
            // InternalMobile.g:2126:2: iv_ruleParameterDeclaration= ruleParameterDeclaration EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getParameterDeclarationRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleParameterDeclaration=ruleParameterDeclaration();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleParameterDeclaration; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleParameterDeclaration"


    // $ANTLR start "ruleParameterDeclaration"
    // InternalMobile.g:2132:1: ruleParameterDeclaration returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) ) ;
    public final EObject ruleParameterDeclaration() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        EObject lv_type_2_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2138:2: ( ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) ) )
            // InternalMobile.g:2139:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) )
            {
            // InternalMobile.g:2139:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) )
            // InternalMobile.g:2140:3: ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) )
            {
            // InternalMobile.g:2140:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalMobile.g:2141:4: (lv_name_0_0= RULE_ID )
            {
            // InternalMobile.g:2141:4: (lv_name_0_0= RULE_ID )
            // InternalMobile.g:2142:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_0_0, grammarAccess.getParameterDeclarationAccess().getNameIDTerminalRuleCall_0_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getParameterDeclarationRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_0_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_1=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getParameterDeclarationAccess().getColonKeyword_1());
              		
            }
            // InternalMobile.g:2162:3: ( (lv_type_2_0= ruleType ) )
            // InternalMobile.g:2163:4: (lv_type_2_0= ruleType )
            {
            // InternalMobile.g:2163:4: (lv_type_2_0= ruleType )
            // InternalMobile.g:2164:5: lv_type_2_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getParameterDeclarationAccess().getTypeTypeParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_type_2_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getParameterDeclarationRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_2_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleParameterDeclaration"


    // $ANTLR start "entryRuleUsecaseBodyElement"
    // InternalMobile.g:2185:1: entryRuleUsecaseBodyElement returns [EObject current=null] : iv_ruleUsecaseBodyElement= ruleUsecaseBodyElement EOF ;
    public final EObject entryRuleUsecaseBodyElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUsecaseBodyElement = null;


        try {
            // InternalMobile.g:2185:59: (iv_ruleUsecaseBodyElement= ruleUsecaseBodyElement EOF )
            // InternalMobile.g:2186:2: iv_ruleUsecaseBodyElement= ruleUsecaseBodyElement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUsecaseBodyElementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUsecaseBodyElement=ruleUsecaseBodyElement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUsecaseBodyElement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUsecaseBodyElement"


    // $ANTLR start "ruleUsecaseBodyElement"
    // InternalMobile.g:2192:1: ruleUsecaseBodyElement returns [EObject current=null] : (this_Parameter_0= ruleParameter | this_Precondition_1= rulePrecondition | ( () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' ) | ( () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';' ) | ( (lv_activity_10_0= ruleActivity ) ) | this_UsecaseExpression_11= ruleUsecaseExpression | this_Stereotype_12= ruleStereotype | this_MachineLearning_13= ruleMachineLearning ) ;
    public final EObject ruleUsecaseBodyElement() throws RecognitionException {
        EObject current = null;

        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        EObject this_Parameter_0 = null;

        EObject this_Precondition_1 = null;

        EObject lv_activity_10_0 = null;

        EObject this_UsecaseExpression_11 = null;

        EObject this_Stereotype_12 = null;

        EObject this_MachineLearning_13 = null;



        	enterRule();

        try {
            // InternalMobile.g:2198:2: ( (this_Parameter_0= ruleParameter | this_Precondition_1= rulePrecondition | ( () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' ) | ( () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';' ) | ( (lv_activity_10_0= ruleActivity ) ) | this_UsecaseExpression_11= ruleUsecaseExpression | this_Stereotype_12= ruleStereotype | this_MachineLearning_13= ruleMachineLearning ) )
            // InternalMobile.g:2199:2: (this_Parameter_0= ruleParameter | this_Precondition_1= rulePrecondition | ( () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' ) | ( () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';' ) | ( (lv_activity_10_0= ruleActivity ) ) | this_UsecaseExpression_11= ruleUsecaseExpression | this_Stereotype_12= ruleStereotype | this_MachineLearning_13= ruleMachineLearning )
            {
            // InternalMobile.g:2199:2: (this_Parameter_0= ruleParameter | this_Precondition_1= rulePrecondition | ( () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' ) | ( () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';' ) | ( (lv_activity_10_0= ruleActivity ) ) | this_UsecaseExpression_11= ruleUsecaseExpression | this_Stereotype_12= ruleStereotype | this_MachineLearning_13= ruleMachineLearning )
            int alt37=8;
            switch ( input.LA(1) ) {
            case 78:
                {
                alt37=1;
                }
                break;
            case 79:
                {
                alt37=2;
                }
                break;
            case 25:
                {
                alt37=3;
                }
                break;
            case 77:
                {
                alt37=4;
                }
                break;
            case 76:
                {
                alt37=5;
                }
                break;
            case 80:
                {
                alt37=6;
                }
                break;
            case 40:
                {
                alt37=7;
                }
                break;
            case 65:
                {
                alt37=8;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 37, 0, input);

                throw nvae;
            }

            switch (alt37) {
                case 1 :
                    // InternalMobile.g:2200:3: this_Parameter_0= ruleParameter
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUsecaseBodyElementAccess().getParameterParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Parameter_0=ruleParameter();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Parameter_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:2209:3: this_Precondition_1= rulePrecondition
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUsecaseBodyElementAccess().getPreconditionParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Precondition_1=rulePrecondition();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Precondition_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:2218:3: ( () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' )
                    {
                    // InternalMobile.g:2218:3: ( () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';' )
                    // InternalMobile.g:2219:4: () otherlv_3= 'extends' ( (otherlv_4= RULE_ID ) ) otherlv_5= ';'
                    {
                    // InternalMobile.g:2219:4: ()
                    // InternalMobile.g:2220:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getUsecaseBodyElementAccess().getExtendsAction_2_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_3=(Token)match(input,25,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getUsecaseBodyElementAccess().getExtendsKeyword_2_1());
                      			
                    }
                    // InternalMobile.g:2230:4: ( (otherlv_4= RULE_ID ) )
                    // InternalMobile.g:2231:5: (otherlv_4= RULE_ID )
                    {
                    // InternalMobile.g:2231:5: (otherlv_4= RULE_ID )
                    // InternalMobile.g:2232:6: otherlv_4= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getUsecaseBodyElementRule());
                      						}
                      					
                    }
                    otherlv_4=(Token)match(input,RULE_ID,FOLLOW_7); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_4, grammarAccess.getUsecaseBodyElementAccess().getExtendsUsecaseCrossReference_2_2_0());
                      					
                    }

                    }


                    }

                    otherlv_5=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getUsecaseBodyElementAccess().getSemicolonKeyword_2_3());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:2249:3: ( () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';' )
                    {
                    // InternalMobile.g:2249:3: ( () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';' )
                    // InternalMobile.g:2250:4: () otherlv_7= 'extendBy' ( (otherlv_8= RULE_ID ) ) otherlv_9= ';'
                    {
                    // InternalMobile.g:2250:4: ()
                    // InternalMobile.g:2251:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getUsecaseBodyElementAccess().getExtendedByAction_3_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_7=(Token)match(input,77,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getUsecaseBodyElementAccess().getExtendByKeyword_3_1());
                      			
                    }
                    // InternalMobile.g:2261:4: ( (otherlv_8= RULE_ID ) )
                    // InternalMobile.g:2262:5: (otherlv_8= RULE_ID )
                    {
                    // InternalMobile.g:2262:5: (otherlv_8= RULE_ID )
                    // InternalMobile.g:2263:6: otherlv_8= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getUsecaseBodyElementRule());
                      						}
                      					
                    }
                    otherlv_8=(Token)match(input,RULE_ID,FOLLOW_7); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_8, grammarAccess.getUsecaseBodyElementAccess().getExtendbyUsecaseCrossReference_3_2_0());
                      					
                    }

                    }


                    }

                    otherlv_9=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getUsecaseBodyElementAccess().getSemicolonKeyword_3_3());
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:2280:3: ( (lv_activity_10_0= ruleActivity ) )
                    {
                    // InternalMobile.g:2280:3: ( (lv_activity_10_0= ruleActivity ) )
                    // InternalMobile.g:2281:4: (lv_activity_10_0= ruleActivity )
                    {
                    // InternalMobile.g:2281:4: (lv_activity_10_0= ruleActivity )
                    // InternalMobile.g:2282:5: lv_activity_10_0= ruleActivity
                    {
                    if ( state.backtracking==0 ) {

                      					newCompositeNode(grammarAccess.getUsecaseBodyElementAccess().getActivityActivityParserRuleCall_4_0());
                      				
                    }
                    pushFollow(FOLLOW_2);
                    lv_activity_10_0=ruleActivity();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElementForParent(grammarAccess.getUsecaseBodyElementRule());
                      					}
                      					set(
                      						current,
                      						"activity",
                      						lv_activity_10_0,
                      						"org.xtext.example.Mobile.Activity");
                      					afterParserOrEnumRuleCall();
                      				
                    }

                    }


                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:2300:3: this_UsecaseExpression_11= ruleUsecaseExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUsecaseBodyElementAccess().getUsecaseExpressionParserRuleCall_5());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_UsecaseExpression_11=ruleUsecaseExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_UsecaseExpression_11;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 7 :
                    // InternalMobile.g:2309:3: this_Stereotype_12= ruleStereotype
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUsecaseBodyElementAccess().getStereotypeParserRuleCall_6());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Stereotype_12=ruleStereotype();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Stereotype_12;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 8 :
                    // InternalMobile.g:2318:3: this_MachineLearning_13= ruleMachineLearning
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getUsecaseBodyElementAccess().getMachineLearningParserRuleCall_7());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_MachineLearning_13=ruleMachineLearning();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_MachineLearning_13;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUsecaseBodyElement"


    // $ANTLR start "entryRuleParameter"
    // InternalMobile.g:2330:1: entryRuleParameter returns [EObject current=null] : iv_ruleParameter= ruleParameter EOF ;
    public final EObject entryRuleParameter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParameter = null;


        try {
            // InternalMobile.g:2330:50: (iv_ruleParameter= ruleParameter EOF )
            // InternalMobile.g:2331:2: iv_ruleParameter= ruleParameter EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getParameterRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleParameter=ruleParameter();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleParameter; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleParameter"


    // $ANTLR start "ruleParameter"
    // InternalMobile.g:2337:1: ruleParameter returns [EObject current=null] : (otherlv_0= 'parameter' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= ';' ) ;
    public final EObject ruleParameter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_type_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2343:2: ( (otherlv_0= 'parameter' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= ';' ) )
            // InternalMobile.g:2344:2: (otherlv_0= 'parameter' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= ';' )
            {
            // InternalMobile.g:2344:2: (otherlv_0= 'parameter' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= ';' )
            // InternalMobile.g:2345:3: otherlv_0= 'parameter' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= ';'
            {
            otherlv_0=(Token)match(input,78,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getParameterAccess().getParameterKeyword_0());
              		
            }
            // InternalMobile.g:2349:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:2350:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:2350:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:2351:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getParameterAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getParameterRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getParameterAccess().getColonKeyword_2());
              		
            }
            // InternalMobile.g:2371:3: ( (lv_type_3_0= ruleType ) )
            // InternalMobile.g:2372:4: (lv_type_3_0= ruleType )
            {
            // InternalMobile.g:2372:4: (lv_type_3_0= ruleType )
            // InternalMobile.g:2373:5: lv_type_3_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getParameterAccess().getTypeTypeParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_7);
            lv_type_3_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getParameterRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_3_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getParameterAccess().getSemicolonKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleParameter"


    // $ANTLR start "entryRulePrecondition"
    // InternalMobile.g:2398:1: entryRulePrecondition returns [EObject current=null] : iv_rulePrecondition= rulePrecondition EOF ;
    public final EObject entryRulePrecondition() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrecondition = null;


        try {
            // InternalMobile.g:2398:53: (iv_rulePrecondition= rulePrecondition EOF )
            // InternalMobile.g:2399:2: iv_rulePrecondition= rulePrecondition EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getPreconditionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_rulePrecondition=rulePrecondition();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_rulePrecondition; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePrecondition"


    // $ANTLR start "rulePrecondition"
    // InternalMobile.g:2405:1: rulePrecondition returns [EObject current=null] : (otherlv_0= 'precondition' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= ';' ) ;
    public final EObject rulePrecondition() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2411:2: ( (otherlv_0= 'precondition' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= ';' ) )
            // InternalMobile.g:2412:2: (otherlv_0= 'precondition' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= ';' )
            {
            // InternalMobile.g:2412:2: (otherlv_0= 'precondition' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= ';' )
            // InternalMobile.g:2413:3: otherlv_0= 'precondition' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,79,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getPreconditionAccess().getPreconditionKeyword_0());
              		
            }
            // InternalMobile.g:2417:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalMobile.g:2418:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalMobile.g:2418:4: (lv_expression_1_0= ruleExpression )
            // InternalMobile.g:2419:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getPreconditionAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_7);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getPreconditionRule());
              					}
              					set(
              						current,
              						"expression",
              						lv_expression_1_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getPreconditionAccess().getSemicolonKeyword_2());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrecondition"


    // $ANTLR start "entryRuleUsecaseExpression"
    // InternalMobile.g:2444:1: entryRuleUsecaseExpression returns [EObject current=null] : iv_ruleUsecaseExpression= ruleUsecaseExpression EOF ;
    public final EObject entryRuleUsecaseExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUsecaseExpression = null;


        try {
            // InternalMobile.g:2444:58: (iv_ruleUsecaseExpression= ruleUsecaseExpression EOF )
            // InternalMobile.g:2445:2: iv_ruleUsecaseExpression= ruleUsecaseExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUsecaseExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUsecaseExpression=ruleUsecaseExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUsecaseExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUsecaseExpression"


    // $ANTLR start "ruleUsecaseExpression"
    // InternalMobile.g:2451:1: ruleUsecaseExpression returns [EObject current=null] : (otherlv_0= '::' ( (lv_expression_1_0= ruleExpression ) ) ) ;
    public final EObject ruleUsecaseExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_expression_1_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2457:2: ( (otherlv_0= '::' ( (lv_expression_1_0= ruleExpression ) ) ) )
            // InternalMobile.g:2458:2: (otherlv_0= '::' ( (lv_expression_1_0= ruleExpression ) ) )
            {
            // InternalMobile.g:2458:2: (otherlv_0= '::' ( (lv_expression_1_0= ruleExpression ) ) )
            // InternalMobile.g:2459:3: otherlv_0= '::' ( (lv_expression_1_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,80,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getUsecaseExpressionAccess().getColonColonKeyword_0());
              		
            }
            // InternalMobile.g:2463:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalMobile.g:2464:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalMobile.g:2464:4: (lv_expression_1_0= ruleExpression )
            // InternalMobile.g:2465:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getUsecaseExpressionAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getUsecaseExpressionRule());
              					}
              					set(
              						current,
              						"expression",
              						lv_expression_1_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUsecaseExpression"


    // $ANTLR start "entryRuleEnumLiteral"
    // InternalMobile.g:2486:1: entryRuleEnumLiteral returns [EObject current=null] : iv_ruleEnumLiteral= ruleEnumLiteral EOF ;
    public final EObject entryRuleEnumLiteral() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEnumLiteral = null;


        try {
            // InternalMobile.g:2486:52: (iv_ruleEnumLiteral= ruleEnumLiteral EOF )
            // InternalMobile.g:2487:2: iv_ruleEnumLiteral= ruleEnumLiteral EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEnumLiteralRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEnumLiteral=ruleEnumLiteral();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEnumLiteral; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnumLiteral"


    // $ANTLR start "ruleEnumLiteral"
    // InternalMobile.g:2493:1: ruleEnumLiteral returns [EObject current=null] : (otherlv_0= 'literal' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ';' ) ;
    public final EObject ruleEnumLiteral() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalMobile.g:2499:2: ( (otherlv_0= 'literal' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ';' ) )
            // InternalMobile.g:2500:2: (otherlv_0= 'literal' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ';' )
            {
            // InternalMobile.g:2500:2: (otherlv_0= 'literal' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ';' )
            // InternalMobile.g:2501:3: otherlv_0= 'literal' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,81,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getEnumLiteralAccess().getLiteralKeyword_0());
              		
            }
            // InternalMobile.g:2505:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:2506:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:2506:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:2507:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getEnumLiteralAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getEnumLiteralRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getEnumLiteralAccess().getSemicolonKeyword_2());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnumLiteral"


    // $ANTLR start "entryRuleType"
    // InternalMobile.g:2531:1: entryRuleType returns [EObject current=null] : iv_ruleType= ruleType EOF ;
    public final EObject entryRuleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleType = null;


        try {
            // InternalMobile.g:2531:45: (iv_ruleType= ruleType EOF )
            // InternalMobile.g:2532:2: iv_ruleType= ruleType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleType=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleType; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleType"


    // $ANTLR start "ruleType"
    // InternalMobile.g:2538:1: ruleType returns [EObject current=null] : (this_DataType_0= ruleDataType | ( (otherlv_1= RULE_ID ) ) | this_Collection_2= ruleCollection ) ;
    public final EObject ruleType() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        EObject this_DataType_0 = null;

        EObject this_Collection_2 = null;



        	enterRule();

        try {
            // InternalMobile.g:2544:2: ( (this_DataType_0= ruleDataType | ( (otherlv_1= RULE_ID ) ) | this_Collection_2= ruleCollection ) )
            // InternalMobile.g:2545:2: (this_DataType_0= ruleDataType | ( (otherlv_1= RULE_ID ) ) | this_Collection_2= ruleCollection )
            {
            // InternalMobile.g:2545:2: (this_DataType_0= ruleDataType | ( (otherlv_1= RULE_ID ) ) | this_Collection_2= ruleCollection )
            int alt38=3;
            switch ( input.LA(1) ) {
            case 69:
            case 158:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
                {
                alt38=1;
                }
                break;
            case RULE_ID:
                {
                alt38=2;
                }
                break;
            case 82:
            case 83:
            case 84:
            case 85:
                {
                alt38=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 38, 0, input);

                throw nvae;
            }

            switch (alt38) {
                case 1 :
                    // InternalMobile.g:2546:3: this_DataType_0= ruleDataType
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getTypeAccess().getDataTypeParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_DataType_0=ruleDataType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_DataType_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:2555:3: ( (otherlv_1= RULE_ID ) )
                    {
                    // InternalMobile.g:2555:3: ( (otherlv_1= RULE_ID ) )
                    // InternalMobile.g:2556:4: (otherlv_1= RULE_ID )
                    {
                    // InternalMobile.g:2556:4: (otherlv_1= RULE_ID )
                    // InternalMobile.g:2557:5: otherlv_1= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElement(grammarAccess.getTypeRule());
                      					}
                      				
                    }
                    otherlv_1=(Token)match(input,RULE_ID,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					newLeafNode(otherlv_1, grammarAccess.getTypeAccess().getRefClassifierCrossReference_1_0());
                      				
                    }

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:2569:3: this_Collection_2= ruleCollection
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getTypeAccess().getCollectionParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Collection_2=ruleCollection();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Collection_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleType"


    // $ANTLR start "entryRuleDataType"
    // InternalMobile.g:2581:1: entryRuleDataType returns [EObject current=null] : iv_ruleDataType= ruleDataType EOF ;
    public final EObject entryRuleDataType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDataType = null;


        try {
            // InternalMobile.g:2581:49: (iv_ruleDataType= ruleDataType EOF )
            // InternalMobile.g:2582:2: iv_ruleDataType= ruleDataType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getDataTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleDataType=ruleDataType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleDataType; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDataType"


    // $ANTLR start "ruleDataType"
    // InternalMobile.g:2588:1: ruleDataType returns [EObject current=null] : ( (lv_dataType_0_0= ruleDatatypes ) ) ;
    public final EObject ruleDataType() throws RecognitionException {
        EObject current = null;

        Enumerator lv_dataType_0_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2594:2: ( ( (lv_dataType_0_0= ruleDatatypes ) ) )
            // InternalMobile.g:2595:2: ( (lv_dataType_0_0= ruleDatatypes ) )
            {
            // InternalMobile.g:2595:2: ( (lv_dataType_0_0= ruleDatatypes ) )
            // InternalMobile.g:2596:3: (lv_dataType_0_0= ruleDatatypes )
            {
            // InternalMobile.g:2596:3: (lv_dataType_0_0= ruleDatatypes )
            // InternalMobile.g:2597:4: lv_dataType_0_0= ruleDatatypes
            {
            if ( state.backtracking==0 ) {

              				newCompositeNode(grammarAccess.getDataTypeAccess().getDataTypeDatatypesEnumRuleCall_0());
              			
            }
            pushFollow(FOLLOW_2);
            lv_dataType_0_0=ruleDatatypes();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				if (current==null) {
              					current = createModelElementForParent(grammarAccess.getDataTypeRule());
              				}
              				set(
              					current,
              					"dataType",
              					lv_dataType_0_0,
              					"org.xtext.example.Mobile.Datatypes");
              				afterParserOrEnumRuleCall();
              			
            }

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDataType"


    // $ANTLR start "entryRuleCollection"
    // InternalMobile.g:2617:1: entryRuleCollection returns [EObject current=null] : iv_ruleCollection= ruleCollection EOF ;
    public final EObject entryRuleCollection() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCollection = null;


        try {
            // InternalMobile.g:2617:51: (iv_ruleCollection= ruleCollection EOF )
            // InternalMobile.g:2618:2: iv_ruleCollection= ruleCollection EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getCollectionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleCollection=ruleCollection();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleCollection; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCollection"


    // $ANTLR start "ruleCollection"
    // InternalMobile.g:2624:1: ruleCollection returns [EObject current=null] : ( ( () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')' ) | ( () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')' ) | ( () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')' ) | ( () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')' ) ) ;
    public final EObject ruleCollection() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Token otherlv_16=null;
        Token otherlv_17=null;
        Token otherlv_19=null;
        Token otherlv_21=null;
        Token otherlv_23=null;
        Token otherlv_24=null;
        Token otherlv_26=null;
        Token otherlv_27=null;
        Token otherlv_29=null;
        Token otherlv_30=null;
        Enumerator lv_dataType_4_0 = null;

        Enumerator lv_dataType_10_0 = null;

        Enumerator lv_dataType_15_0 = null;

        Enumerator lv_dataType_18_0 = null;

        Enumerator lv_dataType2_20_0 = null;

        Enumerator lv_dataType_25_0 = null;

        Enumerator lv_dataType2_28_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:2630:2: ( ( ( () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')' ) | ( () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')' ) | ( () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')' ) | ( () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')' ) ) )
            // InternalMobile.g:2631:2: ( ( () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')' ) | ( () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')' ) | ( () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')' ) | ( () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')' ) )
            {
            // InternalMobile.g:2631:2: ( ( () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')' ) | ( () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')' ) | ( () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')' ) | ( () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')' ) )
            int alt44=4;
            switch ( input.LA(1) ) {
            case 82:
                {
                alt44=1;
                }
                break;
            case 83:
                {
                alt44=2;
                }
                break;
            case 84:
                {
                alt44=3;
                }
                break;
            case 85:
                {
                alt44=4;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 44, 0, input);

                throw nvae;
            }

            switch (alt44) {
                case 1 :
                    // InternalMobile.g:2632:3: ( () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')' )
                    {
                    // InternalMobile.g:2632:3: ( () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')' )
                    // InternalMobile.g:2633:4: () otherlv_1= 'Sequence' otherlv_2= '(' ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) ) otherlv_5= ')'
                    {
                    // InternalMobile.g:2633:4: ()
                    // InternalMobile.g:2634:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getCollectionAccess().getSequenceAction_0_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_1=(Token)match(input,82,FOLLOW_23); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_1, grammarAccess.getCollectionAccess().getSequenceKeyword_0_1());
                      			
                    }
                    otherlv_2=(Token)match(input,29,FOLLOW_44); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getCollectionAccess().getLeftParenthesisKeyword_0_2());
                      			
                    }
                    // InternalMobile.g:2648:4: ( ( (otherlv_3= RULE_ID ) ) | ( (lv_dataType_4_0= ruleDatatypes ) ) )
                    int alt39=2;
                    int LA39_0 = input.LA(1);

                    if ( (LA39_0==RULE_ID) ) {
                        alt39=1;
                    }
                    else if ( (LA39_0==69||(LA39_0>=158 && LA39_0<=165)) ) {
                        alt39=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 39, 0, input);

                        throw nvae;
                    }
                    switch (alt39) {
                        case 1 :
                            // InternalMobile.g:2649:5: ( (otherlv_3= RULE_ID ) )
                            {
                            // InternalMobile.g:2649:5: ( (otherlv_3= RULE_ID ) )
                            // InternalMobile.g:2650:6: (otherlv_3= RULE_ID )
                            {
                            // InternalMobile.g:2650:6: (otherlv_3= RULE_ID )
                            // InternalMobile.g:2651:7: otherlv_3= RULE_ID
                            {
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getCollectionRule());
                              							}
                              						
                            }
                            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_45); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(otherlv_3, grammarAccess.getCollectionAccess().getRefClassifierCrossReference_0_3_0_0());
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:2663:5: ( (lv_dataType_4_0= ruleDatatypes ) )
                            {
                            // InternalMobile.g:2663:5: ( (lv_dataType_4_0= ruleDatatypes ) )
                            // InternalMobile.g:2664:6: (lv_dataType_4_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2664:6: (lv_dataType_4_0= ruleDatatypes )
                            // InternalMobile.g:2665:7: lv_dataType_4_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getCollectionAccess().getDataTypeDatatypesEnumRuleCall_0_3_1_0());
                              						
                            }
                            pushFollow(FOLLOW_45);
                            lv_dataType_4_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getCollectionRule());
                              							}
                              							set(
                              								current,
                              								"dataType",
                              								lv_dataType_4_0,
                              								"org.xtext.example.Mobile.Datatypes");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    otherlv_5=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getCollectionAccess().getRightParenthesisKeyword_0_4());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:2689:3: ( () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')' )
                    {
                    // InternalMobile.g:2689:3: ( () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')' )
                    // InternalMobile.g:2690:4: () otherlv_7= 'Set' otherlv_8= '(' ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) ) otherlv_11= ')'
                    {
                    // InternalMobile.g:2690:4: ()
                    // InternalMobile.g:2691:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getCollectionAccess().getSetAction_1_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_7=(Token)match(input,83,FOLLOW_23); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getCollectionAccess().getSetKeyword_1_1());
                      			
                    }
                    otherlv_8=(Token)match(input,29,FOLLOW_44); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_8, grammarAccess.getCollectionAccess().getLeftParenthesisKeyword_1_2());
                      			
                    }
                    // InternalMobile.g:2705:4: ( ( (otherlv_9= RULE_ID ) ) | ( (lv_dataType_10_0= ruleDatatypes ) ) )
                    int alt40=2;
                    int LA40_0 = input.LA(1);

                    if ( (LA40_0==RULE_ID) ) {
                        alt40=1;
                    }
                    else if ( (LA40_0==69||(LA40_0>=158 && LA40_0<=165)) ) {
                        alt40=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 40, 0, input);

                        throw nvae;
                    }
                    switch (alt40) {
                        case 1 :
                            // InternalMobile.g:2706:5: ( (otherlv_9= RULE_ID ) )
                            {
                            // InternalMobile.g:2706:5: ( (otherlv_9= RULE_ID ) )
                            // InternalMobile.g:2707:6: (otherlv_9= RULE_ID )
                            {
                            // InternalMobile.g:2707:6: (otherlv_9= RULE_ID )
                            // InternalMobile.g:2708:7: otherlv_9= RULE_ID
                            {
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getCollectionRule());
                              							}
                              						
                            }
                            otherlv_9=(Token)match(input,RULE_ID,FOLLOW_45); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(otherlv_9, grammarAccess.getCollectionAccess().getRefClassifierCrossReference_1_3_0_0());
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:2720:5: ( (lv_dataType_10_0= ruleDatatypes ) )
                            {
                            // InternalMobile.g:2720:5: ( (lv_dataType_10_0= ruleDatatypes ) )
                            // InternalMobile.g:2721:6: (lv_dataType_10_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2721:6: (lv_dataType_10_0= ruleDatatypes )
                            // InternalMobile.g:2722:7: lv_dataType_10_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getCollectionAccess().getDataTypeDatatypesEnumRuleCall_1_3_1_0());
                              						
                            }
                            pushFollow(FOLLOW_45);
                            lv_dataType_10_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getCollectionRule());
                              							}
                              							set(
                              								current,
                              								"dataType",
                              								lv_dataType_10_0,
                              								"org.xtext.example.Mobile.Datatypes");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    otherlv_11=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_11, grammarAccess.getCollectionAccess().getRightParenthesisKeyword_1_4());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:2746:3: ( () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')' )
                    {
                    // InternalMobile.g:2746:3: ( () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')' )
                    // InternalMobile.g:2747:4: () otherlv_13= 'Map' otherlv_14= '(' ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) ) otherlv_21= ')'
                    {
                    // InternalMobile.g:2747:4: ()
                    // InternalMobile.g:2748:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getCollectionAccess().getMapAction_2_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_13=(Token)match(input,84,FOLLOW_23); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_13, grammarAccess.getCollectionAccess().getMapKeyword_2_1());
                      			
                    }
                    otherlv_14=(Token)match(input,29,FOLLOW_46); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_14, grammarAccess.getCollectionAccess().getLeftParenthesisKeyword_2_2());
                      			
                    }
                    // InternalMobile.g:2762:4: ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) )
                    int alt41=2;
                    alt41 = dfa41.predict(input);
                    switch (alt41) {
                        case 1 :
                            // InternalMobile.g:2763:5: ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) )
                            {
                            // InternalMobile.g:2763:5: ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) )
                            // InternalMobile.g:2764:6: ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) )
                            {
                            // InternalMobile.g:2764:6: ( (lv_dataType_15_0= ruleDatatypes ) )
                            // InternalMobile.g:2765:7: (lv_dataType_15_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2765:7: (lv_dataType_15_0= ruleDatatypes )
                            // InternalMobile.g:2766:8: lv_dataType_15_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              								newCompositeNode(grammarAccess.getCollectionAccess().getDataTypeDatatypesEnumRuleCall_2_3_0_0_0());
                              							
                            }
                            pushFollow(FOLLOW_47);
                            lv_dataType_15_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              								if (current==null) {
                              									current = createModelElementForParent(grammarAccess.getCollectionRule());
                              								}
                              								set(
                              									current,
                              									"dataType",
                              									lv_dataType_15_0,
                              									"org.xtext.example.Mobile.Datatypes");
                              								afterParserOrEnumRuleCall();
                              							
                            }

                            }


                            }

                            otherlv_16=(Token)match(input,30,FOLLOW_5); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              						newLeafNode(otherlv_16, grammarAccess.getCollectionAccess().getCommaKeyword_2_3_0_1());
                              					
                            }
                            // InternalMobile.g:2787:6: ( (otherlv_17= RULE_ID ) )
                            // InternalMobile.g:2788:7: (otherlv_17= RULE_ID )
                            {
                            // InternalMobile.g:2788:7: (otherlv_17= RULE_ID )
                            // InternalMobile.g:2789:8: otherlv_17= RULE_ID
                            {
                            if ( state.backtracking==0 ) {

                              								if (current==null) {
                              									current = createModelElement(grammarAccess.getCollectionRule());
                              								}
                              							
                            }
                            otherlv_17=(Token)match(input,RULE_ID,FOLLOW_45); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              								newLeafNode(otherlv_17, grammarAccess.getCollectionAccess().getRefClassifierCrossReference_2_3_0_2_0());
                              							
                            }

                            }


                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:2802:5: ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) )
                            {
                            // InternalMobile.g:2802:5: ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) )
                            // InternalMobile.g:2803:6: ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) )
                            {
                            // InternalMobile.g:2803:6: ( (lv_dataType_18_0= ruleDatatypes ) )
                            // InternalMobile.g:2804:7: (lv_dataType_18_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2804:7: (lv_dataType_18_0= ruleDatatypes )
                            // InternalMobile.g:2805:8: lv_dataType_18_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              								newCompositeNode(grammarAccess.getCollectionAccess().getDataTypeDatatypesEnumRuleCall_2_3_1_0_0());
                              							
                            }
                            pushFollow(FOLLOW_47);
                            lv_dataType_18_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              								if (current==null) {
                              									current = createModelElementForParent(grammarAccess.getCollectionRule());
                              								}
                              								set(
                              									current,
                              									"dataType",
                              									lv_dataType_18_0,
                              									"org.xtext.example.Mobile.Datatypes");
                              								afterParserOrEnumRuleCall();
                              							
                            }

                            }


                            }

                            otherlv_19=(Token)match(input,30,FOLLOW_46); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              						newLeafNode(otherlv_19, grammarAccess.getCollectionAccess().getCommaKeyword_2_3_1_1());
                              					
                            }
                            // InternalMobile.g:2826:6: ( (lv_dataType2_20_0= ruleDatatypes ) )
                            // InternalMobile.g:2827:7: (lv_dataType2_20_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2827:7: (lv_dataType2_20_0= ruleDatatypes )
                            // InternalMobile.g:2828:8: lv_dataType2_20_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              								newCompositeNode(grammarAccess.getCollectionAccess().getDataType2DatatypesEnumRuleCall_2_3_1_2_0());
                              							
                            }
                            pushFollow(FOLLOW_45);
                            lv_dataType2_20_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              								if (current==null) {
                              									current = createModelElementForParent(grammarAccess.getCollectionRule());
                              								}
                              								set(
                              									current,
                              									"dataType2",
                              									lv_dataType2_20_0,
                              									"org.xtext.example.Mobile.Datatypes");
                              								afterParserOrEnumRuleCall();
                              							
                            }

                            }


                            }


                            }


                            }
                            break;

                    }

                    otherlv_21=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_21, grammarAccess.getCollectionAccess().getRightParenthesisKeyword_2_4());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:2853:3: ( () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')' )
                    {
                    // InternalMobile.g:2853:3: ( () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')' )
                    // InternalMobile.g:2854:4: () otherlv_23= 'Function' otherlv_24= '(' ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) ) otherlv_27= ',' ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) ) otherlv_30= ')'
                    {
                    // InternalMobile.g:2854:4: ()
                    // InternalMobile.g:2855:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getCollectionAccess().getFunctionAction_3_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_23=(Token)match(input,85,FOLLOW_23); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_23, grammarAccess.getCollectionAccess().getFunctionKeyword_3_1());
                      			
                    }
                    otherlv_24=(Token)match(input,29,FOLLOW_44); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_24, grammarAccess.getCollectionAccess().getLeftParenthesisKeyword_3_2());
                      			
                    }
                    // InternalMobile.g:2869:4: ( ( (lv_dataType_25_0= ruleDatatypes ) ) | ( (otherlv_26= RULE_ID ) ) )
                    int alt42=2;
                    int LA42_0 = input.LA(1);

                    if ( (LA42_0==69||(LA42_0>=158 && LA42_0<=165)) ) {
                        alt42=1;
                    }
                    else if ( (LA42_0==RULE_ID) ) {
                        alt42=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 42, 0, input);

                        throw nvae;
                    }
                    switch (alt42) {
                        case 1 :
                            // InternalMobile.g:2870:5: ( (lv_dataType_25_0= ruleDatatypes ) )
                            {
                            // InternalMobile.g:2870:5: ( (lv_dataType_25_0= ruleDatatypes ) )
                            // InternalMobile.g:2871:6: (lv_dataType_25_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2871:6: (lv_dataType_25_0= ruleDatatypes )
                            // InternalMobile.g:2872:7: lv_dataType_25_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getCollectionAccess().getDataTypeDatatypesEnumRuleCall_3_3_0_0());
                              						
                            }
                            pushFollow(FOLLOW_47);
                            lv_dataType_25_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getCollectionRule());
                              							}
                              							set(
                              								current,
                              								"dataType",
                              								lv_dataType_25_0,
                              								"org.xtext.example.Mobile.Datatypes");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:2890:5: ( (otherlv_26= RULE_ID ) )
                            {
                            // InternalMobile.g:2890:5: ( (otherlv_26= RULE_ID ) )
                            // InternalMobile.g:2891:6: (otherlv_26= RULE_ID )
                            {
                            // InternalMobile.g:2891:6: (otherlv_26= RULE_ID )
                            // InternalMobile.g:2892:7: otherlv_26= RULE_ID
                            {
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getCollectionRule());
                              							}
                              						
                            }
                            otherlv_26=(Token)match(input,RULE_ID,FOLLOW_47); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(otherlv_26, grammarAccess.getCollectionAccess().getRefClassifierCrossReference_3_3_1_0());
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    otherlv_27=(Token)match(input,30,FOLLOW_44); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_27, grammarAccess.getCollectionAccess().getCommaKeyword_3_4());
                      			
                    }
                    // InternalMobile.g:2908:4: ( ( (lv_dataType2_28_0= ruleDatatypes ) ) | ( (otherlv_29= RULE_ID ) ) )
                    int alt43=2;
                    int LA43_0 = input.LA(1);

                    if ( (LA43_0==69||(LA43_0>=158 && LA43_0<=165)) ) {
                        alt43=1;
                    }
                    else if ( (LA43_0==RULE_ID) ) {
                        alt43=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 43, 0, input);

                        throw nvae;
                    }
                    switch (alt43) {
                        case 1 :
                            // InternalMobile.g:2909:5: ( (lv_dataType2_28_0= ruleDatatypes ) )
                            {
                            // InternalMobile.g:2909:5: ( (lv_dataType2_28_0= ruleDatatypes ) )
                            // InternalMobile.g:2910:6: (lv_dataType2_28_0= ruleDatatypes )
                            {
                            // InternalMobile.g:2910:6: (lv_dataType2_28_0= ruleDatatypes )
                            // InternalMobile.g:2911:7: lv_dataType2_28_0= ruleDatatypes
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getCollectionAccess().getDataType2DatatypesEnumRuleCall_3_5_0_0());
                              						
                            }
                            pushFollow(FOLLOW_45);
                            lv_dataType2_28_0=ruleDatatypes();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getCollectionRule());
                              							}
                              							set(
                              								current,
                              								"dataType2",
                              								lv_dataType2_28_0,
                              								"org.xtext.example.Mobile.Datatypes");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:2929:5: ( (otherlv_29= RULE_ID ) )
                            {
                            // InternalMobile.g:2929:5: ( (otherlv_29= RULE_ID ) )
                            // InternalMobile.g:2930:6: (otherlv_29= RULE_ID )
                            {
                            // InternalMobile.g:2930:6: (otherlv_29= RULE_ID )
                            // InternalMobile.g:2931:7: otherlv_29= RULE_ID
                            {
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getCollectionRule());
                              							}
                              						
                            }
                            otherlv_29=(Token)match(input,RULE_ID,FOLLOW_45); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(otherlv_29, grammarAccess.getCollectionAccess().getRef2ClassifierCrossReference_3_5_1_0());
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    otherlv_30=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_30, grammarAccess.getCollectionAccess().getRightParenthesisKeyword_3_6());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCollection"


    // $ANTLR start "entryRuleExpression"
    // InternalMobile.g:2952:1: entryRuleExpression returns [EObject current=null] : iv_ruleExpression= ruleExpression EOF ;
    public final EObject entryRuleExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExpression = null;


        try {
            // InternalMobile.g:2952:51: (iv_ruleExpression= ruleExpression EOF )
            // InternalMobile.g:2953:2: iv_ruleExpression= ruleExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleExpression=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExpression"


    // $ANTLR start "ruleExpression"
    // InternalMobile.g:2959:1: ruleExpression returns [EObject current=null] : (this_BasicExpression_0= ruleBasicExpression | this_ConditionalExpression_1= ruleConditionalExpression | this_LambdaExpression_2= ruleLambdaExpression | this_LetExpression_3= ruleLetExpression ) ;
    public final EObject ruleExpression() throws RecognitionException {
        EObject current = null;

        EObject this_BasicExpression_0 = null;

        EObject this_ConditionalExpression_1 = null;

        EObject this_LambdaExpression_2 = null;

        EObject this_LetExpression_3 = null;



        	enterRule();

        try {
            // InternalMobile.g:2965:2: ( (this_BasicExpression_0= ruleBasicExpression | this_ConditionalExpression_1= ruleConditionalExpression | this_LambdaExpression_2= ruleLambdaExpression | this_LetExpression_3= ruleLetExpression ) )
            // InternalMobile.g:2966:2: (this_BasicExpression_0= ruleBasicExpression | this_ConditionalExpression_1= ruleConditionalExpression | this_LambdaExpression_2= ruleLambdaExpression | this_LetExpression_3= ruleLetExpression )
            {
            // InternalMobile.g:2966:2: (this_BasicExpression_0= ruleBasicExpression | this_ConditionalExpression_1= ruleConditionalExpression | this_LambdaExpression_2= ruleLambdaExpression | this_LetExpression_3= ruleLetExpression )
            int alt45=4;
            switch ( input.LA(1) ) {
            case RULE_ID:
            case RULE_INT:
            case RULE_STRING:
            case 29:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 156:
            case 166:
            case 167:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
                {
                alt45=1;
                }
                break;
            case 86:
                {
                alt45=2;
                }
                break;
            case 90:
                {
                alt45=3;
                }
                break;
            case 92:
                {
                alt45=4;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 45, 0, input);

                throw nvae;
            }

            switch (alt45) {
                case 1 :
                    // InternalMobile.g:2967:3: this_BasicExpression_0= ruleBasicExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getExpressionAccess().getBasicExpressionParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BasicExpression_0=ruleBasicExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BasicExpression_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:2976:3: this_ConditionalExpression_1= ruleConditionalExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getExpressionAccess().getConditionalExpressionParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_ConditionalExpression_1=ruleConditionalExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_ConditionalExpression_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:2985:3: this_LambdaExpression_2= ruleLambdaExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getExpressionAccess().getLambdaExpressionParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_LambdaExpression_2=ruleLambdaExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_LambdaExpression_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:2994:3: this_LetExpression_3= ruleLetExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getExpressionAccess().getLetExpressionParserRuleCall_3());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_LetExpression_3=ruleLetExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_LetExpression_3;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExpression"


    // $ANTLR start "entryRuleConditionalExpression"
    // InternalMobile.g:3006:1: entryRuleConditionalExpression returns [EObject current=null] : iv_ruleConditionalExpression= ruleConditionalExpression EOF ;
    public final EObject entryRuleConditionalExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConditionalExpression = null;


        try {
            // InternalMobile.g:3006:62: (iv_ruleConditionalExpression= ruleConditionalExpression EOF )
            // InternalMobile.g:3007:2: iv_ruleConditionalExpression= ruleConditionalExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getConditionalExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleConditionalExpression=ruleConditionalExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleConditionalExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConditionalExpression"


    // $ANTLR start "ruleConditionalExpression"
    // InternalMobile.g:3013:1: ruleConditionalExpression returns [EObject current=null] : (otherlv_0= 'if' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_expression1_3_0= ruleExpression ) ) otherlv_4= 'else' ( (lv_expression2_5_0= ruleExpression ) ) otherlv_6= 'endif' ) ;
    public final EObject ruleConditionalExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        EObject lv_expression_1_0 = null;

        EObject lv_expression1_3_0 = null;

        EObject lv_expression2_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3019:2: ( (otherlv_0= 'if' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_expression1_3_0= ruleExpression ) ) otherlv_4= 'else' ( (lv_expression2_5_0= ruleExpression ) ) otherlv_6= 'endif' ) )
            // InternalMobile.g:3020:2: (otherlv_0= 'if' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_expression1_3_0= ruleExpression ) ) otherlv_4= 'else' ( (lv_expression2_5_0= ruleExpression ) ) otherlv_6= 'endif' )
            {
            // InternalMobile.g:3020:2: (otherlv_0= 'if' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_expression1_3_0= ruleExpression ) ) otherlv_4= 'else' ( (lv_expression2_5_0= ruleExpression ) ) otherlv_6= 'endif' )
            // InternalMobile.g:3021:3: otherlv_0= 'if' ( (lv_expression_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_expression1_3_0= ruleExpression ) ) otherlv_4= 'else' ( (lv_expression2_5_0= ruleExpression ) ) otherlv_6= 'endif'
            {
            otherlv_0=(Token)match(input,86,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getConditionalExpressionAccess().getIfKeyword_0());
              		
            }
            // InternalMobile.g:3025:3: ( (lv_expression_1_0= ruleExpression ) )
            // InternalMobile.g:3026:4: (lv_expression_1_0= ruleExpression )
            {
            // InternalMobile.g:3026:4: (lv_expression_1_0= ruleExpression )
            // InternalMobile.g:3027:5: lv_expression_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getConditionalExpressionAccess().getExpressionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_48);
            lv_expression_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getConditionalExpressionRule());
              					}
              					set(
              						current,
              						"expression",
              						lv_expression_1_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,87,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getConditionalExpressionAccess().getThenKeyword_2());
              		
            }
            // InternalMobile.g:3048:3: ( (lv_expression1_3_0= ruleExpression ) )
            // InternalMobile.g:3049:4: (lv_expression1_3_0= ruleExpression )
            {
            // InternalMobile.g:3049:4: (lv_expression1_3_0= ruleExpression )
            // InternalMobile.g:3050:5: lv_expression1_3_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getConditionalExpressionAccess().getExpression1ExpressionParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_49);
            lv_expression1_3_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getConditionalExpressionRule());
              					}
              					set(
              						current,
              						"expression1",
              						lv_expression1_3_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,88,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getConditionalExpressionAccess().getElseKeyword_4());
              		
            }
            // InternalMobile.g:3071:3: ( (lv_expression2_5_0= ruleExpression ) )
            // InternalMobile.g:3072:4: (lv_expression2_5_0= ruleExpression )
            {
            // InternalMobile.g:3072:4: (lv_expression2_5_0= ruleExpression )
            // InternalMobile.g:3073:5: lv_expression2_5_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getConditionalExpressionAccess().getExpression2ExpressionParserRuleCall_5_0());
              				
            }
            pushFollow(FOLLOW_50);
            lv_expression2_5_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getConditionalExpressionRule());
              					}
              					set(
              						current,
              						"expression2",
              						lv_expression2_5_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_6=(Token)match(input,89,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_6, grammarAccess.getConditionalExpressionAccess().getEndifKeyword_6());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConditionalExpression"


    // $ANTLR start "entryRuleLambdaExpression"
    // InternalMobile.g:3098:1: entryRuleLambdaExpression returns [EObject current=null] : iv_ruleLambdaExpression= ruleLambdaExpression EOF ;
    public final EObject entryRuleLambdaExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLambdaExpression = null;


        try {
            // InternalMobile.g:3098:57: (iv_ruleLambdaExpression= ruleLambdaExpression EOF )
            // InternalMobile.g:3099:2: iv_ruleLambdaExpression= ruleLambdaExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getLambdaExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleLambdaExpression=ruleLambdaExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleLambdaExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLambdaExpression"


    // $ANTLR start "ruleLambdaExpression"
    // InternalMobile.g:3105:1: ruleLambdaExpression returns [EObject current=null] : (otherlv_0= 'lambda' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= 'in' ( (lv_expression_5_0= ruleExpression ) ) ) ;
    public final EObject ruleLambdaExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_type_3_0 = null;

        EObject lv_expression_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3111:2: ( (otherlv_0= 'lambda' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= 'in' ( (lv_expression_5_0= ruleExpression ) ) ) )
            // InternalMobile.g:3112:2: (otherlv_0= 'lambda' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= 'in' ( (lv_expression_5_0= ruleExpression ) ) )
            {
            // InternalMobile.g:3112:2: (otherlv_0= 'lambda' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= 'in' ( (lv_expression_5_0= ruleExpression ) ) )
            // InternalMobile.g:3113:3: otherlv_0= 'lambda' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= 'in' ( (lv_expression_5_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,90,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getLambdaExpressionAccess().getLambdaKeyword_0());
              		
            }
            // InternalMobile.g:3117:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:3118:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:3118:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:3119:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getLambdaExpressionAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getLambdaExpressionRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getLambdaExpressionAccess().getColonKeyword_2());
              		
            }
            // InternalMobile.g:3139:3: ( (lv_type_3_0= ruleType ) )
            // InternalMobile.g:3140:4: (lv_type_3_0= ruleType )
            {
            // InternalMobile.g:3140:4: (lv_type_3_0= ruleType )
            // InternalMobile.g:3141:5: lv_type_3_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLambdaExpressionAccess().getTypeTypeParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_51);
            lv_type_3_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getLambdaExpressionRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_3_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,91,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getLambdaExpressionAccess().getInKeyword_4());
              		
            }
            // InternalMobile.g:3162:3: ( (lv_expression_5_0= ruleExpression ) )
            // InternalMobile.g:3163:4: (lv_expression_5_0= ruleExpression )
            {
            // InternalMobile.g:3163:4: (lv_expression_5_0= ruleExpression )
            // InternalMobile.g:3164:5: lv_expression_5_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLambdaExpressionAccess().getExpressionExpressionParserRuleCall_5_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_expression_5_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getLambdaExpressionRule());
              					}
              					set(
              						current,
              						"expression",
              						lv_expression_5_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLambdaExpression"


    // $ANTLR start "entryRuleLetExpression"
    // InternalMobile.g:3185:1: entryRuleLetExpression returns [EObject current=null] : iv_ruleLetExpression= ruleLetExpression EOF ;
    public final EObject entryRuleLetExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLetExpression = null;


        try {
            // InternalMobile.g:3185:54: (iv_ruleLetExpression= ruleLetExpression EOF )
            // InternalMobile.g:3186:2: iv_ruleLetExpression= ruleLetExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getLetExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleLetExpression=ruleLetExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleLetExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLetExpression"


    // $ANTLR start "ruleLetExpression"
    // InternalMobile.g:3192:1: ruleLetExpression returns [EObject current=null] : (otherlv_0= 'let' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= '=' ( (lv_expression_5_0= ruleExpression ) ) otherlv_6= 'in' ( (lv_expression1_7_0= ruleExpression ) ) ) ;
    public final EObject ruleLetExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        EObject lv_type_3_0 = null;

        EObject lv_expression_5_0 = null;

        EObject lv_expression1_7_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3198:2: ( (otherlv_0= 'let' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= '=' ( (lv_expression_5_0= ruleExpression ) ) otherlv_6= 'in' ( (lv_expression1_7_0= ruleExpression ) ) ) )
            // InternalMobile.g:3199:2: (otherlv_0= 'let' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= '=' ( (lv_expression_5_0= ruleExpression ) ) otherlv_6= 'in' ( (lv_expression1_7_0= ruleExpression ) ) )
            {
            // InternalMobile.g:3199:2: (otherlv_0= 'let' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= '=' ( (lv_expression_5_0= ruleExpression ) ) otherlv_6= 'in' ( (lv_expression1_7_0= ruleExpression ) ) )
            // InternalMobile.g:3200:3: otherlv_0= 'let' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) otherlv_4= '=' ( (lv_expression_5_0= ruleExpression ) ) otherlv_6= 'in' ( (lv_expression1_7_0= ruleExpression ) )
            {
            otherlv_0=(Token)match(input,92,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getLetExpressionAccess().getLetKeyword_0());
              		
            }
            // InternalMobile.g:3204:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:3205:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:3205:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:3206:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getLetExpressionAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getLetExpressionRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getLetExpressionAccess().getColonKeyword_2());
              		
            }
            // InternalMobile.g:3226:3: ( (lv_type_3_0= ruleType ) )
            // InternalMobile.g:3227:4: (lv_type_3_0= ruleType )
            {
            // InternalMobile.g:3227:4: (lv_type_3_0= ruleType )
            // InternalMobile.g:3228:5: lv_type_3_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLetExpressionAccess().getTypeTypeParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_52);
            lv_type_3_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getLetExpressionRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_3_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,63,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getLetExpressionAccess().getEqualsSignKeyword_4());
              		
            }
            // InternalMobile.g:3249:3: ( (lv_expression_5_0= ruleExpression ) )
            // InternalMobile.g:3250:4: (lv_expression_5_0= ruleExpression )
            {
            // InternalMobile.g:3250:4: (lv_expression_5_0= ruleExpression )
            // InternalMobile.g:3251:5: lv_expression_5_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLetExpressionAccess().getExpressionExpressionParserRuleCall_5_0());
              				
            }
            pushFollow(FOLLOW_51);
            lv_expression_5_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getLetExpressionRule());
              					}
              					set(
              						current,
              						"expression",
              						lv_expression_5_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_6=(Token)match(input,91,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_6, grammarAccess.getLetExpressionAccess().getInKeyword_6());
              		
            }
            // InternalMobile.g:3272:3: ( (lv_expression1_7_0= ruleExpression ) )
            // InternalMobile.g:3273:4: (lv_expression1_7_0= ruleExpression )
            {
            // InternalMobile.g:3273:4: (lv_expression1_7_0= ruleExpression )
            // InternalMobile.g:3274:5: lv_expression1_7_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getLetExpressionAccess().getExpression1ExpressionParserRuleCall_7_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_expression1_7_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getLetExpressionRule());
              					}
              					set(
              						current,
              						"expression1",
              						lv_expression1_7_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLetExpression"


    // $ANTLR start "entryRuleBasicExpression"
    // InternalMobile.g:3295:1: entryRuleBasicExpression returns [EObject current=null] : iv_ruleBasicExpression= ruleBasicExpression EOF ;
    public final EObject entryRuleBasicExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBasicExpression = null;


        try {
            // InternalMobile.g:3295:56: (iv_ruleBasicExpression= ruleBasicExpression EOF )
            // InternalMobile.g:3296:2: iv_ruleBasicExpression= ruleBasicExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBasicExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBasicExpression=ruleBasicExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBasicExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBasicExpression"


    // $ANTLR start "ruleBasicExpression"
    // InternalMobile.g:3302:1: ruleBasicExpression returns [EObject current=null] : this_OperationExpression_0= ruleOperationExpression ;
    public final EObject ruleBasicExpression() throws RecognitionException {
        EObject current = null;

        EObject this_OperationExpression_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3308:2: (this_OperationExpression_0= ruleOperationExpression )
            // InternalMobile.g:3309:2: this_OperationExpression_0= ruleOperationExpression
            {
            if ( state.backtracking==0 ) {

              		newCompositeNode(grammarAccess.getBasicExpressionAccess().getOperationExpressionParserRuleCall());
              	
            }
            pushFollow(FOLLOW_2);
            this_OperationExpression_0=ruleOperationExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              		current = this_OperationExpression_0;
              		afterParserOrEnumRuleCall();
              	
            }

            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBasicExpression"


    // $ANTLR start "entryRuleOperationExpression"
    // InternalMobile.g:3320:1: entryRuleOperationExpression returns [EObject current=null] : iv_ruleOperationExpression= ruleOperationExpression EOF ;
    public final EObject entryRuleOperationExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOperationExpression = null;


        try {
            // InternalMobile.g:3320:60: (iv_ruleOperationExpression= ruleOperationExpression EOF )
            // InternalMobile.g:3321:2: iv_ruleOperationExpression= ruleOperationExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getOperationExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleOperationExpression=ruleOperationExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleOperationExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleOperationExpression"


    // $ANTLR start "ruleOperationExpression"
    // InternalMobile.g:3327:1: ruleOperationExpression returns [EObject current=null] : (this_LogicalExpression_0= ruleLogicalExpression ( () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) ) )* ) ;
    public final EObject ruleOperationExpression() throws RecognitionException {
        EObject current = null;

        Token lv_op_2_1=null;
        Token lv_op_2_2=null;
        EObject this_LogicalExpression_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3333:2: ( (this_LogicalExpression_0= ruleLogicalExpression ( () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) ) )* ) )
            // InternalMobile.g:3334:2: (this_LogicalExpression_0= ruleLogicalExpression ( () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) ) )* )
            {
            // InternalMobile.g:3334:2: (this_LogicalExpression_0= ruleLogicalExpression ( () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) ) )* )
            // InternalMobile.g:3335:3: this_LogicalExpression_0= ruleLogicalExpression ( () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getOperationExpressionAccess().getLogicalExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_53);
            this_LogicalExpression_0=ruleLogicalExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_LogicalExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalMobile.g:3343:3: ( () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) ) )*
            loop47:
            do {
                int alt47=2;
                int LA47_0 = input.LA(1);

                if ( ((LA47_0>=93 && LA47_0<=94)) ) {
                    alt47=1;
                }


                switch (alt47) {
            	case 1 :
            	    // InternalMobile.g:3344:4: () ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) ) ( (lv_right_3_0= ruleLogicalExpression ) )
            	    {
            	    // InternalMobile.g:3344:4: ()
            	    // InternalMobile.g:3345:5: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      					current = forceCreateModelElementAndSet(
            	      						grammarAccess.getOperationExpressionAccess().getOperationExpressionLeftAction_1_0(),
            	      						current);
            	      				
            	    }

            	    }

            	    // InternalMobile.g:3351:4: ( ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) ) )
            	    // InternalMobile.g:3352:5: ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) )
            	    {
            	    // InternalMobile.g:3352:5: ( (lv_op_2_1= '..' | lv_op_2_2= '->' ) )
            	    // InternalMobile.g:3353:6: (lv_op_2_1= '..' | lv_op_2_2= '->' )
            	    {
            	    // InternalMobile.g:3353:6: (lv_op_2_1= '..' | lv_op_2_2= '->' )
            	    int alt46=2;
            	    int LA46_0 = input.LA(1);

            	    if ( (LA46_0==93) ) {
            	        alt46=1;
            	    }
            	    else if ( (LA46_0==94) ) {
            	        alt46=2;
            	    }
            	    else {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 46, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt46) {
            	        case 1 :
            	            // InternalMobile.g:3354:7: lv_op_2_1= '..'
            	            {
            	            lv_op_2_1=(Token)match(input,93,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_1, grammarAccess.getOperationExpressionAccess().getOpFullStopFullStopKeyword_1_1_0_0());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getOperationExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_1, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 2 :
            	            // InternalMobile.g:3365:7: lv_op_2_2= '->'
            	            {
            	            lv_op_2_2=(Token)match(input,94,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_2, grammarAccess.getOperationExpressionAccess().getOpHyphenMinusGreaterThanSignKeyword_1_1_0_1());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getOperationExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_2, null);
            	              						
            	            }

            	            }
            	            break;

            	    }


            	    }


            	    }

            	    // InternalMobile.g:3378:4: ( (lv_right_3_0= ruleLogicalExpression ) )
            	    // InternalMobile.g:3379:5: (lv_right_3_0= ruleLogicalExpression )
            	    {
            	    // InternalMobile.g:3379:5: (lv_right_3_0= ruleLogicalExpression )
            	    // InternalMobile.g:3380:6: lv_right_3_0= ruleLogicalExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getOperationExpressionAccess().getRightLogicalExpressionParserRuleCall_1_2_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_53);
            	    lv_right_3_0=ruleLogicalExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getOperationExpressionRule());
            	      						}
            	      						set(
            	      							current,
            	      							"right",
            	      							lv_right_3_0,
            	      							"org.xtext.example.Mobile.LogicalExpression");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop47;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOperationExpression"


    // $ANTLR start "entryRuleLogicalExpression"
    // InternalMobile.g:3402:1: entryRuleLogicalExpression returns [EObject current=null] : iv_ruleLogicalExpression= ruleLogicalExpression EOF ;
    public final EObject entryRuleLogicalExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLogicalExpression = null;


        try {
            // InternalMobile.g:3402:58: (iv_ruleLogicalExpression= ruleLogicalExpression EOF )
            // InternalMobile.g:3403:2: iv_ruleLogicalExpression= ruleLogicalExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getLogicalExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleLogicalExpression=ruleLogicalExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleLogicalExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLogicalExpression"


    // $ANTLR start "ruleLogicalExpression"
    // InternalMobile.g:3409:1: ruleLogicalExpression returns [EObject current=null] : (this_EqualityExpression_0= ruleEqualityExpression ( () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) ) )* ) ;
    public final EObject ruleLogicalExpression() throws RecognitionException {
        EObject current = null;

        Token lv_op_2_1=null;
        Token lv_op_2_2=null;
        EObject this_EqualityExpression_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3415:2: ( (this_EqualityExpression_0= ruleEqualityExpression ( () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) ) )* ) )
            // InternalMobile.g:3416:2: (this_EqualityExpression_0= ruleEqualityExpression ( () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) ) )* )
            {
            // InternalMobile.g:3416:2: (this_EqualityExpression_0= ruleEqualityExpression ( () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) ) )* )
            // InternalMobile.g:3417:3: this_EqualityExpression_0= ruleEqualityExpression ( () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getLogicalExpressionAccess().getEqualityExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_54);
            this_EqualityExpression_0=ruleEqualityExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_EqualityExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalMobile.g:3425:3: ( () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) ) )*
            loop49:
            do {
                int alt49=2;
                int LA49_0 = input.LA(1);

                if ( ((LA49_0>=95 && LA49_0<=96)) ) {
                    alt49=1;
                }


                switch (alt49) {
            	case 1 :
            	    // InternalMobile.g:3426:4: () ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) ) ( (lv_right_3_0= ruleEqualityExpression ) )
            	    {
            	    // InternalMobile.g:3426:4: ()
            	    // InternalMobile.g:3427:5: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      					current = forceCreateModelElementAndSet(
            	      						grammarAccess.getLogicalExpressionAccess().getLogicalExpressionLeftAction_1_0(),
            	      						current);
            	      				
            	    }

            	    }

            	    // InternalMobile.g:3433:4: ( ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) ) )
            	    // InternalMobile.g:3434:5: ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) )
            	    {
            	    // InternalMobile.g:3434:5: ( (lv_op_2_1= '||' | lv_op_2_2= '&&' ) )
            	    // InternalMobile.g:3435:6: (lv_op_2_1= '||' | lv_op_2_2= '&&' )
            	    {
            	    // InternalMobile.g:3435:6: (lv_op_2_1= '||' | lv_op_2_2= '&&' )
            	    int alt48=2;
            	    int LA48_0 = input.LA(1);

            	    if ( (LA48_0==95) ) {
            	        alt48=1;
            	    }
            	    else if ( (LA48_0==96) ) {
            	        alt48=2;
            	    }
            	    else {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 48, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt48) {
            	        case 1 :
            	            // InternalMobile.g:3436:7: lv_op_2_1= '||'
            	            {
            	            lv_op_2_1=(Token)match(input,95,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_1, grammarAccess.getLogicalExpressionAccess().getOpVerticalLineVerticalLineKeyword_1_1_0_0());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getLogicalExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_1, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 2 :
            	            // InternalMobile.g:3447:7: lv_op_2_2= '&&'
            	            {
            	            lv_op_2_2=(Token)match(input,96,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_2, grammarAccess.getLogicalExpressionAccess().getOpAmpersandAmpersandKeyword_1_1_0_1());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getLogicalExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_2, null);
            	              						
            	            }

            	            }
            	            break;

            	    }


            	    }


            	    }

            	    // InternalMobile.g:3460:4: ( (lv_right_3_0= ruleEqualityExpression ) )
            	    // InternalMobile.g:3461:5: (lv_right_3_0= ruleEqualityExpression )
            	    {
            	    // InternalMobile.g:3461:5: (lv_right_3_0= ruleEqualityExpression )
            	    // InternalMobile.g:3462:6: lv_right_3_0= ruleEqualityExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getLogicalExpressionAccess().getRightEqualityExpressionParserRuleCall_1_2_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_54);
            	    lv_right_3_0=ruleEqualityExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getLogicalExpressionRule());
            	      						}
            	      						set(
            	      							current,
            	      							"right",
            	      							lv_right_3_0,
            	      							"org.xtext.example.Mobile.EqualityExpression");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop49;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLogicalExpression"


    // $ANTLR start "entryRuleEqualityExpression"
    // InternalMobile.g:3484:1: entryRuleEqualityExpression returns [EObject current=null] : iv_ruleEqualityExpression= ruleEqualityExpression EOF ;
    public final EObject entryRuleEqualityExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEqualityExpression = null;


        try {
            // InternalMobile.g:3484:59: (iv_ruleEqualityExpression= ruleEqualityExpression EOF )
            // InternalMobile.g:3485:2: iv_ruleEqualityExpression= ruleEqualityExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEqualityExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEqualityExpression=ruleEqualityExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEqualityExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEqualityExpression"


    // $ANTLR start "ruleEqualityExpression"
    // InternalMobile.g:3491:1: ruleEqualityExpression returns [EObject current=null] : (this_FactorExpression_0= ruleFactorExpression ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) ) )* ) ;
    public final EObject ruleEqualityExpression() throws RecognitionException {
        EObject current = null;

        Token lv_op_2_1=null;
        Token lv_op_2_2=null;
        Token lv_op_2_3=null;
        Token lv_op_2_4=null;
        Token lv_op_2_5=null;
        Token lv_op_2_6=null;
        EObject this_FactorExpression_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3497:2: ( (this_FactorExpression_0= ruleFactorExpression ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) ) )* ) )
            // InternalMobile.g:3498:2: (this_FactorExpression_0= ruleFactorExpression ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) ) )* )
            {
            // InternalMobile.g:3498:2: (this_FactorExpression_0= ruleFactorExpression ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) ) )* )
            // InternalMobile.g:3499:3: this_FactorExpression_0= ruleFactorExpression ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getEqualityExpressionAccess().getFactorExpressionParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_55);
            this_FactorExpression_0=ruleFactorExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_FactorExpression_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalMobile.g:3507:3: ( () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) ) )*
            loop51:
            do {
                int alt51=2;
                int LA51_0 = input.LA(1);

                if ( ((LA51_0>=97 && LA51_0<=102)) ) {
                    alt51=1;
                }


                switch (alt51) {
            	case 1 :
            	    // InternalMobile.g:3508:4: () ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) ) ( (lv_right_3_0= ruleFactorExpression ) )
            	    {
            	    // InternalMobile.g:3508:4: ()
            	    // InternalMobile.g:3509:5: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      					current = forceCreateModelElementAndSet(
            	      						grammarAccess.getEqualityExpressionAccess().getEqualityExpressionLeftAction_1_0(),
            	      						current);
            	      				
            	    }

            	    }

            	    // InternalMobile.g:3515:4: ( ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) ) )
            	    // InternalMobile.g:3516:5: ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) )
            	    {
            	    // InternalMobile.g:3516:5: ( (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' ) )
            	    // InternalMobile.g:3517:6: (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' )
            	    {
            	    // InternalMobile.g:3517:6: (lv_op_2_1= '==' | lv_op_2_2= '!=' | lv_op_2_3= '>=' | lv_op_2_4= '<=' | lv_op_2_5= '>' | lv_op_2_6= '<' )
            	    int alt50=6;
            	    switch ( input.LA(1) ) {
            	    case 97:
            	        {
            	        alt50=1;
            	        }
            	        break;
            	    case 98:
            	        {
            	        alt50=2;
            	        }
            	        break;
            	    case 99:
            	        {
            	        alt50=3;
            	        }
            	        break;
            	    case 100:
            	        {
            	        alt50=4;
            	        }
            	        break;
            	    case 101:
            	        {
            	        alt50=5;
            	        }
            	        break;
            	    case 102:
            	        {
            	        alt50=6;
            	        }
            	        break;
            	    default:
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 50, 0, input);

            	        throw nvae;
            	    }

            	    switch (alt50) {
            	        case 1 :
            	            // InternalMobile.g:3518:7: lv_op_2_1= '=='
            	            {
            	            lv_op_2_1=(Token)match(input,97,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_1, grammarAccess.getEqualityExpressionAccess().getOpEqualsSignEqualsSignKeyword_1_1_0_0());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getEqualityExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_1, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 2 :
            	            // InternalMobile.g:3529:7: lv_op_2_2= '!='
            	            {
            	            lv_op_2_2=(Token)match(input,98,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_2, grammarAccess.getEqualityExpressionAccess().getOpExclamationMarkEqualsSignKeyword_1_1_0_1());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getEqualityExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_2, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 3 :
            	            // InternalMobile.g:3540:7: lv_op_2_3= '>='
            	            {
            	            lv_op_2_3=(Token)match(input,99,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_3, grammarAccess.getEqualityExpressionAccess().getOpGreaterThanSignEqualsSignKeyword_1_1_0_2());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getEqualityExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_3, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 4 :
            	            // InternalMobile.g:3551:7: lv_op_2_4= '<='
            	            {
            	            lv_op_2_4=(Token)match(input,100,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_4, grammarAccess.getEqualityExpressionAccess().getOpLessThanSignEqualsSignKeyword_1_1_0_3());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getEqualityExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_4, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 5 :
            	            // InternalMobile.g:3562:7: lv_op_2_5= '>'
            	            {
            	            lv_op_2_5=(Token)match(input,101,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_5, grammarAccess.getEqualityExpressionAccess().getOpGreaterThanSignKeyword_1_1_0_4());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getEqualityExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_5, null);
            	              						
            	            }

            	            }
            	            break;
            	        case 6 :
            	            // InternalMobile.g:3573:7: lv_op_2_6= '<'
            	            {
            	            lv_op_2_6=(Token)match(input,102,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              							newLeafNode(lv_op_2_6, grammarAccess.getEqualityExpressionAccess().getOpLessThanSignKeyword_1_1_0_5());
            	              						
            	            }
            	            if ( state.backtracking==0 ) {

            	              							if (current==null) {
            	              								current = createModelElement(grammarAccess.getEqualityExpressionRule());
            	              							}
            	              							setWithLastConsumed(current, "op", lv_op_2_6, null);
            	              						
            	            }

            	            }
            	            break;

            	    }


            	    }


            	    }

            	    // InternalMobile.g:3586:4: ( (lv_right_3_0= ruleFactorExpression ) )
            	    // InternalMobile.g:3587:5: (lv_right_3_0= ruleFactorExpression )
            	    {
            	    // InternalMobile.g:3587:5: (lv_right_3_0= ruleFactorExpression )
            	    // InternalMobile.g:3588:6: lv_right_3_0= ruleFactorExpression
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getEqualityExpressionAccess().getRightFactorExpressionParserRuleCall_1_2_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_55);
            	    lv_right_3_0=ruleFactorExpression();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getEqualityExpressionRule());
            	      						}
            	      						set(
            	      							current,
            	      							"right",
            	      							lv_right_3_0,
            	      							"org.xtext.example.Mobile.FactorExpression");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop51;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEqualityExpression"


    // $ANTLR start "entryRuleFactorExpression"
    // InternalMobile.g:3610:1: entryRuleFactorExpression returns [EObject current=null] : iv_ruleFactorExpression= ruleFactorExpression EOF ;
    public final EObject entryRuleFactorExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFactorExpression = null;


        try {
            // InternalMobile.g:3610:57: (iv_ruleFactorExpression= ruleFactorExpression EOF )
            // InternalMobile.g:3611:2: iv_ruleFactorExpression= ruleFactorExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getFactorExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleFactorExpression=ruleFactorExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleFactorExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleFactorExpression"


    // $ANTLR start "ruleFactorExpression"
    // InternalMobile.g:3617:1: ruleFactorExpression returns [EObject current=null] : (this_Primary_0= rulePrimary ( ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) ) )* ) ;
    public final EObject ruleFactorExpression() throws RecognitionException {
        EObject current = null;

        Token lv_op_2_1=null;
        Token lv_op_2_2=null;
        Token lv_op_2_3=null;
        Token lv_op_2_4=null;
        EObject this_Primary_0 = null;

        EObject lv_right_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3623:2: ( (this_Primary_0= rulePrimary ( ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) ) )* ) )
            // InternalMobile.g:3624:2: (this_Primary_0= rulePrimary ( ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) ) )* )
            {
            // InternalMobile.g:3624:2: (this_Primary_0= rulePrimary ( ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) ) )* )
            // InternalMobile.g:3625:3: this_Primary_0= rulePrimary ( ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) ) )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getFactorExpressionAccess().getPrimaryParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_56);
            this_Primary_0=rulePrimary();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_Primary_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalMobile.g:3633:3: ( ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) ) )*
            loop53:
            do {
                int alt53=2;
                int LA53_0 = input.LA(1);

                if ( (LA53_0==74||(LA53_0>=103 && LA53_0<=105)) ) {
                    alt53=1;
                }


                switch (alt53) {
            	case 1 :
            	    // InternalMobile.g:3634:4: ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) ) ( (lv_right_3_0= rulePrimary ) )
            	    {
            	    // InternalMobile.g:3634:4: ( () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) ) )
            	    // InternalMobile.g:3635:5: () ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) )
            	    {
            	    // InternalMobile.g:3635:5: ()
            	    // InternalMobile.g:3636:6: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      						current = forceCreateModelElementAndSet(
            	      							grammarAccess.getFactorExpressionAccess().getFactorExpressionLeftAction_1_0_0(),
            	      							current);
            	      					
            	    }

            	    }

            	    // InternalMobile.g:3642:5: ( ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) ) )
            	    // InternalMobile.g:3643:6: ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) )
            	    {
            	    // InternalMobile.g:3643:6: ( (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' ) )
            	    // InternalMobile.g:3644:7: (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' )
            	    {
            	    // InternalMobile.g:3644:7: (lv_op_2_1= '*' | lv_op_2_2= '/' | lv_op_2_3= '+' | lv_op_2_4= '-' )
            	    int alt52=4;
            	    switch ( input.LA(1) ) {
            	    case 74:
            	        {
            	        alt52=1;
            	        }
            	        break;
            	    case 103:
            	        {
            	        alt52=2;
            	        }
            	        break;
            	    case 104:
            	        {
            	        alt52=3;
            	        }
            	        break;
            	    case 105:
            	        {
            	        alt52=4;
            	        }
            	        break;
            	    default:
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 52, 0, input);

            	        throw nvae;
            	    }

            	    switch (alt52) {
            	        case 1 :
            	            // InternalMobile.g:3645:8: lv_op_2_1= '*'
            	            {
            	            lv_op_2_1=(Token)match(input,74,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              								newLeafNode(lv_op_2_1, grammarAccess.getFactorExpressionAccess().getOpAsteriskKeyword_1_0_1_0_0());
            	              							
            	            }
            	            if ( state.backtracking==0 ) {

            	              								if (current==null) {
            	              									current = createModelElement(grammarAccess.getFactorExpressionRule());
            	              								}
            	              								setWithLastConsumed(current, "op", lv_op_2_1, null);
            	              							
            	            }

            	            }
            	            break;
            	        case 2 :
            	            // InternalMobile.g:3656:8: lv_op_2_2= '/'
            	            {
            	            lv_op_2_2=(Token)match(input,103,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              								newLeafNode(lv_op_2_2, grammarAccess.getFactorExpressionAccess().getOpSolidusKeyword_1_0_1_0_1());
            	              							
            	            }
            	            if ( state.backtracking==0 ) {

            	              								if (current==null) {
            	              									current = createModelElement(grammarAccess.getFactorExpressionRule());
            	              								}
            	              								setWithLastConsumed(current, "op", lv_op_2_2, null);
            	              							
            	            }

            	            }
            	            break;
            	        case 3 :
            	            // InternalMobile.g:3667:8: lv_op_2_3= '+'
            	            {
            	            lv_op_2_3=(Token)match(input,104,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              								newLeafNode(lv_op_2_3, grammarAccess.getFactorExpressionAccess().getOpPlusSignKeyword_1_0_1_0_2());
            	              							
            	            }
            	            if ( state.backtracking==0 ) {

            	              								if (current==null) {
            	              									current = createModelElement(grammarAccess.getFactorExpressionRule());
            	              								}
            	              								setWithLastConsumed(current, "op", lv_op_2_3, null);
            	              							
            	            }

            	            }
            	            break;
            	        case 4 :
            	            // InternalMobile.g:3678:8: lv_op_2_4= '-'
            	            {
            	            lv_op_2_4=(Token)match(input,105,FOLLOW_38); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              								newLeafNode(lv_op_2_4, grammarAccess.getFactorExpressionAccess().getOpHyphenMinusKeyword_1_0_1_0_3());
            	              							
            	            }
            	            if ( state.backtracking==0 ) {

            	              								if (current==null) {
            	              									current = createModelElement(grammarAccess.getFactorExpressionRule());
            	              								}
            	              								setWithLastConsumed(current, "op", lv_op_2_4, null);
            	              							
            	            }

            	            }
            	            break;

            	    }


            	    }


            	    }


            	    }

            	    // InternalMobile.g:3692:4: ( (lv_right_3_0= rulePrimary ) )
            	    // InternalMobile.g:3693:5: (lv_right_3_0= rulePrimary )
            	    {
            	    // InternalMobile.g:3693:5: (lv_right_3_0= rulePrimary )
            	    // InternalMobile.g:3694:6: lv_right_3_0= rulePrimary
            	    {
            	    if ( state.backtracking==0 ) {

            	      						newCompositeNode(grammarAccess.getFactorExpressionAccess().getRightPrimaryParserRuleCall_1_1_0());
            	      					
            	    }
            	    pushFollow(FOLLOW_56);
            	    lv_right_3_0=rulePrimary();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElementForParent(grammarAccess.getFactorExpressionRule());
            	      						}
            	      						set(
            	      							current,
            	      							"right",
            	      							lv_right_3_0,
            	      							"org.xtext.example.Mobile.Primary");
            	      						afterParserOrEnumRuleCall();
            	      					
            	    }

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop53;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFactorExpression"


    // $ANTLR start "entryRulePrimary"
    // InternalMobile.g:3716:1: entryRulePrimary returns [EObject current=null] : iv_rulePrimary= rulePrimary EOF ;
    public final EObject entryRulePrimary() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrimary = null;


        try {
            // InternalMobile.g:3716:48: (iv_rulePrimary= rulePrimary EOF )
            // InternalMobile.g:3717:2: iv_rulePrimary= rulePrimary EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getPrimaryRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_rulePrimary=rulePrimary();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_rulePrimary; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePrimary"


    // $ANTLR start "rulePrimary"
    // InternalMobile.g:3723:1: rulePrimary returns [EObject current=null] : ( ( () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')' ) | ( () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) ) ) | this_Atomic_7= ruleAtomic ) ;
    public final EObject rulePrimary() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_expression_2_0 = null;

        EObject lv_expression_6_0 = null;

        EObject this_Atomic_7 = null;



        	enterRule();

        try {
            // InternalMobile.g:3729:2: ( ( ( () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')' ) | ( () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) ) ) | this_Atomic_7= ruleAtomic ) )
            // InternalMobile.g:3730:2: ( ( () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')' ) | ( () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) ) ) | this_Atomic_7= ruleAtomic )
            {
            // InternalMobile.g:3730:2: ( ( () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')' ) | ( () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) ) ) | this_Atomic_7= ruleAtomic )
            int alt54=3;
            switch ( input.LA(1) ) {
            case 29:
                {
                int LA54_1 = input.LA(2);

                if ( ((LA54_1>=104 && LA54_1<=105)) ) {
                    alt54=3;
                }
                else if ( ((LA54_1>=RULE_ID && LA54_1<=RULE_STRING)||LA54_1==29||(LA54_1>=106 && LA54_1<=111)||LA54_1==156||(LA54_1>=166 && LA54_1<=218)) ) {
                    alt54=1;
                }
                else {
                    if (state.backtracking>0) {state.failed=true; return current;}
                    NoViableAltException nvae =
                        new NoViableAltException("", 54, 1, input);

                    throw nvae;
                }
                }
                break;
            case 106:
                {
                alt54=2;
                }
                break;
            case RULE_ID:
            case RULE_INT:
            case RULE_STRING:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 156:
            case 166:
            case 167:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
                {
                alt54=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 54, 0, input);

                throw nvae;
            }

            switch (alt54) {
                case 1 :
                    // InternalMobile.g:3731:3: ( () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')' )
                    {
                    // InternalMobile.g:3731:3: ( () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')' )
                    // InternalMobile.g:3732:4: () otherlv_1= '(' ( (lv_expression_2_0= ruleBasicExpression ) ) otherlv_3= ')'
                    {
                    // InternalMobile.g:3732:4: ()
                    // InternalMobile.g:3733:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getPrimaryAccess().getBractedExpressionAction_0_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_1=(Token)match(input,29,FOLLOW_38); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_1, grammarAccess.getPrimaryAccess().getLeftParenthesisKeyword_0_1());
                      			
                    }
                    // InternalMobile.g:3743:4: ( (lv_expression_2_0= ruleBasicExpression ) )
                    // InternalMobile.g:3744:5: (lv_expression_2_0= ruleBasicExpression )
                    {
                    // InternalMobile.g:3744:5: (lv_expression_2_0= ruleBasicExpression )
                    // InternalMobile.g:3745:6: lv_expression_2_0= ruleBasicExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getPrimaryAccess().getExpressionBasicExpressionParserRuleCall_0_2_0());
                      					
                    }
                    pushFollow(FOLLOW_45);
                    lv_expression_2_0=ruleBasicExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getPrimaryRule());
                      						}
                      						set(
                      							current,
                      							"expression",
                      							lv_expression_2_0,
                      							"org.xtext.example.Mobile.BasicExpression");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    otherlv_3=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getPrimaryAccess().getRightParenthesisKeyword_0_3());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:3768:3: ( () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) ) )
                    {
                    // InternalMobile.g:3768:3: ( () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) ) )
                    // InternalMobile.g:3769:4: () otherlv_5= '!' ( (lv_expression_6_0= rulePrimary ) )
                    {
                    // InternalMobile.g:3769:4: ()
                    // InternalMobile.g:3770:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getPrimaryAccess().getNotAction_1_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_5=(Token)match(input,106,FOLLOW_38); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getPrimaryAccess().getExclamationMarkKeyword_1_1());
                      			
                    }
                    // InternalMobile.g:3780:4: ( (lv_expression_6_0= rulePrimary ) )
                    // InternalMobile.g:3781:5: (lv_expression_6_0= rulePrimary )
                    {
                    // InternalMobile.g:3781:5: (lv_expression_6_0= rulePrimary )
                    // InternalMobile.g:3782:6: lv_expression_6_0= rulePrimary
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getPrimaryAccess().getExpressionPrimaryParserRuleCall_1_2_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_expression_6_0=rulePrimary();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getPrimaryRule());
                      						}
                      						set(
                      							current,
                      							"expression",
                      							lv_expression_6_0,
                      							"org.xtext.example.Mobile.Primary");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:3801:3: this_Atomic_7= ruleAtomic
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getPrimaryAccess().getAtomicParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Atomic_7=ruleAtomic();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Atomic_7;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrimary"


    // $ANTLR start "entryRuleAtomic"
    // InternalMobile.g:3813:1: entryRuleAtomic returns [EObject current=null] : iv_ruleAtomic= ruleAtomic EOF ;
    public final EObject entryRuleAtomic() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAtomic = null;


        try {
            // InternalMobile.g:3813:47: (iv_ruleAtomic= ruleAtomic EOF )
            // InternalMobile.g:3814:2: iv_ruleAtomic= ruleAtomic EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getAtomicRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleAtomic=ruleAtomic();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleAtomic; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAtomic"


    // $ANTLR start "ruleAtomic"
    // InternalMobile.g:3820:1: ruleAtomic returns [EObject current=null] : ( ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) ) | ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) ) | ( () ( (lv_value_5_0= RULE_INT ) ) ) | ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) ) | ( () ( (lv_value_11_0= RULE_STRING ) ) ) | ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) ) | ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) ) | ( () ( (lv_variable_17_0= ruleUsage ) ) ) | ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) ) | ( () otherlv_21= 'result' ) ) ;
    public final EObject ruleAtomic() throws RecognitionException {
        EObject current = null;

        Token lv_value_5_0=null;
        Token lv_value_7_0=null;
        Token otherlv_8=null;
        Token lv_value2_9_0=null;
        Token lv_value_11_0=null;
        Token lv_value_13_1=null;
        Token lv_value_13_2=null;
        Token otherlv_21=null;
        EObject lv_value_1_0 = null;

        EObject lv_value_3_0 = null;

        EObject lv_variable_15_0 = null;

        EObject lv_variable_17_0 = null;

        EObject lv_variable_19_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:3826:2: ( ( ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) ) | ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) ) | ( () ( (lv_value_5_0= RULE_INT ) ) ) | ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) ) | ( () ( (lv_value_11_0= RULE_STRING ) ) ) | ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) ) | ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) ) | ( () ( (lv_variable_17_0= ruleUsage ) ) ) | ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) ) | ( () otherlv_21= 'result' ) ) )
            // InternalMobile.g:3827:2: ( ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) ) | ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) ) | ( () ( (lv_value_5_0= RULE_INT ) ) ) | ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) ) | ( () ( (lv_value_11_0= RULE_STRING ) ) ) | ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) ) | ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) ) | ( () ( (lv_variable_17_0= ruleUsage ) ) ) | ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) ) | ( () otherlv_21= 'result' ) )
            {
            // InternalMobile.g:3827:2: ( ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) ) | ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) ) | ( () ( (lv_value_5_0= RULE_INT ) ) ) | ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) ) | ( () ( (lv_value_11_0= RULE_STRING ) ) ) | ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) ) | ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) ) | ( () ( (lv_variable_17_0= ruleUsage ) ) ) | ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) ) | ( () otherlv_21= 'result' ) )
            int alt56=10;
            alt56 = dfa56.predict(input);
            switch (alt56) {
                case 1 :
                    // InternalMobile.g:3828:3: ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) )
                    {
                    // InternalMobile.g:3828:3: ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) )
                    // InternalMobile.g:3829:4: () ( (lv_value_1_0= ruleSignedINTNumber ) )
                    {
                    // InternalMobile.g:3829:4: ()
                    // InternalMobile.g:3830:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getSignedINTAction_0_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:3836:4: ( (lv_value_1_0= ruleSignedINTNumber ) )
                    // InternalMobile.g:3837:5: (lv_value_1_0= ruleSignedINTNumber )
                    {
                    // InternalMobile.g:3837:5: (lv_value_1_0= ruleSignedINTNumber )
                    // InternalMobile.g:3838:6: lv_value_1_0= ruleSignedINTNumber
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getAtomicAccess().getValueSignedINTNumberParserRuleCall_0_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_value_1_0=ruleSignedINTNumber();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getAtomicRule());
                      						}
                      						set(
                      							current,
                      							"value",
                      							lv_value_1_0,
                      							"org.xtext.example.Mobile.SignedINTNumber");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:3857:3: ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) )
                    {
                    // InternalMobile.g:3857:3: ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) )
                    // InternalMobile.g:3858:4: () ( (lv_value_3_0= ruleSignedDoubleNumber ) )
                    {
                    // InternalMobile.g:3858:4: ()
                    // InternalMobile.g:3859:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getSignedDoubleAction_1_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:3865:4: ( (lv_value_3_0= ruleSignedDoubleNumber ) )
                    // InternalMobile.g:3866:5: (lv_value_3_0= ruleSignedDoubleNumber )
                    {
                    // InternalMobile.g:3866:5: (lv_value_3_0= ruleSignedDoubleNumber )
                    // InternalMobile.g:3867:6: lv_value_3_0= ruleSignedDoubleNumber
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getAtomicAccess().getValueSignedDoubleNumberParserRuleCall_1_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_value_3_0=ruleSignedDoubleNumber();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getAtomicRule());
                      						}
                      						set(
                      							current,
                      							"value",
                      							lv_value_3_0,
                      							"org.xtext.example.Mobile.SignedDoubleNumber");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:3886:3: ( () ( (lv_value_5_0= RULE_INT ) ) )
                    {
                    // InternalMobile.g:3886:3: ( () ( (lv_value_5_0= RULE_INT ) ) )
                    // InternalMobile.g:3887:4: () ( (lv_value_5_0= RULE_INT ) )
                    {
                    // InternalMobile.g:3887:4: ()
                    // InternalMobile.g:3888:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getIntegerConstantAction_2_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:3894:4: ( (lv_value_5_0= RULE_INT ) )
                    // InternalMobile.g:3895:5: (lv_value_5_0= RULE_INT )
                    {
                    // InternalMobile.g:3895:5: (lv_value_5_0= RULE_INT )
                    // InternalMobile.g:3896:6: lv_value_5_0= RULE_INT
                    {
                    lv_value_5_0=(Token)match(input,RULE_INT,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_value_5_0, grammarAccess.getAtomicAccess().getValueINTTerminalRuleCall_2_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getAtomicRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"value",
                      							lv_value_5_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:3914:3: ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) )
                    {
                    // InternalMobile.g:3914:3: ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) )
                    // InternalMobile.g:3915:4: () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) )
                    {
                    // InternalMobile.g:3915:4: ()
                    // InternalMobile.g:3916:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getDoubleConstantAction_3_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:3922:4: ( (lv_value_7_0= RULE_INT ) )
                    // InternalMobile.g:3923:5: (lv_value_7_0= RULE_INT )
                    {
                    // InternalMobile.g:3923:5: (lv_value_7_0= RULE_INT )
                    // InternalMobile.g:3924:6: lv_value_7_0= RULE_INT
                    {
                    lv_value_7_0=(Token)match(input,RULE_INT,FOLLOW_57); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_value_7_0, grammarAccess.getAtomicAccess().getValueINTTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getAtomicRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"value",
                      							lv_value_7_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }

                    otherlv_8=(Token)match(input,12,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_8, grammarAccess.getAtomicAccess().getFullStopKeyword_3_2());
                      			
                    }
                    // InternalMobile.g:3944:4: ( (lv_value2_9_0= RULE_INT ) )
                    // InternalMobile.g:3945:5: (lv_value2_9_0= RULE_INT )
                    {
                    // InternalMobile.g:3945:5: (lv_value2_9_0= RULE_INT )
                    // InternalMobile.g:3946:6: lv_value2_9_0= RULE_INT
                    {
                    lv_value2_9_0=(Token)match(input,RULE_INT,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_value2_9_0, grammarAccess.getAtomicAccess().getValue2INTTerminalRuleCall_3_3_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getAtomicRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"value2",
                      							lv_value2_9_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:3964:3: ( () ( (lv_value_11_0= RULE_STRING ) ) )
                    {
                    // InternalMobile.g:3964:3: ( () ( (lv_value_11_0= RULE_STRING ) ) )
                    // InternalMobile.g:3965:4: () ( (lv_value_11_0= RULE_STRING ) )
                    {
                    // InternalMobile.g:3965:4: ()
                    // InternalMobile.g:3966:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getStringConstantAction_4_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:3972:4: ( (lv_value_11_0= RULE_STRING ) )
                    // InternalMobile.g:3973:5: (lv_value_11_0= RULE_STRING )
                    {
                    // InternalMobile.g:3973:5: (lv_value_11_0= RULE_STRING )
                    // InternalMobile.g:3974:6: lv_value_11_0= RULE_STRING
                    {
                    lv_value_11_0=(Token)match(input,RULE_STRING,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_value_11_0, grammarAccess.getAtomicAccess().getValueSTRINGTerminalRuleCall_4_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getAtomicRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"value",
                      							lv_value_11_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:3992:3: ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) )
                    {
                    // InternalMobile.g:3992:3: ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) )
                    // InternalMobile.g:3993:4: () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) )
                    {
                    // InternalMobile.g:3993:4: ()
                    // InternalMobile.g:3994:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getBoolConstantAction_5_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:4000:4: ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) )
                    // InternalMobile.g:4001:5: ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) )
                    {
                    // InternalMobile.g:4001:5: ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) )
                    // InternalMobile.g:4002:6: (lv_value_13_1= 'true' | lv_value_13_2= 'false' )
                    {
                    // InternalMobile.g:4002:6: (lv_value_13_1= 'true' | lv_value_13_2= 'false' )
                    int alt55=2;
                    int LA55_0 = input.LA(1);

                    if ( (LA55_0==107) ) {
                        alt55=1;
                    }
                    else if ( (LA55_0==108) ) {
                        alt55=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 55, 0, input);

                        throw nvae;
                    }
                    switch (alt55) {
                        case 1 :
                            // InternalMobile.g:4003:7: lv_value_13_1= 'true'
                            {
                            lv_value_13_1=(Token)match(input,107,FOLLOW_2); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_value_13_1, grammarAccess.getAtomicAccess().getValueTrueKeyword_5_1_0_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getAtomicRule());
                              							}
                              							setWithLastConsumed(current, "value", lv_value_13_1, null);
                              						
                            }

                            }
                            break;
                        case 2 :
                            // InternalMobile.g:4014:7: lv_value_13_2= 'false'
                            {
                            lv_value_13_2=(Token)match(input,108,FOLLOW_2); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_value_13_2, grammarAccess.getAtomicAccess().getValueFalseKeyword_5_1_0_1());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getAtomicRule());
                              							}
                              							setWithLastConsumed(current, "value", lv_value_13_2, null);
                              						
                            }

                            }
                            break;

                    }


                    }


                    }


                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:4029:3: ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) )
                    {
                    // InternalMobile.g:4029:3: ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) )
                    // InternalMobile.g:4030:4: () ( (lv_variable_15_0= ruleReferenceExpressionElement ) )
                    {
                    // InternalMobile.g:4030:4: ()
                    // InternalMobile.g:4031:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getVariableRefAction_6_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:4037:4: ( (lv_variable_15_0= ruleReferenceExpressionElement ) )
                    // InternalMobile.g:4038:5: (lv_variable_15_0= ruleReferenceExpressionElement )
                    {
                    // InternalMobile.g:4038:5: (lv_variable_15_0= ruleReferenceExpressionElement )
                    // InternalMobile.g:4039:6: lv_variable_15_0= ruleReferenceExpressionElement
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getAtomicAccess().getVariableReferenceExpressionElementParserRuleCall_6_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_variable_15_0=ruleReferenceExpressionElement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getAtomicRule());
                      						}
                      						set(
                      							current,
                      							"variable",
                      							lv_variable_15_0,
                      							"org.xtext.example.Mobile.ReferenceExpressionElement");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:4058:3: ( () ( (lv_variable_17_0= ruleUsage ) ) )
                    {
                    // InternalMobile.g:4058:3: ( () ( (lv_variable_17_0= ruleUsage ) ) )
                    // InternalMobile.g:4059:4: () ( (lv_variable_17_0= ruleUsage ) )
                    {
                    // InternalMobile.g:4059:4: ()
                    // InternalMobile.g:4060:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getRefAction_7_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:4066:4: ( (lv_variable_17_0= ruleUsage ) )
                    // InternalMobile.g:4067:5: (lv_variable_17_0= ruleUsage )
                    {
                    // InternalMobile.g:4067:5: (lv_variable_17_0= ruleUsage )
                    // InternalMobile.g:4068:6: lv_variable_17_0= ruleUsage
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getAtomicAccess().getVariableUsageParserRuleCall_7_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_variable_17_0=ruleUsage();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getAtomicRule());
                      						}
                      						set(
                      							current,
                      							"variable",
                      							lv_variable_17_0,
                      							"org.xtext.example.Mobile.Usage");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 9 :
                    // InternalMobile.g:4087:3: ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) )
                    {
                    // InternalMobile.g:4087:3: ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) )
                    // InternalMobile.g:4088:4: () ( (lv_variable_19_0= ruleFactor2Expression ) )
                    {
                    // InternalMobile.g:4088:4: ()
                    // InternalMobile.g:4089:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getFactor2ExpressionRefAction_8_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:4095:4: ( (lv_variable_19_0= ruleFactor2Expression ) )
                    // InternalMobile.g:4096:5: (lv_variable_19_0= ruleFactor2Expression )
                    {
                    // InternalMobile.g:4096:5: (lv_variable_19_0= ruleFactor2Expression )
                    // InternalMobile.g:4097:6: lv_variable_19_0= ruleFactor2Expression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getAtomicAccess().getVariableFactor2ExpressionParserRuleCall_8_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_variable_19_0=ruleFactor2Expression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getAtomicRule());
                      						}
                      						set(
                      							current,
                      							"variable",
                      							lv_variable_19_0,
                      							"org.xtext.example.Mobile.Factor2Expression");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 10 :
                    // InternalMobile.g:4116:3: ( () otherlv_21= 'result' )
                    {
                    // InternalMobile.g:4116:3: ( () otherlv_21= 'result' )
                    // InternalMobile.g:4117:4: () otherlv_21= 'result'
                    {
                    // InternalMobile.g:4117:4: ()
                    // InternalMobile.g:4118:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getAtomicAccess().getResultAction_9_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_21=(Token)match(input,109,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_21, grammarAccess.getAtomicAccess().getResultKeyword_9_1());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAtomic"


    // $ANTLR start "entryRuleFactor2Expression"
    // InternalMobile.g:4133:1: entryRuleFactor2Expression returns [EObject current=null] : iv_ruleFactor2Expression= ruleFactor2Expression EOF ;
    public final EObject entryRuleFactor2Expression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFactor2Expression = null;


        try {
            // InternalMobile.g:4133:58: (iv_ruleFactor2Expression= ruleFactor2Expression EOF )
            // InternalMobile.g:4134:2: iv_ruleFactor2Expression= ruleFactor2Expression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getFactor2ExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleFactor2Expression=ruleFactor2Expression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleFactor2Expression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleFactor2Expression"


    // $ANTLR start "ruleFactor2Expression"
    // InternalMobile.g:4140:1: ruleFactor2Expression returns [EObject current=null] : ( ( () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')' ) | ( () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')' ) | ( () ( (lv_fun_11_0= ruleOCLFun ) ) ) | ( () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')' ) ) ;
    public final EObject ruleFactor2Expression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Token otherlv_16=null;
        Token otherlv_18=null;
        Token otherlv_20=null;
        Enumerator lv_function_1_0 = null;

        EObject lv_expression_3_0 = null;

        EObject lv_type_8_0 = null;

        Enumerator lv_fun_11_0 = null;

        EObject lv_op2_15_0 = null;

        EObject lv_params_17_0 = null;

        EObject lv_params_19_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:4146:2: ( ( ( () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')' ) | ( () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')' ) | ( () ( (lv_fun_11_0= ruleOCLFun ) ) ) | ( () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')' ) ) )
            // InternalMobile.g:4147:2: ( ( () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')' ) | ( () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')' ) | ( () ( (lv_fun_11_0= ruleOCLFun ) ) ) | ( () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')' ) )
            {
            // InternalMobile.g:4147:2: ( ( () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')' ) | ( () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')' ) | ( () ( (lv_fun_11_0= ruleOCLFun ) ) ) | ( () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')' ) )
            int alt60=4;
            switch ( input.LA(1) ) {
            case 166:
            case 167:
            case 168:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
                {
                alt60=1;
                }
                break;
            case 110:
                {
                alt60=2;
                }
                break;
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
                {
                alt60=3;
                }
                break;
            case 111:
                {
                alt60=4;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 60, 0, input);

                throw nvae;
            }

            switch (alt60) {
                case 1 :
                    // InternalMobile.g:4148:3: ( () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')' )
                    {
                    // InternalMobile.g:4148:3: ( () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')' )
                    // InternalMobile.g:4149:4: () ( (lv_function_1_0= ruleOCLFunction ) ) otherlv_2= '(' ( (lv_expression_3_0= ruleBasicExpression ) ) otherlv_4= ')'
                    {
                    // InternalMobile.g:4149:4: ()
                    // InternalMobile.g:4150:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getFactor2ExpressionAccess().getFactor2Expression1Action_0_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:4156:4: ( (lv_function_1_0= ruleOCLFunction ) )
                    // InternalMobile.g:4157:5: (lv_function_1_0= ruleOCLFunction )
                    {
                    // InternalMobile.g:4157:5: (lv_function_1_0= ruleOCLFunction )
                    // InternalMobile.g:4158:6: lv_function_1_0= ruleOCLFunction
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getFunctionOCLFunctionEnumRuleCall_0_1_0());
                      					
                    }
                    pushFollow(FOLLOW_23);
                    lv_function_1_0=ruleOCLFunction();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                      						}
                      						set(
                      							current,
                      							"function",
                      							lv_function_1_0,
                      							"org.xtext.example.Mobile.OCLFunction");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    otherlv_2=(Token)match(input,29,FOLLOW_38); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getFactor2ExpressionAccess().getLeftParenthesisKeyword_0_2());
                      			
                    }
                    // InternalMobile.g:4179:4: ( (lv_expression_3_0= ruleBasicExpression ) )
                    // InternalMobile.g:4180:5: (lv_expression_3_0= ruleBasicExpression )
                    {
                    // InternalMobile.g:4180:5: (lv_expression_3_0= ruleBasicExpression )
                    // InternalMobile.g:4181:6: lv_expression_3_0= ruleBasicExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getExpressionBasicExpressionParserRuleCall_0_3_0());
                      					
                    }
                    pushFollow(FOLLOW_45);
                    lv_expression_3_0=ruleBasicExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                      						}
                      						set(
                      							current,
                      							"expression",
                      							lv_expression_3_0,
                      							"org.xtext.example.Mobile.BasicExpression");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    otherlv_4=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_4, grammarAccess.getFactor2ExpressionAccess().getRightParenthesisKeyword_0_4());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:4204:3: ( () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')' )
                    {
                    // InternalMobile.g:4204:3: ( () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')' )
                    // InternalMobile.g:4205:4: () otherlv_6= 'oclAsType' otherlv_7= '(' ( (lv_type_8_0= ruleType ) ) otherlv_9= ')'
                    {
                    // InternalMobile.g:4205:4: ()
                    // InternalMobile.g:4206:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getFactor2ExpressionAccess().getFactor2Expression2Action_1_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_6=(Token)match(input,110,FOLLOW_23); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_6, grammarAccess.getFactor2ExpressionAccess().getOclAsTypeKeyword_1_1());
                      			
                    }
                    otherlv_7=(Token)match(input,29,FOLLOW_15); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getFactor2ExpressionAccess().getLeftParenthesisKeyword_1_2());
                      			
                    }
                    // InternalMobile.g:4220:4: ( (lv_type_8_0= ruleType ) )
                    // InternalMobile.g:4221:5: (lv_type_8_0= ruleType )
                    {
                    // InternalMobile.g:4221:5: (lv_type_8_0= ruleType )
                    // InternalMobile.g:4222:6: lv_type_8_0= ruleType
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getTypeTypeParserRuleCall_1_3_0());
                      					
                    }
                    pushFollow(FOLLOW_45);
                    lv_type_8_0=ruleType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                      						}
                      						set(
                      							current,
                      							"type",
                      							lv_type_8_0,
                      							"org.xtext.example.Mobile.Type");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    otherlv_9=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getFactor2ExpressionAccess().getRightParenthesisKeyword_1_4());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:4245:3: ( () ( (lv_fun_11_0= ruleOCLFun ) ) )
                    {
                    // InternalMobile.g:4245:3: ( () ( (lv_fun_11_0= ruleOCLFun ) ) )
                    // InternalMobile.g:4246:4: () ( (lv_fun_11_0= ruleOCLFun ) )
                    {
                    // InternalMobile.g:4246:4: ()
                    // InternalMobile.g:4247:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getFactor2ExpressionAccess().getFactor2Expression3Action_2_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:4253:4: ( (lv_fun_11_0= ruleOCLFun ) )
                    // InternalMobile.g:4254:5: (lv_fun_11_0= ruleOCLFun )
                    {
                    // InternalMobile.g:4254:5: (lv_fun_11_0= ruleOCLFun )
                    // InternalMobile.g:4255:6: lv_fun_11_0= ruleOCLFun
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getFunOCLFunEnumRuleCall_2_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_fun_11_0=ruleOCLFun();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                      						}
                      						set(
                      							current,
                      							"fun",
                      							lv_fun_11_0,
                      							"org.xtext.example.Mobile.OCLFun");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:4274:3: ( () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')' )
                    {
                    // InternalMobile.g:4274:3: ( () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')' )
                    // InternalMobile.g:4275:4: () otherlv_13= 'call' ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) ) otherlv_16= '(' ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )? otherlv_20= ')'
                    {
                    // InternalMobile.g:4275:4: ()
                    // InternalMobile.g:4276:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getFactor2ExpressionAccess().getFactor2Expression4Action_3_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_13=(Token)match(input,111,FOLLOW_58); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_13, grammarAccess.getFactor2ExpressionAccess().getCallKeyword_3_1());
                      			
                    }
                    // InternalMobile.g:4286:4: ( ( (otherlv_14= RULE_ID ) ) | ( (lv_op2_15_0= ruleUsage ) ) )
                    int alt57=2;
                    int LA57_0 = input.LA(1);

                    if ( (LA57_0==RULE_ID) ) {
                        alt57=1;
                    }
                    else if ( (LA57_0==156) ) {
                        alt57=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 57, 0, input);

                        throw nvae;
                    }
                    switch (alt57) {
                        case 1 :
                            // InternalMobile.g:4287:5: ( (otherlv_14= RULE_ID ) )
                            {
                            // InternalMobile.g:4287:5: ( (otherlv_14= RULE_ID ) )
                            // InternalMobile.g:4288:6: (otherlv_14= RULE_ID )
                            {
                            // InternalMobile.g:4288:6: (otherlv_14= RULE_ID )
                            // InternalMobile.g:4289:7: otherlv_14= RULE_ID
                            {
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getFactor2ExpressionRule());
                              							}
                              						
                            }
                            otherlv_14=(Token)match(input,RULE_ID,FOLLOW_23); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(otherlv_14, grammarAccess.getFactor2ExpressionAccess().getCallCallCrossReference_3_2_0_0());
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:4301:5: ( (lv_op2_15_0= ruleUsage ) )
                            {
                            // InternalMobile.g:4301:5: ( (lv_op2_15_0= ruleUsage ) )
                            // InternalMobile.g:4302:6: (lv_op2_15_0= ruleUsage )
                            {
                            // InternalMobile.g:4302:6: (lv_op2_15_0= ruleUsage )
                            // InternalMobile.g:4303:7: lv_op2_15_0= ruleUsage
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getOp2UsageParserRuleCall_3_2_1_0());
                              						
                            }
                            pushFollow(FOLLOW_23);
                            lv_op2_15_0=ruleUsage();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                              							}
                              							set(
                              								current,
                              								"op2",
                              								lv_op2_15_0,
                              								"org.xtext.example.Mobile.Usage");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    otherlv_16=(Token)match(input,29,FOLLOW_59); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_16, grammarAccess.getFactor2ExpressionAccess().getLeftParenthesisKeyword_3_3());
                      			
                    }
                    // InternalMobile.g:4325:4: ( ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )* )?
                    int alt59=2;
                    int LA59_0 = input.LA(1);

                    if ( ((LA59_0>=RULE_ID && LA59_0<=RULE_STRING)||LA59_0==29||(LA59_0>=106 && LA59_0<=111)||LA59_0==156||(LA59_0>=166 && LA59_0<=218)) ) {
                        alt59=1;
                    }
                    switch (alt59) {
                        case 1 :
                            // InternalMobile.g:4326:5: ( (lv_params_17_0= ruleBasicExpression ) ) (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )*
                            {
                            // InternalMobile.g:4326:5: ( (lv_params_17_0= ruleBasicExpression ) )
                            // InternalMobile.g:4327:6: (lv_params_17_0= ruleBasicExpression )
                            {
                            // InternalMobile.g:4327:6: (lv_params_17_0= ruleBasicExpression )
                            // InternalMobile.g:4328:7: lv_params_17_0= ruleBasicExpression
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getParamsBasicExpressionParserRuleCall_3_4_0_0());
                              						
                            }
                            pushFollow(FOLLOW_19);
                            lv_params_17_0=ruleBasicExpression();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                              							}
                              							add(
                              								current,
                              								"params",
                              								lv_params_17_0,
                              								"org.xtext.example.Mobile.BasicExpression");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }

                            // InternalMobile.g:4345:5: (otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) ) )*
                            loop58:
                            do {
                                int alt58=2;
                                int LA58_0 = input.LA(1);

                                if ( (LA58_0==30) ) {
                                    alt58=1;
                                }


                                switch (alt58) {
                            	case 1 :
                            	    // InternalMobile.g:4346:6: otherlv_18= ',' ( (lv_params_19_0= ruleBasicExpression ) )
                            	    {
                            	    otherlv_18=(Token)match(input,30,FOLLOW_38); if (state.failed) return current;
                            	    if ( state.backtracking==0 ) {

                            	      						newLeafNode(otherlv_18, grammarAccess.getFactor2ExpressionAccess().getCommaKeyword_3_4_1_0());
                            	      					
                            	    }
                            	    // InternalMobile.g:4350:6: ( (lv_params_19_0= ruleBasicExpression ) )
                            	    // InternalMobile.g:4351:7: (lv_params_19_0= ruleBasicExpression )
                            	    {
                            	    // InternalMobile.g:4351:7: (lv_params_19_0= ruleBasicExpression )
                            	    // InternalMobile.g:4352:8: lv_params_19_0= ruleBasicExpression
                            	    {
                            	    if ( state.backtracking==0 ) {

                            	      								newCompositeNode(grammarAccess.getFactor2ExpressionAccess().getParamsBasicExpressionParserRuleCall_3_4_1_1_0());
                            	      							
                            	    }
                            	    pushFollow(FOLLOW_19);
                            	    lv_params_19_0=ruleBasicExpression();

                            	    state._fsp--;
                            	    if (state.failed) return current;
                            	    if ( state.backtracking==0 ) {

                            	      								if (current==null) {
                            	      									current = createModelElementForParent(grammarAccess.getFactor2ExpressionRule());
                            	      								}
                            	      								add(
                            	      									current,
                            	      									"params",
                            	      									lv_params_19_0,
                            	      									"org.xtext.example.Mobile.BasicExpression");
                            	      								afterParserOrEnumRuleCall();
                            	      							
                            	    }

                            	    }


                            	    }


                            	    }
                            	    break;

                            	default :
                            	    break loop58;
                                }
                            } while (true);


                            }
                            break;

                    }

                    otherlv_20=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_20, grammarAccess.getFactor2ExpressionAccess().getRightParenthesisKeyword_3_5());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFactor2Expression"


    // $ANTLR start "entryRuleReferenceExpressionElement"
    // InternalMobile.g:4380:1: entryRuleReferenceExpressionElement returns [EObject current=null] : iv_ruleReferenceExpressionElement= ruleReferenceExpressionElement EOF ;
    public final EObject entryRuleReferenceExpressionElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleReferenceExpressionElement = null;


        try {
            // InternalMobile.g:4380:67: (iv_ruleReferenceExpressionElement= ruleReferenceExpressionElement EOF )
            // InternalMobile.g:4381:2: iv_ruleReferenceExpressionElement= ruleReferenceExpressionElement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getReferenceExpressionElementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleReferenceExpressionElement=ruleReferenceExpressionElement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleReferenceExpressionElement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleReferenceExpressionElement"


    // $ANTLR start "ruleReferenceExpressionElement"
    // InternalMobile.g:4387:1: ruleReferenceExpressionElement returns [EObject current=null] : ( (otherlv_0= RULE_ID ) ) ;
    public final EObject ruleReferenceExpressionElement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;


        	enterRule();

        try {
            // InternalMobile.g:4393:2: ( ( (otherlv_0= RULE_ID ) ) )
            // InternalMobile.g:4394:2: ( (otherlv_0= RULE_ID ) )
            {
            // InternalMobile.g:4394:2: ( (otherlv_0= RULE_ID ) )
            // InternalMobile.g:4395:3: (otherlv_0= RULE_ID )
            {
            // InternalMobile.g:4395:3: (otherlv_0= RULE_ID )
            // InternalMobile.g:4396:4: otherlv_0= RULE_ID
            {
            if ( state.backtracking==0 ) {

              				if (current==null) {
              					current = createModelElement(grammarAccess.getReferenceExpressionElementRule());
              				}
              			
            }
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              				newLeafNode(otherlv_0, grammarAccess.getReferenceExpressionElementAccess().getRefReferenceExpressionCrossReference_0());
              			
            }

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleReferenceExpressionElement"


    // $ANTLR start "entryRuleSignedINTNumber"
    // InternalMobile.g:4410:1: entryRuleSignedINTNumber returns [EObject current=null] : iv_ruleSignedINTNumber= ruleSignedINTNumber EOF ;
    public final EObject entryRuleSignedINTNumber() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSignedINTNumber = null;


        try {
            // InternalMobile.g:4410:56: (iv_ruleSignedINTNumber= ruleSignedINTNumber EOF )
            // InternalMobile.g:4411:2: iv_ruleSignedINTNumber= ruleSignedINTNumber EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getSignedINTNumberRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleSignedINTNumber=ruleSignedINTNumber();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleSignedINTNumber; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSignedINTNumber"


    // $ANTLR start "ruleSignedINTNumber"
    // InternalMobile.g:4417:1: ruleSignedINTNumber returns [EObject current=null] : (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleSignedINTNumber() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_sign_1_1=null;
        Token lv_sign_1_2=null;
        Token lv_digit_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalMobile.g:4423:2: ( (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalMobile.g:4424:2: (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalMobile.g:4424:2: (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalMobile.g:4425:3: otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,29,FOLLOW_60); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getSignedINTNumberAccess().getLeftParenthesisKeyword_0());
              		
            }
            // InternalMobile.g:4429:3: ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) )
            // InternalMobile.g:4430:4: ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) )
            {
            // InternalMobile.g:4430:4: ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) )
            // InternalMobile.g:4431:5: (lv_sign_1_1= '-' | lv_sign_1_2= '+' )
            {
            // InternalMobile.g:4431:5: (lv_sign_1_1= '-' | lv_sign_1_2= '+' )
            int alt61=2;
            int LA61_0 = input.LA(1);

            if ( (LA61_0==105) ) {
                alt61=1;
            }
            else if ( (LA61_0==104) ) {
                alt61=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 61, 0, input);

                throw nvae;
            }
            switch (alt61) {
                case 1 :
                    // InternalMobile.g:4432:6: lv_sign_1_1= '-'
                    {
                    lv_sign_1_1=(Token)match(input,105,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_sign_1_1, grammarAccess.getSignedINTNumberAccess().getSignHyphenMinusKeyword_1_0_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSignedINTNumberRule());
                      						}
                      						setWithLastConsumed(current, "sign", lv_sign_1_1, null);
                      					
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:4443:6: lv_sign_1_2= '+'
                    {
                    lv_sign_1_2=(Token)match(input,104,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_sign_1_2, grammarAccess.getSignedINTNumberAccess().getSignPlusSignKeyword_1_0_1());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSignedINTNumberRule());
                      						}
                      						setWithLastConsumed(current, "sign", lv_sign_1_2, null);
                      					
                    }

                    }
                    break;

            }


            }


            }

            // InternalMobile.g:4456:3: ( (lv_digit_2_0= RULE_INT ) )
            // InternalMobile.g:4457:4: (lv_digit_2_0= RULE_INT )
            {
            // InternalMobile.g:4457:4: (lv_digit_2_0= RULE_INT )
            // InternalMobile.g:4458:5: lv_digit_2_0= RULE_INT
            {
            lv_digit_2_0=(Token)match(input,RULE_INT,FOLLOW_45); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_digit_2_0, grammarAccess.getSignedINTNumberAccess().getDigitINTTerminalRuleCall_2_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getSignedINTNumberRule());
              					}
              					setWithLastConsumed(
              						current,
              						"digit",
              						lv_digit_2_0,
              						"org.eclipse.xtext.common.Terminals.INT");
              				
            }

            }


            }

            otherlv_3=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getSignedINTNumberAccess().getRightParenthesisKeyword_3());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSignedINTNumber"


    // $ANTLR start "entryRuleSignedDoubleNumber"
    // InternalMobile.g:4482:1: entryRuleSignedDoubleNumber returns [EObject current=null] : iv_ruleSignedDoubleNumber= ruleSignedDoubleNumber EOF ;
    public final EObject entryRuleSignedDoubleNumber() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSignedDoubleNumber = null;


        try {
            // InternalMobile.g:4482:59: (iv_ruleSignedDoubleNumber= ruleSignedDoubleNumber EOF )
            // InternalMobile.g:4483:2: iv_ruleSignedDoubleNumber= ruleSignedDoubleNumber EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getSignedDoubleNumberRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleSignedDoubleNumber=ruleSignedDoubleNumber();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleSignedDoubleNumber; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSignedDoubleNumber"


    // $ANTLR start "ruleSignedDoubleNumber"
    // InternalMobile.g:4489:1: ruleSignedDoubleNumber returns [EObject current=null] : (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= '.' ( (lv_digit2_4_0= RULE_INT ) ) otherlv_5= ')' ) ;
    public final EObject ruleSignedDoubleNumber() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_sign_1_1=null;
        Token lv_sign_1_2=null;
        Token lv_digit_2_0=null;
        Token otherlv_3=null;
        Token lv_digit2_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalMobile.g:4495:2: ( (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= '.' ( (lv_digit2_4_0= RULE_INT ) ) otherlv_5= ')' ) )
            // InternalMobile.g:4496:2: (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= '.' ( (lv_digit2_4_0= RULE_INT ) ) otherlv_5= ')' )
            {
            // InternalMobile.g:4496:2: (otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= '.' ( (lv_digit2_4_0= RULE_INT ) ) otherlv_5= ')' )
            // InternalMobile.g:4497:3: otherlv_0= '(' ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) ) ( (lv_digit_2_0= RULE_INT ) ) otherlv_3= '.' ( (lv_digit2_4_0= RULE_INT ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,29,FOLLOW_60); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getSignedDoubleNumberAccess().getLeftParenthesisKeyword_0());
              		
            }
            // InternalMobile.g:4501:3: ( ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) ) )
            // InternalMobile.g:4502:4: ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) )
            {
            // InternalMobile.g:4502:4: ( (lv_sign_1_1= '-' | lv_sign_1_2= '+' ) )
            // InternalMobile.g:4503:5: (lv_sign_1_1= '-' | lv_sign_1_2= '+' )
            {
            // InternalMobile.g:4503:5: (lv_sign_1_1= '-' | lv_sign_1_2= '+' )
            int alt62=2;
            int LA62_0 = input.LA(1);

            if ( (LA62_0==105) ) {
                alt62=1;
            }
            else if ( (LA62_0==104) ) {
                alt62=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 62, 0, input);

                throw nvae;
            }
            switch (alt62) {
                case 1 :
                    // InternalMobile.g:4504:6: lv_sign_1_1= '-'
                    {
                    lv_sign_1_1=(Token)match(input,105,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_sign_1_1, grammarAccess.getSignedDoubleNumberAccess().getSignHyphenMinusKeyword_1_0_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSignedDoubleNumberRule());
                      						}
                      						setWithLastConsumed(current, "sign", lv_sign_1_1, null);
                      					
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:4515:6: lv_sign_1_2= '+'
                    {
                    lv_sign_1_2=(Token)match(input,104,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_sign_1_2, grammarAccess.getSignedDoubleNumberAccess().getSignPlusSignKeyword_1_0_1());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSignedDoubleNumberRule());
                      						}
                      						setWithLastConsumed(current, "sign", lv_sign_1_2, null);
                      					
                    }

                    }
                    break;

            }


            }


            }

            // InternalMobile.g:4528:3: ( (lv_digit_2_0= RULE_INT ) )
            // InternalMobile.g:4529:4: (lv_digit_2_0= RULE_INT )
            {
            // InternalMobile.g:4529:4: (lv_digit_2_0= RULE_INT )
            // InternalMobile.g:4530:5: lv_digit_2_0= RULE_INT
            {
            lv_digit_2_0=(Token)match(input,RULE_INT,FOLLOW_57); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_digit_2_0, grammarAccess.getSignedDoubleNumberAccess().getDigitINTTerminalRuleCall_2_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getSignedDoubleNumberRule());
              					}
              					setWithLastConsumed(
              						current,
              						"digit",
              						lv_digit_2_0,
              						"org.eclipse.xtext.common.Terminals.INT");
              				
            }

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_39); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getSignedDoubleNumberAccess().getFullStopKeyword_3());
              		
            }
            // InternalMobile.g:4550:3: ( (lv_digit2_4_0= RULE_INT ) )
            // InternalMobile.g:4551:4: (lv_digit2_4_0= RULE_INT )
            {
            // InternalMobile.g:4551:4: (lv_digit2_4_0= RULE_INT )
            // InternalMobile.g:4552:5: lv_digit2_4_0= RULE_INT
            {
            lv_digit2_4_0=(Token)match(input,RULE_INT,FOLLOW_45); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_digit2_4_0, grammarAccess.getSignedDoubleNumberAccess().getDigit2INTTerminalRuleCall_4_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getSignedDoubleNumberRule());
              					}
              					setWithLastConsumed(
              						current,
              						"digit2",
              						lv_digit2_4_0,
              						"org.eclipse.xtext.common.Terminals.INT");
              				
            }

            }


            }

            otherlv_5=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getSignedDoubleNumberAccess().getRightParenthesisKeyword_5());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSignedDoubleNumber"


    // $ANTLR start "entryRuleStatement"
    // InternalMobile.g:4576:1: entryRuleStatement returns [EObject current=null] : iv_ruleStatement= ruleStatement EOF ;
    public final EObject entryRuleStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatement = null;


        try {
            // InternalMobile.g:4576:50: (iv_ruleStatement= ruleStatement EOF )
            // InternalMobile.g:4577:2: iv_ruleStatement= ruleStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleStatement=ruleStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalMobile.g:4583:1: ruleStatement returns [EObject current=null] : (this_LoopStatement_0= ruleLoopStatement | this_ConditionalStatement_1= ruleConditionalStatement | this_CreationStatement_2= ruleCreationStatement | this_ExecuteExpression_3= ruleExecuteExpression ) ;
    public final EObject ruleStatement() throws RecognitionException {
        EObject current = null;

        EObject this_LoopStatement_0 = null;

        EObject this_ConditionalStatement_1 = null;

        EObject this_CreationStatement_2 = null;

        EObject this_ExecuteExpression_3 = null;



        	enterRule();

        try {
            // InternalMobile.g:4589:2: ( (this_LoopStatement_0= ruleLoopStatement | this_ConditionalStatement_1= ruleConditionalStatement | this_CreationStatement_2= ruleCreationStatement | this_ExecuteExpression_3= ruleExecuteExpression ) )
            // InternalMobile.g:4590:2: (this_LoopStatement_0= ruleLoopStatement | this_ConditionalStatement_1= ruleConditionalStatement | this_CreationStatement_2= ruleCreationStatement | this_ExecuteExpression_3= ruleExecuteExpression )
            {
            // InternalMobile.g:4590:2: (this_LoopStatement_0= ruleLoopStatement | this_ConditionalStatement_1= ruleConditionalStatement | this_CreationStatement_2= ruleCreationStatement | this_ExecuteExpression_3= ruleExecuteExpression )
            int alt63=4;
            alt63 = dfa63.predict(input);
            switch (alt63) {
                case 1 :
                    // InternalMobile.g:4591:3: this_LoopStatement_0= ruleLoopStatement
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getLoopStatementParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_LoopStatement_0=ruleLoopStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_LoopStatement_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:4600:3: this_ConditionalStatement_1= ruleConditionalStatement
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getConditionalStatementParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_ConditionalStatement_1=ruleConditionalStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_ConditionalStatement_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:4609:3: this_CreationStatement_2= ruleCreationStatement
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getCreationStatementParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_CreationStatement_2=ruleCreationStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_CreationStatement_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:4618:3: this_ExecuteExpression_3= ruleExecuteExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getStatementAccess().getExecuteExpressionParserRuleCall_3());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_ExecuteExpression_3=ruleExecuteExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_ExecuteExpression_3;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleLoopStatement"
    // InternalMobile.g:4630:1: entryRuleLoopStatement returns [EObject current=null] : iv_ruleLoopStatement= ruleLoopStatement EOF ;
    public final EObject entryRuleLoopStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLoopStatement = null;


        try {
            // InternalMobile.g:4630:54: (iv_ruleLoopStatement= ruleLoopStatement EOF )
            // InternalMobile.g:4631:2: iv_ruleLoopStatement= ruleLoopStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getLoopStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleLoopStatement=ruleLoopStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleLoopStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLoopStatement"


    // $ANTLR start "ruleLoopStatement"
    // InternalMobile.g:4637:1: ruleLoopStatement returns [EObject current=null] : (this_BoundedLoopStatement_0= ruleBoundedLoopStatement | this_UnBoundedLoopStatement_1= ruleUnBoundedLoopStatement ) ;
    public final EObject ruleLoopStatement() throws RecognitionException {
        EObject current = null;

        EObject this_BoundedLoopStatement_0 = null;

        EObject this_UnBoundedLoopStatement_1 = null;



        	enterRule();

        try {
            // InternalMobile.g:4643:2: ( (this_BoundedLoopStatement_0= ruleBoundedLoopStatement | this_UnBoundedLoopStatement_1= ruleUnBoundedLoopStatement ) )
            // InternalMobile.g:4644:2: (this_BoundedLoopStatement_0= ruleBoundedLoopStatement | this_UnBoundedLoopStatement_1= ruleUnBoundedLoopStatement )
            {
            // InternalMobile.g:4644:2: (this_BoundedLoopStatement_0= ruleBoundedLoopStatement | this_UnBoundedLoopStatement_1= ruleUnBoundedLoopStatement )
            int alt64=2;
            int LA64_0 = input.LA(1);

            if ( (LA64_0==112) ) {
                alt64=1;
            }
            else if ( (LA64_0==114) ) {
                alt64=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 64, 0, input);

                throw nvae;
            }
            switch (alt64) {
                case 1 :
                    // InternalMobile.g:4645:3: this_BoundedLoopStatement_0= ruleBoundedLoopStatement
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getLoopStatementAccess().getBoundedLoopStatementParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BoundedLoopStatement_0=ruleBoundedLoopStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BoundedLoopStatement_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:4654:3: this_UnBoundedLoopStatement_1= ruleUnBoundedLoopStatement
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getLoopStatementAccess().getUnBoundedLoopStatementParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_UnBoundedLoopStatement_1=ruleUnBoundedLoopStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_UnBoundedLoopStatement_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLoopStatement"


    // $ANTLR start "entryRuleBoundedLoopStatement"
    // InternalMobile.g:4666:1: entryRuleBoundedLoopStatement returns [EObject current=null] : iv_ruleBoundedLoopStatement= ruleBoundedLoopStatement EOF ;
    public final EObject entryRuleBoundedLoopStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBoundedLoopStatement = null;


        try {
            // InternalMobile.g:4666:61: (iv_ruleBoundedLoopStatement= ruleBoundedLoopStatement EOF )
            // InternalMobile.g:4667:2: iv_ruleBoundedLoopStatement= ruleBoundedLoopStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBoundedLoopStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBoundedLoopStatement=ruleBoundedLoopStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBoundedLoopStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBoundedLoopStatement"


    // $ANTLR start "ruleBoundedLoopStatement"
    // InternalMobile.g:4673:1: ruleBoundedLoopStatement returns [EObject current=null] : (otherlv_0= 'while' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'do' ( (lv_statement_3_0= ruleStatement ) ) ) ;
    public final EObject ruleBoundedLoopStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        EObject lv_condition_1_0 = null;

        EObject lv_statement_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:4679:2: ( (otherlv_0= 'while' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'do' ( (lv_statement_3_0= ruleStatement ) ) ) )
            // InternalMobile.g:4680:2: (otherlv_0= 'while' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'do' ( (lv_statement_3_0= ruleStatement ) ) )
            {
            // InternalMobile.g:4680:2: (otherlv_0= 'while' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'do' ( (lv_statement_3_0= ruleStatement ) ) )
            // InternalMobile.g:4681:3: otherlv_0= 'while' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'do' ( (lv_statement_3_0= ruleStatement ) )
            {
            otherlv_0=(Token)match(input,112,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getBoundedLoopStatementAccess().getWhileKeyword_0());
              		
            }
            // InternalMobile.g:4685:3: ( (lv_condition_1_0= ruleExpression ) )
            // InternalMobile.g:4686:4: (lv_condition_1_0= ruleExpression )
            {
            // InternalMobile.g:4686:4: (lv_condition_1_0= ruleExpression )
            // InternalMobile.g:4687:5: lv_condition_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBoundedLoopStatementAccess().getConditionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_61);
            lv_condition_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getBoundedLoopStatementRule());
              					}
              					set(
              						current,
              						"condition",
              						lv_condition_1_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,113,FOLLOW_62); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBoundedLoopStatementAccess().getDoKeyword_2());
              		
            }
            // InternalMobile.g:4708:3: ( (lv_statement_3_0= ruleStatement ) )
            // InternalMobile.g:4709:4: (lv_statement_3_0= ruleStatement )
            {
            // InternalMobile.g:4709:4: (lv_statement_3_0= ruleStatement )
            // InternalMobile.g:4710:5: lv_statement_3_0= ruleStatement
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getBoundedLoopStatementAccess().getStatementStatementParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_statement_3_0=ruleStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getBoundedLoopStatementRule());
              					}
              					set(
              						current,
              						"statement",
              						lv_statement_3_0,
              						"org.xtext.example.Mobile.Statement");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBoundedLoopStatement"


    // $ANTLR start "entryRuleUnBoundedLoopStatement"
    // InternalMobile.g:4731:1: entryRuleUnBoundedLoopStatement returns [EObject current=null] : iv_ruleUnBoundedLoopStatement= ruleUnBoundedLoopStatement EOF ;
    public final EObject entryRuleUnBoundedLoopStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUnBoundedLoopStatement = null;


        try {
            // InternalMobile.g:4731:63: (iv_ruleUnBoundedLoopStatement= ruleUnBoundedLoopStatement EOF )
            // InternalMobile.g:4732:2: iv_ruleUnBoundedLoopStatement= ruleUnBoundedLoopStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUnBoundedLoopStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUnBoundedLoopStatement=ruleUnBoundedLoopStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUnBoundedLoopStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUnBoundedLoopStatement"


    // $ANTLR start "ruleUnBoundedLoopStatement"
    // InternalMobile.g:4738:1: ruleUnBoundedLoopStatement returns [EObject current=null] : (otherlv_0= 'for' ( (lv_par_1_0= rulePar ) ) otherlv_2= 'in' ( (lv_condition_3_0= ruleExpression ) ) otherlv_4= 'do' ( (lv_statement_5_0= ruleStatement ) ) ) ;
    public final EObject ruleUnBoundedLoopStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_par_1_0 = null;

        EObject lv_condition_3_0 = null;

        EObject lv_statement_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:4744:2: ( (otherlv_0= 'for' ( (lv_par_1_0= rulePar ) ) otherlv_2= 'in' ( (lv_condition_3_0= ruleExpression ) ) otherlv_4= 'do' ( (lv_statement_5_0= ruleStatement ) ) ) )
            // InternalMobile.g:4745:2: (otherlv_0= 'for' ( (lv_par_1_0= rulePar ) ) otherlv_2= 'in' ( (lv_condition_3_0= ruleExpression ) ) otherlv_4= 'do' ( (lv_statement_5_0= ruleStatement ) ) )
            {
            // InternalMobile.g:4745:2: (otherlv_0= 'for' ( (lv_par_1_0= rulePar ) ) otherlv_2= 'in' ( (lv_condition_3_0= ruleExpression ) ) otherlv_4= 'do' ( (lv_statement_5_0= ruleStatement ) ) )
            // InternalMobile.g:4746:3: otherlv_0= 'for' ( (lv_par_1_0= rulePar ) ) otherlv_2= 'in' ( (lv_condition_3_0= ruleExpression ) ) otherlv_4= 'do' ( (lv_statement_5_0= ruleStatement ) )
            {
            otherlv_0=(Token)match(input,114,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getUnBoundedLoopStatementAccess().getForKeyword_0());
              		
            }
            // InternalMobile.g:4750:3: ( (lv_par_1_0= rulePar ) )
            // InternalMobile.g:4751:4: (lv_par_1_0= rulePar )
            {
            // InternalMobile.g:4751:4: (lv_par_1_0= rulePar )
            // InternalMobile.g:4752:5: lv_par_1_0= rulePar
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getUnBoundedLoopStatementAccess().getParParParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_51);
            lv_par_1_0=rulePar();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getUnBoundedLoopStatementRule());
              					}
              					set(
              						current,
              						"par",
              						lv_par_1_0,
              						"org.xtext.example.Mobile.Par");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,91,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getUnBoundedLoopStatementAccess().getInKeyword_2());
              		
            }
            // InternalMobile.g:4773:3: ( (lv_condition_3_0= ruleExpression ) )
            // InternalMobile.g:4774:4: (lv_condition_3_0= ruleExpression )
            {
            // InternalMobile.g:4774:4: (lv_condition_3_0= ruleExpression )
            // InternalMobile.g:4775:5: lv_condition_3_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getUnBoundedLoopStatementAccess().getConditionExpressionParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_61);
            lv_condition_3_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getUnBoundedLoopStatementRule());
              					}
              					set(
              						current,
              						"condition",
              						lv_condition_3_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_4=(Token)match(input,113,FOLLOW_62); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getUnBoundedLoopStatementAccess().getDoKeyword_4());
              		
            }
            // InternalMobile.g:4796:3: ( (lv_statement_5_0= ruleStatement ) )
            // InternalMobile.g:4797:4: (lv_statement_5_0= ruleStatement )
            {
            // InternalMobile.g:4797:4: (lv_statement_5_0= ruleStatement )
            // InternalMobile.g:4798:5: lv_statement_5_0= ruleStatement
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getUnBoundedLoopStatementAccess().getStatementStatementParserRuleCall_5_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_statement_5_0=ruleStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getUnBoundedLoopStatementRule());
              					}
              					set(
              						current,
              						"statement",
              						lv_statement_5_0,
              						"org.xtext.example.Mobile.Statement");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUnBoundedLoopStatement"


    // $ANTLR start "entryRuleConditionalStatement"
    // InternalMobile.g:4819:1: entryRuleConditionalStatement returns [EObject current=null] : iv_ruleConditionalStatement= ruleConditionalStatement EOF ;
    public final EObject entryRuleConditionalStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConditionalStatement = null;


        try {
            // InternalMobile.g:4819:61: (iv_ruleConditionalStatement= ruleConditionalStatement EOF )
            // InternalMobile.g:4820:2: iv_ruleConditionalStatement= ruleConditionalStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getConditionalStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleConditionalStatement=ruleConditionalStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleConditionalStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConditionalStatement"


    // $ANTLR start "ruleConditionalStatement"
    // InternalMobile.g:4826:1: ruleConditionalStatement returns [EObject current=null] : (otherlv_0= 'if' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_then_3_0= ruleStatement ) ) ( ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) ) )? ) ;
    public final EObject ruleConditionalStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_condition_1_0 = null;

        EObject lv_then_3_0 = null;

        EObject lv_elses_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:4832:2: ( (otherlv_0= 'if' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_then_3_0= ruleStatement ) ) ( ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) ) )? ) )
            // InternalMobile.g:4833:2: (otherlv_0= 'if' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_then_3_0= ruleStatement ) ) ( ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) ) )? )
            {
            // InternalMobile.g:4833:2: (otherlv_0= 'if' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_then_3_0= ruleStatement ) ) ( ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) ) )? )
            // InternalMobile.g:4834:3: otherlv_0= 'if' ( (lv_condition_1_0= ruleExpression ) ) otherlv_2= 'then' ( (lv_then_3_0= ruleStatement ) ) ( ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) ) )?
            {
            otherlv_0=(Token)match(input,86,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getConditionalStatementAccess().getIfKeyword_0());
              		
            }
            // InternalMobile.g:4838:3: ( (lv_condition_1_0= ruleExpression ) )
            // InternalMobile.g:4839:4: (lv_condition_1_0= ruleExpression )
            {
            // InternalMobile.g:4839:4: (lv_condition_1_0= ruleExpression )
            // InternalMobile.g:4840:5: lv_condition_1_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getConditionalStatementAccess().getConditionExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_48);
            lv_condition_1_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getConditionalStatementRule());
              					}
              					set(
              						current,
              						"condition",
              						lv_condition_1_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            otherlv_2=(Token)match(input,87,FOLLOW_62); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getConditionalStatementAccess().getThenKeyword_2());
              		
            }
            // InternalMobile.g:4861:3: ( (lv_then_3_0= ruleStatement ) )
            // InternalMobile.g:4862:4: (lv_then_3_0= ruleStatement )
            {
            // InternalMobile.g:4862:4: (lv_then_3_0= ruleStatement )
            // InternalMobile.g:4863:5: lv_then_3_0= ruleStatement
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getConditionalStatementAccess().getThenStatementParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_63);
            lv_then_3_0=ruleStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getConditionalStatementRule());
              					}
              					set(
              						current,
              						"then",
              						lv_then_3_0,
              						"org.xtext.example.Mobile.Statement");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }

            // InternalMobile.g:4880:3: ( ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) ) )?
            int alt65=2;
            int LA65_0 = input.LA(1);

            if ( (LA65_0==88) ) {
                int LA65_1 = input.LA(2);

                if ( (synpred1_InternalMobile()) ) {
                    alt65=1;
                }
            }
            switch (alt65) {
                case 1 :
                    // InternalMobile.g:4881:4: ( ( 'else' )=>otherlv_4= 'else' ) ( (lv_elses_5_0= ruleStatement ) )
                    {
                    // InternalMobile.g:4881:4: ( ( 'else' )=>otherlv_4= 'else' )
                    // InternalMobile.g:4882:5: ( 'else' )=>otherlv_4= 'else'
                    {
                    otherlv_4=(Token)match(input,88,FOLLOW_62); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					newLeafNode(otherlv_4, grammarAccess.getConditionalStatementAccess().getElseKeyword_4_0());
                      				
                    }

                    }

                    // InternalMobile.g:4888:4: ( (lv_elses_5_0= ruleStatement ) )
                    // InternalMobile.g:4889:5: (lv_elses_5_0= ruleStatement )
                    {
                    // InternalMobile.g:4889:5: (lv_elses_5_0= ruleStatement )
                    // InternalMobile.g:4890:6: lv_elses_5_0= ruleStatement
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getConditionalStatementAccess().getElsesStatementParserRuleCall_4_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_elses_5_0=ruleStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getConditionalStatementRule());
                      						}
                      						set(
                      							current,
                      							"elses",
                      							lv_elses_5_0,
                      							"org.xtext.example.Mobile.Statement");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConditionalStatement"


    // $ANTLR start "entryRuleCreationStatement"
    // InternalMobile.g:4912:1: entryRuleCreationStatement returns [EObject current=null] : iv_ruleCreationStatement= ruleCreationStatement EOF ;
    public final EObject entryRuleCreationStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreationStatement = null;


        try {
            // InternalMobile.g:4912:58: (iv_ruleCreationStatement= ruleCreationStatement EOF )
            // InternalMobile.g:4913:2: iv_ruleCreationStatement= ruleCreationStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getCreationStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleCreationStatement=ruleCreationStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleCreationStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreationStatement"


    // $ANTLR start "ruleCreationStatement"
    // InternalMobile.g:4919:1: ruleCreationStatement returns [EObject current=null] : (otherlv_0= 'var' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) ) ;
    public final EObject ruleCreationStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        EObject lv_type_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:4925:2: ( (otherlv_0= 'var' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) ) )
            // InternalMobile.g:4926:2: (otherlv_0= 'var' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )
            {
            // InternalMobile.g:4926:2: (otherlv_0= 'var' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) ) )
            // InternalMobile.g:4927:3: otherlv_0= 'var' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= ':' ( (lv_type_3_0= ruleType ) )
            {
            otherlv_0=(Token)match(input,115,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getCreationStatementAccess().getVarKeyword_0());
              		
            }
            // InternalMobile.g:4931:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:4932:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:4932:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:4933:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getCreationStatementAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getCreationStatementRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getCreationStatementAccess().getColonKeyword_2());
              		
            }
            // InternalMobile.g:4953:3: ( (lv_type_3_0= ruleType ) )
            // InternalMobile.g:4954:4: (lv_type_3_0= ruleType )
            {
            // InternalMobile.g:4954:4: (lv_type_3_0= ruleType )
            // InternalMobile.g:4955:5: lv_type_3_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getCreationStatementAccess().getTypeTypeParserRuleCall_3_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_type_3_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getCreationStatementRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_3_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreationStatement"


    // $ANTLR start "entryRuleExecuteExpression"
    // InternalMobile.g:4976:1: entryRuleExecuteExpression returns [EObject current=null] : iv_ruleExecuteExpression= ruleExecuteExpression EOF ;
    public final EObject entryRuleExecuteExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExecuteExpression = null;


        try {
            // InternalMobile.g:4976:58: (iv_ruleExecuteExpression= ruleExecuteExpression EOF )
            // InternalMobile.g:4977:2: iv_ruleExecuteExpression= ruleExecuteExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getExecuteExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleExecuteExpression=ruleExecuteExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleExecuteExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExecuteExpression"


    // $ANTLR start "ruleExecuteExpression"
    // InternalMobile.g:4983:1: ruleExecuteExpression returns [EObject current=null] : (this_EvaluationStatement_0= ruleEvaluationStatement | this_BasicStatements_1= ruleBasicStatements ) ;
    public final EObject ruleExecuteExpression() throws RecognitionException {
        EObject current = null;

        EObject this_EvaluationStatement_0 = null;

        EObject this_BasicStatements_1 = null;



        	enterRule();

        try {
            // InternalMobile.g:4989:2: ( (this_EvaluationStatement_0= ruleEvaluationStatement | this_BasicStatements_1= ruleBasicStatements ) )
            // InternalMobile.g:4990:2: (this_EvaluationStatement_0= ruleEvaluationStatement | this_BasicStatements_1= ruleBasicStatements )
            {
            // InternalMobile.g:4990:2: (this_EvaluationStatement_0= ruleEvaluationStatement | this_BasicStatements_1= ruleBasicStatements )
            int alt66=2;
            switch ( input.LA(1) ) {
            case RULE_ID:
                {
                int LA66_1 = input.LA(2);

                if ( (LA66_1==64) ) {
                    alt66=1;
                }
                else if ( (LA66_1==29) ) {
                    alt66=2;
                }
                else {
                    if (state.backtracking>0) {state.failed=true; return current;}
                    NoViableAltException nvae =
                        new NoViableAltException("", 66, 1, input);

                    throw nvae;
                }
                }
                break;
            case 109:
            case 156:
                {
                alt66=1;
                }
                break;
            case 29:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
                {
                alt66=2;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 66, 0, input);

                throw nvae;
            }

            switch (alt66) {
                case 1 :
                    // InternalMobile.g:4991:3: this_EvaluationStatement_0= ruleEvaluationStatement
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getExecuteExpressionAccess().getEvaluationStatementParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_EvaluationStatement_0=ruleEvaluationStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_EvaluationStatement_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:5000:3: this_BasicStatements_1= ruleBasicStatements
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getExecuteExpressionAccess().getBasicStatementsParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_BasicStatements_1=ruleBasicStatements();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_BasicStatements_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExecuteExpression"


    // $ANTLR start "entryRuleEvaluationStatement"
    // InternalMobile.g:5012:1: entryRuleEvaluationStatement returns [EObject current=null] : iv_ruleEvaluationStatement= ruleEvaluationStatement EOF ;
    public final EObject entryRuleEvaluationStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEvaluationStatement = null;


        try {
            // InternalMobile.g:5012:60: (iv_ruleEvaluationStatement= ruleEvaluationStatement EOF )
            // InternalMobile.g:5013:2: iv_ruleEvaluationStatement= ruleEvaluationStatement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEvaluationStatementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEvaluationStatement=ruleEvaluationStatement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEvaluationStatement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEvaluationStatement"


    // $ANTLR start "ruleEvaluationStatement"
    // InternalMobile.g:5019:1: ruleEvaluationStatement returns [EObject current=null] : ( ( ( (otherlv_0= RULE_ID ) ) | ( (lv_sfRef_1_0= ruleUsage ) ) | ( (lv_result_2_0= 'result' ) ) ) otherlv_3= ':=' ( (lv_right_4_0= ruleExpression ) ) ) ;
    public final EObject ruleEvaluationStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_result_2_0=null;
        Token otherlv_3=null;
        EObject lv_sfRef_1_0 = null;

        EObject lv_right_4_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:5025:2: ( ( ( ( (otherlv_0= RULE_ID ) ) | ( (lv_sfRef_1_0= ruleUsage ) ) | ( (lv_result_2_0= 'result' ) ) ) otherlv_3= ':=' ( (lv_right_4_0= ruleExpression ) ) ) )
            // InternalMobile.g:5026:2: ( ( ( (otherlv_0= RULE_ID ) ) | ( (lv_sfRef_1_0= ruleUsage ) ) | ( (lv_result_2_0= 'result' ) ) ) otherlv_3= ':=' ( (lv_right_4_0= ruleExpression ) ) )
            {
            // InternalMobile.g:5026:2: ( ( ( (otherlv_0= RULE_ID ) ) | ( (lv_sfRef_1_0= ruleUsage ) ) | ( (lv_result_2_0= 'result' ) ) ) otherlv_3= ':=' ( (lv_right_4_0= ruleExpression ) ) )
            // InternalMobile.g:5027:3: ( ( (otherlv_0= RULE_ID ) ) | ( (lv_sfRef_1_0= ruleUsage ) ) | ( (lv_result_2_0= 'result' ) ) ) otherlv_3= ':=' ( (lv_right_4_0= ruleExpression ) )
            {
            // InternalMobile.g:5027:3: ( ( (otherlv_0= RULE_ID ) ) | ( (lv_sfRef_1_0= ruleUsage ) ) | ( (lv_result_2_0= 'result' ) ) )
            int alt67=3;
            switch ( input.LA(1) ) {
            case RULE_ID:
                {
                alt67=1;
                }
                break;
            case 156:
                {
                alt67=2;
                }
                break;
            case 109:
                {
                alt67=3;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 67, 0, input);

                throw nvae;
            }

            switch (alt67) {
                case 1 :
                    // InternalMobile.g:5028:4: ( (otherlv_0= RULE_ID ) )
                    {
                    // InternalMobile.g:5028:4: ( (otherlv_0= RULE_ID ) )
                    // InternalMobile.g:5029:5: (otherlv_0= RULE_ID )
                    {
                    // InternalMobile.g:5029:5: (otherlv_0= RULE_ID )
                    // InternalMobile.g:5030:6: otherlv_0= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getEvaluationStatementRule());
                      						}
                      					
                    }
                    otherlv_0=(Token)match(input,RULE_ID,FOLLOW_64); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(otherlv_0, grammarAccess.getEvaluationStatementAccess().getCreateCreationStatementCrossReference_0_0_0());
                      					
                    }

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:5042:4: ( (lv_sfRef_1_0= ruleUsage ) )
                    {
                    // InternalMobile.g:5042:4: ( (lv_sfRef_1_0= ruleUsage ) )
                    // InternalMobile.g:5043:5: (lv_sfRef_1_0= ruleUsage )
                    {
                    // InternalMobile.g:5043:5: (lv_sfRef_1_0= ruleUsage )
                    // InternalMobile.g:5044:6: lv_sfRef_1_0= ruleUsage
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getEvaluationStatementAccess().getSfRefUsageParserRuleCall_0_1_0());
                      					
                    }
                    pushFollow(FOLLOW_64);
                    lv_sfRef_1_0=ruleUsage();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getEvaluationStatementRule());
                      						}
                      						set(
                      							current,
                      							"sfRef",
                      							lv_sfRef_1_0,
                      							"org.xtext.example.Mobile.Usage");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:5062:4: ( (lv_result_2_0= 'result' ) )
                    {
                    // InternalMobile.g:5062:4: ( (lv_result_2_0= 'result' ) )
                    // InternalMobile.g:5063:5: (lv_result_2_0= 'result' )
                    {
                    // InternalMobile.g:5063:5: (lv_result_2_0= 'result' )
                    // InternalMobile.g:5064:6: lv_result_2_0= 'result'
                    {
                    lv_result_2_0=(Token)match(input,109,FOLLOW_64); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_result_2_0, grammarAccess.getEvaluationStatementAccess().getResultResultKeyword_0_2_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getEvaluationStatementRule());
                      						}
                      						setWithLastConsumed(current, "result", lv_result_2_0, "result");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,64,FOLLOW_28); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getEvaluationStatementAccess().getColonEqualsSignKeyword_1());
              		
            }
            // InternalMobile.g:5081:3: ( (lv_right_4_0= ruleExpression ) )
            // InternalMobile.g:5082:4: (lv_right_4_0= ruleExpression )
            {
            // InternalMobile.g:5082:4: (lv_right_4_0= ruleExpression )
            // InternalMobile.g:5083:5: lv_right_4_0= ruleExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getEvaluationStatementAccess().getRightExpressionParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_right_4_0=ruleExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getEvaluationStatementRule());
              					}
              					set(
              						current,
              						"right",
              						lv_right_4_0,
              						"org.xtext.example.Mobile.Expression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEvaluationStatement"


    // $ANTLR start "entryRuleBasicStatements"
    // InternalMobile.g:5104:1: entryRuleBasicStatements returns [EObject current=null] : iv_ruleBasicStatements= ruleBasicStatements EOF ;
    public final EObject entryRuleBasicStatements() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBasicStatements = null;


        try {
            // InternalMobile.g:5104:56: (iv_ruleBasicStatements= ruleBasicStatements EOF )
            // InternalMobile.g:5105:2: iv_ruleBasicStatements= ruleBasicStatements EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBasicStatementsRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBasicStatements=ruleBasicStatements();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBasicStatements; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBasicStatements"


    // $ANTLR start "ruleBasicStatements"
    // InternalMobile.g:5111:1: ruleBasicStatements returns [EObject current=null] : ( ( () otherlv_1= 'skip' ) | ( () otherlv_3= 'continue' ) | ( () otherlv_5= 'break' ) | ( () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) ) ) | ( () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) ) ) | ( () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )? ) | ( () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')' ) | this_FunctionExpression_23= ruleFunctionExpression ) ;
    public final EObject ruleBasicStatements() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token lv_name_8_0=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_14=null;
        Token otherlv_17=null;
        Token otherlv_20=null;
        Token otherlv_22=null;
        EObject lv_type_10_0 = null;

        EObject lv_expression1_12_0 = null;

        EObject lv_expression2_15_0 = null;

        EObject lv_expression3_18_0 = null;

        EObject lv_statement_21_0 = null;

        EObject this_FunctionExpression_23 = null;



        	enterRule();

        try {
            // InternalMobile.g:5117:2: ( ( ( () otherlv_1= 'skip' ) | ( () otherlv_3= 'continue' ) | ( () otherlv_5= 'break' ) | ( () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) ) ) | ( () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) ) ) | ( () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )? ) | ( () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')' ) | this_FunctionExpression_23= ruleFunctionExpression ) )
            // InternalMobile.g:5118:2: ( ( () otherlv_1= 'skip' ) | ( () otherlv_3= 'continue' ) | ( () otherlv_5= 'break' ) | ( () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) ) ) | ( () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) ) ) | ( () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )? ) | ( () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')' ) | this_FunctionExpression_23= ruleFunctionExpression )
            {
            // InternalMobile.g:5118:2: ( ( () otherlv_1= 'skip' ) | ( () otherlv_3= 'continue' ) | ( () otherlv_5= 'break' ) | ( () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) ) ) | ( () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) ) ) | ( () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )? ) | ( () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')' ) | this_FunctionExpression_23= ruleFunctionExpression )
            int alt69=8;
            switch ( input.LA(1) ) {
            case 116:
                {
                alt69=1;
                }
                break;
            case 117:
                {
                alt69=2;
                }
                break;
            case 118:
                {
                alt69=3;
                }
                break;
            case 115:
                {
                alt69=4;
                }
                break;
            case 119:
                {
                alt69=5;
                }
                break;
            case 120:
                {
                alt69=6;
                }
                break;
            case 29:
                {
                alt69=7;
                }
                break;
            case RULE_ID:
                {
                alt69=8;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 69, 0, input);

                throw nvae;
            }

            switch (alt69) {
                case 1 :
                    // InternalMobile.g:5119:3: ( () otherlv_1= 'skip' )
                    {
                    // InternalMobile.g:5119:3: ( () otherlv_1= 'skip' )
                    // InternalMobile.g:5120:4: () otherlv_1= 'skip'
                    {
                    // InternalMobile.g:5120:4: ()
                    // InternalMobile.g:5121:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getSkipStatementAction_0_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_1=(Token)match(input,116,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_1, grammarAccess.getBasicStatementsAccess().getSkipKeyword_0_1());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:5133:3: ( () otherlv_3= 'continue' )
                    {
                    // InternalMobile.g:5133:3: ( () otherlv_3= 'continue' )
                    // InternalMobile.g:5134:4: () otherlv_3= 'continue'
                    {
                    // InternalMobile.g:5134:4: ()
                    // InternalMobile.g:5135:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getContinueAction_1_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_3=(Token)match(input,117,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getBasicStatementsAccess().getContinueKeyword_1_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:5147:3: ( () otherlv_5= 'break' )
                    {
                    // InternalMobile.g:5147:3: ( () otherlv_5= 'break' )
                    // InternalMobile.g:5148:4: () otherlv_5= 'break'
                    {
                    // InternalMobile.g:5148:4: ()
                    // InternalMobile.g:5149:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getBreakAction_2_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_5=(Token)match(input,118,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getBasicStatementsAccess().getBreakKeyword_2_1());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:5161:3: ( () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) ) )
                    {
                    // InternalMobile.g:5161:3: ( () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) ) )
                    // InternalMobile.g:5162:4: () otherlv_7= 'var' ( (lv_name_8_0= RULE_ID ) ) otherlv_9= ':' ( (lv_type_10_0= ruleType ) ) otherlv_11= ':=' ( (lv_expression1_12_0= ruleExpression ) )
                    {
                    // InternalMobile.g:5162:4: ()
                    // InternalMobile.g:5163:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getFullStatementAction_3_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_7=(Token)match(input,115,FOLLOW_5); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getBasicStatementsAccess().getVarKeyword_3_1());
                      			
                    }
                    // InternalMobile.g:5173:4: ( (lv_name_8_0= RULE_ID ) )
                    // InternalMobile.g:5174:5: (lv_name_8_0= RULE_ID )
                    {
                    // InternalMobile.g:5174:5: (lv_name_8_0= RULE_ID )
                    // InternalMobile.g:5175:6: lv_name_8_0= RULE_ID
                    {
                    lv_name_8_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_name_8_0, grammarAccess.getBasicStatementsAccess().getNameIDTerminalRuleCall_3_2_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getBasicStatementsRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"name",
                      							lv_name_8_0,
                      							"org.eclipse.xtext.common.Terminals.ID");
                      					
                    }

                    }


                    }

                    otherlv_9=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getBasicStatementsAccess().getColonKeyword_3_3());
                      			
                    }
                    // InternalMobile.g:5195:4: ( (lv_type_10_0= ruleType ) )
                    // InternalMobile.g:5196:5: (lv_type_10_0= ruleType )
                    {
                    // InternalMobile.g:5196:5: (lv_type_10_0= ruleType )
                    // InternalMobile.g:5197:6: lv_type_10_0= ruleType
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getBasicStatementsAccess().getTypeTypeParserRuleCall_3_4_0());
                      					
                    }
                    pushFollow(FOLLOW_64);
                    lv_type_10_0=ruleType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getBasicStatementsRule());
                      						}
                      						set(
                      							current,
                      							"type",
                      							lv_type_10_0,
                      							"org.xtext.example.Mobile.Type");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    otherlv_11=(Token)match(input,64,FOLLOW_28); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_11, grammarAccess.getBasicStatementsAccess().getColonEqualsSignKeyword_3_5());
                      			
                    }
                    // InternalMobile.g:5218:4: ( (lv_expression1_12_0= ruleExpression ) )
                    // InternalMobile.g:5219:5: (lv_expression1_12_0= ruleExpression )
                    {
                    // InternalMobile.g:5219:5: (lv_expression1_12_0= ruleExpression )
                    // InternalMobile.g:5220:6: lv_expression1_12_0= ruleExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getBasicStatementsAccess().getExpression1ExpressionParserRuleCall_3_6_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_expression1_12_0=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getBasicStatementsRule());
                      						}
                      						set(
                      							current,
                      							"expression1",
                      							lv_expression1_12_0,
                      							"org.xtext.example.Mobile.Expression");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:5239:3: ( () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) ) )
                    {
                    // InternalMobile.g:5239:3: ( () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) ) )
                    // InternalMobile.g:5240:4: () otherlv_14= 'execute' ( (lv_expression2_15_0= ruleExpression ) )
                    {
                    // InternalMobile.g:5240:4: ()
                    // InternalMobile.g:5241:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getExecutionStatementAction_4_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_14=(Token)match(input,119,FOLLOW_28); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_14, grammarAccess.getBasicStatementsAccess().getExecuteKeyword_4_1());
                      			
                    }
                    // InternalMobile.g:5251:4: ( (lv_expression2_15_0= ruleExpression ) )
                    // InternalMobile.g:5252:5: (lv_expression2_15_0= ruleExpression )
                    {
                    // InternalMobile.g:5252:5: (lv_expression2_15_0= ruleExpression )
                    // InternalMobile.g:5253:6: lv_expression2_15_0= ruleExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getBasicStatementsAccess().getExpression2ExpressionParserRuleCall_4_2_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_expression2_15_0=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getBasicStatementsRule());
                      						}
                      						set(
                      							current,
                      							"expression2",
                      							lv_expression2_15_0,
                      							"org.xtext.example.Mobile.Expression");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:5272:3: ( () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )? )
                    {
                    // InternalMobile.g:5272:3: ( () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )? )
                    // InternalMobile.g:5273:4: () otherlv_17= 'return' ( (lv_expression3_18_0= ruleExpression ) )?
                    {
                    // InternalMobile.g:5273:4: ()
                    // InternalMobile.g:5274:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getReturnStatementAction_5_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_17=(Token)match(input,120,FOLLOW_65); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_17, grammarAccess.getBasicStatementsAccess().getReturnKeyword_5_1());
                      			
                    }
                    // InternalMobile.g:5284:4: ( (lv_expression3_18_0= ruleExpression ) )?
                    int alt68=2;
                    int LA68_0 = input.LA(1);

                    if ( ((LA68_0>=RULE_ID && LA68_0<=RULE_STRING)||LA68_0==29||LA68_0==86||LA68_0==90||LA68_0==92||(LA68_0>=106 && LA68_0<=111)||LA68_0==156||(LA68_0>=166 && LA68_0<=218)) ) {
                        alt68=1;
                    }
                    switch (alt68) {
                        case 1 :
                            // InternalMobile.g:5285:5: (lv_expression3_18_0= ruleExpression )
                            {
                            // InternalMobile.g:5285:5: (lv_expression3_18_0= ruleExpression )
                            // InternalMobile.g:5286:6: lv_expression3_18_0= ruleExpression
                            {
                            if ( state.backtracking==0 ) {

                              						newCompositeNode(grammarAccess.getBasicStatementsAccess().getExpression3ExpressionParserRuleCall_5_2_0());
                              					
                            }
                            pushFollow(FOLLOW_2);
                            lv_expression3_18_0=ruleExpression();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              						if (current==null) {
                              							current = createModelElementForParent(grammarAccess.getBasicStatementsRule());
                              						}
                              						set(
                              							current,
                              							"expression3",
                              							lv_expression3_18_0,
                              							"org.xtext.example.Mobile.Expression");
                              						afterParserOrEnumRuleCall();
                              					
                            }

                            }


                            }
                            break;

                    }


                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:5305:3: ( () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')' )
                    {
                    // InternalMobile.g:5305:3: ( () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')' )
                    // InternalMobile.g:5306:4: () otherlv_20= '(' ( (lv_statement_21_0= ruleStatement ) ) otherlv_22= ')'
                    {
                    // InternalMobile.g:5306:4: ()
                    // InternalMobile.g:5307:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getBasicStatementsAccess().getBractedStatementAction_6_0(),
                      						current);
                      				
                    }

                    }

                    otherlv_20=(Token)match(input,29,FOLLOW_62); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_20, grammarAccess.getBasicStatementsAccess().getLeftParenthesisKeyword_6_1());
                      			
                    }
                    // InternalMobile.g:5317:4: ( (lv_statement_21_0= ruleStatement ) )
                    // InternalMobile.g:5318:5: (lv_statement_21_0= ruleStatement )
                    {
                    // InternalMobile.g:5318:5: (lv_statement_21_0= ruleStatement )
                    // InternalMobile.g:5319:6: lv_statement_21_0= ruleStatement
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getBasicStatementsAccess().getStatementStatementParserRuleCall_6_2_0());
                      					
                    }
                    pushFollow(FOLLOW_45);
                    lv_statement_21_0=ruleStatement();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getBasicStatementsRule());
                      						}
                      						set(
                      							current,
                      							"statement",
                      							lv_statement_21_0,
                      							"org.xtext.example.Mobile.Statement");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    otherlv_22=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_22, grammarAccess.getBasicStatementsAccess().getRightParenthesisKeyword_6_3());
                      			
                    }

                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:5342:3: this_FunctionExpression_23= ruleFunctionExpression
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getBasicStatementsAccess().getFunctionExpressionParserRuleCall_7());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_FunctionExpression_23=ruleFunctionExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_FunctionExpression_23;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBasicStatements"


    // $ANTLR start "entryRuleFunctionExpression"
    // InternalMobile.g:5354:1: entryRuleFunctionExpression returns [EObject current=null] : iv_ruleFunctionExpression= ruleFunctionExpression EOF ;
    public final EObject entryRuleFunctionExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleFunctionExpression = null;


        try {
            // InternalMobile.g:5354:59: (iv_ruleFunctionExpression= ruleFunctionExpression EOF )
            // InternalMobile.g:5355:2: iv_ruleFunctionExpression= ruleFunctionExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getFunctionExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleFunctionExpression=ruleFunctionExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleFunctionExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleFunctionExpression"


    // $ANTLR start "ruleFunctionExpression"
    // InternalMobile.g:5361:1: ruleFunctionExpression returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' ) ;
    public final EObject ruleFunctionExpression() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_params_2_0 = null;

        EObject lv_params_4_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:5367:2: ( ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' ) )
            // InternalMobile.g:5368:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' )
            {
            // InternalMobile.g:5368:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')' )
            // InternalMobile.g:5369:3: ( (lv_name_0_0= RULE_ID ) ) otherlv_1= '(' ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )? otherlv_5= ')'
            {
            // InternalMobile.g:5369:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalMobile.g:5370:4: (lv_name_0_0= RULE_ID )
            {
            // InternalMobile.g:5370:4: (lv_name_0_0= RULE_ID )
            // InternalMobile.g:5371:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_23); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_0_0, grammarAccess.getFunctionExpressionAccess().getNameIDTerminalRuleCall_0_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getFunctionExpressionRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_0_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_1=(Token)match(input,29,FOLLOW_66); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getFunctionExpressionAccess().getLeftParenthesisKeyword_1());
              		
            }
            // InternalMobile.g:5391:3: ( ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )* )?
            int alt71=2;
            int LA71_0 = input.LA(1);

            if ( ((LA71_0>=RULE_ID && LA71_0<=RULE_STRING)||LA71_0==29||LA71_0==86||LA71_0==90||LA71_0==92||(LA71_0>=106 && LA71_0<=111)||LA71_0==156||(LA71_0>=166 && LA71_0<=218)) ) {
                alt71=1;
            }
            switch (alt71) {
                case 1 :
                    // InternalMobile.g:5392:4: ( (lv_params_2_0= ruleExpression ) ) (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )*
                    {
                    // InternalMobile.g:5392:4: ( (lv_params_2_0= ruleExpression ) )
                    // InternalMobile.g:5393:5: (lv_params_2_0= ruleExpression )
                    {
                    // InternalMobile.g:5393:5: (lv_params_2_0= ruleExpression )
                    // InternalMobile.g:5394:6: lv_params_2_0= ruleExpression
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getFunctionExpressionAccess().getParamsExpressionParserRuleCall_2_0_0());
                      					
                    }
                    pushFollow(FOLLOW_19);
                    lv_params_2_0=ruleExpression();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getFunctionExpressionRule());
                      						}
                      						add(
                      							current,
                      							"params",
                      							lv_params_2_0,
                      							"org.xtext.example.Mobile.Expression");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }

                    // InternalMobile.g:5411:4: (otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) ) )*
                    loop70:
                    do {
                        int alt70=2;
                        int LA70_0 = input.LA(1);

                        if ( (LA70_0==30) ) {
                            alt70=1;
                        }


                        switch (alt70) {
                    	case 1 :
                    	    // InternalMobile.g:5412:5: otherlv_3= ',' ( (lv_params_4_0= ruleExpression ) )
                    	    {
                    	    otherlv_3=(Token)match(input,30,FOLLOW_28); if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      					newLeafNode(otherlv_3, grammarAccess.getFunctionExpressionAccess().getCommaKeyword_2_1_0());
                    	      				
                    	    }
                    	    // InternalMobile.g:5416:5: ( (lv_params_4_0= ruleExpression ) )
                    	    // InternalMobile.g:5417:6: (lv_params_4_0= ruleExpression )
                    	    {
                    	    // InternalMobile.g:5417:6: (lv_params_4_0= ruleExpression )
                    	    // InternalMobile.g:5418:7: lv_params_4_0= ruleExpression
                    	    {
                    	    if ( state.backtracking==0 ) {

                    	      							newCompositeNode(grammarAccess.getFunctionExpressionAccess().getParamsExpressionParserRuleCall_2_1_1_0());
                    	      						
                    	    }
                    	    pushFollow(FOLLOW_19);
                    	    lv_params_4_0=ruleExpression();

                    	    state._fsp--;
                    	    if (state.failed) return current;
                    	    if ( state.backtracking==0 ) {

                    	      							if (current==null) {
                    	      								current = createModelElementForParent(grammarAccess.getFunctionExpressionRule());
                    	      							}
                    	      							add(
                    	      								current,
                    	      								"params",
                    	      								lv_params_4_0,
                    	      								"org.xtext.example.Mobile.Expression");
                    	      							afterParserOrEnumRuleCall();
                    	      						
                    	    }

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop70;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_5=(Token)match(input,31,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getFunctionExpressionAccess().getRightParenthesisKeyword_3());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFunctionExpression"


    // $ANTLR start "entryRuleScreen"
    // InternalMobile.g:5445:1: entryRuleScreen returns [EObject current=null] : iv_ruleScreen= ruleScreen EOF ;
    public final EObject entryRuleScreen() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleScreen = null;


        try {
            // InternalMobile.g:5445:47: (iv_ruleScreen= ruleScreen EOF )
            // InternalMobile.g:5446:2: iv_ruleScreen= ruleScreen EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getScreenRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleScreen=ruleScreen();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleScreen; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleScreen"


    // $ANTLR start "ruleScreen"
    // InternalMobile.g:5452:1: ruleScreen returns [EObject current=null] : (otherlv_0= 'screen' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_text_3_0= RULE_STRING ) )* ( (lv_layout_4_0= ruleLayout ) )? ( (lv_viewGUIElements_5_0= ruleViewGUIElement ) )* ( (lv_style_6_0= ruleStyle ) )* otherlv_7= '}' ) ;
    public final EObject ruleScreen() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token lv_text_3_0=null;
        Token otherlv_7=null;
        Enumerator lv_layout_4_0 = null;

        EObject lv_viewGUIElements_5_0 = null;

        EObject lv_style_6_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:5458:2: ( (otherlv_0= 'screen' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_text_3_0= RULE_STRING ) )* ( (lv_layout_4_0= ruleLayout ) )? ( (lv_viewGUIElements_5_0= ruleViewGUIElement ) )* ( (lv_style_6_0= ruleStyle ) )* otherlv_7= '}' ) )
            // InternalMobile.g:5459:2: (otherlv_0= 'screen' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_text_3_0= RULE_STRING ) )* ( (lv_layout_4_0= ruleLayout ) )? ( (lv_viewGUIElements_5_0= ruleViewGUIElement ) )* ( (lv_style_6_0= ruleStyle ) )* otherlv_7= '}' )
            {
            // InternalMobile.g:5459:2: (otherlv_0= 'screen' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_text_3_0= RULE_STRING ) )* ( (lv_layout_4_0= ruleLayout ) )? ( (lv_viewGUIElements_5_0= ruleViewGUIElement ) )* ( (lv_style_6_0= ruleStyle ) )* otherlv_7= '}' )
            // InternalMobile.g:5460:3: otherlv_0= 'screen' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_text_3_0= RULE_STRING ) )* ( (lv_layout_4_0= ruleLayout ) )? ( (lv_viewGUIElements_5_0= ruleViewGUIElement ) )* ( (lv_style_6_0= ruleStyle ) )* otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,121,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getScreenAccess().getScreenKeyword_0());
              		
            }
            // InternalMobile.g:5464:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:5465:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:5465:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:5466:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getScreenAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getScreenRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_67); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getScreenAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:5486:3: ( (lv_text_3_0= RULE_STRING ) )*
            loop72:
            do {
                int alt72=2;
                int LA72_0 = input.LA(1);

                if ( (LA72_0==RULE_STRING) ) {
                    alt72=1;
                }


                switch (alt72) {
            	case 1 :
            	    // InternalMobile.g:5487:4: (lv_text_3_0= RULE_STRING )
            	    {
            	    // InternalMobile.g:5487:4: (lv_text_3_0= RULE_STRING )
            	    // InternalMobile.g:5488:5: lv_text_3_0= RULE_STRING
            	    {
            	    lv_text_3_0=(Token)match(input,RULE_STRING,FOLLOW_67); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					newLeafNode(lv_text_3_0, grammarAccess.getScreenAccess().getTextSTRINGTerminalRuleCall_3_0());
            	      				
            	    }
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElement(grammarAccess.getScreenRule());
            	      					}
            	      					addWithLastConsumed(
            	      						current,
            	      						"text",
            	      						lv_text_3_0,
            	      						"org.eclipse.xtext.common.Terminals.STRING");
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop72;
                }
            } while (true);

            // InternalMobile.g:5504:3: ( (lv_layout_4_0= ruleLayout ) )?
            int alt73=2;
            int LA73_0 = input.LA(1);

            if ( ((LA73_0>=219 && LA73_0<=220)) ) {
                alt73=1;
            }
            switch (alt73) {
                case 1 :
                    // InternalMobile.g:5505:4: (lv_layout_4_0= ruleLayout )
                    {
                    // InternalMobile.g:5505:4: (lv_layout_4_0= ruleLayout )
                    // InternalMobile.g:5506:5: lv_layout_4_0= ruleLayout
                    {
                    if ( state.backtracking==0 ) {

                      					newCompositeNode(grammarAccess.getScreenAccess().getLayoutLayoutEnumRuleCall_4_0());
                      				
                    }
                    pushFollow(FOLLOW_68);
                    lv_layout_4_0=ruleLayout();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElementForParent(grammarAccess.getScreenRule());
                      					}
                      					set(
                      						current,
                      						"layout",
                      						lv_layout_4_0,
                      						"org.xtext.example.Mobile.Layout");
                      					afterParserOrEnumRuleCall();
                      				
                    }

                    }


                    }
                    break;

            }

            // InternalMobile.g:5523:3: ( (lv_viewGUIElements_5_0= ruleViewGUIElement ) )*
            loop74:
            do {
                int alt74=2;
                int LA74_0 = input.LA(1);

                if ( (LA74_0==69||LA74_0==124||(LA74_0>=130 && LA74_0<=131)||LA74_0==133||(LA74_0>=137 && LA74_0<=141)) ) {
                    alt74=1;
                }


                switch (alt74) {
            	case 1 :
            	    // InternalMobile.g:5524:4: (lv_viewGUIElements_5_0= ruleViewGUIElement )
            	    {
            	    // InternalMobile.g:5524:4: (lv_viewGUIElements_5_0= ruleViewGUIElement )
            	    // InternalMobile.g:5525:5: lv_viewGUIElements_5_0= ruleViewGUIElement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getScreenAccess().getViewGUIElementsViewGUIElementParserRuleCall_5_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_68);
            	    lv_viewGUIElements_5_0=ruleViewGUIElement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getScreenRule());
            	      					}
            	      					add(
            	      						current,
            	      						"viewGUIElements",
            	      						lv_viewGUIElements_5_0,
            	      						"org.xtext.example.Mobile.ViewGUIElement");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop74;
                }
            } while (true);

            // InternalMobile.g:5542:3: ( (lv_style_6_0= ruleStyle ) )*
            loop75:
            do {
                int alt75=2;
                int LA75_0 = input.LA(1);

                if ( (LA75_0==128) ) {
                    alt75=1;
                }


                switch (alt75) {
            	case 1 :
            	    // InternalMobile.g:5543:4: (lv_style_6_0= ruleStyle )
            	    {
            	    // InternalMobile.g:5543:4: (lv_style_6_0= ruleStyle )
            	    // InternalMobile.g:5544:5: lv_style_6_0= ruleStyle
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getScreenAccess().getStyleStyleParserRuleCall_6_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_69);
            	    lv_style_6_0=ruleStyle();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getScreenRule());
            	      					}
            	      					add(
            	      						current,
            	      						"style",
            	      						lv_style_6_0,
            	      						"org.xtext.example.Mobile.Style");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop75;
                }
            } while (true);

            otherlv_7=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_7, grammarAccess.getScreenAccess().getRightCurlyBracketKeyword_7());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleScreen"


    // $ANTLR start "entryRuleMenu"
    // InternalMobile.g:5569:1: entryRuleMenu returns [EObject current=null] : iv_ruleMenu= ruleMenu EOF ;
    public final EObject entryRuleMenu() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMenu = null;


        try {
            // InternalMobile.g:5569:45: (iv_ruleMenu= ruleMenu EOF )
            // InternalMobile.g:5570:2: iv_ruleMenu= ruleMenu EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getMenuRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleMenu=ruleMenu();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleMenu; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMenu"


    // $ANTLR start "ruleMenu"
    // InternalMobile.g:5576:1: ruleMenu returns [EObject current=null] : ( () otherlv_1= 'menu' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_items_4_0= ruleItemMenu ) )* otherlv_5= '}' ) ;
    public final EObject ruleMenu() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_items_4_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:5582:2: ( ( () otherlv_1= 'menu' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_items_4_0= ruleItemMenu ) )* otherlv_5= '}' ) )
            // InternalMobile.g:5583:2: ( () otherlv_1= 'menu' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_items_4_0= ruleItemMenu ) )* otherlv_5= '}' )
            {
            // InternalMobile.g:5583:2: ( () otherlv_1= 'menu' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_items_4_0= ruleItemMenu ) )* otherlv_5= '}' )
            // InternalMobile.g:5584:3: () otherlv_1= 'menu' ( (lv_name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_items_4_0= ruleItemMenu ) )* otherlv_5= '}'
            {
            // InternalMobile.g:5584:3: ()
            // InternalMobile.g:5585:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getMenuAccess().getMenuAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,122,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getMenuAccess().getMenuKeyword_1());
              		
            }
            // InternalMobile.g:5595:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalMobile.g:5596:4: (lv_name_2_0= RULE_ID )
            {
            // InternalMobile.g:5596:4: (lv_name_2_0= RULE_ID )
            // InternalMobile.g:5597:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_2_0, grammarAccess.getMenuAccess().getNameIDTerminalRuleCall_2_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getMenuRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_2_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_3=(Token)match(input,17,FOLLOW_70); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getMenuAccess().getLeftCurlyBracketKeyword_3());
              		
            }
            // InternalMobile.g:5617:3: ( (lv_items_4_0= ruleItemMenu ) )*
            loop76:
            do {
                int alt76=2;
                int LA76_0 = input.LA(1);

                if ( (LA76_0==123) ) {
                    alt76=1;
                }


                switch (alt76) {
            	case 1 :
            	    // InternalMobile.g:5618:4: (lv_items_4_0= ruleItemMenu )
            	    {
            	    // InternalMobile.g:5618:4: (lv_items_4_0= ruleItemMenu )
            	    // InternalMobile.g:5619:5: lv_items_4_0= ruleItemMenu
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getMenuAccess().getItemsItemMenuParserRuleCall_4_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_70);
            	    lv_items_4_0=ruleItemMenu();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getMenuRule());
            	      					}
            	      					add(
            	      						current,
            	      						"items",
            	      						lv_items_4_0,
            	      						"org.xtext.example.Mobile.ItemMenu");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop76;
                }
            } while (true);

            otherlv_5=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_5, grammarAccess.getMenuAccess().getRightCurlyBracketKeyword_5());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMenu"


    // $ANTLR start "entryRuleItemMenu"
    // InternalMobile.g:5644:1: entryRuleItemMenu returns [EObject current=null] : iv_ruleItemMenu= ruleItemMenu EOF ;
    public final EObject entryRuleItemMenu() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleItemMenu = null;


        try {
            // InternalMobile.g:5644:49: (iv_ruleItemMenu= ruleItemMenu EOF )
            // InternalMobile.g:5645:2: iv_ruleItemMenu= ruleItemMenu EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getItemMenuRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleItemMenu=ruleItemMenu();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleItemMenu; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleItemMenu"


    // $ANTLR start "ruleItemMenu"
    // InternalMobile.g:5651:1: ruleItemMenu returns [EObject current=null] : (otherlv_0= 'item' otherlv_1= '{' ( (lv_text_2_0= RULE_STRING ) ) ( (lv_icon_3_0= ruleIcon ) )? ( (lv_show_4_0= ruleStatus ) )? ( (lv_subMenu_5_0= ruleItemMenu ) )* otherlv_6= '}' ) ;
    public final EObject ruleItemMenu() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_text_2_0=null;
        Token otherlv_6=null;
        Enumerator lv_icon_3_0 = null;

        Enumerator lv_show_4_0 = null;

        EObject lv_subMenu_5_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:5657:2: ( (otherlv_0= 'item' otherlv_1= '{' ( (lv_text_2_0= RULE_STRING ) ) ( (lv_icon_3_0= ruleIcon ) )? ( (lv_show_4_0= ruleStatus ) )? ( (lv_subMenu_5_0= ruleItemMenu ) )* otherlv_6= '}' ) )
            // InternalMobile.g:5658:2: (otherlv_0= 'item' otherlv_1= '{' ( (lv_text_2_0= RULE_STRING ) ) ( (lv_icon_3_0= ruleIcon ) )? ( (lv_show_4_0= ruleStatus ) )? ( (lv_subMenu_5_0= ruleItemMenu ) )* otherlv_6= '}' )
            {
            // InternalMobile.g:5658:2: (otherlv_0= 'item' otherlv_1= '{' ( (lv_text_2_0= RULE_STRING ) ) ( (lv_icon_3_0= ruleIcon ) )? ( (lv_show_4_0= ruleStatus ) )? ( (lv_subMenu_5_0= ruleItemMenu ) )* otherlv_6= '}' )
            // InternalMobile.g:5659:3: otherlv_0= 'item' otherlv_1= '{' ( (lv_text_2_0= RULE_STRING ) ) ( (lv_icon_3_0= ruleIcon ) )? ( (lv_show_4_0= ruleStatus ) )? ( (lv_subMenu_5_0= ruleItemMenu ) )* otherlv_6= '}'
            {
            otherlv_0=(Token)match(input,123,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getItemMenuAccess().getItemKeyword_0());
              		
            }
            otherlv_1=(Token)match(input,17,FOLLOW_71); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getItemMenuAccess().getLeftCurlyBracketKeyword_1());
              		
            }
            // InternalMobile.g:5667:3: ( (lv_text_2_0= RULE_STRING ) )
            // InternalMobile.g:5668:4: (lv_text_2_0= RULE_STRING )
            {
            // InternalMobile.g:5668:4: (lv_text_2_0= RULE_STRING )
            // InternalMobile.g:5669:5: lv_text_2_0= RULE_STRING
            {
            lv_text_2_0=(Token)match(input,RULE_STRING,FOLLOW_72); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_text_2_0, grammarAccess.getItemMenuAccess().getTextSTRINGTerminalRuleCall_2_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getItemMenuRule());
              					}
              					setWithLastConsumed(
              						current,
              						"text",
              						lv_text_2_0,
              						"org.eclipse.xtext.common.Terminals.STRING");
              				
            }

            }


            }

            // InternalMobile.g:5685:3: ( (lv_icon_3_0= ruleIcon ) )?
            int alt77=2;
            int LA77_0 = input.LA(1);

            if ( ((LA77_0>=221 && LA77_0<=222)) ) {
                alt77=1;
            }
            switch (alt77) {
                case 1 :
                    // InternalMobile.g:5686:4: (lv_icon_3_0= ruleIcon )
                    {
                    // InternalMobile.g:5686:4: (lv_icon_3_0= ruleIcon )
                    // InternalMobile.g:5687:5: lv_icon_3_0= ruleIcon
                    {
                    if ( state.backtracking==0 ) {

                      					newCompositeNode(grammarAccess.getItemMenuAccess().getIconIconEnumRuleCall_3_0());
                      				
                    }
                    pushFollow(FOLLOW_73);
                    lv_icon_3_0=ruleIcon();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElementForParent(grammarAccess.getItemMenuRule());
                      					}
                      					set(
                      						current,
                      						"icon",
                      						lv_icon_3_0,
                      						"org.xtext.example.Mobile.Icon");
                      					afterParserOrEnumRuleCall();
                      				
                    }

                    }


                    }
                    break;

            }

            // InternalMobile.g:5704:3: ( (lv_show_4_0= ruleStatus ) )?
            int alt78=2;
            int LA78_0 = input.LA(1);

            if ( ((LA78_0>=223 && LA78_0<=226)) ) {
                alt78=1;
            }
            switch (alt78) {
                case 1 :
                    // InternalMobile.g:5705:4: (lv_show_4_0= ruleStatus )
                    {
                    // InternalMobile.g:5705:4: (lv_show_4_0= ruleStatus )
                    // InternalMobile.g:5706:5: lv_show_4_0= ruleStatus
                    {
                    if ( state.backtracking==0 ) {

                      					newCompositeNode(grammarAccess.getItemMenuAccess().getShowStatusEnumRuleCall_4_0());
                      				
                    }
                    pushFollow(FOLLOW_70);
                    lv_show_4_0=ruleStatus();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElementForParent(grammarAccess.getItemMenuRule());
                      					}
                      					set(
                      						current,
                      						"show",
                      						lv_show_4_0,
                      						"org.xtext.example.Mobile.Status");
                      					afterParserOrEnumRuleCall();
                      				
                    }

                    }


                    }
                    break;

            }

            // InternalMobile.g:5723:3: ( (lv_subMenu_5_0= ruleItemMenu ) )*
            loop79:
            do {
                int alt79=2;
                int LA79_0 = input.LA(1);

                if ( (LA79_0==123) ) {
                    alt79=1;
                }


                switch (alt79) {
            	case 1 :
            	    // InternalMobile.g:5724:4: (lv_subMenu_5_0= ruleItemMenu )
            	    {
            	    // InternalMobile.g:5724:4: (lv_subMenu_5_0= ruleItemMenu )
            	    // InternalMobile.g:5725:5: lv_subMenu_5_0= ruleItemMenu
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getItemMenuAccess().getSubMenuItemMenuParserRuleCall_5_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_70);
            	    lv_subMenu_5_0=ruleItemMenu();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getItemMenuRule());
            	      					}
            	      					add(
            	      						current,
            	      						"subMenu",
            	      						lv_subMenu_5_0,
            	      						"org.xtext.example.Mobile.ItemMenu");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop79;
                }
            } while (true);

            otherlv_6=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_6, grammarAccess.getItemMenuAccess().getRightCurlyBracketKeyword_6());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleItemMenu"


    // $ANTLR start "entryRuleViewGUIElement"
    // InternalMobile.g:5750:1: entryRuleViewGUIElement returns [EObject current=null] : iv_ruleViewGUIElement= ruleViewGUIElement EOF ;
    public final EObject entryRuleViewGUIElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleViewGUIElement = null;


        try {
            // InternalMobile.g:5750:55: (iv_ruleViewGUIElement= ruleViewGUIElement EOF )
            // InternalMobile.g:5751:2: iv_ruleViewGUIElement= ruleViewGUIElement EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getViewGUIElementRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleViewGUIElement=ruleViewGUIElement();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleViewGUIElement; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleViewGUIElement"


    // $ANTLR start "ruleViewGUIElement"
    // InternalMobile.g:5757:1: ruleViewGUIElement returns [EObject current=null] : (this_RadioGroup_0= ruleRadioGroup | this_Spinner_1= ruleSpinner | this_TextInput_2= ruleTextInput | this_TextView_3= ruleTextView | this_Image_4= ruleImage | this_Switch_5= ruleSwitch | this_Button_6= ruleButton | this_Scroll_7= ruleScroll | this_CheckBox_8= ruleCheckBox | this_Bar_9= ruleBar ) ;
    public final EObject ruleViewGUIElement() throws RecognitionException {
        EObject current = null;

        EObject this_RadioGroup_0 = null;

        EObject this_Spinner_1 = null;

        EObject this_TextInput_2 = null;

        EObject this_TextView_3 = null;

        EObject this_Image_4 = null;

        EObject this_Switch_5 = null;

        EObject this_Button_6 = null;

        EObject this_Scroll_7 = null;

        EObject this_CheckBox_8 = null;

        EObject this_Bar_9 = null;



        	enterRule();

        try {
            // InternalMobile.g:5763:2: ( (this_RadioGroup_0= ruleRadioGroup | this_Spinner_1= ruleSpinner | this_TextInput_2= ruleTextInput | this_TextView_3= ruleTextView | this_Image_4= ruleImage | this_Switch_5= ruleSwitch | this_Button_6= ruleButton | this_Scroll_7= ruleScroll | this_CheckBox_8= ruleCheckBox | this_Bar_9= ruleBar ) )
            // InternalMobile.g:5764:2: (this_RadioGroup_0= ruleRadioGroup | this_Spinner_1= ruleSpinner | this_TextInput_2= ruleTextInput | this_TextView_3= ruleTextView | this_Image_4= ruleImage | this_Switch_5= ruleSwitch | this_Button_6= ruleButton | this_Scroll_7= ruleScroll | this_CheckBox_8= ruleCheckBox | this_Bar_9= ruleBar )
            {
            // InternalMobile.g:5764:2: (this_RadioGroup_0= ruleRadioGroup | this_Spinner_1= ruleSpinner | this_TextInput_2= ruleTextInput | this_TextView_3= ruleTextView | this_Image_4= ruleImage | this_Switch_5= ruleSwitch | this_Button_6= ruleButton | this_Scroll_7= ruleScroll | this_CheckBox_8= ruleCheckBox | this_Bar_9= ruleBar )
            int alt80=10;
            switch ( input.LA(1) ) {
            case 124:
                {
                alt80=1;
                }
                break;
            case 130:
                {
                alt80=2;
                }
                break;
            case 131:
                {
                alt80=3;
                }
                break;
            case 133:
                {
                alt80=4;
                }
                break;
            case 69:
                {
                alt80=5;
                }
                break;
            case 137:
                {
                alt80=6;
                }
                break;
            case 138:
                {
                alt80=7;
                }
                break;
            case 139:
                {
                alt80=8;
                }
                break;
            case 140:
                {
                alt80=9;
                }
                break;
            case 141:
                {
                alt80=10;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 80, 0, input);

                throw nvae;
            }

            switch (alt80) {
                case 1 :
                    // InternalMobile.g:5765:3: this_RadioGroup_0= ruleRadioGroup
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getRadioGroupParserRuleCall_0());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_RadioGroup_0=ruleRadioGroup();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_RadioGroup_0;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:5774:3: this_Spinner_1= ruleSpinner
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getSpinnerParserRuleCall_1());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Spinner_1=ruleSpinner();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Spinner_1;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:5783:3: this_TextInput_2= ruleTextInput
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getTextInputParserRuleCall_2());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_TextInput_2=ruleTextInput();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_TextInput_2;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:5792:3: this_TextView_3= ruleTextView
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getTextViewParserRuleCall_3());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_TextView_3=ruleTextView();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_TextView_3;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 5 :
                    // InternalMobile.g:5801:3: this_Image_4= ruleImage
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getImageParserRuleCall_4());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Image_4=ruleImage();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Image_4;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 6 :
                    // InternalMobile.g:5810:3: this_Switch_5= ruleSwitch
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getSwitchParserRuleCall_5());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Switch_5=ruleSwitch();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Switch_5;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 7 :
                    // InternalMobile.g:5819:3: this_Button_6= ruleButton
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getButtonParserRuleCall_6());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Button_6=ruleButton();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Button_6;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 8 :
                    // InternalMobile.g:5828:3: this_Scroll_7= ruleScroll
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getScrollParserRuleCall_7());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Scroll_7=ruleScroll();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Scroll_7;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 9 :
                    // InternalMobile.g:5837:3: this_CheckBox_8= ruleCheckBox
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getCheckBoxParserRuleCall_8());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_CheckBox_8=ruleCheckBox();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_CheckBox_8;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;
                case 10 :
                    // InternalMobile.g:5846:3: this_Bar_9= ruleBar
                    {
                    if ( state.backtracking==0 ) {

                      			newCompositeNode(grammarAccess.getViewGUIElementAccess().getBarParserRuleCall_9());
                      		
                    }
                    pushFollow(FOLLOW_2);
                    this_Bar_9=ruleBar();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current = this_Bar_9;
                      			afterParserOrEnumRuleCall();
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleViewGUIElement"


    // $ANTLR start "entryRuleRadioGroup"
    // InternalMobile.g:5858:1: entryRuleRadioGroup returns [EObject current=null] : iv_ruleRadioGroup= ruleRadioGroup EOF ;
    public final EObject entryRuleRadioGroup() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRadioGroup = null;


        try {
            // InternalMobile.g:5858:51: (iv_ruleRadioGroup= ruleRadioGroup EOF )
            // InternalMobile.g:5859:2: iv_ruleRadioGroup= ruleRadioGroup EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getRadioGroupRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleRadioGroup=ruleRadioGroup();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleRadioGroup; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRadioGroup"


    // $ANTLR start "ruleRadioGroup"
    // InternalMobile.g:5865:1: ruleRadioGroup returns [EObject current=null] : (otherlv_0= 'radioGroup' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) ) )? (otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) ) )? (otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) ) )? ( (lv_items_11_0= ruleRadioButton ) )* otherlv_12= '}' ) ;
    public final EObject ruleRadioGroup() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token lv_label_8_0=null;
        Token otherlv_9=null;
        Token otherlv_12=null;
        Enumerator lv_ore_6_0 = null;

        EObject lv_style_10_0 = null;

        EObject lv_items_11_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:5871:2: ( (otherlv_0= 'radioGroup' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) ) )? (otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) ) )? (otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) ) )? ( (lv_items_11_0= ruleRadioButton ) )* otherlv_12= '}' ) )
            // InternalMobile.g:5872:2: (otherlv_0= 'radioGroup' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) ) )? (otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) ) )? (otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) ) )? ( (lv_items_11_0= ruleRadioButton ) )* otherlv_12= '}' )
            {
            // InternalMobile.g:5872:2: (otherlv_0= 'radioGroup' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) ) )? (otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) ) )? (otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) ) )? ( (lv_items_11_0= ruleRadioButton ) )* otherlv_12= '}' )
            // InternalMobile.g:5873:3: otherlv_0= 'radioGroup' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) ) )? (otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) ) )? (otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) ) )? ( (lv_items_11_0= ruleRadioButton ) )* otherlv_12= '}'
            {
            otherlv_0=(Token)match(input,124,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getRadioGroupAccess().getRadioGroupKeyword_0());
              		
            }
            // InternalMobile.g:5877:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:5878:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:5878:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:5879:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getRadioGroupAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getRadioGroupRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_74); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getRadioGroupAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:5899:3: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
            int alt81=2;
            int LA81_0 = input.LA(1);

            if ( (LA81_0==125) ) {
                alt81=1;
            }
            switch (alt81) {
                case 1 :
                    // InternalMobile.g:5900:4: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getRadioGroupAccess().getHintKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:5904:4: ( (lv_hint_4_0= RULE_STRING ) )
                    // InternalMobile.g:5905:5: (lv_hint_4_0= RULE_STRING )
                    {
                    // InternalMobile.g:5905:5: (lv_hint_4_0= RULE_STRING )
                    // InternalMobile.g:5906:6: lv_hint_4_0= RULE_STRING
                    {
                    lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_75); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_hint_4_0, grammarAccess.getRadioGroupAccess().getHintSTRINGTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getRadioGroupRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"hint",
                      							lv_hint_4_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:5923:3: (otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) ) )?
            int alt82=2;
            int LA82_0 = input.LA(1);

            if ( (LA82_0==126) ) {
                alt82=1;
            }
            switch (alt82) {
                case 1 :
                    // InternalMobile.g:5924:4: otherlv_5= 'orientation' ( (lv_ore_6_0= ruleOrientation ) )
                    {
                    otherlv_5=(Token)match(input,126,FOLLOW_76); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getRadioGroupAccess().getOrientationKeyword_4_0());
                      			
                    }
                    // InternalMobile.g:5928:4: ( (lv_ore_6_0= ruleOrientation ) )
                    // InternalMobile.g:5929:5: (lv_ore_6_0= ruleOrientation )
                    {
                    // InternalMobile.g:5929:5: (lv_ore_6_0= ruleOrientation )
                    // InternalMobile.g:5930:6: lv_ore_6_0= ruleOrientation
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getRadioGroupAccess().getOreOrientationEnumRuleCall_4_1_0());
                      					
                    }
                    pushFollow(FOLLOW_77);
                    lv_ore_6_0=ruleOrientation();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getRadioGroupRule());
                      						}
                      						set(
                      							current,
                      							"ore",
                      							lv_ore_6_0,
                      							"org.xtext.example.Mobile.Orientation");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:5948:3: (otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) ) )?
            int alt83=2;
            int LA83_0 = input.LA(1);

            if ( (LA83_0==127) ) {
                alt83=1;
            }
            switch (alt83) {
                case 1 :
                    // InternalMobile.g:5949:4: otherlv_7= 'label' ( (lv_label_8_0= RULE_STRING ) )
                    {
                    otherlv_7=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getRadioGroupAccess().getLabelKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:5953:4: ( (lv_label_8_0= RULE_STRING ) )
                    // InternalMobile.g:5954:5: (lv_label_8_0= RULE_STRING )
                    {
                    // InternalMobile.g:5954:5: (lv_label_8_0= RULE_STRING )
                    // InternalMobile.g:5955:6: lv_label_8_0= RULE_STRING
                    {
                    lv_label_8_0=(Token)match(input,RULE_STRING,FOLLOW_78); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_label_8_0, grammarAccess.getRadioGroupAccess().getLabelSTRINGTerminalRuleCall_5_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getRadioGroupRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"label",
                      							lv_label_8_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:5972:3: (otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) ) )?
            int alt84=2;
            int LA84_0 = input.LA(1);

            if ( (LA84_0==128) ) {
                alt84=1;
            }
            switch (alt84) {
                case 1 :
                    // InternalMobile.g:5973:4: otherlv_9= 'style' ( (lv_style_10_0= ruleStyleAssignment ) )
                    {
                    otherlv_9=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getRadioGroupAccess().getStyleKeyword_6_0());
                      			
                    }
                    // InternalMobile.g:5977:4: ( (lv_style_10_0= ruleStyleAssignment ) )
                    // InternalMobile.g:5978:5: (lv_style_10_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:5978:5: (lv_style_10_0= ruleStyleAssignment )
                    // InternalMobile.g:5979:6: lv_style_10_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getRadioGroupAccess().getStyleStyleAssignmentParserRuleCall_6_1_0());
                      					
                    }
                    pushFollow(FOLLOW_70);
                    lv_style_10_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getRadioGroupRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_10_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:5997:3: ( (lv_items_11_0= ruleRadioButton ) )*
            loop85:
            do {
                int alt85=2;
                int LA85_0 = input.LA(1);

                if ( (LA85_0==123) ) {
                    alt85=1;
                }


                switch (alt85) {
            	case 1 :
            	    // InternalMobile.g:5998:4: (lv_items_11_0= ruleRadioButton )
            	    {
            	    // InternalMobile.g:5998:4: (lv_items_11_0= ruleRadioButton )
            	    // InternalMobile.g:5999:5: lv_items_11_0= ruleRadioButton
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getRadioGroupAccess().getItemsRadioButtonParserRuleCall_7_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_70);
            	    lv_items_11_0=ruleRadioButton();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getRadioGroupRule());
            	      					}
            	      					add(
            	      						current,
            	      						"items",
            	      						lv_items_11_0,
            	      						"org.xtext.example.Mobile.RadioButton");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop85;
                }
            } while (true);

            otherlv_12=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_12, grammarAccess.getRadioGroupAccess().getRightCurlyBracketKeyword_8());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRadioGroup"


    // $ANTLR start "entryRuleRadioButton"
    // InternalMobile.g:6024:1: entryRuleRadioButton returns [EObject current=null] : iv_ruleRadioButton= ruleRadioButton EOF ;
    public final EObject entryRuleRadioButton() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRadioButton = null;


        try {
            // InternalMobile.g:6024:52: (iv_ruleRadioButton= ruleRadioButton EOF )
            // InternalMobile.g:6025:2: iv_ruleRadioButton= ruleRadioButton EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getRadioButtonRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleRadioButton=ruleRadioButton();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleRadioButton; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRadioButton"


    // $ANTLR start "ruleRadioButton"
    // InternalMobile.g:6031:1: ruleRadioButton returns [EObject current=null] : (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) (otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) ) )? ) ;
    public final EObject ruleRadioButton() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_label_1_0=null;
        Token otherlv_2=null;
        AntlrDatatypeRuleToken lv_checked_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6037:2: ( (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) (otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) ) )? ) )
            // InternalMobile.g:6038:2: (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) (otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) ) )? )
            {
            // InternalMobile.g:6038:2: (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) (otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) ) )? )
            // InternalMobile.g:6039:3: otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) (otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) ) )?
            {
            otherlv_0=(Token)match(input,123,FOLLOW_71); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getRadioButtonAccess().getItemKeyword_0());
              		
            }
            // InternalMobile.g:6043:3: ( (lv_label_1_0= RULE_STRING ) )
            // InternalMobile.g:6044:4: (lv_label_1_0= RULE_STRING )
            {
            // InternalMobile.g:6044:4: (lv_label_1_0= RULE_STRING )
            // InternalMobile.g:6045:5: lv_label_1_0= RULE_STRING
            {
            lv_label_1_0=(Token)match(input,RULE_STRING,FOLLOW_80); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_label_1_0, grammarAccess.getRadioButtonAccess().getLabelSTRINGTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getRadioButtonRule());
              					}
              					setWithLastConsumed(
              						current,
              						"label",
              						lv_label_1_0,
              						"org.eclipse.xtext.common.Terminals.STRING");
              				
            }

            }


            }

            // InternalMobile.g:6061:3: (otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) ) )?
            int alt86=2;
            int LA86_0 = input.LA(1);

            if ( (LA86_0==129) ) {
                alt86=1;
            }
            switch (alt86) {
                case 1 :
                    // InternalMobile.g:6062:4: otherlv_2= 'check' ( (lv_checked_3_0= ruleBoolean ) )
                    {
                    otherlv_2=(Token)match(input,129,FOLLOW_81); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getRadioButtonAccess().getCheckKeyword_2_0());
                      			
                    }
                    // InternalMobile.g:6066:4: ( (lv_checked_3_0= ruleBoolean ) )
                    // InternalMobile.g:6067:5: (lv_checked_3_0= ruleBoolean )
                    {
                    // InternalMobile.g:6067:5: (lv_checked_3_0= ruleBoolean )
                    // InternalMobile.g:6068:6: lv_checked_3_0= ruleBoolean
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getRadioButtonAccess().getCheckedBooleanParserRuleCall_2_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_checked_3_0=ruleBoolean();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getRadioButtonRule());
                      						}
                      						set(
                      							current,
                      							"checked",
                      							lv_checked_3_0,
                      							"org.xtext.example.Mobile.Boolean");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRadioButton"


    // $ANTLR start "entryRuleBoolean"
    // InternalMobile.g:6090:1: entryRuleBoolean returns [String current=null] : iv_ruleBoolean= ruleBoolean EOF ;
    public final String entryRuleBoolean() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBoolean = null;


        try {
            // InternalMobile.g:6090:47: (iv_ruleBoolean= ruleBoolean EOF )
            // InternalMobile.g:6091:2: iv_ruleBoolean= ruleBoolean EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBooleanRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBoolean=ruleBoolean();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBoolean.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBoolean"


    // $ANTLR start "ruleBoolean"
    // InternalMobile.g:6097:1: ruleBoolean returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'false' | kw= 'true' ) ;
    public final AntlrDatatypeRuleToken ruleBoolean() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalMobile.g:6103:2: ( (kw= 'false' | kw= 'true' ) )
            // InternalMobile.g:6104:2: (kw= 'false' | kw= 'true' )
            {
            // InternalMobile.g:6104:2: (kw= 'false' | kw= 'true' )
            int alt87=2;
            int LA87_0 = input.LA(1);

            if ( (LA87_0==108) ) {
                alt87=1;
            }
            else if ( (LA87_0==107) ) {
                alt87=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 87, 0, input);

                throw nvae;
            }
            switch (alt87) {
                case 1 :
                    // InternalMobile.g:6105:3: kw= 'false'
                    {
                    kw=(Token)match(input,108,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBooleanAccess().getFalseKeyword_0());
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:6111:3: kw= 'true'
                    {
                    kw=(Token)match(input,107,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBooleanAccess().getTrueKeyword_1());
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBoolean"


    // $ANTLR start "entryRuleSpinner"
    // InternalMobile.g:6120:1: entryRuleSpinner returns [EObject current=null] : iv_ruleSpinner= ruleSpinner EOF ;
    public final EObject entryRuleSpinner() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSpinner = null;


        try {
            // InternalMobile.g:6120:48: (iv_ruleSpinner= ruleSpinner EOF )
            // InternalMobile.g:6121:2: iv_ruleSpinner= ruleSpinner EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getSpinnerRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleSpinner=ruleSpinner();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleSpinner; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSpinner"


    // $ANTLR start "ruleSpinner"
    // InternalMobile.g:6127:1: ruleSpinner returns [EObject current=null] : (otherlv_0= 'spinner' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? ( (lv_items_9_0= ruleSpinnerItem ) )* otherlv_10= '}' ) ;
    public final EObject ruleSpinner() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token lv_label_6_0=null;
        Token otherlv_7=null;
        Token otherlv_10=null;
        EObject lv_style_8_0 = null;

        EObject lv_items_9_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6133:2: ( (otherlv_0= 'spinner' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? ( (lv_items_9_0= ruleSpinnerItem ) )* otherlv_10= '}' ) )
            // InternalMobile.g:6134:2: (otherlv_0= 'spinner' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? ( (lv_items_9_0= ruleSpinnerItem ) )* otherlv_10= '}' )
            {
            // InternalMobile.g:6134:2: (otherlv_0= 'spinner' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? ( (lv_items_9_0= ruleSpinnerItem ) )* otherlv_10= '}' )
            // InternalMobile.g:6135:3: otherlv_0= 'spinner' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? ( (lv_items_9_0= ruleSpinnerItem ) )* otherlv_10= '}'
            {
            otherlv_0=(Token)match(input,130,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getSpinnerAccess().getSpinnerKeyword_0());
              		
            }
            // InternalMobile.g:6139:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6140:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6140:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6141:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getSpinnerAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getSpinnerRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_82); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getSpinnerAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:6161:3: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
            int alt88=2;
            int LA88_0 = input.LA(1);

            if ( (LA88_0==125) ) {
                alt88=1;
            }
            switch (alt88) {
                case 1 :
                    // InternalMobile.g:6162:4: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getSpinnerAccess().getHintKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:6166:4: ( (lv_hint_4_0= RULE_STRING ) )
                    // InternalMobile.g:6167:5: (lv_hint_4_0= RULE_STRING )
                    {
                    // InternalMobile.g:6167:5: (lv_hint_4_0= RULE_STRING )
                    // InternalMobile.g:6168:6: lv_hint_4_0= RULE_STRING
                    {
                    lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_77); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_hint_4_0, grammarAccess.getSpinnerAccess().getHintSTRINGTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSpinnerRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"hint",
                      							lv_hint_4_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6185:3: (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )?
            int alt89=2;
            int LA89_0 = input.LA(1);

            if ( (LA89_0==127) ) {
                alt89=1;
            }
            switch (alt89) {
                case 1 :
                    // InternalMobile.g:6186:4: otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getSpinnerAccess().getLabelKeyword_4_0());
                      			
                    }
                    // InternalMobile.g:6190:4: ( (lv_label_6_0= RULE_STRING ) )
                    // InternalMobile.g:6191:5: (lv_label_6_0= RULE_STRING )
                    {
                    // InternalMobile.g:6191:5: (lv_label_6_0= RULE_STRING )
                    // InternalMobile.g:6192:6: lv_label_6_0= RULE_STRING
                    {
                    lv_label_6_0=(Token)match(input,RULE_STRING,FOLLOW_78); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_label_6_0, grammarAccess.getSpinnerAccess().getLabelSTRINGTerminalRuleCall_4_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSpinnerRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"label",
                      							lv_label_6_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6209:3: (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )?
            int alt90=2;
            int LA90_0 = input.LA(1);

            if ( (LA90_0==128) ) {
                alt90=1;
            }
            switch (alt90) {
                case 1 :
                    // InternalMobile.g:6210:4: otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) )
                    {
                    otherlv_7=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getSpinnerAccess().getStyleKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:6214:4: ( (lv_style_8_0= ruleStyleAssignment ) )
                    // InternalMobile.g:6215:5: (lv_style_8_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:6215:5: (lv_style_8_0= ruleStyleAssignment )
                    // InternalMobile.g:6216:6: lv_style_8_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getSpinnerAccess().getStyleStyleAssignmentParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_70);
                    lv_style_8_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getSpinnerRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_8_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6234:3: ( (lv_items_9_0= ruleSpinnerItem ) )*
            loop91:
            do {
                int alt91=2;
                int LA91_0 = input.LA(1);

                if ( (LA91_0==123) ) {
                    alt91=1;
                }


                switch (alt91) {
            	case 1 :
            	    // InternalMobile.g:6235:4: (lv_items_9_0= ruleSpinnerItem )
            	    {
            	    // InternalMobile.g:6235:4: (lv_items_9_0= ruleSpinnerItem )
            	    // InternalMobile.g:6236:5: lv_items_9_0= ruleSpinnerItem
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getSpinnerAccess().getItemsSpinnerItemParserRuleCall_6_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_70);
            	    lv_items_9_0=ruleSpinnerItem();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getSpinnerRule());
            	      					}
            	      					add(
            	      						current,
            	      						"items",
            	      						lv_items_9_0,
            	      						"org.xtext.example.Mobile.SpinnerItem");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop91;
                }
            } while (true);

            otherlv_10=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_10, grammarAccess.getSpinnerAccess().getRightCurlyBracketKeyword_7());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSpinner"


    // $ANTLR start "entryRuleSpinnerItem"
    // InternalMobile.g:6261:1: entryRuleSpinnerItem returns [EObject current=null] : iv_ruleSpinnerItem= ruleSpinnerItem EOF ;
    public final EObject entryRuleSpinnerItem() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSpinnerItem = null;


        try {
            // InternalMobile.g:6261:52: (iv_ruleSpinnerItem= ruleSpinnerItem EOF )
            // InternalMobile.g:6262:2: iv_ruleSpinnerItem= ruleSpinnerItem EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getSpinnerItemRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleSpinnerItem=ruleSpinnerItem();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleSpinnerItem; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSpinnerItem"


    // $ANTLR start "ruleSpinnerItem"
    // InternalMobile.g:6268:1: ruleSpinnerItem returns [EObject current=null] : (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) otherlv_2= ';' ) ;
    public final EObject ruleSpinnerItem() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_label_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalMobile.g:6274:2: ( (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) otherlv_2= ';' ) )
            // InternalMobile.g:6275:2: (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) otherlv_2= ';' )
            {
            // InternalMobile.g:6275:2: (otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) otherlv_2= ';' )
            // InternalMobile.g:6276:3: otherlv_0= 'item' ( (lv_label_1_0= RULE_STRING ) ) otherlv_2= ';'
            {
            otherlv_0=(Token)match(input,123,FOLLOW_71); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getSpinnerItemAccess().getItemKeyword_0());
              		
            }
            // InternalMobile.g:6280:3: ( (lv_label_1_0= RULE_STRING ) )
            // InternalMobile.g:6281:4: (lv_label_1_0= RULE_STRING )
            {
            // InternalMobile.g:6281:4: (lv_label_1_0= RULE_STRING )
            // InternalMobile.g:6282:5: lv_label_1_0= RULE_STRING
            {
            lv_label_1_0=(Token)match(input,RULE_STRING,FOLLOW_7); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_label_1_0, grammarAccess.getSpinnerItemAccess().getLabelSTRINGTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getSpinnerItemRule());
              					}
              					setWithLastConsumed(
              						current,
              						"label",
              						lv_label_1_0,
              						"org.eclipse.xtext.common.Terminals.STRING");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,15,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getSpinnerItemAccess().getSemicolonKeyword_2());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSpinnerItem"


    // $ANTLR start "entryRuleTextInput"
    // InternalMobile.g:6306:1: entryRuleTextInput returns [EObject current=null] : iv_ruleTextInput= ruleTextInput EOF ;
    public final EObject entryRuleTextInput() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTextInput = null;


        try {
            // InternalMobile.g:6306:50: (iv_ruleTextInput= ruleTextInput EOF )
            // InternalMobile.g:6307:2: iv_ruleTextInput= ruleTextInput EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getTextInputRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleTextInput=ruleTextInput();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleTextInput; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTextInput"


    // $ANTLR start "ruleTextInput"
    // InternalMobile.g:6313:1: ruleTextInput returns [EObject current=null] : (otherlv_0= 'textInput' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}' )? ) ;
    public final EObject ruleTextInput() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token lv_label_6_0=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        EObject lv_style_8_0 = null;

        Enumerator lv_type_10_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6319:2: ( (otherlv_0= 'textInput' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}' )? ) )
            // InternalMobile.g:6320:2: (otherlv_0= 'textInput' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}' )? )
            {
            // InternalMobile.g:6320:2: (otherlv_0= 'textInput' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}' )? )
            // InternalMobile.g:6321:3: otherlv_0= 'textInput' ( (lv_name_1_0= RULE_ID ) ) (otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}' )?
            {
            otherlv_0=(Token)match(input,131,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getTextInputAccess().getTextInputKeyword_0());
              		
            }
            // InternalMobile.g:6325:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6326:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6326:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6327:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_83); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getTextInputAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getTextInputRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            // InternalMobile.g:6343:3: (otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}' )?
            int alt96=2;
            int LA96_0 = input.LA(1);

            if ( (LA96_0==17) ) {
                alt96=1;
            }
            switch (alt96) {
                case 1 :
                    // InternalMobile.g:6344:4: otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )? otherlv_11= '}'
                    {
                    otherlv_2=(Token)match(input,17,FOLLOW_84); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_2, grammarAccess.getTextInputAccess().getLeftCurlyBracketKeyword_2_0());
                      			
                    }
                    // InternalMobile.g:6348:4: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
                    int alt92=2;
                    int LA92_0 = input.LA(1);

                    if ( (LA92_0==125) ) {
                        alt92=1;
                    }
                    switch (alt92) {
                        case 1 :
                            // InternalMobile.g:6349:5: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                            {
                            otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_3, grammarAccess.getTextInputAccess().getHintKeyword_2_1_0());
                              				
                            }
                            // InternalMobile.g:6353:5: ( (lv_hint_4_0= RULE_STRING ) )
                            // InternalMobile.g:6354:6: (lv_hint_4_0= RULE_STRING )
                            {
                            // InternalMobile.g:6354:6: (lv_hint_4_0= RULE_STRING )
                            // InternalMobile.g:6355:7: lv_hint_4_0= RULE_STRING
                            {
                            lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_85); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_hint_4_0, grammarAccess.getTextInputAccess().getHintSTRINGTerminalRuleCall_2_1_1_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getTextInputRule());
                              							}
                              							setWithLastConsumed(
                              								current,
                              								"hint",
                              								lv_hint_4_0,
                              								"org.eclipse.xtext.common.Terminals.STRING");
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    // InternalMobile.g:6372:4: (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )?
                    int alt93=2;
                    int LA93_0 = input.LA(1);

                    if ( (LA93_0==127) ) {
                        alt93=1;
                    }
                    switch (alt93) {
                        case 1 :
                            // InternalMobile.g:6373:5: otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) )
                            {
                            otherlv_5=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_5, grammarAccess.getTextInputAccess().getLabelKeyword_2_2_0());
                              				
                            }
                            // InternalMobile.g:6377:5: ( (lv_label_6_0= RULE_STRING ) )
                            // InternalMobile.g:6378:6: (lv_label_6_0= RULE_STRING )
                            {
                            // InternalMobile.g:6378:6: (lv_label_6_0= RULE_STRING )
                            // InternalMobile.g:6379:7: lv_label_6_0= RULE_STRING
                            {
                            lv_label_6_0=(Token)match(input,RULE_STRING,FOLLOW_86); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_label_6_0, grammarAccess.getTextInputAccess().getLabelSTRINGTerminalRuleCall_2_2_1_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getTextInputRule());
                              							}
                              							setWithLastConsumed(
                              								current,
                              								"label",
                              								lv_label_6_0,
                              								"org.eclipse.xtext.common.Terminals.STRING");
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    // InternalMobile.g:6396:4: (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )?
                    int alt94=2;
                    int LA94_0 = input.LA(1);

                    if ( (LA94_0==128) ) {
                        alt94=1;
                    }
                    switch (alt94) {
                        case 1 :
                            // InternalMobile.g:6397:5: otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) )
                            {
                            otherlv_7=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_7, grammarAccess.getTextInputAccess().getStyleKeyword_2_3_0());
                              				
                            }
                            // InternalMobile.g:6401:5: ( (lv_style_8_0= ruleStyleAssignment ) )
                            // InternalMobile.g:6402:6: (lv_style_8_0= ruleStyleAssignment )
                            {
                            // InternalMobile.g:6402:6: (lv_style_8_0= ruleStyleAssignment )
                            // InternalMobile.g:6403:7: lv_style_8_0= ruleStyleAssignment
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getTextInputAccess().getStyleStyleAssignmentParserRuleCall_2_3_1_0());
                              						
                            }
                            pushFollow(FOLLOW_87);
                            lv_style_8_0=ruleStyleAssignment();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getTextInputRule());
                              							}
                              							set(
                              								current,
                              								"style",
                              								lv_style_8_0,
                              								"org.xtext.example.Mobile.StyleAssignment");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    // InternalMobile.g:6421:4: (otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) ) )?
                    int alt95=2;
                    int LA95_0 = input.LA(1);

                    if ( (LA95_0==132) ) {
                        alt95=1;
                    }
                    switch (alt95) {
                        case 1 :
                            // InternalMobile.g:6422:5: otherlv_9= 'type' ( (lv_type_10_0= ruleTextInputType ) )
                            {
                            otherlv_9=(Token)match(input,132,FOLLOW_88); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_9, grammarAccess.getTextInputAccess().getTypeKeyword_2_4_0());
                              				
                            }
                            // InternalMobile.g:6426:5: ( (lv_type_10_0= ruleTextInputType ) )
                            // InternalMobile.g:6427:6: (lv_type_10_0= ruleTextInputType )
                            {
                            // InternalMobile.g:6427:6: (lv_type_10_0= ruleTextInputType )
                            // InternalMobile.g:6428:7: lv_type_10_0= ruleTextInputType
                            {
                            if ( state.backtracking==0 ) {

                              							newCompositeNode(grammarAccess.getTextInputAccess().getTypeTextInputTypeEnumRuleCall_2_4_1_0());
                              						
                            }
                            pushFollow(FOLLOW_89);
                            lv_type_10_0=ruleTextInputType();

                            state._fsp--;
                            if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElementForParent(grammarAccess.getTextInputRule());
                              							}
                              							set(
                              								current,
                              								"type",
                              								lv_type_10_0,
                              								"org.xtext.example.Mobile.TextInputType");
                              							afterParserOrEnumRuleCall();
                              						
                            }

                            }


                            }


                            }
                            break;

                    }

                    otherlv_11=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_11, grammarAccess.getTextInputAccess().getRightCurlyBracketKeyword_2_5());
                      			
                    }

                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTextInput"


    // $ANTLR start "entryRuleTextView"
    // InternalMobile.g:6455:1: entryRuleTextView returns [EObject current=null] : iv_ruleTextView= ruleTextView EOF ;
    public final EObject entryRuleTextView() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTextView = null;


        try {
            // InternalMobile.g:6455:49: (iv_ruleTextView= ruleTextView EOF )
            // InternalMobile.g:6456:2: iv_ruleTextView= ruleTextView EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getTextViewRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleTextView=ruleTextView();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleTextView; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleTextView"


    // $ANTLR start "ruleTextView"
    // InternalMobile.g:6462:1: ruleTextView returns [EObject current=null] : (otherlv_0= 'textView' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? otherlv_9= '}' ) ;
    public final EObject ruleTextView() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token lv_label_6_0=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        EObject lv_style_8_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6468:2: ( (otherlv_0= 'textView' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? otherlv_9= '}' ) )
            // InternalMobile.g:6469:2: (otherlv_0= 'textView' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? otherlv_9= '}' )
            {
            // InternalMobile.g:6469:2: (otherlv_0= 'textView' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? otherlv_9= '}' )
            // InternalMobile.g:6470:3: otherlv_0= 'textView' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,133,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getTextViewAccess().getTextViewKeyword_0());
              		
            }
            // InternalMobile.g:6474:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6475:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6475:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6476:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getTextViewAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getTextViewRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_90); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getTextViewAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:6496:3: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
            int alt97=2;
            int LA97_0 = input.LA(1);

            if ( (LA97_0==125) ) {
                alt97=1;
            }
            switch (alt97) {
                case 1 :
                    // InternalMobile.g:6497:4: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getTextViewAccess().getHintKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:6501:4: ( (lv_hint_4_0= RULE_STRING ) )
                    // InternalMobile.g:6502:5: (lv_hint_4_0= RULE_STRING )
                    {
                    // InternalMobile.g:6502:5: (lv_hint_4_0= RULE_STRING )
                    // InternalMobile.g:6503:6: lv_hint_4_0= RULE_STRING
                    {
                    lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_91); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_hint_4_0, grammarAccess.getTextViewAccess().getHintSTRINGTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getTextViewRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"hint",
                      							lv_hint_4_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6520:3: (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )?
            int alt98=2;
            int LA98_0 = input.LA(1);

            if ( (LA98_0==127) ) {
                alt98=1;
            }
            switch (alt98) {
                case 1 :
                    // InternalMobile.g:6521:4: otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getTextViewAccess().getLabelKeyword_4_0());
                      			
                    }
                    // InternalMobile.g:6525:4: ( (lv_label_6_0= RULE_STRING ) )
                    // InternalMobile.g:6526:5: (lv_label_6_0= RULE_STRING )
                    {
                    // InternalMobile.g:6526:5: (lv_label_6_0= RULE_STRING )
                    // InternalMobile.g:6527:6: lv_label_6_0= RULE_STRING
                    {
                    lv_label_6_0=(Token)match(input,RULE_STRING,FOLLOW_69); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_label_6_0, grammarAccess.getTextViewAccess().getLabelSTRINGTerminalRuleCall_4_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getTextViewRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"label",
                      							lv_label_6_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6544:3: (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )?
            int alt99=2;
            int LA99_0 = input.LA(1);

            if ( (LA99_0==128) ) {
                alt99=1;
            }
            switch (alt99) {
                case 1 :
                    // InternalMobile.g:6545:4: otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) )
                    {
                    otherlv_7=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getTextViewAccess().getStyleKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:6549:4: ( (lv_style_8_0= ruleStyleAssignment ) )
                    // InternalMobile.g:6550:5: (lv_style_8_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:6550:5: (lv_style_8_0= ruleStyleAssignment )
                    // InternalMobile.g:6551:6: lv_style_8_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getTextViewAccess().getStyleStyleAssignmentParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_89);
                    lv_style_8_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getTextViewRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_8_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_9=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_9, grammarAccess.getTextViewAccess().getRightCurlyBracketKeyword_6());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTextView"


    // $ANTLR start "entryRuleImage"
    // InternalMobile.g:6577:1: entryRuleImage returns [EObject current=null] : iv_ruleImage= ruleImage EOF ;
    public final EObject entryRuleImage() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleImage = null;


        try {
            // InternalMobile.g:6577:46: (iv_ruleImage= ruleImage EOF )
            // InternalMobile.g:6578:2: iv_ruleImage= ruleImage EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getImageRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleImage=ruleImage();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleImage; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleImage"


    // $ANTLR start "ruleImage"
    // InternalMobile.g:6584:1: ruleImage returns [EObject current=null] : (otherlv_0= 'image' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'src' ( (lv_src_4_0= RULE_STRING ) ) (otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) ) )? (otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) ) )? otherlv_9= '}' ) ;
    public final EObject ruleImage() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_src_4_0=null;
        Token otherlv_5=null;
        Token lv_height_6_0=null;
        Token otherlv_7=null;
        Token lv_width_8_0=null;
        Token otherlv_9=null;


        	enterRule();

        try {
            // InternalMobile.g:6590:2: ( (otherlv_0= 'image' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'src' ( (lv_src_4_0= RULE_STRING ) ) (otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) ) )? (otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) ) )? otherlv_9= '}' ) )
            // InternalMobile.g:6591:2: (otherlv_0= 'image' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'src' ( (lv_src_4_0= RULE_STRING ) ) (otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) ) )? (otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) ) )? otherlv_9= '}' )
            {
            // InternalMobile.g:6591:2: (otherlv_0= 'image' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'src' ( (lv_src_4_0= RULE_STRING ) ) (otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) ) )? (otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) ) )? otherlv_9= '}' )
            // InternalMobile.g:6592:3: otherlv_0= 'image' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'src' ( (lv_src_4_0= RULE_STRING ) ) (otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) ) )? (otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) ) )? otherlv_9= '}'
            {
            otherlv_0=(Token)match(input,69,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getImageAccess().getImageKeyword_0());
              		
            }
            // InternalMobile.g:6596:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6597:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6597:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6598:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getImageAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getImageRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_92); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getImageAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            otherlv_3=(Token)match(input,134,FOLLOW_71); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getImageAccess().getSrcKeyword_3());
              		
            }
            // InternalMobile.g:6622:3: ( (lv_src_4_0= RULE_STRING ) )
            // InternalMobile.g:6623:4: (lv_src_4_0= RULE_STRING )
            {
            // InternalMobile.g:6623:4: (lv_src_4_0= RULE_STRING )
            // InternalMobile.g:6624:5: lv_src_4_0= RULE_STRING
            {
            lv_src_4_0=(Token)match(input,RULE_STRING,FOLLOW_93); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_src_4_0, grammarAccess.getImageAccess().getSrcSTRINGTerminalRuleCall_4_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getImageRule());
              					}
              					setWithLastConsumed(
              						current,
              						"src",
              						lv_src_4_0,
              						"org.eclipse.xtext.common.Terminals.STRING");
              				
            }

            }


            }

            // InternalMobile.g:6640:3: (otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) ) )?
            int alt100=2;
            int LA100_0 = input.LA(1);

            if ( (LA100_0==135) ) {
                alt100=1;
            }
            switch (alt100) {
                case 1 :
                    // InternalMobile.g:6641:4: otherlv_5= 'height' ( (lv_height_6_0= RULE_INT ) )
                    {
                    otherlv_5=(Token)match(input,135,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getImageAccess().getHeightKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:6645:4: ( (lv_height_6_0= RULE_INT ) )
                    // InternalMobile.g:6646:5: (lv_height_6_0= RULE_INT )
                    {
                    // InternalMobile.g:6646:5: (lv_height_6_0= RULE_INT )
                    // InternalMobile.g:6647:6: lv_height_6_0= RULE_INT
                    {
                    lv_height_6_0=(Token)match(input,RULE_INT,FOLLOW_94); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_height_6_0, grammarAccess.getImageAccess().getHeightINTTerminalRuleCall_5_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getImageRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"height",
                      							lv_height_6_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6664:3: (otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) ) )?
            int alt101=2;
            int LA101_0 = input.LA(1);

            if ( (LA101_0==136) ) {
                alt101=1;
            }
            switch (alt101) {
                case 1 :
                    // InternalMobile.g:6665:4: otherlv_7= 'width' ( (lv_width_8_0= RULE_INT ) )
                    {
                    otherlv_7=(Token)match(input,136,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getImageAccess().getWidthKeyword_6_0());
                      			
                    }
                    // InternalMobile.g:6669:4: ( (lv_width_8_0= RULE_INT ) )
                    // InternalMobile.g:6670:5: (lv_width_8_0= RULE_INT )
                    {
                    // InternalMobile.g:6670:5: (lv_width_8_0= RULE_INT )
                    // InternalMobile.g:6671:6: lv_width_8_0= RULE_INT
                    {
                    lv_width_8_0=(Token)match(input,RULE_INT,FOLLOW_89); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_width_8_0, grammarAccess.getImageAccess().getWidthINTTerminalRuleCall_6_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getImageRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"width",
                      							lv_width_8_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_9=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_9, grammarAccess.getImageAccess().getRightCurlyBracketKeyword_7());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleImage"


    // $ANTLR start "entryRuleSwitch"
    // InternalMobile.g:6696:1: entryRuleSwitch returns [EObject current=null] : iv_ruleSwitch= ruleSwitch EOF ;
    public final EObject entryRuleSwitch() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSwitch = null;


        try {
            // InternalMobile.g:6696:47: (iv_ruleSwitch= ruleSwitch EOF )
            // InternalMobile.g:6697:2: iv_ruleSwitch= ruleSwitch EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getSwitchRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleSwitch=ruleSwitch();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleSwitch; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSwitch"


    // $ANTLR start "ruleSwitch"
    // InternalMobile.g:6703:1: ruleSwitch returns [EObject current=null] : (otherlv_0= 'switch' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' ) ;
    public final EObject ruleSwitch() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token lv_label_6_0=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token lv_checked_10_0=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        EObject lv_style_8_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6709:2: ( (otherlv_0= 'switch' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' ) )
            // InternalMobile.g:6710:2: (otherlv_0= 'switch' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' )
            {
            // InternalMobile.g:6710:2: (otherlv_0= 'switch' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' )
            // InternalMobile.g:6711:3: otherlv_0= 'switch' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}'
            {
            otherlv_0=(Token)match(input,137,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getSwitchAccess().getSwitchKeyword_0());
              		
            }
            // InternalMobile.g:6715:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6716:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6716:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6717:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getSwitchAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getSwitchRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_95); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getSwitchAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:6737:3: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
            int alt102=2;
            int LA102_0 = input.LA(1);

            if ( (LA102_0==125) ) {
                alt102=1;
            }
            switch (alt102) {
                case 1 :
                    // InternalMobile.g:6738:4: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getSwitchAccess().getHintKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:6742:4: ( (lv_hint_4_0= RULE_STRING ) )
                    // InternalMobile.g:6743:5: (lv_hint_4_0= RULE_STRING )
                    {
                    // InternalMobile.g:6743:5: (lv_hint_4_0= RULE_STRING )
                    // InternalMobile.g:6744:6: lv_hint_4_0= RULE_STRING
                    {
                    lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_96); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_hint_4_0, grammarAccess.getSwitchAccess().getHintSTRINGTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSwitchRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"hint",
                      							lv_hint_4_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6761:3: (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )?
            int alt103=2;
            int LA103_0 = input.LA(1);

            if ( (LA103_0==127) ) {
                alt103=1;
            }
            switch (alt103) {
                case 1 :
                    // InternalMobile.g:6762:4: otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getSwitchAccess().getLabelKeyword_4_0());
                      			
                    }
                    // InternalMobile.g:6766:4: ( (lv_label_6_0= RULE_STRING ) )
                    // InternalMobile.g:6767:5: (lv_label_6_0= RULE_STRING )
                    {
                    // InternalMobile.g:6767:5: (lv_label_6_0= RULE_STRING )
                    // InternalMobile.g:6768:6: lv_label_6_0= RULE_STRING
                    {
                    lv_label_6_0=(Token)match(input,RULE_STRING,FOLLOW_97); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_label_6_0, grammarAccess.getSwitchAccess().getLabelSTRINGTerminalRuleCall_4_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getSwitchRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"label",
                      							lv_label_6_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6785:3: (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )?
            int alt104=2;
            int LA104_0 = input.LA(1);

            if ( (LA104_0==128) ) {
                alt104=1;
            }
            switch (alt104) {
                case 1 :
                    // InternalMobile.g:6786:4: otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) )
                    {
                    otherlv_7=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getSwitchAccess().getStyleKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:6790:4: ( (lv_style_8_0= ruleStyleAssignment ) )
                    // InternalMobile.g:6791:5: (lv_style_8_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:6791:5: (lv_style_8_0= ruleStyleAssignment )
                    // InternalMobile.g:6792:6: lv_style_8_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getSwitchAccess().getStyleStyleAssignmentParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_98);
                    lv_style_8_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getSwitchRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_8_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:6810:3: (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )?
            int alt106=2;
            int LA106_0 = input.LA(1);

            if ( (LA106_0==129) ) {
                alt106=1;
            }
            switch (alt106) {
                case 1 :
                    // InternalMobile.g:6811:4: otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' )
                    {
                    otherlv_9=(Token)match(input,129,FOLLOW_81); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getSwitchAccess().getCheckKeyword_6_0());
                      			
                    }
                    // InternalMobile.g:6815:4: ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' )
                    int alt105=2;
                    int LA105_0 = input.LA(1);

                    if ( (LA105_0==107) ) {
                        alt105=1;
                    }
                    else if ( (LA105_0==108) ) {
                        alt105=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 105, 0, input);

                        throw nvae;
                    }
                    switch (alt105) {
                        case 1 :
                            // InternalMobile.g:6816:5: ( (lv_checked_10_0= 'true' ) )
                            {
                            // InternalMobile.g:6816:5: ( (lv_checked_10_0= 'true' ) )
                            // InternalMobile.g:6817:6: (lv_checked_10_0= 'true' )
                            {
                            // InternalMobile.g:6817:6: (lv_checked_10_0= 'true' )
                            // InternalMobile.g:6818:7: lv_checked_10_0= 'true'
                            {
                            lv_checked_10_0=(Token)match(input,107,FOLLOW_89); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_checked_10_0, grammarAccess.getSwitchAccess().getCheckedTrueKeyword_6_1_0_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getSwitchRule());
                              							}
                              							setWithLastConsumed(current, "checked", lv_checked_10_0, "true");
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:6831:5: otherlv_11= 'false'
                            {
                            otherlv_11=(Token)match(input,108,FOLLOW_89); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_11, grammarAccess.getSwitchAccess().getFalseKeyword_6_1_1());
                              				
                            }

                            }
                            break;

                    }


                    }
                    break;

            }

            otherlv_12=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_12, grammarAccess.getSwitchAccess().getRightCurlyBracketKeyword_7());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSwitch"


    // $ANTLR start "entryRuleButton"
    // InternalMobile.g:6845:1: entryRuleButton returns [EObject current=null] : iv_ruleButton= ruleButton EOF ;
    public final EObject entryRuleButton() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleButton = null;


        try {
            // InternalMobile.g:6845:47: (iv_ruleButton= ruleButton EOF )
            // InternalMobile.g:6846:2: iv_ruleButton= ruleButton EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getButtonRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleButton=ruleButton();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleButton; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleButton"


    // $ANTLR start "ruleButton"
    // InternalMobile.g:6852:1: ruleButton returns [EObject current=null] : (otherlv_0= 'button' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'label' ( (lv_label_4_0= RULE_STRING ) ) (otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) ) )? otherlv_7= '}' ) ;
    public final EObject ruleButton() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_label_4_0=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        EObject lv_style_6_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6858:2: ( (otherlv_0= 'button' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'label' ( (lv_label_4_0= RULE_STRING ) ) (otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) ) )? otherlv_7= '}' ) )
            // InternalMobile.g:6859:2: (otherlv_0= 'button' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'label' ( (lv_label_4_0= RULE_STRING ) ) (otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) ) )? otherlv_7= '}' )
            {
            // InternalMobile.g:6859:2: (otherlv_0= 'button' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'label' ( (lv_label_4_0= RULE_STRING ) ) (otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) ) )? otherlv_7= '}' )
            // InternalMobile.g:6860:3: otherlv_0= 'button' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'label' ( (lv_label_4_0= RULE_STRING ) ) (otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) ) )? otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,138,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getButtonAccess().getButtonKeyword_0());
              		
            }
            // InternalMobile.g:6864:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6865:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6865:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6866:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getButtonAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getButtonRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_99); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getButtonAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            otherlv_3=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_3, grammarAccess.getButtonAccess().getLabelKeyword_3());
              		
            }
            // InternalMobile.g:6890:3: ( (lv_label_4_0= RULE_STRING ) )
            // InternalMobile.g:6891:4: (lv_label_4_0= RULE_STRING )
            {
            // InternalMobile.g:6891:4: (lv_label_4_0= RULE_STRING )
            // InternalMobile.g:6892:5: lv_label_4_0= RULE_STRING
            {
            lv_label_4_0=(Token)match(input,RULE_STRING,FOLLOW_69); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_label_4_0, grammarAccess.getButtonAccess().getLabelSTRINGTerminalRuleCall_4_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getButtonRule());
              					}
              					setWithLastConsumed(
              						current,
              						"label",
              						lv_label_4_0,
              						"org.eclipse.xtext.common.Terminals.STRING");
              				
            }

            }


            }

            // InternalMobile.g:6908:3: (otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) ) )?
            int alt107=2;
            int LA107_0 = input.LA(1);

            if ( (LA107_0==128) ) {
                alt107=1;
            }
            switch (alt107) {
                case 1 :
                    // InternalMobile.g:6909:4: otherlv_5= 'style' ( (lv_style_6_0= ruleStyleAssignment ) )
                    {
                    otherlv_5=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getButtonAccess().getStyleKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:6913:4: ( (lv_style_6_0= ruleStyleAssignment ) )
                    // InternalMobile.g:6914:5: (lv_style_6_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:6914:5: (lv_style_6_0= ruleStyleAssignment )
                    // InternalMobile.g:6915:6: lv_style_6_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getButtonAccess().getStyleStyleAssignmentParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_89);
                    lv_style_6_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getButtonRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_6_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_7=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_7, grammarAccess.getButtonAccess().getRightCurlyBracketKeyword_6());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleButton"


    // $ANTLR start "entryRuleScroll"
    // InternalMobile.g:6941:1: entryRuleScroll returns [EObject current=null] : iv_ruleScroll= ruleScroll EOF ;
    public final EObject entryRuleScroll() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleScroll = null;


        try {
            // InternalMobile.g:6941:47: (iv_ruleScroll= ruleScroll EOF )
            // InternalMobile.g:6942:2: iv_ruleScroll= ruleScroll EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getScrollRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleScroll=ruleScroll();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleScroll; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleScroll"


    // $ANTLR start "ruleScroll"
    // InternalMobile.g:6948:1: ruleScroll returns [EObject current=null] : (otherlv_0= 'scroll' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_views_3_0= ruleViewGUIElement ) )* otherlv_4= '}' ) ;
    public final EObject ruleScroll() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_views_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:6954:2: ( (otherlv_0= 'scroll' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_views_3_0= ruleViewGUIElement ) )* otherlv_4= '}' ) )
            // InternalMobile.g:6955:2: (otherlv_0= 'scroll' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_views_3_0= ruleViewGUIElement ) )* otherlv_4= '}' )
            {
            // InternalMobile.g:6955:2: (otherlv_0= 'scroll' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_views_3_0= ruleViewGUIElement ) )* otherlv_4= '}' )
            // InternalMobile.g:6956:3: otherlv_0= 'scroll' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_views_3_0= ruleViewGUIElement ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,139,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getScrollAccess().getScrollKeyword_0());
              		
            }
            // InternalMobile.g:6960:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:6961:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:6961:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:6962:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getScrollAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getScrollRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_100); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getScrollAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:6982:3: ( (lv_views_3_0= ruleViewGUIElement ) )*
            loop108:
            do {
                int alt108=2;
                int LA108_0 = input.LA(1);

                if ( (LA108_0==69||LA108_0==124||(LA108_0>=130 && LA108_0<=131)||LA108_0==133||(LA108_0>=137 && LA108_0<=141)) ) {
                    alt108=1;
                }


                switch (alt108) {
            	case 1 :
            	    // InternalMobile.g:6983:4: (lv_views_3_0= ruleViewGUIElement )
            	    {
            	    // InternalMobile.g:6983:4: (lv_views_3_0= ruleViewGUIElement )
            	    // InternalMobile.g:6984:5: lv_views_3_0= ruleViewGUIElement
            	    {
            	    if ( state.backtracking==0 ) {

            	      					newCompositeNode(grammarAccess.getScrollAccess().getViewsViewGUIElementParserRuleCall_3_0());
            	      				
            	    }
            	    pushFollow(FOLLOW_100);
            	    lv_views_3_0=ruleViewGUIElement();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      					if (current==null) {
            	      						current = createModelElementForParent(grammarAccess.getScrollRule());
            	      					}
            	      					add(
            	      						current,
            	      						"views",
            	      						lv_views_3_0,
            	      						"org.xtext.example.Mobile.ViewGUIElement");
            	      					afterParserOrEnumRuleCall();
            	      				
            	    }

            	    }


            	    }
            	    break;

            	default :
            	    break loop108;
                }
            } while (true);

            otherlv_4=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_4, grammarAccess.getScrollAccess().getRightCurlyBracketKeyword_4());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleScroll"


    // $ANTLR start "entryRuleCheckBox"
    // InternalMobile.g:7009:1: entryRuleCheckBox returns [EObject current=null] : iv_ruleCheckBox= ruleCheckBox EOF ;
    public final EObject entryRuleCheckBox() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCheckBox = null;


        try {
            // InternalMobile.g:7009:49: (iv_ruleCheckBox= ruleCheckBox EOF )
            // InternalMobile.g:7010:2: iv_ruleCheckBox= ruleCheckBox EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getCheckBoxRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleCheckBox=ruleCheckBox();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleCheckBox; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCheckBox"


    // $ANTLR start "ruleCheckBox"
    // InternalMobile.g:7016:1: ruleCheckBox returns [EObject current=null] : (otherlv_0= 'checkBox' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' ) ;
    public final EObject ruleCheckBox() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token lv_label_6_0=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token lv_checked_10_0=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        EObject lv_style_8_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7022:2: ( (otherlv_0= 'checkBox' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' ) )
            // InternalMobile.g:7023:2: (otherlv_0= 'checkBox' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' )
            {
            // InternalMobile.g:7023:2: (otherlv_0= 'checkBox' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}' )
            // InternalMobile.g:7024:3: otherlv_0= 'checkBox' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )? otherlv_12= '}'
            {
            otherlv_0=(Token)match(input,140,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getCheckBoxAccess().getCheckBoxKeyword_0());
              		
            }
            // InternalMobile.g:7028:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:7029:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:7029:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:7030:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getCheckBoxAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getCheckBoxRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_95); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getCheckBoxAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:7050:3: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
            int alt109=2;
            int LA109_0 = input.LA(1);

            if ( (LA109_0==125) ) {
                alt109=1;
            }
            switch (alt109) {
                case 1 :
                    // InternalMobile.g:7051:4: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getCheckBoxAccess().getHintKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:7055:4: ( (lv_hint_4_0= RULE_STRING ) )
                    // InternalMobile.g:7056:5: (lv_hint_4_0= RULE_STRING )
                    {
                    // InternalMobile.g:7056:5: (lv_hint_4_0= RULE_STRING )
                    // InternalMobile.g:7057:6: lv_hint_4_0= RULE_STRING
                    {
                    lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_96); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_hint_4_0, grammarAccess.getCheckBoxAccess().getHintSTRINGTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getCheckBoxRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"hint",
                      							lv_hint_4_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7074:3: (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )?
            int alt110=2;
            int LA110_0 = input.LA(1);

            if ( (LA110_0==127) ) {
                alt110=1;
            }
            switch (alt110) {
                case 1 :
                    // InternalMobile.g:7075:4: otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getCheckBoxAccess().getLabelKeyword_4_0());
                      			
                    }
                    // InternalMobile.g:7079:4: ( (lv_label_6_0= RULE_STRING ) )
                    // InternalMobile.g:7080:5: (lv_label_6_0= RULE_STRING )
                    {
                    // InternalMobile.g:7080:5: (lv_label_6_0= RULE_STRING )
                    // InternalMobile.g:7081:6: lv_label_6_0= RULE_STRING
                    {
                    lv_label_6_0=(Token)match(input,RULE_STRING,FOLLOW_97); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_label_6_0, grammarAccess.getCheckBoxAccess().getLabelSTRINGTerminalRuleCall_4_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getCheckBoxRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"label",
                      							lv_label_6_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7098:3: (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )?
            int alt111=2;
            int LA111_0 = input.LA(1);

            if ( (LA111_0==128) ) {
                alt111=1;
            }
            switch (alt111) {
                case 1 :
                    // InternalMobile.g:7099:4: otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) )
                    {
                    otherlv_7=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getCheckBoxAccess().getStyleKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:7103:4: ( (lv_style_8_0= ruleStyleAssignment ) )
                    // InternalMobile.g:7104:5: (lv_style_8_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:7104:5: (lv_style_8_0= ruleStyleAssignment )
                    // InternalMobile.g:7105:6: lv_style_8_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getCheckBoxAccess().getStyleStyleAssignmentParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_98);
                    lv_style_8_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getCheckBoxRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_8_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7123:3: (otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' ) )?
            int alt113=2;
            int LA113_0 = input.LA(1);

            if ( (LA113_0==129) ) {
                alt113=1;
            }
            switch (alt113) {
                case 1 :
                    // InternalMobile.g:7124:4: otherlv_9= 'check' ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' )
                    {
                    otherlv_9=(Token)match(input,129,FOLLOW_81); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getCheckBoxAccess().getCheckKeyword_6_0());
                      			
                    }
                    // InternalMobile.g:7128:4: ( ( (lv_checked_10_0= 'true' ) ) | otherlv_11= 'false' )
                    int alt112=2;
                    int LA112_0 = input.LA(1);

                    if ( (LA112_0==107) ) {
                        alt112=1;
                    }
                    else if ( (LA112_0==108) ) {
                        alt112=2;
                    }
                    else {
                        if (state.backtracking>0) {state.failed=true; return current;}
                        NoViableAltException nvae =
                            new NoViableAltException("", 112, 0, input);

                        throw nvae;
                    }
                    switch (alt112) {
                        case 1 :
                            // InternalMobile.g:7129:5: ( (lv_checked_10_0= 'true' ) )
                            {
                            // InternalMobile.g:7129:5: ( (lv_checked_10_0= 'true' ) )
                            // InternalMobile.g:7130:6: (lv_checked_10_0= 'true' )
                            {
                            // InternalMobile.g:7130:6: (lv_checked_10_0= 'true' )
                            // InternalMobile.g:7131:7: lv_checked_10_0= 'true'
                            {
                            lv_checked_10_0=(Token)match(input,107,FOLLOW_89); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_checked_10_0, grammarAccess.getCheckBoxAccess().getCheckedTrueKeyword_6_1_0_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getCheckBoxRule());
                              							}
                              							setWithLastConsumed(current, "checked", lv_checked_10_0, "true");
                              						
                            }

                            }


                            }


                            }
                            break;
                        case 2 :
                            // InternalMobile.g:7144:5: otherlv_11= 'false'
                            {
                            otherlv_11=(Token)match(input,108,FOLLOW_89); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_11, grammarAccess.getCheckBoxAccess().getFalseKeyword_6_1_1());
                              				
                            }

                            }
                            break;

                    }


                    }
                    break;

            }

            otherlv_12=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_12, grammarAccess.getCheckBoxAccess().getRightCurlyBracketKeyword_7());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCheckBox"


    // $ANTLR start "entryRuleBar"
    // InternalMobile.g:7158:1: entryRuleBar returns [EObject current=null] : iv_ruleBar= ruleBar EOF ;
    public final EObject entryRuleBar() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBar = null;


        try {
            // InternalMobile.g:7158:44: (iv_ruleBar= ruleBar EOF )
            // InternalMobile.g:7159:2: iv_ruleBar= ruleBar EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBarRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBar=ruleBar();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBar; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBar"


    // $ANTLR start "ruleBar"
    // InternalMobile.g:7165:1: ruleBar returns [EObject current=null] : (otherlv_0= 'bar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) ) )? otherlv_11= '}' (otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) ) )? (otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) ) )? ) ;
    public final EObject ruleBar() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_hint_4_0=null;
        Token otherlv_5=null;
        Token lv_label_6_0=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token lv_svalue_13_0=null;
        Token otherlv_14=null;
        Token lv_svalue2_15_0=null;
        Token otherlv_16=null;
        Token lv_evalue_17_0=null;
        Token otherlv_18=null;
        Token lv_evalue2_19_0=null;
        EObject lv_style_8_0 = null;

        AntlrDatatypeRuleToken lv_type_10_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7171:2: ( (otherlv_0= 'bar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) ) )? otherlv_11= '}' (otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) ) )? (otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) ) )? ) )
            // InternalMobile.g:7172:2: (otherlv_0= 'bar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) ) )? otherlv_11= '}' (otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) ) )? (otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) ) )? )
            {
            // InternalMobile.g:7172:2: (otherlv_0= 'bar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) ) )? otherlv_11= '}' (otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) ) )? (otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) ) )? )
            // InternalMobile.g:7173:3: otherlv_0= 'bar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )? (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )? (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )? (otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) ) )? otherlv_11= '}' (otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) ) )? (otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) ) )?
            {
            otherlv_0=(Token)match(input,141,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getBarAccess().getBarKeyword_0());
              		
            }
            // InternalMobile.g:7177:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:7178:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:7178:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:7179:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getBarAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getBarRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_2=(Token)match(input,17,FOLLOW_84); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_2, grammarAccess.getBarAccess().getLeftCurlyBracketKeyword_2());
              		
            }
            // InternalMobile.g:7199:3: (otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) ) )?
            int alt114=2;
            int LA114_0 = input.LA(1);

            if ( (LA114_0==125) ) {
                alt114=1;
            }
            switch (alt114) {
                case 1 :
                    // InternalMobile.g:7200:4: otherlv_3= 'hint' ( (lv_hint_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,125,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_3, grammarAccess.getBarAccess().getHintKeyword_3_0());
                      			
                    }
                    // InternalMobile.g:7204:4: ( (lv_hint_4_0= RULE_STRING ) )
                    // InternalMobile.g:7205:5: (lv_hint_4_0= RULE_STRING )
                    {
                    // InternalMobile.g:7205:5: (lv_hint_4_0= RULE_STRING )
                    // InternalMobile.g:7206:6: lv_hint_4_0= RULE_STRING
                    {
                    lv_hint_4_0=(Token)match(input,RULE_STRING,FOLLOW_85); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_hint_4_0, grammarAccess.getBarAccess().getHintSTRINGTerminalRuleCall_3_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getBarRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"hint",
                      							lv_hint_4_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7223:3: (otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) ) )?
            int alt115=2;
            int LA115_0 = input.LA(1);

            if ( (LA115_0==127) ) {
                alt115=1;
            }
            switch (alt115) {
                case 1 :
                    // InternalMobile.g:7224:4: otherlv_5= 'label' ( (lv_label_6_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,127,FOLLOW_71); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_5, grammarAccess.getBarAccess().getLabelKeyword_4_0());
                      			
                    }
                    // InternalMobile.g:7228:4: ( (lv_label_6_0= RULE_STRING ) )
                    // InternalMobile.g:7229:5: (lv_label_6_0= RULE_STRING )
                    {
                    // InternalMobile.g:7229:5: (lv_label_6_0= RULE_STRING )
                    // InternalMobile.g:7230:6: lv_label_6_0= RULE_STRING
                    {
                    lv_label_6_0=(Token)match(input,RULE_STRING,FOLLOW_86); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_label_6_0, grammarAccess.getBarAccess().getLabelSTRINGTerminalRuleCall_4_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getBarRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"label",
                      							lv_label_6_0,
                      							"org.eclipse.xtext.common.Terminals.STRING");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7247:3: (otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) ) )?
            int alt116=2;
            int LA116_0 = input.LA(1);

            if ( (LA116_0==128) ) {
                alt116=1;
            }
            switch (alt116) {
                case 1 :
                    // InternalMobile.g:7248:4: otherlv_7= 'style' ( (lv_style_8_0= ruleStyleAssignment ) )
                    {
                    otherlv_7=(Token)match(input,128,FOLLOW_79); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_7, grammarAccess.getBarAccess().getStyleKeyword_5_0());
                      			
                    }
                    // InternalMobile.g:7252:4: ( (lv_style_8_0= ruleStyleAssignment ) )
                    // InternalMobile.g:7253:5: (lv_style_8_0= ruleStyleAssignment )
                    {
                    // InternalMobile.g:7253:5: (lv_style_8_0= ruleStyleAssignment )
                    // InternalMobile.g:7254:6: lv_style_8_0= ruleStyleAssignment
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getBarAccess().getStyleStyleAssignmentParserRuleCall_5_1_0());
                      					
                    }
                    pushFollow(FOLLOW_87);
                    lv_style_8_0=ruleStyleAssignment();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getBarRule());
                      						}
                      						set(
                      							current,
                      							"style",
                      							lv_style_8_0,
                      							"org.xtext.example.Mobile.StyleAssignment");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7272:3: (otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) ) )?
            int alt117=2;
            int LA117_0 = input.LA(1);

            if ( (LA117_0==132) ) {
                alt117=1;
            }
            switch (alt117) {
                case 1 :
                    // InternalMobile.g:7273:4: otherlv_9= 'type' ( (lv_type_10_0= ruleBarType ) )
                    {
                    otherlv_9=(Token)match(input,132,FOLLOW_101); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_9, grammarAccess.getBarAccess().getTypeKeyword_6_0());
                      			
                    }
                    // InternalMobile.g:7277:4: ( (lv_type_10_0= ruleBarType ) )
                    // InternalMobile.g:7278:5: (lv_type_10_0= ruleBarType )
                    {
                    // InternalMobile.g:7278:5: (lv_type_10_0= ruleBarType )
                    // InternalMobile.g:7279:6: lv_type_10_0= ruleBarType
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getBarAccess().getTypeBarTypeParserRuleCall_6_1_0());
                      					
                    }
                    pushFollow(FOLLOW_89);
                    lv_type_10_0=ruleBarType();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getBarRule());
                      						}
                      						set(
                      							current,
                      							"type",
                      							lv_type_10_0,
                      							"org.xtext.example.Mobile.BarType");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            otherlv_11=(Token)match(input,18,FOLLOW_102); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_11, grammarAccess.getBarAccess().getRightCurlyBracketKeyword_7());
              		
            }
            // InternalMobile.g:7301:3: (otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) ) )?
            int alt119=2;
            int LA119_0 = input.LA(1);

            if ( (LA119_0==142) ) {
                alt119=1;
            }
            switch (alt119) {
                case 1 :
                    // InternalMobile.g:7302:4: otherlv_12= 'start' ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )? ( (lv_svalue2_15_0= RULE_INT ) )
                    {
                    otherlv_12=(Token)match(input,142,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_12, grammarAccess.getBarAccess().getStartKeyword_8_0());
                      			
                    }
                    // InternalMobile.g:7306:4: ( ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.' )?
                    int alt118=2;
                    int LA118_0 = input.LA(1);

                    if ( (LA118_0==RULE_INT) ) {
                        int LA118_1 = input.LA(2);

                        if ( (LA118_1==12) ) {
                            alt118=1;
                        }
                    }
                    switch (alt118) {
                        case 1 :
                            // InternalMobile.g:7307:5: ( (lv_svalue_13_0= RULE_INT ) ) otherlv_14= '.'
                            {
                            // InternalMobile.g:7307:5: ( (lv_svalue_13_0= RULE_INT ) )
                            // InternalMobile.g:7308:6: (lv_svalue_13_0= RULE_INT )
                            {
                            // InternalMobile.g:7308:6: (lv_svalue_13_0= RULE_INT )
                            // InternalMobile.g:7309:7: lv_svalue_13_0= RULE_INT
                            {
                            lv_svalue_13_0=(Token)match(input,RULE_INT,FOLLOW_57); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_svalue_13_0, grammarAccess.getBarAccess().getSvalueINTTerminalRuleCall_8_1_0_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getBarRule());
                              							}
                              							setWithLastConsumed(
                              								current,
                              								"svalue",
                              								lv_svalue_13_0,
                              								"org.eclipse.xtext.common.Terminals.INT");
                              						
                            }

                            }


                            }

                            otherlv_14=(Token)match(input,12,FOLLOW_39); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_14, grammarAccess.getBarAccess().getFullStopKeyword_8_1_1());
                              				
                            }

                            }
                            break;

                    }

                    // InternalMobile.g:7330:4: ( (lv_svalue2_15_0= RULE_INT ) )
                    // InternalMobile.g:7331:5: (lv_svalue2_15_0= RULE_INT )
                    {
                    // InternalMobile.g:7331:5: (lv_svalue2_15_0= RULE_INT )
                    // InternalMobile.g:7332:6: lv_svalue2_15_0= RULE_INT
                    {
                    lv_svalue2_15_0=(Token)match(input,RULE_INT,FOLLOW_103); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_svalue2_15_0, grammarAccess.getBarAccess().getSvalue2INTTerminalRuleCall_8_2_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getBarRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"svalue2",
                      							lv_svalue2_15_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }
                    break;

            }

            // InternalMobile.g:7349:3: (otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) ) )?
            int alt121=2;
            int LA121_0 = input.LA(1);

            if ( (LA121_0==143) ) {
                alt121=1;
            }
            switch (alt121) {
                case 1 :
                    // InternalMobile.g:7350:4: otherlv_16= 'end' ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )? ( (lv_evalue2_19_0= RULE_INT ) )
                    {
                    otherlv_16=(Token)match(input,143,FOLLOW_39); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				newLeafNode(otherlv_16, grammarAccess.getBarAccess().getEndKeyword_9_0());
                      			
                    }
                    // InternalMobile.g:7354:4: ( ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.' )?
                    int alt120=2;
                    int LA120_0 = input.LA(1);

                    if ( (LA120_0==RULE_INT) ) {
                        int LA120_1 = input.LA(2);

                        if ( (LA120_1==12) ) {
                            alt120=1;
                        }
                    }
                    switch (alt120) {
                        case 1 :
                            // InternalMobile.g:7355:5: ( (lv_evalue_17_0= RULE_INT ) ) otherlv_18= '.'
                            {
                            // InternalMobile.g:7355:5: ( (lv_evalue_17_0= RULE_INT ) )
                            // InternalMobile.g:7356:6: (lv_evalue_17_0= RULE_INT )
                            {
                            // InternalMobile.g:7356:6: (lv_evalue_17_0= RULE_INT )
                            // InternalMobile.g:7357:7: lv_evalue_17_0= RULE_INT
                            {
                            lv_evalue_17_0=(Token)match(input,RULE_INT,FOLLOW_57); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              							newLeafNode(lv_evalue_17_0, grammarAccess.getBarAccess().getEvalueINTTerminalRuleCall_9_1_0_0());
                              						
                            }
                            if ( state.backtracking==0 ) {

                              							if (current==null) {
                              								current = createModelElement(grammarAccess.getBarRule());
                              							}
                              							setWithLastConsumed(
                              								current,
                              								"evalue",
                              								lv_evalue_17_0,
                              								"org.eclipse.xtext.common.Terminals.INT");
                              						
                            }

                            }


                            }

                            otherlv_18=(Token)match(input,12,FOLLOW_39); if (state.failed) return current;
                            if ( state.backtracking==0 ) {

                              					newLeafNode(otherlv_18, grammarAccess.getBarAccess().getFullStopKeyword_9_1_1());
                              				
                            }

                            }
                            break;

                    }

                    // InternalMobile.g:7378:4: ( (lv_evalue2_19_0= RULE_INT ) )
                    // InternalMobile.g:7379:5: (lv_evalue2_19_0= RULE_INT )
                    {
                    // InternalMobile.g:7379:5: (lv_evalue2_19_0= RULE_INT )
                    // InternalMobile.g:7380:6: lv_evalue2_19_0= RULE_INT
                    {
                    lv_evalue2_19_0=(Token)match(input,RULE_INT,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_evalue2_19_0, grammarAccess.getBarAccess().getEvalue2INTTerminalRuleCall_9_2_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getBarRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"evalue2",
                      							lv_evalue2_19_0,
                      							"org.eclipse.xtext.common.Terminals.INT");
                      					
                    }

                    }


                    }


                    }
                    break;

            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBar"


    // $ANTLR start "entryRuleBarType"
    // InternalMobile.g:7401:1: entryRuleBarType returns [String current=null] : iv_ruleBarType= ruleBarType EOF ;
    public final String entryRuleBarType() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBarType = null;


        try {
            // InternalMobile.g:7401:47: (iv_ruleBarType= ruleBarType EOF )
            // InternalMobile.g:7402:2: iv_ruleBarType= ruleBarType EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getBarTypeRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleBarType=ruleBarType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleBarType.getText(); 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBarType"


    // $ANTLR start "ruleBarType"
    // InternalMobile.g:7408:1: ruleBarType returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'loadingBar' | kw= 'horizontalBar' | kw= 'seekBar' | kw= 'seekBarDiscrete' | kw= 'ratingBar' ) ;
    public final AntlrDatatypeRuleToken ruleBarType() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalMobile.g:7414:2: ( (kw= 'loadingBar' | kw= 'horizontalBar' | kw= 'seekBar' | kw= 'seekBarDiscrete' | kw= 'ratingBar' ) )
            // InternalMobile.g:7415:2: (kw= 'loadingBar' | kw= 'horizontalBar' | kw= 'seekBar' | kw= 'seekBarDiscrete' | kw= 'ratingBar' )
            {
            // InternalMobile.g:7415:2: (kw= 'loadingBar' | kw= 'horizontalBar' | kw= 'seekBar' | kw= 'seekBarDiscrete' | kw= 'ratingBar' )
            int alt122=5;
            switch ( input.LA(1) ) {
            case 144:
                {
                alt122=1;
                }
                break;
            case 145:
                {
                alt122=2;
                }
                break;
            case 146:
                {
                alt122=3;
                }
                break;
            case 147:
                {
                alt122=4;
                }
                break;
            case 148:
                {
                alt122=5;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 122, 0, input);

                throw nvae;
            }

            switch (alt122) {
                case 1 :
                    // InternalMobile.g:7416:3: kw= 'loadingBar'
                    {
                    kw=(Token)match(input,144,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBarTypeAccess().getLoadingBarKeyword_0());
                      		
                    }

                    }
                    break;
                case 2 :
                    // InternalMobile.g:7422:3: kw= 'horizontalBar'
                    {
                    kw=(Token)match(input,145,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBarTypeAccess().getHorizontalBarKeyword_1());
                      		
                    }

                    }
                    break;
                case 3 :
                    // InternalMobile.g:7428:3: kw= 'seekBar'
                    {
                    kw=(Token)match(input,146,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBarTypeAccess().getSeekBarKeyword_2());
                      		
                    }

                    }
                    break;
                case 4 :
                    // InternalMobile.g:7434:3: kw= 'seekBarDiscrete'
                    {
                    kw=(Token)match(input,147,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBarTypeAccess().getSeekBarDiscreteKeyword_3());
                      		
                    }

                    }
                    break;
                case 5 :
                    // InternalMobile.g:7440:3: kw= 'ratingBar'
                    {
                    kw=(Token)match(input,148,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      			current.merge(kw);
                      			newLeafNode(kw, grammarAccess.getBarTypeAccess().getRatingBarKeyword_4());
                      		
                    }

                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBarType"


    // $ANTLR start "entryRuleStyleAssignment"
    // InternalMobile.g:7449:1: entryRuleStyleAssignment returns [EObject current=null] : iv_ruleStyleAssignment= ruleStyleAssignment EOF ;
    public final EObject entryRuleStyleAssignment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStyleAssignment = null;


        try {
            // InternalMobile.g:7449:56: (iv_ruleStyleAssignment= ruleStyleAssignment EOF )
            // InternalMobile.g:7450:2: iv_ruleStyleAssignment= ruleStyleAssignment EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getStyleAssignmentRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleStyleAssignment=ruleStyleAssignment();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleStyleAssignment; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStyleAssignment"


    // $ANTLR start "ruleStyleAssignment"
    // InternalMobile.g:7456:1: ruleStyleAssignment returns [EObject current=null] : ( ( (lv_definition_0_0= ruleStyleBody ) ) | ( (otherlv_1= RULE_ID ) ) ) ;
    public final EObject ruleStyleAssignment() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        EObject lv_definition_0_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7462:2: ( ( ( (lv_definition_0_0= ruleStyleBody ) ) | ( (otherlv_1= RULE_ID ) ) ) )
            // InternalMobile.g:7463:2: ( ( (lv_definition_0_0= ruleStyleBody ) ) | ( (otherlv_1= RULE_ID ) ) )
            {
            // InternalMobile.g:7463:2: ( ( (lv_definition_0_0= ruleStyleBody ) ) | ( (otherlv_1= RULE_ID ) ) )
            int alt123=2;
            int LA123_0 = input.LA(1);

            if ( (LA123_0==17) ) {
                alt123=1;
            }
            else if ( (LA123_0==RULE_ID) ) {
                alt123=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 123, 0, input);

                throw nvae;
            }
            switch (alt123) {
                case 1 :
                    // InternalMobile.g:7464:3: ( (lv_definition_0_0= ruleStyleBody ) )
                    {
                    // InternalMobile.g:7464:3: ( (lv_definition_0_0= ruleStyleBody ) )
                    // InternalMobile.g:7465:4: (lv_definition_0_0= ruleStyleBody )
                    {
                    // InternalMobile.g:7465:4: (lv_definition_0_0= ruleStyleBody )
                    // InternalMobile.g:7466:5: lv_definition_0_0= ruleStyleBody
                    {
                    if ( state.backtracking==0 ) {

                      					newCompositeNode(grammarAccess.getStyleAssignmentAccess().getDefinitionStyleBodyParserRuleCall_0_0());
                      				
                    }
                    pushFollow(FOLLOW_2);
                    lv_definition_0_0=ruleStyleBody();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElementForParent(grammarAccess.getStyleAssignmentRule());
                      					}
                      					set(
                      						current,
                      						"definition",
                      						lv_definition_0_0,
                      						"org.xtext.example.Mobile.StyleBody");
                      					afterParserOrEnumRuleCall();
                      				
                    }

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:7484:3: ( (otherlv_1= RULE_ID ) )
                    {
                    // InternalMobile.g:7484:3: ( (otherlv_1= RULE_ID ) )
                    // InternalMobile.g:7485:4: (otherlv_1= RULE_ID )
                    {
                    // InternalMobile.g:7485:4: (otherlv_1= RULE_ID )
                    // InternalMobile.g:7486:5: otherlv_1= RULE_ID
                    {
                    if ( state.backtracking==0 ) {

                      					if (current==null) {
                      						current = createModelElement(grammarAccess.getStyleAssignmentRule());
                      					}
                      				
                    }
                    otherlv_1=(Token)match(input,RULE_ID,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      					newLeafNode(otherlv_1, grammarAccess.getStyleAssignmentAccess().getReferenceStyleCrossReference_1_0());
                      				
                    }

                    }


                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStyleAssignment"


    // $ANTLR start "entryRuleStyle"
    // InternalMobile.g:7501:1: entryRuleStyle returns [EObject current=null] : iv_ruleStyle= ruleStyle EOF ;
    public final EObject entryRuleStyle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStyle = null;


        try {
            // InternalMobile.g:7501:46: (iv_ruleStyle= ruleStyle EOF )
            // InternalMobile.g:7502:2: iv_ruleStyle= ruleStyle EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getStyleRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleStyle=ruleStyle();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleStyle; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStyle"


    // $ANTLR start "ruleStyle"
    // InternalMobile.g:7508:1: ruleStyle returns [EObject current=null] : (otherlv_0= 'style' ( (lv_name_1_0= RULE_ID ) ) ( (lv_body_2_0= ruleStyleBody ) ) ) ;
    public final EObject ruleStyle() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_body_2_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7514:2: ( (otherlv_0= 'style' ( (lv_name_1_0= RULE_ID ) ) ( (lv_body_2_0= ruleStyleBody ) ) ) )
            // InternalMobile.g:7515:2: (otherlv_0= 'style' ( (lv_name_1_0= RULE_ID ) ) ( (lv_body_2_0= ruleStyleBody ) ) )
            {
            // InternalMobile.g:7515:2: (otherlv_0= 'style' ( (lv_name_1_0= RULE_ID ) ) ( (lv_body_2_0= ruleStyleBody ) ) )
            // InternalMobile.g:7516:3: otherlv_0= 'style' ( (lv_name_1_0= RULE_ID ) ) ( (lv_body_2_0= ruleStyleBody ) )
            {
            otherlv_0=(Token)match(input,128,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getStyleAccess().getStyleKeyword_0());
              		
            }
            // InternalMobile.g:7520:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalMobile.g:7521:4: (lv_name_1_0= RULE_ID )
            {
            // InternalMobile.g:7521:4: (lv_name_1_0= RULE_ID )
            // InternalMobile.g:7522:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_8); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_1_0, grammarAccess.getStyleAccess().getNameIDTerminalRuleCall_1_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getStyleRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_1_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            // InternalMobile.g:7538:3: ( (lv_body_2_0= ruleStyleBody ) )
            // InternalMobile.g:7539:4: (lv_body_2_0= ruleStyleBody )
            {
            // InternalMobile.g:7539:4: (lv_body_2_0= ruleStyleBody )
            // InternalMobile.g:7540:5: lv_body_2_0= ruleStyleBody
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getStyleAccess().getBodyStyleBodyParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_body_2_0=ruleStyleBody();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getStyleRule());
              					}
              					set(
              						current,
              						"body",
              						lv_body_2_0,
              						"org.xtext.example.Mobile.StyleBody");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStyle"


    // $ANTLR start "entryRuleStyleBody"
    // InternalMobile.g:7561:1: entryRuleStyleBody returns [EObject current=null] : iv_ruleStyleBody= ruleStyleBody EOF ;
    public final EObject entryRuleStyleBody() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStyleBody = null;


        try {
            // InternalMobile.g:7561:50: (iv_ruleStyleBody= ruleStyleBody EOF )
            // InternalMobile.g:7562:2: iv_ruleStyleBody= ruleStyleBody EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getStyleBodyRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleStyleBody=ruleStyleBody();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleStyleBody; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStyleBody"


    // $ANTLR start "ruleStyleBody"
    // InternalMobile.g:7568:1: ruleStyleBody returns [EObject current=null] : ( () otherlv_1= '{' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) ) ) otherlv_14= '}' ) ;
    public final EObject ruleStyleBody() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_3=null;
        Token lv_fontSize_4_0=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token lv_bold_11_0=null;
        Token lv_italic_12_0=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        EObject lv_textColor_6_0 = null;

        EObject lv_backgroundColor_8_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7574:2: ( ( () otherlv_1= '{' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) ) ) otherlv_14= '}' ) )
            // InternalMobile.g:7575:2: ( () otherlv_1= '{' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) ) ) otherlv_14= '}' )
            {
            // InternalMobile.g:7575:2: ( () otherlv_1= '{' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) ) ) otherlv_14= '}' )
            // InternalMobile.g:7576:3: () otherlv_1= '{' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) ) ) otherlv_14= '}'
            {
            // InternalMobile.g:7576:3: ()
            // InternalMobile.g:7577:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getStyleBodyAccess().getStyleBodyAction_0(),
              					current);
              			
            }

            }

            otherlv_1=(Token)match(input,17,FOLLOW_104); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getStyleBodyAccess().getLeftCurlyBracketKeyword_1());
              		
            }
            // InternalMobile.g:7587:3: ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) ) )
            // InternalMobile.g:7588:4: ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) )
            {
            // InternalMobile.g:7588:4: ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* ) )
            // InternalMobile.g:7589:5: ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* )
            {
            getUnorderedGroupHelper().enter(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2());
            // InternalMobile.g:7592:5: ( ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )* )
            // InternalMobile.g:7593:6: ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )*
            {
            // InternalMobile.g:7593:6: ( ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) ) )*
            loop126:
            do {
                int alt126=5;
                int LA126_0 = input.LA(1);

                if ( LA126_0 == 149 && getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 0) ) {
                    alt126=1;
                }
                else if ( LA126_0 == 150 && getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 1) ) {
                    alt126=2;
                }
                else if ( LA126_0 == 151 && getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 2) ) {
                    alt126=3;
                }
                else if ( LA126_0 == 152 && getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 3) ) {
                    alt126=4;
                }


                switch (alt126) {
            	case 1 :
            	    // InternalMobile.g:7594:4: ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) )
            	    {
            	    // InternalMobile.g:7594:4: ({...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) ) )
            	    // InternalMobile.g:7595:5: {...}? => ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 0) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 0)");
            	    }
            	    // InternalMobile.g:7595:106: ( ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) ) )
            	    // InternalMobile.g:7596:6: ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) )
            	    {
            	    getUnorderedGroupHelper().select(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 0);
            	    // InternalMobile.g:7599:9: ({...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) ) )
            	    // InternalMobile.g:7599:10: {...}? => (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) )
            	    {
            	    if ( !((true)) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "true");
            	    }
            	    // InternalMobile.g:7599:19: (otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) ) )
            	    // InternalMobile.g:7599:20: otherlv_3= 'fontSize' ( (lv_fontSize_4_0= RULE_INT ) )
            	    {
            	    otherlv_3=(Token)match(input,149,FOLLOW_39); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      									newLeafNode(otherlv_3, grammarAccess.getStyleBodyAccess().getFontSizeKeyword_2_0_0());
            	      								
            	    }
            	    // InternalMobile.g:7603:9: ( (lv_fontSize_4_0= RULE_INT ) )
            	    // InternalMobile.g:7604:10: (lv_fontSize_4_0= RULE_INT )
            	    {
            	    // InternalMobile.g:7604:10: (lv_fontSize_4_0= RULE_INT )
            	    // InternalMobile.g:7605:11: lv_fontSize_4_0= RULE_INT
            	    {
            	    lv_fontSize_4_0=(Token)match(input,RULE_INT,FOLLOW_104); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      											newLeafNode(lv_fontSize_4_0, grammarAccess.getStyleBodyAccess().getFontSizeINTTerminalRuleCall_2_0_1_0());
            	      										
            	    }
            	    if ( state.backtracking==0 ) {

            	      											if (current==null) {
            	      												current = createModelElement(grammarAccess.getStyleBodyRule());
            	      											}
            	      											setWithLastConsumed(
            	      												current,
            	      												"fontSize",
            	      												lv_fontSize_4_0,
            	      												"org.eclipse.xtext.common.Terminals.INT");
            	      										
            	    }

            	    }


            	    }


            	    }


            	    }

            	    getUnorderedGroupHelper().returnFromSelection(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2());

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalMobile.g:7627:4: ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) )
            	    {
            	    // InternalMobile.g:7627:4: ({...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) ) )
            	    // InternalMobile.g:7628:5: {...}? => ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 1) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 1)");
            	    }
            	    // InternalMobile.g:7628:106: ( ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) ) )
            	    // InternalMobile.g:7629:6: ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) )
            	    {
            	    getUnorderedGroupHelper().select(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 1);
            	    // InternalMobile.g:7632:9: ({...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) ) )
            	    // InternalMobile.g:7632:10: {...}? => (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) )
            	    {
            	    if ( !((true)) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "true");
            	    }
            	    // InternalMobile.g:7632:19: (otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) ) )
            	    // InternalMobile.g:7632:20: otherlv_5= 'textColor' ( (lv_textColor_6_0= ruleColor ) )
            	    {
            	    otherlv_5=(Token)match(input,150,FOLLOW_105); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      									newLeafNode(otherlv_5, grammarAccess.getStyleBodyAccess().getTextColorKeyword_2_1_0());
            	      								
            	    }
            	    // InternalMobile.g:7636:9: ( (lv_textColor_6_0= ruleColor ) )
            	    // InternalMobile.g:7637:10: (lv_textColor_6_0= ruleColor )
            	    {
            	    // InternalMobile.g:7637:10: (lv_textColor_6_0= ruleColor )
            	    // InternalMobile.g:7638:11: lv_textColor_6_0= ruleColor
            	    {
            	    if ( state.backtracking==0 ) {

            	      											newCompositeNode(grammarAccess.getStyleBodyAccess().getTextColorColorParserRuleCall_2_1_1_0());
            	      										
            	    }
            	    pushFollow(FOLLOW_104);
            	    lv_textColor_6_0=ruleColor();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      											if (current==null) {
            	      												current = createModelElementForParent(grammarAccess.getStyleBodyRule());
            	      											}
            	      											set(
            	      												current,
            	      												"textColor",
            	      												lv_textColor_6_0,
            	      												"org.xtext.example.Mobile.Color");
            	      											afterParserOrEnumRuleCall();
            	      										
            	    }

            	    }


            	    }


            	    }


            	    }

            	    getUnorderedGroupHelper().returnFromSelection(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2());

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalMobile.g:7661:4: ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) )
            	    {
            	    // InternalMobile.g:7661:4: ({...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) ) )
            	    // InternalMobile.g:7662:5: {...}? => ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 2) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 2)");
            	    }
            	    // InternalMobile.g:7662:106: ( ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) ) )
            	    // InternalMobile.g:7663:6: ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) )
            	    {
            	    getUnorderedGroupHelper().select(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 2);
            	    // InternalMobile.g:7666:9: ({...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) ) )
            	    // InternalMobile.g:7666:10: {...}? => (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) )
            	    {
            	    if ( !((true)) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "true");
            	    }
            	    // InternalMobile.g:7666:19: (otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) ) )
            	    // InternalMobile.g:7666:20: otherlv_7= 'backgroundColor' ( (lv_backgroundColor_8_0= ruleColor ) )
            	    {
            	    otherlv_7=(Token)match(input,151,FOLLOW_105); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      									newLeafNode(otherlv_7, grammarAccess.getStyleBodyAccess().getBackgroundColorKeyword_2_2_0());
            	      								
            	    }
            	    // InternalMobile.g:7670:9: ( (lv_backgroundColor_8_0= ruleColor ) )
            	    // InternalMobile.g:7671:10: (lv_backgroundColor_8_0= ruleColor )
            	    {
            	    // InternalMobile.g:7671:10: (lv_backgroundColor_8_0= ruleColor )
            	    // InternalMobile.g:7672:11: lv_backgroundColor_8_0= ruleColor
            	    {
            	    if ( state.backtracking==0 ) {

            	      											newCompositeNode(grammarAccess.getStyleBodyAccess().getBackgroundColorColorParserRuleCall_2_2_1_0());
            	      										
            	    }
            	    pushFollow(FOLLOW_104);
            	    lv_backgroundColor_8_0=ruleColor();

            	    state._fsp--;
            	    if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      											if (current==null) {
            	      												current = createModelElementForParent(grammarAccess.getStyleBodyRule());
            	      											}
            	      											set(
            	      												current,
            	      												"backgroundColor",
            	      												lv_backgroundColor_8_0,
            	      												"org.xtext.example.Mobile.Color");
            	      											afterParserOrEnumRuleCall();
            	      										
            	    }

            	    }


            	    }


            	    }


            	    }

            	    getUnorderedGroupHelper().returnFromSelection(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2());

            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalMobile.g:7695:4: ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) )
            	    {
            	    // InternalMobile.g:7695:4: ({...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) ) )
            	    // InternalMobile.g:7696:5: {...}? => ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 3) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 3)");
            	    }
            	    // InternalMobile.g:7696:106: ( ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) ) )
            	    // InternalMobile.g:7697:6: ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) )
            	    {
            	    getUnorderedGroupHelper().select(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2(), 3);
            	    // InternalMobile.g:7700:9: ({...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) ) )
            	    // InternalMobile.g:7700:10: {...}? => (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) )
            	    {
            	    if ( !((true)) ) {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        throw new FailedPredicateException(input, "ruleStyleBody", "true");
            	    }
            	    // InternalMobile.g:7700:19: (otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' ) )
            	    // InternalMobile.g:7700:20: otherlv_9= 'textStyle' ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' )
            	    {
            	    otherlv_9=(Token)match(input,152,FOLLOW_106); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      									newLeafNode(otherlv_9, grammarAccess.getStyleBodyAccess().getTextStyleKeyword_2_3_0());
            	      								
            	    }
            	    // InternalMobile.g:7704:9: ( ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) ) | otherlv_13= 'normal' )
            	    int alt125=2;
            	    int LA125_0 = input.LA(1);

            	    if ( (LA125_0==18||(LA125_0>=149 && LA125_0<=154)) ) {
            	        alt125=1;
            	    }
            	    else if ( (LA125_0==155) ) {
            	        alt125=2;
            	    }
            	    else {
            	        if (state.backtracking>0) {state.failed=true; return current;}
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 125, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt125) {
            	        case 1 :
            	            // InternalMobile.g:7705:10: ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) )
            	            {
            	            // InternalMobile.g:7705:10: ( ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) ) )
            	            // InternalMobile.g:7706:11: ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) )
            	            {
            	            // InternalMobile.g:7706:11: ( ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* ) )
            	            // InternalMobile.g:7707:12: ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* )
            	            {
            	            getUnorderedGroupHelper().enter(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0());
            	            // InternalMobile.g:7710:12: ( ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )* )
            	            // InternalMobile.g:7711:13: ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )*
            	            {
            	            // InternalMobile.g:7711:13: ( ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) ) | ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) ) )*
            	            loop124:
            	            do {
            	                int alt124=3;
            	                int LA124_0 = input.LA(1);

            	                if ( LA124_0 == 153 && getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 0) ) {
            	                    alt124=1;
            	                }
            	                else if ( LA124_0 == 154 && getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 1) ) {
            	                    alt124=2;
            	                }


            	                switch (alt124) {
            	            	case 1 :
            	            	    // InternalMobile.g:7712:11: ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) )
            	            	    {
            	            	    // InternalMobile.g:7712:11: ({...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) ) )
            	            	    // InternalMobile.g:7713:12: {...}? => ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) )
            	            	    {
            	            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 0) ) {
            	            	        if (state.backtracking>0) {state.failed=true; return current;}
            	            	        throw new FailedPredicateException(input, "ruleStyleBody", "getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 0)");
            	            	    }
            	            	    // InternalMobile.g:7713:119: ( ({...}? => ( (lv_bold_11_0= 'bold' ) ) ) )
            	            	    // InternalMobile.g:7714:13: ({...}? => ( (lv_bold_11_0= 'bold' ) ) )
            	            	    {
            	            	    getUnorderedGroupHelper().select(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 0);
            	            	    // InternalMobile.g:7717:16: ({...}? => ( (lv_bold_11_0= 'bold' ) ) )
            	            	    // InternalMobile.g:7717:17: {...}? => ( (lv_bold_11_0= 'bold' ) )
            	            	    {
            	            	    if ( !((true)) ) {
            	            	        if (state.backtracking>0) {state.failed=true; return current;}
            	            	        throw new FailedPredicateException(input, "ruleStyleBody", "true");
            	            	    }
            	            	    // InternalMobile.g:7717:26: ( (lv_bold_11_0= 'bold' ) )
            	            	    // InternalMobile.g:7717:27: (lv_bold_11_0= 'bold' )
            	            	    {
            	            	    // InternalMobile.g:7717:27: (lv_bold_11_0= 'bold' )
            	            	    // InternalMobile.g:7718:17: lv_bold_11_0= 'bold'
            	            	    {
            	            	    lv_bold_11_0=(Token)match(input,153,FOLLOW_107); if (state.failed) return current;
            	            	    if ( state.backtracking==0 ) {

            	            	      																	newLeafNode(lv_bold_11_0, grammarAccess.getStyleBodyAccess().getBoldBoldKeyword_2_3_1_0_0_0());
            	            	      																
            	            	    }
            	            	    if ( state.backtracking==0 ) {

            	            	      																	if (current==null) {
            	            	      																		current = createModelElement(grammarAccess.getStyleBodyRule());
            	            	      																	}
            	            	      																	setWithLastConsumed(current, "bold", lv_bold_11_0, "bold");
            	            	      																
            	            	    }

            	            	    }


            	            	    }


            	            	    }

            	            	    getUnorderedGroupHelper().returnFromSelection(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0());

            	            	    }


            	            	    }


            	            	    }
            	            	    break;
            	            	case 2 :
            	            	    // InternalMobile.g:7735:11: ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) )
            	            	    {
            	            	    // InternalMobile.g:7735:11: ({...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) ) )
            	            	    // InternalMobile.g:7736:12: {...}? => ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) )
            	            	    {
            	            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 1) ) {
            	            	        if (state.backtracking>0) {state.failed=true; return current;}
            	            	        throw new FailedPredicateException(input, "ruleStyleBody", "getUnorderedGroupHelper().canSelect(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 1)");
            	            	    }
            	            	    // InternalMobile.g:7736:119: ( ({...}? => ( (lv_italic_12_0= 'italic' ) ) ) )
            	            	    // InternalMobile.g:7737:13: ({...}? => ( (lv_italic_12_0= 'italic' ) ) )
            	            	    {
            	            	    getUnorderedGroupHelper().select(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0(), 1);
            	            	    // InternalMobile.g:7740:16: ({...}? => ( (lv_italic_12_0= 'italic' ) ) )
            	            	    // InternalMobile.g:7740:17: {...}? => ( (lv_italic_12_0= 'italic' ) )
            	            	    {
            	            	    if ( !((true)) ) {
            	            	        if (state.backtracking>0) {state.failed=true; return current;}
            	            	        throw new FailedPredicateException(input, "ruleStyleBody", "true");
            	            	    }
            	            	    // InternalMobile.g:7740:26: ( (lv_italic_12_0= 'italic' ) )
            	            	    // InternalMobile.g:7740:27: (lv_italic_12_0= 'italic' )
            	            	    {
            	            	    // InternalMobile.g:7740:27: (lv_italic_12_0= 'italic' )
            	            	    // InternalMobile.g:7741:17: lv_italic_12_0= 'italic'
            	            	    {
            	            	    lv_italic_12_0=(Token)match(input,154,FOLLOW_107); if (state.failed) return current;
            	            	    if ( state.backtracking==0 ) {

            	            	      																	newLeafNode(lv_italic_12_0, grammarAccess.getStyleBodyAccess().getItalicItalicKeyword_2_3_1_0_1_0());
            	            	      																
            	            	    }
            	            	    if ( state.backtracking==0 ) {

            	            	      																	if (current==null) {
            	            	      																		current = createModelElement(grammarAccess.getStyleBodyRule());
            	            	      																	}
            	            	      																	setWithLastConsumed(current, "italic", lv_italic_12_0, "italic");
            	            	      																
            	            	    }

            	            	    }


            	            	    }


            	            	    }

            	            	    getUnorderedGroupHelper().returnFromSelection(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0());

            	            	    }


            	            	    }


            	            	    }
            	            	    break;

            	            	default :
            	            	    break loop124;
            	                }
            	            } while (true);


            	            }


            	            }

            	            getUnorderedGroupHelper().leave(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2_3_1_0());

            	            }


            	            }
            	            break;
            	        case 2 :
            	            // InternalMobile.g:7766:10: otherlv_13= 'normal'
            	            {
            	            otherlv_13=(Token)match(input,155,FOLLOW_104); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              										newLeafNode(otherlv_13, grammarAccess.getStyleBodyAccess().getNormalKeyword_2_3_1_1());
            	              									
            	            }

            	            }
            	            break;

            	    }


            	    }


            	    }

            	    getUnorderedGroupHelper().returnFromSelection(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2());

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop126;
                }
            } while (true);


            }


            }

            getUnorderedGroupHelper().leave(grammarAccess.getStyleBodyAccess().getUnorderedGroup_2());

            }

            otherlv_14=(Token)match(input,18,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_14, grammarAccess.getStyleBodyAccess().getRightCurlyBracketKeyword_3());
              		
            }

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStyleBody"


    // $ANTLR start "entryRuleColor"
    // InternalMobile.g:7792:1: entryRuleColor returns [EObject current=null] : iv_ruleColor= ruleColor EOF ;
    public final EObject entryRuleColor() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleColor = null;


        try {
            // InternalMobile.g:7792:46: (iv_ruleColor= ruleColor EOF )
            // InternalMobile.g:7793:2: iv_ruleColor= ruleColor EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getColorRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleColor=ruleColor();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleColor; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleColor"


    // $ANTLR start "ruleColor"
    // InternalMobile.g:7799:1: ruleColor returns [EObject current=null] : ( ( () ( (lv_color_1_0= RULE_HEX_COLOR ) ) ) | ( () ( (lv_color_3_0= ruleNamedColor ) ) ) ) ;
    public final EObject ruleColor() throws RecognitionException {
        EObject current = null;

        Token lv_color_1_0=null;
        Enumerator lv_color_3_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7805:2: ( ( ( () ( (lv_color_1_0= RULE_HEX_COLOR ) ) ) | ( () ( (lv_color_3_0= ruleNamedColor ) ) ) ) )
            // InternalMobile.g:7806:2: ( ( () ( (lv_color_1_0= RULE_HEX_COLOR ) ) ) | ( () ( (lv_color_3_0= ruleNamedColor ) ) ) )
            {
            // InternalMobile.g:7806:2: ( ( () ( (lv_color_1_0= RULE_HEX_COLOR ) ) ) | ( () ( (lv_color_3_0= ruleNamedColor ) ) ) )
            int alt127=2;
            int LA127_0 = input.LA(1);

            if ( (LA127_0==RULE_HEX_COLOR) ) {
                alt127=1;
            }
            else if ( ((LA127_0>=237 && LA127_0<=244)) ) {
                alt127=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 127, 0, input);

                throw nvae;
            }
            switch (alt127) {
                case 1 :
                    // InternalMobile.g:7807:3: ( () ( (lv_color_1_0= RULE_HEX_COLOR ) ) )
                    {
                    // InternalMobile.g:7807:3: ( () ( (lv_color_1_0= RULE_HEX_COLOR ) ) )
                    // InternalMobile.g:7808:4: () ( (lv_color_1_0= RULE_HEX_COLOR ) )
                    {
                    // InternalMobile.g:7808:4: ()
                    // InternalMobile.g:7809:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getColorAccess().getHexColorDefAction_0_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:7815:4: ( (lv_color_1_0= RULE_HEX_COLOR ) )
                    // InternalMobile.g:7816:5: (lv_color_1_0= RULE_HEX_COLOR )
                    {
                    // InternalMobile.g:7816:5: (lv_color_1_0= RULE_HEX_COLOR )
                    // InternalMobile.g:7817:6: lv_color_1_0= RULE_HEX_COLOR
                    {
                    lv_color_1_0=(Token)match(input,RULE_HEX_COLOR,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						newLeafNode(lv_color_1_0, grammarAccess.getColorAccess().getColorHEX_COLORTerminalRuleCall_0_1_0());
                      					
                    }
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElement(grammarAccess.getColorRule());
                      						}
                      						setWithLastConsumed(
                      							current,
                      							"color",
                      							lv_color_1_0,
                      							"org.xtext.example.Mobile.HEX_COLOR");
                      					
                    }

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:7835:3: ( () ( (lv_color_3_0= ruleNamedColor ) ) )
                    {
                    // InternalMobile.g:7835:3: ( () ( (lv_color_3_0= ruleNamedColor ) ) )
                    // InternalMobile.g:7836:4: () ( (lv_color_3_0= ruleNamedColor ) )
                    {
                    // InternalMobile.g:7836:4: ()
                    // InternalMobile.g:7837:5: 
                    {
                    if ( state.backtracking==0 ) {

                      					current = forceCreateModelElement(
                      						grammarAccess.getColorAccess().getNamedColorDefAction_1_0(),
                      						current);
                      				
                    }

                    }

                    // InternalMobile.g:7843:4: ( (lv_color_3_0= ruleNamedColor ) )
                    // InternalMobile.g:7844:5: (lv_color_3_0= ruleNamedColor )
                    {
                    // InternalMobile.g:7844:5: (lv_color_3_0= ruleNamedColor )
                    // InternalMobile.g:7845:6: lv_color_3_0= ruleNamedColor
                    {
                    if ( state.backtracking==0 ) {

                      						newCompositeNode(grammarAccess.getColorAccess().getColorNamedColorEnumRuleCall_1_1_0());
                      					
                    }
                    pushFollow(FOLLOW_2);
                    lv_color_3_0=ruleNamedColor();

                    state._fsp--;
                    if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      						if (current==null) {
                      							current = createModelElementForParent(grammarAccess.getColorRule());
                      						}
                      						set(
                      							current,
                      							"color",
                      							lv_color_3_0,
                      							"org.xtext.example.Mobile.NamedColor");
                      						afterParserOrEnumRuleCall();
                      					
                    }

                    }


                    }


                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleColor"


    // $ANTLR start "entryRuleUsage"
    // InternalMobile.g:7867:1: entryRuleUsage returns [EObject current=null] : iv_ruleUsage= ruleUsage EOF ;
    public final EObject entryRuleUsage() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUsage = null;


        try {
            // InternalMobile.g:7867:46: (iv_ruleUsage= ruleUsage EOF )
            // InternalMobile.g:7868:2: iv_ruleUsage= ruleUsage EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getUsageRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleUsage=ruleUsage();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleUsage; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUsage"


    // $ANTLR start "ruleUsage"
    // InternalMobile.g:7874:1: ruleUsage returns [EObject current=null] : (otherlv_0= 'ref' ( (lv_ref_1_0= ruleRefExpression ) ) ) ;
    public final EObject ruleUsage() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_ref_1_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7880:2: ( (otherlv_0= 'ref' ( (lv_ref_1_0= ruleRefExpression ) ) ) )
            // InternalMobile.g:7881:2: (otherlv_0= 'ref' ( (lv_ref_1_0= ruleRefExpression ) ) )
            {
            // InternalMobile.g:7881:2: (otherlv_0= 'ref' ( (lv_ref_1_0= ruleRefExpression ) ) )
            // InternalMobile.g:7882:3: otherlv_0= 'ref' ( (lv_ref_1_0= ruleRefExpression ) )
            {
            otherlv_0=(Token)match(input,156,FOLLOW_5); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_0, grammarAccess.getUsageAccess().getRefKeyword_0());
              		
            }
            // InternalMobile.g:7886:3: ( (lv_ref_1_0= ruleRefExpression ) )
            // InternalMobile.g:7887:4: (lv_ref_1_0= ruleRefExpression )
            {
            // InternalMobile.g:7887:4: (lv_ref_1_0= ruleRefExpression )
            // InternalMobile.g:7888:5: lv_ref_1_0= ruleRefExpression
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getUsageAccess().getRefRefExpressionParserRuleCall_1_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_ref_1_0=ruleRefExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getUsageRule());
              					}
              					set(
              						current,
              						"ref",
              						lv_ref_1_0,
              						"org.xtext.example.Mobile.RefExpression");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUsage"


    // $ANTLR start "entryRuleRefExpression"
    // InternalMobile.g:7909:1: entryRuleRefExpression returns [EObject current=null] : iv_ruleRefExpression= ruleRefExpression EOF ;
    public final EObject entryRuleRefExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRefExpression = null;


        try {
            // InternalMobile.g:7909:54: (iv_ruleRefExpression= ruleRefExpression EOF )
            // InternalMobile.g:7910:2: iv_ruleRefExpression= ruleRefExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getRefExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleRefExpression=ruleRefExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleRefExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRefExpression"


    // $ANTLR start "ruleRefExpression"
    // InternalMobile.g:7916:1: ruleRefExpression returns [EObject current=null] : this_DotExpression_0= ruleDotExpression ;
    public final EObject ruleRefExpression() throws RecognitionException {
        EObject current = null;

        EObject this_DotExpression_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7922:2: (this_DotExpression_0= ruleDotExpression )
            // InternalMobile.g:7923:2: this_DotExpression_0= ruleDotExpression
            {
            if ( state.backtracking==0 ) {

              		newCompositeNode(grammarAccess.getRefExpressionAccess().getDotExpressionParserRuleCall());
              	
            }
            pushFollow(FOLLOW_2);
            this_DotExpression_0=ruleDotExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              		current = this_DotExpression_0;
              		afterParserOrEnumRuleCall();
              	
            }

            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRefExpression"


    // $ANTLR start "entryRuleDotExpression"
    // InternalMobile.g:7934:1: entryRuleDotExpression returns [EObject current=null] : iv_ruleDotExpression= ruleDotExpression EOF ;
    public final EObject entryRuleDotExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDotExpression = null;


        try {
            // InternalMobile.g:7934:54: (iv_ruleDotExpression= ruleDotExpression EOF )
            // InternalMobile.g:7935:2: iv_ruleDotExpression= ruleDotExpression EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getDotExpressionRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleDotExpression=ruleDotExpression();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleDotExpression; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDotExpression"


    // $ANTLR start "ruleDotExpression"
    // InternalMobile.g:7941:1: ruleDotExpression returns [EObject current=null] : (this_EntityRef_0= ruleEntityRef ( () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )? )* ) ;
    public final EObject ruleDotExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_op_4_0=null;
        EObject this_EntityRef_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:7947:2: ( (this_EntityRef_0= ruleEntityRef ( () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )? )* ) )
            // InternalMobile.g:7948:2: (this_EntityRef_0= ruleEntityRef ( () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )? )* )
            {
            // InternalMobile.g:7948:2: (this_EntityRef_0= ruleEntityRef ( () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )? )* )
            // InternalMobile.g:7949:3: this_EntityRef_0= ruleEntityRef ( () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )? )*
            {
            if ( state.backtracking==0 ) {

              			newCompositeNode(grammarAccess.getDotExpressionAccess().getEntityRefParserRuleCall_0());
              		
            }
            pushFollow(FOLLOW_4);
            this_EntityRef_0=ruleEntityRef();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			current = this_EntityRef_0;
              			afterParserOrEnumRuleCall();
              		
            }
            // InternalMobile.g:7957:3: ( () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )? )*
            loop129:
            do {
                int alt129=2;
                int LA129_0 = input.LA(1);

                if ( (LA129_0==12) ) {
                    alt129=1;
                }


                switch (alt129) {
            	case 1 :
            	    // InternalMobile.g:7958:4: () otherlv_2= '.' ( (otherlv_3= RULE_ID ) ) ( (lv_op_4_0= '()' ) )?
            	    {
            	    // InternalMobile.g:7958:4: ()
            	    // InternalMobile.g:7959:5: 
            	    {
            	    if ( state.backtracking==0 ) {

            	      					current = forceCreateModelElementAndSet(
            	      						grammarAccess.getDotExpressionAccess().getDotExpressionHeadAction_1_0(),
            	      						current);
            	      				
            	    }

            	    }

            	    otherlv_2=(Token)match(input,12,FOLLOW_5); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      				newLeafNode(otherlv_2, grammarAccess.getDotExpressionAccess().getFullStopKeyword_1_1());
            	      			
            	    }
            	    // InternalMobile.g:7969:4: ( (otherlv_3= RULE_ID ) )
            	    // InternalMobile.g:7970:5: (otherlv_3= RULE_ID )
            	    {
            	    // InternalMobile.g:7970:5: (otherlv_3= RULE_ID )
            	    // InternalMobile.g:7971:6: otherlv_3= RULE_ID
            	    {
            	    if ( state.backtracking==0 ) {

            	      						if (current==null) {
            	      							current = createModelElement(grammarAccess.getDotExpressionRule());
            	      						}
            	      					
            	    }
            	    otherlv_3=(Token)match(input,RULE_ID,FOLLOW_108); if (state.failed) return current;
            	    if ( state.backtracking==0 ) {

            	      						newLeafNode(otherlv_3, grammarAccess.getDotExpressionAccess().getTailFeatureCrossReference_1_2_0());
            	      					
            	    }

            	    }


            	    }

            	    // InternalMobile.g:7982:4: ( (lv_op_4_0= '()' ) )?
            	    int alt128=2;
            	    int LA128_0 = input.LA(1);

            	    if ( (LA128_0==157) ) {
            	        alt128=1;
            	    }
            	    switch (alt128) {
            	        case 1 :
            	            // InternalMobile.g:7983:5: (lv_op_4_0= '()' )
            	            {
            	            // InternalMobile.g:7983:5: (lv_op_4_0= '()' )
            	            // InternalMobile.g:7984:6: lv_op_4_0= '()'
            	            {
            	            lv_op_4_0=(Token)match(input,157,FOLLOW_4); if (state.failed) return current;
            	            if ( state.backtracking==0 ) {

            	              						newLeafNode(lv_op_4_0, grammarAccess.getDotExpressionAccess().getOpLeftParenthesisRightParenthesisKeyword_1_3_0());
            	              					
            	            }
            	            if ( state.backtracking==0 ) {

            	              						if (current==null) {
            	              							current = createModelElement(grammarAccess.getDotExpressionRule());
            	              						}
            	              						setWithLastConsumed(current, "op", lv_op_4_0, "()");
            	              					
            	            }

            	            }


            	            }
            	            break;

            	    }


            	    }
            	    break;

            	default :
            	    break loop129;
                }
            } while (true);


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDotExpression"


    // $ANTLR start "entryRuleEntityRef"
    // InternalMobile.g:8001:1: entryRuleEntityRef returns [EObject current=null] : iv_ruleEntityRef= ruleEntityRef EOF ;
    public final EObject entryRuleEntityRef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEntityRef = null;


        try {
            // InternalMobile.g:8001:50: (iv_ruleEntityRef= ruleEntityRef EOF )
            // InternalMobile.g:8002:2: iv_ruleEntityRef= ruleEntityRef EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getEntityRefRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_ruleEntityRef=ruleEntityRef();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_ruleEntityRef; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEntityRef"


    // $ANTLR start "ruleEntityRef"
    // InternalMobile.g:8008:1: ruleEntityRef returns [EObject current=null] : ( () ( (otherlv_1= RULE_ID ) ) ) ;
    public final EObject ruleEntityRef() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;


        	enterRule();

        try {
            // InternalMobile.g:8014:2: ( ( () ( (otherlv_1= RULE_ID ) ) ) )
            // InternalMobile.g:8015:2: ( () ( (otherlv_1= RULE_ID ) ) )
            {
            // InternalMobile.g:8015:2: ( () ( (otherlv_1= RULE_ID ) ) )
            // InternalMobile.g:8016:3: () ( (otherlv_1= RULE_ID ) )
            {
            // InternalMobile.g:8016:3: ()
            // InternalMobile.g:8017:4: 
            {
            if ( state.backtracking==0 ) {

              				current = forceCreateModelElement(
              					grammarAccess.getEntityRefAccess().getEntityRefAction_0(),
              					current);
              			
            }

            }

            // InternalMobile.g:8023:3: ( (otherlv_1= RULE_ID ) )
            // InternalMobile.g:8024:4: (otherlv_1= RULE_ID )
            {
            // InternalMobile.g:8024:4: (otherlv_1= RULE_ID )
            // InternalMobile.g:8025:5: otherlv_1= RULE_ID
            {
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getEntityRefRule());
              					}
              				
            }
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_2); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(otherlv_1, grammarAccess.getEntityRefAccess().getEntityRefrenceCrossReference_1_0());
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEntityRef"


    // $ANTLR start "entryRulePar"
    // InternalMobile.g:8040:1: entryRulePar returns [EObject current=null] : iv_rulePar= rulePar EOF ;
    public final EObject entryRulePar() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePar = null;


        try {
            // InternalMobile.g:8040:44: (iv_rulePar= rulePar EOF )
            // InternalMobile.g:8041:2: iv_rulePar= rulePar EOF
            {
            if ( state.backtracking==0 ) {
               newCompositeNode(grammarAccess.getParRule()); 
            }
            pushFollow(FOLLOW_1);
            iv_rulePar=rulePar();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {
               current =iv_rulePar; 
            }
            match(input,EOF,FOLLOW_2); if (state.failed) return current;

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePar"


    // $ANTLR start "rulePar"
    // InternalMobile.g:8047:1: rulePar returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) ) ;
    public final EObject rulePar() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        EObject lv_type_2_0 = null;



        	enterRule();

        try {
            // InternalMobile.g:8053:2: ( ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) ) )
            // InternalMobile.g:8054:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) )
            {
            // InternalMobile.g:8054:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) ) )
            // InternalMobile.g:8055:3: ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleType ) )
            {
            // InternalMobile.g:8055:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalMobile.g:8056:4: (lv_name_0_0= RULE_ID )
            {
            // InternalMobile.g:8056:4: (lv_name_0_0= RULE_ID )
            // InternalMobile.g:8057:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_20); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					newLeafNode(lv_name_0_0, grammarAccess.getParAccess().getNameIDTerminalRuleCall_0_0());
              				
            }
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElement(grammarAccess.getParRule());
              					}
              					setWithLastConsumed(
              						current,
              						"name",
              						lv_name_0_0,
              						"org.eclipse.xtext.common.Terminals.ID");
              				
            }

            }


            }

            otherlv_1=(Token)match(input,27,FOLLOW_15); if (state.failed) return current;
            if ( state.backtracking==0 ) {

              			newLeafNode(otherlv_1, grammarAccess.getParAccess().getColonKeyword_1());
              		
            }
            // InternalMobile.g:8077:3: ( (lv_type_2_0= ruleType ) )
            // InternalMobile.g:8078:4: (lv_type_2_0= ruleType )
            {
            // InternalMobile.g:8078:4: (lv_type_2_0= ruleType )
            // InternalMobile.g:8079:5: lv_type_2_0= ruleType
            {
            if ( state.backtracking==0 ) {

              					newCompositeNode(grammarAccess.getParAccess().getTypeTypeParserRuleCall_2_0());
              				
            }
            pushFollow(FOLLOW_2);
            lv_type_2_0=ruleType();

            state._fsp--;
            if (state.failed) return current;
            if ( state.backtracking==0 ) {

              					if (current==null) {
              						current = createModelElementForParent(grammarAccess.getParRule());
              					}
              					set(
              						current,
              						"type",
              						lv_type_2_0,
              						"org.xtext.example.Mobile.Type");
              					afterParserOrEnumRuleCall();
              				
            }

            }


            }


            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePar"


    // $ANTLR start "ruleDatatypes"
    // InternalMobile.g:8100:1: ruleDatatypes returns [Enumerator current=null] : ( (enumLiteral_0= 'String' ) | (enumLiteral_1= 'boolean' ) | (enumLiteral_2= 'int' ) | (enumLiteral_3= 'double' ) | (enumLiteral_4= 'float' ) | (enumLiteral_5= 'date' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'file' ) | (enumLiteral_8= 'void' ) ) ;
    public final Enumerator ruleDatatypes() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;


        	enterRule();

        try {
            // InternalMobile.g:8106:2: ( ( (enumLiteral_0= 'String' ) | (enumLiteral_1= 'boolean' ) | (enumLiteral_2= 'int' ) | (enumLiteral_3= 'double' ) | (enumLiteral_4= 'float' ) | (enumLiteral_5= 'date' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'file' ) | (enumLiteral_8= 'void' ) ) )
            // InternalMobile.g:8107:2: ( (enumLiteral_0= 'String' ) | (enumLiteral_1= 'boolean' ) | (enumLiteral_2= 'int' ) | (enumLiteral_3= 'double' ) | (enumLiteral_4= 'float' ) | (enumLiteral_5= 'date' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'file' ) | (enumLiteral_8= 'void' ) )
            {
            // InternalMobile.g:8107:2: ( (enumLiteral_0= 'String' ) | (enumLiteral_1= 'boolean' ) | (enumLiteral_2= 'int' ) | (enumLiteral_3= 'double' ) | (enumLiteral_4= 'float' ) | (enumLiteral_5= 'date' ) | (enumLiteral_6= 'image' ) | (enumLiteral_7= 'file' ) | (enumLiteral_8= 'void' ) )
            int alt130=9;
            switch ( input.LA(1) ) {
            case 158:
                {
                alt130=1;
                }
                break;
            case 159:
                {
                alt130=2;
                }
                break;
            case 160:
                {
                alt130=3;
                }
                break;
            case 161:
                {
                alt130=4;
                }
                break;
            case 162:
                {
                alt130=5;
                }
                break;
            case 163:
                {
                alt130=6;
                }
                break;
            case 69:
                {
                alt130=7;
                }
                break;
            case 164:
                {
                alt130=8;
                }
                break;
            case 165:
                {
                alt130=9;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 130, 0, input);

                throw nvae;
            }

            switch (alt130) {
                case 1 :
                    // InternalMobile.g:8108:3: (enumLiteral_0= 'String' )
                    {
                    // InternalMobile.g:8108:3: (enumLiteral_0= 'String' )
                    // InternalMobile.g:8109:4: enumLiteral_0= 'String'
                    {
                    enumLiteral_0=(Token)match(input,158,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getSTRINGEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getDatatypesAccess().getSTRINGEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8116:3: (enumLiteral_1= 'boolean' )
                    {
                    // InternalMobile.g:8116:3: (enumLiteral_1= 'boolean' )
                    // InternalMobile.g:8117:4: enumLiteral_1= 'boolean'
                    {
                    enumLiteral_1=(Token)match(input,159,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getBOOLEANEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getDatatypesAccess().getBOOLEANEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:8124:3: (enumLiteral_2= 'int' )
                    {
                    // InternalMobile.g:8124:3: (enumLiteral_2= 'int' )
                    // InternalMobile.g:8125:4: enumLiteral_2= 'int'
                    {
                    enumLiteral_2=(Token)match(input,160,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getINTEGEREnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_2, grammarAccess.getDatatypesAccess().getINTEGEREnumLiteralDeclaration_2());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:8132:3: (enumLiteral_3= 'double' )
                    {
                    // InternalMobile.g:8132:3: (enumLiteral_3= 'double' )
                    // InternalMobile.g:8133:4: enumLiteral_3= 'double'
                    {
                    enumLiteral_3=(Token)match(input,161,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getDOUBLEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_3, grammarAccess.getDatatypesAccess().getDOUBLEEnumLiteralDeclaration_3());
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:8140:3: (enumLiteral_4= 'float' )
                    {
                    // InternalMobile.g:8140:3: (enumLiteral_4= 'float' )
                    // InternalMobile.g:8141:4: enumLiteral_4= 'float'
                    {
                    enumLiteral_4=(Token)match(input,162,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getFLOATEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_4, grammarAccess.getDatatypesAccess().getFLOATEnumLiteralDeclaration_4());
                      			
                    }

                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:8148:3: (enumLiteral_5= 'date' )
                    {
                    // InternalMobile.g:8148:3: (enumLiteral_5= 'date' )
                    // InternalMobile.g:8149:4: enumLiteral_5= 'date'
                    {
                    enumLiteral_5=(Token)match(input,163,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getDATEEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_5, grammarAccess.getDatatypesAccess().getDATEEnumLiteralDeclaration_5());
                      			
                    }

                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:8156:3: (enumLiteral_6= 'image' )
                    {
                    // InternalMobile.g:8156:3: (enumLiteral_6= 'image' )
                    // InternalMobile.g:8157:4: enumLiteral_6= 'image'
                    {
                    enumLiteral_6=(Token)match(input,69,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getIMAGEEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_6, grammarAccess.getDatatypesAccess().getIMAGEEnumLiteralDeclaration_6());
                      			
                    }

                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:8164:3: (enumLiteral_7= 'file' )
                    {
                    // InternalMobile.g:8164:3: (enumLiteral_7= 'file' )
                    // InternalMobile.g:8165:4: enumLiteral_7= 'file'
                    {
                    enumLiteral_7=(Token)match(input,164,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getFILEEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_7, grammarAccess.getDatatypesAccess().getFILEEnumLiteralDeclaration_7());
                      			
                    }

                    }


                    }
                    break;
                case 9 :
                    // InternalMobile.g:8172:3: (enumLiteral_8= 'void' )
                    {
                    // InternalMobile.g:8172:3: (enumLiteral_8= 'void' )
                    // InternalMobile.g:8173:4: enumLiteral_8= 'void'
                    {
                    enumLiteral_8=(Token)match(input,165,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getDatatypesAccess().getVOIDEnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_8, grammarAccess.getDatatypesAccess().getVOIDEnumLiteralDeclaration_8());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDatatypes"


    // $ANTLR start "ruleOCLFunction"
    // InternalMobile.g:8183:1: ruleOCLFunction returns [Enumerator current=null] : ( (enumLiteral_0= 'pow' ) | (enumLiteral_1= 'gcd' ) | (enumLiteral_2= 'at' ) | (enumLiteral_3= 'union' ) | (enumLiteral_4= 'intersection' ) | (enumLiteral_5= 'includes' ) | (enumLiteral_6= 'excludes' ) | (enumLiteral_7= 'including' ) | (enumLiteral_8= 'excluding' ) | (enumLiteral_9= 'apply' ) | (enumLiteral_10= 'oclIsTypeOf' ) | (enumLiteral_11= 'oclIsKindOf' ) | (enumLiteral_12= 'collect' ) | (enumLiteral_13= 'select' ) | (enumLiteral_14= 'reject' ) | (enumLiteral_15= 'forAll' ) | (enumLiteral_16= 'exists' ) | (enumLiteral_17= 'exists1' ) | (enumLiteral_18= 'one' ) ) ;
    public final Enumerator ruleOCLFunction() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;
        Token enumLiteral_9=null;
        Token enumLiteral_10=null;
        Token enumLiteral_11=null;
        Token enumLiteral_12=null;
        Token enumLiteral_13=null;
        Token enumLiteral_14=null;
        Token enumLiteral_15=null;
        Token enumLiteral_16=null;
        Token enumLiteral_17=null;
        Token enumLiteral_18=null;


        	enterRule();

        try {
            // InternalMobile.g:8189:2: ( ( (enumLiteral_0= 'pow' ) | (enumLiteral_1= 'gcd' ) | (enumLiteral_2= 'at' ) | (enumLiteral_3= 'union' ) | (enumLiteral_4= 'intersection' ) | (enumLiteral_5= 'includes' ) | (enumLiteral_6= 'excludes' ) | (enumLiteral_7= 'including' ) | (enumLiteral_8= 'excluding' ) | (enumLiteral_9= 'apply' ) | (enumLiteral_10= 'oclIsTypeOf' ) | (enumLiteral_11= 'oclIsKindOf' ) | (enumLiteral_12= 'collect' ) | (enumLiteral_13= 'select' ) | (enumLiteral_14= 'reject' ) | (enumLiteral_15= 'forAll' ) | (enumLiteral_16= 'exists' ) | (enumLiteral_17= 'exists1' ) | (enumLiteral_18= 'one' ) ) )
            // InternalMobile.g:8190:2: ( (enumLiteral_0= 'pow' ) | (enumLiteral_1= 'gcd' ) | (enumLiteral_2= 'at' ) | (enumLiteral_3= 'union' ) | (enumLiteral_4= 'intersection' ) | (enumLiteral_5= 'includes' ) | (enumLiteral_6= 'excludes' ) | (enumLiteral_7= 'including' ) | (enumLiteral_8= 'excluding' ) | (enumLiteral_9= 'apply' ) | (enumLiteral_10= 'oclIsTypeOf' ) | (enumLiteral_11= 'oclIsKindOf' ) | (enumLiteral_12= 'collect' ) | (enumLiteral_13= 'select' ) | (enumLiteral_14= 'reject' ) | (enumLiteral_15= 'forAll' ) | (enumLiteral_16= 'exists' ) | (enumLiteral_17= 'exists1' ) | (enumLiteral_18= 'one' ) )
            {
            // InternalMobile.g:8190:2: ( (enumLiteral_0= 'pow' ) | (enumLiteral_1= 'gcd' ) | (enumLiteral_2= 'at' ) | (enumLiteral_3= 'union' ) | (enumLiteral_4= 'intersection' ) | (enumLiteral_5= 'includes' ) | (enumLiteral_6= 'excludes' ) | (enumLiteral_7= 'including' ) | (enumLiteral_8= 'excluding' ) | (enumLiteral_9= 'apply' ) | (enumLiteral_10= 'oclIsTypeOf' ) | (enumLiteral_11= 'oclIsKindOf' ) | (enumLiteral_12= 'collect' ) | (enumLiteral_13= 'select' ) | (enumLiteral_14= 'reject' ) | (enumLiteral_15= 'forAll' ) | (enumLiteral_16= 'exists' ) | (enumLiteral_17= 'exists1' ) | (enumLiteral_18= 'one' ) )
            int alt131=19;
            switch ( input.LA(1) ) {
            case 166:
                {
                alt131=1;
                }
                break;
            case 167:
                {
                alt131=2;
                }
                break;
            case 168:
                {
                alt131=3;
                }
                break;
            case 169:
                {
                alt131=4;
                }
                break;
            case 170:
                {
                alt131=5;
                }
                break;
            case 171:
                {
                alt131=6;
                }
                break;
            case 172:
                {
                alt131=7;
                }
                break;
            case 173:
                {
                alt131=8;
                }
                break;
            case 174:
                {
                alt131=9;
                }
                break;
            case 175:
                {
                alt131=10;
                }
                break;
            case 176:
                {
                alt131=11;
                }
                break;
            case 177:
                {
                alt131=12;
                }
                break;
            case 178:
                {
                alt131=13;
                }
                break;
            case 179:
                {
                alt131=14;
                }
                break;
            case 180:
                {
                alt131=15;
                }
                break;
            case 181:
                {
                alt131=16;
                }
                break;
            case 182:
                {
                alt131=17;
                }
                break;
            case 183:
                {
                alt131=18;
                }
                break;
            case 184:
                {
                alt131=19;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 131, 0, input);

                throw nvae;
            }

            switch (alt131) {
                case 1 :
                    // InternalMobile.g:8191:3: (enumLiteral_0= 'pow' )
                    {
                    // InternalMobile.g:8191:3: (enumLiteral_0= 'pow' )
                    // InternalMobile.g:8192:4: enumLiteral_0= 'pow'
                    {
                    enumLiteral_0=(Token)match(input,166,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getPOWEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getOCLFunctionAccess().getPOWEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8199:3: (enumLiteral_1= 'gcd' )
                    {
                    // InternalMobile.g:8199:3: (enumLiteral_1= 'gcd' )
                    // InternalMobile.g:8200:4: enumLiteral_1= 'gcd'
                    {
                    enumLiteral_1=(Token)match(input,167,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getGCDEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getOCLFunctionAccess().getGCDEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:8207:3: (enumLiteral_2= 'at' )
                    {
                    // InternalMobile.g:8207:3: (enumLiteral_2= 'at' )
                    // InternalMobile.g:8208:4: enumLiteral_2= 'at'
                    {
                    enumLiteral_2=(Token)match(input,168,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getATEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_2, grammarAccess.getOCLFunctionAccess().getATEnumLiteralDeclaration_2());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:8215:3: (enumLiteral_3= 'union' )
                    {
                    // InternalMobile.g:8215:3: (enumLiteral_3= 'union' )
                    // InternalMobile.g:8216:4: enumLiteral_3= 'union'
                    {
                    enumLiteral_3=(Token)match(input,169,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getUNIONEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_3, grammarAccess.getOCLFunctionAccess().getUNIONEnumLiteralDeclaration_3());
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:8223:3: (enumLiteral_4= 'intersection' )
                    {
                    // InternalMobile.g:8223:3: (enumLiteral_4= 'intersection' )
                    // InternalMobile.g:8224:4: enumLiteral_4= 'intersection'
                    {
                    enumLiteral_4=(Token)match(input,170,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getINTERSECTIONEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_4, grammarAccess.getOCLFunctionAccess().getINTERSECTIONEnumLiteralDeclaration_4());
                      			
                    }

                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:8231:3: (enumLiteral_5= 'includes' )
                    {
                    // InternalMobile.g:8231:3: (enumLiteral_5= 'includes' )
                    // InternalMobile.g:8232:4: enumLiteral_5= 'includes'
                    {
                    enumLiteral_5=(Token)match(input,171,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getINCLUDESEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_5, grammarAccess.getOCLFunctionAccess().getINCLUDESEnumLiteralDeclaration_5());
                      			
                    }

                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:8239:3: (enumLiteral_6= 'excludes' )
                    {
                    // InternalMobile.g:8239:3: (enumLiteral_6= 'excludes' )
                    // InternalMobile.g:8240:4: enumLiteral_6= 'excludes'
                    {
                    enumLiteral_6=(Token)match(input,172,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getEXCLUDESEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_6, grammarAccess.getOCLFunctionAccess().getEXCLUDESEnumLiteralDeclaration_6());
                      			
                    }

                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:8247:3: (enumLiteral_7= 'including' )
                    {
                    // InternalMobile.g:8247:3: (enumLiteral_7= 'including' )
                    // InternalMobile.g:8248:4: enumLiteral_7= 'including'
                    {
                    enumLiteral_7=(Token)match(input,173,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getINCLUDINGEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_7, grammarAccess.getOCLFunctionAccess().getINCLUDINGEnumLiteralDeclaration_7());
                      			
                    }

                    }


                    }
                    break;
                case 9 :
                    // InternalMobile.g:8255:3: (enumLiteral_8= 'excluding' )
                    {
                    // InternalMobile.g:8255:3: (enumLiteral_8= 'excluding' )
                    // InternalMobile.g:8256:4: enumLiteral_8= 'excluding'
                    {
                    enumLiteral_8=(Token)match(input,174,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getEXCLUDINGEnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_8, grammarAccess.getOCLFunctionAccess().getEXCLUDINGEnumLiteralDeclaration_8());
                      			
                    }

                    }


                    }
                    break;
                case 10 :
                    // InternalMobile.g:8263:3: (enumLiteral_9= 'apply' )
                    {
                    // InternalMobile.g:8263:3: (enumLiteral_9= 'apply' )
                    // InternalMobile.g:8264:4: enumLiteral_9= 'apply'
                    {
                    enumLiteral_9=(Token)match(input,175,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getAPPLYEnumLiteralDeclaration_9().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_9, grammarAccess.getOCLFunctionAccess().getAPPLYEnumLiteralDeclaration_9());
                      			
                    }

                    }


                    }
                    break;
                case 11 :
                    // InternalMobile.g:8271:3: (enumLiteral_10= 'oclIsTypeOf' )
                    {
                    // InternalMobile.g:8271:3: (enumLiteral_10= 'oclIsTypeOf' )
                    // InternalMobile.g:8272:4: enumLiteral_10= 'oclIsTypeOf'
                    {
                    enumLiteral_10=(Token)match(input,176,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getOCLISTYPEOFEnumLiteralDeclaration_10().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_10, grammarAccess.getOCLFunctionAccess().getOCLISTYPEOFEnumLiteralDeclaration_10());
                      			
                    }

                    }


                    }
                    break;
                case 12 :
                    // InternalMobile.g:8279:3: (enumLiteral_11= 'oclIsKindOf' )
                    {
                    // InternalMobile.g:8279:3: (enumLiteral_11= 'oclIsKindOf' )
                    // InternalMobile.g:8280:4: enumLiteral_11= 'oclIsKindOf'
                    {
                    enumLiteral_11=(Token)match(input,177,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getOCLISKINDOFEnumLiteralDeclaration_11().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_11, grammarAccess.getOCLFunctionAccess().getOCLISKINDOFEnumLiteralDeclaration_11());
                      			
                    }

                    }


                    }
                    break;
                case 13 :
                    // InternalMobile.g:8287:3: (enumLiteral_12= 'collect' )
                    {
                    // InternalMobile.g:8287:3: (enumLiteral_12= 'collect' )
                    // InternalMobile.g:8288:4: enumLiteral_12= 'collect'
                    {
                    enumLiteral_12=(Token)match(input,178,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getCOLLECTEnumLiteralDeclaration_12().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_12, grammarAccess.getOCLFunctionAccess().getCOLLECTEnumLiteralDeclaration_12());
                      			
                    }

                    }


                    }
                    break;
                case 14 :
                    // InternalMobile.g:8295:3: (enumLiteral_13= 'select' )
                    {
                    // InternalMobile.g:8295:3: (enumLiteral_13= 'select' )
                    // InternalMobile.g:8296:4: enumLiteral_13= 'select'
                    {
                    enumLiteral_13=(Token)match(input,179,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getSELECTEnumLiteralDeclaration_13().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_13, grammarAccess.getOCLFunctionAccess().getSELECTEnumLiteralDeclaration_13());
                      			
                    }

                    }


                    }
                    break;
                case 15 :
                    // InternalMobile.g:8303:3: (enumLiteral_14= 'reject' )
                    {
                    // InternalMobile.g:8303:3: (enumLiteral_14= 'reject' )
                    // InternalMobile.g:8304:4: enumLiteral_14= 'reject'
                    {
                    enumLiteral_14=(Token)match(input,180,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getREJECTEnumLiteralDeclaration_14().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_14, grammarAccess.getOCLFunctionAccess().getREJECTEnumLiteralDeclaration_14());
                      			
                    }

                    }


                    }
                    break;
                case 16 :
                    // InternalMobile.g:8311:3: (enumLiteral_15= 'forAll' )
                    {
                    // InternalMobile.g:8311:3: (enumLiteral_15= 'forAll' )
                    // InternalMobile.g:8312:4: enumLiteral_15= 'forAll'
                    {
                    enumLiteral_15=(Token)match(input,181,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getFORALLEnumLiteralDeclaration_15().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_15, grammarAccess.getOCLFunctionAccess().getFORALLEnumLiteralDeclaration_15());
                      			
                    }

                    }


                    }
                    break;
                case 17 :
                    // InternalMobile.g:8319:3: (enumLiteral_16= 'exists' )
                    {
                    // InternalMobile.g:8319:3: (enumLiteral_16= 'exists' )
                    // InternalMobile.g:8320:4: enumLiteral_16= 'exists'
                    {
                    enumLiteral_16=(Token)match(input,182,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getEXISTSEnumLiteralDeclaration_16().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_16, grammarAccess.getOCLFunctionAccess().getEXISTSEnumLiteralDeclaration_16());
                      			
                    }

                    }


                    }
                    break;
                case 18 :
                    // InternalMobile.g:8327:3: (enumLiteral_17= 'exists1' )
                    {
                    // InternalMobile.g:8327:3: (enumLiteral_17= 'exists1' )
                    // InternalMobile.g:8328:4: enumLiteral_17= 'exists1'
                    {
                    enumLiteral_17=(Token)match(input,183,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getEXISTS1EnumLiteralDeclaration_17().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_17, grammarAccess.getOCLFunctionAccess().getEXISTS1EnumLiteralDeclaration_17());
                      			
                    }

                    }


                    }
                    break;
                case 19 :
                    // InternalMobile.g:8335:3: (enumLiteral_18= 'one' )
                    {
                    // InternalMobile.g:8335:3: (enumLiteral_18= 'one' )
                    // InternalMobile.g:8336:4: enumLiteral_18= 'one'
                    {
                    enumLiteral_18=(Token)match(input,184,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunctionAccess().getONEEnumLiteralDeclaration_18().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_18, grammarAccess.getOCLFunctionAccess().getONEEnumLiteralDeclaration_18());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOCLFunction"


    // $ANTLR start "ruleOCLFun"
    // InternalMobile.g:8346:1: ruleOCLFun returns [Enumerator current=null] : ( (enumLiteral_0= 'size()' ) | (enumLiteral_1= 'isEmpty()' ) | (enumLiteral_2= 'notEmpty()' ) | (enumLiteral_3= 'any()' ) | (enumLiteral_4= 'log()' ) | (enumLiteral_5= 'exp()' ) | (enumLiteral_6= 'sin()' ) | (enumLiteral_7= 'cos()' ) | (enumLiteral_8= 'tan()' ) | (enumLiteral_9= 'asin()' ) | (enumLiteral_10= 'acos()' ) | (enumLiteral_11= 'atan()' ) | (enumLiteral_12= 'log10()' ) | (enumLiteral_13= 'first()' ) | (enumLiteral_14= 'last()' ) | (enumLiteral_15= 'front()' ) | (enumLiteral_16= 'tail()' ) | (enumLiteral_17= 'cosh()' ) | (enumLiteral_18= 'tanh()' ) | (enumLiteral_19= 'sinh()' ) | (enumLiteral_20= 'floor()' ) | (enumLiteral_21= 'ceil()' ) | (enumLiteral_22= 'round()' ) | (enumLiteral_23= 'abs()' ) | (enumLiteral_24= 'oclType()' ) | (enumLiteral_25= 'oclIsUndefined()' ) | (enumLiteral_26= 'oclIsInvalid()' ) | (enumLiteral_27= 'sum()' ) | (enumLiteral_28= 'prd()' ) | (enumLiteral_29= 'max()' ) | (enumLiteral_30= 'min()' ) | (enumLiteral_31= 'sqrt()' ) | (enumLiteral_32= 'cbrt()' ) | (enumLiteral_33= 'sqr()' ) ) ;
    public final Enumerator ruleOCLFun() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;
        Token enumLiteral_9=null;
        Token enumLiteral_10=null;
        Token enumLiteral_11=null;
        Token enumLiteral_12=null;
        Token enumLiteral_13=null;
        Token enumLiteral_14=null;
        Token enumLiteral_15=null;
        Token enumLiteral_16=null;
        Token enumLiteral_17=null;
        Token enumLiteral_18=null;
        Token enumLiteral_19=null;
        Token enumLiteral_20=null;
        Token enumLiteral_21=null;
        Token enumLiteral_22=null;
        Token enumLiteral_23=null;
        Token enumLiteral_24=null;
        Token enumLiteral_25=null;
        Token enumLiteral_26=null;
        Token enumLiteral_27=null;
        Token enumLiteral_28=null;
        Token enumLiteral_29=null;
        Token enumLiteral_30=null;
        Token enumLiteral_31=null;
        Token enumLiteral_32=null;
        Token enumLiteral_33=null;


        	enterRule();

        try {
            // InternalMobile.g:8352:2: ( ( (enumLiteral_0= 'size()' ) | (enumLiteral_1= 'isEmpty()' ) | (enumLiteral_2= 'notEmpty()' ) | (enumLiteral_3= 'any()' ) | (enumLiteral_4= 'log()' ) | (enumLiteral_5= 'exp()' ) | (enumLiteral_6= 'sin()' ) | (enumLiteral_7= 'cos()' ) | (enumLiteral_8= 'tan()' ) | (enumLiteral_9= 'asin()' ) | (enumLiteral_10= 'acos()' ) | (enumLiteral_11= 'atan()' ) | (enumLiteral_12= 'log10()' ) | (enumLiteral_13= 'first()' ) | (enumLiteral_14= 'last()' ) | (enumLiteral_15= 'front()' ) | (enumLiteral_16= 'tail()' ) | (enumLiteral_17= 'cosh()' ) | (enumLiteral_18= 'tanh()' ) | (enumLiteral_19= 'sinh()' ) | (enumLiteral_20= 'floor()' ) | (enumLiteral_21= 'ceil()' ) | (enumLiteral_22= 'round()' ) | (enumLiteral_23= 'abs()' ) | (enumLiteral_24= 'oclType()' ) | (enumLiteral_25= 'oclIsUndefined()' ) | (enumLiteral_26= 'oclIsInvalid()' ) | (enumLiteral_27= 'sum()' ) | (enumLiteral_28= 'prd()' ) | (enumLiteral_29= 'max()' ) | (enumLiteral_30= 'min()' ) | (enumLiteral_31= 'sqrt()' ) | (enumLiteral_32= 'cbrt()' ) | (enumLiteral_33= 'sqr()' ) ) )
            // InternalMobile.g:8353:2: ( (enumLiteral_0= 'size()' ) | (enumLiteral_1= 'isEmpty()' ) | (enumLiteral_2= 'notEmpty()' ) | (enumLiteral_3= 'any()' ) | (enumLiteral_4= 'log()' ) | (enumLiteral_5= 'exp()' ) | (enumLiteral_6= 'sin()' ) | (enumLiteral_7= 'cos()' ) | (enumLiteral_8= 'tan()' ) | (enumLiteral_9= 'asin()' ) | (enumLiteral_10= 'acos()' ) | (enumLiteral_11= 'atan()' ) | (enumLiteral_12= 'log10()' ) | (enumLiteral_13= 'first()' ) | (enumLiteral_14= 'last()' ) | (enumLiteral_15= 'front()' ) | (enumLiteral_16= 'tail()' ) | (enumLiteral_17= 'cosh()' ) | (enumLiteral_18= 'tanh()' ) | (enumLiteral_19= 'sinh()' ) | (enumLiteral_20= 'floor()' ) | (enumLiteral_21= 'ceil()' ) | (enumLiteral_22= 'round()' ) | (enumLiteral_23= 'abs()' ) | (enumLiteral_24= 'oclType()' ) | (enumLiteral_25= 'oclIsUndefined()' ) | (enumLiteral_26= 'oclIsInvalid()' ) | (enumLiteral_27= 'sum()' ) | (enumLiteral_28= 'prd()' ) | (enumLiteral_29= 'max()' ) | (enumLiteral_30= 'min()' ) | (enumLiteral_31= 'sqrt()' ) | (enumLiteral_32= 'cbrt()' ) | (enumLiteral_33= 'sqr()' ) )
            {
            // InternalMobile.g:8353:2: ( (enumLiteral_0= 'size()' ) | (enumLiteral_1= 'isEmpty()' ) | (enumLiteral_2= 'notEmpty()' ) | (enumLiteral_3= 'any()' ) | (enumLiteral_4= 'log()' ) | (enumLiteral_5= 'exp()' ) | (enumLiteral_6= 'sin()' ) | (enumLiteral_7= 'cos()' ) | (enumLiteral_8= 'tan()' ) | (enumLiteral_9= 'asin()' ) | (enumLiteral_10= 'acos()' ) | (enumLiteral_11= 'atan()' ) | (enumLiteral_12= 'log10()' ) | (enumLiteral_13= 'first()' ) | (enumLiteral_14= 'last()' ) | (enumLiteral_15= 'front()' ) | (enumLiteral_16= 'tail()' ) | (enumLiteral_17= 'cosh()' ) | (enumLiteral_18= 'tanh()' ) | (enumLiteral_19= 'sinh()' ) | (enumLiteral_20= 'floor()' ) | (enumLiteral_21= 'ceil()' ) | (enumLiteral_22= 'round()' ) | (enumLiteral_23= 'abs()' ) | (enumLiteral_24= 'oclType()' ) | (enumLiteral_25= 'oclIsUndefined()' ) | (enumLiteral_26= 'oclIsInvalid()' ) | (enumLiteral_27= 'sum()' ) | (enumLiteral_28= 'prd()' ) | (enumLiteral_29= 'max()' ) | (enumLiteral_30= 'min()' ) | (enumLiteral_31= 'sqrt()' ) | (enumLiteral_32= 'cbrt()' ) | (enumLiteral_33= 'sqr()' ) )
            int alt132=34;
            switch ( input.LA(1) ) {
            case 185:
                {
                alt132=1;
                }
                break;
            case 186:
                {
                alt132=2;
                }
                break;
            case 187:
                {
                alt132=3;
                }
                break;
            case 188:
                {
                alt132=4;
                }
                break;
            case 189:
                {
                alt132=5;
                }
                break;
            case 190:
                {
                alt132=6;
                }
                break;
            case 191:
                {
                alt132=7;
                }
                break;
            case 192:
                {
                alt132=8;
                }
                break;
            case 193:
                {
                alt132=9;
                }
                break;
            case 194:
                {
                alt132=10;
                }
                break;
            case 195:
                {
                alt132=11;
                }
                break;
            case 196:
                {
                alt132=12;
                }
                break;
            case 197:
                {
                alt132=13;
                }
                break;
            case 198:
                {
                alt132=14;
                }
                break;
            case 199:
                {
                alt132=15;
                }
                break;
            case 200:
                {
                alt132=16;
                }
                break;
            case 201:
                {
                alt132=17;
                }
                break;
            case 202:
                {
                alt132=18;
                }
                break;
            case 203:
                {
                alt132=19;
                }
                break;
            case 204:
                {
                alt132=20;
                }
                break;
            case 205:
                {
                alt132=21;
                }
                break;
            case 206:
                {
                alt132=22;
                }
                break;
            case 207:
                {
                alt132=23;
                }
                break;
            case 208:
                {
                alt132=24;
                }
                break;
            case 209:
                {
                alt132=25;
                }
                break;
            case 210:
                {
                alt132=26;
                }
                break;
            case 211:
                {
                alt132=27;
                }
                break;
            case 212:
                {
                alt132=28;
                }
                break;
            case 213:
                {
                alt132=29;
                }
                break;
            case 214:
                {
                alt132=30;
                }
                break;
            case 215:
                {
                alt132=31;
                }
                break;
            case 216:
                {
                alt132=32;
                }
                break;
            case 217:
                {
                alt132=33;
                }
                break;
            case 218:
                {
                alt132=34;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 132, 0, input);

                throw nvae;
            }

            switch (alt132) {
                case 1 :
                    // InternalMobile.g:8354:3: (enumLiteral_0= 'size()' )
                    {
                    // InternalMobile.g:8354:3: (enumLiteral_0= 'size()' )
                    // InternalMobile.g:8355:4: enumLiteral_0= 'size()'
                    {
                    enumLiteral_0=(Token)match(input,185,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getSIZEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getOCLFunAccess().getSIZEEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8362:3: (enumLiteral_1= 'isEmpty()' )
                    {
                    // InternalMobile.g:8362:3: (enumLiteral_1= 'isEmpty()' )
                    // InternalMobile.g:8363:4: enumLiteral_1= 'isEmpty()'
                    {
                    enumLiteral_1=(Token)match(input,186,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getISEMPTYEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getOCLFunAccess().getISEMPTYEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:8370:3: (enumLiteral_2= 'notEmpty()' )
                    {
                    // InternalMobile.g:8370:3: (enumLiteral_2= 'notEmpty()' )
                    // InternalMobile.g:8371:4: enumLiteral_2= 'notEmpty()'
                    {
                    enumLiteral_2=(Token)match(input,187,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getNOTEMPTYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_2, grammarAccess.getOCLFunAccess().getNOTEMPTYEnumLiteralDeclaration_2());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:8378:3: (enumLiteral_3= 'any()' )
                    {
                    // InternalMobile.g:8378:3: (enumLiteral_3= 'any()' )
                    // InternalMobile.g:8379:4: enumLiteral_3= 'any()'
                    {
                    enumLiteral_3=(Token)match(input,188,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getANYEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_3, grammarAccess.getOCLFunAccess().getANYEnumLiteralDeclaration_3());
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:8386:3: (enumLiteral_4= 'log()' )
                    {
                    // InternalMobile.g:8386:3: (enumLiteral_4= 'log()' )
                    // InternalMobile.g:8387:4: enumLiteral_4= 'log()'
                    {
                    enumLiteral_4=(Token)match(input,189,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getLOGEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_4, grammarAccess.getOCLFunAccess().getLOGEnumLiteralDeclaration_4());
                      			
                    }

                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:8394:3: (enumLiteral_5= 'exp()' )
                    {
                    // InternalMobile.g:8394:3: (enumLiteral_5= 'exp()' )
                    // InternalMobile.g:8395:4: enumLiteral_5= 'exp()'
                    {
                    enumLiteral_5=(Token)match(input,190,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getEXPEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_5, grammarAccess.getOCLFunAccess().getEXPEnumLiteralDeclaration_5());
                      			
                    }

                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:8402:3: (enumLiteral_6= 'sin()' )
                    {
                    // InternalMobile.g:8402:3: (enumLiteral_6= 'sin()' )
                    // InternalMobile.g:8403:4: enumLiteral_6= 'sin()'
                    {
                    enumLiteral_6=(Token)match(input,191,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getSINEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_6, grammarAccess.getOCLFunAccess().getSINEnumLiteralDeclaration_6());
                      			
                    }

                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:8410:3: (enumLiteral_7= 'cos()' )
                    {
                    // InternalMobile.g:8410:3: (enumLiteral_7= 'cos()' )
                    // InternalMobile.g:8411:4: enumLiteral_7= 'cos()'
                    {
                    enumLiteral_7=(Token)match(input,192,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getCOSEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_7, grammarAccess.getOCLFunAccess().getCOSEnumLiteralDeclaration_7());
                      			
                    }

                    }


                    }
                    break;
                case 9 :
                    // InternalMobile.g:8418:3: (enumLiteral_8= 'tan()' )
                    {
                    // InternalMobile.g:8418:3: (enumLiteral_8= 'tan()' )
                    // InternalMobile.g:8419:4: enumLiteral_8= 'tan()'
                    {
                    enumLiteral_8=(Token)match(input,193,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getTANEnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_8, grammarAccess.getOCLFunAccess().getTANEnumLiteralDeclaration_8());
                      			
                    }

                    }


                    }
                    break;
                case 10 :
                    // InternalMobile.g:8426:3: (enumLiteral_9= 'asin()' )
                    {
                    // InternalMobile.g:8426:3: (enumLiteral_9= 'asin()' )
                    // InternalMobile.g:8427:4: enumLiteral_9= 'asin()'
                    {
                    enumLiteral_9=(Token)match(input,194,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getASINEnumLiteralDeclaration_9().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_9, grammarAccess.getOCLFunAccess().getASINEnumLiteralDeclaration_9());
                      			
                    }

                    }


                    }
                    break;
                case 11 :
                    // InternalMobile.g:8434:3: (enumLiteral_10= 'acos()' )
                    {
                    // InternalMobile.g:8434:3: (enumLiteral_10= 'acos()' )
                    // InternalMobile.g:8435:4: enumLiteral_10= 'acos()'
                    {
                    enumLiteral_10=(Token)match(input,195,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getACOSEnumLiteralDeclaration_10().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_10, grammarAccess.getOCLFunAccess().getACOSEnumLiteralDeclaration_10());
                      			
                    }

                    }


                    }
                    break;
                case 12 :
                    // InternalMobile.g:8442:3: (enumLiteral_11= 'atan()' )
                    {
                    // InternalMobile.g:8442:3: (enumLiteral_11= 'atan()' )
                    // InternalMobile.g:8443:4: enumLiteral_11= 'atan()'
                    {
                    enumLiteral_11=(Token)match(input,196,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getATANEnumLiteralDeclaration_11().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_11, grammarAccess.getOCLFunAccess().getATANEnumLiteralDeclaration_11());
                      			
                    }

                    }


                    }
                    break;
                case 13 :
                    // InternalMobile.g:8450:3: (enumLiteral_12= 'log10()' )
                    {
                    // InternalMobile.g:8450:3: (enumLiteral_12= 'log10()' )
                    // InternalMobile.g:8451:4: enumLiteral_12= 'log10()'
                    {
                    enumLiteral_12=(Token)match(input,197,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getLOG10EnumLiteralDeclaration_12().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_12, grammarAccess.getOCLFunAccess().getLOG10EnumLiteralDeclaration_12());
                      			
                    }

                    }


                    }
                    break;
                case 14 :
                    // InternalMobile.g:8458:3: (enumLiteral_13= 'first()' )
                    {
                    // InternalMobile.g:8458:3: (enumLiteral_13= 'first()' )
                    // InternalMobile.g:8459:4: enumLiteral_13= 'first()'
                    {
                    enumLiteral_13=(Token)match(input,198,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getFIRSTEnumLiteralDeclaration_13().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_13, grammarAccess.getOCLFunAccess().getFIRSTEnumLiteralDeclaration_13());
                      			
                    }

                    }


                    }
                    break;
                case 15 :
                    // InternalMobile.g:8466:3: (enumLiteral_14= 'last()' )
                    {
                    // InternalMobile.g:8466:3: (enumLiteral_14= 'last()' )
                    // InternalMobile.g:8467:4: enumLiteral_14= 'last()'
                    {
                    enumLiteral_14=(Token)match(input,199,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getLASTEnumLiteralDeclaration_14().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_14, grammarAccess.getOCLFunAccess().getLASTEnumLiteralDeclaration_14());
                      			
                    }

                    }


                    }
                    break;
                case 16 :
                    // InternalMobile.g:8474:3: (enumLiteral_15= 'front()' )
                    {
                    // InternalMobile.g:8474:3: (enumLiteral_15= 'front()' )
                    // InternalMobile.g:8475:4: enumLiteral_15= 'front()'
                    {
                    enumLiteral_15=(Token)match(input,200,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getFRONTEnumLiteralDeclaration_15().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_15, grammarAccess.getOCLFunAccess().getFRONTEnumLiteralDeclaration_15());
                      			
                    }

                    }


                    }
                    break;
                case 17 :
                    // InternalMobile.g:8482:3: (enumLiteral_16= 'tail()' )
                    {
                    // InternalMobile.g:8482:3: (enumLiteral_16= 'tail()' )
                    // InternalMobile.g:8483:4: enumLiteral_16= 'tail()'
                    {
                    enumLiteral_16=(Token)match(input,201,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getTAILEnumLiteralDeclaration_16().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_16, grammarAccess.getOCLFunAccess().getTAILEnumLiteralDeclaration_16());
                      			
                    }

                    }


                    }
                    break;
                case 18 :
                    // InternalMobile.g:8490:3: (enumLiteral_17= 'cosh()' )
                    {
                    // InternalMobile.g:8490:3: (enumLiteral_17= 'cosh()' )
                    // InternalMobile.g:8491:4: enumLiteral_17= 'cosh()'
                    {
                    enumLiteral_17=(Token)match(input,202,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getCOSHEnumLiteralDeclaration_17().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_17, grammarAccess.getOCLFunAccess().getCOSHEnumLiteralDeclaration_17());
                      			
                    }

                    }


                    }
                    break;
                case 19 :
                    // InternalMobile.g:8498:3: (enumLiteral_18= 'tanh()' )
                    {
                    // InternalMobile.g:8498:3: (enumLiteral_18= 'tanh()' )
                    // InternalMobile.g:8499:4: enumLiteral_18= 'tanh()'
                    {
                    enumLiteral_18=(Token)match(input,203,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getTANHEnumLiteralDeclaration_18().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_18, grammarAccess.getOCLFunAccess().getTANHEnumLiteralDeclaration_18());
                      			
                    }

                    }


                    }
                    break;
                case 20 :
                    // InternalMobile.g:8506:3: (enumLiteral_19= 'sinh()' )
                    {
                    // InternalMobile.g:8506:3: (enumLiteral_19= 'sinh()' )
                    // InternalMobile.g:8507:4: enumLiteral_19= 'sinh()'
                    {
                    enumLiteral_19=(Token)match(input,204,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getSINHEnumLiteralDeclaration_19().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_19, grammarAccess.getOCLFunAccess().getSINHEnumLiteralDeclaration_19());
                      			
                    }

                    }


                    }
                    break;
                case 21 :
                    // InternalMobile.g:8514:3: (enumLiteral_20= 'floor()' )
                    {
                    // InternalMobile.g:8514:3: (enumLiteral_20= 'floor()' )
                    // InternalMobile.g:8515:4: enumLiteral_20= 'floor()'
                    {
                    enumLiteral_20=(Token)match(input,205,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getFLOOREnumLiteralDeclaration_20().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_20, grammarAccess.getOCLFunAccess().getFLOOREnumLiteralDeclaration_20());
                      			
                    }

                    }


                    }
                    break;
                case 22 :
                    // InternalMobile.g:8522:3: (enumLiteral_21= 'ceil()' )
                    {
                    // InternalMobile.g:8522:3: (enumLiteral_21= 'ceil()' )
                    // InternalMobile.g:8523:4: enumLiteral_21= 'ceil()'
                    {
                    enumLiteral_21=(Token)match(input,206,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getCEILEnumLiteralDeclaration_21().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_21, grammarAccess.getOCLFunAccess().getCEILEnumLiteralDeclaration_21());
                      			
                    }

                    }


                    }
                    break;
                case 23 :
                    // InternalMobile.g:8530:3: (enumLiteral_22= 'round()' )
                    {
                    // InternalMobile.g:8530:3: (enumLiteral_22= 'round()' )
                    // InternalMobile.g:8531:4: enumLiteral_22= 'round()'
                    {
                    enumLiteral_22=(Token)match(input,207,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getROUNDEnumLiteralDeclaration_22().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_22, grammarAccess.getOCLFunAccess().getROUNDEnumLiteralDeclaration_22());
                      			
                    }

                    }


                    }
                    break;
                case 24 :
                    // InternalMobile.g:8538:3: (enumLiteral_23= 'abs()' )
                    {
                    // InternalMobile.g:8538:3: (enumLiteral_23= 'abs()' )
                    // InternalMobile.g:8539:4: enumLiteral_23= 'abs()'
                    {
                    enumLiteral_23=(Token)match(input,208,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getABSEnumLiteralDeclaration_23().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_23, grammarAccess.getOCLFunAccess().getABSEnumLiteralDeclaration_23());
                      			
                    }

                    }


                    }
                    break;
                case 25 :
                    // InternalMobile.g:8546:3: (enumLiteral_24= 'oclType()' )
                    {
                    // InternalMobile.g:8546:3: (enumLiteral_24= 'oclType()' )
                    // InternalMobile.g:8547:4: enumLiteral_24= 'oclType()'
                    {
                    enumLiteral_24=(Token)match(input,209,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getOCLTYPEEnumLiteralDeclaration_24().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_24, grammarAccess.getOCLFunAccess().getOCLTYPEEnumLiteralDeclaration_24());
                      			
                    }

                    }


                    }
                    break;
                case 26 :
                    // InternalMobile.g:8554:3: (enumLiteral_25= 'oclIsUndefined()' )
                    {
                    // InternalMobile.g:8554:3: (enumLiteral_25= 'oclIsUndefined()' )
                    // InternalMobile.g:8555:4: enumLiteral_25= 'oclIsUndefined()'
                    {
                    enumLiteral_25=(Token)match(input,210,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getOCLISUNDEFINEDEnumLiteralDeclaration_25().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_25, grammarAccess.getOCLFunAccess().getOCLISUNDEFINEDEnumLiteralDeclaration_25());
                      			
                    }

                    }


                    }
                    break;
                case 27 :
                    // InternalMobile.g:8562:3: (enumLiteral_26= 'oclIsInvalid()' )
                    {
                    // InternalMobile.g:8562:3: (enumLiteral_26= 'oclIsInvalid()' )
                    // InternalMobile.g:8563:4: enumLiteral_26= 'oclIsInvalid()'
                    {
                    enumLiteral_26=(Token)match(input,211,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getOCLISINVALIDEnumLiteralDeclaration_26().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_26, grammarAccess.getOCLFunAccess().getOCLISINVALIDEnumLiteralDeclaration_26());
                      			
                    }

                    }


                    }
                    break;
                case 28 :
                    // InternalMobile.g:8570:3: (enumLiteral_27= 'sum()' )
                    {
                    // InternalMobile.g:8570:3: (enumLiteral_27= 'sum()' )
                    // InternalMobile.g:8571:4: enumLiteral_27= 'sum()'
                    {
                    enumLiteral_27=(Token)match(input,212,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getSUMEnumLiteralDeclaration_27().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_27, grammarAccess.getOCLFunAccess().getSUMEnumLiteralDeclaration_27());
                      			
                    }

                    }


                    }
                    break;
                case 29 :
                    // InternalMobile.g:8578:3: (enumLiteral_28= 'prd()' )
                    {
                    // InternalMobile.g:8578:3: (enumLiteral_28= 'prd()' )
                    // InternalMobile.g:8579:4: enumLiteral_28= 'prd()'
                    {
                    enumLiteral_28=(Token)match(input,213,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getPRDEnumLiteralDeclaration_28().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_28, grammarAccess.getOCLFunAccess().getPRDEnumLiteralDeclaration_28());
                      			
                    }

                    }


                    }
                    break;
                case 30 :
                    // InternalMobile.g:8586:3: (enumLiteral_29= 'max()' )
                    {
                    // InternalMobile.g:8586:3: (enumLiteral_29= 'max()' )
                    // InternalMobile.g:8587:4: enumLiteral_29= 'max()'
                    {
                    enumLiteral_29=(Token)match(input,214,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getMAXEnumLiteralDeclaration_29().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_29, grammarAccess.getOCLFunAccess().getMAXEnumLiteralDeclaration_29());
                      			
                    }

                    }


                    }
                    break;
                case 31 :
                    // InternalMobile.g:8594:3: (enumLiteral_30= 'min()' )
                    {
                    // InternalMobile.g:8594:3: (enumLiteral_30= 'min()' )
                    // InternalMobile.g:8595:4: enumLiteral_30= 'min()'
                    {
                    enumLiteral_30=(Token)match(input,215,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getMINEnumLiteralDeclaration_30().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_30, grammarAccess.getOCLFunAccess().getMINEnumLiteralDeclaration_30());
                      			
                    }

                    }


                    }
                    break;
                case 32 :
                    // InternalMobile.g:8602:3: (enumLiteral_31= 'sqrt()' )
                    {
                    // InternalMobile.g:8602:3: (enumLiteral_31= 'sqrt()' )
                    // InternalMobile.g:8603:4: enumLiteral_31= 'sqrt()'
                    {
                    enumLiteral_31=(Token)match(input,216,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getSQRTEnumLiteralDeclaration_31().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_31, grammarAccess.getOCLFunAccess().getSQRTEnumLiteralDeclaration_31());
                      			
                    }

                    }


                    }
                    break;
                case 33 :
                    // InternalMobile.g:8610:3: (enumLiteral_32= 'cbrt()' )
                    {
                    // InternalMobile.g:8610:3: (enumLiteral_32= 'cbrt()' )
                    // InternalMobile.g:8611:4: enumLiteral_32= 'cbrt()'
                    {
                    enumLiteral_32=(Token)match(input,217,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getCBRTEnumLiteralDeclaration_32().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_32, grammarAccess.getOCLFunAccess().getCBRTEnumLiteralDeclaration_32());
                      			
                    }

                    }


                    }
                    break;
                case 34 :
                    // InternalMobile.g:8618:3: (enumLiteral_33= 'sqr()' )
                    {
                    // InternalMobile.g:8618:3: (enumLiteral_33= 'sqr()' )
                    // InternalMobile.g:8619:4: enumLiteral_33= 'sqr()'
                    {
                    enumLiteral_33=(Token)match(input,218,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOCLFunAccess().getSQREnumLiteralDeclaration_33().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_33, grammarAccess.getOCLFunAccess().getSQREnumLiteralDeclaration_33());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOCLFun"


    // $ANTLR start "ruleLayout"
    // InternalMobile.g:8629:1: ruleLayout returns [Enumerator current=null] : ( (enumLiteral_0= 'relative' ) | (enumLiteral_1= 'table' ) ) ;
    public final Enumerator ruleLayout() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMobile.g:8635:2: ( ( (enumLiteral_0= 'relative' ) | (enumLiteral_1= 'table' ) ) )
            // InternalMobile.g:8636:2: ( (enumLiteral_0= 'relative' ) | (enumLiteral_1= 'table' ) )
            {
            // InternalMobile.g:8636:2: ( (enumLiteral_0= 'relative' ) | (enumLiteral_1= 'table' ) )
            int alt133=2;
            int LA133_0 = input.LA(1);

            if ( (LA133_0==219) ) {
                alt133=1;
            }
            else if ( (LA133_0==220) ) {
                alt133=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 133, 0, input);

                throw nvae;
            }
            switch (alt133) {
                case 1 :
                    // InternalMobile.g:8637:3: (enumLiteral_0= 'relative' )
                    {
                    // InternalMobile.g:8637:3: (enumLiteral_0= 'relative' )
                    // InternalMobile.g:8638:4: enumLiteral_0= 'relative'
                    {
                    enumLiteral_0=(Token)match(input,219,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getLayoutAccess().getRELATIVEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getLayoutAccess().getRELATIVEEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8645:3: (enumLiteral_1= 'table' )
                    {
                    // InternalMobile.g:8645:3: (enumLiteral_1= 'table' )
                    // InternalMobile.g:8646:4: enumLiteral_1= 'table'
                    {
                    enumLiteral_1=(Token)match(input,220,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getLayoutAccess().getTABLEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getLayoutAccess().getTABLEEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLayout"


    // $ANTLR start "ruleIcon"
    // InternalMobile.g:8656:1: ruleIcon returns [Enumerator current=null] : ( (enumLiteral_0= 'info' ) | (enumLiteral_1= 'alert' ) ) ;
    public final Enumerator ruleIcon() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMobile.g:8662:2: ( ( (enumLiteral_0= 'info' ) | (enumLiteral_1= 'alert' ) ) )
            // InternalMobile.g:8663:2: ( (enumLiteral_0= 'info' ) | (enumLiteral_1= 'alert' ) )
            {
            // InternalMobile.g:8663:2: ( (enumLiteral_0= 'info' ) | (enumLiteral_1= 'alert' ) )
            int alt134=2;
            int LA134_0 = input.LA(1);

            if ( (LA134_0==221) ) {
                alt134=1;
            }
            else if ( (LA134_0==222) ) {
                alt134=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 134, 0, input);

                throw nvae;
            }
            switch (alt134) {
                case 1 :
                    // InternalMobile.g:8664:3: (enumLiteral_0= 'info' )
                    {
                    // InternalMobile.g:8664:3: (enumLiteral_0= 'info' )
                    // InternalMobile.g:8665:4: enumLiteral_0= 'info'
                    {
                    enumLiteral_0=(Token)match(input,221,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getIconAccess().getINFOEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getIconAccess().getINFOEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8672:3: (enumLiteral_1= 'alert' )
                    {
                    // InternalMobile.g:8672:3: (enumLiteral_1= 'alert' )
                    // InternalMobile.g:8673:4: enumLiteral_1= 'alert'
                    {
                    enumLiteral_1=(Token)match(input,222,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getIconAccess().getALERTEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getIconAccess().getALERTEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIcon"


    // $ANTLR start "ruleStatus"
    // InternalMobile.g:8683:1: ruleStatus returns [Enumerator current=null] : ( (enumLiteral_0= 'ifRoom' ) | (enumLiteral_1= 'never' ) | (enumLiteral_2= 'always' ) | (enumLiteral_3= 'withText' ) ) ;
    public final Enumerator ruleStatus() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalMobile.g:8689:2: ( ( (enumLiteral_0= 'ifRoom' ) | (enumLiteral_1= 'never' ) | (enumLiteral_2= 'always' ) | (enumLiteral_3= 'withText' ) ) )
            // InternalMobile.g:8690:2: ( (enumLiteral_0= 'ifRoom' ) | (enumLiteral_1= 'never' ) | (enumLiteral_2= 'always' ) | (enumLiteral_3= 'withText' ) )
            {
            // InternalMobile.g:8690:2: ( (enumLiteral_0= 'ifRoom' ) | (enumLiteral_1= 'never' ) | (enumLiteral_2= 'always' ) | (enumLiteral_3= 'withText' ) )
            int alt135=4;
            switch ( input.LA(1) ) {
            case 223:
                {
                alt135=1;
                }
                break;
            case 224:
                {
                alt135=2;
                }
                break;
            case 225:
                {
                alt135=3;
                }
                break;
            case 226:
                {
                alt135=4;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 135, 0, input);

                throw nvae;
            }

            switch (alt135) {
                case 1 :
                    // InternalMobile.g:8691:3: (enumLiteral_0= 'ifRoom' )
                    {
                    // InternalMobile.g:8691:3: (enumLiteral_0= 'ifRoom' )
                    // InternalMobile.g:8692:4: enumLiteral_0= 'ifRoom'
                    {
                    enumLiteral_0=(Token)match(input,223,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getStatusAccess().getIFROOMEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getStatusAccess().getIFROOMEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8699:3: (enumLiteral_1= 'never' )
                    {
                    // InternalMobile.g:8699:3: (enumLiteral_1= 'never' )
                    // InternalMobile.g:8700:4: enumLiteral_1= 'never'
                    {
                    enumLiteral_1=(Token)match(input,224,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getStatusAccess().getNEVEREnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getStatusAccess().getNEVEREnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:8707:3: (enumLiteral_2= 'always' )
                    {
                    // InternalMobile.g:8707:3: (enumLiteral_2= 'always' )
                    // InternalMobile.g:8708:4: enumLiteral_2= 'always'
                    {
                    enumLiteral_2=(Token)match(input,225,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getStatusAccess().getALWAYSEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_2, grammarAccess.getStatusAccess().getALWAYSEnumLiteralDeclaration_2());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:8715:3: (enumLiteral_3= 'withText' )
                    {
                    // InternalMobile.g:8715:3: (enumLiteral_3= 'withText' )
                    // InternalMobile.g:8716:4: enumLiteral_3= 'withText'
                    {
                    enumLiteral_3=(Token)match(input,226,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getStatusAccess().getWITHTEXTEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_3, grammarAccess.getStatusAccess().getWITHTEXTEnumLiteralDeclaration_3());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStatus"


    // $ANTLR start "ruleOrientation"
    // InternalMobile.g:8726:1: ruleOrientation returns [Enumerator current=null] : ( (enumLiteral_0= 'vertical' ) | (enumLiteral_1= 'horizontal' ) ) ;
    public final Enumerator ruleOrientation() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMobile.g:8732:2: ( ( (enumLiteral_0= 'vertical' ) | (enumLiteral_1= 'horizontal' ) ) )
            // InternalMobile.g:8733:2: ( (enumLiteral_0= 'vertical' ) | (enumLiteral_1= 'horizontal' ) )
            {
            // InternalMobile.g:8733:2: ( (enumLiteral_0= 'vertical' ) | (enumLiteral_1= 'horizontal' ) )
            int alt136=2;
            int LA136_0 = input.LA(1);

            if ( (LA136_0==227) ) {
                alt136=1;
            }
            else if ( (LA136_0==228) ) {
                alt136=2;
            }
            else {
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 136, 0, input);

                throw nvae;
            }
            switch (alt136) {
                case 1 :
                    // InternalMobile.g:8734:3: (enumLiteral_0= 'vertical' )
                    {
                    // InternalMobile.g:8734:3: (enumLiteral_0= 'vertical' )
                    // InternalMobile.g:8735:4: enumLiteral_0= 'vertical'
                    {
                    enumLiteral_0=(Token)match(input,227,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOrientationAccess().getVERTICALEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getOrientationAccess().getVERTICALEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8742:3: (enumLiteral_1= 'horizontal' )
                    {
                    // InternalMobile.g:8742:3: (enumLiteral_1= 'horizontal' )
                    // InternalMobile.g:8743:4: enumLiteral_1= 'horizontal'
                    {
                    enumLiteral_1=(Token)match(input,228,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getOrientationAccess().getHORIZONTALEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getOrientationAccess().getHORIZONTALEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleOrientation"


    // $ANTLR start "ruleTextInputType"
    // InternalMobile.g:8753:1: ruleTextInputType returns [Enumerator current=null] : ( (enumLiteral_0= 'none' ) | (enumLiteral_1= 'textPersonName' ) | (enumLiteral_2= 'date' ) | (enumLiteral_3= 'time' ) | (enumLiteral_4= 'number|numberDecimal' ) | (enumLiteral_5= 'textEmailAddress' ) | (enumLiteral_6= 'textPassword' ) | (enumLiteral_7= 'phone' ) | (enumLiteral_8= 'textMultiLine' ) ) ;
    public final Enumerator ruleTextInputType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;


        	enterRule();

        try {
            // InternalMobile.g:8759:2: ( ( (enumLiteral_0= 'none' ) | (enumLiteral_1= 'textPersonName' ) | (enumLiteral_2= 'date' ) | (enumLiteral_3= 'time' ) | (enumLiteral_4= 'number|numberDecimal' ) | (enumLiteral_5= 'textEmailAddress' ) | (enumLiteral_6= 'textPassword' ) | (enumLiteral_7= 'phone' ) | (enumLiteral_8= 'textMultiLine' ) ) )
            // InternalMobile.g:8760:2: ( (enumLiteral_0= 'none' ) | (enumLiteral_1= 'textPersonName' ) | (enumLiteral_2= 'date' ) | (enumLiteral_3= 'time' ) | (enumLiteral_4= 'number|numberDecimal' ) | (enumLiteral_5= 'textEmailAddress' ) | (enumLiteral_6= 'textPassword' ) | (enumLiteral_7= 'phone' ) | (enumLiteral_8= 'textMultiLine' ) )
            {
            // InternalMobile.g:8760:2: ( (enumLiteral_0= 'none' ) | (enumLiteral_1= 'textPersonName' ) | (enumLiteral_2= 'date' ) | (enumLiteral_3= 'time' ) | (enumLiteral_4= 'number|numberDecimal' ) | (enumLiteral_5= 'textEmailAddress' ) | (enumLiteral_6= 'textPassword' ) | (enumLiteral_7= 'phone' ) | (enumLiteral_8= 'textMultiLine' ) )
            int alt137=9;
            switch ( input.LA(1) ) {
            case 229:
                {
                alt137=1;
                }
                break;
            case 230:
                {
                alt137=2;
                }
                break;
            case 163:
                {
                alt137=3;
                }
                break;
            case 231:
                {
                alt137=4;
                }
                break;
            case 232:
                {
                alt137=5;
                }
                break;
            case 233:
                {
                alt137=6;
                }
                break;
            case 234:
                {
                alt137=7;
                }
                break;
            case 235:
                {
                alt137=8;
                }
                break;
            case 236:
                {
                alt137=9;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 137, 0, input);

                throw nvae;
            }

            switch (alt137) {
                case 1 :
                    // InternalMobile.g:8761:3: (enumLiteral_0= 'none' )
                    {
                    // InternalMobile.g:8761:3: (enumLiteral_0= 'none' )
                    // InternalMobile.g:8762:4: enumLiteral_0= 'none'
                    {
                    enumLiteral_0=(Token)match(input,229,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getDEFAULTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getTextInputTypeAccess().getDEFAULTEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8769:3: (enumLiteral_1= 'textPersonName' )
                    {
                    // InternalMobile.g:8769:3: (enumLiteral_1= 'textPersonName' )
                    // InternalMobile.g:8770:4: enumLiteral_1= 'textPersonName'
                    {
                    enumLiteral_1=(Token)match(input,230,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getNAMEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getTextInputTypeAccess().getNAMEEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:8777:3: (enumLiteral_2= 'date' )
                    {
                    // InternalMobile.g:8777:3: (enumLiteral_2= 'date' )
                    // InternalMobile.g:8778:4: enumLiteral_2= 'date'
                    {
                    enumLiteral_2=(Token)match(input,163,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getDATEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_2, grammarAccess.getTextInputTypeAccess().getDATEEnumLiteralDeclaration_2());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:8785:3: (enumLiteral_3= 'time' )
                    {
                    // InternalMobile.g:8785:3: (enumLiteral_3= 'time' )
                    // InternalMobile.g:8786:4: enumLiteral_3= 'time'
                    {
                    enumLiteral_3=(Token)match(input,231,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getTIMEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_3, grammarAccess.getTextInputTypeAccess().getTIMEEnumLiteralDeclaration_3());
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:8793:3: (enumLiteral_4= 'number|numberDecimal' )
                    {
                    // InternalMobile.g:8793:3: (enumLiteral_4= 'number|numberDecimal' )
                    // InternalMobile.g:8794:4: enumLiteral_4= 'number|numberDecimal'
                    {
                    enumLiteral_4=(Token)match(input,232,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getNUMBEREnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_4, grammarAccess.getTextInputTypeAccess().getNUMBEREnumLiteralDeclaration_4());
                      			
                    }

                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:8801:3: (enumLiteral_5= 'textEmailAddress' )
                    {
                    // InternalMobile.g:8801:3: (enumLiteral_5= 'textEmailAddress' )
                    // InternalMobile.g:8802:4: enumLiteral_5= 'textEmailAddress'
                    {
                    enumLiteral_5=(Token)match(input,233,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getEMAILEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_5, grammarAccess.getTextInputTypeAccess().getEMAILEnumLiteralDeclaration_5());
                      			
                    }

                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:8809:3: (enumLiteral_6= 'textPassword' )
                    {
                    // InternalMobile.g:8809:3: (enumLiteral_6= 'textPassword' )
                    // InternalMobile.g:8810:4: enumLiteral_6= 'textPassword'
                    {
                    enumLiteral_6=(Token)match(input,234,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getPASSWORDEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_6, grammarAccess.getTextInputTypeAccess().getPASSWORDEnumLiteralDeclaration_6());
                      			
                    }

                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:8817:3: (enumLiteral_7= 'phone' )
                    {
                    // InternalMobile.g:8817:3: (enumLiteral_7= 'phone' )
                    // InternalMobile.g:8818:4: enumLiteral_7= 'phone'
                    {
                    enumLiteral_7=(Token)match(input,235,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getPHONEEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_7, grammarAccess.getTextInputTypeAccess().getPHONEEnumLiteralDeclaration_7());
                      			
                    }

                    }


                    }
                    break;
                case 9 :
                    // InternalMobile.g:8825:3: (enumLiteral_8= 'textMultiLine' )
                    {
                    // InternalMobile.g:8825:3: (enumLiteral_8= 'textMultiLine' )
                    // InternalMobile.g:8826:4: enumLiteral_8= 'textMultiLine'
                    {
                    enumLiteral_8=(Token)match(input,236,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getTextInputTypeAccess().getTEXTMULTILINEEnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_8, grammarAccess.getTextInputTypeAccess().getTEXTMULTILINEEnumLiteralDeclaration_8());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTextInputType"


    // $ANTLR start "ruleNamedColor"
    // InternalMobile.g:8836:1: ruleNamedColor returns [Enumerator current=null] : ( (enumLiteral_0= 'black' ) | (enumLiteral_1= 'holo_blue_dark' ) | (enumLiteral_2= 'darker_gray' ) | (enumLiteral_3= 'holo_green_dark' ) | (enumLiteral_4= 'holo_purple' ) | (enumLiteral_5= 'holo_red_dark' ) | (enumLiteral_6= 'white' ) | (enumLiteral_7= 'holo_orange_dark' ) ) ;
    public final Enumerator ruleNamedColor() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;


        	enterRule();

        try {
            // InternalMobile.g:8842:2: ( ( (enumLiteral_0= 'black' ) | (enumLiteral_1= 'holo_blue_dark' ) | (enumLiteral_2= 'darker_gray' ) | (enumLiteral_3= 'holo_green_dark' ) | (enumLiteral_4= 'holo_purple' ) | (enumLiteral_5= 'holo_red_dark' ) | (enumLiteral_6= 'white' ) | (enumLiteral_7= 'holo_orange_dark' ) ) )
            // InternalMobile.g:8843:2: ( (enumLiteral_0= 'black' ) | (enumLiteral_1= 'holo_blue_dark' ) | (enumLiteral_2= 'darker_gray' ) | (enumLiteral_3= 'holo_green_dark' ) | (enumLiteral_4= 'holo_purple' ) | (enumLiteral_5= 'holo_red_dark' ) | (enumLiteral_6= 'white' ) | (enumLiteral_7= 'holo_orange_dark' ) )
            {
            // InternalMobile.g:8843:2: ( (enumLiteral_0= 'black' ) | (enumLiteral_1= 'holo_blue_dark' ) | (enumLiteral_2= 'darker_gray' ) | (enumLiteral_3= 'holo_green_dark' ) | (enumLiteral_4= 'holo_purple' ) | (enumLiteral_5= 'holo_red_dark' ) | (enumLiteral_6= 'white' ) | (enumLiteral_7= 'holo_orange_dark' ) )
            int alt138=8;
            switch ( input.LA(1) ) {
            case 237:
                {
                alt138=1;
                }
                break;
            case 238:
                {
                alt138=2;
                }
                break;
            case 239:
                {
                alt138=3;
                }
                break;
            case 240:
                {
                alt138=4;
                }
                break;
            case 241:
                {
                alt138=5;
                }
                break;
            case 242:
                {
                alt138=6;
                }
                break;
            case 243:
                {
                alt138=7;
                }
                break;
            case 244:
                {
                alt138=8;
                }
                break;
            default:
                if (state.backtracking>0) {state.failed=true; return current;}
                NoViableAltException nvae =
                    new NoViableAltException("", 138, 0, input);

                throw nvae;
            }

            switch (alt138) {
                case 1 :
                    // InternalMobile.g:8844:3: (enumLiteral_0= 'black' )
                    {
                    // InternalMobile.g:8844:3: (enumLiteral_0= 'black' )
                    // InternalMobile.g:8845:4: enumLiteral_0= 'black'
                    {
                    enumLiteral_0=(Token)match(input,237,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getBLACKEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_0, grammarAccess.getNamedColorAccess().getBLACKEnumLiteralDeclaration_0());
                      			
                    }

                    }


                    }
                    break;
                case 2 :
                    // InternalMobile.g:8852:3: (enumLiteral_1= 'holo_blue_dark' )
                    {
                    // InternalMobile.g:8852:3: (enumLiteral_1= 'holo_blue_dark' )
                    // InternalMobile.g:8853:4: enumLiteral_1= 'holo_blue_dark'
                    {
                    enumLiteral_1=(Token)match(input,238,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getBLUEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_1, grammarAccess.getNamedColorAccess().getBLUEEnumLiteralDeclaration_1());
                      			
                    }

                    }


                    }
                    break;
                case 3 :
                    // InternalMobile.g:8860:3: (enumLiteral_2= 'darker_gray' )
                    {
                    // InternalMobile.g:8860:3: (enumLiteral_2= 'darker_gray' )
                    // InternalMobile.g:8861:4: enumLiteral_2= 'darker_gray'
                    {
                    enumLiteral_2=(Token)match(input,239,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getGRAYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_2, grammarAccess.getNamedColorAccess().getGRAYEnumLiteralDeclaration_2());
                      			
                    }

                    }


                    }
                    break;
                case 4 :
                    // InternalMobile.g:8868:3: (enumLiteral_3= 'holo_green_dark' )
                    {
                    // InternalMobile.g:8868:3: (enumLiteral_3= 'holo_green_dark' )
                    // InternalMobile.g:8869:4: enumLiteral_3= 'holo_green_dark'
                    {
                    enumLiteral_3=(Token)match(input,240,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getGREENEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_3, grammarAccess.getNamedColorAccess().getGREENEnumLiteralDeclaration_3());
                      			
                    }

                    }


                    }
                    break;
                case 5 :
                    // InternalMobile.g:8876:3: (enumLiteral_4= 'holo_purple' )
                    {
                    // InternalMobile.g:8876:3: (enumLiteral_4= 'holo_purple' )
                    // InternalMobile.g:8877:4: enumLiteral_4= 'holo_purple'
                    {
                    enumLiteral_4=(Token)match(input,241,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getPURPLEEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_4, grammarAccess.getNamedColorAccess().getPURPLEEnumLiteralDeclaration_4());
                      			
                    }

                    }


                    }
                    break;
                case 6 :
                    // InternalMobile.g:8884:3: (enumLiteral_5= 'holo_red_dark' )
                    {
                    // InternalMobile.g:8884:3: (enumLiteral_5= 'holo_red_dark' )
                    // InternalMobile.g:8885:4: enumLiteral_5= 'holo_red_dark'
                    {
                    enumLiteral_5=(Token)match(input,242,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getREDEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_5, grammarAccess.getNamedColorAccess().getREDEnumLiteralDeclaration_5());
                      			
                    }

                    }


                    }
                    break;
                case 7 :
                    // InternalMobile.g:8892:3: (enumLiteral_6= 'white' )
                    {
                    // InternalMobile.g:8892:3: (enumLiteral_6= 'white' )
                    // InternalMobile.g:8893:4: enumLiteral_6= 'white'
                    {
                    enumLiteral_6=(Token)match(input,243,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getWHITEEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_6, grammarAccess.getNamedColorAccess().getWHITEEnumLiteralDeclaration_6());
                      			
                    }

                    }


                    }
                    break;
                case 8 :
                    // InternalMobile.g:8900:3: (enumLiteral_7= 'holo_orange_dark' )
                    {
                    // InternalMobile.g:8900:3: (enumLiteral_7= 'holo_orange_dark' )
                    // InternalMobile.g:8901:4: enumLiteral_7= 'holo_orange_dark'
                    {
                    enumLiteral_7=(Token)match(input,244,FOLLOW_2); if (state.failed) return current;
                    if ( state.backtracking==0 ) {

                      				current = grammarAccess.getNamedColorAccess().getORANGEEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                      				newLeafNode(enumLiteral_7, grammarAccess.getNamedColorAccess().getORANGEEnumLiteralDeclaration_7());
                      			
                    }

                    }


                    }
                    break;

            }


            }

            if ( state.backtracking==0 ) {

              	leaveRule();

            }
        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNamedColor"

    // $ANTLR start synpred1_InternalMobile
    public final void synpred1_InternalMobile_fragment() throws RecognitionException {   
        // InternalMobile.g:4882:5: ( 'else' )
        // InternalMobile.g:4882:6: 'else'
        {
        match(input,88,FOLLOW_2); if (state.failed) return ;

        }
    }
    // $ANTLR end synpred1_InternalMobile

    // Delegated rules

    public final boolean synpred1_InternalMobile() {
        state.backtracking++;
        int start = input.mark();
        try {
            synpred1_InternalMobile_fragment(); // can never throw exception
        } catch (RecognitionException re) {
            System.err.println("impossible: "+re);
        }
        boolean success = !state.failed;
        input.rewind(start);
        state.backtracking--;
        state.failed=false;
        return success;
    }


    protected DFA41 dfa41 = new DFA41(this);
    protected DFA56 dfa56 = new DFA56(this);
    protected DFA63 dfa63 = new DFA63(this);
    static final String dfa_1s = "\15\uffff";
    static final String dfa_2s = "\1\105\11\36\1\4\2\uffff";
    static final String dfa_3s = "\1\u00a5\11\36\1\u00a5\2\uffff";
    static final String dfa_4s = "\13\uffff\1\2\1\1";
    static final String dfa_5s = "\15\uffff}>";
    static final String[] dfa_6s = {
            "\1\7\130\uffff\1\1\1\2\1\3\1\4\1\5\1\6\1\10\1\11",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\12",
            "\1\14\100\uffff\1\13\130\uffff\10\13",
            "",
            ""
    };

    static final short[] dfa_1 = DFA.unpackEncodedString(dfa_1s);
    static final char[] dfa_2 = DFA.unpackEncodedStringToUnsignedChars(dfa_2s);
    static final char[] dfa_3 = DFA.unpackEncodedStringToUnsignedChars(dfa_3s);
    static final short[] dfa_4 = DFA.unpackEncodedString(dfa_4s);
    static final short[] dfa_5 = DFA.unpackEncodedString(dfa_5s);
    static final short[][] dfa_6 = unpackEncodedStringArray(dfa_6s);

    class DFA41 extends DFA {

        public DFA41(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 41;
            this.eot = dfa_1;
            this.eof = dfa_1;
            this.min = dfa_2;
            this.max = dfa_3;
            this.accept = dfa_4;
            this.special = dfa_5;
            this.transition = dfa_6;
        }
        public String getDescription() {
            return "2762:4: ( ( ( (lv_dataType_15_0= ruleDatatypes ) ) otherlv_16= ',' ( (otherlv_17= RULE_ID ) ) ) | ( ( (lv_dataType_18_0= ruleDatatypes ) ) otherlv_19= ',' ( (lv_dataType2_20_0= ruleDatatypes ) ) ) )";
        }
    }
    static final String dfa_7s = "\20\uffff";
    static final String dfa_8s = "\2\uffff\1\14\15\uffff";
    static final String dfa_9s = "\1\4\1\150\1\4\6\uffff\2\5\2\uffff\1\14\2\uffff";
    static final String dfa_10s = "\1\u00da\1\151\1\u00da\6\uffff\2\5\2\uffff\1\37\2\uffff";
    static final String dfa_11s = "\3\uffff\1\5\1\6\1\7\1\10\1\11\1\12\2\uffff\1\4\1\3\1\uffff\1\1\1\2";
    static final String dfa_12s = "\20\uffff}>";
    static final String[] dfa_13s = {
            "\1\5\1\2\1\3\26\uffff\1\1\115\uffff\2\4\1\10\2\7\54\uffff\1\6\11\uffff\65\7",
            "\1\12\1\11",
            "\3\14\5\uffff\1\13\2\uffff\1\14\2\uffff\1\14\6\uffff\1\14\3\uffff\3\14\6\uffff\1\14\1\uffff\1\14\30\uffff\1\14\7\uffff\10\14\5\uffff\32\14\1\uffff\1\14\52\uffff\1\14\11\uffff\65\14",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\15",
            "\1\15",
            "",
            "",
            "\1\17\22\uffff\1\16",
            "",
            ""
    };

    static final short[] dfa_7 = DFA.unpackEncodedString(dfa_7s);
    static final short[] dfa_8 = DFA.unpackEncodedString(dfa_8s);
    static final char[] dfa_9 = DFA.unpackEncodedStringToUnsignedChars(dfa_9s);
    static final char[] dfa_10 = DFA.unpackEncodedStringToUnsignedChars(dfa_10s);
    static final short[] dfa_11 = DFA.unpackEncodedString(dfa_11s);
    static final short[] dfa_12 = DFA.unpackEncodedString(dfa_12s);
    static final short[][] dfa_13 = unpackEncodedStringArray(dfa_13s);

    class DFA56 extends DFA {

        public DFA56(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 56;
            this.eot = dfa_7;
            this.eof = dfa_8;
            this.min = dfa_9;
            this.max = dfa_10;
            this.accept = dfa_11;
            this.special = dfa_12;
            this.transition = dfa_13;
        }
        public String getDescription() {
            return "3827:2: ( ( () ( (lv_value_1_0= ruleSignedINTNumber ) ) ) | ( () ( (lv_value_3_0= ruleSignedDoubleNumber ) ) ) | ( () ( (lv_value_5_0= RULE_INT ) ) ) | ( () ( (lv_value_7_0= RULE_INT ) ) otherlv_8= '.' ( (lv_value2_9_0= RULE_INT ) ) ) | ( () ( (lv_value_11_0= RULE_STRING ) ) ) | ( () ( ( (lv_value_13_1= 'true' | lv_value_13_2= 'false' ) ) ) ) | ( () ( (lv_variable_15_0= ruleReferenceExpressionElement ) ) ) | ( () ( (lv_variable_17_0= ruleUsage ) ) ) | ( () ( (lv_variable_19_0= ruleFactor2Expression ) ) ) | ( () otherlv_21= 'result' ) )";
        }
    }
    static final String dfa_14s = "\133\uffff";
    static final String dfa_15s = "\7\uffff\12\25\60\uffff\2\25\26\uffff\2\25";
    static final String dfa_16s = "\1\4\2\uffff\1\4\1\uffff\1\33\1\4\12\17\4\35\1\uffff\2\4\1\105\1\4\24\37\23\36\2\17\2\4\24\37\2\17";
    static final String dfa_17s = "\1\u009c\2\uffff\1\4\1\uffff\1\33\1\u00a5\12\130\4\35\1\uffff\4\u00a5\24\37\23\36\2\130\2\u00a5\24\37\2\130";
    static final String dfa_18s = "\1\uffff\1\1\1\2\1\uffff\1\4\20\uffff\1\3\105\uffff";
    static final String dfa_19s = "\133\uffff}>";
    static final String[] dfa_20s = {
            "\1\4\30\uffff\1\4\70\uffff\1\2\26\uffff\1\4\2\uffff\1\1\1\uffff\1\1\1\3\5\4\43\uffff\1\4",
            "",
            "",
            "\1\5",
            "",
            "\1\6",
            "\1\20\100\uffff\1\15\14\uffff\1\21\1\22\1\23\1\24\110\uffff\1\7\1\10\1\11\1\12\1\13\1\14\1\16\1\17",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\26",
            "\1\27",
            "\1\30",
            "\1\31",
            "",
            "\1\32\100\uffff\1\41\130\uffff\1\33\1\34\1\35\1\36\1\37\1\40\1\42\1\43",
            "\1\44\100\uffff\1\53\130\uffff\1\45\1\46\1\47\1\50\1\51\1\52\1\54\1\55",
            "\1\64\130\uffff\1\56\1\57\1\60\1\61\1\62\1\63\1\65\1\66",
            "\1\100\100\uffff\1\75\130\uffff\1\67\1\70\1\71\1\72\1\73\1\74\1\76\1\77",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\101",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\102",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\103",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\104",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\105\100\uffff\1\114\130\uffff\1\106\1\107\1\110\1\111\1\112\1\113\1\115\1\116",
            "\1\130\100\uffff\1\125\130\uffff\1\117\1\120\1\121\1\122\1\123\1\124\1\126\1\127",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\131",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\132",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25",
            "\1\25\17\uffff\1\25\40\uffff\1\4\27\uffff\1\25"
    };

    static final short[] dfa_14 = DFA.unpackEncodedString(dfa_14s);
    static final short[] dfa_15 = DFA.unpackEncodedString(dfa_15s);
    static final char[] dfa_16 = DFA.unpackEncodedStringToUnsignedChars(dfa_16s);
    static final char[] dfa_17 = DFA.unpackEncodedStringToUnsignedChars(dfa_17s);
    static final short[] dfa_18 = DFA.unpackEncodedString(dfa_18s);
    static final short[] dfa_19 = DFA.unpackEncodedString(dfa_19s);
    static final short[][] dfa_20 = unpackEncodedStringArray(dfa_20s);

    class DFA63 extends DFA {

        public DFA63(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 63;
            this.eot = dfa_14;
            this.eof = dfa_15;
            this.min = dfa_16;
            this.max = dfa_17;
            this.accept = dfa_18;
            this.special = dfa_19;
            this.transition = dfa_20;
        }
        public String getDescription() {
            return "4590:2: (this_LoopStatement_0= ruleLoopStatement | this_ConditionalStatement_1= ruleConditionalStatement | this_CreationStatement_2= ruleCreationStatement | this_ExecuteExpression_3= ruleExecuteExpression )";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000014002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001002L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000002002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x00000000150C0000L,0x0600000000000000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000D40000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000002020000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000019100040000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000008020000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000010L,0x00000000003C0020L,0x0000003FC0000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000040000L,0x0000000000020000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000028000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000080000010L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x00000000C0000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000019102040000L,0x000000000001F002L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000E08000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000002008000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000004020000070L,0x0000FC0014400000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000020000070L,0x0000FC0014401000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000020000070L,0x0000FC0014400000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x7FFFFE0000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x8000000000008000L,0x0000000000000001L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000000008000L,0x0000000000000001L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000004L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000008L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000000000000L,0x00000000000000F0L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000B00L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000000020000070L,0x0000FC0000000A00L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000000040000000L,0x0000000000000A00L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000000020000070L,0x0000FC0000000000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000400L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000800L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000040008000L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000000020000012L,0x01FD200000400000L,0x0000000010000000L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000000000000010L,0x0000000000000020L,0x0000003FC0000000L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000020L,0x0000003FC0000000L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_48 = new BitSet(new long[]{0x0000000000000000L,0x0000000000800000L});
    public static final BitSet FOLLOW_49 = new BitSet(new long[]{0x0000000000000000L,0x0000000001000000L});
    public static final BitSet FOLLOW_50 = new BitSet(new long[]{0x0000000000000000L,0x0000000002000000L});
    public static final BitSet FOLLOW_51 = new BitSet(new long[]{0x0000000000000000L,0x0000000008000000L});
    public static final BitSet FOLLOW_52 = new BitSet(new long[]{0x8000000000000000L});
    public static final BitSet FOLLOW_53 = new BitSet(new long[]{0x0000000000000002L,0x0000000060000000L});
    public static final BitSet FOLLOW_54 = new BitSet(new long[]{0x0000000000000002L,0x0000000180000000L});
    public static final BitSet FOLLOW_55 = new BitSet(new long[]{0x0000000000000002L,0x0000007E00000000L});
    public static final BitSet FOLLOW_56 = new BitSet(new long[]{0x0000000000000002L,0x0000038000000400L});
    public static final BitSet FOLLOW_57 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_58 = new BitSet(new long[]{0x0000000000000010L,0x0000000000000000L,0x0000000010000000L});
    public static final BitSet FOLLOW_59 = new BitSet(new long[]{0x00000000A0000070L,0x0000FC0000000000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_60 = new BitSet(new long[]{0x0000000000000000L,0x0000030000000000L});
    public static final BitSet FOLLOW_61 = new BitSet(new long[]{0x0000000000000000L,0x0002000000000000L});
    public static final BitSet FOLLOW_62 = new BitSet(new long[]{0x0000000020000010L,0x01FD200000400000L,0x0000000010000000L});
    public static final BitSet FOLLOW_63 = new BitSet(new long[]{0x0000000000000002L,0x0000000001000000L});
    public static final BitSet FOLLOW_64 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_65 = new BitSet(new long[]{0x0000000020000072L,0x0000FC0014400000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_66 = new BitSet(new long[]{0x00000000A0000070L,0x0000FC0014400000L,0xFFFFFFC010000000L,0x0000000007FFFFFFL});
    public static final BitSet FOLLOW_67 = new BitSet(new long[]{0x0000000000040040L,0x1000000000000020L,0x0000000000003E2DL,0x0000000018000000L});
    public static final BitSet FOLLOW_68 = new BitSet(new long[]{0x0000000000040000L,0x1000000000000020L,0x0000000000003E2DL});
    public static final BitSet FOLLOW_69 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_70 = new BitSet(new long[]{0x0000000000040000L,0x0800000000000000L});
    public static final BitSet FOLLOW_71 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_72 = new BitSet(new long[]{0x0000000000040000L,0x0800000000000000L,0x0000000000000000L,0x00000007E0000000L});
    public static final BitSet FOLLOW_73 = new BitSet(new long[]{0x0000000000040000L,0x0800000000000000L,0x0000000000000000L,0x0000000780000000L});
    public static final BitSet FOLLOW_74 = new BitSet(new long[]{0x0000000000040000L,0xE800000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_75 = new BitSet(new long[]{0x0000000000040000L,0xC800000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_76 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000000L,0x0000000000000000L,0x0000001800000000L});
    public static final BitSet FOLLOW_77 = new BitSet(new long[]{0x0000000000040000L,0x8800000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_78 = new BitSet(new long[]{0x0000000000040000L,0x0800000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_79 = new BitSet(new long[]{0x0000000000020010L});
    public static final BitSet FOLLOW_80 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000000L,0x0000000000000002L});
    public static final BitSet FOLLOW_81 = new BitSet(new long[]{0x0000000000000000L,0x0000180000000000L});
    public static final BitSet FOLLOW_82 = new BitSet(new long[]{0x0000000000040000L,0xA800000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_83 = new BitSet(new long[]{0x0000000000020002L});
    public static final BitSet FOLLOW_84 = new BitSet(new long[]{0x0000000000040000L,0xA000000000000000L,0x0000000000000011L});
    public static final BitSet FOLLOW_85 = new BitSet(new long[]{0x0000000000040000L,0x8000000000000000L,0x0000000000000011L});
    public static final BitSet FOLLOW_86 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000011L});
    public static final BitSet FOLLOW_87 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_88 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000000L,0x0000000800000000L,0x00001FE000000000L});
    public static final BitSet FOLLOW_89 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_90 = new BitSet(new long[]{0x0000000000040000L,0xA000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_91 = new BitSet(new long[]{0x0000000000040000L,0x8000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_92 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000000L,0x0000000000000040L});
    public static final BitSet FOLLOW_93 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000180L});
    public static final BitSet FOLLOW_94 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000100L});
    public static final BitSet FOLLOW_95 = new BitSet(new long[]{0x0000000000040000L,0xA000000000000000L,0x0000000000000003L});
    public static final BitSet FOLLOW_96 = new BitSet(new long[]{0x0000000000040000L,0x8000000000000000L,0x0000000000000003L});
    public static final BitSet FOLLOW_97 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000003L});
    public static final BitSet FOLLOW_98 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000000000002L});
    public static final BitSet FOLLOW_99 = new BitSet(new long[]{0x0000000000000000L,0x8000000000000000L});
    public static final BitSet FOLLOW_100 = new BitSet(new long[]{0x0000000000040000L,0x1000000000000020L,0x0000000000003E2CL});
    public static final BitSet FOLLOW_101 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000000L,0x00000000001F0000L});
    public static final BitSet FOLLOW_102 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000000L,0x000000000000C000L});
    public static final BitSet FOLLOW_103 = new BitSet(new long[]{0x0000000000000002L,0x0000000000000000L,0x0000000000008000L});
    public static final BitSet FOLLOW_104 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000001E00000L});
    public static final BitSet FOLLOW_105 = new BitSet(new long[]{0x0000000000000080L,0x0000000000000000L,0x0000000000000000L,0x001FE00000000000L});
    public static final BitSet FOLLOW_106 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x000000000FE00000L});
    public static final BitSet FOLLOW_107 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000000L,0x0000000007E00000L});
    public static final BitSet FOLLOW_108 = new BitSet(new long[]{0x0000000000001002L,0x0000000000000000L,0x0000000020000000L});

}
