package org.xtext.example.dbschema.parser.antlr.internal;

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
import org.xtext.example.dbschema.services.DBSchemaGenGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalDBSchemaGenParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'schema'", "'config'", "'{'", "'target'", "'charset'", "'version'", "'database'", "'}'", "'dbname'", "'host'", "'port'", "'dbusername'", "'dbpassword'", "'table'", "'enable_audit'", "'track'", "'('", "','", "')'", "':'", "'INTEGER'", "'BOOL'", "'DATE'", "'TIMESTAMP'", "'TEXT'", "'VARCHAR'", "'DECIMAL'", "'primary_key'", "'foreign_key'", "'references'", "'on_delete'", "'on_update'", "'unique'", "'not_null'", "'auto_increment'", "'default'", "'view'", "'select'", "'materialized'", "'sequence'", "'start'", "'increment'", "'min_value'", "'max_value'", "'cycle'", "'index'", "'on'", "'columns'", "'type'", "'trigger'", "'event'", "'action'", "'timing'", "'function'", "'procedure'", "'parameters'", "'returns'", "'language'", "'body'", "'alter'", "'add'", "'column'", "'drop'", "'modify'", "'rename'", "'to'", "'pattern'", "'options'", "'apply'", "'audit'", "'versioning'", "'soft_delete'", "'cascade'", "'restrict'", "'INSERT'", "'UPDATE'", "'DELETE'", "'BEFORE'", "'AFTER'", "'INSTEAD OF'", "'MySQL'", "'PostgreSQL'", "'Oracle'", "'CASCADE'", "'SET NULL'", "'RESTRICT'", "'BTREE'", "'HASH'", "'true'", "'false'"
    };
    public static final int T__50=50;
    public static final int T__59=59;
    public static final int T__55=55;
    public static final int T__56=56;
    public static final int T__57=57;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=4;
    public static final int RULE_INT=6;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__67=67;
    public static final int T__68=68;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__64=64;
    public static final int T__65=65;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;
    public static final int T__91=91;
    public static final int T__100=100;
    public static final int T__92=92;
    public static final int T__93=93;
    public static final int T__94=94;
    public static final int T__90=90;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__99=99;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__95=95;
    public static final int T__96=96;
    public static final int T__97=97;
    public static final int T__98=98;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__77=77;
    public static final int T__78=78;
    public static final int T__79=79;
    public static final int T__73=73;
    public static final int EOF=-1;
    public static final int T__74=74;
    public static final int T__75=75;
    public static final int T__76=76;
    public static final int T__80=80;
    public static final int T__81=81;
    public static final int T__82=82;
    public static final int T__83=83;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__88=88;
    public static final int T__89=89;
    public static final int T__84=84;
    public static final int T__85=85;
    public static final int T__86=86;
    public static final int T__87=87;

    // delegates
    // delegators


        public InternalDBSchemaGenParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalDBSchemaGenParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalDBSchemaGenParser.tokenNames; }
    public String getGrammarFileName() { return "InternalDBSchemaGen.g"; }



     	private DBSchemaGenGrammarAccess grammarAccess;

        public InternalDBSchemaGenParser(TokenStream input, DBSchemaGenGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "DatabaseSchema";
       	}

       	@Override
       	protected DBSchemaGenGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleDatabaseSchema"
    // InternalDBSchemaGen.g:65:1: entryRuleDatabaseSchema returns [EObject current=null] : iv_ruleDatabaseSchema= ruleDatabaseSchema EOF ;
    public final EObject entryRuleDatabaseSchema() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDatabaseSchema = null;


        try {
            // InternalDBSchemaGen.g:65:55: (iv_ruleDatabaseSchema= ruleDatabaseSchema EOF )
            // InternalDBSchemaGen.g:66:2: iv_ruleDatabaseSchema= ruleDatabaseSchema EOF
            {
             newCompositeNode(grammarAccess.getDatabaseSchemaRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDatabaseSchema=ruleDatabaseSchema();

            state._fsp--;

             current =iv_ruleDatabaseSchema; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDatabaseSchema"


    // $ANTLR start "ruleDatabaseSchema"
    // InternalDBSchemaGen.g:72:1: ruleDatabaseSchema returns [EObject current=null] : (otherlv_0= 'schema' ( (lv_name_1_0= RULE_ID ) ) ( (lv_config_2_0= ruleDatabaseConfig ) )? ( (lv_elements_3_0= ruleSchemaElement ) )* ( (lv_patterns_4_0= ruleSchemaPattern ) )* ) ;
    public final EObject ruleDatabaseSchema() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        EObject lv_config_2_0 = null;

        EObject lv_elements_3_0 = null;

        EObject lv_patterns_4_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:78:2: ( (otherlv_0= 'schema' ( (lv_name_1_0= RULE_ID ) ) ( (lv_config_2_0= ruleDatabaseConfig ) )? ( (lv_elements_3_0= ruleSchemaElement ) )* ( (lv_patterns_4_0= ruleSchemaPattern ) )* ) )
            // InternalDBSchemaGen.g:79:2: (otherlv_0= 'schema' ( (lv_name_1_0= RULE_ID ) ) ( (lv_config_2_0= ruleDatabaseConfig ) )? ( (lv_elements_3_0= ruleSchemaElement ) )* ( (lv_patterns_4_0= ruleSchemaPattern ) )* )
            {
            // InternalDBSchemaGen.g:79:2: (otherlv_0= 'schema' ( (lv_name_1_0= RULE_ID ) ) ( (lv_config_2_0= ruleDatabaseConfig ) )? ( (lv_elements_3_0= ruleSchemaElement ) )* ( (lv_patterns_4_0= ruleSchemaPattern ) )* )
            // InternalDBSchemaGen.g:80:3: otherlv_0= 'schema' ( (lv_name_1_0= RULE_ID ) ) ( (lv_config_2_0= ruleDatabaseConfig ) )? ( (lv_elements_3_0= ruleSchemaElement ) )* ( (lv_patterns_4_0= ruleSchemaPattern ) )*
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getDatabaseSchemaAccess().getSchemaKeyword_0());
            		
            // InternalDBSchemaGen.g:84:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:85:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:85:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:86:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_4); 

            					newLeafNode(lv_name_1_0, grammarAccess.getDatabaseSchemaAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDatabaseSchemaRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalDBSchemaGen.g:102:3: ( (lv_config_2_0= ruleDatabaseConfig ) )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==12) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // InternalDBSchemaGen.g:103:4: (lv_config_2_0= ruleDatabaseConfig )
                    {
                    // InternalDBSchemaGen.g:103:4: (lv_config_2_0= ruleDatabaseConfig )
                    // InternalDBSchemaGen.g:104:5: lv_config_2_0= ruleDatabaseConfig
                    {

                    					newCompositeNode(grammarAccess.getDatabaseSchemaAccess().getConfigDatabaseConfigParserRuleCall_2_0());
                    				
                    pushFollow(FOLLOW_5);
                    lv_config_2_0=ruleDatabaseConfig();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDatabaseSchemaRule());
                    					}
                    					set(
                    						current,
                    						"config",
                    						lv_config_2_0,
                    						"org.xtext.example.dbschema.DBSchemaGen.DatabaseConfig");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalDBSchemaGen.g:121:3: ( (lv_elements_3_0= ruleSchemaElement ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==24||LA2_0==47||LA2_0==50||LA2_0==56||LA2_0==60||LA2_0==65||LA2_0==70||LA2_0==73) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalDBSchemaGen.g:122:4: (lv_elements_3_0= ruleSchemaElement )
            	    {
            	    // InternalDBSchemaGen.g:122:4: (lv_elements_3_0= ruleSchemaElement )
            	    // InternalDBSchemaGen.g:123:5: lv_elements_3_0= ruleSchemaElement
            	    {

            	    					newCompositeNode(grammarAccess.getDatabaseSchemaAccess().getElementsSchemaElementParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_5);
            	    lv_elements_3_0=ruleSchemaElement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDatabaseSchemaRule());
            	    					}
            	    					add(
            	    						current,
            	    						"elements",
            	    						lv_elements_3_0,
            	    						"org.xtext.example.dbschema.DBSchemaGen.SchemaElement");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            // InternalDBSchemaGen.g:140:3: ( (lv_patterns_4_0= ruleSchemaPattern ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==77) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalDBSchemaGen.g:141:4: (lv_patterns_4_0= ruleSchemaPattern )
            	    {
            	    // InternalDBSchemaGen.g:141:4: (lv_patterns_4_0= ruleSchemaPattern )
            	    // InternalDBSchemaGen.g:142:5: lv_patterns_4_0= ruleSchemaPattern
            	    {

            	    					newCompositeNode(grammarAccess.getDatabaseSchemaAccess().getPatternsSchemaPatternParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_patterns_4_0=ruleSchemaPattern();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getDatabaseSchemaRule());
            	    					}
            	    					add(
            	    						current,
            	    						"patterns",
            	    						lv_patterns_4_0,
            	    						"org.xtext.example.dbschema.DBSchemaGen.SchemaPattern");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDatabaseSchema"


    // $ANTLR start "entryRuleDatabaseConfig"
    // InternalDBSchemaGen.g:163:1: entryRuleDatabaseConfig returns [EObject current=null] : iv_ruleDatabaseConfig= ruleDatabaseConfig EOF ;
    public final EObject entryRuleDatabaseConfig() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDatabaseConfig = null;


        try {
            // InternalDBSchemaGen.g:163:55: (iv_ruleDatabaseConfig= ruleDatabaseConfig EOF )
            // InternalDBSchemaGen.g:164:2: iv_ruleDatabaseConfig= ruleDatabaseConfig EOF
            {
             newCompositeNode(grammarAccess.getDatabaseConfigRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDatabaseConfig=ruleDatabaseConfig();

            state._fsp--;

             current =iv_ruleDatabaseConfig; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDatabaseConfig"


    // $ANTLR start "ruleDatabaseConfig"
    // InternalDBSchemaGen.g:170:1: ruleDatabaseConfig returns [EObject current=null] : (otherlv_0= 'config' otherlv_1= '{' otherlv_2= 'target' ( (lv_target_3_0= ruleDatabaseType ) ) (otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) ) )? (otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) ) )? otherlv_8= 'database' ( (lv_database_9_0= ruleDatabaseInfo ) ) otherlv_10= '}' ) ;
    public final EObject ruleDatabaseConfig() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token lv_charset_5_0=null;
        Token otherlv_6=null;
        Token lv_version_7_0=null;
        Token otherlv_8=null;
        Token otherlv_10=null;
        Enumerator lv_target_3_0 = null;

        EObject lv_database_9_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:176:2: ( (otherlv_0= 'config' otherlv_1= '{' otherlv_2= 'target' ( (lv_target_3_0= ruleDatabaseType ) ) (otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) ) )? (otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) ) )? otherlv_8= 'database' ( (lv_database_9_0= ruleDatabaseInfo ) ) otherlv_10= '}' ) )
            // InternalDBSchemaGen.g:177:2: (otherlv_0= 'config' otherlv_1= '{' otherlv_2= 'target' ( (lv_target_3_0= ruleDatabaseType ) ) (otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) ) )? (otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) ) )? otherlv_8= 'database' ( (lv_database_9_0= ruleDatabaseInfo ) ) otherlv_10= '}' )
            {
            // InternalDBSchemaGen.g:177:2: (otherlv_0= 'config' otherlv_1= '{' otherlv_2= 'target' ( (lv_target_3_0= ruleDatabaseType ) ) (otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) ) )? (otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) ) )? otherlv_8= 'database' ( (lv_database_9_0= ruleDatabaseInfo ) ) otherlv_10= '}' )
            // InternalDBSchemaGen.g:178:3: otherlv_0= 'config' otherlv_1= '{' otherlv_2= 'target' ( (lv_target_3_0= ruleDatabaseType ) ) (otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) ) )? (otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) ) )? otherlv_8= 'database' ( (lv_database_9_0= ruleDatabaseInfo ) ) otherlv_10= '}'
            {
            otherlv_0=(Token)match(input,12,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getDatabaseConfigAccess().getConfigKeyword_0());
            		
            otherlv_1=(Token)match(input,13,FOLLOW_8); 

            			newLeafNode(otherlv_1, grammarAccess.getDatabaseConfigAccess().getLeftCurlyBracketKeyword_1());
            		
            otherlv_2=(Token)match(input,14,FOLLOW_9); 

            			newLeafNode(otherlv_2, grammarAccess.getDatabaseConfigAccess().getTargetKeyword_2());
            		
            // InternalDBSchemaGen.g:190:3: ( (lv_target_3_0= ruleDatabaseType ) )
            // InternalDBSchemaGen.g:191:4: (lv_target_3_0= ruleDatabaseType )
            {
            // InternalDBSchemaGen.g:191:4: (lv_target_3_0= ruleDatabaseType )
            // InternalDBSchemaGen.g:192:5: lv_target_3_0= ruleDatabaseType
            {

            					newCompositeNode(grammarAccess.getDatabaseConfigAccess().getTargetDatabaseTypeEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_10);
            lv_target_3_0=ruleDatabaseType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getDatabaseConfigRule());
            					}
            					set(
            						current,
            						"target",
            						lv_target_3_0,
            						"org.xtext.example.dbschema.DBSchemaGen.DatabaseType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalDBSchemaGen.g:209:3: (otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==15) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalDBSchemaGen.g:210:4: otherlv_4= 'charset' ( (lv_charset_5_0= RULE_STRING ) )
                    {
                    otherlv_4=(Token)match(input,15,FOLLOW_11); 

                    				newLeafNode(otherlv_4, grammarAccess.getDatabaseConfigAccess().getCharsetKeyword_4_0());
                    			
                    // InternalDBSchemaGen.g:214:4: ( (lv_charset_5_0= RULE_STRING ) )
                    // InternalDBSchemaGen.g:215:5: (lv_charset_5_0= RULE_STRING )
                    {
                    // InternalDBSchemaGen.g:215:5: (lv_charset_5_0= RULE_STRING )
                    // InternalDBSchemaGen.g:216:6: lv_charset_5_0= RULE_STRING
                    {
                    lv_charset_5_0=(Token)match(input,RULE_STRING,FOLLOW_12); 

                    						newLeafNode(lv_charset_5_0, grammarAccess.getDatabaseConfigAccess().getCharsetSTRINGTerminalRuleCall_4_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDatabaseConfigRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"charset",
                    							lv_charset_5_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDBSchemaGen.g:233:3: (otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==16) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalDBSchemaGen.g:234:4: otherlv_6= 'version' ( (lv_version_7_0= RULE_STRING ) )
                    {
                    otherlv_6=(Token)match(input,16,FOLLOW_11); 

                    				newLeafNode(otherlv_6, grammarAccess.getDatabaseConfigAccess().getVersionKeyword_5_0());
                    			
                    // InternalDBSchemaGen.g:238:4: ( (lv_version_7_0= RULE_STRING ) )
                    // InternalDBSchemaGen.g:239:5: (lv_version_7_0= RULE_STRING )
                    {
                    // InternalDBSchemaGen.g:239:5: (lv_version_7_0= RULE_STRING )
                    // InternalDBSchemaGen.g:240:6: lv_version_7_0= RULE_STRING
                    {
                    lv_version_7_0=(Token)match(input,RULE_STRING,FOLLOW_13); 

                    						newLeafNode(lv_version_7_0, grammarAccess.getDatabaseConfigAccess().getVersionSTRINGTerminalRuleCall_5_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getDatabaseConfigRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"version",
                    							lv_version_7_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_8=(Token)match(input,17,FOLLOW_7); 

            			newLeafNode(otherlv_8, grammarAccess.getDatabaseConfigAccess().getDatabaseKeyword_6());
            		
            // InternalDBSchemaGen.g:261:3: ( (lv_database_9_0= ruleDatabaseInfo ) )
            // InternalDBSchemaGen.g:262:4: (lv_database_9_0= ruleDatabaseInfo )
            {
            // InternalDBSchemaGen.g:262:4: (lv_database_9_0= ruleDatabaseInfo )
            // InternalDBSchemaGen.g:263:5: lv_database_9_0= ruleDatabaseInfo
            {

            					newCompositeNode(grammarAccess.getDatabaseConfigAccess().getDatabaseDatabaseInfoParserRuleCall_7_0());
            				
            pushFollow(FOLLOW_14);
            lv_database_9_0=ruleDatabaseInfo();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getDatabaseConfigRule());
            					}
            					set(
            						current,
            						"database",
            						lv_database_9_0,
            						"org.xtext.example.dbschema.DBSchemaGen.DatabaseInfo");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_10=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getDatabaseConfigAccess().getRightCurlyBracketKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDatabaseConfig"


    // $ANTLR start "entryRuleDatabaseInfo"
    // InternalDBSchemaGen.g:288:1: entryRuleDatabaseInfo returns [EObject current=null] : iv_ruleDatabaseInfo= ruleDatabaseInfo EOF ;
    public final EObject entryRuleDatabaseInfo() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDatabaseInfo = null;


        try {
            // InternalDBSchemaGen.g:288:53: (iv_ruleDatabaseInfo= ruleDatabaseInfo EOF )
            // InternalDBSchemaGen.g:289:2: iv_ruleDatabaseInfo= ruleDatabaseInfo EOF
            {
             newCompositeNode(grammarAccess.getDatabaseInfoRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDatabaseInfo=ruleDatabaseInfo();

            state._fsp--;

             current =iv_ruleDatabaseInfo; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDatabaseInfo"


    // $ANTLR start "ruleDatabaseInfo"
    // InternalDBSchemaGen.g:295:1: ruleDatabaseInfo returns [EObject current=null] : (otherlv_0= '{' otherlv_1= 'dbname' ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'host' ( (lv_host_4_0= RULE_STRING ) ) otherlv_5= 'port' ( (lv_port_6_0= RULE_INT ) ) otherlv_7= 'dbusername' ( (lv_username_8_0= RULE_STRING ) ) otherlv_9= 'dbpassword' ( (lv_password_10_0= RULE_STRING ) ) otherlv_11= '}' ) ;
    public final EObject ruleDatabaseInfo() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;
        Token otherlv_3=null;
        Token lv_host_4_0=null;
        Token otherlv_5=null;
        Token lv_port_6_0=null;
        Token otherlv_7=null;
        Token lv_username_8_0=null;
        Token otherlv_9=null;
        Token lv_password_10_0=null;
        Token otherlv_11=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:301:2: ( (otherlv_0= '{' otherlv_1= 'dbname' ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'host' ( (lv_host_4_0= RULE_STRING ) ) otherlv_5= 'port' ( (lv_port_6_0= RULE_INT ) ) otherlv_7= 'dbusername' ( (lv_username_8_0= RULE_STRING ) ) otherlv_9= 'dbpassword' ( (lv_password_10_0= RULE_STRING ) ) otherlv_11= '}' ) )
            // InternalDBSchemaGen.g:302:2: (otherlv_0= '{' otherlv_1= 'dbname' ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'host' ( (lv_host_4_0= RULE_STRING ) ) otherlv_5= 'port' ( (lv_port_6_0= RULE_INT ) ) otherlv_7= 'dbusername' ( (lv_username_8_0= RULE_STRING ) ) otherlv_9= 'dbpassword' ( (lv_password_10_0= RULE_STRING ) ) otherlv_11= '}' )
            {
            // InternalDBSchemaGen.g:302:2: (otherlv_0= '{' otherlv_1= 'dbname' ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'host' ( (lv_host_4_0= RULE_STRING ) ) otherlv_5= 'port' ( (lv_port_6_0= RULE_INT ) ) otherlv_7= 'dbusername' ( (lv_username_8_0= RULE_STRING ) ) otherlv_9= 'dbpassword' ( (lv_password_10_0= RULE_STRING ) ) otherlv_11= '}' )
            // InternalDBSchemaGen.g:303:3: otherlv_0= '{' otherlv_1= 'dbname' ( (lv_name_2_0= RULE_STRING ) ) otherlv_3= 'host' ( (lv_host_4_0= RULE_STRING ) ) otherlv_5= 'port' ( (lv_port_6_0= RULE_INT ) ) otherlv_7= 'dbusername' ( (lv_username_8_0= RULE_STRING ) ) otherlv_9= 'dbpassword' ( (lv_password_10_0= RULE_STRING ) ) otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,13,FOLLOW_15); 

            			newLeafNode(otherlv_0, grammarAccess.getDatabaseInfoAccess().getLeftCurlyBracketKeyword_0());
            		
            otherlv_1=(Token)match(input,19,FOLLOW_11); 

            			newLeafNode(otherlv_1, grammarAccess.getDatabaseInfoAccess().getDbnameKeyword_1());
            		
            // InternalDBSchemaGen.g:311:3: ( (lv_name_2_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:312:4: (lv_name_2_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:312:4: (lv_name_2_0= RULE_STRING )
            // InternalDBSchemaGen.g:313:5: lv_name_2_0= RULE_STRING
            {
            lv_name_2_0=(Token)match(input,RULE_STRING,FOLLOW_16); 

            					newLeafNode(lv_name_2_0, grammarAccess.getDatabaseInfoAccess().getNameSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDatabaseInfoRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,20,FOLLOW_11); 

            			newLeafNode(otherlv_3, grammarAccess.getDatabaseInfoAccess().getHostKeyword_3());
            		
            // InternalDBSchemaGen.g:333:3: ( (lv_host_4_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:334:4: (lv_host_4_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:334:4: (lv_host_4_0= RULE_STRING )
            // InternalDBSchemaGen.g:335:5: lv_host_4_0= RULE_STRING
            {
            lv_host_4_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            					newLeafNode(lv_host_4_0, grammarAccess.getDatabaseInfoAccess().getHostSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDatabaseInfoRule());
            					}
            					setWithLastConsumed(
            						current,
            						"host",
            						lv_host_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_5=(Token)match(input,21,FOLLOW_18); 

            			newLeafNode(otherlv_5, grammarAccess.getDatabaseInfoAccess().getPortKeyword_5());
            		
            // InternalDBSchemaGen.g:355:3: ( (lv_port_6_0= RULE_INT ) )
            // InternalDBSchemaGen.g:356:4: (lv_port_6_0= RULE_INT )
            {
            // InternalDBSchemaGen.g:356:4: (lv_port_6_0= RULE_INT )
            // InternalDBSchemaGen.g:357:5: lv_port_6_0= RULE_INT
            {
            lv_port_6_0=(Token)match(input,RULE_INT,FOLLOW_19); 

            					newLeafNode(lv_port_6_0, grammarAccess.getDatabaseInfoAccess().getPortINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDatabaseInfoRule());
            					}
            					setWithLastConsumed(
            						current,
            						"port",
            						lv_port_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_7=(Token)match(input,22,FOLLOW_11); 

            			newLeafNode(otherlv_7, grammarAccess.getDatabaseInfoAccess().getDbusernameKeyword_7());
            		
            // InternalDBSchemaGen.g:377:3: ( (lv_username_8_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:378:4: (lv_username_8_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:378:4: (lv_username_8_0= RULE_STRING )
            // InternalDBSchemaGen.g:379:5: lv_username_8_0= RULE_STRING
            {
            lv_username_8_0=(Token)match(input,RULE_STRING,FOLLOW_20); 

            					newLeafNode(lv_username_8_0, grammarAccess.getDatabaseInfoAccess().getUsernameSTRINGTerminalRuleCall_8_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDatabaseInfoRule());
            					}
            					setWithLastConsumed(
            						current,
            						"username",
            						lv_username_8_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_9=(Token)match(input,23,FOLLOW_11); 

            			newLeafNode(otherlv_9, grammarAccess.getDatabaseInfoAccess().getDbpasswordKeyword_9());
            		
            // InternalDBSchemaGen.g:399:3: ( (lv_password_10_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:400:4: (lv_password_10_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:400:4: (lv_password_10_0= RULE_STRING )
            // InternalDBSchemaGen.g:401:5: lv_password_10_0= RULE_STRING
            {
            lv_password_10_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

            					newLeafNode(lv_password_10_0, grammarAccess.getDatabaseInfoAccess().getPasswordSTRINGTerminalRuleCall_10_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDatabaseInfoRule());
            					}
            					setWithLastConsumed(
            						current,
            						"password",
            						lv_password_10_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_11=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getDatabaseInfoAccess().getRightCurlyBracketKeyword_11());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDatabaseInfo"


    // $ANTLR start "entryRuleSchemaElement"
    // InternalDBSchemaGen.g:425:1: entryRuleSchemaElement returns [EObject current=null] : iv_ruleSchemaElement= ruleSchemaElement EOF ;
    public final EObject entryRuleSchemaElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSchemaElement = null;


        try {
            // InternalDBSchemaGen.g:425:54: (iv_ruleSchemaElement= ruleSchemaElement EOF )
            // InternalDBSchemaGen.g:426:2: iv_ruleSchemaElement= ruleSchemaElement EOF
            {
             newCompositeNode(grammarAccess.getSchemaElementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSchemaElement=ruleSchemaElement();

            state._fsp--;

             current =iv_ruleSchemaElement; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleSchemaElement"


    // $ANTLR start "ruleSchemaElement"
    // InternalDBSchemaGen.g:432:1: ruleSchemaElement returns [EObject current=null] : (this_Table_0= ruleTable | this_View_1= ruleView | this_Sequence_2= ruleSequence | this_Index_3= ruleIndex | this_AlterCommand_4= ruleAlterCommand | this_DropCommand_5= ruleDropCommand | this_Trigger_6= ruleTrigger | this_StoredProcedure_7= ruleStoredProcedure ) ;
    public final EObject ruleSchemaElement() throws RecognitionException {
        EObject current = null;

        EObject this_Table_0 = null;

        EObject this_View_1 = null;

        EObject this_Sequence_2 = null;

        EObject this_Index_3 = null;

        EObject this_AlterCommand_4 = null;

        EObject this_DropCommand_5 = null;

        EObject this_Trigger_6 = null;

        EObject this_StoredProcedure_7 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:438:2: ( (this_Table_0= ruleTable | this_View_1= ruleView | this_Sequence_2= ruleSequence | this_Index_3= ruleIndex | this_AlterCommand_4= ruleAlterCommand | this_DropCommand_5= ruleDropCommand | this_Trigger_6= ruleTrigger | this_StoredProcedure_7= ruleStoredProcedure ) )
            // InternalDBSchemaGen.g:439:2: (this_Table_0= ruleTable | this_View_1= ruleView | this_Sequence_2= ruleSequence | this_Index_3= ruleIndex | this_AlterCommand_4= ruleAlterCommand | this_DropCommand_5= ruleDropCommand | this_Trigger_6= ruleTrigger | this_StoredProcedure_7= ruleStoredProcedure )
            {
            // InternalDBSchemaGen.g:439:2: (this_Table_0= ruleTable | this_View_1= ruleView | this_Sequence_2= ruleSequence | this_Index_3= ruleIndex | this_AlterCommand_4= ruleAlterCommand | this_DropCommand_5= ruleDropCommand | this_Trigger_6= ruleTrigger | this_StoredProcedure_7= ruleStoredProcedure )
            int alt6=8;
            switch ( input.LA(1) ) {
            case 24:
                {
                alt6=1;
                }
                break;
            case 47:
                {
                alt6=2;
                }
                break;
            case 50:
                {
                alt6=3;
                }
                break;
            case 56:
                {
                alt6=4;
                }
                break;
            case 70:
                {
                alt6=5;
                }
                break;
            case 73:
                {
                alt6=6;
                }
                break;
            case 60:
                {
                alt6=7;
                }
                break;
            case 65:
                {
                alt6=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalDBSchemaGen.g:440:3: this_Table_0= ruleTable
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getTableParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Table_0=ruleTable();

                    state._fsp--;


                    			current = this_Table_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:449:3: this_View_1= ruleView
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getViewParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_View_1=ruleView();

                    state._fsp--;


                    			current = this_View_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:458:3: this_Sequence_2= ruleSequence
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getSequenceParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Sequence_2=ruleSequence();

                    state._fsp--;


                    			current = this_Sequence_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalDBSchemaGen.g:467:3: this_Index_3= ruleIndex
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getIndexParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_Index_3=ruleIndex();

                    state._fsp--;


                    			current = this_Index_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalDBSchemaGen.g:476:3: this_AlterCommand_4= ruleAlterCommand
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getAlterCommandParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_AlterCommand_4=ruleAlterCommand();

                    state._fsp--;


                    			current = this_AlterCommand_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalDBSchemaGen.g:485:3: this_DropCommand_5= ruleDropCommand
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getDropCommandParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_DropCommand_5=ruleDropCommand();

                    state._fsp--;


                    			current = this_DropCommand_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalDBSchemaGen.g:494:3: this_Trigger_6= ruleTrigger
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getTriggerParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_Trigger_6=ruleTrigger();

                    state._fsp--;


                    			current = this_Trigger_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 8 :
                    // InternalDBSchemaGen.g:503:3: this_StoredProcedure_7= ruleStoredProcedure
                    {

                    			newCompositeNode(grammarAccess.getSchemaElementAccess().getStoredProcedureParserRuleCall_7());
                    		
                    pushFollow(FOLLOW_2);
                    this_StoredProcedure_7=ruleStoredProcedure();

                    state._fsp--;


                    			current = this_StoredProcedure_7;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSchemaElement"


    // $ANTLR start "entryRuleTable"
    // InternalDBSchemaGen.g:515:1: entryRuleTable returns [EObject current=null] : iv_ruleTable= ruleTable EOF ;
    public final EObject entryRuleTable() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTable = null;


        try {
            // InternalDBSchemaGen.g:515:46: (iv_ruleTable= ruleTable EOF )
            // InternalDBSchemaGen.g:516:2: iv_ruleTable= ruleTable EOF
            {
             newCompositeNode(grammarAccess.getTableRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTable=ruleTable();

            state._fsp--;

             current =iv_ruleTable; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleTable"


    // $ANTLR start "ruleTable"
    // InternalDBSchemaGen.g:522:1: ruleTable returns [EObject current=null] : (otherlv_0= 'table' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_columns_3_0= ruleColumn ) )* ( (lv_audit_4_0= ruleAuditFeature ) )? ( (lv_constraints_5_0= ruleTableConstraint ) )* otherlv_6= '}' ) ;
    public final EObject ruleTable() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_6=null;
        EObject lv_columns_3_0 = null;

        EObject lv_audit_4_0 = null;

        EObject lv_constraints_5_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:528:2: ( (otherlv_0= 'table' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_columns_3_0= ruleColumn ) )* ( (lv_audit_4_0= ruleAuditFeature ) )? ( (lv_constraints_5_0= ruleTableConstraint ) )* otherlv_6= '}' ) )
            // InternalDBSchemaGen.g:529:2: (otherlv_0= 'table' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_columns_3_0= ruleColumn ) )* ( (lv_audit_4_0= ruleAuditFeature ) )? ( (lv_constraints_5_0= ruleTableConstraint ) )* otherlv_6= '}' )
            {
            // InternalDBSchemaGen.g:529:2: (otherlv_0= 'table' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_columns_3_0= ruleColumn ) )* ( (lv_audit_4_0= ruleAuditFeature ) )? ( (lv_constraints_5_0= ruleTableConstraint ) )* otherlv_6= '}' )
            // InternalDBSchemaGen.g:530:3: otherlv_0= 'table' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_columns_3_0= ruleColumn ) )* ( (lv_audit_4_0= ruleAuditFeature ) )? ( (lv_constraints_5_0= ruleTableConstraint ) )* otherlv_6= '}'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getTableAccess().getTableKeyword_0());
            		
            // InternalDBSchemaGen.g:534:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:535:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:535:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:536:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getTableAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTableRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getTableAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalDBSchemaGen.g:556:3: ( (lv_columns_3_0= ruleColumn ) )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( (LA7_0==RULE_ID) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalDBSchemaGen.g:557:4: (lv_columns_3_0= ruleColumn )
            	    {
            	    // InternalDBSchemaGen.g:557:4: (lv_columns_3_0= ruleColumn )
            	    // InternalDBSchemaGen.g:558:5: lv_columns_3_0= ruleColumn
            	    {

            	    					newCompositeNode(grammarAccess.getTableAccess().getColumnsColumnParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_21);
            	    lv_columns_3_0=ruleColumn();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getTableRule());
            	    					}
            	    					add(
            	    						current,
            	    						"columns",
            	    						lv_columns_3_0,
            	    						"org.xtext.example.dbschema.DBSchemaGen.Column");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            // InternalDBSchemaGen.g:575:3: ( (lv_audit_4_0= ruleAuditFeature ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==25) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalDBSchemaGen.g:576:4: (lv_audit_4_0= ruleAuditFeature )
                    {
                    // InternalDBSchemaGen.g:576:4: (lv_audit_4_0= ruleAuditFeature )
                    // InternalDBSchemaGen.g:577:5: lv_audit_4_0= ruleAuditFeature
                    {

                    					newCompositeNode(grammarAccess.getTableAccess().getAuditAuditFeatureParserRuleCall_4_0());
                    				
                    pushFollow(FOLLOW_22);
                    lv_audit_4_0=ruleAuditFeature();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getTableRule());
                    					}
                    					set(
                    						current,
                    						"audit",
                    						lv_audit_4_0,
                    						"org.xtext.example.dbschema.DBSchemaGen.AuditFeature");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalDBSchemaGen.g:594:3: ( (lv_constraints_5_0= ruleTableConstraint ) )*
            loop9:
            do {
                int alt9=2;
                int LA9_0 = input.LA(1);

                if ( ((LA9_0>=38 && LA9_0<=39)||LA9_0==43) ) {
                    alt9=1;
                }


                switch (alt9) {
            	case 1 :
            	    // InternalDBSchemaGen.g:595:4: (lv_constraints_5_0= ruleTableConstraint )
            	    {
            	    // InternalDBSchemaGen.g:595:4: (lv_constraints_5_0= ruleTableConstraint )
            	    // InternalDBSchemaGen.g:596:5: lv_constraints_5_0= ruleTableConstraint
            	    {

            	    					newCompositeNode(grammarAccess.getTableAccess().getConstraintsTableConstraintParserRuleCall_5_0());
            	    				
            	    pushFollow(FOLLOW_22);
            	    lv_constraints_5_0=ruleTableConstraint();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getTableRule());
            	    					}
            	    					add(
            	    						current,
            	    						"constraints",
            	    						lv_constraints_5_0,
            	    						"org.xtext.example.dbschema.DBSchemaGen.TableConstraint");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop9;
                }
            } while (true);

            otherlv_6=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getTableAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTable"


    // $ANTLR start "entryRuleAuditFeature"
    // InternalDBSchemaGen.g:621:1: entryRuleAuditFeature returns [EObject current=null] : iv_ruleAuditFeature= ruleAuditFeature EOF ;
    public final EObject entryRuleAuditFeature() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAuditFeature = null;


        try {
            // InternalDBSchemaGen.g:621:53: (iv_ruleAuditFeature= ruleAuditFeature EOF )
            // InternalDBSchemaGen.g:622:2: iv_ruleAuditFeature= ruleAuditFeature EOF
            {
             newCompositeNode(grammarAccess.getAuditFeatureRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAuditFeature=ruleAuditFeature();

            state._fsp--;

             current =iv_ruleAuditFeature; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleAuditFeature"


    // $ANTLR start "ruleAuditFeature"
    // InternalDBSchemaGen.g:628:1: ruleAuditFeature returns [EObject current=null] : (otherlv_0= 'enable_audit' (otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')' )? ) ;
    public final EObject ruleAuditFeature() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_columns_3_0=null;
        Token otherlv_4=null;
        Token lv_columns_5_0=null;
        Token otherlv_6=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:634:2: ( (otherlv_0= 'enable_audit' (otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')' )? ) )
            // InternalDBSchemaGen.g:635:2: (otherlv_0= 'enable_audit' (otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')' )? )
            {
            // InternalDBSchemaGen.g:635:2: (otherlv_0= 'enable_audit' (otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')' )? )
            // InternalDBSchemaGen.g:636:3: otherlv_0= 'enable_audit' (otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')' )?
            {
            otherlv_0=(Token)match(input,25,FOLLOW_23); 

            			newLeafNode(otherlv_0, grammarAccess.getAuditFeatureAccess().getEnable_auditKeyword_0());
            		
            // InternalDBSchemaGen.g:640:3: (otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')' )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==26) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalDBSchemaGen.g:641:4: otherlv_1= 'track' otherlv_2= '(' ( (lv_columns_3_0= RULE_ID ) ) (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )* otherlv_6= ')'
                    {
                    otherlv_1=(Token)match(input,26,FOLLOW_24); 

                    				newLeafNode(otherlv_1, grammarAccess.getAuditFeatureAccess().getTrackKeyword_1_0());
                    			
                    otherlv_2=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_2, grammarAccess.getAuditFeatureAccess().getLeftParenthesisKeyword_1_1());
                    			
                    // InternalDBSchemaGen.g:649:4: ( (lv_columns_3_0= RULE_ID ) )
                    // InternalDBSchemaGen.g:650:5: (lv_columns_3_0= RULE_ID )
                    {
                    // InternalDBSchemaGen.g:650:5: (lv_columns_3_0= RULE_ID )
                    // InternalDBSchemaGen.g:651:6: lv_columns_3_0= RULE_ID
                    {
                    lv_columns_3_0=(Token)match(input,RULE_ID,FOLLOW_25); 

                    						newLeafNode(lv_columns_3_0, grammarAccess.getAuditFeatureAccess().getColumnsIDTerminalRuleCall_1_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getAuditFeatureRule());
                    						}
                    						addWithLastConsumed(
                    							current,
                    							"columns",
                    							lv_columns_3_0,
                    							"org.eclipse.xtext.common.Terminals.ID");
                    					

                    }


                    }

                    // InternalDBSchemaGen.g:667:4: (otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) ) )*
                    loop10:
                    do {
                        int alt10=2;
                        int LA10_0 = input.LA(1);

                        if ( (LA10_0==28) ) {
                            alt10=1;
                        }


                        switch (alt10) {
                    	case 1 :
                    	    // InternalDBSchemaGen.g:668:5: otherlv_4= ',' ( (lv_columns_5_0= RULE_ID ) )
                    	    {
                    	    otherlv_4=(Token)match(input,28,FOLLOW_3); 

                    	    					newLeafNode(otherlv_4, grammarAccess.getAuditFeatureAccess().getCommaKeyword_1_3_0());
                    	    				
                    	    // InternalDBSchemaGen.g:672:5: ( (lv_columns_5_0= RULE_ID ) )
                    	    // InternalDBSchemaGen.g:673:6: (lv_columns_5_0= RULE_ID )
                    	    {
                    	    // InternalDBSchemaGen.g:673:6: (lv_columns_5_0= RULE_ID )
                    	    // InternalDBSchemaGen.g:674:7: lv_columns_5_0= RULE_ID
                    	    {
                    	    lv_columns_5_0=(Token)match(input,RULE_ID,FOLLOW_25); 

                    	    							newLeafNode(lv_columns_5_0, grammarAccess.getAuditFeatureAccess().getColumnsIDTerminalRuleCall_1_3_1_0());
                    	    						

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getAuditFeatureRule());
                    	    							}
                    	    							addWithLastConsumed(
                    	    								current,
                    	    								"columns",
                    	    								lv_columns_5_0,
                    	    								"org.eclipse.xtext.common.Terminals.ID");
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop10;
                        }
                    } while (true);

                    otherlv_6=(Token)match(input,29,FOLLOW_2); 

                    				newLeafNode(otherlv_6, grammarAccess.getAuditFeatureAccess().getRightParenthesisKeyword_1_4());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAuditFeature"


    // $ANTLR start "entryRuleColumn"
    // InternalDBSchemaGen.g:700:1: entryRuleColumn returns [EObject current=null] : iv_ruleColumn= ruleColumn EOF ;
    public final EObject entryRuleColumn() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleColumn = null;


        try {
            // InternalDBSchemaGen.g:700:47: (iv_ruleColumn= ruleColumn EOF )
            // InternalDBSchemaGen.g:701:2: iv_ruleColumn= ruleColumn EOF
            {
             newCompositeNode(grammarAccess.getColumnRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleColumn=ruleColumn();

            state._fsp--;

             current =iv_ruleColumn; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleColumn"


    // $ANTLR start "ruleColumn"
    // InternalDBSchemaGen.g:707:1: ruleColumn returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleDataType ) ) ( (lv_constraints_3_0= ruleColumnConstraint ) )* ) ;
    public final EObject ruleColumn() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token otherlv_1=null;
        EObject lv_type_2_0 = null;

        EObject lv_constraints_3_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:713:2: ( ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleDataType ) ) ( (lv_constraints_3_0= ruleColumnConstraint ) )* ) )
            // InternalDBSchemaGen.g:714:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleDataType ) ) ( (lv_constraints_3_0= ruleColumnConstraint ) )* )
            {
            // InternalDBSchemaGen.g:714:2: ( ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleDataType ) ) ( (lv_constraints_3_0= ruleColumnConstraint ) )* )
            // InternalDBSchemaGen.g:715:3: ( (lv_name_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_type_2_0= ruleDataType ) ) ( (lv_constraints_3_0= ruleColumnConstraint ) )*
            {
            // InternalDBSchemaGen.g:715:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalDBSchemaGen.g:716:4: (lv_name_0_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:716:4: (lv_name_0_0= RULE_ID )
            // InternalDBSchemaGen.g:717:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_26); 

            					newLeafNode(lv_name_0_0, grammarAccess.getColumnAccess().getNameIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getColumnRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,30,FOLLOW_27); 

            			newLeafNode(otherlv_1, grammarAccess.getColumnAccess().getColonKeyword_1());
            		
            // InternalDBSchemaGen.g:737:3: ( (lv_type_2_0= ruleDataType ) )
            // InternalDBSchemaGen.g:738:4: (lv_type_2_0= ruleDataType )
            {
            // InternalDBSchemaGen.g:738:4: (lv_type_2_0= ruleDataType )
            // InternalDBSchemaGen.g:739:5: lv_type_2_0= ruleDataType
            {

            					newCompositeNode(grammarAccess.getColumnAccess().getTypeDataTypeParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_28);
            lv_type_2_0=ruleDataType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getColumnRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_2_0,
            						"org.xtext.example.dbschema.DBSchemaGen.DataType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalDBSchemaGen.g:756:3: ( (lv_constraints_3_0= ruleColumnConstraint ) )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( ((LA12_0>=44 && LA12_0<=46)) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // InternalDBSchemaGen.g:757:4: (lv_constraints_3_0= ruleColumnConstraint )
            	    {
            	    // InternalDBSchemaGen.g:757:4: (lv_constraints_3_0= ruleColumnConstraint )
            	    // InternalDBSchemaGen.g:758:5: lv_constraints_3_0= ruleColumnConstraint
            	    {

            	    					newCompositeNode(grammarAccess.getColumnAccess().getConstraintsColumnConstraintParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_28);
            	    lv_constraints_3_0=ruleColumnConstraint();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getColumnRule());
            	    					}
            	    					add(
            	    						current,
            	    						"constraints",
            	    						lv_constraints_3_0,
            	    						"org.xtext.example.dbschema.DBSchemaGen.ColumnConstraint");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleColumn"


    // $ANTLR start "entryRuleDataType"
    // InternalDBSchemaGen.g:779:1: entryRuleDataType returns [EObject current=null] : iv_ruleDataType= ruleDataType EOF ;
    public final EObject entryRuleDataType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDataType = null;


        try {
            // InternalDBSchemaGen.g:779:49: (iv_ruleDataType= ruleDataType EOF )
            // InternalDBSchemaGen.g:780:2: iv_ruleDataType= ruleDataType EOF
            {
             newCompositeNode(grammarAccess.getDataTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDataType=ruleDataType();

            state._fsp--;

             current =iv_ruleDataType; 
            match(input,EOF,FOLLOW_2); 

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
    // InternalDBSchemaGen.g:786:1: ruleDataType returns [EObject current=null] : (this_SimpleType_0= ruleSimpleType | this_SizedType_1= ruleSizedType ) ;
    public final EObject ruleDataType() throws RecognitionException {
        EObject current = null;

        EObject this_SimpleType_0 = null;

        EObject this_SizedType_1 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:792:2: ( (this_SimpleType_0= ruleSimpleType | this_SizedType_1= ruleSizedType ) )
            // InternalDBSchemaGen.g:793:2: (this_SimpleType_0= ruleSimpleType | this_SizedType_1= ruleSizedType )
            {
            // InternalDBSchemaGen.g:793:2: (this_SimpleType_0= ruleSimpleType | this_SizedType_1= ruleSizedType )
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( ((LA13_0>=31 && LA13_0<=35)) ) {
                alt13=1;
            }
            else if ( ((LA13_0>=36 && LA13_0<=37)) ) {
                alt13=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }
            switch (alt13) {
                case 1 :
                    // InternalDBSchemaGen.g:794:3: this_SimpleType_0= ruleSimpleType
                    {

                    			newCompositeNode(grammarAccess.getDataTypeAccess().getSimpleTypeParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_SimpleType_0=ruleSimpleType();

                    state._fsp--;


                    			current = this_SimpleType_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:803:3: this_SizedType_1= ruleSizedType
                    {

                    			newCompositeNode(grammarAccess.getDataTypeAccess().getSizedTypeParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_SizedType_1=ruleSizedType();

                    state._fsp--;


                    			current = this_SizedType_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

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


    // $ANTLR start "entryRuleSimpleType"
    // InternalDBSchemaGen.g:815:1: entryRuleSimpleType returns [EObject current=null] : iv_ruleSimpleType= ruleSimpleType EOF ;
    public final EObject entryRuleSimpleType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimpleType = null;


        try {
            // InternalDBSchemaGen.g:815:51: (iv_ruleSimpleType= ruleSimpleType EOF )
            // InternalDBSchemaGen.g:816:2: iv_ruleSimpleType= ruleSimpleType EOF
            {
             newCompositeNode(grammarAccess.getSimpleTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimpleType=ruleSimpleType();

            state._fsp--;

             current =iv_ruleSimpleType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleSimpleType"


    // $ANTLR start "ruleSimpleType"
    // InternalDBSchemaGen.g:822:1: ruleSimpleType returns [EObject current=null] : ( ( (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' ) ) ) ;
    public final EObject ruleSimpleType() throws RecognitionException {
        EObject current = null;

        Token lv_type_0_1=null;
        Token lv_type_0_2=null;
        Token lv_type_0_3=null;
        Token lv_type_0_4=null;
        Token lv_type_0_5=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:828:2: ( ( ( (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' ) ) ) )
            // InternalDBSchemaGen.g:829:2: ( ( (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' ) ) )
            {
            // InternalDBSchemaGen.g:829:2: ( ( (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' ) ) )
            // InternalDBSchemaGen.g:830:3: ( (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' ) )
            {
            // InternalDBSchemaGen.g:830:3: ( (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' ) )
            // InternalDBSchemaGen.g:831:4: (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' )
            {
            // InternalDBSchemaGen.g:831:4: (lv_type_0_1= 'INTEGER' | lv_type_0_2= 'BOOL' | lv_type_0_3= 'DATE' | lv_type_0_4= 'TIMESTAMP' | lv_type_0_5= 'TEXT' )
            int alt14=5;
            switch ( input.LA(1) ) {
            case 31:
                {
                alt14=1;
                }
                break;
            case 32:
                {
                alt14=2;
                }
                break;
            case 33:
                {
                alt14=3;
                }
                break;
            case 34:
                {
                alt14=4;
                }
                break;
            case 35:
                {
                alt14=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }

            switch (alt14) {
                case 1 :
                    // InternalDBSchemaGen.g:832:5: lv_type_0_1= 'INTEGER'
                    {
                    lv_type_0_1=(Token)match(input,31,FOLLOW_2); 

                    					newLeafNode(lv_type_0_1, grammarAccess.getSimpleTypeAccess().getTypeINTEGERKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getSimpleTypeRule());
                    					}
                    					setWithLastConsumed(current, "type", lv_type_0_1, null);
                    				

                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:843:5: lv_type_0_2= 'BOOL'
                    {
                    lv_type_0_2=(Token)match(input,32,FOLLOW_2); 

                    					newLeafNode(lv_type_0_2, grammarAccess.getSimpleTypeAccess().getTypeBOOLKeyword_0_1());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getSimpleTypeRule());
                    					}
                    					setWithLastConsumed(current, "type", lv_type_0_2, null);
                    				

                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:854:5: lv_type_0_3= 'DATE'
                    {
                    lv_type_0_3=(Token)match(input,33,FOLLOW_2); 

                    					newLeafNode(lv_type_0_3, grammarAccess.getSimpleTypeAccess().getTypeDATEKeyword_0_2());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getSimpleTypeRule());
                    					}
                    					setWithLastConsumed(current, "type", lv_type_0_3, null);
                    				

                    }
                    break;
                case 4 :
                    // InternalDBSchemaGen.g:865:5: lv_type_0_4= 'TIMESTAMP'
                    {
                    lv_type_0_4=(Token)match(input,34,FOLLOW_2); 

                    					newLeafNode(lv_type_0_4, grammarAccess.getSimpleTypeAccess().getTypeTIMESTAMPKeyword_0_3());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getSimpleTypeRule());
                    					}
                    					setWithLastConsumed(current, "type", lv_type_0_4, null);
                    				

                    }
                    break;
                case 5 :
                    // InternalDBSchemaGen.g:876:5: lv_type_0_5= 'TEXT'
                    {
                    lv_type_0_5=(Token)match(input,35,FOLLOW_2); 

                    					newLeafNode(lv_type_0_5, grammarAccess.getSimpleTypeAccess().getTypeTEXTKeyword_0_4());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getSimpleTypeRule());
                    					}
                    					setWithLastConsumed(current, "type", lv_type_0_5, null);
                    				

                    }
                    break;

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimpleType"


    // $ANTLR start "entryRuleSizedType"
    // InternalDBSchemaGen.g:892:1: entryRuleSizedType returns [EObject current=null] : iv_ruleSizedType= ruleSizedType EOF ;
    public final EObject entryRuleSizedType() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSizedType = null;


        try {
            // InternalDBSchemaGen.g:892:50: (iv_ruleSizedType= ruleSizedType EOF )
            // InternalDBSchemaGen.g:893:2: iv_ruleSizedType= ruleSizedType EOF
            {
             newCompositeNode(grammarAccess.getSizedTypeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSizedType=ruleSizedType();

            state._fsp--;

             current =iv_ruleSizedType; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleSizedType"


    // $ANTLR start "ruleSizedType"
    // InternalDBSchemaGen.g:899:1: ruleSizedType returns [EObject current=null] : ( ( ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')' ) | ( ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')' ) ) ;
    public final EObject ruleSizedType() throws RecognitionException {
        EObject current = null;

        Token lv_type_0_0=null;
        Token otherlv_1=null;
        Token lv_size_2_0=null;
        Token otherlv_3=null;
        Token lv_type_4_0=null;
        Token otherlv_5=null;
        Token lv_precision_6_0=null;
        Token otherlv_7=null;
        Token lv_scale_8_0=null;
        Token otherlv_9=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:905:2: ( ( ( ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')' ) | ( ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')' ) ) )
            // InternalDBSchemaGen.g:906:2: ( ( ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')' ) | ( ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')' ) )
            {
            // InternalDBSchemaGen.g:906:2: ( ( ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')' ) | ( ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')' ) )
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==36) ) {
                alt15=1;
            }
            else if ( (LA15_0==37) ) {
                alt15=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }
            switch (alt15) {
                case 1 :
                    // InternalDBSchemaGen.g:907:3: ( ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')' )
                    {
                    // InternalDBSchemaGen.g:907:3: ( ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')' )
                    // InternalDBSchemaGen.g:908:4: ( (lv_type_0_0= 'VARCHAR' ) ) otherlv_1= '(' ( (lv_size_2_0= RULE_INT ) ) otherlv_3= ')'
                    {
                    // InternalDBSchemaGen.g:908:4: ( (lv_type_0_0= 'VARCHAR' ) )
                    // InternalDBSchemaGen.g:909:5: (lv_type_0_0= 'VARCHAR' )
                    {
                    // InternalDBSchemaGen.g:909:5: (lv_type_0_0= 'VARCHAR' )
                    // InternalDBSchemaGen.g:910:6: lv_type_0_0= 'VARCHAR'
                    {
                    lv_type_0_0=(Token)match(input,36,FOLLOW_24); 

                    						newLeafNode(lv_type_0_0, grammarAccess.getSizedTypeAccess().getTypeVARCHARKeyword_0_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSizedTypeRule());
                    						}
                    						setWithLastConsumed(current, "type", lv_type_0_0, "VARCHAR");
                    					

                    }


                    }

                    otherlv_1=(Token)match(input,27,FOLLOW_18); 

                    				newLeafNode(otherlv_1, grammarAccess.getSizedTypeAccess().getLeftParenthesisKeyword_0_1());
                    			
                    // InternalDBSchemaGen.g:926:4: ( (lv_size_2_0= RULE_INT ) )
                    // InternalDBSchemaGen.g:927:5: (lv_size_2_0= RULE_INT )
                    {
                    // InternalDBSchemaGen.g:927:5: (lv_size_2_0= RULE_INT )
                    // InternalDBSchemaGen.g:928:6: lv_size_2_0= RULE_INT
                    {
                    lv_size_2_0=(Token)match(input,RULE_INT,FOLLOW_29); 

                    						newLeafNode(lv_size_2_0, grammarAccess.getSizedTypeAccess().getSizeINTTerminalRuleCall_0_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSizedTypeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"size",
                    							lv_size_2_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_3=(Token)match(input,29,FOLLOW_2); 

                    				newLeafNode(otherlv_3, grammarAccess.getSizedTypeAccess().getRightParenthesisKeyword_0_3());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:950:3: ( ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')' )
                    {
                    // InternalDBSchemaGen.g:950:3: ( ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')' )
                    // InternalDBSchemaGen.g:951:4: ( (lv_type_4_0= 'DECIMAL' ) ) otherlv_5= '(' ( (lv_precision_6_0= RULE_INT ) ) otherlv_7= ',' ( (lv_scale_8_0= RULE_INT ) ) otherlv_9= ')'
                    {
                    // InternalDBSchemaGen.g:951:4: ( (lv_type_4_0= 'DECIMAL' ) )
                    // InternalDBSchemaGen.g:952:5: (lv_type_4_0= 'DECIMAL' )
                    {
                    // InternalDBSchemaGen.g:952:5: (lv_type_4_0= 'DECIMAL' )
                    // InternalDBSchemaGen.g:953:6: lv_type_4_0= 'DECIMAL'
                    {
                    lv_type_4_0=(Token)match(input,37,FOLLOW_24); 

                    						newLeafNode(lv_type_4_0, grammarAccess.getSizedTypeAccess().getTypeDECIMALKeyword_1_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSizedTypeRule());
                    						}
                    						setWithLastConsumed(current, "type", lv_type_4_0, "DECIMAL");
                    					

                    }


                    }

                    otherlv_5=(Token)match(input,27,FOLLOW_18); 

                    				newLeafNode(otherlv_5, grammarAccess.getSizedTypeAccess().getLeftParenthesisKeyword_1_1());
                    			
                    // InternalDBSchemaGen.g:969:4: ( (lv_precision_6_0= RULE_INT ) )
                    // InternalDBSchemaGen.g:970:5: (lv_precision_6_0= RULE_INT )
                    {
                    // InternalDBSchemaGen.g:970:5: (lv_precision_6_0= RULE_INT )
                    // InternalDBSchemaGen.g:971:6: lv_precision_6_0= RULE_INT
                    {
                    lv_precision_6_0=(Token)match(input,RULE_INT,FOLLOW_30); 

                    						newLeafNode(lv_precision_6_0, grammarAccess.getSizedTypeAccess().getPrecisionINTTerminalRuleCall_1_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSizedTypeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"precision",
                    							lv_precision_6_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_7=(Token)match(input,28,FOLLOW_18); 

                    				newLeafNode(otherlv_7, grammarAccess.getSizedTypeAccess().getCommaKeyword_1_3());
                    			
                    // InternalDBSchemaGen.g:991:4: ( (lv_scale_8_0= RULE_INT ) )
                    // InternalDBSchemaGen.g:992:5: (lv_scale_8_0= RULE_INT )
                    {
                    // InternalDBSchemaGen.g:992:5: (lv_scale_8_0= RULE_INT )
                    // InternalDBSchemaGen.g:993:6: lv_scale_8_0= RULE_INT
                    {
                    lv_scale_8_0=(Token)match(input,RULE_INT,FOLLOW_29); 

                    						newLeafNode(lv_scale_8_0, grammarAccess.getSizedTypeAccess().getScaleINTTerminalRuleCall_1_4_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSizedTypeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"scale",
                    							lv_scale_8_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_9=(Token)match(input,29,FOLLOW_2); 

                    				newLeafNode(otherlv_9, grammarAccess.getSizedTypeAccess().getRightParenthesisKeyword_1_5());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSizedType"


    // $ANTLR start "entryRuleTableConstraint"
    // InternalDBSchemaGen.g:1018:1: entryRuleTableConstraint returns [EObject current=null] : iv_ruleTableConstraint= ruleTableConstraint EOF ;
    public final EObject entryRuleTableConstraint() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTableConstraint = null;


        try {
            // InternalDBSchemaGen.g:1018:56: (iv_ruleTableConstraint= ruleTableConstraint EOF )
            // InternalDBSchemaGen.g:1019:2: iv_ruleTableConstraint= ruleTableConstraint EOF
            {
             newCompositeNode(grammarAccess.getTableConstraintRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTableConstraint=ruleTableConstraint();

            state._fsp--;

             current =iv_ruleTableConstraint; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleTableConstraint"


    // $ANTLR start "ruleTableConstraint"
    // InternalDBSchemaGen.g:1025:1: ruleTableConstraint returns [EObject current=null] : (this_PrimaryKey_0= rulePrimaryKey | this_ForeignKey_1= ruleForeignKey | this_UniqueConstraint_2= ruleUniqueConstraint ) ;
    public final EObject ruleTableConstraint() throws RecognitionException {
        EObject current = null;

        EObject this_PrimaryKey_0 = null;

        EObject this_ForeignKey_1 = null;

        EObject this_UniqueConstraint_2 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1031:2: ( (this_PrimaryKey_0= rulePrimaryKey | this_ForeignKey_1= ruleForeignKey | this_UniqueConstraint_2= ruleUniqueConstraint ) )
            // InternalDBSchemaGen.g:1032:2: (this_PrimaryKey_0= rulePrimaryKey | this_ForeignKey_1= ruleForeignKey | this_UniqueConstraint_2= ruleUniqueConstraint )
            {
            // InternalDBSchemaGen.g:1032:2: (this_PrimaryKey_0= rulePrimaryKey | this_ForeignKey_1= ruleForeignKey | this_UniqueConstraint_2= ruleUniqueConstraint )
            int alt16=3;
            switch ( input.LA(1) ) {
            case 38:
                {
                alt16=1;
                }
                break;
            case 39:
                {
                alt16=2;
                }
                break;
            case 43:
                {
                alt16=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }

            switch (alt16) {
                case 1 :
                    // InternalDBSchemaGen.g:1033:3: this_PrimaryKey_0= rulePrimaryKey
                    {

                    			newCompositeNode(grammarAccess.getTableConstraintAccess().getPrimaryKeyParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_PrimaryKey_0=rulePrimaryKey();

                    state._fsp--;


                    			current = this_PrimaryKey_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1042:3: this_ForeignKey_1= ruleForeignKey
                    {

                    			newCompositeNode(grammarAccess.getTableConstraintAccess().getForeignKeyParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_ForeignKey_1=ruleForeignKey();

                    state._fsp--;


                    			current = this_ForeignKey_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1051:3: this_UniqueConstraint_2= ruleUniqueConstraint
                    {

                    			newCompositeNode(grammarAccess.getTableConstraintAccess().getUniqueConstraintParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_UniqueConstraint_2=ruleUniqueConstraint();

                    state._fsp--;


                    			current = this_UniqueConstraint_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTableConstraint"


    // $ANTLR start "entryRulePrimaryKey"
    // InternalDBSchemaGen.g:1063:1: entryRulePrimaryKey returns [EObject current=null] : iv_rulePrimaryKey= rulePrimaryKey EOF ;
    public final EObject entryRulePrimaryKey() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrimaryKey = null;


        try {
            // InternalDBSchemaGen.g:1063:51: (iv_rulePrimaryKey= rulePrimaryKey EOF )
            // InternalDBSchemaGen.g:1064:2: iv_rulePrimaryKey= rulePrimaryKey EOF
            {
             newCompositeNode(grammarAccess.getPrimaryKeyRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePrimaryKey=rulePrimaryKey();

            state._fsp--;

             current =iv_rulePrimaryKey; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRulePrimaryKey"


    // $ANTLR start "rulePrimaryKey"
    // InternalDBSchemaGen.g:1070:1: rulePrimaryKey returns [EObject current=null] : (otherlv_0= 'primary_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' ) ;
    public final EObject rulePrimaryKey() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:1076:2: ( (otherlv_0= 'primary_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' ) )
            // InternalDBSchemaGen.g:1077:2: (otherlv_0= 'primary_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' )
            {
            // InternalDBSchemaGen.g:1077:2: (otherlv_0= 'primary_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' )
            // InternalDBSchemaGen.g:1078:3: otherlv_0= 'primary_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,38,FOLLOW_24); 

            			newLeafNode(otherlv_0, grammarAccess.getPrimaryKeyAccess().getPrimary_keyKeyword_0());
            		
            otherlv_1=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getPrimaryKeyAccess().getLeftParenthesisKeyword_1());
            		
            // InternalDBSchemaGen.g:1086:3: ( (otherlv_2= RULE_ID ) )
            // InternalDBSchemaGen.g:1087:4: (otherlv_2= RULE_ID )
            {
            // InternalDBSchemaGen.g:1087:4: (otherlv_2= RULE_ID )
            // InternalDBSchemaGen.g:1088:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPrimaryKeyRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_29); 

            					newLeafNode(otherlv_2, grammarAccess.getPrimaryKeyAccess().getColumnColumnCrossReference_2_0());
            				

            }


            }

            otherlv_3=(Token)match(input,29,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getPrimaryKeyAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrimaryKey"


    // $ANTLR start "entryRuleForeignKey"
    // InternalDBSchemaGen.g:1107:1: entryRuleForeignKey returns [EObject current=null] : iv_ruleForeignKey= ruleForeignKey EOF ;
    public final EObject entryRuleForeignKey() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleForeignKey = null;


        try {
            // InternalDBSchemaGen.g:1107:51: (iv_ruleForeignKey= ruleForeignKey EOF )
            // InternalDBSchemaGen.g:1108:2: iv_ruleForeignKey= ruleForeignKey EOF
            {
             newCompositeNode(grammarAccess.getForeignKeyRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleForeignKey=ruleForeignKey();

            state._fsp--;

             current =iv_ruleForeignKey; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleForeignKey"


    // $ANTLR start "ruleForeignKey"
    // InternalDBSchemaGen.g:1114:1: ruleForeignKey returns [EObject current=null] : (otherlv_0= 'foreign_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' otherlv_4= 'references' ( (otherlv_5= RULE_ID ) ) otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) otherlv_8= ')' (otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) ) )? (otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) ) )? ) ;
    public final EObject ruleForeignKey() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Enumerator lv_onDelete_10_0 = null;

        Enumerator lv_onUpdate_12_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1120:2: ( (otherlv_0= 'foreign_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' otherlv_4= 'references' ( (otherlv_5= RULE_ID ) ) otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) otherlv_8= ')' (otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) ) )? (otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) ) )? ) )
            // InternalDBSchemaGen.g:1121:2: (otherlv_0= 'foreign_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' otherlv_4= 'references' ( (otherlv_5= RULE_ID ) ) otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) otherlv_8= ')' (otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) ) )? (otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) ) )? )
            {
            // InternalDBSchemaGen.g:1121:2: (otherlv_0= 'foreign_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' otherlv_4= 'references' ( (otherlv_5= RULE_ID ) ) otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) otherlv_8= ')' (otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) ) )? (otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) ) )? )
            // InternalDBSchemaGen.g:1122:3: otherlv_0= 'foreign_key' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' otherlv_4= 'references' ( (otherlv_5= RULE_ID ) ) otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) otherlv_8= ')' (otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) ) )? (otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) ) )?
            {
            otherlv_0=(Token)match(input,39,FOLLOW_24); 

            			newLeafNode(otherlv_0, grammarAccess.getForeignKeyAccess().getForeign_keyKeyword_0());
            		
            otherlv_1=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getForeignKeyAccess().getLeftParenthesisKeyword_1());
            		
            // InternalDBSchemaGen.g:1130:3: ( (otherlv_2= RULE_ID ) )
            // InternalDBSchemaGen.g:1131:4: (otherlv_2= RULE_ID )
            {
            // InternalDBSchemaGen.g:1131:4: (otherlv_2= RULE_ID )
            // InternalDBSchemaGen.g:1132:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getForeignKeyRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_29); 

            					newLeafNode(otherlv_2, grammarAccess.getForeignKeyAccess().getColumnColumnCrossReference_2_0());
            				

            }


            }

            otherlv_3=(Token)match(input,29,FOLLOW_31); 

            			newLeafNode(otherlv_3, grammarAccess.getForeignKeyAccess().getRightParenthesisKeyword_3());
            		
            otherlv_4=(Token)match(input,40,FOLLOW_3); 

            			newLeafNode(otherlv_4, grammarAccess.getForeignKeyAccess().getReferencesKeyword_4());
            		
            // InternalDBSchemaGen.g:1151:3: ( (otherlv_5= RULE_ID ) )
            // InternalDBSchemaGen.g:1152:4: (otherlv_5= RULE_ID )
            {
            // InternalDBSchemaGen.g:1152:4: (otherlv_5= RULE_ID )
            // InternalDBSchemaGen.g:1153:5: otherlv_5= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getForeignKeyRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(otherlv_5, grammarAccess.getForeignKeyAccess().getTableTableCrossReference_5_0());
            				

            }


            }

            otherlv_6=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_6, grammarAccess.getForeignKeyAccess().getLeftParenthesisKeyword_6());
            		
            // InternalDBSchemaGen.g:1168:3: ( (otherlv_7= RULE_ID ) )
            // InternalDBSchemaGen.g:1169:4: (otherlv_7= RULE_ID )
            {
            // InternalDBSchemaGen.g:1169:4: (otherlv_7= RULE_ID )
            // InternalDBSchemaGen.g:1170:5: otherlv_7= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getForeignKeyRule());
            					}
            				
            otherlv_7=(Token)match(input,RULE_ID,FOLLOW_29); 

            					newLeafNode(otherlv_7, grammarAccess.getForeignKeyAccess().getRefColumnColumnCrossReference_7_0());
            				

            }


            }

            otherlv_8=(Token)match(input,29,FOLLOW_32); 

            			newLeafNode(otherlv_8, grammarAccess.getForeignKeyAccess().getRightParenthesisKeyword_8());
            		
            // InternalDBSchemaGen.g:1185:3: (otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) ) )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==41) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalDBSchemaGen.g:1186:4: otherlv_9= 'on_delete' ( (lv_onDelete_10_0= ruleReferentialAction ) )
                    {
                    otherlv_9=(Token)match(input,41,FOLLOW_33); 

                    				newLeafNode(otherlv_9, grammarAccess.getForeignKeyAccess().getOn_deleteKeyword_9_0());
                    			
                    // InternalDBSchemaGen.g:1190:4: ( (lv_onDelete_10_0= ruleReferentialAction ) )
                    // InternalDBSchemaGen.g:1191:5: (lv_onDelete_10_0= ruleReferentialAction )
                    {
                    // InternalDBSchemaGen.g:1191:5: (lv_onDelete_10_0= ruleReferentialAction )
                    // InternalDBSchemaGen.g:1192:6: lv_onDelete_10_0= ruleReferentialAction
                    {

                    						newCompositeNode(grammarAccess.getForeignKeyAccess().getOnDeleteReferentialActionEnumRuleCall_9_1_0());
                    					
                    pushFollow(FOLLOW_34);
                    lv_onDelete_10_0=ruleReferentialAction();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getForeignKeyRule());
                    						}
                    						set(
                    							current,
                    							"onDelete",
                    							lv_onDelete_10_0,
                    							"org.xtext.example.dbschema.DBSchemaGen.ReferentialAction");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDBSchemaGen.g:1210:3: (otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) ) )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==42) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalDBSchemaGen.g:1211:4: otherlv_11= 'on_update' ( (lv_onUpdate_12_0= ruleReferentialAction ) )
                    {
                    otherlv_11=(Token)match(input,42,FOLLOW_33); 

                    				newLeafNode(otherlv_11, grammarAccess.getForeignKeyAccess().getOn_updateKeyword_10_0());
                    			
                    // InternalDBSchemaGen.g:1215:4: ( (lv_onUpdate_12_0= ruleReferentialAction ) )
                    // InternalDBSchemaGen.g:1216:5: (lv_onUpdate_12_0= ruleReferentialAction )
                    {
                    // InternalDBSchemaGen.g:1216:5: (lv_onUpdate_12_0= ruleReferentialAction )
                    // InternalDBSchemaGen.g:1217:6: lv_onUpdate_12_0= ruleReferentialAction
                    {

                    						newCompositeNode(grammarAccess.getForeignKeyAccess().getOnUpdateReferentialActionEnumRuleCall_10_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_onUpdate_12_0=ruleReferentialAction();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getForeignKeyRule());
                    						}
                    						set(
                    							current,
                    							"onUpdate",
                    							lv_onUpdate_12_0,
                    							"org.xtext.example.dbschema.DBSchemaGen.ReferentialAction");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleForeignKey"


    // $ANTLR start "entryRuleUniqueConstraint"
    // InternalDBSchemaGen.g:1239:1: entryRuleUniqueConstraint returns [EObject current=null] : iv_ruleUniqueConstraint= ruleUniqueConstraint EOF ;
    public final EObject entryRuleUniqueConstraint() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUniqueConstraint = null;


        try {
            // InternalDBSchemaGen.g:1239:57: (iv_ruleUniqueConstraint= ruleUniqueConstraint EOF )
            // InternalDBSchemaGen.g:1240:2: iv_ruleUniqueConstraint= ruleUniqueConstraint EOF
            {
             newCompositeNode(grammarAccess.getUniqueConstraintRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleUniqueConstraint=ruleUniqueConstraint();

            state._fsp--;

             current =iv_ruleUniqueConstraint; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleUniqueConstraint"


    // $ANTLR start "ruleUniqueConstraint"
    // InternalDBSchemaGen.g:1246:1: ruleUniqueConstraint returns [EObject current=null] : (otherlv_0= 'unique' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' ) ;
    public final EObject ruleUniqueConstraint() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:1252:2: ( (otherlv_0= 'unique' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' ) )
            // InternalDBSchemaGen.g:1253:2: (otherlv_0= 'unique' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' )
            {
            // InternalDBSchemaGen.g:1253:2: (otherlv_0= 'unique' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')' )
            // InternalDBSchemaGen.g:1254:3: otherlv_0= 'unique' otherlv_1= '(' ( (otherlv_2= RULE_ID ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,43,FOLLOW_24); 

            			newLeafNode(otherlv_0, grammarAccess.getUniqueConstraintAccess().getUniqueKeyword_0());
            		
            otherlv_1=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getUniqueConstraintAccess().getLeftParenthesisKeyword_1());
            		
            // InternalDBSchemaGen.g:1262:3: ( (otherlv_2= RULE_ID ) )
            // InternalDBSchemaGen.g:1263:4: (otherlv_2= RULE_ID )
            {
            // InternalDBSchemaGen.g:1263:4: (otherlv_2= RULE_ID )
            // InternalDBSchemaGen.g:1264:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getUniqueConstraintRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_29); 

            					newLeafNode(otherlv_2, grammarAccess.getUniqueConstraintAccess().getColumnColumnCrossReference_2_0());
            				

            }


            }

            otherlv_3=(Token)match(input,29,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getUniqueConstraintAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUniqueConstraint"


    // $ANTLR start "entryRuleColumnConstraint"
    // InternalDBSchemaGen.g:1283:1: entryRuleColumnConstraint returns [EObject current=null] : iv_ruleColumnConstraint= ruleColumnConstraint EOF ;
    public final EObject entryRuleColumnConstraint() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleColumnConstraint = null;


        try {
            // InternalDBSchemaGen.g:1283:57: (iv_ruleColumnConstraint= ruleColumnConstraint EOF )
            // InternalDBSchemaGen.g:1284:2: iv_ruleColumnConstraint= ruleColumnConstraint EOF
            {
             newCompositeNode(grammarAccess.getColumnConstraintRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleColumnConstraint=ruleColumnConstraint();

            state._fsp--;

             current =iv_ruleColumnConstraint; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleColumnConstraint"


    // $ANTLR start "ruleColumnConstraint"
    // InternalDBSchemaGen.g:1290:1: ruleColumnConstraint returns [EObject current=null] : ( ( (lv_NotNull_0_0= 'not_null' ) ) | ( (lv_AutoIncrement_1_0= 'auto_increment' ) ) | ( ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) ) ) ) ;
    public final EObject ruleColumnConstraint() throws RecognitionException {
        EObject current = null;

        Token lv_NotNull_0_0=null;
        Token lv_AutoIncrement_1_0=null;
        Token lv_Default_2_0=null;
        Token lv_value_3_0=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:1296:2: ( ( ( (lv_NotNull_0_0= 'not_null' ) ) | ( (lv_AutoIncrement_1_0= 'auto_increment' ) ) | ( ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) ) ) ) )
            // InternalDBSchemaGen.g:1297:2: ( ( (lv_NotNull_0_0= 'not_null' ) ) | ( (lv_AutoIncrement_1_0= 'auto_increment' ) ) | ( ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) ) ) )
            {
            // InternalDBSchemaGen.g:1297:2: ( ( (lv_NotNull_0_0= 'not_null' ) ) | ( (lv_AutoIncrement_1_0= 'auto_increment' ) ) | ( ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) ) ) )
            int alt19=3;
            switch ( input.LA(1) ) {
            case 44:
                {
                alt19=1;
                }
                break;
            case 45:
                {
                alt19=2;
                }
                break;
            case 46:
                {
                alt19=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }

            switch (alt19) {
                case 1 :
                    // InternalDBSchemaGen.g:1298:3: ( (lv_NotNull_0_0= 'not_null' ) )
                    {
                    // InternalDBSchemaGen.g:1298:3: ( (lv_NotNull_0_0= 'not_null' ) )
                    // InternalDBSchemaGen.g:1299:4: (lv_NotNull_0_0= 'not_null' )
                    {
                    // InternalDBSchemaGen.g:1299:4: (lv_NotNull_0_0= 'not_null' )
                    // InternalDBSchemaGen.g:1300:5: lv_NotNull_0_0= 'not_null'
                    {
                    lv_NotNull_0_0=(Token)match(input,44,FOLLOW_2); 

                    					newLeafNode(lv_NotNull_0_0, grammarAccess.getColumnConstraintAccess().getNotNullNot_nullKeyword_0_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getColumnConstraintRule());
                    					}
                    					setWithLastConsumed(current, "NotNull", lv_NotNull_0_0, "not_null");
                    				

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1313:3: ( (lv_AutoIncrement_1_0= 'auto_increment' ) )
                    {
                    // InternalDBSchemaGen.g:1313:3: ( (lv_AutoIncrement_1_0= 'auto_increment' ) )
                    // InternalDBSchemaGen.g:1314:4: (lv_AutoIncrement_1_0= 'auto_increment' )
                    {
                    // InternalDBSchemaGen.g:1314:4: (lv_AutoIncrement_1_0= 'auto_increment' )
                    // InternalDBSchemaGen.g:1315:5: lv_AutoIncrement_1_0= 'auto_increment'
                    {
                    lv_AutoIncrement_1_0=(Token)match(input,45,FOLLOW_2); 

                    					newLeafNode(lv_AutoIncrement_1_0, grammarAccess.getColumnConstraintAccess().getAutoIncrementAuto_incrementKeyword_1_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getColumnConstraintRule());
                    					}
                    					setWithLastConsumed(current, "AutoIncrement", lv_AutoIncrement_1_0, "auto_increment");
                    				

                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1328:3: ( ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) ) )
                    {
                    // InternalDBSchemaGen.g:1328:3: ( ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) ) )
                    // InternalDBSchemaGen.g:1329:4: ( (lv_Default_2_0= 'default' ) ) ( (lv_value_3_0= RULE_STRING ) )
                    {
                    // InternalDBSchemaGen.g:1329:4: ( (lv_Default_2_0= 'default' ) )
                    // InternalDBSchemaGen.g:1330:5: (lv_Default_2_0= 'default' )
                    {
                    // InternalDBSchemaGen.g:1330:5: (lv_Default_2_0= 'default' )
                    // InternalDBSchemaGen.g:1331:6: lv_Default_2_0= 'default'
                    {
                    lv_Default_2_0=(Token)match(input,46,FOLLOW_11); 

                    						newLeafNode(lv_Default_2_0, grammarAccess.getColumnConstraintAccess().getDefaultDefaultKeyword_2_0_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getColumnConstraintRule());
                    						}
                    						setWithLastConsumed(current, "Default", lv_Default_2_0, "default");
                    					

                    }


                    }

                    // InternalDBSchemaGen.g:1343:4: ( (lv_value_3_0= RULE_STRING ) )
                    // InternalDBSchemaGen.g:1344:5: (lv_value_3_0= RULE_STRING )
                    {
                    // InternalDBSchemaGen.g:1344:5: (lv_value_3_0= RULE_STRING )
                    // InternalDBSchemaGen.g:1345:6: lv_value_3_0= RULE_STRING
                    {
                    lv_value_3_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    						newLeafNode(lv_value_3_0, grammarAccess.getColumnConstraintAccess().getValueSTRINGTerminalRuleCall_2_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getColumnConstraintRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"value",
                    							lv_value_3_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleColumnConstraint"


    // $ANTLR start "entryRuleView"
    // InternalDBSchemaGen.g:1366:1: entryRuleView returns [EObject current=null] : iv_ruleView= ruleView EOF ;
    public final EObject entryRuleView() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleView = null;


        try {
            // InternalDBSchemaGen.g:1366:45: (iv_ruleView= ruleView EOF )
            // InternalDBSchemaGen.g:1367:2: iv_ruleView= ruleView EOF
            {
             newCompositeNode(grammarAccess.getViewRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleView=ruleView();

            state._fsp--;

             current =iv_ruleView; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleView"


    // $ANTLR start "ruleView"
    // InternalDBSchemaGen.g:1373:1: ruleView returns [EObject current=null] : (otherlv_0= 'view' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'select' ( (lv_query_4_0= RULE_STRING ) ) (otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) ) )? otherlv_7= '}' ) ;
    public final EObject ruleView() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_query_4_0=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Enumerator lv_isMaterialized_6_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1379:2: ( (otherlv_0= 'view' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'select' ( (lv_query_4_0= RULE_STRING ) ) (otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) ) )? otherlv_7= '}' ) )
            // InternalDBSchemaGen.g:1380:2: (otherlv_0= 'view' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'select' ( (lv_query_4_0= RULE_STRING ) ) (otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) ) )? otherlv_7= '}' )
            {
            // InternalDBSchemaGen.g:1380:2: (otherlv_0= 'view' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'select' ( (lv_query_4_0= RULE_STRING ) ) (otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) ) )? otherlv_7= '}' )
            // InternalDBSchemaGen.g:1381:3: otherlv_0= 'view' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'select' ( (lv_query_4_0= RULE_STRING ) ) (otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) ) )? otherlv_7= '}'
            {
            otherlv_0=(Token)match(input,47,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getViewAccess().getViewKeyword_0());
            		
            // InternalDBSchemaGen.g:1385:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:1386:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:1386:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:1387:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getViewAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getViewRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_35); 

            			newLeafNode(otherlv_2, grammarAccess.getViewAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,48,FOLLOW_11); 

            			newLeafNode(otherlv_3, grammarAccess.getViewAccess().getSelectKeyword_3());
            		
            // InternalDBSchemaGen.g:1411:3: ( (lv_query_4_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:1412:4: (lv_query_4_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:1412:4: (lv_query_4_0= RULE_STRING )
            // InternalDBSchemaGen.g:1413:5: lv_query_4_0= RULE_STRING
            {
            lv_query_4_0=(Token)match(input,RULE_STRING,FOLLOW_36); 

            					newLeafNode(lv_query_4_0, grammarAccess.getViewAccess().getQuerySTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getViewRule());
            					}
            					setWithLastConsumed(
            						current,
            						"query",
            						lv_query_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalDBSchemaGen.g:1429:3: (otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) ) )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==49) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalDBSchemaGen.g:1430:4: otherlv_5= 'materialized' ( (lv_isMaterialized_6_0= ruleYesNo ) )
                    {
                    otherlv_5=(Token)match(input,49,FOLLOW_37); 

                    				newLeafNode(otherlv_5, grammarAccess.getViewAccess().getMaterializedKeyword_5_0());
                    			
                    // InternalDBSchemaGen.g:1434:4: ( (lv_isMaterialized_6_0= ruleYesNo ) )
                    // InternalDBSchemaGen.g:1435:5: (lv_isMaterialized_6_0= ruleYesNo )
                    {
                    // InternalDBSchemaGen.g:1435:5: (lv_isMaterialized_6_0= ruleYesNo )
                    // InternalDBSchemaGen.g:1436:6: lv_isMaterialized_6_0= ruleYesNo
                    {

                    						newCompositeNode(grammarAccess.getViewAccess().getIsMaterializedYesNoEnumRuleCall_5_1_0());
                    					
                    pushFollow(FOLLOW_14);
                    lv_isMaterialized_6_0=ruleYesNo();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getViewRule());
                    						}
                    						set(
                    							current,
                    							"isMaterialized",
                    							lv_isMaterialized_6_0,
                    							"org.xtext.example.dbschema.DBSchemaGen.YesNo");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_7=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getViewAccess().getRightCurlyBracketKeyword_6());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleView"


    // $ANTLR start "entryRuleSequence"
    // InternalDBSchemaGen.g:1462:1: entryRuleSequence returns [EObject current=null] : iv_ruleSequence= ruleSequence EOF ;
    public final EObject entryRuleSequence() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSequence = null;


        try {
            // InternalDBSchemaGen.g:1462:49: (iv_ruleSequence= ruleSequence EOF )
            // InternalDBSchemaGen.g:1463:2: iv_ruleSequence= ruleSequence EOF
            {
             newCompositeNode(grammarAccess.getSequenceRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSequence=ruleSequence();

            state._fsp--;

             current =iv_ruleSequence; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleSequence"


    // $ANTLR start "ruleSequence"
    // InternalDBSchemaGen.g:1469:1: ruleSequence returns [EObject current=null] : (otherlv_0= 'sequence' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_start_4_0= RULE_INT ) ) otherlv_5= 'increment' ( (lv_increment_6_0= RULE_INT ) ) (otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) ) )? (otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) ) )? (otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) ) )? otherlv_13= '}' ) ;
    public final EObject ruleSequence() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_start_4_0=null;
        Token otherlv_5=null;
        Token lv_increment_6_0=null;
        Token otherlv_7=null;
        Token lv_minValue_8_0=null;
        Token otherlv_9=null;
        Token lv_maxValue_10_0=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Enumerator lv_cycleEnabled_12_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1475:2: ( (otherlv_0= 'sequence' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_start_4_0= RULE_INT ) ) otherlv_5= 'increment' ( (lv_increment_6_0= RULE_INT ) ) (otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) ) )? (otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) ) )? (otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) ) )? otherlv_13= '}' ) )
            // InternalDBSchemaGen.g:1476:2: (otherlv_0= 'sequence' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_start_4_0= RULE_INT ) ) otherlv_5= 'increment' ( (lv_increment_6_0= RULE_INT ) ) (otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) ) )? (otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) ) )? (otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) ) )? otherlv_13= '}' )
            {
            // InternalDBSchemaGen.g:1476:2: (otherlv_0= 'sequence' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_start_4_0= RULE_INT ) ) otherlv_5= 'increment' ( (lv_increment_6_0= RULE_INT ) ) (otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) ) )? (otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) ) )? (otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) ) )? otherlv_13= '}' )
            // InternalDBSchemaGen.g:1477:3: otherlv_0= 'sequence' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_start_4_0= RULE_INT ) ) otherlv_5= 'increment' ( (lv_increment_6_0= RULE_INT ) ) (otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) ) )? (otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) ) )? (otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) ) )? otherlv_13= '}'
            {
            otherlv_0=(Token)match(input,50,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getSequenceAccess().getSequenceKeyword_0());
            		
            // InternalDBSchemaGen.g:1481:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:1482:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:1482:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:1483:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getSequenceAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSequenceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_38); 

            			newLeafNode(otherlv_2, grammarAccess.getSequenceAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,51,FOLLOW_18); 

            			newLeafNode(otherlv_3, grammarAccess.getSequenceAccess().getStartKeyword_3());
            		
            // InternalDBSchemaGen.g:1507:3: ( (lv_start_4_0= RULE_INT ) )
            // InternalDBSchemaGen.g:1508:4: (lv_start_4_0= RULE_INT )
            {
            // InternalDBSchemaGen.g:1508:4: (lv_start_4_0= RULE_INT )
            // InternalDBSchemaGen.g:1509:5: lv_start_4_0= RULE_INT
            {
            lv_start_4_0=(Token)match(input,RULE_INT,FOLLOW_39); 

            					newLeafNode(lv_start_4_0, grammarAccess.getSequenceAccess().getStartINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSequenceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"start",
            						lv_start_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,52,FOLLOW_18); 

            			newLeafNode(otherlv_5, grammarAccess.getSequenceAccess().getIncrementKeyword_5());
            		
            // InternalDBSchemaGen.g:1529:3: ( (lv_increment_6_0= RULE_INT ) )
            // InternalDBSchemaGen.g:1530:4: (lv_increment_6_0= RULE_INT )
            {
            // InternalDBSchemaGen.g:1530:4: (lv_increment_6_0= RULE_INT )
            // InternalDBSchemaGen.g:1531:5: lv_increment_6_0= RULE_INT
            {
            lv_increment_6_0=(Token)match(input,RULE_INT,FOLLOW_40); 

            					newLeafNode(lv_increment_6_0, grammarAccess.getSequenceAccess().getIncrementINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSequenceRule());
            					}
            					setWithLastConsumed(
            						current,
            						"increment",
            						lv_increment_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDBSchemaGen.g:1547:3: (otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) ) )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==53) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalDBSchemaGen.g:1548:4: otherlv_7= 'min_value' ( (lv_minValue_8_0= RULE_INT ) )
                    {
                    otherlv_7=(Token)match(input,53,FOLLOW_18); 

                    				newLeafNode(otherlv_7, grammarAccess.getSequenceAccess().getMin_valueKeyword_7_0());
                    			
                    // InternalDBSchemaGen.g:1552:4: ( (lv_minValue_8_0= RULE_INT ) )
                    // InternalDBSchemaGen.g:1553:5: (lv_minValue_8_0= RULE_INT )
                    {
                    // InternalDBSchemaGen.g:1553:5: (lv_minValue_8_0= RULE_INT )
                    // InternalDBSchemaGen.g:1554:6: lv_minValue_8_0= RULE_INT
                    {
                    lv_minValue_8_0=(Token)match(input,RULE_INT,FOLLOW_41); 

                    						newLeafNode(lv_minValue_8_0, grammarAccess.getSequenceAccess().getMinValueINTTerminalRuleCall_7_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSequenceRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"minValue",
                    							lv_minValue_8_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDBSchemaGen.g:1571:3: (otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) ) )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==54) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalDBSchemaGen.g:1572:4: otherlv_9= 'max_value' ( (lv_maxValue_10_0= RULE_INT ) )
                    {
                    otherlv_9=(Token)match(input,54,FOLLOW_18); 

                    				newLeafNode(otherlv_9, grammarAccess.getSequenceAccess().getMax_valueKeyword_8_0());
                    			
                    // InternalDBSchemaGen.g:1576:4: ( (lv_maxValue_10_0= RULE_INT ) )
                    // InternalDBSchemaGen.g:1577:5: (lv_maxValue_10_0= RULE_INT )
                    {
                    // InternalDBSchemaGen.g:1577:5: (lv_maxValue_10_0= RULE_INT )
                    // InternalDBSchemaGen.g:1578:6: lv_maxValue_10_0= RULE_INT
                    {
                    lv_maxValue_10_0=(Token)match(input,RULE_INT,FOLLOW_42); 

                    						newLeafNode(lv_maxValue_10_0, grammarAccess.getSequenceAccess().getMaxValueINTTerminalRuleCall_8_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSequenceRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"maxValue",
                    							lv_maxValue_10_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDBSchemaGen.g:1595:3: (otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) ) )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==55) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalDBSchemaGen.g:1596:4: otherlv_11= 'cycle' ( (lv_cycleEnabled_12_0= ruleYesNo ) )
                    {
                    otherlv_11=(Token)match(input,55,FOLLOW_37); 

                    				newLeafNode(otherlv_11, grammarAccess.getSequenceAccess().getCycleKeyword_9_0());
                    			
                    // InternalDBSchemaGen.g:1600:4: ( (lv_cycleEnabled_12_0= ruleYesNo ) )
                    // InternalDBSchemaGen.g:1601:5: (lv_cycleEnabled_12_0= ruleYesNo )
                    {
                    // InternalDBSchemaGen.g:1601:5: (lv_cycleEnabled_12_0= ruleYesNo )
                    // InternalDBSchemaGen.g:1602:6: lv_cycleEnabled_12_0= ruleYesNo
                    {

                    						newCompositeNode(grammarAccess.getSequenceAccess().getCycleEnabledYesNoEnumRuleCall_9_1_0());
                    					
                    pushFollow(FOLLOW_14);
                    lv_cycleEnabled_12_0=ruleYesNo();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getSequenceRule());
                    						}
                    						set(
                    							current,
                    							"cycleEnabled",
                    							lv_cycleEnabled_12_0,
                    							"org.xtext.example.dbschema.DBSchemaGen.YesNo");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_13=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_13, grammarAccess.getSequenceAccess().getRightCurlyBracketKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSequence"


    // $ANTLR start "entryRuleIndex"
    // InternalDBSchemaGen.g:1628:1: entryRuleIndex returns [EObject current=null] : iv_ruleIndex= ruleIndex EOF ;
    public final EObject entryRuleIndex() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleIndex = null;


        try {
            // InternalDBSchemaGen.g:1628:46: (iv_ruleIndex= ruleIndex EOF )
            // InternalDBSchemaGen.g:1629:2: iv_ruleIndex= ruleIndex EOF
            {
             newCompositeNode(grammarAccess.getIndexRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIndex=ruleIndex();

            state._fsp--;

             current =iv_ruleIndex; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleIndex"


    // $ANTLR start "ruleIndex"
    // InternalDBSchemaGen.g:1635:1: ruleIndex returns [EObject current=null] : (otherlv_0= 'index' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'columns' otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) (otherlv_8= ',' ( (otherlv_9= RULE_ID ) ) )* otherlv_10= ')' (otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) ) )? otherlv_13= '}' ) ;
    public final EObject ruleIndex() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Enumerator lv_type_12_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1641:2: ( (otherlv_0= 'index' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'columns' otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) (otherlv_8= ',' ( (otherlv_9= RULE_ID ) ) )* otherlv_10= ')' (otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) ) )? otherlv_13= '}' ) )
            // InternalDBSchemaGen.g:1642:2: (otherlv_0= 'index' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'columns' otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) (otherlv_8= ',' ( (otherlv_9= RULE_ID ) ) )* otherlv_10= ')' (otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) ) )? otherlv_13= '}' )
            {
            // InternalDBSchemaGen.g:1642:2: (otherlv_0= 'index' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'columns' otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) (otherlv_8= ',' ( (otherlv_9= RULE_ID ) ) )* otherlv_10= ')' (otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) ) )? otherlv_13= '}' )
            // InternalDBSchemaGen.g:1643:3: otherlv_0= 'index' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'columns' otherlv_6= '(' ( (otherlv_7= RULE_ID ) ) (otherlv_8= ',' ( (otherlv_9= RULE_ID ) ) )* otherlv_10= ')' (otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) ) )? otherlv_13= '}'
            {
            otherlv_0=(Token)match(input,56,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getIndexAccess().getIndexKeyword_0());
            		
            // InternalDBSchemaGen.g:1647:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:1648:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:1648:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:1649:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_43); 

            					newLeafNode(lv_name_1_0, grammarAccess.getIndexAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIndexRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,57,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getIndexAccess().getOnKeyword_2());
            		
            // InternalDBSchemaGen.g:1669:3: ( (otherlv_3= RULE_ID ) )
            // InternalDBSchemaGen.g:1670:4: (otherlv_3= RULE_ID )
            {
            // InternalDBSchemaGen.g:1670:4: (otherlv_3= RULE_ID )
            // InternalDBSchemaGen.g:1671:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIndexRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(otherlv_3, grammarAccess.getIndexAccess().getTableTableCrossReference_3_0());
            				

            }


            }

            otherlv_4=(Token)match(input,13,FOLLOW_44); 

            			newLeafNode(otherlv_4, grammarAccess.getIndexAccess().getLeftCurlyBracketKeyword_4());
            		
            otherlv_5=(Token)match(input,58,FOLLOW_24); 

            			newLeafNode(otherlv_5, grammarAccess.getIndexAccess().getColumnsKeyword_5());
            		
            otherlv_6=(Token)match(input,27,FOLLOW_3); 

            			newLeafNode(otherlv_6, grammarAccess.getIndexAccess().getLeftParenthesisKeyword_6());
            		
            // InternalDBSchemaGen.g:1694:3: ( (otherlv_7= RULE_ID ) )
            // InternalDBSchemaGen.g:1695:4: (otherlv_7= RULE_ID )
            {
            // InternalDBSchemaGen.g:1695:4: (otherlv_7= RULE_ID )
            // InternalDBSchemaGen.g:1696:5: otherlv_7= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getIndexRule());
            					}
            				
            otherlv_7=(Token)match(input,RULE_ID,FOLLOW_25); 

            					newLeafNode(otherlv_7, grammarAccess.getIndexAccess().getColumnsColumnCrossReference_7_0());
            				

            }


            }

            // InternalDBSchemaGen.g:1707:3: (otherlv_8= ',' ( (otherlv_9= RULE_ID ) ) )*
            loop24:
            do {
                int alt24=2;
                int LA24_0 = input.LA(1);

                if ( (LA24_0==28) ) {
                    alt24=1;
                }


                switch (alt24) {
            	case 1 :
            	    // InternalDBSchemaGen.g:1708:4: otherlv_8= ',' ( (otherlv_9= RULE_ID ) )
            	    {
            	    otherlv_8=(Token)match(input,28,FOLLOW_3); 

            	    				newLeafNode(otherlv_8, grammarAccess.getIndexAccess().getCommaKeyword_8_0());
            	    			
            	    // InternalDBSchemaGen.g:1712:4: ( (otherlv_9= RULE_ID ) )
            	    // InternalDBSchemaGen.g:1713:5: (otherlv_9= RULE_ID )
            	    {
            	    // InternalDBSchemaGen.g:1713:5: (otherlv_9= RULE_ID )
            	    // InternalDBSchemaGen.g:1714:6: otherlv_9= RULE_ID
            	    {

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getIndexRule());
            	    						}
            	    					
            	    otherlv_9=(Token)match(input,RULE_ID,FOLLOW_25); 

            	    						newLeafNode(otherlv_9, grammarAccess.getIndexAccess().getColumnsColumnCrossReference_8_1_0());
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop24;
                }
            } while (true);

            otherlv_10=(Token)match(input,29,FOLLOW_45); 

            			newLeafNode(otherlv_10, grammarAccess.getIndexAccess().getRightParenthesisKeyword_9());
            		
            // InternalDBSchemaGen.g:1730:3: (otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) ) )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==59) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalDBSchemaGen.g:1731:4: otherlv_11= 'type' ( (lv_type_12_0= ruleIndexType ) )
                    {
                    otherlv_11=(Token)match(input,59,FOLLOW_46); 

                    				newLeafNode(otherlv_11, grammarAccess.getIndexAccess().getTypeKeyword_10_0());
                    			
                    // InternalDBSchemaGen.g:1735:4: ( (lv_type_12_0= ruleIndexType ) )
                    // InternalDBSchemaGen.g:1736:5: (lv_type_12_0= ruleIndexType )
                    {
                    // InternalDBSchemaGen.g:1736:5: (lv_type_12_0= ruleIndexType )
                    // InternalDBSchemaGen.g:1737:6: lv_type_12_0= ruleIndexType
                    {

                    						newCompositeNode(grammarAccess.getIndexAccess().getTypeIndexTypeEnumRuleCall_10_1_0());
                    					
                    pushFollow(FOLLOW_14);
                    lv_type_12_0=ruleIndexType();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getIndexRule());
                    						}
                    						set(
                    							current,
                    							"type",
                    							lv_type_12_0,
                    							"org.xtext.example.dbschema.DBSchemaGen.IndexType");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_13=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_13, grammarAccess.getIndexAccess().getRightCurlyBracketKeyword_11());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIndex"


    // $ANTLR start "entryRuleTrigger"
    // InternalDBSchemaGen.g:1763:1: entryRuleTrigger returns [EObject current=null] : iv_ruleTrigger= ruleTrigger EOF ;
    public final EObject entryRuleTrigger() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTrigger = null;


        try {
            // InternalDBSchemaGen.g:1763:48: (iv_ruleTrigger= ruleTrigger EOF )
            // InternalDBSchemaGen.g:1764:2: iv_ruleTrigger= ruleTrigger EOF
            {
             newCompositeNode(grammarAccess.getTriggerRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTrigger=ruleTrigger();

            state._fsp--;

             current =iv_ruleTrigger; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleTrigger"


    // $ANTLR start "ruleTrigger"
    // InternalDBSchemaGen.g:1770:1: ruleTrigger returns [EObject current=null] : (otherlv_0= 'trigger' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'event' ( (lv_event_6_0= ruleTriggerEvent ) ) otherlv_7= 'action' ( (lv_action_8_0= RULE_STRING ) ) otherlv_9= 'timing' ( (lv_timing_10_0= ruleTriggerTiming ) ) (otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) ) )? otherlv_13= '}' ) ;
    public final EObject ruleTrigger() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token lv_action_8_0=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token lv_function_12_0=null;
        Token otherlv_13=null;
        Enumerator lv_event_6_0 = null;

        Enumerator lv_timing_10_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1776:2: ( (otherlv_0= 'trigger' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'event' ( (lv_event_6_0= ruleTriggerEvent ) ) otherlv_7= 'action' ( (lv_action_8_0= RULE_STRING ) ) otherlv_9= 'timing' ( (lv_timing_10_0= ruleTriggerTiming ) ) (otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) ) )? otherlv_13= '}' ) )
            // InternalDBSchemaGen.g:1777:2: (otherlv_0= 'trigger' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'event' ( (lv_event_6_0= ruleTriggerEvent ) ) otherlv_7= 'action' ( (lv_action_8_0= RULE_STRING ) ) otherlv_9= 'timing' ( (lv_timing_10_0= ruleTriggerTiming ) ) (otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) ) )? otherlv_13= '}' )
            {
            // InternalDBSchemaGen.g:1777:2: (otherlv_0= 'trigger' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'event' ( (lv_event_6_0= ruleTriggerEvent ) ) otherlv_7= 'action' ( (lv_action_8_0= RULE_STRING ) ) otherlv_9= 'timing' ( (lv_timing_10_0= ruleTriggerTiming ) ) (otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) ) )? otherlv_13= '}' )
            // InternalDBSchemaGen.g:1778:3: otherlv_0= 'trigger' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= 'on' ( (otherlv_3= RULE_ID ) ) otherlv_4= '{' otherlv_5= 'event' ( (lv_event_6_0= ruleTriggerEvent ) ) otherlv_7= 'action' ( (lv_action_8_0= RULE_STRING ) ) otherlv_9= 'timing' ( (lv_timing_10_0= ruleTriggerTiming ) ) (otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) ) )? otherlv_13= '}'
            {
            otherlv_0=(Token)match(input,60,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getTriggerAccess().getTriggerKeyword_0());
            		
            // InternalDBSchemaGen.g:1782:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:1783:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:1783:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:1784:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_43); 

            					newLeafNode(lv_name_1_0, grammarAccess.getTriggerAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTriggerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,57,FOLLOW_3); 

            			newLeafNode(otherlv_2, grammarAccess.getTriggerAccess().getOnKeyword_2());
            		
            // InternalDBSchemaGen.g:1804:3: ( (otherlv_3= RULE_ID ) )
            // InternalDBSchemaGen.g:1805:4: (otherlv_3= RULE_ID )
            {
            // InternalDBSchemaGen.g:1805:4: (otherlv_3= RULE_ID )
            // InternalDBSchemaGen.g:1806:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTriggerRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(otherlv_3, grammarAccess.getTriggerAccess().getTableTableCrossReference_3_0());
            				

            }


            }

            otherlv_4=(Token)match(input,13,FOLLOW_47); 

            			newLeafNode(otherlv_4, grammarAccess.getTriggerAccess().getLeftCurlyBracketKeyword_4());
            		
            otherlv_5=(Token)match(input,61,FOLLOW_48); 

            			newLeafNode(otherlv_5, grammarAccess.getTriggerAccess().getEventKeyword_5());
            		
            // InternalDBSchemaGen.g:1825:3: ( (lv_event_6_0= ruleTriggerEvent ) )
            // InternalDBSchemaGen.g:1826:4: (lv_event_6_0= ruleTriggerEvent )
            {
            // InternalDBSchemaGen.g:1826:4: (lv_event_6_0= ruleTriggerEvent )
            // InternalDBSchemaGen.g:1827:5: lv_event_6_0= ruleTriggerEvent
            {

            					newCompositeNode(grammarAccess.getTriggerAccess().getEventTriggerEventEnumRuleCall_6_0());
            				
            pushFollow(FOLLOW_49);
            lv_event_6_0=ruleTriggerEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getTriggerRule());
            					}
            					set(
            						current,
            						"event",
            						lv_event_6_0,
            						"org.xtext.example.dbschema.DBSchemaGen.TriggerEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,62,FOLLOW_11); 

            			newLeafNode(otherlv_7, grammarAccess.getTriggerAccess().getActionKeyword_7());
            		
            // InternalDBSchemaGen.g:1848:3: ( (lv_action_8_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:1849:4: (lv_action_8_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:1849:4: (lv_action_8_0= RULE_STRING )
            // InternalDBSchemaGen.g:1850:5: lv_action_8_0= RULE_STRING
            {
            lv_action_8_0=(Token)match(input,RULE_STRING,FOLLOW_50); 

            					newLeafNode(lv_action_8_0, grammarAccess.getTriggerAccess().getActionSTRINGTerminalRuleCall_8_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTriggerRule());
            					}
            					setWithLastConsumed(
            						current,
            						"action",
            						lv_action_8_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_9=(Token)match(input,63,FOLLOW_51); 

            			newLeafNode(otherlv_9, grammarAccess.getTriggerAccess().getTimingKeyword_9());
            		
            // InternalDBSchemaGen.g:1870:3: ( (lv_timing_10_0= ruleTriggerTiming ) )
            // InternalDBSchemaGen.g:1871:4: (lv_timing_10_0= ruleTriggerTiming )
            {
            // InternalDBSchemaGen.g:1871:4: (lv_timing_10_0= ruleTriggerTiming )
            // InternalDBSchemaGen.g:1872:5: lv_timing_10_0= ruleTriggerTiming
            {

            					newCompositeNode(grammarAccess.getTriggerAccess().getTimingTriggerTimingEnumRuleCall_10_0());
            				
            pushFollow(FOLLOW_52);
            lv_timing_10_0=ruleTriggerTiming();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getTriggerRule());
            					}
            					set(
            						current,
            						"timing",
            						lv_timing_10_0,
            						"org.xtext.example.dbschema.DBSchemaGen.TriggerTiming");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalDBSchemaGen.g:1889:3: (otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) ) )?
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==64) ) {
                alt26=1;
            }
            switch (alt26) {
                case 1 :
                    // InternalDBSchemaGen.g:1890:4: otherlv_11= 'function' ( (lv_function_12_0= RULE_STRING ) )
                    {
                    otherlv_11=(Token)match(input,64,FOLLOW_11); 

                    				newLeafNode(otherlv_11, grammarAccess.getTriggerAccess().getFunctionKeyword_11_0());
                    			
                    // InternalDBSchemaGen.g:1894:4: ( (lv_function_12_0= RULE_STRING ) )
                    // InternalDBSchemaGen.g:1895:5: (lv_function_12_0= RULE_STRING )
                    {
                    // InternalDBSchemaGen.g:1895:5: (lv_function_12_0= RULE_STRING )
                    // InternalDBSchemaGen.g:1896:6: lv_function_12_0= RULE_STRING
                    {
                    lv_function_12_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

                    						newLeafNode(lv_function_12_0, grammarAccess.getTriggerAccess().getFunctionSTRINGTerminalRuleCall_11_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getTriggerRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"function",
                    							lv_function_12_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_13=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_13, grammarAccess.getTriggerAccess().getRightCurlyBracketKeyword_12());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTrigger"


    // $ANTLR start "entryRuleStoredProcedure"
    // InternalDBSchemaGen.g:1921:1: entryRuleStoredProcedure returns [EObject current=null] : iv_ruleStoredProcedure= ruleStoredProcedure EOF ;
    public final EObject entryRuleStoredProcedure() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStoredProcedure = null;


        try {
            // InternalDBSchemaGen.g:1921:56: (iv_ruleStoredProcedure= ruleStoredProcedure EOF )
            // InternalDBSchemaGen.g:1922:2: iv_ruleStoredProcedure= ruleStoredProcedure EOF
            {
             newCompositeNode(grammarAccess.getStoredProcedureRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStoredProcedure=ruleStoredProcedure();

            state._fsp--;

             current =iv_ruleStoredProcedure; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleStoredProcedure"


    // $ANTLR start "ruleStoredProcedure"
    // InternalDBSchemaGen.g:1928:1: ruleStoredProcedure returns [EObject current=null] : (otherlv_0= 'procedure' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'parameters' otherlv_4= '(' ( ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )* )? otherlv_8= ')' otherlv_9= 'returns' ( (lv_returnType_10_0= RULE_STRING ) ) otherlv_11= 'language' ( (lv_language_12_0= RULE_STRING ) ) otherlv_13= 'body' ( (lv_body_14_0= RULE_STRING ) ) otherlv_15= '}' ) ;
    public final EObject ruleStoredProcedure() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token lv_returnType_10_0=null;
        Token otherlv_11=null;
        Token lv_language_12_0=null;
        Token otherlv_13=null;
        Token lv_body_14_0=null;
        Token otherlv_15=null;
        EObject lv_parameters_5_0 = null;

        EObject lv_parameters_7_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:1934:2: ( (otherlv_0= 'procedure' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'parameters' otherlv_4= '(' ( ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )* )? otherlv_8= ')' otherlv_9= 'returns' ( (lv_returnType_10_0= RULE_STRING ) ) otherlv_11= 'language' ( (lv_language_12_0= RULE_STRING ) ) otherlv_13= 'body' ( (lv_body_14_0= RULE_STRING ) ) otherlv_15= '}' ) )
            // InternalDBSchemaGen.g:1935:2: (otherlv_0= 'procedure' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'parameters' otherlv_4= '(' ( ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )* )? otherlv_8= ')' otherlv_9= 'returns' ( (lv_returnType_10_0= RULE_STRING ) ) otherlv_11= 'language' ( (lv_language_12_0= RULE_STRING ) ) otherlv_13= 'body' ( (lv_body_14_0= RULE_STRING ) ) otherlv_15= '}' )
            {
            // InternalDBSchemaGen.g:1935:2: (otherlv_0= 'procedure' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'parameters' otherlv_4= '(' ( ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )* )? otherlv_8= ')' otherlv_9= 'returns' ( (lv_returnType_10_0= RULE_STRING ) ) otherlv_11= 'language' ( (lv_language_12_0= RULE_STRING ) ) otherlv_13= 'body' ( (lv_body_14_0= RULE_STRING ) ) otherlv_15= '}' )
            // InternalDBSchemaGen.g:1936:3: otherlv_0= 'procedure' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'parameters' otherlv_4= '(' ( ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )* )? otherlv_8= ')' otherlv_9= 'returns' ( (lv_returnType_10_0= RULE_STRING ) ) otherlv_11= 'language' ( (lv_language_12_0= RULE_STRING ) ) otherlv_13= 'body' ( (lv_body_14_0= RULE_STRING ) ) otherlv_15= '}'
            {
            otherlv_0=(Token)match(input,65,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getStoredProcedureAccess().getProcedureKeyword_0());
            		
            // InternalDBSchemaGen.g:1940:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:1941:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:1941:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:1942:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getStoredProcedureAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStoredProcedureRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_53); 

            			newLeafNode(otherlv_2, grammarAccess.getStoredProcedureAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,66,FOLLOW_24); 

            			newLeafNode(otherlv_3, grammarAccess.getStoredProcedureAccess().getParametersKeyword_3());
            		
            otherlv_4=(Token)match(input,27,FOLLOW_54); 

            			newLeafNode(otherlv_4, grammarAccess.getStoredProcedureAccess().getLeftParenthesisKeyword_4());
            		
            // InternalDBSchemaGen.g:1970:3: ( ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )* )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==RULE_ID) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalDBSchemaGen.g:1971:4: ( (lv_parameters_5_0= ruleProcedureParameter ) ) (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )*
                    {
                    // InternalDBSchemaGen.g:1971:4: ( (lv_parameters_5_0= ruleProcedureParameter ) )
                    // InternalDBSchemaGen.g:1972:5: (lv_parameters_5_0= ruleProcedureParameter )
                    {
                    // InternalDBSchemaGen.g:1972:5: (lv_parameters_5_0= ruleProcedureParameter )
                    // InternalDBSchemaGen.g:1973:6: lv_parameters_5_0= ruleProcedureParameter
                    {

                    						newCompositeNode(grammarAccess.getStoredProcedureAccess().getParametersProcedureParameterParserRuleCall_5_0_0());
                    					
                    pushFollow(FOLLOW_25);
                    lv_parameters_5_0=ruleProcedureParameter();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getStoredProcedureRule());
                    						}
                    						add(
                    							current,
                    							"parameters",
                    							lv_parameters_5_0,
                    							"org.xtext.example.dbschema.DBSchemaGen.ProcedureParameter");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalDBSchemaGen.g:1990:4: (otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) ) )*
                    loop27:
                    do {
                        int alt27=2;
                        int LA27_0 = input.LA(1);

                        if ( (LA27_0==28) ) {
                            alt27=1;
                        }


                        switch (alt27) {
                    	case 1 :
                    	    // InternalDBSchemaGen.g:1991:5: otherlv_6= ',' ( (lv_parameters_7_0= ruleProcedureParameter ) )
                    	    {
                    	    otherlv_6=(Token)match(input,28,FOLLOW_3); 

                    	    					newLeafNode(otherlv_6, grammarAccess.getStoredProcedureAccess().getCommaKeyword_5_1_0());
                    	    				
                    	    // InternalDBSchemaGen.g:1995:5: ( (lv_parameters_7_0= ruleProcedureParameter ) )
                    	    // InternalDBSchemaGen.g:1996:6: (lv_parameters_7_0= ruleProcedureParameter )
                    	    {
                    	    // InternalDBSchemaGen.g:1996:6: (lv_parameters_7_0= ruleProcedureParameter )
                    	    // InternalDBSchemaGen.g:1997:7: lv_parameters_7_0= ruleProcedureParameter
                    	    {

                    	    							newCompositeNode(grammarAccess.getStoredProcedureAccess().getParametersProcedureParameterParserRuleCall_5_1_1_0());
                    	    						
                    	    pushFollow(FOLLOW_25);
                    	    lv_parameters_7_0=ruleProcedureParameter();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getStoredProcedureRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"parameters",
                    	    								lv_parameters_7_0,
                    	    								"org.xtext.example.dbschema.DBSchemaGen.ProcedureParameter");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop27;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_8=(Token)match(input,29,FOLLOW_55); 

            			newLeafNode(otherlv_8, grammarAccess.getStoredProcedureAccess().getRightParenthesisKeyword_6());
            		
            otherlv_9=(Token)match(input,67,FOLLOW_11); 

            			newLeafNode(otherlv_9, grammarAccess.getStoredProcedureAccess().getReturnsKeyword_7());
            		
            // InternalDBSchemaGen.g:2024:3: ( (lv_returnType_10_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:2025:4: (lv_returnType_10_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:2025:4: (lv_returnType_10_0= RULE_STRING )
            // InternalDBSchemaGen.g:2026:5: lv_returnType_10_0= RULE_STRING
            {
            lv_returnType_10_0=(Token)match(input,RULE_STRING,FOLLOW_56); 

            					newLeafNode(lv_returnType_10_0, grammarAccess.getStoredProcedureAccess().getReturnTypeSTRINGTerminalRuleCall_8_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStoredProcedureRule());
            					}
            					setWithLastConsumed(
            						current,
            						"returnType",
            						lv_returnType_10_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_11=(Token)match(input,68,FOLLOW_11); 

            			newLeafNode(otherlv_11, grammarAccess.getStoredProcedureAccess().getLanguageKeyword_9());
            		
            // InternalDBSchemaGen.g:2046:3: ( (lv_language_12_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:2047:4: (lv_language_12_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:2047:4: (lv_language_12_0= RULE_STRING )
            // InternalDBSchemaGen.g:2048:5: lv_language_12_0= RULE_STRING
            {
            lv_language_12_0=(Token)match(input,RULE_STRING,FOLLOW_57); 

            					newLeafNode(lv_language_12_0, grammarAccess.getStoredProcedureAccess().getLanguageSTRINGTerminalRuleCall_10_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStoredProcedureRule());
            					}
            					setWithLastConsumed(
            						current,
            						"language",
            						lv_language_12_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_13=(Token)match(input,69,FOLLOW_11); 

            			newLeafNode(otherlv_13, grammarAccess.getStoredProcedureAccess().getBodyKeyword_11());
            		
            // InternalDBSchemaGen.g:2068:3: ( (lv_body_14_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:2069:4: (lv_body_14_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:2069:4: (lv_body_14_0= RULE_STRING )
            // InternalDBSchemaGen.g:2070:5: lv_body_14_0= RULE_STRING
            {
            lv_body_14_0=(Token)match(input,RULE_STRING,FOLLOW_14); 

            					newLeafNode(lv_body_14_0, grammarAccess.getStoredProcedureAccess().getBodySTRINGTerminalRuleCall_12_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStoredProcedureRule());
            					}
            					setWithLastConsumed(
            						current,
            						"body",
            						lv_body_14_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_15=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_15, grammarAccess.getStoredProcedureAccess().getRightCurlyBracketKeyword_13());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStoredProcedure"


    // $ANTLR start "entryRuleProcedureParameter"
    // InternalDBSchemaGen.g:2094:1: entryRuleProcedureParameter returns [EObject current=null] : iv_ruleProcedureParameter= ruleProcedureParameter EOF ;
    public final EObject entryRuleProcedureParameter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleProcedureParameter = null;


        try {
            // InternalDBSchemaGen.g:2094:59: (iv_ruleProcedureParameter= ruleProcedureParameter EOF )
            // InternalDBSchemaGen.g:2095:2: iv_ruleProcedureParameter= ruleProcedureParameter EOF
            {
             newCompositeNode(grammarAccess.getProcedureParameterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleProcedureParameter=ruleProcedureParameter();

            state._fsp--;

             current =iv_ruleProcedureParameter; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleProcedureParameter"


    // $ANTLR start "ruleProcedureParameter"
    // InternalDBSchemaGen.g:2101:1: ruleProcedureParameter returns [EObject current=null] : ( ( (lv_name_0_0= RULE_ID ) ) ( (lv_type_1_0= RULE_STRING ) ) ) ;
    public final EObject ruleProcedureParameter() throws RecognitionException {
        EObject current = null;

        Token lv_name_0_0=null;
        Token lv_type_1_0=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:2107:2: ( ( ( (lv_name_0_0= RULE_ID ) ) ( (lv_type_1_0= RULE_STRING ) ) ) )
            // InternalDBSchemaGen.g:2108:2: ( ( (lv_name_0_0= RULE_ID ) ) ( (lv_type_1_0= RULE_STRING ) ) )
            {
            // InternalDBSchemaGen.g:2108:2: ( ( (lv_name_0_0= RULE_ID ) ) ( (lv_type_1_0= RULE_STRING ) ) )
            // InternalDBSchemaGen.g:2109:3: ( (lv_name_0_0= RULE_ID ) ) ( (lv_type_1_0= RULE_STRING ) )
            {
            // InternalDBSchemaGen.g:2109:3: ( (lv_name_0_0= RULE_ID ) )
            // InternalDBSchemaGen.g:2110:4: (lv_name_0_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:2110:4: (lv_name_0_0= RULE_ID )
            // InternalDBSchemaGen.g:2111:5: lv_name_0_0= RULE_ID
            {
            lv_name_0_0=(Token)match(input,RULE_ID,FOLLOW_11); 

            					newLeafNode(lv_name_0_0, grammarAccess.getProcedureParameterAccess().getNameIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getProcedureParameterRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalDBSchemaGen.g:2127:3: ( (lv_type_1_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:2128:4: (lv_type_1_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:2128:4: (lv_type_1_0= RULE_STRING )
            // InternalDBSchemaGen.g:2129:5: lv_type_1_0= RULE_STRING
            {
            lv_type_1_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_type_1_0, grammarAccess.getProcedureParameterAccess().getTypeSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getProcedureParameterRule());
            					}
            					setWithLastConsumed(
            						current,
            						"type",
            						lv_type_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleProcedureParameter"


    // $ANTLR start "entryRuleAlterCommand"
    // InternalDBSchemaGen.g:2149:1: entryRuleAlterCommand returns [EObject current=null] : iv_ruleAlterCommand= ruleAlterCommand EOF ;
    public final EObject entryRuleAlterCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAlterCommand = null;


        try {
            // InternalDBSchemaGen.g:2149:53: (iv_ruleAlterCommand= ruleAlterCommand EOF )
            // InternalDBSchemaGen.g:2150:2: iv_ruleAlterCommand= ruleAlterCommand EOF
            {
             newCompositeNode(grammarAccess.getAlterCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAlterCommand=ruleAlterCommand();

            state._fsp--;

             current =iv_ruleAlterCommand; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleAlterCommand"


    // $ANTLR start "ruleAlterCommand"
    // InternalDBSchemaGen.g:2156:1: ruleAlterCommand returns [EObject current=null] : this_TableAlter_0= ruleTableAlter ;
    public final EObject ruleAlterCommand() throws RecognitionException {
        EObject current = null;

        EObject this_TableAlter_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2162:2: (this_TableAlter_0= ruleTableAlter )
            // InternalDBSchemaGen.g:2163:2: this_TableAlter_0= ruleTableAlter
            {

            		newCompositeNode(grammarAccess.getAlterCommandAccess().getTableAlterParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_TableAlter_0=ruleTableAlter();

            state._fsp--;


            		current = this_TableAlter_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAlterCommand"


    // $ANTLR start "entryRuleTableAlter"
    // InternalDBSchemaGen.g:2174:1: entryRuleTableAlter returns [EObject current=null] : iv_ruleTableAlter= ruleTableAlter EOF ;
    public final EObject entryRuleTableAlter() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTableAlter = null;


        try {
            // InternalDBSchemaGen.g:2174:51: (iv_ruleTableAlter= ruleTableAlter EOF )
            // InternalDBSchemaGen.g:2175:2: iv_ruleTableAlter= ruleTableAlter EOF
            {
             newCompositeNode(grammarAccess.getTableAlterRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTableAlter=ruleTableAlter();

            state._fsp--;

             current =iv_ruleTableAlter; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleTableAlter"


    // $ANTLR start "ruleTableAlter"
    // InternalDBSchemaGen.g:2181:1: ruleTableAlter returns [EObject current=null] : (otherlv_0= 'alter' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) otherlv_3= '{' ( (lv_modifications_4_0= ruleTableModification ) )* otherlv_5= '}' ) ;
    public final EObject ruleTableAlter() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_modifications_4_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2187:2: ( (otherlv_0= 'alter' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) otherlv_3= '{' ( (lv_modifications_4_0= ruleTableModification ) )* otherlv_5= '}' ) )
            // InternalDBSchemaGen.g:2188:2: (otherlv_0= 'alter' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) otherlv_3= '{' ( (lv_modifications_4_0= ruleTableModification ) )* otherlv_5= '}' )
            {
            // InternalDBSchemaGen.g:2188:2: (otherlv_0= 'alter' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) otherlv_3= '{' ( (lv_modifications_4_0= ruleTableModification ) )* otherlv_5= '}' )
            // InternalDBSchemaGen.g:2189:3: otherlv_0= 'alter' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) otherlv_3= '{' ( (lv_modifications_4_0= ruleTableModification ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,70,FOLLOW_58); 

            			newLeafNode(otherlv_0, grammarAccess.getTableAlterAccess().getAlterKeyword_0());
            		
            otherlv_1=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getTableAlterAccess().getTableKeyword_1());
            		
            // InternalDBSchemaGen.g:2197:3: ( (otherlv_2= RULE_ID ) )
            // InternalDBSchemaGen.g:2198:4: (otherlv_2= RULE_ID )
            {
            // InternalDBSchemaGen.g:2198:4: (otherlv_2= RULE_ID )
            // InternalDBSchemaGen.g:2199:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTableAlterRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(otherlv_2, grammarAccess.getTableAlterAccess().getTableTableCrossReference_2_0());
            				

            }


            }

            otherlv_3=(Token)match(input,13,FOLLOW_59); 

            			newLeafNode(otherlv_3, grammarAccess.getTableAlterAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalDBSchemaGen.g:2214:3: ( (lv_modifications_4_0= ruleTableModification ) )*
            loop29:
            do {
                int alt29=2;
                int LA29_0 = input.LA(1);

                if ( (LA29_0==71||(LA29_0>=73 && LA29_0<=75)) ) {
                    alt29=1;
                }


                switch (alt29) {
            	case 1 :
            	    // InternalDBSchemaGen.g:2215:4: (lv_modifications_4_0= ruleTableModification )
            	    {
            	    // InternalDBSchemaGen.g:2215:4: (lv_modifications_4_0= ruleTableModification )
            	    // InternalDBSchemaGen.g:2216:5: lv_modifications_4_0= ruleTableModification
            	    {

            	    					newCompositeNode(grammarAccess.getTableAlterAccess().getModificationsTableModificationParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_59);
            	    lv_modifications_4_0=ruleTableModification();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getTableAlterRule());
            	    					}
            	    					add(
            	    						current,
            	    						"modifications",
            	    						lv_modifications_4_0,
            	    						"org.xtext.example.dbschema.DBSchemaGen.TableModification");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop29;
                }
            } while (true);

            otherlv_5=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getTableAlterAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTableAlter"


    // $ANTLR start "entryRuleTableModification"
    // InternalDBSchemaGen.g:2241:1: entryRuleTableModification returns [EObject current=null] : iv_ruleTableModification= ruleTableModification EOF ;
    public final EObject entryRuleTableModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTableModification = null;


        try {
            // InternalDBSchemaGen.g:2241:58: (iv_ruleTableModification= ruleTableModification EOF )
            // InternalDBSchemaGen.g:2242:2: iv_ruleTableModification= ruleTableModification EOF
            {
             newCompositeNode(grammarAccess.getTableModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTableModification=ruleTableModification();

            state._fsp--;

             current =iv_ruleTableModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleTableModification"


    // $ANTLR start "ruleTableModification"
    // InternalDBSchemaGen.g:2248:1: ruleTableModification returns [EObject current=null] : (this_AddColumnModification_0= ruleAddColumnModification | this_DropColumnModification_1= ruleDropColumnModification | this_ModifyColumnModification_2= ruleModifyColumnModification | this_RenameColumnModification_3= ruleRenameColumnModification | this_AddConstraintModification_4= ruleAddConstraintModification | this_DropConstraintModification_5= ruleDropConstraintModification | this_ModifyConstraintModification_6= ruleModifyConstraintModification ) ;
    public final EObject ruleTableModification() throws RecognitionException {
        EObject current = null;

        EObject this_AddColumnModification_0 = null;

        EObject this_DropColumnModification_1 = null;

        EObject this_ModifyColumnModification_2 = null;

        EObject this_RenameColumnModification_3 = null;

        EObject this_AddConstraintModification_4 = null;

        EObject this_DropConstraintModification_5 = null;

        EObject this_ModifyConstraintModification_6 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2254:2: ( (this_AddColumnModification_0= ruleAddColumnModification | this_DropColumnModification_1= ruleDropColumnModification | this_ModifyColumnModification_2= ruleModifyColumnModification | this_RenameColumnModification_3= ruleRenameColumnModification | this_AddConstraintModification_4= ruleAddConstraintModification | this_DropConstraintModification_5= ruleDropConstraintModification | this_ModifyConstraintModification_6= ruleModifyConstraintModification ) )
            // InternalDBSchemaGen.g:2255:2: (this_AddColumnModification_0= ruleAddColumnModification | this_DropColumnModification_1= ruleDropColumnModification | this_ModifyColumnModification_2= ruleModifyColumnModification | this_RenameColumnModification_3= ruleRenameColumnModification | this_AddConstraintModification_4= ruleAddConstraintModification | this_DropConstraintModification_5= ruleDropConstraintModification | this_ModifyConstraintModification_6= ruleModifyConstraintModification )
            {
            // InternalDBSchemaGen.g:2255:2: (this_AddColumnModification_0= ruleAddColumnModification | this_DropColumnModification_1= ruleDropColumnModification | this_ModifyColumnModification_2= ruleModifyColumnModification | this_RenameColumnModification_3= ruleRenameColumnModification | this_AddConstraintModification_4= ruleAddConstraintModification | this_DropConstraintModification_5= ruleDropConstraintModification | this_ModifyConstraintModification_6= ruleModifyConstraintModification )
            int alt30=7;
            alt30 = dfa30.predict(input);
            switch (alt30) {
                case 1 :
                    // InternalDBSchemaGen.g:2256:3: this_AddColumnModification_0= ruleAddColumnModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getAddColumnModificationParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_AddColumnModification_0=ruleAddColumnModification();

                    state._fsp--;


                    			current = this_AddColumnModification_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:2265:3: this_DropColumnModification_1= ruleDropColumnModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getDropColumnModificationParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_DropColumnModification_1=ruleDropColumnModification();

                    state._fsp--;


                    			current = this_DropColumnModification_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:2274:3: this_ModifyColumnModification_2= ruleModifyColumnModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getModifyColumnModificationParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_ModifyColumnModification_2=ruleModifyColumnModification();

                    state._fsp--;


                    			current = this_ModifyColumnModification_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalDBSchemaGen.g:2283:3: this_RenameColumnModification_3= ruleRenameColumnModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getRenameColumnModificationParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_RenameColumnModification_3=ruleRenameColumnModification();

                    state._fsp--;


                    			current = this_RenameColumnModification_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalDBSchemaGen.g:2292:3: this_AddConstraintModification_4= ruleAddConstraintModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getAddConstraintModificationParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_AddConstraintModification_4=ruleAddConstraintModification();

                    state._fsp--;


                    			current = this_AddConstraintModification_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalDBSchemaGen.g:2301:3: this_DropConstraintModification_5= ruleDropConstraintModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getDropConstraintModificationParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_DropConstraintModification_5=ruleDropConstraintModification();

                    state._fsp--;


                    			current = this_DropConstraintModification_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalDBSchemaGen.g:2310:3: this_ModifyConstraintModification_6= ruleModifyConstraintModification
                    {

                    			newCompositeNode(grammarAccess.getTableModificationAccess().getModifyConstraintModificationParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_ModifyConstraintModification_6=ruleModifyConstraintModification();

                    state._fsp--;


                    			current = this_ModifyConstraintModification_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTableModification"


    // $ANTLR start "entryRuleAddColumnModification"
    // InternalDBSchemaGen.g:2322:1: entryRuleAddColumnModification returns [EObject current=null] : iv_ruleAddColumnModification= ruleAddColumnModification EOF ;
    public final EObject entryRuleAddColumnModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAddColumnModification = null;


        try {
            // InternalDBSchemaGen.g:2322:62: (iv_ruleAddColumnModification= ruleAddColumnModification EOF )
            // InternalDBSchemaGen.g:2323:2: iv_ruleAddColumnModification= ruleAddColumnModification EOF
            {
             newCompositeNode(grammarAccess.getAddColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAddColumnModification=ruleAddColumnModification();

            state._fsp--;

             current =iv_ruleAddColumnModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleAddColumnModification"


    // $ANTLR start "ruleAddColumnModification"
    // InternalDBSchemaGen.g:2329:1: ruleAddColumnModification returns [EObject current=null] : (otherlv_0= 'add' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) ) ;
    public final EObject ruleAddColumnModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        EObject lv_column_2_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2335:2: ( (otherlv_0= 'add' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) ) )
            // InternalDBSchemaGen.g:2336:2: (otherlv_0= 'add' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) )
            {
            // InternalDBSchemaGen.g:2336:2: (otherlv_0= 'add' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) )
            // InternalDBSchemaGen.g:2337:3: otherlv_0= 'add' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) )
            {
            otherlv_0=(Token)match(input,71,FOLLOW_60); 

            			newLeafNode(otherlv_0, grammarAccess.getAddColumnModificationAccess().getAddKeyword_0());
            		
            otherlv_1=(Token)match(input,72,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getAddColumnModificationAccess().getColumnKeyword_1());
            		
            // InternalDBSchemaGen.g:2345:3: ( (lv_column_2_0= ruleColumn ) )
            // InternalDBSchemaGen.g:2346:4: (lv_column_2_0= ruleColumn )
            {
            // InternalDBSchemaGen.g:2346:4: (lv_column_2_0= ruleColumn )
            // InternalDBSchemaGen.g:2347:5: lv_column_2_0= ruleColumn
            {

            					newCompositeNode(grammarAccess.getAddColumnModificationAccess().getColumnColumnParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_column_2_0=ruleColumn();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getAddColumnModificationRule());
            					}
            					set(
            						current,
            						"column",
            						lv_column_2_0,
            						"org.xtext.example.dbschema.DBSchemaGen.Column");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAddColumnModification"


    // $ANTLR start "entryRuleDropColumnModification"
    // InternalDBSchemaGen.g:2368:1: entryRuleDropColumnModification returns [EObject current=null] : iv_ruleDropColumnModification= ruleDropColumnModification EOF ;
    public final EObject entryRuleDropColumnModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDropColumnModification = null;


        try {
            // InternalDBSchemaGen.g:2368:63: (iv_ruleDropColumnModification= ruleDropColumnModification EOF )
            // InternalDBSchemaGen.g:2369:2: iv_ruleDropColumnModification= ruleDropColumnModification EOF
            {
             newCompositeNode(grammarAccess.getDropColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDropColumnModification=ruleDropColumnModification();

            state._fsp--;

             current =iv_ruleDropColumnModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDropColumnModification"


    // $ANTLR start "ruleDropColumnModification"
    // InternalDBSchemaGen.g:2375:1: ruleDropColumnModification returns [EObject current=null] : (otherlv_0= 'drop' otherlv_1= 'column' ( (lv_name_2_0= RULE_ID ) ) ) ;
    public final EObject ruleDropColumnModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_name_2_0=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:2381:2: ( (otherlv_0= 'drop' otherlv_1= 'column' ( (lv_name_2_0= RULE_ID ) ) ) )
            // InternalDBSchemaGen.g:2382:2: (otherlv_0= 'drop' otherlv_1= 'column' ( (lv_name_2_0= RULE_ID ) ) )
            {
            // InternalDBSchemaGen.g:2382:2: (otherlv_0= 'drop' otherlv_1= 'column' ( (lv_name_2_0= RULE_ID ) ) )
            // InternalDBSchemaGen.g:2383:3: otherlv_0= 'drop' otherlv_1= 'column' ( (lv_name_2_0= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,73,FOLLOW_60); 

            			newLeafNode(otherlv_0, grammarAccess.getDropColumnModificationAccess().getDropKeyword_0());
            		
            otherlv_1=(Token)match(input,72,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getDropColumnModificationAccess().getColumnKeyword_1());
            		
            // InternalDBSchemaGen.g:2391:3: ( (lv_name_2_0= RULE_ID ) )
            // InternalDBSchemaGen.g:2392:4: (lv_name_2_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:2392:4: (lv_name_2_0= RULE_ID )
            // InternalDBSchemaGen.g:2393:5: lv_name_2_0= RULE_ID
            {
            lv_name_2_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(lv_name_2_0, grammarAccess.getDropColumnModificationAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDropColumnModificationRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDropColumnModification"


    // $ANTLR start "entryRuleModifyColumnModification"
    // InternalDBSchemaGen.g:2413:1: entryRuleModifyColumnModification returns [EObject current=null] : iv_ruleModifyColumnModification= ruleModifyColumnModification EOF ;
    public final EObject entryRuleModifyColumnModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModifyColumnModification = null;


        try {
            // InternalDBSchemaGen.g:2413:65: (iv_ruleModifyColumnModification= ruleModifyColumnModification EOF )
            // InternalDBSchemaGen.g:2414:2: iv_ruleModifyColumnModification= ruleModifyColumnModification EOF
            {
             newCompositeNode(grammarAccess.getModifyColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModifyColumnModification=ruleModifyColumnModification();

            state._fsp--;

             current =iv_ruleModifyColumnModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleModifyColumnModification"


    // $ANTLR start "ruleModifyColumnModification"
    // InternalDBSchemaGen.g:2420:1: ruleModifyColumnModification returns [EObject current=null] : (otherlv_0= 'modify' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) ) ;
    public final EObject ruleModifyColumnModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        EObject lv_column_2_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2426:2: ( (otherlv_0= 'modify' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) ) )
            // InternalDBSchemaGen.g:2427:2: (otherlv_0= 'modify' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) )
            {
            // InternalDBSchemaGen.g:2427:2: (otherlv_0= 'modify' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) ) )
            // InternalDBSchemaGen.g:2428:3: otherlv_0= 'modify' otherlv_1= 'column' ( (lv_column_2_0= ruleColumn ) )
            {
            otherlv_0=(Token)match(input,74,FOLLOW_60); 

            			newLeafNode(otherlv_0, grammarAccess.getModifyColumnModificationAccess().getModifyKeyword_0());
            		
            otherlv_1=(Token)match(input,72,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getModifyColumnModificationAccess().getColumnKeyword_1());
            		
            // InternalDBSchemaGen.g:2436:3: ( (lv_column_2_0= ruleColumn ) )
            // InternalDBSchemaGen.g:2437:4: (lv_column_2_0= ruleColumn )
            {
            // InternalDBSchemaGen.g:2437:4: (lv_column_2_0= ruleColumn )
            // InternalDBSchemaGen.g:2438:5: lv_column_2_0= ruleColumn
            {

            					newCompositeNode(grammarAccess.getModifyColumnModificationAccess().getColumnColumnParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_column_2_0=ruleColumn();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getModifyColumnModificationRule());
            					}
            					set(
            						current,
            						"column",
            						lv_column_2_0,
            						"org.xtext.example.dbschema.DBSchemaGen.Column");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModifyColumnModification"


    // $ANTLR start "entryRuleRenameColumnModification"
    // InternalDBSchemaGen.g:2459:1: entryRuleRenameColumnModification returns [EObject current=null] : iv_ruleRenameColumnModification= ruleRenameColumnModification EOF ;
    public final EObject entryRuleRenameColumnModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRenameColumnModification = null;


        try {
            // InternalDBSchemaGen.g:2459:65: (iv_ruleRenameColumnModification= ruleRenameColumnModification EOF )
            // InternalDBSchemaGen.g:2460:2: iv_ruleRenameColumnModification= ruleRenameColumnModification EOF
            {
             newCompositeNode(grammarAccess.getRenameColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRenameColumnModification=ruleRenameColumnModification();

            state._fsp--;

             current =iv_ruleRenameColumnModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleRenameColumnModification"


    // $ANTLR start "ruleRenameColumnModification"
    // InternalDBSchemaGen.g:2466:1: ruleRenameColumnModification returns [EObject current=null] : (otherlv_0= 'rename' otherlv_1= 'column' ( (lv_oldName_2_0= RULE_ID ) ) otherlv_3= 'to' ( (lv_newName_4_0= RULE_ID ) ) ) ;
    public final EObject ruleRenameColumnModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_oldName_2_0=null;
        Token otherlv_3=null;
        Token lv_newName_4_0=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:2472:2: ( (otherlv_0= 'rename' otherlv_1= 'column' ( (lv_oldName_2_0= RULE_ID ) ) otherlv_3= 'to' ( (lv_newName_4_0= RULE_ID ) ) ) )
            // InternalDBSchemaGen.g:2473:2: (otherlv_0= 'rename' otherlv_1= 'column' ( (lv_oldName_2_0= RULE_ID ) ) otherlv_3= 'to' ( (lv_newName_4_0= RULE_ID ) ) )
            {
            // InternalDBSchemaGen.g:2473:2: (otherlv_0= 'rename' otherlv_1= 'column' ( (lv_oldName_2_0= RULE_ID ) ) otherlv_3= 'to' ( (lv_newName_4_0= RULE_ID ) ) )
            // InternalDBSchemaGen.g:2474:3: otherlv_0= 'rename' otherlv_1= 'column' ( (lv_oldName_2_0= RULE_ID ) ) otherlv_3= 'to' ( (lv_newName_4_0= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,75,FOLLOW_60); 

            			newLeafNode(otherlv_0, grammarAccess.getRenameColumnModificationAccess().getRenameKeyword_0());
            		
            otherlv_1=(Token)match(input,72,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getRenameColumnModificationAccess().getColumnKeyword_1());
            		
            // InternalDBSchemaGen.g:2482:3: ( (lv_oldName_2_0= RULE_ID ) )
            // InternalDBSchemaGen.g:2483:4: (lv_oldName_2_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:2483:4: (lv_oldName_2_0= RULE_ID )
            // InternalDBSchemaGen.g:2484:5: lv_oldName_2_0= RULE_ID
            {
            lv_oldName_2_0=(Token)match(input,RULE_ID,FOLLOW_61); 

            					newLeafNode(lv_oldName_2_0, grammarAccess.getRenameColumnModificationAccess().getOldNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRenameColumnModificationRule());
            					}
            					setWithLastConsumed(
            						current,
            						"oldName",
            						lv_oldName_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,76,FOLLOW_3); 

            			newLeafNode(otherlv_3, grammarAccess.getRenameColumnModificationAccess().getToKeyword_3());
            		
            // InternalDBSchemaGen.g:2504:3: ( (lv_newName_4_0= RULE_ID ) )
            // InternalDBSchemaGen.g:2505:4: (lv_newName_4_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:2505:4: (lv_newName_4_0= RULE_ID )
            // InternalDBSchemaGen.g:2506:5: lv_newName_4_0= RULE_ID
            {
            lv_newName_4_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(lv_newName_4_0, grammarAccess.getRenameColumnModificationAccess().getNewNameIDTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRenameColumnModificationRule());
            					}
            					setWithLastConsumed(
            						current,
            						"newName",
            						lv_newName_4_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRenameColumnModification"


    // $ANTLR start "entryRuleAddConstraintModification"
    // InternalDBSchemaGen.g:2526:1: entryRuleAddConstraintModification returns [EObject current=null] : iv_ruleAddConstraintModification= ruleAddConstraintModification EOF ;
    public final EObject entryRuleAddConstraintModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAddConstraintModification = null;


        try {
            // InternalDBSchemaGen.g:2526:66: (iv_ruleAddConstraintModification= ruleAddConstraintModification EOF )
            // InternalDBSchemaGen.g:2527:2: iv_ruleAddConstraintModification= ruleAddConstraintModification EOF
            {
             newCompositeNode(grammarAccess.getAddConstraintModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAddConstraintModification=ruleAddConstraintModification();

            state._fsp--;

             current =iv_ruleAddConstraintModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleAddConstraintModification"


    // $ANTLR start "ruleAddConstraintModification"
    // InternalDBSchemaGen.g:2533:1: ruleAddConstraintModification returns [EObject current=null] : (otherlv_0= 'add' ( (lv_constraint_1_0= ruleTableConstraint ) ) ) ;
    public final EObject ruleAddConstraintModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_constraint_1_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2539:2: ( (otherlv_0= 'add' ( (lv_constraint_1_0= ruleTableConstraint ) ) ) )
            // InternalDBSchemaGen.g:2540:2: (otherlv_0= 'add' ( (lv_constraint_1_0= ruleTableConstraint ) ) )
            {
            // InternalDBSchemaGen.g:2540:2: (otherlv_0= 'add' ( (lv_constraint_1_0= ruleTableConstraint ) ) )
            // InternalDBSchemaGen.g:2541:3: otherlv_0= 'add' ( (lv_constraint_1_0= ruleTableConstraint ) )
            {
            otherlv_0=(Token)match(input,71,FOLLOW_62); 

            			newLeafNode(otherlv_0, grammarAccess.getAddConstraintModificationAccess().getAddKeyword_0());
            		
            // InternalDBSchemaGen.g:2545:3: ( (lv_constraint_1_0= ruleTableConstraint ) )
            // InternalDBSchemaGen.g:2546:4: (lv_constraint_1_0= ruleTableConstraint )
            {
            // InternalDBSchemaGen.g:2546:4: (lv_constraint_1_0= ruleTableConstraint )
            // InternalDBSchemaGen.g:2547:5: lv_constraint_1_0= ruleTableConstraint
            {

            					newCompositeNode(grammarAccess.getAddConstraintModificationAccess().getConstraintTableConstraintParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_constraint_1_0=ruleTableConstraint();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getAddConstraintModificationRule());
            					}
            					set(
            						current,
            						"constraint",
            						lv_constraint_1_0,
            						"org.xtext.example.dbschema.DBSchemaGen.TableConstraint");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAddConstraintModification"


    // $ANTLR start "entryRuleDropConstraintModification"
    // InternalDBSchemaGen.g:2568:1: entryRuleDropConstraintModification returns [EObject current=null] : iv_ruleDropConstraintModification= ruleDropConstraintModification EOF ;
    public final EObject entryRuleDropConstraintModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDropConstraintModification = null;


        try {
            // InternalDBSchemaGen.g:2568:67: (iv_ruleDropConstraintModification= ruleDropConstraintModification EOF )
            // InternalDBSchemaGen.g:2569:2: iv_ruleDropConstraintModification= ruleDropConstraintModification EOF
            {
             newCompositeNode(grammarAccess.getDropConstraintModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDropConstraintModification=ruleDropConstraintModification();

            state._fsp--;

             current =iv_ruleDropConstraintModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDropConstraintModification"


    // $ANTLR start "ruleDropConstraintModification"
    // InternalDBSchemaGen.g:2575:1: ruleDropConstraintModification returns [EObject current=null] : (otherlv_0= 'drop' ( (lv_constraint_1_0= ruleConstraintRef ) ) ) ;
    public final EObject ruleDropConstraintModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_constraint_1_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2581:2: ( (otherlv_0= 'drop' ( (lv_constraint_1_0= ruleConstraintRef ) ) ) )
            // InternalDBSchemaGen.g:2582:2: (otherlv_0= 'drop' ( (lv_constraint_1_0= ruleConstraintRef ) ) )
            {
            // InternalDBSchemaGen.g:2582:2: (otherlv_0= 'drop' ( (lv_constraint_1_0= ruleConstraintRef ) ) )
            // InternalDBSchemaGen.g:2583:3: otherlv_0= 'drop' ( (lv_constraint_1_0= ruleConstraintRef ) )
            {
            otherlv_0=(Token)match(input,73,FOLLOW_62); 

            			newLeafNode(otherlv_0, grammarAccess.getDropConstraintModificationAccess().getDropKeyword_0());
            		
            // InternalDBSchemaGen.g:2587:3: ( (lv_constraint_1_0= ruleConstraintRef ) )
            // InternalDBSchemaGen.g:2588:4: (lv_constraint_1_0= ruleConstraintRef )
            {
            // InternalDBSchemaGen.g:2588:4: (lv_constraint_1_0= ruleConstraintRef )
            // InternalDBSchemaGen.g:2589:5: lv_constraint_1_0= ruleConstraintRef
            {

            					newCompositeNode(grammarAccess.getDropConstraintModificationAccess().getConstraintConstraintRefParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_constraint_1_0=ruleConstraintRef();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getDropConstraintModificationRule());
            					}
            					set(
            						current,
            						"constraint",
            						lv_constraint_1_0,
            						"org.xtext.example.dbschema.DBSchemaGen.ConstraintRef");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDropConstraintModification"


    // $ANTLR start "entryRuleModifyConstraintModification"
    // InternalDBSchemaGen.g:2610:1: entryRuleModifyConstraintModification returns [EObject current=null] : iv_ruleModifyConstraintModification= ruleModifyConstraintModification EOF ;
    public final EObject entryRuleModifyConstraintModification() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModifyConstraintModification = null;


        try {
            // InternalDBSchemaGen.g:2610:69: (iv_ruleModifyConstraintModification= ruleModifyConstraintModification EOF )
            // InternalDBSchemaGen.g:2611:2: iv_ruleModifyConstraintModification= ruleModifyConstraintModification EOF
            {
             newCompositeNode(grammarAccess.getModifyConstraintModificationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModifyConstraintModification=ruleModifyConstraintModification();

            state._fsp--;

             current =iv_ruleModifyConstraintModification; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleModifyConstraintModification"


    // $ANTLR start "ruleModifyConstraintModification"
    // InternalDBSchemaGen.g:2617:1: ruleModifyConstraintModification returns [EObject current=null] : (otherlv_0= 'modify' ( (lv_constraint_1_0= ruleTableConstraint ) ) ) ;
    public final EObject ruleModifyConstraintModification() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_constraint_1_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2623:2: ( (otherlv_0= 'modify' ( (lv_constraint_1_0= ruleTableConstraint ) ) ) )
            // InternalDBSchemaGen.g:2624:2: (otherlv_0= 'modify' ( (lv_constraint_1_0= ruleTableConstraint ) ) )
            {
            // InternalDBSchemaGen.g:2624:2: (otherlv_0= 'modify' ( (lv_constraint_1_0= ruleTableConstraint ) ) )
            // InternalDBSchemaGen.g:2625:3: otherlv_0= 'modify' ( (lv_constraint_1_0= ruleTableConstraint ) )
            {
            otherlv_0=(Token)match(input,74,FOLLOW_62); 

            			newLeafNode(otherlv_0, grammarAccess.getModifyConstraintModificationAccess().getModifyKeyword_0());
            		
            // InternalDBSchemaGen.g:2629:3: ( (lv_constraint_1_0= ruleTableConstraint ) )
            // InternalDBSchemaGen.g:2630:4: (lv_constraint_1_0= ruleTableConstraint )
            {
            // InternalDBSchemaGen.g:2630:4: (lv_constraint_1_0= ruleTableConstraint )
            // InternalDBSchemaGen.g:2631:5: lv_constraint_1_0= ruleTableConstraint
            {

            					newCompositeNode(grammarAccess.getModifyConstraintModificationAccess().getConstraintTableConstraintParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_constraint_1_0=ruleTableConstraint();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getModifyConstraintModificationRule());
            					}
            					set(
            						current,
            						"constraint",
            						lv_constraint_1_0,
            						"org.xtext.example.dbschema.DBSchemaGen.TableConstraint");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModifyConstraintModification"


    // $ANTLR start "entryRuleConstraintRef"
    // InternalDBSchemaGen.g:2652:1: entryRuleConstraintRef returns [EObject current=null] : iv_ruleConstraintRef= ruleConstraintRef EOF ;
    public final EObject entryRuleConstraintRef() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConstraintRef = null;


        try {
            // InternalDBSchemaGen.g:2652:54: (iv_ruleConstraintRef= ruleConstraintRef EOF )
            // InternalDBSchemaGen.g:2653:2: iv_ruleConstraintRef= ruleConstraintRef EOF
            {
             newCompositeNode(grammarAccess.getConstraintRefRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConstraintRef=ruleConstraintRef();

            state._fsp--;

             current =iv_ruleConstraintRef; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleConstraintRef"


    // $ANTLR start "ruleConstraintRef"
    // InternalDBSchemaGen.g:2659:1: ruleConstraintRef returns [EObject current=null] : ( (otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) ) ) | (otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) ) ) | (otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) ) ) ) ;
    public final EObject ruleConstraintRef() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:2665:2: ( ( (otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) ) ) | (otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) ) ) | (otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) ) ) ) )
            // InternalDBSchemaGen.g:2666:2: ( (otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) ) ) | (otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) ) ) | (otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) ) ) )
            {
            // InternalDBSchemaGen.g:2666:2: ( (otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) ) ) | (otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) ) ) | (otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) ) ) )
            int alt31=3;
            switch ( input.LA(1) ) {
            case 38:
                {
                alt31=1;
                }
                break;
            case 39:
                {
                alt31=2;
                }
                break;
            case 43:
                {
                alt31=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }

            switch (alt31) {
                case 1 :
                    // InternalDBSchemaGen.g:2667:3: (otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) ) )
                    {
                    // InternalDBSchemaGen.g:2667:3: (otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) ) )
                    // InternalDBSchemaGen.g:2668:4: otherlv_0= 'primary_key' ( (otherlv_1= RULE_ID ) )
                    {
                    otherlv_0=(Token)match(input,38,FOLLOW_3); 

                    				newLeafNode(otherlv_0, grammarAccess.getConstraintRefAccess().getPrimary_keyKeyword_0_0());
                    			
                    // InternalDBSchemaGen.g:2672:4: ( (otherlv_1= RULE_ID ) )
                    // InternalDBSchemaGen.g:2673:5: (otherlv_1= RULE_ID )
                    {
                    // InternalDBSchemaGen.g:2673:5: (otherlv_1= RULE_ID )
                    // InternalDBSchemaGen.g:2674:6: otherlv_1= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getConstraintRefRule());
                    						}
                    					
                    otherlv_1=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_1, grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_0_1_0());
                    					

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:2687:3: (otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) ) )
                    {
                    // InternalDBSchemaGen.g:2687:3: (otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) ) )
                    // InternalDBSchemaGen.g:2688:4: otherlv_2= 'foreign_key' ( (otherlv_3= RULE_ID ) )
                    {
                    otherlv_2=(Token)match(input,39,FOLLOW_3); 

                    				newLeafNode(otherlv_2, grammarAccess.getConstraintRefAccess().getForeign_keyKeyword_1_0());
                    			
                    // InternalDBSchemaGen.g:2692:4: ( (otherlv_3= RULE_ID ) )
                    // InternalDBSchemaGen.g:2693:5: (otherlv_3= RULE_ID )
                    {
                    // InternalDBSchemaGen.g:2693:5: (otherlv_3= RULE_ID )
                    // InternalDBSchemaGen.g:2694:6: otherlv_3= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getConstraintRefRule());
                    						}
                    					
                    otherlv_3=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_3, grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_1_1_0());
                    					

                    }


                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:2707:3: (otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) ) )
                    {
                    // InternalDBSchemaGen.g:2707:3: (otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) ) )
                    // InternalDBSchemaGen.g:2708:4: otherlv_4= 'unique' ( (otherlv_5= RULE_ID ) )
                    {
                    otherlv_4=(Token)match(input,43,FOLLOW_3); 

                    				newLeafNode(otherlv_4, grammarAccess.getConstraintRefAccess().getUniqueKeyword_2_0());
                    			
                    // InternalDBSchemaGen.g:2712:4: ( (otherlv_5= RULE_ID ) )
                    // InternalDBSchemaGen.g:2713:5: (otherlv_5= RULE_ID )
                    {
                    // InternalDBSchemaGen.g:2713:5: (otherlv_5= RULE_ID )
                    // InternalDBSchemaGen.g:2714:6: otherlv_5= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getConstraintRefRule());
                    						}
                    					
                    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_2); 

                    						newLeafNode(otherlv_5, grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_2_1_0());
                    					

                    }


                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConstraintRef"


    // $ANTLR start "entryRuleDropCommand"
    // InternalDBSchemaGen.g:2730:1: entryRuleDropCommand returns [EObject current=null] : iv_ruleDropCommand= ruleDropCommand EOF ;
    public final EObject entryRuleDropCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDropCommand = null;


        try {
            // InternalDBSchemaGen.g:2730:52: (iv_ruleDropCommand= ruleDropCommand EOF )
            // InternalDBSchemaGen.g:2731:2: iv_ruleDropCommand= ruleDropCommand EOF
            {
             newCompositeNode(grammarAccess.getDropCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDropCommand=ruleDropCommand();

            state._fsp--;

             current =iv_ruleDropCommand; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDropCommand"


    // $ANTLR start "ruleDropCommand"
    // InternalDBSchemaGen.g:2737:1: ruleDropCommand returns [EObject current=null] : this_DropTableCommand_0= ruleDropTableCommand ;
    public final EObject ruleDropCommand() throws RecognitionException {
        EObject current = null;

        EObject this_DropTableCommand_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2743:2: (this_DropTableCommand_0= ruleDropTableCommand )
            // InternalDBSchemaGen.g:2744:2: this_DropTableCommand_0= ruleDropTableCommand
            {

            		newCompositeNode(grammarAccess.getDropCommandAccess().getDropTableCommandParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_DropTableCommand_0=ruleDropTableCommand();

            state._fsp--;


            		current = this_DropTableCommand_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDropCommand"


    // $ANTLR start "entryRuleDropTableCommand"
    // InternalDBSchemaGen.g:2755:1: entryRuleDropTableCommand returns [EObject current=null] : iv_ruleDropTableCommand= ruleDropTableCommand EOF ;
    public final EObject entryRuleDropTableCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDropTableCommand = null;


        try {
            // InternalDBSchemaGen.g:2755:57: (iv_ruleDropTableCommand= ruleDropTableCommand EOF )
            // InternalDBSchemaGen.g:2756:2: iv_ruleDropTableCommand= ruleDropTableCommand EOF
            {
             newCompositeNode(grammarAccess.getDropTableCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDropTableCommand=ruleDropTableCommand();

            state._fsp--;

             current =iv_ruleDropTableCommand; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleDropTableCommand"


    // $ANTLR start "ruleDropTableCommand"
    // InternalDBSchemaGen.g:2762:1: ruleDropTableCommand returns [EObject current=null] : (otherlv_0= 'drop' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) ( (lv_dropMode_3_0= ruleDropMode ) )? ) ;
    public final EObject ruleDropTableCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Enumerator lv_dropMode_3_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2768:2: ( (otherlv_0= 'drop' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) ( (lv_dropMode_3_0= ruleDropMode ) )? ) )
            // InternalDBSchemaGen.g:2769:2: (otherlv_0= 'drop' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) ( (lv_dropMode_3_0= ruleDropMode ) )? )
            {
            // InternalDBSchemaGen.g:2769:2: (otherlv_0= 'drop' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) ( (lv_dropMode_3_0= ruleDropMode ) )? )
            // InternalDBSchemaGen.g:2770:3: otherlv_0= 'drop' otherlv_1= 'table' ( (otherlv_2= RULE_ID ) ) ( (lv_dropMode_3_0= ruleDropMode ) )?
            {
            otherlv_0=(Token)match(input,73,FOLLOW_58); 

            			newLeafNode(otherlv_0, grammarAccess.getDropTableCommandAccess().getDropKeyword_0());
            		
            otherlv_1=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getDropTableCommandAccess().getTableKeyword_1());
            		
            // InternalDBSchemaGen.g:2778:3: ( (otherlv_2= RULE_ID ) )
            // InternalDBSchemaGen.g:2779:4: (otherlv_2= RULE_ID )
            {
            // InternalDBSchemaGen.g:2779:4: (otherlv_2= RULE_ID )
            // InternalDBSchemaGen.g:2780:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getDropTableCommandRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_63); 

            					newLeafNode(otherlv_2, grammarAccess.getDropTableCommandAccess().getTableTableCrossReference_2_0());
            				

            }


            }

            // InternalDBSchemaGen.g:2791:3: ( (lv_dropMode_3_0= ruleDropMode ) )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( ((LA32_0>=83 && LA32_0<=84)) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalDBSchemaGen.g:2792:4: (lv_dropMode_3_0= ruleDropMode )
                    {
                    // InternalDBSchemaGen.g:2792:4: (lv_dropMode_3_0= ruleDropMode )
                    // InternalDBSchemaGen.g:2793:5: lv_dropMode_3_0= ruleDropMode
                    {

                    					newCompositeNode(grammarAccess.getDropTableCommandAccess().getDropModeDropModeEnumRuleCall_3_0());
                    				
                    pushFollow(FOLLOW_2);
                    lv_dropMode_3_0=ruleDropMode();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getDropTableCommandRule());
                    					}
                    					set(
                    						current,
                    						"dropMode",
                    						lv_dropMode_3_0,
                    						"org.xtext.example.dbschema.DBSchemaGen.DropMode");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDropTableCommand"


    // $ANTLR start "entryRuleSchemaPattern"
    // InternalDBSchemaGen.g:2814:1: entryRuleSchemaPattern returns [EObject current=null] : iv_ruleSchemaPattern= ruleSchemaPattern EOF ;
    public final EObject entryRuleSchemaPattern() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSchemaPattern = null;


        try {
            // InternalDBSchemaGen.g:2814:54: (iv_ruleSchemaPattern= ruleSchemaPattern EOF )
            // InternalDBSchemaGen.g:2815:2: iv_ruleSchemaPattern= ruleSchemaPattern EOF
            {
             newCompositeNode(grammarAccess.getSchemaPatternRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSchemaPattern=ruleSchemaPattern();

            state._fsp--;

             current =iv_ruleSchemaPattern; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRuleSchemaPattern"


    // $ANTLR start "ruleSchemaPattern"
    // InternalDBSchemaGen.g:2821:1: ruleSchemaPattern returns [EObject current=null] : (otherlv_0= 'pattern' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'type' ( (lv_type_4_0= rulePatternType ) ) (otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}' )? otherlv_9= 'apply' otherlv_10= 'to' ( (otherlv_11= RULE_ID ) ) (otherlv_12= ',' ( (otherlv_13= RULE_ID ) ) )* otherlv_14= '}' ) ;
    public final EObject ruleSchemaPattern() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Enumerator lv_type_4_0 = null;

        EObject lv_options_7_0 = null;



        	enterRule();

        try {
            // InternalDBSchemaGen.g:2827:2: ( (otherlv_0= 'pattern' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'type' ( (lv_type_4_0= rulePatternType ) ) (otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}' )? otherlv_9= 'apply' otherlv_10= 'to' ( (otherlv_11= RULE_ID ) ) (otherlv_12= ',' ( (otherlv_13= RULE_ID ) ) )* otherlv_14= '}' ) )
            // InternalDBSchemaGen.g:2828:2: (otherlv_0= 'pattern' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'type' ( (lv_type_4_0= rulePatternType ) ) (otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}' )? otherlv_9= 'apply' otherlv_10= 'to' ( (otherlv_11= RULE_ID ) ) (otherlv_12= ',' ( (otherlv_13= RULE_ID ) ) )* otherlv_14= '}' )
            {
            // InternalDBSchemaGen.g:2828:2: (otherlv_0= 'pattern' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'type' ( (lv_type_4_0= rulePatternType ) ) (otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}' )? otherlv_9= 'apply' otherlv_10= 'to' ( (otherlv_11= RULE_ID ) ) (otherlv_12= ',' ( (otherlv_13= RULE_ID ) ) )* otherlv_14= '}' )
            // InternalDBSchemaGen.g:2829:3: otherlv_0= 'pattern' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'type' ( (lv_type_4_0= rulePatternType ) ) (otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}' )? otherlv_9= 'apply' otherlv_10= 'to' ( (otherlv_11= RULE_ID ) ) (otherlv_12= ',' ( (otherlv_13= RULE_ID ) ) )* otherlv_14= '}'
            {
            otherlv_0=(Token)match(input,77,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getSchemaPatternAccess().getPatternKeyword_0());
            		
            // InternalDBSchemaGen.g:2833:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDBSchemaGen.g:2834:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:2834:4: (lv_name_1_0= RULE_ID )
            // InternalDBSchemaGen.g:2835:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

            					newLeafNode(lv_name_1_0, grammarAccess.getSchemaPatternAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSchemaPatternRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,13,FOLLOW_64); 

            			newLeafNode(otherlv_2, grammarAccess.getSchemaPatternAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,59,FOLLOW_65); 

            			newLeafNode(otherlv_3, grammarAccess.getSchemaPatternAccess().getTypeKeyword_3());
            		
            // InternalDBSchemaGen.g:2859:3: ( (lv_type_4_0= rulePatternType ) )
            // InternalDBSchemaGen.g:2860:4: (lv_type_4_0= rulePatternType )
            {
            // InternalDBSchemaGen.g:2860:4: (lv_type_4_0= rulePatternType )
            // InternalDBSchemaGen.g:2861:5: lv_type_4_0= rulePatternType
            {

            					newCompositeNode(grammarAccess.getSchemaPatternAccess().getTypePatternTypeEnumRuleCall_4_0());
            				
            pushFollow(FOLLOW_66);
            lv_type_4_0=rulePatternType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSchemaPatternRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_4_0,
            						"org.xtext.example.dbschema.DBSchemaGen.PatternType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalDBSchemaGen.g:2878:3: (otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}' )?
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==78) ) {
                alt34=1;
            }
            switch (alt34) {
                case 1 :
                    // InternalDBSchemaGen.g:2879:4: otherlv_5= 'options' otherlv_6= '{' ( (lv_options_7_0= rulePatternOption ) )* otherlv_8= '}'
                    {
                    otherlv_5=(Token)match(input,78,FOLLOW_7); 

                    				newLeafNode(otherlv_5, grammarAccess.getSchemaPatternAccess().getOptionsKeyword_5_0());
                    			
                    otherlv_6=(Token)match(input,13,FOLLOW_67); 

                    				newLeafNode(otherlv_6, grammarAccess.getSchemaPatternAccess().getLeftCurlyBracketKeyword_5_1());
                    			
                    // InternalDBSchemaGen.g:2887:4: ( (lv_options_7_0= rulePatternOption ) )*
                    loop33:
                    do {
                        int alt33=2;
                        int LA33_0 = input.LA(1);

                        if ( (LA33_0==RULE_ID) ) {
                            alt33=1;
                        }


                        switch (alt33) {
                    	case 1 :
                    	    // InternalDBSchemaGen.g:2888:5: (lv_options_7_0= rulePatternOption )
                    	    {
                    	    // InternalDBSchemaGen.g:2888:5: (lv_options_7_0= rulePatternOption )
                    	    // InternalDBSchemaGen.g:2889:6: lv_options_7_0= rulePatternOption
                    	    {

                    	    						newCompositeNode(grammarAccess.getSchemaPatternAccess().getOptionsPatternOptionParserRuleCall_5_2_0());
                    	    					
                    	    pushFollow(FOLLOW_67);
                    	    lv_options_7_0=rulePatternOption();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getSchemaPatternRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"options",
                    	    							lv_options_7_0,
                    	    							"org.xtext.example.dbschema.DBSchemaGen.PatternOption");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop33;
                        }
                    } while (true);

                    otherlv_8=(Token)match(input,18,FOLLOW_68); 

                    				newLeafNode(otherlv_8, grammarAccess.getSchemaPatternAccess().getRightCurlyBracketKeyword_5_3());
                    			

                    }
                    break;

            }

            otherlv_9=(Token)match(input,79,FOLLOW_61); 

            			newLeafNode(otherlv_9, grammarAccess.getSchemaPatternAccess().getApplyKeyword_6());
            		
            otherlv_10=(Token)match(input,76,FOLLOW_3); 

            			newLeafNode(otherlv_10, grammarAccess.getSchemaPatternAccess().getToKeyword_7());
            		
            // InternalDBSchemaGen.g:2919:3: ( (otherlv_11= RULE_ID ) )
            // InternalDBSchemaGen.g:2920:4: (otherlv_11= RULE_ID )
            {
            // InternalDBSchemaGen.g:2920:4: (otherlv_11= RULE_ID )
            // InternalDBSchemaGen.g:2921:5: otherlv_11= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSchemaPatternRule());
            					}
            				
            otherlv_11=(Token)match(input,RULE_ID,FOLLOW_69); 

            					newLeafNode(otherlv_11, grammarAccess.getSchemaPatternAccess().getTablesTableCrossReference_8_0());
            				

            }


            }

            // InternalDBSchemaGen.g:2932:3: (otherlv_12= ',' ( (otherlv_13= RULE_ID ) ) )*
            loop35:
            do {
                int alt35=2;
                int LA35_0 = input.LA(1);

                if ( (LA35_0==28) ) {
                    alt35=1;
                }


                switch (alt35) {
            	case 1 :
            	    // InternalDBSchemaGen.g:2933:4: otherlv_12= ',' ( (otherlv_13= RULE_ID ) )
            	    {
            	    otherlv_12=(Token)match(input,28,FOLLOW_3); 

            	    				newLeafNode(otherlv_12, grammarAccess.getSchemaPatternAccess().getCommaKeyword_9_0());
            	    			
            	    // InternalDBSchemaGen.g:2937:4: ( (otherlv_13= RULE_ID ) )
            	    // InternalDBSchemaGen.g:2938:5: (otherlv_13= RULE_ID )
            	    {
            	    // InternalDBSchemaGen.g:2938:5: (otherlv_13= RULE_ID )
            	    // InternalDBSchemaGen.g:2939:6: otherlv_13= RULE_ID
            	    {

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getSchemaPatternRule());
            	    						}
            	    					
            	    otherlv_13=(Token)match(input,RULE_ID,FOLLOW_69); 

            	    						newLeafNode(otherlv_13, grammarAccess.getSchemaPatternAccess().getTablesTableCrossReference_9_1_0());
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop35;
                }
            } while (true);

            otherlv_14=(Token)match(input,18,FOLLOW_2); 

            			newLeafNode(otherlv_14, grammarAccess.getSchemaPatternAccess().getRightCurlyBracketKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSchemaPattern"


    // $ANTLR start "entryRulePatternOption"
    // InternalDBSchemaGen.g:2959:1: entryRulePatternOption returns [EObject current=null] : iv_rulePatternOption= rulePatternOption EOF ;
    public final EObject entryRulePatternOption() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePatternOption = null;


        try {
            // InternalDBSchemaGen.g:2959:54: (iv_rulePatternOption= rulePatternOption EOF )
            // InternalDBSchemaGen.g:2960:2: iv_rulePatternOption= rulePatternOption EOF
            {
             newCompositeNode(grammarAccess.getPatternOptionRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePatternOption=rulePatternOption();

            state._fsp--;

             current =iv_rulePatternOption; 
            match(input,EOF,FOLLOW_2); 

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
    // $ANTLR end "entryRulePatternOption"


    // $ANTLR start "rulePatternOption"
    // InternalDBSchemaGen.g:2966:1: rulePatternOption returns [EObject current=null] : ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) ) ;
    public final EObject rulePatternOption() throws RecognitionException {
        EObject current = null;

        Token lv_key_0_0=null;
        Token otherlv_1=null;
        Token lv_value_2_0=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:2972:2: ( ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) ) )
            // InternalDBSchemaGen.g:2973:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) )
            {
            // InternalDBSchemaGen.g:2973:2: ( ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) ) )
            // InternalDBSchemaGen.g:2974:3: ( (lv_key_0_0= RULE_ID ) ) otherlv_1= ':' ( (lv_value_2_0= RULE_STRING ) )
            {
            // InternalDBSchemaGen.g:2974:3: ( (lv_key_0_0= RULE_ID ) )
            // InternalDBSchemaGen.g:2975:4: (lv_key_0_0= RULE_ID )
            {
            // InternalDBSchemaGen.g:2975:4: (lv_key_0_0= RULE_ID )
            // InternalDBSchemaGen.g:2976:5: lv_key_0_0= RULE_ID
            {
            lv_key_0_0=(Token)match(input,RULE_ID,FOLLOW_26); 

            					newLeafNode(lv_key_0_0, grammarAccess.getPatternOptionAccess().getKeyIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPatternOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"key",
            						lv_key_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,30,FOLLOW_11); 

            			newLeafNode(otherlv_1, grammarAccess.getPatternOptionAccess().getColonKeyword_1());
            		
            // InternalDBSchemaGen.g:2996:3: ( (lv_value_2_0= RULE_STRING ) )
            // InternalDBSchemaGen.g:2997:4: (lv_value_2_0= RULE_STRING )
            {
            // InternalDBSchemaGen.g:2997:4: (lv_value_2_0= RULE_STRING )
            // InternalDBSchemaGen.g:2998:5: lv_value_2_0= RULE_STRING
            {
            lv_value_2_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

            					newLeafNode(lv_value_2_0, grammarAccess.getPatternOptionAccess().getValueSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPatternOptionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"value",
            						lv_value_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePatternOption"


    // $ANTLR start "rulePatternType"
    // InternalDBSchemaGen.g:3018:1: rulePatternType returns [Enumerator current=null] : ( (enumLiteral_0= 'audit' ) | (enumLiteral_1= 'versioning' ) | (enumLiteral_2= 'soft_delete' ) ) ;
    public final Enumerator rulePatternType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3024:2: ( ( (enumLiteral_0= 'audit' ) | (enumLiteral_1= 'versioning' ) | (enumLiteral_2= 'soft_delete' ) ) )
            // InternalDBSchemaGen.g:3025:2: ( (enumLiteral_0= 'audit' ) | (enumLiteral_1= 'versioning' ) | (enumLiteral_2= 'soft_delete' ) )
            {
            // InternalDBSchemaGen.g:3025:2: ( (enumLiteral_0= 'audit' ) | (enumLiteral_1= 'versioning' ) | (enumLiteral_2= 'soft_delete' ) )
            int alt36=3;
            switch ( input.LA(1) ) {
            case 80:
                {
                alt36=1;
                }
                break;
            case 81:
                {
                alt36=2;
                }
                break;
            case 82:
                {
                alt36=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 36, 0, input);

                throw nvae;
            }

            switch (alt36) {
                case 1 :
                    // InternalDBSchemaGen.g:3026:3: (enumLiteral_0= 'audit' )
                    {
                    // InternalDBSchemaGen.g:3026:3: (enumLiteral_0= 'audit' )
                    // InternalDBSchemaGen.g:3027:4: enumLiteral_0= 'audit'
                    {
                    enumLiteral_0=(Token)match(input,80,FOLLOW_2); 

                    				current = grammarAccess.getPatternTypeAccess().getAUDITEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getPatternTypeAccess().getAUDITEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3034:3: (enumLiteral_1= 'versioning' )
                    {
                    // InternalDBSchemaGen.g:3034:3: (enumLiteral_1= 'versioning' )
                    // InternalDBSchemaGen.g:3035:4: enumLiteral_1= 'versioning'
                    {
                    enumLiteral_1=(Token)match(input,81,FOLLOW_2); 

                    				current = grammarAccess.getPatternTypeAccess().getVERSIONINGEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getPatternTypeAccess().getVERSIONINGEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:3042:3: (enumLiteral_2= 'soft_delete' )
                    {
                    // InternalDBSchemaGen.g:3042:3: (enumLiteral_2= 'soft_delete' )
                    // InternalDBSchemaGen.g:3043:4: enumLiteral_2= 'soft_delete'
                    {
                    enumLiteral_2=(Token)match(input,82,FOLLOW_2); 

                    				current = grammarAccess.getPatternTypeAccess().getSOFT_DELETEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getPatternTypeAccess().getSOFT_DELETEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePatternType"


    // $ANTLR start "ruleDropMode"
    // InternalDBSchemaGen.g:3053:1: ruleDropMode returns [Enumerator current=null] : ( (enumLiteral_0= 'cascade' ) | (enumLiteral_1= 'restrict' ) ) ;
    public final Enumerator ruleDropMode() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3059:2: ( ( (enumLiteral_0= 'cascade' ) | (enumLiteral_1= 'restrict' ) ) )
            // InternalDBSchemaGen.g:3060:2: ( (enumLiteral_0= 'cascade' ) | (enumLiteral_1= 'restrict' ) )
            {
            // InternalDBSchemaGen.g:3060:2: ( (enumLiteral_0= 'cascade' ) | (enumLiteral_1= 'restrict' ) )
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( (LA37_0==83) ) {
                alt37=1;
            }
            else if ( (LA37_0==84) ) {
                alt37=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 37, 0, input);

                throw nvae;
            }
            switch (alt37) {
                case 1 :
                    // InternalDBSchemaGen.g:3061:3: (enumLiteral_0= 'cascade' )
                    {
                    // InternalDBSchemaGen.g:3061:3: (enumLiteral_0= 'cascade' )
                    // InternalDBSchemaGen.g:3062:4: enumLiteral_0= 'cascade'
                    {
                    enumLiteral_0=(Token)match(input,83,FOLLOW_2); 

                    				current = grammarAccess.getDropModeAccess().getCASCADEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getDropModeAccess().getCASCADEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3069:3: (enumLiteral_1= 'restrict' )
                    {
                    // InternalDBSchemaGen.g:3069:3: (enumLiteral_1= 'restrict' )
                    // InternalDBSchemaGen.g:3070:4: enumLiteral_1= 'restrict'
                    {
                    enumLiteral_1=(Token)match(input,84,FOLLOW_2); 

                    				current = grammarAccess.getDropModeAccess().getRESTRICTEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getDropModeAccess().getRESTRICTEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDropMode"


    // $ANTLR start "ruleTriggerEvent"
    // InternalDBSchemaGen.g:3080:1: ruleTriggerEvent returns [Enumerator current=null] : ( (enumLiteral_0= 'INSERT' ) | (enumLiteral_1= 'UPDATE' ) | (enumLiteral_2= 'DELETE' ) ) ;
    public final Enumerator ruleTriggerEvent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3086:2: ( ( (enumLiteral_0= 'INSERT' ) | (enumLiteral_1= 'UPDATE' ) | (enumLiteral_2= 'DELETE' ) ) )
            // InternalDBSchemaGen.g:3087:2: ( (enumLiteral_0= 'INSERT' ) | (enumLiteral_1= 'UPDATE' ) | (enumLiteral_2= 'DELETE' ) )
            {
            // InternalDBSchemaGen.g:3087:2: ( (enumLiteral_0= 'INSERT' ) | (enumLiteral_1= 'UPDATE' ) | (enumLiteral_2= 'DELETE' ) )
            int alt38=3;
            switch ( input.LA(1) ) {
            case 85:
                {
                alt38=1;
                }
                break;
            case 86:
                {
                alt38=2;
                }
                break;
            case 87:
                {
                alt38=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 38, 0, input);

                throw nvae;
            }

            switch (alt38) {
                case 1 :
                    // InternalDBSchemaGen.g:3088:3: (enumLiteral_0= 'INSERT' )
                    {
                    // InternalDBSchemaGen.g:3088:3: (enumLiteral_0= 'INSERT' )
                    // InternalDBSchemaGen.g:3089:4: enumLiteral_0= 'INSERT'
                    {
                    enumLiteral_0=(Token)match(input,85,FOLLOW_2); 

                    				current = grammarAccess.getTriggerEventAccess().getINSERTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getTriggerEventAccess().getINSERTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3096:3: (enumLiteral_1= 'UPDATE' )
                    {
                    // InternalDBSchemaGen.g:3096:3: (enumLiteral_1= 'UPDATE' )
                    // InternalDBSchemaGen.g:3097:4: enumLiteral_1= 'UPDATE'
                    {
                    enumLiteral_1=(Token)match(input,86,FOLLOW_2); 

                    				current = grammarAccess.getTriggerEventAccess().getUPDATEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getTriggerEventAccess().getUPDATEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:3104:3: (enumLiteral_2= 'DELETE' )
                    {
                    // InternalDBSchemaGen.g:3104:3: (enumLiteral_2= 'DELETE' )
                    // InternalDBSchemaGen.g:3105:4: enumLiteral_2= 'DELETE'
                    {
                    enumLiteral_2=(Token)match(input,87,FOLLOW_2); 

                    				current = grammarAccess.getTriggerEventAccess().getDELETEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getTriggerEventAccess().getDELETEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTriggerEvent"


    // $ANTLR start "ruleTriggerTiming"
    // InternalDBSchemaGen.g:3115:1: ruleTriggerTiming returns [Enumerator current=null] : ( (enumLiteral_0= 'BEFORE' ) | (enumLiteral_1= 'AFTER' ) | (enumLiteral_2= 'INSTEAD OF' ) ) ;
    public final Enumerator ruleTriggerTiming() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3121:2: ( ( (enumLiteral_0= 'BEFORE' ) | (enumLiteral_1= 'AFTER' ) | (enumLiteral_2= 'INSTEAD OF' ) ) )
            // InternalDBSchemaGen.g:3122:2: ( (enumLiteral_0= 'BEFORE' ) | (enumLiteral_1= 'AFTER' ) | (enumLiteral_2= 'INSTEAD OF' ) )
            {
            // InternalDBSchemaGen.g:3122:2: ( (enumLiteral_0= 'BEFORE' ) | (enumLiteral_1= 'AFTER' ) | (enumLiteral_2= 'INSTEAD OF' ) )
            int alt39=3;
            switch ( input.LA(1) ) {
            case 88:
                {
                alt39=1;
                }
                break;
            case 89:
                {
                alt39=2;
                }
                break;
            case 90:
                {
                alt39=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 39, 0, input);

                throw nvae;
            }

            switch (alt39) {
                case 1 :
                    // InternalDBSchemaGen.g:3123:3: (enumLiteral_0= 'BEFORE' )
                    {
                    // InternalDBSchemaGen.g:3123:3: (enumLiteral_0= 'BEFORE' )
                    // InternalDBSchemaGen.g:3124:4: enumLiteral_0= 'BEFORE'
                    {
                    enumLiteral_0=(Token)match(input,88,FOLLOW_2); 

                    				current = grammarAccess.getTriggerTimingAccess().getBEFOREEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getTriggerTimingAccess().getBEFOREEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3131:3: (enumLiteral_1= 'AFTER' )
                    {
                    // InternalDBSchemaGen.g:3131:3: (enumLiteral_1= 'AFTER' )
                    // InternalDBSchemaGen.g:3132:4: enumLiteral_1= 'AFTER'
                    {
                    enumLiteral_1=(Token)match(input,89,FOLLOW_2); 

                    				current = grammarAccess.getTriggerTimingAccess().getAFTEREnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getTriggerTimingAccess().getAFTEREnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:3139:3: (enumLiteral_2= 'INSTEAD OF' )
                    {
                    // InternalDBSchemaGen.g:3139:3: (enumLiteral_2= 'INSTEAD OF' )
                    // InternalDBSchemaGen.g:3140:4: enumLiteral_2= 'INSTEAD OF'
                    {
                    enumLiteral_2=(Token)match(input,90,FOLLOW_2); 

                    				current = grammarAccess.getTriggerTimingAccess().getINSTEAD_OFEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getTriggerTimingAccess().getINSTEAD_OFEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleTriggerTiming"


    // $ANTLR start "ruleDatabaseType"
    // InternalDBSchemaGen.g:3150:1: ruleDatabaseType returns [Enumerator current=null] : ( (enumLiteral_0= 'MySQL' ) | (enumLiteral_1= 'PostgreSQL' ) | (enumLiteral_2= 'Oracle' ) ) ;
    public final Enumerator ruleDatabaseType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3156:2: ( ( (enumLiteral_0= 'MySQL' ) | (enumLiteral_1= 'PostgreSQL' ) | (enumLiteral_2= 'Oracle' ) ) )
            // InternalDBSchemaGen.g:3157:2: ( (enumLiteral_0= 'MySQL' ) | (enumLiteral_1= 'PostgreSQL' ) | (enumLiteral_2= 'Oracle' ) )
            {
            // InternalDBSchemaGen.g:3157:2: ( (enumLiteral_0= 'MySQL' ) | (enumLiteral_1= 'PostgreSQL' ) | (enumLiteral_2= 'Oracle' ) )
            int alt40=3;
            switch ( input.LA(1) ) {
            case 91:
                {
                alt40=1;
                }
                break;
            case 92:
                {
                alt40=2;
                }
                break;
            case 93:
                {
                alt40=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 40, 0, input);

                throw nvae;
            }

            switch (alt40) {
                case 1 :
                    // InternalDBSchemaGen.g:3158:3: (enumLiteral_0= 'MySQL' )
                    {
                    // InternalDBSchemaGen.g:3158:3: (enumLiteral_0= 'MySQL' )
                    // InternalDBSchemaGen.g:3159:4: enumLiteral_0= 'MySQL'
                    {
                    enumLiteral_0=(Token)match(input,91,FOLLOW_2); 

                    				current = grammarAccess.getDatabaseTypeAccess().getMYSQLEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getDatabaseTypeAccess().getMYSQLEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3166:3: (enumLiteral_1= 'PostgreSQL' )
                    {
                    // InternalDBSchemaGen.g:3166:3: (enumLiteral_1= 'PostgreSQL' )
                    // InternalDBSchemaGen.g:3167:4: enumLiteral_1= 'PostgreSQL'
                    {
                    enumLiteral_1=(Token)match(input,92,FOLLOW_2); 

                    				current = grammarAccess.getDatabaseTypeAccess().getPOSTGRESQLEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getDatabaseTypeAccess().getPOSTGRESQLEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:3174:3: (enumLiteral_2= 'Oracle' )
                    {
                    // InternalDBSchemaGen.g:3174:3: (enumLiteral_2= 'Oracle' )
                    // InternalDBSchemaGen.g:3175:4: enumLiteral_2= 'Oracle'
                    {
                    enumLiteral_2=(Token)match(input,93,FOLLOW_2); 

                    				current = grammarAccess.getDatabaseTypeAccess().getORACLEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getDatabaseTypeAccess().getORACLEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDatabaseType"


    // $ANTLR start "ruleReferentialAction"
    // InternalDBSchemaGen.g:3185:1: ruleReferentialAction returns [Enumerator current=null] : ( (enumLiteral_0= 'CASCADE' ) | (enumLiteral_1= 'SET NULL' ) | (enumLiteral_2= 'RESTRICT' ) ) ;
    public final Enumerator ruleReferentialAction() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3191:2: ( ( (enumLiteral_0= 'CASCADE' ) | (enumLiteral_1= 'SET NULL' ) | (enumLiteral_2= 'RESTRICT' ) ) )
            // InternalDBSchemaGen.g:3192:2: ( (enumLiteral_0= 'CASCADE' ) | (enumLiteral_1= 'SET NULL' ) | (enumLiteral_2= 'RESTRICT' ) )
            {
            // InternalDBSchemaGen.g:3192:2: ( (enumLiteral_0= 'CASCADE' ) | (enumLiteral_1= 'SET NULL' ) | (enumLiteral_2= 'RESTRICT' ) )
            int alt41=3;
            switch ( input.LA(1) ) {
            case 94:
                {
                alt41=1;
                }
                break;
            case 95:
                {
                alt41=2;
                }
                break;
            case 96:
                {
                alt41=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 41, 0, input);

                throw nvae;
            }

            switch (alt41) {
                case 1 :
                    // InternalDBSchemaGen.g:3193:3: (enumLiteral_0= 'CASCADE' )
                    {
                    // InternalDBSchemaGen.g:3193:3: (enumLiteral_0= 'CASCADE' )
                    // InternalDBSchemaGen.g:3194:4: enumLiteral_0= 'CASCADE'
                    {
                    enumLiteral_0=(Token)match(input,94,FOLLOW_2); 

                    				current = grammarAccess.getReferentialActionAccess().getCASCADEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getReferentialActionAccess().getCASCADEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3201:3: (enumLiteral_1= 'SET NULL' )
                    {
                    // InternalDBSchemaGen.g:3201:3: (enumLiteral_1= 'SET NULL' )
                    // InternalDBSchemaGen.g:3202:4: enumLiteral_1= 'SET NULL'
                    {
                    enumLiteral_1=(Token)match(input,95,FOLLOW_2); 

                    				current = grammarAccess.getReferentialActionAccess().getSET_NULLEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getReferentialActionAccess().getSET_NULLEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:3209:3: (enumLiteral_2= 'RESTRICT' )
                    {
                    // InternalDBSchemaGen.g:3209:3: (enumLiteral_2= 'RESTRICT' )
                    // InternalDBSchemaGen.g:3210:4: enumLiteral_2= 'RESTRICT'
                    {
                    enumLiteral_2=(Token)match(input,96,FOLLOW_2); 

                    				current = grammarAccess.getReferentialActionAccess().getRESTRICTEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getReferentialActionAccess().getRESTRICTEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleReferentialAction"


    // $ANTLR start "ruleIndexType"
    // InternalDBSchemaGen.g:3220:1: ruleIndexType returns [Enumerator current=null] : ( (enumLiteral_0= 'BTREE' ) | (enumLiteral_1= 'HASH' ) ) ;
    public final Enumerator ruleIndexType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3226:2: ( ( (enumLiteral_0= 'BTREE' ) | (enumLiteral_1= 'HASH' ) ) )
            // InternalDBSchemaGen.g:3227:2: ( (enumLiteral_0= 'BTREE' ) | (enumLiteral_1= 'HASH' ) )
            {
            // InternalDBSchemaGen.g:3227:2: ( (enumLiteral_0= 'BTREE' ) | (enumLiteral_1= 'HASH' ) )
            int alt42=2;
            int LA42_0 = input.LA(1);

            if ( (LA42_0==97) ) {
                alt42=1;
            }
            else if ( (LA42_0==98) ) {
                alt42=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 42, 0, input);

                throw nvae;
            }
            switch (alt42) {
                case 1 :
                    // InternalDBSchemaGen.g:3228:3: (enumLiteral_0= 'BTREE' )
                    {
                    // InternalDBSchemaGen.g:3228:3: (enumLiteral_0= 'BTREE' )
                    // InternalDBSchemaGen.g:3229:4: enumLiteral_0= 'BTREE'
                    {
                    enumLiteral_0=(Token)match(input,97,FOLLOW_2); 

                    				current = grammarAccess.getIndexTypeAccess().getBTREEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getIndexTypeAccess().getBTREEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3236:3: (enumLiteral_1= 'HASH' )
                    {
                    // InternalDBSchemaGen.g:3236:3: (enumLiteral_1= 'HASH' )
                    // InternalDBSchemaGen.g:3237:4: enumLiteral_1= 'HASH'
                    {
                    enumLiteral_1=(Token)match(input,98,FOLLOW_2); 

                    				current = grammarAccess.getIndexTypeAccess().getHASHEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getIndexTypeAccess().getHASHEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIndexType"


    // $ANTLR start "ruleYesNo"
    // InternalDBSchemaGen.g:3247:1: ruleYesNo returns [Enumerator current=null] : ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) ) ;
    public final Enumerator ruleYesNo() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalDBSchemaGen.g:3253:2: ( ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) ) )
            // InternalDBSchemaGen.g:3254:2: ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) )
            {
            // InternalDBSchemaGen.g:3254:2: ( (enumLiteral_0= 'true' ) | (enumLiteral_1= 'false' ) )
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==99) ) {
                alt43=1;
            }
            else if ( (LA43_0==100) ) {
                alt43=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 43, 0, input);

                throw nvae;
            }
            switch (alt43) {
                case 1 :
                    // InternalDBSchemaGen.g:3255:3: (enumLiteral_0= 'true' )
                    {
                    // InternalDBSchemaGen.g:3255:3: (enumLiteral_0= 'true' )
                    // InternalDBSchemaGen.g:3256:4: enumLiteral_0= 'true'
                    {
                    enumLiteral_0=(Token)match(input,99,FOLLOW_2); 

                    				current = grammarAccess.getYesNoAccess().getYESEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getYesNoAccess().getYESEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:3263:3: (enumLiteral_1= 'false' )
                    {
                    // InternalDBSchemaGen.g:3263:3: (enumLiteral_1= 'false' )
                    // InternalDBSchemaGen.g:3264:4: enumLiteral_1= 'false'
                    {
                    enumLiteral_1=(Token)match(input,100,FOLLOW_2); 

                    				current = grammarAccess.getYesNoAccess().getNOEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getYesNoAccess().getNOEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleYesNo"

    // Delegated rules


    protected DFA30 dfa30 = new DFA30(this);
    static final String dfa_1s = "\13\uffff";
    static final String dfa_2s = "\1\107\3\46\7\uffff";
    static final String dfa_3s = "\1\113\3\110\7\uffff";
    static final String dfa_4s = "\4\uffff\1\4\1\5\1\1\1\2\1\6\1\3\1\7";
    static final String dfa_5s = "\13\uffff}>";
    static final String[] dfa_6s = {
            "\1\1\1\uffff\1\2\1\3\1\4",
            "\2\5\3\uffff\1\5\34\uffff\1\6",
            "\2\10\3\uffff\1\10\34\uffff\1\7",
            "\2\12\3\uffff\1\12\34\uffff\1\11",
            "",
            "",
            "",
            "",
            "",
            "",
            ""
    };

    static final short[] dfa_1 = DFA.unpackEncodedString(dfa_1s);
    static final char[] dfa_2 = DFA.unpackEncodedStringToUnsignedChars(dfa_2s);
    static final char[] dfa_3 = DFA.unpackEncodedStringToUnsignedChars(dfa_3s);
    static final short[] dfa_4 = DFA.unpackEncodedString(dfa_4s);
    static final short[] dfa_5 = DFA.unpackEncodedString(dfa_5s);
    static final short[][] dfa_6 = unpackEncodedStringArray(dfa_6s);

    class DFA30 extends DFA {

        public DFA30(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 30;
            this.eot = dfa_1;
            this.eof = dfa_1;
            this.min = dfa_2;
            this.max = dfa_3;
            this.accept = dfa_4;
            this.special = dfa_5;
            this.transition = dfa_6;
        }
        public String getDescription() {
            return "2255:2: (this_AddColumnModification_0= ruleAddColumnModification | this_DropColumnModification_1= ruleDropColumnModification | this_ModifyColumnModification_2= ruleModifyColumnModification | this_RenameColumnModification_3= ruleRenameColumnModification | this_AddConstraintModification_4= ruleAddConstraintModification | this_DropConstraintModification_5= ruleDropConstraintModification | this_ModifyConstraintModification_6= ruleModifyConstraintModification )";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x1104800001001002L,0x0000000000002242L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x1104800001000002L,0x0000000000002242L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000002L,0x0000000000002000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000000L,0x0000000038000000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000038000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000030000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x000008C002040010L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x000008C000040000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000004000002L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000030000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000003F80000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000700000000002L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000060000000002L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0000000000000000L,0x00000001C0000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000040000000002L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0001000000000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0002000000040000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000000000000000L,0x0000001800000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0008000000000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0010000000000000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x00E0000000040000L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x00C0000000040000L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0080000000040000L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0200000000000000L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0400000000000000L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0800000000040000L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0000000000000000L,0x0000000600000000L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x2000000000000000L});
    public static final BitSet FOLLOW_48 = new BitSet(new long[]{0x0000000000000000L,0x0000000000E00000L});
    public static final BitSet FOLLOW_49 = new BitSet(new long[]{0x4000000000000000L});
    public static final BitSet FOLLOW_50 = new BitSet(new long[]{0x8000000000000000L});
    public static final BitSet FOLLOW_51 = new BitSet(new long[]{0x0000000000000000L,0x0000000007000000L});
    public static final BitSet FOLLOW_52 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000001L});
    public static final BitSet FOLLOW_53 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000004L});
    public static final BitSet FOLLOW_54 = new BitSet(new long[]{0x0000000020000010L});
    public static final BitSet FOLLOW_55 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000008L});
    public static final BitSet FOLLOW_56 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_57 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000020L});
    public static final BitSet FOLLOW_58 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_59 = new BitSet(new long[]{0x0000000000040000L,0x0000000000000E80L});
    public static final BitSet FOLLOW_60 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000100L});
    public static final BitSet FOLLOW_61 = new BitSet(new long[]{0x0000000000000000L,0x0000000000001000L});
    public static final BitSet FOLLOW_62 = new BitSet(new long[]{0x000008C000000000L});
    public static final BitSet FOLLOW_63 = new BitSet(new long[]{0x0000000000000002L,0x0000000000180000L});
    public static final BitSet FOLLOW_64 = new BitSet(new long[]{0x0800000000000000L});
    public static final BitSet FOLLOW_65 = new BitSet(new long[]{0x0000000000000000L,0x0000000000070000L});
    public static final BitSet FOLLOW_66 = new BitSet(new long[]{0x0000000000000000L,0x000000000000C000L});
    public static final BitSet FOLLOW_67 = new BitSet(new long[]{0x0000000000040010L});
    public static final BitSet FOLLOW_68 = new BitSet(new long[]{0x0000000000000000L,0x0000000000008000L});
    public static final BitSet FOLLOW_69 = new BitSet(new long[]{0x0000000010040000L});

}