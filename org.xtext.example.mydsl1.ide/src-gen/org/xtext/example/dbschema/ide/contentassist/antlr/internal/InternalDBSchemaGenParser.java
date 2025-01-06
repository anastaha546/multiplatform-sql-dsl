package org.xtext.example.dbschema.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.xtext.example.dbschema.services.DBSchemaGenGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalDBSchemaGenParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'INTEGER'", "'BOOL'", "'DATE'", "'TIMESTAMP'", "'TEXT'", "'audit'", "'versioning'", "'soft_delete'", "'cascade'", "'restrict'", "'INSERT'", "'UPDATE'", "'DELETE'", "'BEFORE'", "'AFTER'", "'INSTEAD OF'", "'MySQL'", "'PostgreSQL'", "'Oracle'", "'CASCADE'", "'SET NULL'", "'RESTRICT'", "'BTREE'", "'HASH'", "'true'", "'false'", "'schema'", "'config'", "'{'", "'target'", "'database'", "'}'", "'charset'", "'version'", "'dbname'", "'host'", "'port'", "'dbusername'", "'dbpassword'", "'table'", "'enable_audit'", "'track'", "'('", "')'", "','", "':'", "'primary_key'", "'foreign_key'", "'references'", "'on_delete'", "'on_update'", "'unique'", "'view'", "'select'", "'materialized'", "'sequence'", "'start'", "'increment'", "'min_value'", "'max_value'", "'cycle'", "'index'", "'on'", "'columns'", "'type'", "'trigger'", "'event'", "'action'", "'timing'", "'function'", "'procedure'", "'parameters'", "'returns'", "'language'", "'body'", "'alter'", "'add'", "'column'", "'drop'", "'modify'", "'rename'", "'to'", "'pattern'", "'apply'", "'options'", "'VARCHAR'", "'DECIMAL'", "'not_null'", "'auto_increment'", "'default'"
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

    	public void setGrammarAccess(DBSchemaGenGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleDatabaseSchema"
    // InternalDBSchemaGen.g:53:1: entryRuleDatabaseSchema : ruleDatabaseSchema EOF ;
    public final void entryRuleDatabaseSchema() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:54:1: ( ruleDatabaseSchema EOF )
            // InternalDBSchemaGen.g:55:1: ruleDatabaseSchema EOF
            {
             before(grammarAccess.getDatabaseSchemaRule()); 
            pushFollow(FOLLOW_1);
            ruleDatabaseSchema();

            state._fsp--;

             after(grammarAccess.getDatabaseSchemaRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDatabaseSchema"


    // $ANTLR start "ruleDatabaseSchema"
    // InternalDBSchemaGen.g:62:1: ruleDatabaseSchema : ( ( rule__DatabaseSchema__Group__0 ) ) ;
    public final void ruleDatabaseSchema() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:66:2: ( ( ( rule__DatabaseSchema__Group__0 ) ) )
            // InternalDBSchemaGen.g:67:2: ( ( rule__DatabaseSchema__Group__0 ) )
            {
            // InternalDBSchemaGen.g:67:2: ( ( rule__DatabaseSchema__Group__0 ) )
            // InternalDBSchemaGen.g:68:3: ( rule__DatabaseSchema__Group__0 )
            {
             before(grammarAccess.getDatabaseSchemaAccess().getGroup()); 
            // InternalDBSchemaGen.g:69:3: ( rule__DatabaseSchema__Group__0 )
            // InternalDBSchemaGen.g:69:4: rule__DatabaseSchema__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseSchemaAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDatabaseSchema"


    // $ANTLR start "entryRuleDatabaseConfig"
    // InternalDBSchemaGen.g:78:1: entryRuleDatabaseConfig : ruleDatabaseConfig EOF ;
    public final void entryRuleDatabaseConfig() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:79:1: ( ruleDatabaseConfig EOF )
            // InternalDBSchemaGen.g:80:1: ruleDatabaseConfig EOF
            {
             before(grammarAccess.getDatabaseConfigRule()); 
            pushFollow(FOLLOW_1);
            ruleDatabaseConfig();

            state._fsp--;

             after(grammarAccess.getDatabaseConfigRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDatabaseConfig"


    // $ANTLR start "ruleDatabaseConfig"
    // InternalDBSchemaGen.g:87:1: ruleDatabaseConfig : ( ( rule__DatabaseConfig__Group__0 ) ) ;
    public final void ruleDatabaseConfig() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:91:2: ( ( ( rule__DatabaseConfig__Group__0 ) ) )
            // InternalDBSchemaGen.g:92:2: ( ( rule__DatabaseConfig__Group__0 ) )
            {
            // InternalDBSchemaGen.g:92:2: ( ( rule__DatabaseConfig__Group__0 ) )
            // InternalDBSchemaGen.g:93:3: ( rule__DatabaseConfig__Group__0 )
            {
             before(grammarAccess.getDatabaseConfigAccess().getGroup()); 
            // InternalDBSchemaGen.g:94:3: ( rule__DatabaseConfig__Group__0 )
            // InternalDBSchemaGen.g:94:4: rule__DatabaseConfig__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseConfigAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDatabaseConfig"


    // $ANTLR start "entryRuleDatabaseInfo"
    // InternalDBSchemaGen.g:103:1: entryRuleDatabaseInfo : ruleDatabaseInfo EOF ;
    public final void entryRuleDatabaseInfo() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:104:1: ( ruleDatabaseInfo EOF )
            // InternalDBSchemaGen.g:105:1: ruleDatabaseInfo EOF
            {
             before(grammarAccess.getDatabaseInfoRule()); 
            pushFollow(FOLLOW_1);
            ruleDatabaseInfo();

            state._fsp--;

             after(grammarAccess.getDatabaseInfoRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDatabaseInfo"


    // $ANTLR start "ruleDatabaseInfo"
    // InternalDBSchemaGen.g:112:1: ruleDatabaseInfo : ( ( rule__DatabaseInfo__Group__0 ) ) ;
    public final void ruleDatabaseInfo() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:116:2: ( ( ( rule__DatabaseInfo__Group__0 ) ) )
            // InternalDBSchemaGen.g:117:2: ( ( rule__DatabaseInfo__Group__0 ) )
            {
            // InternalDBSchemaGen.g:117:2: ( ( rule__DatabaseInfo__Group__0 ) )
            // InternalDBSchemaGen.g:118:3: ( rule__DatabaseInfo__Group__0 )
            {
             before(grammarAccess.getDatabaseInfoAccess().getGroup()); 
            // InternalDBSchemaGen.g:119:3: ( rule__DatabaseInfo__Group__0 )
            // InternalDBSchemaGen.g:119:4: rule__DatabaseInfo__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseInfoAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDatabaseInfo"


    // $ANTLR start "entryRuleSchemaElement"
    // InternalDBSchemaGen.g:128:1: entryRuleSchemaElement : ruleSchemaElement EOF ;
    public final void entryRuleSchemaElement() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:129:1: ( ruleSchemaElement EOF )
            // InternalDBSchemaGen.g:130:1: ruleSchemaElement EOF
            {
             before(grammarAccess.getSchemaElementRule()); 
            pushFollow(FOLLOW_1);
            ruleSchemaElement();

            state._fsp--;

             after(grammarAccess.getSchemaElementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSchemaElement"


    // $ANTLR start "ruleSchemaElement"
    // InternalDBSchemaGen.g:137:1: ruleSchemaElement : ( ( rule__SchemaElement__Alternatives ) ) ;
    public final void ruleSchemaElement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:141:2: ( ( ( rule__SchemaElement__Alternatives ) ) )
            // InternalDBSchemaGen.g:142:2: ( ( rule__SchemaElement__Alternatives ) )
            {
            // InternalDBSchemaGen.g:142:2: ( ( rule__SchemaElement__Alternatives ) )
            // InternalDBSchemaGen.g:143:3: ( rule__SchemaElement__Alternatives )
            {
             before(grammarAccess.getSchemaElementAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:144:3: ( rule__SchemaElement__Alternatives )
            // InternalDBSchemaGen.g:144:4: rule__SchemaElement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__SchemaElement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getSchemaElementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSchemaElement"


    // $ANTLR start "entryRuleTable"
    // InternalDBSchemaGen.g:153:1: entryRuleTable : ruleTable EOF ;
    public final void entryRuleTable() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:154:1: ( ruleTable EOF )
            // InternalDBSchemaGen.g:155:1: ruleTable EOF
            {
             before(grammarAccess.getTableRule()); 
            pushFollow(FOLLOW_1);
            ruleTable();

            state._fsp--;

             after(grammarAccess.getTableRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTable"


    // $ANTLR start "ruleTable"
    // InternalDBSchemaGen.g:162:1: ruleTable : ( ( rule__Table__Group__0 ) ) ;
    public final void ruleTable() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:166:2: ( ( ( rule__Table__Group__0 ) ) )
            // InternalDBSchemaGen.g:167:2: ( ( rule__Table__Group__0 ) )
            {
            // InternalDBSchemaGen.g:167:2: ( ( rule__Table__Group__0 ) )
            // InternalDBSchemaGen.g:168:3: ( rule__Table__Group__0 )
            {
             before(grammarAccess.getTableAccess().getGroup()); 
            // InternalDBSchemaGen.g:169:3: ( rule__Table__Group__0 )
            // InternalDBSchemaGen.g:169:4: rule__Table__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Table__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTableAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTable"


    // $ANTLR start "entryRuleAuditFeature"
    // InternalDBSchemaGen.g:178:1: entryRuleAuditFeature : ruleAuditFeature EOF ;
    public final void entryRuleAuditFeature() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:179:1: ( ruleAuditFeature EOF )
            // InternalDBSchemaGen.g:180:1: ruleAuditFeature EOF
            {
             before(grammarAccess.getAuditFeatureRule()); 
            pushFollow(FOLLOW_1);
            ruleAuditFeature();

            state._fsp--;

             after(grammarAccess.getAuditFeatureRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAuditFeature"


    // $ANTLR start "ruleAuditFeature"
    // InternalDBSchemaGen.g:187:1: ruleAuditFeature : ( ( rule__AuditFeature__Group__0 ) ) ;
    public final void ruleAuditFeature() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:191:2: ( ( ( rule__AuditFeature__Group__0 ) ) )
            // InternalDBSchemaGen.g:192:2: ( ( rule__AuditFeature__Group__0 ) )
            {
            // InternalDBSchemaGen.g:192:2: ( ( rule__AuditFeature__Group__0 ) )
            // InternalDBSchemaGen.g:193:3: ( rule__AuditFeature__Group__0 )
            {
             before(grammarAccess.getAuditFeatureAccess().getGroup()); 
            // InternalDBSchemaGen.g:194:3: ( rule__AuditFeature__Group__0 )
            // InternalDBSchemaGen.g:194:4: rule__AuditFeature__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAuditFeatureAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAuditFeature"


    // $ANTLR start "entryRuleColumn"
    // InternalDBSchemaGen.g:203:1: entryRuleColumn : ruleColumn EOF ;
    public final void entryRuleColumn() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:204:1: ( ruleColumn EOF )
            // InternalDBSchemaGen.g:205:1: ruleColumn EOF
            {
             before(grammarAccess.getColumnRule()); 
            pushFollow(FOLLOW_1);
            ruleColumn();

            state._fsp--;

             after(grammarAccess.getColumnRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleColumn"


    // $ANTLR start "ruleColumn"
    // InternalDBSchemaGen.g:212:1: ruleColumn : ( ( rule__Column__Group__0 ) ) ;
    public final void ruleColumn() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:216:2: ( ( ( rule__Column__Group__0 ) ) )
            // InternalDBSchemaGen.g:217:2: ( ( rule__Column__Group__0 ) )
            {
            // InternalDBSchemaGen.g:217:2: ( ( rule__Column__Group__0 ) )
            // InternalDBSchemaGen.g:218:3: ( rule__Column__Group__0 )
            {
             before(grammarAccess.getColumnAccess().getGroup()); 
            // InternalDBSchemaGen.g:219:3: ( rule__Column__Group__0 )
            // InternalDBSchemaGen.g:219:4: rule__Column__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Column__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getColumnAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleColumn"


    // $ANTLR start "entryRuleDataType"
    // InternalDBSchemaGen.g:228:1: entryRuleDataType : ruleDataType EOF ;
    public final void entryRuleDataType() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:229:1: ( ruleDataType EOF )
            // InternalDBSchemaGen.g:230:1: ruleDataType EOF
            {
             before(grammarAccess.getDataTypeRule()); 
            pushFollow(FOLLOW_1);
            ruleDataType();

            state._fsp--;

             after(grammarAccess.getDataTypeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDataType"


    // $ANTLR start "ruleDataType"
    // InternalDBSchemaGen.g:237:1: ruleDataType : ( ( rule__DataType__Alternatives ) ) ;
    public final void ruleDataType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:241:2: ( ( ( rule__DataType__Alternatives ) ) )
            // InternalDBSchemaGen.g:242:2: ( ( rule__DataType__Alternatives ) )
            {
            // InternalDBSchemaGen.g:242:2: ( ( rule__DataType__Alternatives ) )
            // InternalDBSchemaGen.g:243:3: ( rule__DataType__Alternatives )
            {
             before(grammarAccess.getDataTypeAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:244:3: ( rule__DataType__Alternatives )
            // InternalDBSchemaGen.g:244:4: rule__DataType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__DataType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getDataTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDataType"


    // $ANTLR start "entryRuleSimpleType"
    // InternalDBSchemaGen.g:253:1: entryRuleSimpleType : ruleSimpleType EOF ;
    public final void entryRuleSimpleType() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:254:1: ( ruleSimpleType EOF )
            // InternalDBSchemaGen.g:255:1: ruleSimpleType EOF
            {
             before(grammarAccess.getSimpleTypeRule()); 
            pushFollow(FOLLOW_1);
            ruleSimpleType();

            state._fsp--;

             after(grammarAccess.getSimpleTypeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSimpleType"


    // $ANTLR start "ruleSimpleType"
    // InternalDBSchemaGen.g:262:1: ruleSimpleType : ( ( rule__SimpleType__TypeAssignment ) ) ;
    public final void ruleSimpleType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:266:2: ( ( ( rule__SimpleType__TypeAssignment ) ) )
            // InternalDBSchemaGen.g:267:2: ( ( rule__SimpleType__TypeAssignment ) )
            {
            // InternalDBSchemaGen.g:267:2: ( ( rule__SimpleType__TypeAssignment ) )
            // InternalDBSchemaGen.g:268:3: ( rule__SimpleType__TypeAssignment )
            {
             before(grammarAccess.getSimpleTypeAccess().getTypeAssignment()); 
            // InternalDBSchemaGen.g:269:3: ( rule__SimpleType__TypeAssignment )
            // InternalDBSchemaGen.g:269:4: rule__SimpleType__TypeAssignment
            {
            pushFollow(FOLLOW_2);
            rule__SimpleType__TypeAssignment();

            state._fsp--;


            }

             after(grammarAccess.getSimpleTypeAccess().getTypeAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSimpleType"


    // $ANTLR start "entryRuleSizedType"
    // InternalDBSchemaGen.g:278:1: entryRuleSizedType : ruleSizedType EOF ;
    public final void entryRuleSizedType() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:279:1: ( ruleSizedType EOF )
            // InternalDBSchemaGen.g:280:1: ruleSizedType EOF
            {
             before(grammarAccess.getSizedTypeRule()); 
            pushFollow(FOLLOW_1);
            ruleSizedType();

            state._fsp--;

             after(grammarAccess.getSizedTypeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSizedType"


    // $ANTLR start "ruleSizedType"
    // InternalDBSchemaGen.g:287:1: ruleSizedType : ( ( rule__SizedType__Alternatives ) ) ;
    public final void ruleSizedType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:291:2: ( ( ( rule__SizedType__Alternatives ) ) )
            // InternalDBSchemaGen.g:292:2: ( ( rule__SizedType__Alternatives ) )
            {
            // InternalDBSchemaGen.g:292:2: ( ( rule__SizedType__Alternatives ) )
            // InternalDBSchemaGen.g:293:3: ( rule__SizedType__Alternatives )
            {
             before(grammarAccess.getSizedTypeAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:294:3: ( rule__SizedType__Alternatives )
            // InternalDBSchemaGen.g:294:4: rule__SizedType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getSizedTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSizedType"


    // $ANTLR start "entryRuleTableConstraint"
    // InternalDBSchemaGen.g:303:1: entryRuleTableConstraint : ruleTableConstraint EOF ;
    public final void entryRuleTableConstraint() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:304:1: ( ruleTableConstraint EOF )
            // InternalDBSchemaGen.g:305:1: ruleTableConstraint EOF
            {
             before(grammarAccess.getTableConstraintRule()); 
            pushFollow(FOLLOW_1);
            ruleTableConstraint();

            state._fsp--;

             after(grammarAccess.getTableConstraintRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTableConstraint"


    // $ANTLR start "ruleTableConstraint"
    // InternalDBSchemaGen.g:312:1: ruleTableConstraint : ( ( rule__TableConstraint__Alternatives ) ) ;
    public final void ruleTableConstraint() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:316:2: ( ( ( rule__TableConstraint__Alternatives ) ) )
            // InternalDBSchemaGen.g:317:2: ( ( rule__TableConstraint__Alternatives ) )
            {
            // InternalDBSchemaGen.g:317:2: ( ( rule__TableConstraint__Alternatives ) )
            // InternalDBSchemaGen.g:318:3: ( rule__TableConstraint__Alternatives )
            {
             before(grammarAccess.getTableConstraintAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:319:3: ( rule__TableConstraint__Alternatives )
            // InternalDBSchemaGen.g:319:4: rule__TableConstraint__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TableConstraint__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTableConstraintAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTableConstraint"


    // $ANTLR start "entryRulePrimaryKey"
    // InternalDBSchemaGen.g:328:1: entryRulePrimaryKey : rulePrimaryKey EOF ;
    public final void entryRulePrimaryKey() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:329:1: ( rulePrimaryKey EOF )
            // InternalDBSchemaGen.g:330:1: rulePrimaryKey EOF
            {
             before(grammarAccess.getPrimaryKeyRule()); 
            pushFollow(FOLLOW_1);
            rulePrimaryKey();

            state._fsp--;

             after(grammarAccess.getPrimaryKeyRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRulePrimaryKey"


    // $ANTLR start "rulePrimaryKey"
    // InternalDBSchemaGen.g:337:1: rulePrimaryKey : ( ( rule__PrimaryKey__Group__0 ) ) ;
    public final void rulePrimaryKey() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:341:2: ( ( ( rule__PrimaryKey__Group__0 ) ) )
            // InternalDBSchemaGen.g:342:2: ( ( rule__PrimaryKey__Group__0 ) )
            {
            // InternalDBSchemaGen.g:342:2: ( ( rule__PrimaryKey__Group__0 ) )
            // InternalDBSchemaGen.g:343:3: ( rule__PrimaryKey__Group__0 )
            {
             before(grammarAccess.getPrimaryKeyAccess().getGroup()); 
            // InternalDBSchemaGen.g:344:3: ( rule__PrimaryKey__Group__0 )
            // InternalDBSchemaGen.g:344:4: rule__PrimaryKey__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__PrimaryKey__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getPrimaryKeyAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePrimaryKey"


    // $ANTLR start "entryRuleForeignKey"
    // InternalDBSchemaGen.g:353:1: entryRuleForeignKey : ruleForeignKey EOF ;
    public final void entryRuleForeignKey() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:354:1: ( ruleForeignKey EOF )
            // InternalDBSchemaGen.g:355:1: ruleForeignKey EOF
            {
             before(grammarAccess.getForeignKeyRule()); 
            pushFollow(FOLLOW_1);
            ruleForeignKey();

            state._fsp--;

             after(grammarAccess.getForeignKeyRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleForeignKey"


    // $ANTLR start "ruleForeignKey"
    // InternalDBSchemaGen.g:362:1: ruleForeignKey : ( ( rule__ForeignKey__Group__0 ) ) ;
    public final void ruleForeignKey() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:366:2: ( ( ( rule__ForeignKey__Group__0 ) ) )
            // InternalDBSchemaGen.g:367:2: ( ( rule__ForeignKey__Group__0 ) )
            {
            // InternalDBSchemaGen.g:367:2: ( ( rule__ForeignKey__Group__0 ) )
            // InternalDBSchemaGen.g:368:3: ( rule__ForeignKey__Group__0 )
            {
             before(grammarAccess.getForeignKeyAccess().getGroup()); 
            // InternalDBSchemaGen.g:369:3: ( rule__ForeignKey__Group__0 )
            // InternalDBSchemaGen.g:369:4: rule__ForeignKey__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getForeignKeyAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleForeignKey"


    // $ANTLR start "entryRuleUniqueConstraint"
    // InternalDBSchemaGen.g:378:1: entryRuleUniqueConstraint : ruleUniqueConstraint EOF ;
    public final void entryRuleUniqueConstraint() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:379:1: ( ruleUniqueConstraint EOF )
            // InternalDBSchemaGen.g:380:1: ruleUniqueConstraint EOF
            {
             before(grammarAccess.getUniqueConstraintRule()); 
            pushFollow(FOLLOW_1);
            ruleUniqueConstraint();

            state._fsp--;

             after(grammarAccess.getUniqueConstraintRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleUniqueConstraint"


    // $ANTLR start "ruleUniqueConstraint"
    // InternalDBSchemaGen.g:387:1: ruleUniqueConstraint : ( ( rule__UniqueConstraint__Group__0 ) ) ;
    public final void ruleUniqueConstraint() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:391:2: ( ( ( rule__UniqueConstraint__Group__0 ) ) )
            // InternalDBSchemaGen.g:392:2: ( ( rule__UniqueConstraint__Group__0 ) )
            {
            // InternalDBSchemaGen.g:392:2: ( ( rule__UniqueConstraint__Group__0 ) )
            // InternalDBSchemaGen.g:393:3: ( rule__UniqueConstraint__Group__0 )
            {
             before(grammarAccess.getUniqueConstraintAccess().getGroup()); 
            // InternalDBSchemaGen.g:394:3: ( rule__UniqueConstraint__Group__0 )
            // InternalDBSchemaGen.g:394:4: rule__UniqueConstraint__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__UniqueConstraint__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getUniqueConstraintAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleUniqueConstraint"


    // $ANTLR start "entryRuleColumnConstraint"
    // InternalDBSchemaGen.g:403:1: entryRuleColumnConstraint : ruleColumnConstraint EOF ;
    public final void entryRuleColumnConstraint() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:404:1: ( ruleColumnConstraint EOF )
            // InternalDBSchemaGen.g:405:1: ruleColumnConstraint EOF
            {
             before(grammarAccess.getColumnConstraintRule()); 
            pushFollow(FOLLOW_1);
            ruleColumnConstraint();

            state._fsp--;

             after(grammarAccess.getColumnConstraintRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleColumnConstraint"


    // $ANTLR start "ruleColumnConstraint"
    // InternalDBSchemaGen.g:412:1: ruleColumnConstraint : ( ( rule__ColumnConstraint__Alternatives ) ) ;
    public final void ruleColumnConstraint() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:416:2: ( ( ( rule__ColumnConstraint__Alternatives ) ) )
            // InternalDBSchemaGen.g:417:2: ( ( rule__ColumnConstraint__Alternatives ) )
            {
            // InternalDBSchemaGen.g:417:2: ( ( rule__ColumnConstraint__Alternatives ) )
            // InternalDBSchemaGen.g:418:3: ( rule__ColumnConstraint__Alternatives )
            {
             before(grammarAccess.getColumnConstraintAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:419:3: ( rule__ColumnConstraint__Alternatives )
            // InternalDBSchemaGen.g:419:4: rule__ColumnConstraint__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ColumnConstraint__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getColumnConstraintAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleColumnConstraint"


    // $ANTLR start "entryRuleView"
    // InternalDBSchemaGen.g:428:1: entryRuleView : ruleView EOF ;
    public final void entryRuleView() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:429:1: ( ruleView EOF )
            // InternalDBSchemaGen.g:430:1: ruleView EOF
            {
             before(grammarAccess.getViewRule()); 
            pushFollow(FOLLOW_1);
            ruleView();

            state._fsp--;

             after(grammarAccess.getViewRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleView"


    // $ANTLR start "ruleView"
    // InternalDBSchemaGen.g:437:1: ruleView : ( ( rule__View__Group__0 ) ) ;
    public final void ruleView() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:441:2: ( ( ( rule__View__Group__0 ) ) )
            // InternalDBSchemaGen.g:442:2: ( ( rule__View__Group__0 ) )
            {
            // InternalDBSchemaGen.g:442:2: ( ( rule__View__Group__0 ) )
            // InternalDBSchemaGen.g:443:3: ( rule__View__Group__0 )
            {
             before(grammarAccess.getViewAccess().getGroup()); 
            // InternalDBSchemaGen.g:444:3: ( rule__View__Group__0 )
            // InternalDBSchemaGen.g:444:4: rule__View__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__View__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getViewAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleView"


    // $ANTLR start "entryRuleSequence"
    // InternalDBSchemaGen.g:453:1: entryRuleSequence : ruleSequence EOF ;
    public final void entryRuleSequence() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:454:1: ( ruleSequence EOF )
            // InternalDBSchemaGen.g:455:1: ruleSequence EOF
            {
             before(grammarAccess.getSequenceRule()); 
            pushFollow(FOLLOW_1);
            ruleSequence();

            state._fsp--;

             after(grammarAccess.getSequenceRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSequence"


    // $ANTLR start "ruleSequence"
    // InternalDBSchemaGen.g:462:1: ruleSequence : ( ( rule__Sequence__Group__0 ) ) ;
    public final void ruleSequence() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:466:2: ( ( ( rule__Sequence__Group__0 ) ) )
            // InternalDBSchemaGen.g:467:2: ( ( rule__Sequence__Group__0 ) )
            {
            // InternalDBSchemaGen.g:467:2: ( ( rule__Sequence__Group__0 ) )
            // InternalDBSchemaGen.g:468:3: ( rule__Sequence__Group__0 )
            {
             before(grammarAccess.getSequenceAccess().getGroup()); 
            // InternalDBSchemaGen.g:469:3: ( rule__Sequence__Group__0 )
            // InternalDBSchemaGen.g:469:4: rule__Sequence__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSequence"


    // $ANTLR start "entryRuleIndex"
    // InternalDBSchemaGen.g:478:1: entryRuleIndex : ruleIndex EOF ;
    public final void entryRuleIndex() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:479:1: ( ruleIndex EOF )
            // InternalDBSchemaGen.g:480:1: ruleIndex EOF
            {
             before(grammarAccess.getIndexRule()); 
            pushFollow(FOLLOW_1);
            ruleIndex();

            state._fsp--;

             after(grammarAccess.getIndexRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleIndex"


    // $ANTLR start "ruleIndex"
    // InternalDBSchemaGen.g:487:1: ruleIndex : ( ( rule__Index__Group__0 ) ) ;
    public final void ruleIndex() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:491:2: ( ( ( rule__Index__Group__0 ) ) )
            // InternalDBSchemaGen.g:492:2: ( ( rule__Index__Group__0 ) )
            {
            // InternalDBSchemaGen.g:492:2: ( ( rule__Index__Group__0 ) )
            // InternalDBSchemaGen.g:493:3: ( rule__Index__Group__0 )
            {
             before(grammarAccess.getIndexAccess().getGroup()); 
            // InternalDBSchemaGen.g:494:3: ( rule__Index__Group__0 )
            // InternalDBSchemaGen.g:494:4: rule__Index__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Index__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getIndexAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleIndex"


    // $ANTLR start "entryRuleTrigger"
    // InternalDBSchemaGen.g:503:1: entryRuleTrigger : ruleTrigger EOF ;
    public final void entryRuleTrigger() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:504:1: ( ruleTrigger EOF )
            // InternalDBSchemaGen.g:505:1: ruleTrigger EOF
            {
             before(grammarAccess.getTriggerRule()); 
            pushFollow(FOLLOW_1);
            ruleTrigger();

            state._fsp--;

             after(grammarAccess.getTriggerRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTrigger"


    // $ANTLR start "ruleTrigger"
    // InternalDBSchemaGen.g:512:1: ruleTrigger : ( ( rule__Trigger__Group__0 ) ) ;
    public final void ruleTrigger() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:516:2: ( ( ( rule__Trigger__Group__0 ) ) )
            // InternalDBSchemaGen.g:517:2: ( ( rule__Trigger__Group__0 ) )
            {
            // InternalDBSchemaGen.g:517:2: ( ( rule__Trigger__Group__0 ) )
            // InternalDBSchemaGen.g:518:3: ( rule__Trigger__Group__0 )
            {
             before(grammarAccess.getTriggerAccess().getGroup()); 
            // InternalDBSchemaGen.g:519:3: ( rule__Trigger__Group__0 )
            // InternalDBSchemaGen.g:519:4: rule__Trigger__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTrigger"


    // $ANTLR start "entryRuleStoredProcedure"
    // InternalDBSchemaGen.g:528:1: entryRuleStoredProcedure : ruleStoredProcedure EOF ;
    public final void entryRuleStoredProcedure() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:529:1: ( ruleStoredProcedure EOF )
            // InternalDBSchemaGen.g:530:1: ruleStoredProcedure EOF
            {
             before(grammarAccess.getStoredProcedureRule()); 
            pushFollow(FOLLOW_1);
            ruleStoredProcedure();

            state._fsp--;

             after(grammarAccess.getStoredProcedureRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleStoredProcedure"


    // $ANTLR start "ruleStoredProcedure"
    // InternalDBSchemaGen.g:537:1: ruleStoredProcedure : ( ( rule__StoredProcedure__Group__0 ) ) ;
    public final void ruleStoredProcedure() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:541:2: ( ( ( rule__StoredProcedure__Group__0 ) ) )
            // InternalDBSchemaGen.g:542:2: ( ( rule__StoredProcedure__Group__0 ) )
            {
            // InternalDBSchemaGen.g:542:2: ( ( rule__StoredProcedure__Group__0 ) )
            // InternalDBSchemaGen.g:543:3: ( rule__StoredProcedure__Group__0 )
            {
             before(grammarAccess.getStoredProcedureAccess().getGroup()); 
            // InternalDBSchemaGen.g:544:3: ( rule__StoredProcedure__Group__0 )
            // InternalDBSchemaGen.g:544:4: rule__StoredProcedure__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleStoredProcedure"


    // $ANTLR start "entryRuleProcedureParameter"
    // InternalDBSchemaGen.g:553:1: entryRuleProcedureParameter : ruleProcedureParameter EOF ;
    public final void entryRuleProcedureParameter() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:554:1: ( ruleProcedureParameter EOF )
            // InternalDBSchemaGen.g:555:1: ruleProcedureParameter EOF
            {
             before(grammarAccess.getProcedureParameterRule()); 
            pushFollow(FOLLOW_1);
            ruleProcedureParameter();

            state._fsp--;

             after(grammarAccess.getProcedureParameterRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleProcedureParameter"


    // $ANTLR start "ruleProcedureParameter"
    // InternalDBSchemaGen.g:562:1: ruleProcedureParameter : ( ( rule__ProcedureParameter__Group__0 ) ) ;
    public final void ruleProcedureParameter() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:566:2: ( ( ( rule__ProcedureParameter__Group__0 ) ) )
            // InternalDBSchemaGen.g:567:2: ( ( rule__ProcedureParameter__Group__0 ) )
            {
            // InternalDBSchemaGen.g:567:2: ( ( rule__ProcedureParameter__Group__0 ) )
            // InternalDBSchemaGen.g:568:3: ( rule__ProcedureParameter__Group__0 )
            {
             before(grammarAccess.getProcedureParameterAccess().getGroup()); 
            // InternalDBSchemaGen.g:569:3: ( rule__ProcedureParameter__Group__0 )
            // InternalDBSchemaGen.g:569:4: rule__ProcedureParameter__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ProcedureParameter__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getProcedureParameterAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleProcedureParameter"


    // $ANTLR start "entryRuleAlterCommand"
    // InternalDBSchemaGen.g:578:1: entryRuleAlterCommand : ruleAlterCommand EOF ;
    public final void entryRuleAlterCommand() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:579:1: ( ruleAlterCommand EOF )
            // InternalDBSchemaGen.g:580:1: ruleAlterCommand EOF
            {
             before(grammarAccess.getAlterCommandRule()); 
            pushFollow(FOLLOW_1);
            ruleAlterCommand();

            state._fsp--;

             after(grammarAccess.getAlterCommandRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAlterCommand"


    // $ANTLR start "ruleAlterCommand"
    // InternalDBSchemaGen.g:587:1: ruleAlterCommand : ( ruleTableAlter ) ;
    public final void ruleAlterCommand() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:591:2: ( ( ruleTableAlter ) )
            // InternalDBSchemaGen.g:592:2: ( ruleTableAlter )
            {
            // InternalDBSchemaGen.g:592:2: ( ruleTableAlter )
            // InternalDBSchemaGen.g:593:3: ruleTableAlter
            {
             before(grammarAccess.getAlterCommandAccess().getTableAlterParserRuleCall()); 
            pushFollow(FOLLOW_2);
            ruleTableAlter();

            state._fsp--;

             after(grammarAccess.getAlterCommandAccess().getTableAlterParserRuleCall()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAlterCommand"


    // $ANTLR start "entryRuleTableAlter"
    // InternalDBSchemaGen.g:603:1: entryRuleTableAlter : ruleTableAlter EOF ;
    public final void entryRuleTableAlter() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:604:1: ( ruleTableAlter EOF )
            // InternalDBSchemaGen.g:605:1: ruleTableAlter EOF
            {
             before(grammarAccess.getTableAlterRule()); 
            pushFollow(FOLLOW_1);
            ruleTableAlter();

            state._fsp--;

             after(grammarAccess.getTableAlterRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTableAlter"


    // $ANTLR start "ruleTableAlter"
    // InternalDBSchemaGen.g:612:1: ruleTableAlter : ( ( rule__TableAlter__Group__0 ) ) ;
    public final void ruleTableAlter() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:616:2: ( ( ( rule__TableAlter__Group__0 ) ) )
            // InternalDBSchemaGen.g:617:2: ( ( rule__TableAlter__Group__0 ) )
            {
            // InternalDBSchemaGen.g:617:2: ( ( rule__TableAlter__Group__0 ) )
            // InternalDBSchemaGen.g:618:3: ( rule__TableAlter__Group__0 )
            {
             before(grammarAccess.getTableAlterAccess().getGroup()); 
            // InternalDBSchemaGen.g:619:3: ( rule__TableAlter__Group__0 )
            // InternalDBSchemaGen.g:619:4: rule__TableAlter__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTableAlterAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTableAlter"


    // $ANTLR start "entryRuleTableModification"
    // InternalDBSchemaGen.g:628:1: entryRuleTableModification : ruleTableModification EOF ;
    public final void entryRuleTableModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:629:1: ( ruleTableModification EOF )
            // InternalDBSchemaGen.g:630:1: ruleTableModification EOF
            {
             before(grammarAccess.getTableModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleTableModification();

            state._fsp--;

             after(grammarAccess.getTableModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTableModification"


    // $ANTLR start "ruleTableModification"
    // InternalDBSchemaGen.g:637:1: ruleTableModification : ( ( rule__TableModification__Alternatives ) ) ;
    public final void ruleTableModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:641:2: ( ( ( rule__TableModification__Alternatives ) ) )
            // InternalDBSchemaGen.g:642:2: ( ( rule__TableModification__Alternatives ) )
            {
            // InternalDBSchemaGen.g:642:2: ( ( rule__TableModification__Alternatives ) )
            // InternalDBSchemaGen.g:643:3: ( rule__TableModification__Alternatives )
            {
             before(grammarAccess.getTableModificationAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:644:3: ( rule__TableModification__Alternatives )
            // InternalDBSchemaGen.g:644:4: rule__TableModification__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TableModification__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTableModificationAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTableModification"


    // $ANTLR start "entryRuleAddColumnModification"
    // InternalDBSchemaGen.g:653:1: entryRuleAddColumnModification : ruleAddColumnModification EOF ;
    public final void entryRuleAddColumnModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:654:1: ( ruleAddColumnModification EOF )
            // InternalDBSchemaGen.g:655:1: ruleAddColumnModification EOF
            {
             before(grammarAccess.getAddColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleAddColumnModification();

            state._fsp--;

             after(grammarAccess.getAddColumnModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAddColumnModification"


    // $ANTLR start "ruleAddColumnModification"
    // InternalDBSchemaGen.g:662:1: ruleAddColumnModification : ( ( rule__AddColumnModification__Group__0 ) ) ;
    public final void ruleAddColumnModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:666:2: ( ( ( rule__AddColumnModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:667:2: ( ( rule__AddColumnModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:667:2: ( ( rule__AddColumnModification__Group__0 ) )
            // InternalDBSchemaGen.g:668:3: ( rule__AddColumnModification__Group__0 )
            {
             before(grammarAccess.getAddColumnModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:669:3: ( rule__AddColumnModification__Group__0 )
            // InternalDBSchemaGen.g:669:4: rule__AddColumnModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__AddColumnModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAddColumnModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAddColumnModification"


    // $ANTLR start "entryRuleDropColumnModification"
    // InternalDBSchemaGen.g:678:1: entryRuleDropColumnModification : ruleDropColumnModification EOF ;
    public final void entryRuleDropColumnModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:679:1: ( ruleDropColumnModification EOF )
            // InternalDBSchemaGen.g:680:1: ruleDropColumnModification EOF
            {
             before(grammarAccess.getDropColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleDropColumnModification();

            state._fsp--;

             after(grammarAccess.getDropColumnModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDropColumnModification"


    // $ANTLR start "ruleDropColumnModification"
    // InternalDBSchemaGen.g:687:1: ruleDropColumnModification : ( ( rule__DropColumnModification__Group__0 ) ) ;
    public final void ruleDropColumnModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:691:2: ( ( ( rule__DropColumnModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:692:2: ( ( rule__DropColumnModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:692:2: ( ( rule__DropColumnModification__Group__0 ) )
            // InternalDBSchemaGen.g:693:3: ( rule__DropColumnModification__Group__0 )
            {
             before(grammarAccess.getDropColumnModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:694:3: ( rule__DropColumnModification__Group__0 )
            // InternalDBSchemaGen.g:694:4: rule__DropColumnModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DropColumnModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDropColumnModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDropColumnModification"


    // $ANTLR start "entryRuleModifyColumnModification"
    // InternalDBSchemaGen.g:703:1: entryRuleModifyColumnModification : ruleModifyColumnModification EOF ;
    public final void entryRuleModifyColumnModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:704:1: ( ruleModifyColumnModification EOF )
            // InternalDBSchemaGen.g:705:1: ruleModifyColumnModification EOF
            {
             before(grammarAccess.getModifyColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleModifyColumnModification();

            state._fsp--;

             after(grammarAccess.getModifyColumnModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleModifyColumnModification"


    // $ANTLR start "ruleModifyColumnModification"
    // InternalDBSchemaGen.g:712:1: ruleModifyColumnModification : ( ( rule__ModifyColumnModification__Group__0 ) ) ;
    public final void ruleModifyColumnModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:716:2: ( ( ( rule__ModifyColumnModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:717:2: ( ( rule__ModifyColumnModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:717:2: ( ( rule__ModifyColumnModification__Group__0 ) )
            // InternalDBSchemaGen.g:718:3: ( rule__ModifyColumnModification__Group__0 )
            {
             before(grammarAccess.getModifyColumnModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:719:3: ( rule__ModifyColumnModification__Group__0 )
            // InternalDBSchemaGen.g:719:4: rule__ModifyColumnModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ModifyColumnModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getModifyColumnModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleModifyColumnModification"


    // $ANTLR start "entryRuleRenameColumnModification"
    // InternalDBSchemaGen.g:728:1: entryRuleRenameColumnModification : ruleRenameColumnModification EOF ;
    public final void entryRuleRenameColumnModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:729:1: ( ruleRenameColumnModification EOF )
            // InternalDBSchemaGen.g:730:1: ruleRenameColumnModification EOF
            {
             before(grammarAccess.getRenameColumnModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleRenameColumnModification();

            state._fsp--;

             after(grammarAccess.getRenameColumnModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRenameColumnModification"


    // $ANTLR start "ruleRenameColumnModification"
    // InternalDBSchemaGen.g:737:1: ruleRenameColumnModification : ( ( rule__RenameColumnModification__Group__0 ) ) ;
    public final void ruleRenameColumnModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:741:2: ( ( ( rule__RenameColumnModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:742:2: ( ( rule__RenameColumnModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:742:2: ( ( rule__RenameColumnModification__Group__0 ) )
            // InternalDBSchemaGen.g:743:3: ( rule__RenameColumnModification__Group__0 )
            {
             before(grammarAccess.getRenameColumnModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:744:3: ( rule__RenameColumnModification__Group__0 )
            // InternalDBSchemaGen.g:744:4: rule__RenameColumnModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRenameColumnModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRenameColumnModification"


    // $ANTLR start "entryRuleAddConstraintModification"
    // InternalDBSchemaGen.g:753:1: entryRuleAddConstraintModification : ruleAddConstraintModification EOF ;
    public final void entryRuleAddConstraintModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:754:1: ( ruleAddConstraintModification EOF )
            // InternalDBSchemaGen.g:755:1: ruleAddConstraintModification EOF
            {
             before(grammarAccess.getAddConstraintModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleAddConstraintModification();

            state._fsp--;

             after(grammarAccess.getAddConstraintModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAddConstraintModification"


    // $ANTLR start "ruleAddConstraintModification"
    // InternalDBSchemaGen.g:762:1: ruleAddConstraintModification : ( ( rule__AddConstraintModification__Group__0 ) ) ;
    public final void ruleAddConstraintModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:766:2: ( ( ( rule__AddConstraintModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:767:2: ( ( rule__AddConstraintModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:767:2: ( ( rule__AddConstraintModification__Group__0 ) )
            // InternalDBSchemaGen.g:768:3: ( rule__AddConstraintModification__Group__0 )
            {
             before(grammarAccess.getAddConstraintModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:769:3: ( rule__AddConstraintModification__Group__0 )
            // InternalDBSchemaGen.g:769:4: rule__AddConstraintModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__AddConstraintModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAddConstraintModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAddConstraintModification"


    // $ANTLR start "entryRuleDropConstraintModification"
    // InternalDBSchemaGen.g:778:1: entryRuleDropConstraintModification : ruleDropConstraintModification EOF ;
    public final void entryRuleDropConstraintModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:779:1: ( ruleDropConstraintModification EOF )
            // InternalDBSchemaGen.g:780:1: ruleDropConstraintModification EOF
            {
             before(grammarAccess.getDropConstraintModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleDropConstraintModification();

            state._fsp--;

             after(grammarAccess.getDropConstraintModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDropConstraintModification"


    // $ANTLR start "ruleDropConstraintModification"
    // InternalDBSchemaGen.g:787:1: ruleDropConstraintModification : ( ( rule__DropConstraintModification__Group__0 ) ) ;
    public final void ruleDropConstraintModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:791:2: ( ( ( rule__DropConstraintModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:792:2: ( ( rule__DropConstraintModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:792:2: ( ( rule__DropConstraintModification__Group__0 ) )
            // InternalDBSchemaGen.g:793:3: ( rule__DropConstraintModification__Group__0 )
            {
             before(grammarAccess.getDropConstraintModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:794:3: ( rule__DropConstraintModification__Group__0 )
            // InternalDBSchemaGen.g:794:4: rule__DropConstraintModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DropConstraintModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDropConstraintModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDropConstraintModification"


    // $ANTLR start "entryRuleModifyConstraintModification"
    // InternalDBSchemaGen.g:803:1: entryRuleModifyConstraintModification : ruleModifyConstraintModification EOF ;
    public final void entryRuleModifyConstraintModification() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:804:1: ( ruleModifyConstraintModification EOF )
            // InternalDBSchemaGen.g:805:1: ruleModifyConstraintModification EOF
            {
             before(grammarAccess.getModifyConstraintModificationRule()); 
            pushFollow(FOLLOW_1);
            ruleModifyConstraintModification();

            state._fsp--;

             after(grammarAccess.getModifyConstraintModificationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleModifyConstraintModification"


    // $ANTLR start "ruleModifyConstraintModification"
    // InternalDBSchemaGen.g:812:1: ruleModifyConstraintModification : ( ( rule__ModifyConstraintModification__Group__0 ) ) ;
    public final void ruleModifyConstraintModification() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:816:2: ( ( ( rule__ModifyConstraintModification__Group__0 ) ) )
            // InternalDBSchemaGen.g:817:2: ( ( rule__ModifyConstraintModification__Group__0 ) )
            {
            // InternalDBSchemaGen.g:817:2: ( ( rule__ModifyConstraintModification__Group__0 ) )
            // InternalDBSchemaGen.g:818:3: ( rule__ModifyConstraintModification__Group__0 )
            {
             before(grammarAccess.getModifyConstraintModificationAccess().getGroup()); 
            // InternalDBSchemaGen.g:819:3: ( rule__ModifyConstraintModification__Group__0 )
            // InternalDBSchemaGen.g:819:4: rule__ModifyConstraintModification__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ModifyConstraintModification__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getModifyConstraintModificationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleModifyConstraintModification"


    // $ANTLR start "entryRuleConstraintRef"
    // InternalDBSchemaGen.g:828:1: entryRuleConstraintRef : ruleConstraintRef EOF ;
    public final void entryRuleConstraintRef() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:829:1: ( ruleConstraintRef EOF )
            // InternalDBSchemaGen.g:830:1: ruleConstraintRef EOF
            {
             before(grammarAccess.getConstraintRefRule()); 
            pushFollow(FOLLOW_1);
            ruleConstraintRef();

            state._fsp--;

             after(grammarAccess.getConstraintRefRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleConstraintRef"


    // $ANTLR start "ruleConstraintRef"
    // InternalDBSchemaGen.g:837:1: ruleConstraintRef : ( ( rule__ConstraintRef__Alternatives ) ) ;
    public final void ruleConstraintRef() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:841:2: ( ( ( rule__ConstraintRef__Alternatives ) ) )
            // InternalDBSchemaGen.g:842:2: ( ( rule__ConstraintRef__Alternatives ) )
            {
            // InternalDBSchemaGen.g:842:2: ( ( rule__ConstraintRef__Alternatives ) )
            // InternalDBSchemaGen.g:843:3: ( rule__ConstraintRef__Alternatives )
            {
             before(grammarAccess.getConstraintRefAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:844:3: ( rule__ConstraintRef__Alternatives )
            // InternalDBSchemaGen.g:844:4: rule__ConstraintRef__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getConstraintRefAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleConstraintRef"


    // $ANTLR start "entryRuleDropCommand"
    // InternalDBSchemaGen.g:853:1: entryRuleDropCommand : ruleDropCommand EOF ;
    public final void entryRuleDropCommand() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:854:1: ( ruleDropCommand EOF )
            // InternalDBSchemaGen.g:855:1: ruleDropCommand EOF
            {
             before(grammarAccess.getDropCommandRule()); 
            pushFollow(FOLLOW_1);
            ruleDropCommand();

            state._fsp--;

             after(grammarAccess.getDropCommandRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDropCommand"


    // $ANTLR start "ruleDropCommand"
    // InternalDBSchemaGen.g:862:1: ruleDropCommand : ( ruleDropTableCommand ) ;
    public final void ruleDropCommand() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:866:2: ( ( ruleDropTableCommand ) )
            // InternalDBSchemaGen.g:867:2: ( ruleDropTableCommand )
            {
            // InternalDBSchemaGen.g:867:2: ( ruleDropTableCommand )
            // InternalDBSchemaGen.g:868:3: ruleDropTableCommand
            {
             before(grammarAccess.getDropCommandAccess().getDropTableCommandParserRuleCall()); 
            pushFollow(FOLLOW_2);
            ruleDropTableCommand();

            state._fsp--;

             after(grammarAccess.getDropCommandAccess().getDropTableCommandParserRuleCall()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDropCommand"


    // $ANTLR start "entryRuleDropTableCommand"
    // InternalDBSchemaGen.g:878:1: entryRuleDropTableCommand : ruleDropTableCommand EOF ;
    public final void entryRuleDropTableCommand() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:879:1: ( ruleDropTableCommand EOF )
            // InternalDBSchemaGen.g:880:1: ruleDropTableCommand EOF
            {
             before(grammarAccess.getDropTableCommandRule()); 
            pushFollow(FOLLOW_1);
            ruleDropTableCommand();

            state._fsp--;

             after(grammarAccess.getDropTableCommandRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDropTableCommand"


    // $ANTLR start "ruleDropTableCommand"
    // InternalDBSchemaGen.g:887:1: ruleDropTableCommand : ( ( rule__DropTableCommand__Group__0 ) ) ;
    public final void ruleDropTableCommand() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:891:2: ( ( ( rule__DropTableCommand__Group__0 ) ) )
            // InternalDBSchemaGen.g:892:2: ( ( rule__DropTableCommand__Group__0 ) )
            {
            // InternalDBSchemaGen.g:892:2: ( ( rule__DropTableCommand__Group__0 ) )
            // InternalDBSchemaGen.g:893:3: ( rule__DropTableCommand__Group__0 )
            {
             before(grammarAccess.getDropTableCommandAccess().getGroup()); 
            // InternalDBSchemaGen.g:894:3: ( rule__DropTableCommand__Group__0 )
            // InternalDBSchemaGen.g:894:4: rule__DropTableCommand__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DropTableCommand__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDropTableCommandAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDropTableCommand"


    // $ANTLR start "entryRuleSchemaPattern"
    // InternalDBSchemaGen.g:903:1: entryRuleSchemaPattern : ruleSchemaPattern EOF ;
    public final void entryRuleSchemaPattern() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:904:1: ( ruleSchemaPattern EOF )
            // InternalDBSchemaGen.g:905:1: ruleSchemaPattern EOF
            {
             before(grammarAccess.getSchemaPatternRule()); 
            pushFollow(FOLLOW_1);
            ruleSchemaPattern();

            state._fsp--;

             after(grammarAccess.getSchemaPatternRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSchemaPattern"


    // $ANTLR start "ruleSchemaPattern"
    // InternalDBSchemaGen.g:912:1: ruleSchemaPattern : ( ( rule__SchemaPattern__Group__0 ) ) ;
    public final void ruleSchemaPattern() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:916:2: ( ( ( rule__SchemaPattern__Group__0 ) ) )
            // InternalDBSchemaGen.g:917:2: ( ( rule__SchemaPattern__Group__0 ) )
            {
            // InternalDBSchemaGen.g:917:2: ( ( rule__SchemaPattern__Group__0 ) )
            // InternalDBSchemaGen.g:918:3: ( rule__SchemaPattern__Group__0 )
            {
             before(grammarAccess.getSchemaPatternAccess().getGroup()); 
            // InternalDBSchemaGen.g:919:3: ( rule__SchemaPattern__Group__0 )
            // InternalDBSchemaGen.g:919:4: rule__SchemaPattern__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSchemaPatternAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSchemaPattern"


    // $ANTLR start "entryRulePatternOption"
    // InternalDBSchemaGen.g:928:1: entryRulePatternOption : rulePatternOption EOF ;
    public final void entryRulePatternOption() throws RecognitionException {
        try {
            // InternalDBSchemaGen.g:929:1: ( rulePatternOption EOF )
            // InternalDBSchemaGen.g:930:1: rulePatternOption EOF
            {
             before(grammarAccess.getPatternOptionRule()); 
            pushFollow(FOLLOW_1);
            rulePatternOption();

            state._fsp--;

             after(grammarAccess.getPatternOptionRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRulePatternOption"


    // $ANTLR start "rulePatternOption"
    // InternalDBSchemaGen.g:937:1: rulePatternOption : ( ( rule__PatternOption__Group__0 ) ) ;
    public final void rulePatternOption() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:941:2: ( ( ( rule__PatternOption__Group__0 ) ) )
            // InternalDBSchemaGen.g:942:2: ( ( rule__PatternOption__Group__0 ) )
            {
            // InternalDBSchemaGen.g:942:2: ( ( rule__PatternOption__Group__0 ) )
            // InternalDBSchemaGen.g:943:3: ( rule__PatternOption__Group__0 )
            {
             before(grammarAccess.getPatternOptionAccess().getGroup()); 
            // InternalDBSchemaGen.g:944:3: ( rule__PatternOption__Group__0 )
            // InternalDBSchemaGen.g:944:4: rule__PatternOption__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__PatternOption__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getPatternOptionAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePatternOption"


    // $ANTLR start "rulePatternType"
    // InternalDBSchemaGen.g:953:1: rulePatternType : ( ( rule__PatternType__Alternatives ) ) ;
    public final void rulePatternType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:957:1: ( ( ( rule__PatternType__Alternatives ) ) )
            // InternalDBSchemaGen.g:958:2: ( ( rule__PatternType__Alternatives ) )
            {
            // InternalDBSchemaGen.g:958:2: ( ( rule__PatternType__Alternatives ) )
            // InternalDBSchemaGen.g:959:3: ( rule__PatternType__Alternatives )
            {
             before(grammarAccess.getPatternTypeAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:960:3: ( rule__PatternType__Alternatives )
            // InternalDBSchemaGen.g:960:4: rule__PatternType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__PatternType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getPatternTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePatternType"


    // $ANTLR start "ruleDropMode"
    // InternalDBSchemaGen.g:969:1: ruleDropMode : ( ( rule__DropMode__Alternatives ) ) ;
    public final void ruleDropMode() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:973:1: ( ( ( rule__DropMode__Alternatives ) ) )
            // InternalDBSchemaGen.g:974:2: ( ( rule__DropMode__Alternatives ) )
            {
            // InternalDBSchemaGen.g:974:2: ( ( rule__DropMode__Alternatives ) )
            // InternalDBSchemaGen.g:975:3: ( rule__DropMode__Alternatives )
            {
             before(grammarAccess.getDropModeAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:976:3: ( rule__DropMode__Alternatives )
            // InternalDBSchemaGen.g:976:4: rule__DropMode__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__DropMode__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getDropModeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDropMode"


    // $ANTLR start "ruleTriggerEvent"
    // InternalDBSchemaGen.g:985:1: ruleTriggerEvent : ( ( rule__TriggerEvent__Alternatives ) ) ;
    public final void ruleTriggerEvent() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:989:1: ( ( ( rule__TriggerEvent__Alternatives ) ) )
            // InternalDBSchemaGen.g:990:2: ( ( rule__TriggerEvent__Alternatives ) )
            {
            // InternalDBSchemaGen.g:990:2: ( ( rule__TriggerEvent__Alternatives ) )
            // InternalDBSchemaGen.g:991:3: ( rule__TriggerEvent__Alternatives )
            {
             before(grammarAccess.getTriggerEventAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:992:3: ( rule__TriggerEvent__Alternatives )
            // InternalDBSchemaGen.g:992:4: rule__TriggerEvent__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TriggerEvent__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTriggerEventAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTriggerEvent"


    // $ANTLR start "ruleTriggerTiming"
    // InternalDBSchemaGen.g:1001:1: ruleTriggerTiming : ( ( rule__TriggerTiming__Alternatives ) ) ;
    public final void ruleTriggerTiming() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1005:1: ( ( ( rule__TriggerTiming__Alternatives ) ) )
            // InternalDBSchemaGen.g:1006:2: ( ( rule__TriggerTiming__Alternatives ) )
            {
            // InternalDBSchemaGen.g:1006:2: ( ( rule__TriggerTiming__Alternatives ) )
            // InternalDBSchemaGen.g:1007:3: ( rule__TriggerTiming__Alternatives )
            {
             before(grammarAccess.getTriggerTimingAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:1008:3: ( rule__TriggerTiming__Alternatives )
            // InternalDBSchemaGen.g:1008:4: rule__TriggerTiming__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TriggerTiming__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTriggerTimingAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTriggerTiming"


    // $ANTLR start "ruleDatabaseType"
    // InternalDBSchemaGen.g:1017:1: ruleDatabaseType : ( ( rule__DatabaseType__Alternatives ) ) ;
    public final void ruleDatabaseType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1021:1: ( ( ( rule__DatabaseType__Alternatives ) ) )
            // InternalDBSchemaGen.g:1022:2: ( ( rule__DatabaseType__Alternatives ) )
            {
            // InternalDBSchemaGen.g:1022:2: ( ( rule__DatabaseType__Alternatives ) )
            // InternalDBSchemaGen.g:1023:3: ( rule__DatabaseType__Alternatives )
            {
             before(grammarAccess.getDatabaseTypeAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:1024:3: ( rule__DatabaseType__Alternatives )
            // InternalDBSchemaGen.g:1024:4: rule__DatabaseType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDatabaseType"


    // $ANTLR start "ruleReferentialAction"
    // InternalDBSchemaGen.g:1033:1: ruleReferentialAction : ( ( rule__ReferentialAction__Alternatives ) ) ;
    public final void ruleReferentialAction() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1037:1: ( ( ( rule__ReferentialAction__Alternatives ) ) )
            // InternalDBSchemaGen.g:1038:2: ( ( rule__ReferentialAction__Alternatives ) )
            {
            // InternalDBSchemaGen.g:1038:2: ( ( rule__ReferentialAction__Alternatives ) )
            // InternalDBSchemaGen.g:1039:3: ( rule__ReferentialAction__Alternatives )
            {
             before(grammarAccess.getReferentialActionAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:1040:3: ( rule__ReferentialAction__Alternatives )
            // InternalDBSchemaGen.g:1040:4: rule__ReferentialAction__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ReferentialAction__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getReferentialActionAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleReferentialAction"


    // $ANTLR start "ruleIndexType"
    // InternalDBSchemaGen.g:1049:1: ruleIndexType : ( ( rule__IndexType__Alternatives ) ) ;
    public final void ruleIndexType() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1053:1: ( ( ( rule__IndexType__Alternatives ) ) )
            // InternalDBSchemaGen.g:1054:2: ( ( rule__IndexType__Alternatives ) )
            {
            // InternalDBSchemaGen.g:1054:2: ( ( rule__IndexType__Alternatives ) )
            // InternalDBSchemaGen.g:1055:3: ( rule__IndexType__Alternatives )
            {
             before(grammarAccess.getIndexTypeAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:1056:3: ( rule__IndexType__Alternatives )
            // InternalDBSchemaGen.g:1056:4: rule__IndexType__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__IndexType__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getIndexTypeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleIndexType"


    // $ANTLR start "ruleYesNo"
    // InternalDBSchemaGen.g:1065:1: ruleYesNo : ( ( rule__YesNo__Alternatives ) ) ;
    public final void ruleYesNo() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1069:1: ( ( ( rule__YesNo__Alternatives ) ) )
            // InternalDBSchemaGen.g:1070:2: ( ( rule__YesNo__Alternatives ) )
            {
            // InternalDBSchemaGen.g:1070:2: ( ( rule__YesNo__Alternatives ) )
            // InternalDBSchemaGen.g:1071:3: ( rule__YesNo__Alternatives )
            {
             before(grammarAccess.getYesNoAccess().getAlternatives()); 
            // InternalDBSchemaGen.g:1072:3: ( rule__YesNo__Alternatives )
            // InternalDBSchemaGen.g:1072:4: rule__YesNo__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__YesNo__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getYesNoAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleYesNo"


    // $ANTLR start "rule__SchemaElement__Alternatives"
    // InternalDBSchemaGen.g:1080:1: rule__SchemaElement__Alternatives : ( ( ruleTable ) | ( ruleView ) | ( ruleSequence ) | ( ruleIndex ) | ( ruleAlterCommand ) | ( ruleDropCommand ) | ( ruleTrigger ) | ( ruleStoredProcedure ) );
    public final void rule__SchemaElement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1084:1: ( ( ruleTable ) | ( ruleView ) | ( ruleSequence ) | ( ruleIndex ) | ( ruleAlterCommand ) | ( ruleDropCommand ) | ( ruleTrigger ) | ( ruleStoredProcedure ) )
            int alt1=8;
            switch ( input.LA(1) ) {
            case 50:
                {
                alt1=1;
                }
                break;
            case 63:
                {
                alt1=2;
                }
                break;
            case 66:
                {
                alt1=3;
                }
                break;
            case 72:
                {
                alt1=4;
                }
                break;
            case 86:
                {
                alt1=5;
                }
                break;
            case 89:
                {
                alt1=6;
                }
                break;
            case 76:
                {
                alt1=7;
                }
                break;
            case 81:
                {
                alt1=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }

            switch (alt1) {
                case 1 :
                    // InternalDBSchemaGen.g:1085:2: ( ruleTable )
                    {
                    // InternalDBSchemaGen.g:1085:2: ( ruleTable )
                    // InternalDBSchemaGen.g:1086:3: ruleTable
                    {
                     before(grammarAccess.getSchemaElementAccess().getTableParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleTable();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getTableParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1091:2: ( ruleView )
                    {
                    // InternalDBSchemaGen.g:1091:2: ( ruleView )
                    // InternalDBSchemaGen.g:1092:3: ruleView
                    {
                     before(grammarAccess.getSchemaElementAccess().getViewParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleView();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getViewParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1097:2: ( ruleSequence )
                    {
                    // InternalDBSchemaGen.g:1097:2: ( ruleSequence )
                    // InternalDBSchemaGen.g:1098:3: ruleSequence
                    {
                     before(grammarAccess.getSchemaElementAccess().getSequenceParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleSequence();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getSequenceParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalDBSchemaGen.g:1103:2: ( ruleIndex )
                    {
                    // InternalDBSchemaGen.g:1103:2: ( ruleIndex )
                    // InternalDBSchemaGen.g:1104:3: ruleIndex
                    {
                     before(grammarAccess.getSchemaElementAccess().getIndexParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleIndex();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getIndexParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalDBSchemaGen.g:1109:2: ( ruleAlterCommand )
                    {
                    // InternalDBSchemaGen.g:1109:2: ( ruleAlterCommand )
                    // InternalDBSchemaGen.g:1110:3: ruleAlterCommand
                    {
                     before(grammarAccess.getSchemaElementAccess().getAlterCommandParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleAlterCommand();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getAlterCommandParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalDBSchemaGen.g:1115:2: ( ruleDropCommand )
                    {
                    // InternalDBSchemaGen.g:1115:2: ( ruleDropCommand )
                    // InternalDBSchemaGen.g:1116:3: ruleDropCommand
                    {
                     before(grammarAccess.getSchemaElementAccess().getDropCommandParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleDropCommand();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getDropCommandParserRuleCall_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalDBSchemaGen.g:1121:2: ( ruleTrigger )
                    {
                    // InternalDBSchemaGen.g:1121:2: ( ruleTrigger )
                    // InternalDBSchemaGen.g:1122:3: ruleTrigger
                    {
                     before(grammarAccess.getSchemaElementAccess().getTriggerParserRuleCall_6()); 
                    pushFollow(FOLLOW_2);
                    ruleTrigger();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getTriggerParserRuleCall_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalDBSchemaGen.g:1127:2: ( ruleStoredProcedure )
                    {
                    // InternalDBSchemaGen.g:1127:2: ( ruleStoredProcedure )
                    // InternalDBSchemaGen.g:1128:3: ruleStoredProcedure
                    {
                     before(grammarAccess.getSchemaElementAccess().getStoredProcedureParserRuleCall_7()); 
                    pushFollow(FOLLOW_2);
                    ruleStoredProcedure();

                    state._fsp--;

                     after(grammarAccess.getSchemaElementAccess().getStoredProcedureParserRuleCall_7()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaElement__Alternatives"


    // $ANTLR start "rule__DataType__Alternatives"
    // InternalDBSchemaGen.g:1137:1: rule__DataType__Alternatives : ( ( ruleSimpleType ) | ( ruleSizedType ) );
    public final void rule__DataType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1141:1: ( ( ruleSimpleType ) | ( ruleSizedType ) )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( ((LA2_0>=11 && LA2_0<=15)) ) {
                alt2=1;
            }
            else if ( ((LA2_0>=96 && LA2_0<=97)) ) {
                alt2=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalDBSchemaGen.g:1142:2: ( ruleSimpleType )
                    {
                    // InternalDBSchemaGen.g:1142:2: ( ruleSimpleType )
                    // InternalDBSchemaGen.g:1143:3: ruleSimpleType
                    {
                     before(grammarAccess.getDataTypeAccess().getSimpleTypeParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleSimpleType();

                    state._fsp--;

                     after(grammarAccess.getDataTypeAccess().getSimpleTypeParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1148:2: ( ruleSizedType )
                    {
                    // InternalDBSchemaGen.g:1148:2: ( ruleSizedType )
                    // InternalDBSchemaGen.g:1149:3: ruleSizedType
                    {
                     before(grammarAccess.getDataTypeAccess().getSizedTypeParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleSizedType();

                    state._fsp--;

                     after(grammarAccess.getDataTypeAccess().getSizedTypeParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DataType__Alternatives"


    // $ANTLR start "rule__SimpleType__TypeAlternatives_0"
    // InternalDBSchemaGen.g:1158:1: rule__SimpleType__TypeAlternatives_0 : ( ( 'INTEGER' ) | ( 'BOOL' ) | ( 'DATE' ) | ( 'TIMESTAMP' ) | ( 'TEXT' ) );
    public final void rule__SimpleType__TypeAlternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1162:1: ( ( 'INTEGER' ) | ( 'BOOL' ) | ( 'DATE' ) | ( 'TIMESTAMP' ) | ( 'TEXT' ) )
            int alt3=5;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt3=1;
                }
                break;
            case 12:
                {
                alt3=2;
                }
                break;
            case 13:
                {
                alt3=3;
                }
                break;
            case 14:
                {
                alt3=4;
                }
                break;
            case 15:
                {
                alt3=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalDBSchemaGen.g:1163:2: ( 'INTEGER' )
                    {
                    // InternalDBSchemaGen.g:1163:2: ( 'INTEGER' )
                    // InternalDBSchemaGen.g:1164:3: 'INTEGER'
                    {
                     before(grammarAccess.getSimpleTypeAccess().getTypeINTEGERKeyword_0_0()); 
                    match(input,11,FOLLOW_2); 
                     after(grammarAccess.getSimpleTypeAccess().getTypeINTEGERKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1169:2: ( 'BOOL' )
                    {
                    // InternalDBSchemaGen.g:1169:2: ( 'BOOL' )
                    // InternalDBSchemaGen.g:1170:3: 'BOOL'
                    {
                     before(grammarAccess.getSimpleTypeAccess().getTypeBOOLKeyword_0_1()); 
                    match(input,12,FOLLOW_2); 
                     after(grammarAccess.getSimpleTypeAccess().getTypeBOOLKeyword_0_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1175:2: ( 'DATE' )
                    {
                    // InternalDBSchemaGen.g:1175:2: ( 'DATE' )
                    // InternalDBSchemaGen.g:1176:3: 'DATE'
                    {
                     before(grammarAccess.getSimpleTypeAccess().getTypeDATEKeyword_0_2()); 
                    match(input,13,FOLLOW_2); 
                     after(grammarAccess.getSimpleTypeAccess().getTypeDATEKeyword_0_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalDBSchemaGen.g:1181:2: ( 'TIMESTAMP' )
                    {
                    // InternalDBSchemaGen.g:1181:2: ( 'TIMESTAMP' )
                    // InternalDBSchemaGen.g:1182:3: 'TIMESTAMP'
                    {
                     before(grammarAccess.getSimpleTypeAccess().getTypeTIMESTAMPKeyword_0_3()); 
                    match(input,14,FOLLOW_2); 
                     after(grammarAccess.getSimpleTypeAccess().getTypeTIMESTAMPKeyword_0_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalDBSchemaGen.g:1187:2: ( 'TEXT' )
                    {
                    // InternalDBSchemaGen.g:1187:2: ( 'TEXT' )
                    // InternalDBSchemaGen.g:1188:3: 'TEXT'
                    {
                     before(grammarAccess.getSimpleTypeAccess().getTypeTEXTKeyword_0_4()); 
                    match(input,15,FOLLOW_2); 
                     after(grammarAccess.getSimpleTypeAccess().getTypeTEXTKeyword_0_4()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SimpleType__TypeAlternatives_0"


    // $ANTLR start "rule__SizedType__Alternatives"
    // InternalDBSchemaGen.g:1197:1: rule__SizedType__Alternatives : ( ( ( rule__SizedType__Group_0__0 ) ) | ( ( rule__SizedType__Group_1__0 ) ) );
    public final void rule__SizedType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1201:1: ( ( ( rule__SizedType__Group_0__0 ) ) | ( ( rule__SizedType__Group_1__0 ) ) )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==96) ) {
                alt4=1;
            }
            else if ( (LA4_0==97) ) {
                alt4=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalDBSchemaGen.g:1202:2: ( ( rule__SizedType__Group_0__0 ) )
                    {
                    // InternalDBSchemaGen.g:1202:2: ( ( rule__SizedType__Group_0__0 ) )
                    // InternalDBSchemaGen.g:1203:3: ( rule__SizedType__Group_0__0 )
                    {
                     before(grammarAccess.getSizedTypeAccess().getGroup_0()); 
                    // InternalDBSchemaGen.g:1204:3: ( rule__SizedType__Group_0__0 )
                    // InternalDBSchemaGen.g:1204:4: rule__SizedType__Group_0__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__SizedType__Group_0__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getSizedTypeAccess().getGroup_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1208:2: ( ( rule__SizedType__Group_1__0 ) )
                    {
                    // InternalDBSchemaGen.g:1208:2: ( ( rule__SizedType__Group_1__0 ) )
                    // InternalDBSchemaGen.g:1209:3: ( rule__SizedType__Group_1__0 )
                    {
                     before(grammarAccess.getSizedTypeAccess().getGroup_1()); 
                    // InternalDBSchemaGen.g:1210:3: ( rule__SizedType__Group_1__0 )
                    // InternalDBSchemaGen.g:1210:4: rule__SizedType__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__SizedType__Group_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getSizedTypeAccess().getGroup_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Alternatives"


    // $ANTLR start "rule__TableConstraint__Alternatives"
    // InternalDBSchemaGen.g:1218:1: rule__TableConstraint__Alternatives : ( ( rulePrimaryKey ) | ( ruleForeignKey ) | ( ruleUniqueConstraint ) );
    public final void rule__TableConstraint__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1222:1: ( ( rulePrimaryKey ) | ( ruleForeignKey ) | ( ruleUniqueConstraint ) )
            int alt5=3;
            switch ( input.LA(1) ) {
            case 57:
                {
                alt5=1;
                }
                break;
            case 58:
                {
                alt5=2;
                }
                break;
            case 62:
                {
                alt5=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }

            switch (alt5) {
                case 1 :
                    // InternalDBSchemaGen.g:1223:2: ( rulePrimaryKey )
                    {
                    // InternalDBSchemaGen.g:1223:2: ( rulePrimaryKey )
                    // InternalDBSchemaGen.g:1224:3: rulePrimaryKey
                    {
                     before(grammarAccess.getTableConstraintAccess().getPrimaryKeyParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    rulePrimaryKey();

                    state._fsp--;

                     after(grammarAccess.getTableConstraintAccess().getPrimaryKeyParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1229:2: ( ruleForeignKey )
                    {
                    // InternalDBSchemaGen.g:1229:2: ( ruleForeignKey )
                    // InternalDBSchemaGen.g:1230:3: ruleForeignKey
                    {
                     before(grammarAccess.getTableConstraintAccess().getForeignKeyParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleForeignKey();

                    state._fsp--;

                     after(grammarAccess.getTableConstraintAccess().getForeignKeyParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1235:2: ( ruleUniqueConstraint )
                    {
                    // InternalDBSchemaGen.g:1235:2: ( ruleUniqueConstraint )
                    // InternalDBSchemaGen.g:1236:3: ruleUniqueConstraint
                    {
                     before(grammarAccess.getTableConstraintAccess().getUniqueConstraintParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleUniqueConstraint();

                    state._fsp--;

                     after(grammarAccess.getTableConstraintAccess().getUniqueConstraintParserRuleCall_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableConstraint__Alternatives"


    // $ANTLR start "rule__ColumnConstraint__Alternatives"
    // InternalDBSchemaGen.g:1245:1: rule__ColumnConstraint__Alternatives : ( ( ( rule__ColumnConstraint__NotNullAssignment_0 ) ) | ( ( rule__ColumnConstraint__AutoIncrementAssignment_1 ) ) | ( ( rule__ColumnConstraint__Group_2__0 ) ) );
    public final void rule__ColumnConstraint__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1249:1: ( ( ( rule__ColumnConstraint__NotNullAssignment_0 ) ) | ( ( rule__ColumnConstraint__AutoIncrementAssignment_1 ) ) | ( ( rule__ColumnConstraint__Group_2__0 ) ) )
            int alt6=3;
            switch ( input.LA(1) ) {
            case 98:
                {
                alt6=1;
                }
                break;
            case 99:
                {
                alt6=2;
                }
                break;
            case 100:
                {
                alt6=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }

            switch (alt6) {
                case 1 :
                    // InternalDBSchemaGen.g:1250:2: ( ( rule__ColumnConstraint__NotNullAssignment_0 ) )
                    {
                    // InternalDBSchemaGen.g:1250:2: ( ( rule__ColumnConstraint__NotNullAssignment_0 ) )
                    // InternalDBSchemaGen.g:1251:3: ( rule__ColumnConstraint__NotNullAssignment_0 )
                    {
                     before(grammarAccess.getColumnConstraintAccess().getNotNullAssignment_0()); 
                    // InternalDBSchemaGen.g:1252:3: ( rule__ColumnConstraint__NotNullAssignment_0 )
                    // InternalDBSchemaGen.g:1252:4: rule__ColumnConstraint__NotNullAssignment_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ColumnConstraint__NotNullAssignment_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getColumnConstraintAccess().getNotNullAssignment_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1256:2: ( ( rule__ColumnConstraint__AutoIncrementAssignment_1 ) )
                    {
                    // InternalDBSchemaGen.g:1256:2: ( ( rule__ColumnConstraint__AutoIncrementAssignment_1 ) )
                    // InternalDBSchemaGen.g:1257:3: ( rule__ColumnConstraint__AutoIncrementAssignment_1 )
                    {
                     before(grammarAccess.getColumnConstraintAccess().getAutoIncrementAssignment_1()); 
                    // InternalDBSchemaGen.g:1258:3: ( rule__ColumnConstraint__AutoIncrementAssignment_1 )
                    // InternalDBSchemaGen.g:1258:4: rule__ColumnConstraint__AutoIncrementAssignment_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__ColumnConstraint__AutoIncrementAssignment_1();

                    state._fsp--;


                    }

                     after(grammarAccess.getColumnConstraintAccess().getAutoIncrementAssignment_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1262:2: ( ( rule__ColumnConstraint__Group_2__0 ) )
                    {
                    // InternalDBSchemaGen.g:1262:2: ( ( rule__ColumnConstraint__Group_2__0 ) )
                    // InternalDBSchemaGen.g:1263:3: ( rule__ColumnConstraint__Group_2__0 )
                    {
                     before(grammarAccess.getColumnConstraintAccess().getGroup_2()); 
                    // InternalDBSchemaGen.g:1264:3: ( rule__ColumnConstraint__Group_2__0 )
                    // InternalDBSchemaGen.g:1264:4: rule__ColumnConstraint__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ColumnConstraint__Group_2__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getColumnConstraintAccess().getGroup_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__Alternatives"


    // $ANTLR start "rule__TableModification__Alternatives"
    // InternalDBSchemaGen.g:1272:1: rule__TableModification__Alternatives : ( ( ruleAddColumnModification ) | ( ruleDropColumnModification ) | ( ruleModifyColumnModification ) | ( ruleRenameColumnModification ) | ( ruleAddConstraintModification ) | ( ruleDropConstraintModification ) | ( ruleModifyConstraintModification ) );
    public final void rule__TableModification__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1276:1: ( ( ruleAddColumnModification ) | ( ruleDropColumnModification ) | ( ruleModifyColumnModification ) | ( ruleRenameColumnModification ) | ( ruleAddConstraintModification ) | ( ruleDropConstraintModification ) | ( ruleModifyConstraintModification ) )
            int alt7=7;
            alt7 = dfa7.predict(input);
            switch (alt7) {
                case 1 :
                    // InternalDBSchemaGen.g:1277:2: ( ruleAddColumnModification )
                    {
                    // InternalDBSchemaGen.g:1277:2: ( ruleAddColumnModification )
                    // InternalDBSchemaGen.g:1278:3: ruleAddColumnModification
                    {
                     before(grammarAccess.getTableModificationAccess().getAddColumnModificationParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleAddColumnModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getAddColumnModificationParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1283:2: ( ruleDropColumnModification )
                    {
                    // InternalDBSchemaGen.g:1283:2: ( ruleDropColumnModification )
                    // InternalDBSchemaGen.g:1284:3: ruleDropColumnModification
                    {
                     before(grammarAccess.getTableModificationAccess().getDropColumnModificationParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleDropColumnModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getDropColumnModificationParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1289:2: ( ruleModifyColumnModification )
                    {
                    // InternalDBSchemaGen.g:1289:2: ( ruleModifyColumnModification )
                    // InternalDBSchemaGen.g:1290:3: ruleModifyColumnModification
                    {
                     before(grammarAccess.getTableModificationAccess().getModifyColumnModificationParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleModifyColumnModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getModifyColumnModificationParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalDBSchemaGen.g:1295:2: ( ruleRenameColumnModification )
                    {
                    // InternalDBSchemaGen.g:1295:2: ( ruleRenameColumnModification )
                    // InternalDBSchemaGen.g:1296:3: ruleRenameColumnModification
                    {
                     before(grammarAccess.getTableModificationAccess().getRenameColumnModificationParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleRenameColumnModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getRenameColumnModificationParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalDBSchemaGen.g:1301:2: ( ruleAddConstraintModification )
                    {
                    // InternalDBSchemaGen.g:1301:2: ( ruleAddConstraintModification )
                    // InternalDBSchemaGen.g:1302:3: ruleAddConstraintModification
                    {
                     before(grammarAccess.getTableModificationAccess().getAddConstraintModificationParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleAddConstraintModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getAddConstraintModificationParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalDBSchemaGen.g:1307:2: ( ruleDropConstraintModification )
                    {
                    // InternalDBSchemaGen.g:1307:2: ( ruleDropConstraintModification )
                    // InternalDBSchemaGen.g:1308:3: ruleDropConstraintModification
                    {
                     before(grammarAccess.getTableModificationAccess().getDropConstraintModificationParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleDropConstraintModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getDropConstraintModificationParserRuleCall_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalDBSchemaGen.g:1313:2: ( ruleModifyConstraintModification )
                    {
                    // InternalDBSchemaGen.g:1313:2: ( ruleModifyConstraintModification )
                    // InternalDBSchemaGen.g:1314:3: ruleModifyConstraintModification
                    {
                     before(grammarAccess.getTableModificationAccess().getModifyConstraintModificationParserRuleCall_6()); 
                    pushFollow(FOLLOW_2);
                    ruleModifyConstraintModification();

                    state._fsp--;

                     after(grammarAccess.getTableModificationAccess().getModifyConstraintModificationParserRuleCall_6()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableModification__Alternatives"


    // $ANTLR start "rule__ConstraintRef__Alternatives"
    // InternalDBSchemaGen.g:1323:1: rule__ConstraintRef__Alternatives : ( ( ( rule__ConstraintRef__Group_0__0 ) ) | ( ( rule__ConstraintRef__Group_1__0 ) ) | ( ( rule__ConstraintRef__Group_2__0 ) ) );
    public final void rule__ConstraintRef__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1327:1: ( ( ( rule__ConstraintRef__Group_0__0 ) ) | ( ( rule__ConstraintRef__Group_1__0 ) ) | ( ( rule__ConstraintRef__Group_2__0 ) ) )
            int alt8=3;
            switch ( input.LA(1) ) {
            case 57:
                {
                alt8=1;
                }
                break;
            case 58:
                {
                alt8=2;
                }
                break;
            case 62:
                {
                alt8=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalDBSchemaGen.g:1328:2: ( ( rule__ConstraintRef__Group_0__0 ) )
                    {
                    // InternalDBSchemaGen.g:1328:2: ( ( rule__ConstraintRef__Group_0__0 ) )
                    // InternalDBSchemaGen.g:1329:3: ( rule__ConstraintRef__Group_0__0 )
                    {
                     before(grammarAccess.getConstraintRefAccess().getGroup_0()); 
                    // InternalDBSchemaGen.g:1330:3: ( rule__ConstraintRef__Group_0__0 )
                    // InternalDBSchemaGen.g:1330:4: rule__ConstraintRef__Group_0__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ConstraintRef__Group_0__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getConstraintRefAccess().getGroup_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1334:2: ( ( rule__ConstraintRef__Group_1__0 ) )
                    {
                    // InternalDBSchemaGen.g:1334:2: ( ( rule__ConstraintRef__Group_1__0 ) )
                    // InternalDBSchemaGen.g:1335:3: ( rule__ConstraintRef__Group_1__0 )
                    {
                     before(grammarAccess.getConstraintRefAccess().getGroup_1()); 
                    // InternalDBSchemaGen.g:1336:3: ( rule__ConstraintRef__Group_1__0 )
                    // InternalDBSchemaGen.g:1336:4: rule__ConstraintRef__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ConstraintRef__Group_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getConstraintRefAccess().getGroup_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1340:2: ( ( rule__ConstraintRef__Group_2__0 ) )
                    {
                    // InternalDBSchemaGen.g:1340:2: ( ( rule__ConstraintRef__Group_2__0 ) )
                    // InternalDBSchemaGen.g:1341:3: ( rule__ConstraintRef__Group_2__0 )
                    {
                     before(grammarAccess.getConstraintRefAccess().getGroup_2()); 
                    // InternalDBSchemaGen.g:1342:3: ( rule__ConstraintRef__Group_2__0 )
                    // InternalDBSchemaGen.g:1342:4: rule__ConstraintRef__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ConstraintRef__Group_2__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getConstraintRefAccess().getGroup_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Alternatives"


    // $ANTLR start "rule__PatternType__Alternatives"
    // InternalDBSchemaGen.g:1350:1: rule__PatternType__Alternatives : ( ( ( 'audit' ) ) | ( ( 'versioning' ) ) | ( ( 'soft_delete' ) ) );
    public final void rule__PatternType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1354:1: ( ( ( 'audit' ) ) | ( ( 'versioning' ) ) | ( ( 'soft_delete' ) ) )
            int alt9=3;
            switch ( input.LA(1) ) {
            case 16:
                {
                alt9=1;
                }
                break;
            case 17:
                {
                alt9=2;
                }
                break;
            case 18:
                {
                alt9=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }

            switch (alt9) {
                case 1 :
                    // InternalDBSchemaGen.g:1355:2: ( ( 'audit' ) )
                    {
                    // InternalDBSchemaGen.g:1355:2: ( ( 'audit' ) )
                    // InternalDBSchemaGen.g:1356:3: ( 'audit' )
                    {
                     before(grammarAccess.getPatternTypeAccess().getAUDITEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1357:3: ( 'audit' )
                    // InternalDBSchemaGen.g:1357:4: 'audit'
                    {
                    match(input,16,FOLLOW_2); 

                    }

                     after(grammarAccess.getPatternTypeAccess().getAUDITEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1361:2: ( ( 'versioning' ) )
                    {
                    // InternalDBSchemaGen.g:1361:2: ( ( 'versioning' ) )
                    // InternalDBSchemaGen.g:1362:3: ( 'versioning' )
                    {
                     before(grammarAccess.getPatternTypeAccess().getVERSIONINGEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1363:3: ( 'versioning' )
                    // InternalDBSchemaGen.g:1363:4: 'versioning'
                    {
                    match(input,17,FOLLOW_2); 

                    }

                     after(grammarAccess.getPatternTypeAccess().getVERSIONINGEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1367:2: ( ( 'soft_delete' ) )
                    {
                    // InternalDBSchemaGen.g:1367:2: ( ( 'soft_delete' ) )
                    // InternalDBSchemaGen.g:1368:3: ( 'soft_delete' )
                    {
                     before(grammarAccess.getPatternTypeAccess().getSOFT_DELETEEnumLiteralDeclaration_2()); 
                    // InternalDBSchemaGen.g:1369:3: ( 'soft_delete' )
                    // InternalDBSchemaGen.g:1369:4: 'soft_delete'
                    {
                    match(input,18,FOLLOW_2); 

                    }

                     after(grammarAccess.getPatternTypeAccess().getSOFT_DELETEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternType__Alternatives"


    // $ANTLR start "rule__DropMode__Alternatives"
    // InternalDBSchemaGen.g:1377:1: rule__DropMode__Alternatives : ( ( ( 'cascade' ) ) | ( ( 'restrict' ) ) );
    public final void rule__DropMode__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1381:1: ( ( ( 'cascade' ) ) | ( ( 'restrict' ) ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==19) ) {
                alt10=1;
            }
            else if ( (LA10_0==20) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalDBSchemaGen.g:1382:2: ( ( 'cascade' ) )
                    {
                    // InternalDBSchemaGen.g:1382:2: ( ( 'cascade' ) )
                    // InternalDBSchemaGen.g:1383:3: ( 'cascade' )
                    {
                     before(grammarAccess.getDropModeAccess().getCASCADEEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1384:3: ( 'cascade' )
                    // InternalDBSchemaGen.g:1384:4: 'cascade'
                    {
                    match(input,19,FOLLOW_2); 

                    }

                     after(grammarAccess.getDropModeAccess().getCASCADEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1388:2: ( ( 'restrict' ) )
                    {
                    // InternalDBSchemaGen.g:1388:2: ( ( 'restrict' ) )
                    // InternalDBSchemaGen.g:1389:3: ( 'restrict' )
                    {
                     before(grammarAccess.getDropModeAccess().getRESTRICTEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1390:3: ( 'restrict' )
                    // InternalDBSchemaGen.g:1390:4: 'restrict'
                    {
                    match(input,20,FOLLOW_2); 

                    }

                     after(grammarAccess.getDropModeAccess().getRESTRICTEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropMode__Alternatives"


    // $ANTLR start "rule__TriggerEvent__Alternatives"
    // InternalDBSchemaGen.g:1398:1: rule__TriggerEvent__Alternatives : ( ( ( 'INSERT' ) ) | ( ( 'UPDATE' ) ) | ( ( 'DELETE' ) ) );
    public final void rule__TriggerEvent__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1402:1: ( ( ( 'INSERT' ) ) | ( ( 'UPDATE' ) ) | ( ( 'DELETE' ) ) )
            int alt11=3;
            switch ( input.LA(1) ) {
            case 21:
                {
                alt11=1;
                }
                break;
            case 22:
                {
                alt11=2;
                }
                break;
            case 23:
                {
                alt11=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }

            switch (alt11) {
                case 1 :
                    // InternalDBSchemaGen.g:1403:2: ( ( 'INSERT' ) )
                    {
                    // InternalDBSchemaGen.g:1403:2: ( ( 'INSERT' ) )
                    // InternalDBSchemaGen.g:1404:3: ( 'INSERT' )
                    {
                     before(grammarAccess.getTriggerEventAccess().getINSERTEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1405:3: ( 'INSERT' )
                    // InternalDBSchemaGen.g:1405:4: 'INSERT'
                    {
                    match(input,21,FOLLOW_2); 

                    }

                     after(grammarAccess.getTriggerEventAccess().getINSERTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1409:2: ( ( 'UPDATE' ) )
                    {
                    // InternalDBSchemaGen.g:1409:2: ( ( 'UPDATE' ) )
                    // InternalDBSchemaGen.g:1410:3: ( 'UPDATE' )
                    {
                     before(grammarAccess.getTriggerEventAccess().getUPDATEEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1411:3: ( 'UPDATE' )
                    // InternalDBSchemaGen.g:1411:4: 'UPDATE'
                    {
                    match(input,22,FOLLOW_2); 

                    }

                     after(grammarAccess.getTriggerEventAccess().getUPDATEEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1415:2: ( ( 'DELETE' ) )
                    {
                    // InternalDBSchemaGen.g:1415:2: ( ( 'DELETE' ) )
                    // InternalDBSchemaGen.g:1416:3: ( 'DELETE' )
                    {
                     before(grammarAccess.getTriggerEventAccess().getDELETEEnumLiteralDeclaration_2()); 
                    // InternalDBSchemaGen.g:1417:3: ( 'DELETE' )
                    // InternalDBSchemaGen.g:1417:4: 'DELETE'
                    {
                    match(input,23,FOLLOW_2); 

                    }

                     after(grammarAccess.getTriggerEventAccess().getDELETEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TriggerEvent__Alternatives"


    // $ANTLR start "rule__TriggerTiming__Alternatives"
    // InternalDBSchemaGen.g:1425:1: rule__TriggerTiming__Alternatives : ( ( ( 'BEFORE' ) ) | ( ( 'AFTER' ) ) | ( ( 'INSTEAD OF' ) ) );
    public final void rule__TriggerTiming__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1429:1: ( ( ( 'BEFORE' ) ) | ( ( 'AFTER' ) ) | ( ( 'INSTEAD OF' ) ) )
            int alt12=3;
            switch ( input.LA(1) ) {
            case 24:
                {
                alt12=1;
                }
                break;
            case 25:
                {
                alt12=2;
                }
                break;
            case 26:
                {
                alt12=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }

            switch (alt12) {
                case 1 :
                    // InternalDBSchemaGen.g:1430:2: ( ( 'BEFORE' ) )
                    {
                    // InternalDBSchemaGen.g:1430:2: ( ( 'BEFORE' ) )
                    // InternalDBSchemaGen.g:1431:3: ( 'BEFORE' )
                    {
                     before(grammarAccess.getTriggerTimingAccess().getBEFOREEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1432:3: ( 'BEFORE' )
                    // InternalDBSchemaGen.g:1432:4: 'BEFORE'
                    {
                    match(input,24,FOLLOW_2); 

                    }

                     after(grammarAccess.getTriggerTimingAccess().getBEFOREEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1436:2: ( ( 'AFTER' ) )
                    {
                    // InternalDBSchemaGen.g:1436:2: ( ( 'AFTER' ) )
                    // InternalDBSchemaGen.g:1437:3: ( 'AFTER' )
                    {
                     before(grammarAccess.getTriggerTimingAccess().getAFTEREnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1438:3: ( 'AFTER' )
                    // InternalDBSchemaGen.g:1438:4: 'AFTER'
                    {
                    match(input,25,FOLLOW_2); 

                    }

                     after(grammarAccess.getTriggerTimingAccess().getAFTEREnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1442:2: ( ( 'INSTEAD OF' ) )
                    {
                    // InternalDBSchemaGen.g:1442:2: ( ( 'INSTEAD OF' ) )
                    // InternalDBSchemaGen.g:1443:3: ( 'INSTEAD OF' )
                    {
                     before(grammarAccess.getTriggerTimingAccess().getINSTEAD_OFEnumLiteralDeclaration_2()); 
                    // InternalDBSchemaGen.g:1444:3: ( 'INSTEAD OF' )
                    // InternalDBSchemaGen.g:1444:4: 'INSTEAD OF'
                    {
                    match(input,26,FOLLOW_2); 

                    }

                     after(grammarAccess.getTriggerTimingAccess().getINSTEAD_OFEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TriggerTiming__Alternatives"


    // $ANTLR start "rule__DatabaseType__Alternatives"
    // InternalDBSchemaGen.g:1452:1: rule__DatabaseType__Alternatives : ( ( ( 'MySQL' ) ) | ( ( 'PostgreSQL' ) ) | ( ( 'Oracle' ) ) );
    public final void rule__DatabaseType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1456:1: ( ( ( 'MySQL' ) ) | ( ( 'PostgreSQL' ) ) | ( ( 'Oracle' ) ) )
            int alt13=3;
            switch ( input.LA(1) ) {
            case 27:
                {
                alt13=1;
                }
                break;
            case 28:
                {
                alt13=2;
                }
                break;
            case 29:
                {
                alt13=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }

            switch (alt13) {
                case 1 :
                    // InternalDBSchemaGen.g:1457:2: ( ( 'MySQL' ) )
                    {
                    // InternalDBSchemaGen.g:1457:2: ( ( 'MySQL' ) )
                    // InternalDBSchemaGen.g:1458:3: ( 'MySQL' )
                    {
                     before(grammarAccess.getDatabaseTypeAccess().getMYSQLEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1459:3: ( 'MySQL' )
                    // InternalDBSchemaGen.g:1459:4: 'MySQL'
                    {
                    match(input,27,FOLLOW_2); 

                    }

                     after(grammarAccess.getDatabaseTypeAccess().getMYSQLEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1463:2: ( ( 'PostgreSQL' ) )
                    {
                    // InternalDBSchemaGen.g:1463:2: ( ( 'PostgreSQL' ) )
                    // InternalDBSchemaGen.g:1464:3: ( 'PostgreSQL' )
                    {
                     before(grammarAccess.getDatabaseTypeAccess().getPOSTGRESQLEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1465:3: ( 'PostgreSQL' )
                    // InternalDBSchemaGen.g:1465:4: 'PostgreSQL'
                    {
                    match(input,28,FOLLOW_2); 

                    }

                     after(grammarAccess.getDatabaseTypeAccess().getPOSTGRESQLEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1469:2: ( ( 'Oracle' ) )
                    {
                    // InternalDBSchemaGen.g:1469:2: ( ( 'Oracle' ) )
                    // InternalDBSchemaGen.g:1470:3: ( 'Oracle' )
                    {
                     before(grammarAccess.getDatabaseTypeAccess().getORACLEEnumLiteralDeclaration_2()); 
                    // InternalDBSchemaGen.g:1471:3: ( 'Oracle' )
                    // InternalDBSchemaGen.g:1471:4: 'Oracle'
                    {
                    match(input,29,FOLLOW_2); 

                    }

                     after(grammarAccess.getDatabaseTypeAccess().getORACLEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseType__Alternatives"


    // $ANTLR start "rule__ReferentialAction__Alternatives"
    // InternalDBSchemaGen.g:1479:1: rule__ReferentialAction__Alternatives : ( ( ( 'CASCADE' ) ) | ( ( 'SET NULL' ) ) | ( ( 'RESTRICT' ) ) );
    public final void rule__ReferentialAction__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1483:1: ( ( ( 'CASCADE' ) ) | ( ( 'SET NULL' ) ) | ( ( 'RESTRICT' ) ) )
            int alt14=3;
            switch ( input.LA(1) ) {
            case 30:
                {
                alt14=1;
                }
                break;
            case 31:
                {
                alt14=2;
                }
                break;
            case 32:
                {
                alt14=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }

            switch (alt14) {
                case 1 :
                    // InternalDBSchemaGen.g:1484:2: ( ( 'CASCADE' ) )
                    {
                    // InternalDBSchemaGen.g:1484:2: ( ( 'CASCADE' ) )
                    // InternalDBSchemaGen.g:1485:3: ( 'CASCADE' )
                    {
                     before(grammarAccess.getReferentialActionAccess().getCASCADEEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1486:3: ( 'CASCADE' )
                    // InternalDBSchemaGen.g:1486:4: 'CASCADE'
                    {
                    match(input,30,FOLLOW_2); 

                    }

                     after(grammarAccess.getReferentialActionAccess().getCASCADEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1490:2: ( ( 'SET NULL' ) )
                    {
                    // InternalDBSchemaGen.g:1490:2: ( ( 'SET NULL' ) )
                    // InternalDBSchemaGen.g:1491:3: ( 'SET NULL' )
                    {
                     before(grammarAccess.getReferentialActionAccess().getSET_NULLEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1492:3: ( 'SET NULL' )
                    // InternalDBSchemaGen.g:1492:4: 'SET NULL'
                    {
                    match(input,31,FOLLOW_2); 

                    }

                     after(grammarAccess.getReferentialActionAccess().getSET_NULLEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDBSchemaGen.g:1496:2: ( ( 'RESTRICT' ) )
                    {
                    // InternalDBSchemaGen.g:1496:2: ( ( 'RESTRICT' ) )
                    // InternalDBSchemaGen.g:1497:3: ( 'RESTRICT' )
                    {
                     before(grammarAccess.getReferentialActionAccess().getRESTRICTEnumLiteralDeclaration_2()); 
                    // InternalDBSchemaGen.g:1498:3: ( 'RESTRICT' )
                    // InternalDBSchemaGen.g:1498:4: 'RESTRICT'
                    {
                    match(input,32,FOLLOW_2); 

                    }

                     after(grammarAccess.getReferentialActionAccess().getRESTRICTEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ReferentialAction__Alternatives"


    // $ANTLR start "rule__IndexType__Alternatives"
    // InternalDBSchemaGen.g:1506:1: rule__IndexType__Alternatives : ( ( ( 'BTREE' ) ) | ( ( 'HASH' ) ) );
    public final void rule__IndexType__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1510:1: ( ( ( 'BTREE' ) ) | ( ( 'HASH' ) ) )
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==33) ) {
                alt15=1;
            }
            else if ( (LA15_0==34) ) {
                alt15=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }
            switch (alt15) {
                case 1 :
                    // InternalDBSchemaGen.g:1511:2: ( ( 'BTREE' ) )
                    {
                    // InternalDBSchemaGen.g:1511:2: ( ( 'BTREE' ) )
                    // InternalDBSchemaGen.g:1512:3: ( 'BTREE' )
                    {
                     before(grammarAccess.getIndexTypeAccess().getBTREEEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1513:3: ( 'BTREE' )
                    // InternalDBSchemaGen.g:1513:4: 'BTREE'
                    {
                    match(input,33,FOLLOW_2); 

                    }

                     after(grammarAccess.getIndexTypeAccess().getBTREEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1517:2: ( ( 'HASH' ) )
                    {
                    // InternalDBSchemaGen.g:1517:2: ( ( 'HASH' ) )
                    // InternalDBSchemaGen.g:1518:3: ( 'HASH' )
                    {
                     before(grammarAccess.getIndexTypeAccess().getHASHEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1519:3: ( 'HASH' )
                    // InternalDBSchemaGen.g:1519:4: 'HASH'
                    {
                    match(input,34,FOLLOW_2); 

                    }

                     after(grammarAccess.getIndexTypeAccess().getHASHEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__IndexType__Alternatives"


    // $ANTLR start "rule__YesNo__Alternatives"
    // InternalDBSchemaGen.g:1527:1: rule__YesNo__Alternatives : ( ( ( 'true' ) ) | ( ( 'false' ) ) );
    public final void rule__YesNo__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1531:1: ( ( ( 'true' ) ) | ( ( 'false' ) ) )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==35) ) {
                alt16=1;
            }
            else if ( (LA16_0==36) ) {
                alt16=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalDBSchemaGen.g:1532:2: ( ( 'true' ) )
                    {
                    // InternalDBSchemaGen.g:1532:2: ( ( 'true' ) )
                    // InternalDBSchemaGen.g:1533:3: ( 'true' )
                    {
                     before(grammarAccess.getYesNoAccess().getYESEnumLiteralDeclaration_0()); 
                    // InternalDBSchemaGen.g:1534:3: ( 'true' )
                    // InternalDBSchemaGen.g:1534:4: 'true'
                    {
                    match(input,35,FOLLOW_2); 

                    }

                     after(grammarAccess.getYesNoAccess().getYESEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDBSchemaGen.g:1538:2: ( ( 'false' ) )
                    {
                    // InternalDBSchemaGen.g:1538:2: ( ( 'false' ) )
                    // InternalDBSchemaGen.g:1539:3: ( 'false' )
                    {
                     before(grammarAccess.getYesNoAccess().getNOEnumLiteralDeclaration_1()); 
                    // InternalDBSchemaGen.g:1540:3: ( 'false' )
                    // InternalDBSchemaGen.g:1540:4: 'false'
                    {
                    match(input,36,FOLLOW_2); 

                    }

                     after(grammarAccess.getYesNoAccess().getNOEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__YesNo__Alternatives"


    // $ANTLR start "rule__DatabaseSchema__Group__0"
    // InternalDBSchemaGen.g:1548:1: rule__DatabaseSchema__Group__0 : rule__DatabaseSchema__Group__0__Impl rule__DatabaseSchema__Group__1 ;
    public final void rule__DatabaseSchema__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1552:1: ( rule__DatabaseSchema__Group__0__Impl rule__DatabaseSchema__Group__1 )
            // InternalDBSchemaGen.g:1553:2: rule__DatabaseSchema__Group__0__Impl rule__DatabaseSchema__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__DatabaseSchema__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__0"


    // $ANTLR start "rule__DatabaseSchema__Group__0__Impl"
    // InternalDBSchemaGen.g:1560:1: rule__DatabaseSchema__Group__0__Impl : ( 'schema' ) ;
    public final void rule__DatabaseSchema__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1564:1: ( ( 'schema' ) )
            // InternalDBSchemaGen.g:1565:1: ( 'schema' )
            {
            // InternalDBSchemaGen.g:1565:1: ( 'schema' )
            // InternalDBSchemaGen.g:1566:2: 'schema'
            {
             before(grammarAccess.getDatabaseSchemaAccess().getSchemaKeyword_0()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getDatabaseSchemaAccess().getSchemaKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__0__Impl"


    // $ANTLR start "rule__DatabaseSchema__Group__1"
    // InternalDBSchemaGen.g:1575:1: rule__DatabaseSchema__Group__1 : rule__DatabaseSchema__Group__1__Impl rule__DatabaseSchema__Group__2 ;
    public final void rule__DatabaseSchema__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1579:1: ( rule__DatabaseSchema__Group__1__Impl rule__DatabaseSchema__Group__2 )
            // InternalDBSchemaGen.g:1580:2: rule__DatabaseSchema__Group__1__Impl rule__DatabaseSchema__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__DatabaseSchema__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__1"


    // $ANTLR start "rule__DatabaseSchema__Group__1__Impl"
    // InternalDBSchemaGen.g:1587:1: rule__DatabaseSchema__Group__1__Impl : ( ( rule__DatabaseSchema__NameAssignment_1 ) ) ;
    public final void rule__DatabaseSchema__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1591:1: ( ( ( rule__DatabaseSchema__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:1592:1: ( ( rule__DatabaseSchema__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:1592:1: ( ( rule__DatabaseSchema__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:1593:2: ( rule__DatabaseSchema__NameAssignment_1 )
            {
             before(grammarAccess.getDatabaseSchemaAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:1594:2: ( rule__DatabaseSchema__NameAssignment_1 )
            // InternalDBSchemaGen.g:1594:3: rule__DatabaseSchema__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseSchemaAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__1__Impl"


    // $ANTLR start "rule__DatabaseSchema__Group__2"
    // InternalDBSchemaGen.g:1602:1: rule__DatabaseSchema__Group__2 : rule__DatabaseSchema__Group__2__Impl rule__DatabaseSchema__Group__3 ;
    public final void rule__DatabaseSchema__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1606:1: ( rule__DatabaseSchema__Group__2__Impl rule__DatabaseSchema__Group__3 )
            // InternalDBSchemaGen.g:1607:2: rule__DatabaseSchema__Group__2__Impl rule__DatabaseSchema__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__DatabaseSchema__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__2"


    // $ANTLR start "rule__DatabaseSchema__Group__2__Impl"
    // InternalDBSchemaGen.g:1614:1: rule__DatabaseSchema__Group__2__Impl : ( ( rule__DatabaseSchema__ConfigAssignment_2 )? ) ;
    public final void rule__DatabaseSchema__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1618:1: ( ( ( rule__DatabaseSchema__ConfigAssignment_2 )? ) )
            // InternalDBSchemaGen.g:1619:1: ( ( rule__DatabaseSchema__ConfigAssignment_2 )? )
            {
            // InternalDBSchemaGen.g:1619:1: ( ( rule__DatabaseSchema__ConfigAssignment_2 )? )
            // InternalDBSchemaGen.g:1620:2: ( rule__DatabaseSchema__ConfigAssignment_2 )?
            {
             before(grammarAccess.getDatabaseSchemaAccess().getConfigAssignment_2()); 
            // InternalDBSchemaGen.g:1621:2: ( rule__DatabaseSchema__ConfigAssignment_2 )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==38) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalDBSchemaGen.g:1621:3: rule__DatabaseSchema__ConfigAssignment_2
                    {
                    pushFollow(FOLLOW_2);
                    rule__DatabaseSchema__ConfigAssignment_2();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDatabaseSchemaAccess().getConfigAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__2__Impl"


    // $ANTLR start "rule__DatabaseSchema__Group__3"
    // InternalDBSchemaGen.g:1629:1: rule__DatabaseSchema__Group__3 : rule__DatabaseSchema__Group__3__Impl rule__DatabaseSchema__Group__4 ;
    public final void rule__DatabaseSchema__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1633:1: ( rule__DatabaseSchema__Group__3__Impl rule__DatabaseSchema__Group__4 )
            // InternalDBSchemaGen.g:1634:2: rule__DatabaseSchema__Group__3__Impl rule__DatabaseSchema__Group__4
            {
            pushFollow(FOLLOW_4);
            rule__DatabaseSchema__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__3"


    // $ANTLR start "rule__DatabaseSchema__Group__3__Impl"
    // InternalDBSchemaGen.g:1641:1: rule__DatabaseSchema__Group__3__Impl : ( ( rule__DatabaseSchema__ElementsAssignment_3 )* ) ;
    public final void rule__DatabaseSchema__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1645:1: ( ( ( rule__DatabaseSchema__ElementsAssignment_3 )* ) )
            // InternalDBSchemaGen.g:1646:1: ( ( rule__DatabaseSchema__ElementsAssignment_3 )* )
            {
            // InternalDBSchemaGen.g:1646:1: ( ( rule__DatabaseSchema__ElementsAssignment_3 )* )
            // InternalDBSchemaGen.g:1647:2: ( rule__DatabaseSchema__ElementsAssignment_3 )*
            {
             before(grammarAccess.getDatabaseSchemaAccess().getElementsAssignment_3()); 
            // InternalDBSchemaGen.g:1648:2: ( rule__DatabaseSchema__ElementsAssignment_3 )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( (LA18_0==50||LA18_0==63||LA18_0==66||LA18_0==72||LA18_0==76||LA18_0==81||LA18_0==86||LA18_0==89) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalDBSchemaGen.g:1648:3: rule__DatabaseSchema__ElementsAssignment_3
            	    {
            	    pushFollow(FOLLOW_5);
            	    rule__DatabaseSchema__ElementsAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

             after(grammarAccess.getDatabaseSchemaAccess().getElementsAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__3__Impl"


    // $ANTLR start "rule__DatabaseSchema__Group__4"
    // InternalDBSchemaGen.g:1656:1: rule__DatabaseSchema__Group__4 : rule__DatabaseSchema__Group__4__Impl ;
    public final void rule__DatabaseSchema__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1660:1: ( rule__DatabaseSchema__Group__4__Impl )
            // InternalDBSchemaGen.g:1661:2: rule__DatabaseSchema__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseSchema__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__4"


    // $ANTLR start "rule__DatabaseSchema__Group__4__Impl"
    // InternalDBSchemaGen.g:1667:1: rule__DatabaseSchema__Group__4__Impl : ( ( rule__DatabaseSchema__PatternsAssignment_4 )* ) ;
    public final void rule__DatabaseSchema__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1671:1: ( ( ( rule__DatabaseSchema__PatternsAssignment_4 )* ) )
            // InternalDBSchemaGen.g:1672:1: ( ( rule__DatabaseSchema__PatternsAssignment_4 )* )
            {
            // InternalDBSchemaGen.g:1672:1: ( ( rule__DatabaseSchema__PatternsAssignment_4 )* )
            // InternalDBSchemaGen.g:1673:2: ( rule__DatabaseSchema__PatternsAssignment_4 )*
            {
             before(grammarAccess.getDatabaseSchemaAccess().getPatternsAssignment_4()); 
            // InternalDBSchemaGen.g:1674:2: ( rule__DatabaseSchema__PatternsAssignment_4 )*
            loop19:
            do {
                int alt19=2;
                int LA19_0 = input.LA(1);

                if ( (LA19_0==93) ) {
                    alt19=1;
                }


                switch (alt19) {
            	case 1 :
            	    // InternalDBSchemaGen.g:1674:3: rule__DatabaseSchema__PatternsAssignment_4
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__DatabaseSchema__PatternsAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop19;
                }
            } while (true);

             after(grammarAccess.getDatabaseSchemaAccess().getPatternsAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__Group__4__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__0"
    // InternalDBSchemaGen.g:1683:1: rule__DatabaseConfig__Group__0 : rule__DatabaseConfig__Group__0__Impl rule__DatabaseConfig__Group__1 ;
    public final void rule__DatabaseConfig__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1687:1: ( rule__DatabaseConfig__Group__0__Impl rule__DatabaseConfig__Group__1 )
            // InternalDBSchemaGen.g:1688:2: rule__DatabaseConfig__Group__0__Impl rule__DatabaseConfig__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__DatabaseConfig__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__0"


    // $ANTLR start "rule__DatabaseConfig__Group__0__Impl"
    // InternalDBSchemaGen.g:1695:1: rule__DatabaseConfig__Group__0__Impl : ( 'config' ) ;
    public final void rule__DatabaseConfig__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1699:1: ( ( 'config' ) )
            // InternalDBSchemaGen.g:1700:1: ( 'config' )
            {
            // InternalDBSchemaGen.g:1700:1: ( 'config' )
            // InternalDBSchemaGen.g:1701:2: 'config'
            {
             before(grammarAccess.getDatabaseConfigAccess().getConfigKeyword_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getConfigKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__0__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__1"
    // InternalDBSchemaGen.g:1710:1: rule__DatabaseConfig__Group__1 : rule__DatabaseConfig__Group__1__Impl rule__DatabaseConfig__Group__2 ;
    public final void rule__DatabaseConfig__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1714:1: ( rule__DatabaseConfig__Group__1__Impl rule__DatabaseConfig__Group__2 )
            // InternalDBSchemaGen.g:1715:2: rule__DatabaseConfig__Group__1__Impl rule__DatabaseConfig__Group__2
            {
            pushFollow(FOLLOW_8);
            rule__DatabaseConfig__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__1"


    // $ANTLR start "rule__DatabaseConfig__Group__1__Impl"
    // InternalDBSchemaGen.g:1722:1: rule__DatabaseConfig__Group__1__Impl : ( '{' ) ;
    public final void rule__DatabaseConfig__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1726:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:1727:1: ( '{' )
            {
            // InternalDBSchemaGen.g:1727:1: ( '{' )
            // InternalDBSchemaGen.g:1728:2: '{'
            {
             before(grammarAccess.getDatabaseConfigAccess().getLeftCurlyBracketKeyword_1()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getLeftCurlyBracketKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__1__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__2"
    // InternalDBSchemaGen.g:1737:1: rule__DatabaseConfig__Group__2 : rule__DatabaseConfig__Group__2__Impl rule__DatabaseConfig__Group__3 ;
    public final void rule__DatabaseConfig__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1741:1: ( rule__DatabaseConfig__Group__2__Impl rule__DatabaseConfig__Group__3 )
            // InternalDBSchemaGen.g:1742:2: rule__DatabaseConfig__Group__2__Impl rule__DatabaseConfig__Group__3
            {
            pushFollow(FOLLOW_9);
            rule__DatabaseConfig__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__2"


    // $ANTLR start "rule__DatabaseConfig__Group__2__Impl"
    // InternalDBSchemaGen.g:1749:1: rule__DatabaseConfig__Group__2__Impl : ( 'target' ) ;
    public final void rule__DatabaseConfig__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1753:1: ( ( 'target' ) )
            // InternalDBSchemaGen.g:1754:1: ( 'target' )
            {
            // InternalDBSchemaGen.g:1754:1: ( 'target' )
            // InternalDBSchemaGen.g:1755:2: 'target'
            {
             before(grammarAccess.getDatabaseConfigAccess().getTargetKeyword_2()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getTargetKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__2__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__3"
    // InternalDBSchemaGen.g:1764:1: rule__DatabaseConfig__Group__3 : rule__DatabaseConfig__Group__3__Impl rule__DatabaseConfig__Group__4 ;
    public final void rule__DatabaseConfig__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1768:1: ( rule__DatabaseConfig__Group__3__Impl rule__DatabaseConfig__Group__4 )
            // InternalDBSchemaGen.g:1769:2: rule__DatabaseConfig__Group__3__Impl rule__DatabaseConfig__Group__4
            {
            pushFollow(FOLLOW_10);
            rule__DatabaseConfig__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__3"


    // $ANTLR start "rule__DatabaseConfig__Group__3__Impl"
    // InternalDBSchemaGen.g:1776:1: rule__DatabaseConfig__Group__3__Impl : ( ( rule__DatabaseConfig__TargetAssignment_3 ) ) ;
    public final void rule__DatabaseConfig__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1780:1: ( ( ( rule__DatabaseConfig__TargetAssignment_3 ) ) )
            // InternalDBSchemaGen.g:1781:1: ( ( rule__DatabaseConfig__TargetAssignment_3 ) )
            {
            // InternalDBSchemaGen.g:1781:1: ( ( rule__DatabaseConfig__TargetAssignment_3 ) )
            // InternalDBSchemaGen.g:1782:2: ( rule__DatabaseConfig__TargetAssignment_3 )
            {
             before(grammarAccess.getDatabaseConfigAccess().getTargetAssignment_3()); 
            // InternalDBSchemaGen.g:1783:2: ( rule__DatabaseConfig__TargetAssignment_3 )
            // InternalDBSchemaGen.g:1783:3: rule__DatabaseConfig__TargetAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__TargetAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseConfigAccess().getTargetAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__3__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__4"
    // InternalDBSchemaGen.g:1791:1: rule__DatabaseConfig__Group__4 : rule__DatabaseConfig__Group__4__Impl rule__DatabaseConfig__Group__5 ;
    public final void rule__DatabaseConfig__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1795:1: ( rule__DatabaseConfig__Group__4__Impl rule__DatabaseConfig__Group__5 )
            // InternalDBSchemaGen.g:1796:2: rule__DatabaseConfig__Group__4__Impl rule__DatabaseConfig__Group__5
            {
            pushFollow(FOLLOW_10);
            rule__DatabaseConfig__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__4"


    // $ANTLR start "rule__DatabaseConfig__Group__4__Impl"
    // InternalDBSchemaGen.g:1803:1: rule__DatabaseConfig__Group__4__Impl : ( ( rule__DatabaseConfig__Group_4__0 )? ) ;
    public final void rule__DatabaseConfig__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1807:1: ( ( ( rule__DatabaseConfig__Group_4__0 )? ) )
            // InternalDBSchemaGen.g:1808:1: ( ( rule__DatabaseConfig__Group_4__0 )? )
            {
            // InternalDBSchemaGen.g:1808:1: ( ( rule__DatabaseConfig__Group_4__0 )? )
            // InternalDBSchemaGen.g:1809:2: ( rule__DatabaseConfig__Group_4__0 )?
            {
             before(grammarAccess.getDatabaseConfigAccess().getGroup_4()); 
            // InternalDBSchemaGen.g:1810:2: ( rule__DatabaseConfig__Group_4__0 )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==43) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalDBSchemaGen.g:1810:3: rule__DatabaseConfig__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__DatabaseConfig__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDatabaseConfigAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__4__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__5"
    // InternalDBSchemaGen.g:1818:1: rule__DatabaseConfig__Group__5 : rule__DatabaseConfig__Group__5__Impl rule__DatabaseConfig__Group__6 ;
    public final void rule__DatabaseConfig__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1822:1: ( rule__DatabaseConfig__Group__5__Impl rule__DatabaseConfig__Group__6 )
            // InternalDBSchemaGen.g:1823:2: rule__DatabaseConfig__Group__5__Impl rule__DatabaseConfig__Group__6
            {
            pushFollow(FOLLOW_10);
            rule__DatabaseConfig__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__5"


    // $ANTLR start "rule__DatabaseConfig__Group__5__Impl"
    // InternalDBSchemaGen.g:1830:1: rule__DatabaseConfig__Group__5__Impl : ( ( rule__DatabaseConfig__Group_5__0 )? ) ;
    public final void rule__DatabaseConfig__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1834:1: ( ( ( rule__DatabaseConfig__Group_5__0 )? ) )
            // InternalDBSchemaGen.g:1835:1: ( ( rule__DatabaseConfig__Group_5__0 )? )
            {
            // InternalDBSchemaGen.g:1835:1: ( ( rule__DatabaseConfig__Group_5__0 )? )
            // InternalDBSchemaGen.g:1836:2: ( rule__DatabaseConfig__Group_5__0 )?
            {
             before(grammarAccess.getDatabaseConfigAccess().getGroup_5()); 
            // InternalDBSchemaGen.g:1837:2: ( rule__DatabaseConfig__Group_5__0 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==44) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalDBSchemaGen.g:1837:3: rule__DatabaseConfig__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__DatabaseConfig__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDatabaseConfigAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__5__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__6"
    // InternalDBSchemaGen.g:1845:1: rule__DatabaseConfig__Group__6 : rule__DatabaseConfig__Group__6__Impl rule__DatabaseConfig__Group__7 ;
    public final void rule__DatabaseConfig__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1849:1: ( rule__DatabaseConfig__Group__6__Impl rule__DatabaseConfig__Group__7 )
            // InternalDBSchemaGen.g:1850:2: rule__DatabaseConfig__Group__6__Impl rule__DatabaseConfig__Group__7
            {
            pushFollow(FOLLOW_7);
            rule__DatabaseConfig__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__6"


    // $ANTLR start "rule__DatabaseConfig__Group__6__Impl"
    // InternalDBSchemaGen.g:1857:1: rule__DatabaseConfig__Group__6__Impl : ( 'database' ) ;
    public final void rule__DatabaseConfig__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1861:1: ( ( 'database' ) )
            // InternalDBSchemaGen.g:1862:1: ( 'database' )
            {
            // InternalDBSchemaGen.g:1862:1: ( 'database' )
            // InternalDBSchemaGen.g:1863:2: 'database'
            {
             before(grammarAccess.getDatabaseConfigAccess().getDatabaseKeyword_6()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getDatabaseKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__6__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__7"
    // InternalDBSchemaGen.g:1872:1: rule__DatabaseConfig__Group__7 : rule__DatabaseConfig__Group__7__Impl rule__DatabaseConfig__Group__8 ;
    public final void rule__DatabaseConfig__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1876:1: ( rule__DatabaseConfig__Group__7__Impl rule__DatabaseConfig__Group__8 )
            // InternalDBSchemaGen.g:1877:2: rule__DatabaseConfig__Group__7__Impl rule__DatabaseConfig__Group__8
            {
            pushFollow(FOLLOW_11);
            rule__DatabaseConfig__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__7"


    // $ANTLR start "rule__DatabaseConfig__Group__7__Impl"
    // InternalDBSchemaGen.g:1884:1: rule__DatabaseConfig__Group__7__Impl : ( ( rule__DatabaseConfig__DatabaseAssignment_7 ) ) ;
    public final void rule__DatabaseConfig__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1888:1: ( ( ( rule__DatabaseConfig__DatabaseAssignment_7 ) ) )
            // InternalDBSchemaGen.g:1889:1: ( ( rule__DatabaseConfig__DatabaseAssignment_7 ) )
            {
            // InternalDBSchemaGen.g:1889:1: ( ( rule__DatabaseConfig__DatabaseAssignment_7 ) )
            // InternalDBSchemaGen.g:1890:2: ( rule__DatabaseConfig__DatabaseAssignment_7 )
            {
             before(grammarAccess.getDatabaseConfigAccess().getDatabaseAssignment_7()); 
            // InternalDBSchemaGen.g:1891:2: ( rule__DatabaseConfig__DatabaseAssignment_7 )
            // InternalDBSchemaGen.g:1891:3: rule__DatabaseConfig__DatabaseAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__DatabaseAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseConfigAccess().getDatabaseAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__7__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group__8"
    // InternalDBSchemaGen.g:1899:1: rule__DatabaseConfig__Group__8 : rule__DatabaseConfig__Group__8__Impl ;
    public final void rule__DatabaseConfig__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1903:1: ( rule__DatabaseConfig__Group__8__Impl )
            // InternalDBSchemaGen.g:1904:2: rule__DatabaseConfig__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__8"


    // $ANTLR start "rule__DatabaseConfig__Group__8__Impl"
    // InternalDBSchemaGen.g:1910:1: rule__DatabaseConfig__Group__8__Impl : ( '}' ) ;
    public final void rule__DatabaseConfig__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1914:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:1915:1: ( '}' )
            {
            // InternalDBSchemaGen.g:1915:1: ( '}' )
            // InternalDBSchemaGen.g:1916:2: '}'
            {
             before(grammarAccess.getDatabaseConfigAccess().getRightCurlyBracketKeyword_8()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getRightCurlyBracketKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group__8__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group_4__0"
    // InternalDBSchemaGen.g:1926:1: rule__DatabaseConfig__Group_4__0 : rule__DatabaseConfig__Group_4__0__Impl rule__DatabaseConfig__Group_4__1 ;
    public final void rule__DatabaseConfig__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1930:1: ( rule__DatabaseConfig__Group_4__0__Impl rule__DatabaseConfig__Group_4__1 )
            // InternalDBSchemaGen.g:1931:2: rule__DatabaseConfig__Group_4__0__Impl rule__DatabaseConfig__Group_4__1
            {
            pushFollow(FOLLOW_12);
            rule__DatabaseConfig__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_4__0"


    // $ANTLR start "rule__DatabaseConfig__Group_4__0__Impl"
    // InternalDBSchemaGen.g:1938:1: rule__DatabaseConfig__Group_4__0__Impl : ( 'charset' ) ;
    public final void rule__DatabaseConfig__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1942:1: ( ( 'charset' ) )
            // InternalDBSchemaGen.g:1943:1: ( 'charset' )
            {
            // InternalDBSchemaGen.g:1943:1: ( 'charset' )
            // InternalDBSchemaGen.g:1944:2: 'charset'
            {
             before(grammarAccess.getDatabaseConfigAccess().getCharsetKeyword_4_0()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getCharsetKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_4__0__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group_4__1"
    // InternalDBSchemaGen.g:1953:1: rule__DatabaseConfig__Group_4__1 : rule__DatabaseConfig__Group_4__1__Impl ;
    public final void rule__DatabaseConfig__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1957:1: ( rule__DatabaseConfig__Group_4__1__Impl )
            // InternalDBSchemaGen.g:1958:2: rule__DatabaseConfig__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_4__1"


    // $ANTLR start "rule__DatabaseConfig__Group_4__1__Impl"
    // InternalDBSchemaGen.g:1964:1: rule__DatabaseConfig__Group_4__1__Impl : ( ( rule__DatabaseConfig__CharsetAssignment_4_1 ) ) ;
    public final void rule__DatabaseConfig__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1968:1: ( ( ( rule__DatabaseConfig__CharsetAssignment_4_1 ) ) )
            // InternalDBSchemaGen.g:1969:1: ( ( rule__DatabaseConfig__CharsetAssignment_4_1 ) )
            {
            // InternalDBSchemaGen.g:1969:1: ( ( rule__DatabaseConfig__CharsetAssignment_4_1 ) )
            // InternalDBSchemaGen.g:1970:2: ( rule__DatabaseConfig__CharsetAssignment_4_1 )
            {
             before(grammarAccess.getDatabaseConfigAccess().getCharsetAssignment_4_1()); 
            // InternalDBSchemaGen.g:1971:2: ( rule__DatabaseConfig__CharsetAssignment_4_1 )
            // InternalDBSchemaGen.g:1971:3: rule__DatabaseConfig__CharsetAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__CharsetAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseConfigAccess().getCharsetAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_4__1__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group_5__0"
    // InternalDBSchemaGen.g:1980:1: rule__DatabaseConfig__Group_5__0 : rule__DatabaseConfig__Group_5__0__Impl rule__DatabaseConfig__Group_5__1 ;
    public final void rule__DatabaseConfig__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1984:1: ( rule__DatabaseConfig__Group_5__0__Impl rule__DatabaseConfig__Group_5__1 )
            // InternalDBSchemaGen.g:1985:2: rule__DatabaseConfig__Group_5__0__Impl rule__DatabaseConfig__Group_5__1
            {
            pushFollow(FOLLOW_12);
            rule__DatabaseConfig__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_5__0"


    // $ANTLR start "rule__DatabaseConfig__Group_5__0__Impl"
    // InternalDBSchemaGen.g:1992:1: rule__DatabaseConfig__Group_5__0__Impl : ( 'version' ) ;
    public final void rule__DatabaseConfig__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:1996:1: ( ( 'version' ) )
            // InternalDBSchemaGen.g:1997:1: ( 'version' )
            {
            // InternalDBSchemaGen.g:1997:1: ( 'version' )
            // InternalDBSchemaGen.g:1998:2: 'version'
            {
             before(grammarAccess.getDatabaseConfigAccess().getVersionKeyword_5_0()); 
            match(input,44,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getVersionKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_5__0__Impl"


    // $ANTLR start "rule__DatabaseConfig__Group_5__1"
    // InternalDBSchemaGen.g:2007:1: rule__DatabaseConfig__Group_5__1 : rule__DatabaseConfig__Group_5__1__Impl ;
    public final void rule__DatabaseConfig__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2011:1: ( rule__DatabaseConfig__Group_5__1__Impl )
            // InternalDBSchemaGen.g:2012:2: rule__DatabaseConfig__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_5__1"


    // $ANTLR start "rule__DatabaseConfig__Group_5__1__Impl"
    // InternalDBSchemaGen.g:2018:1: rule__DatabaseConfig__Group_5__1__Impl : ( ( rule__DatabaseConfig__VersionAssignment_5_1 ) ) ;
    public final void rule__DatabaseConfig__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2022:1: ( ( ( rule__DatabaseConfig__VersionAssignment_5_1 ) ) )
            // InternalDBSchemaGen.g:2023:1: ( ( rule__DatabaseConfig__VersionAssignment_5_1 ) )
            {
            // InternalDBSchemaGen.g:2023:1: ( ( rule__DatabaseConfig__VersionAssignment_5_1 ) )
            // InternalDBSchemaGen.g:2024:2: ( rule__DatabaseConfig__VersionAssignment_5_1 )
            {
             before(grammarAccess.getDatabaseConfigAccess().getVersionAssignment_5_1()); 
            // InternalDBSchemaGen.g:2025:2: ( rule__DatabaseConfig__VersionAssignment_5_1 )
            // InternalDBSchemaGen.g:2025:3: rule__DatabaseConfig__VersionAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseConfig__VersionAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseConfigAccess().getVersionAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__Group_5__1__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__0"
    // InternalDBSchemaGen.g:2034:1: rule__DatabaseInfo__Group__0 : rule__DatabaseInfo__Group__0__Impl rule__DatabaseInfo__Group__1 ;
    public final void rule__DatabaseInfo__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2038:1: ( rule__DatabaseInfo__Group__0__Impl rule__DatabaseInfo__Group__1 )
            // InternalDBSchemaGen.g:2039:2: rule__DatabaseInfo__Group__0__Impl rule__DatabaseInfo__Group__1
            {
            pushFollow(FOLLOW_13);
            rule__DatabaseInfo__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__0"


    // $ANTLR start "rule__DatabaseInfo__Group__0__Impl"
    // InternalDBSchemaGen.g:2046:1: rule__DatabaseInfo__Group__0__Impl : ( '{' ) ;
    public final void rule__DatabaseInfo__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2050:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:2051:1: ( '{' )
            {
            // InternalDBSchemaGen.g:2051:1: ( '{' )
            // InternalDBSchemaGen.g:2052:2: '{'
            {
             before(grammarAccess.getDatabaseInfoAccess().getLeftCurlyBracketKeyword_0()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getLeftCurlyBracketKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__0__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__1"
    // InternalDBSchemaGen.g:2061:1: rule__DatabaseInfo__Group__1 : rule__DatabaseInfo__Group__1__Impl rule__DatabaseInfo__Group__2 ;
    public final void rule__DatabaseInfo__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2065:1: ( rule__DatabaseInfo__Group__1__Impl rule__DatabaseInfo__Group__2 )
            // InternalDBSchemaGen.g:2066:2: rule__DatabaseInfo__Group__1__Impl rule__DatabaseInfo__Group__2
            {
            pushFollow(FOLLOW_12);
            rule__DatabaseInfo__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__1"


    // $ANTLR start "rule__DatabaseInfo__Group__1__Impl"
    // InternalDBSchemaGen.g:2073:1: rule__DatabaseInfo__Group__1__Impl : ( 'dbname' ) ;
    public final void rule__DatabaseInfo__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2077:1: ( ( 'dbname' ) )
            // InternalDBSchemaGen.g:2078:1: ( 'dbname' )
            {
            // InternalDBSchemaGen.g:2078:1: ( 'dbname' )
            // InternalDBSchemaGen.g:2079:2: 'dbname'
            {
             before(grammarAccess.getDatabaseInfoAccess().getDbnameKeyword_1()); 
            match(input,45,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getDbnameKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__1__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__2"
    // InternalDBSchemaGen.g:2088:1: rule__DatabaseInfo__Group__2 : rule__DatabaseInfo__Group__2__Impl rule__DatabaseInfo__Group__3 ;
    public final void rule__DatabaseInfo__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2092:1: ( rule__DatabaseInfo__Group__2__Impl rule__DatabaseInfo__Group__3 )
            // InternalDBSchemaGen.g:2093:2: rule__DatabaseInfo__Group__2__Impl rule__DatabaseInfo__Group__3
            {
            pushFollow(FOLLOW_14);
            rule__DatabaseInfo__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__2"


    // $ANTLR start "rule__DatabaseInfo__Group__2__Impl"
    // InternalDBSchemaGen.g:2100:1: rule__DatabaseInfo__Group__2__Impl : ( ( rule__DatabaseInfo__NameAssignment_2 ) ) ;
    public final void rule__DatabaseInfo__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2104:1: ( ( ( rule__DatabaseInfo__NameAssignment_2 ) ) )
            // InternalDBSchemaGen.g:2105:1: ( ( rule__DatabaseInfo__NameAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:2105:1: ( ( rule__DatabaseInfo__NameAssignment_2 ) )
            // InternalDBSchemaGen.g:2106:2: ( rule__DatabaseInfo__NameAssignment_2 )
            {
             before(grammarAccess.getDatabaseInfoAccess().getNameAssignment_2()); 
            // InternalDBSchemaGen.g:2107:2: ( rule__DatabaseInfo__NameAssignment_2 )
            // InternalDBSchemaGen.g:2107:3: rule__DatabaseInfo__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseInfoAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__2__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__3"
    // InternalDBSchemaGen.g:2115:1: rule__DatabaseInfo__Group__3 : rule__DatabaseInfo__Group__3__Impl rule__DatabaseInfo__Group__4 ;
    public final void rule__DatabaseInfo__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2119:1: ( rule__DatabaseInfo__Group__3__Impl rule__DatabaseInfo__Group__4 )
            // InternalDBSchemaGen.g:2120:2: rule__DatabaseInfo__Group__3__Impl rule__DatabaseInfo__Group__4
            {
            pushFollow(FOLLOW_12);
            rule__DatabaseInfo__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__3"


    // $ANTLR start "rule__DatabaseInfo__Group__3__Impl"
    // InternalDBSchemaGen.g:2127:1: rule__DatabaseInfo__Group__3__Impl : ( 'host' ) ;
    public final void rule__DatabaseInfo__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2131:1: ( ( 'host' ) )
            // InternalDBSchemaGen.g:2132:1: ( 'host' )
            {
            // InternalDBSchemaGen.g:2132:1: ( 'host' )
            // InternalDBSchemaGen.g:2133:2: 'host'
            {
             before(grammarAccess.getDatabaseInfoAccess().getHostKeyword_3()); 
            match(input,46,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getHostKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__3__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__4"
    // InternalDBSchemaGen.g:2142:1: rule__DatabaseInfo__Group__4 : rule__DatabaseInfo__Group__4__Impl rule__DatabaseInfo__Group__5 ;
    public final void rule__DatabaseInfo__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2146:1: ( rule__DatabaseInfo__Group__4__Impl rule__DatabaseInfo__Group__5 )
            // InternalDBSchemaGen.g:2147:2: rule__DatabaseInfo__Group__4__Impl rule__DatabaseInfo__Group__5
            {
            pushFollow(FOLLOW_15);
            rule__DatabaseInfo__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__4"


    // $ANTLR start "rule__DatabaseInfo__Group__4__Impl"
    // InternalDBSchemaGen.g:2154:1: rule__DatabaseInfo__Group__4__Impl : ( ( rule__DatabaseInfo__HostAssignment_4 ) ) ;
    public final void rule__DatabaseInfo__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2158:1: ( ( ( rule__DatabaseInfo__HostAssignment_4 ) ) )
            // InternalDBSchemaGen.g:2159:1: ( ( rule__DatabaseInfo__HostAssignment_4 ) )
            {
            // InternalDBSchemaGen.g:2159:1: ( ( rule__DatabaseInfo__HostAssignment_4 ) )
            // InternalDBSchemaGen.g:2160:2: ( rule__DatabaseInfo__HostAssignment_4 )
            {
             before(grammarAccess.getDatabaseInfoAccess().getHostAssignment_4()); 
            // InternalDBSchemaGen.g:2161:2: ( rule__DatabaseInfo__HostAssignment_4 )
            // InternalDBSchemaGen.g:2161:3: rule__DatabaseInfo__HostAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__HostAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseInfoAccess().getHostAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__4__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__5"
    // InternalDBSchemaGen.g:2169:1: rule__DatabaseInfo__Group__5 : rule__DatabaseInfo__Group__5__Impl rule__DatabaseInfo__Group__6 ;
    public final void rule__DatabaseInfo__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2173:1: ( rule__DatabaseInfo__Group__5__Impl rule__DatabaseInfo__Group__6 )
            // InternalDBSchemaGen.g:2174:2: rule__DatabaseInfo__Group__5__Impl rule__DatabaseInfo__Group__6
            {
            pushFollow(FOLLOW_16);
            rule__DatabaseInfo__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__5"


    // $ANTLR start "rule__DatabaseInfo__Group__5__Impl"
    // InternalDBSchemaGen.g:2181:1: rule__DatabaseInfo__Group__5__Impl : ( 'port' ) ;
    public final void rule__DatabaseInfo__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2185:1: ( ( 'port' ) )
            // InternalDBSchemaGen.g:2186:1: ( 'port' )
            {
            // InternalDBSchemaGen.g:2186:1: ( 'port' )
            // InternalDBSchemaGen.g:2187:2: 'port'
            {
             before(grammarAccess.getDatabaseInfoAccess().getPortKeyword_5()); 
            match(input,47,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getPortKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__5__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__6"
    // InternalDBSchemaGen.g:2196:1: rule__DatabaseInfo__Group__6 : rule__DatabaseInfo__Group__6__Impl rule__DatabaseInfo__Group__7 ;
    public final void rule__DatabaseInfo__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2200:1: ( rule__DatabaseInfo__Group__6__Impl rule__DatabaseInfo__Group__7 )
            // InternalDBSchemaGen.g:2201:2: rule__DatabaseInfo__Group__6__Impl rule__DatabaseInfo__Group__7
            {
            pushFollow(FOLLOW_17);
            rule__DatabaseInfo__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__6"


    // $ANTLR start "rule__DatabaseInfo__Group__6__Impl"
    // InternalDBSchemaGen.g:2208:1: rule__DatabaseInfo__Group__6__Impl : ( ( rule__DatabaseInfo__PortAssignment_6 ) ) ;
    public final void rule__DatabaseInfo__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2212:1: ( ( ( rule__DatabaseInfo__PortAssignment_6 ) ) )
            // InternalDBSchemaGen.g:2213:1: ( ( rule__DatabaseInfo__PortAssignment_6 ) )
            {
            // InternalDBSchemaGen.g:2213:1: ( ( rule__DatabaseInfo__PortAssignment_6 ) )
            // InternalDBSchemaGen.g:2214:2: ( rule__DatabaseInfo__PortAssignment_6 )
            {
             before(grammarAccess.getDatabaseInfoAccess().getPortAssignment_6()); 
            // InternalDBSchemaGen.g:2215:2: ( rule__DatabaseInfo__PortAssignment_6 )
            // InternalDBSchemaGen.g:2215:3: rule__DatabaseInfo__PortAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__PortAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseInfoAccess().getPortAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__6__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__7"
    // InternalDBSchemaGen.g:2223:1: rule__DatabaseInfo__Group__7 : rule__DatabaseInfo__Group__7__Impl rule__DatabaseInfo__Group__8 ;
    public final void rule__DatabaseInfo__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2227:1: ( rule__DatabaseInfo__Group__7__Impl rule__DatabaseInfo__Group__8 )
            // InternalDBSchemaGen.g:2228:2: rule__DatabaseInfo__Group__7__Impl rule__DatabaseInfo__Group__8
            {
            pushFollow(FOLLOW_12);
            rule__DatabaseInfo__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__7"


    // $ANTLR start "rule__DatabaseInfo__Group__7__Impl"
    // InternalDBSchemaGen.g:2235:1: rule__DatabaseInfo__Group__7__Impl : ( 'dbusername' ) ;
    public final void rule__DatabaseInfo__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2239:1: ( ( 'dbusername' ) )
            // InternalDBSchemaGen.g:2240:1: ( 'dbusername' )
            {
            // InternalDBSchemaGen.g:2240:1: ( 'dbusername' )
            // InternalDBSchemaGen.g:2241:2: 'dbusername'
            {
             before(grammarAccess.getDatabaseInfoAccess().getDbusernameKeyword_7()); 
            match(input,48,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getDbusernameKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__7__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__8"
    // InternalDBSchemaGen.g:2250:1: rule__DatabaseInfo__Group__8 : rule__DatabaseInfo__Group__8__Impl rule__DatabaseInfo__Group__9 ;
    public final void rule__DatabaseInfo__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2254:1: ( rule__DatabaseInfo__Group__8__Impl rule__DatabaseInfo__Group__9 )
            // InternalDBSchemaGen.g:2255:2: rule__DatabaseInfo__Group__8__Impl rule__DatabaseInfo__Group__9
            {
            pushFollow(FOLLOW_18);
            rule__DatabaseInfo__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__8"


    // $ANTLR start "rule__DatabaseInfo__Group__8__Impl"
    // InternalDBSchemaGen.g:2262:1: rule__DatabaseInfo__Group__8__Impl : ( ( rule__DatabaseInfo__UsernameAssignment_8 ) ) ;
    public final void rule__DatabaseInfo__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2266:1: ( ( ( rule__DatabaseInfo__UsernameAssignment_8 ) ) )
            // InternalDBSchemaGen.g:2267:1: ( ( rule__DatabaseInfo__UsernameAssignment_8 ) )
            {
            // InternalDBSchemaGen.g:2267:1: ( ( rule__DatabaseInfo__UsernameAssignment_8 ) )
            // InternalDBSchemaGen.g:2268:2: ( rule__DatabaseInfo__UsernameAssignment_8 )
            {
             before(grammarAccess.getDatabaseInfoAccess().getUsernameAssignment_8()); 
            // InternalDBSchemaGen.g:2269:2: ( rule__DatabaseInfo__UsernameAssignment_8 )
            // InternalDBSchemaGen.g:2269:3: rule__DatabaseInfo__UsernameAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__UsernameAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseInfoAccess().getUsernameAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__8__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__9"
    // InternalDBSchemaGen.g:2277:1: rule__DatabaseInfo__Group__9 : rule__DatabaseInfo__Group__9__Impl rule__DatabaseInfo__Group__10 ;
    public final void rule__DatabaseInfo__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2281:1: ( rule__DatabaseInfo__Group__9__Impl rule__DatabaseInfo__Group__10 )
            // InternalDBSchemaGen.g:2282:2: rule__DatabaseInfo__Group__9__Impl rule__DatabaseInfo__Group__10
            {
            pushFollow(FOLLOW_12);
            rule__DatabaseInfo__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__9"


    // $ANTLR start "rule__DatabaseInfo__Group__9__Impl"
    // InternalDBSchemaGen.g:2289:1: rule__DatabaseInfo__Group__9__Impl : ( 'dbpassword' ) ;
    public final void rule__DatabaseInfo__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2293:1: ( ( 'dbpassword' ) )
            // InternalDBSchemaGen.g:2294:1: ( 'dbpassword' )
            {
            // InternalDBSchemaGen.g:2294:1: ( 'dbpassword' )
            // InternalDBSchemaGen.g:2295:2: 'dbpassword'
            {
             before(grammarAccess.getDatabaseInfoAccess().getDbpasswordKeyword_9()); 
            match(input,49,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getDbpasswordKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__9__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__10"
    // InternalDBSchemaGen.g:2304:1: rule__DatabaseInfo__Group__10 : rule__DatabaseInfo__Group__10__Impl rule__DatabaseInfo__Group__11 ;
    public final void rule__DatabaseInfo__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2308:1: ( rule__DatabaseInfo__Group__10__Impl rule__DatabaseInfo__Group__11 )
            // InternalDBSchemaGen.g:2309:2: rule__DatabaseInfo__Group__10__Impl rule__DatabaseInfo__Group__11
            {
            pushFollow(FOLLOW_11);
            rule__DatabaseInfo__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__10"


    // $ANTLR start "rule__DatabaseInfo__Group__10__Impl"
    // InternalDBSchemaGen.g:2316:1: rule__DatabaseInfo__Group__10__Impl : ( ( rule__DatabaseInfo__PasswordAssignment_10 ) ) ;
    public final void rule__DatabaseInfo__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2320:1: ( ( ( rule__DatabaseInfo__PasswordAssignment_10 ) ) )
            // InternalDBSchemaGen.g:2321:1: ( ( rule__DatabaseInfo__PasswordAssignment_10 ) )
            {
            // InternalDBSchemaGen.g:2321:1: ( ( rule__DatabaseInfo__PasswordAssignment_10 ) )
            // InternalDBSchemaGen.g:2322:2: ( rule__DatabaseInfo__PasswordAssignment_10 )
            {
             before(grammarAccess.getDatabaseInfoAccess().getPasswordAssignment_10()); 
            // InternalDBSchemaGen.g:2323:2: ( rule__DatabaseInfo__PasswordAssignment_10 )
            // InternalDBSchemaGen.g:2323:3: rule__DatabaseInfo__PasswordAssignment_10
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__PasswordAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getDatabaseInfoAccess().getPasswordAssignment_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__10__Impl"


    // $ANTLR start "rule__DatabaseInfo__Group__11"
    // InternalDBSchemaGen.g:2331:1: rule__DatabaseInfo__Group__11 : rule__DatabaseInfo__Group__11__Impl ;
    public final void rule__DatabaseInfo__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2335:1: ( rule__DatabaseInfo__Group__11__Impl )
            // InternalDBSchemaGen.g:2336:2: rule__DatabaseInfo__Group__11__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DatabaseInfo__Group__11__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__11"


    // $ANTLR start "rule__DatabaseInfo__Group__11__Impl"
    // InternalDBSchemaGen.g:2342:1: rule__DatabaseInfo__Group__11__Impl : ( '}' ) ;
    public final void rule__DatabaseInfo__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2346:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:2347:1: ( '}' )
            {
            // InternalDBSchemaGen.g:2347:1: ( '}' )
            // InternalDBSchemaGen.g:2348:2: '}'
            {
             before(grammarAccess.getDatabaseInfoAccess().getRightCurlyBracketKeyword_11()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getRightCurlyBracketKeyword_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__Group__11__Impl"


    // $ANTLR start "rule__Table__Group__0"
    // InternalDBSchemaGen.g:2358:1: rule__Table__Group__0 : rule__Table__Group__0__Impl rule__Table__Group__1 ;
    public final void rule__Table__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2362:1: ( rule__Table__Group__0__Impl rule__Table__Group__1 )
            // InternalDBSchemaGen.g:2363:2: rule__Table__Group__0__Impl rule__Table__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Table__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Table__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__0"


    // $ANTLR start "rule__Table__Group__0__Impl"
    // InternalDBSchemaGen.g:2370:1: rule__Table__Group__0__Impl : ( 'table' ) ;
    public final void rule__Table__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2374:1: ( ( 'table' ) )
            // InternalDBSchemaGen.g:2375:1: ( 'table' )
            {
            // InternalDBSchemaGen.g:2375:1: ( 'table' )
            // InternalDBSchemaGen.g:2376:2: 'table'
            {
             before(grammarAccess.getTableAccess().getTableKeyword_0()); 
            match(input,50,FOLLOW_2); 
             after(grammarAccess.getTableAccess().getTableKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__0__Impl"


    // $ANTLR start "rule__Table__Group__1"
    // InternalDBSchemaGen.g:2385:1: rule__Table__Group__1 : rule__Table__Group__1__Impl rule__Table__Group__2 ;
    public final void rule__Table__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2389:1: ( rule__Table__Group__1__Impl rule__Table__Group__2 )
            // InternalDBSchemaGen.g:2390:2: rule__Table__Group__1__Impl rule__Table__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__Table__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Table__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__1"


    // $ANTLR start "rule__Table__Group__1__Impl"
    // InternalDBSchemaGen.g:2397:1: rule__Table__Group__1__Impl : ( ( rule__Table__NameAssignment_1 ) ) ;
    public final void rule__Table__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2401:1: ( ( ( rule__Table__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:2402:1: ( ( rule__Table__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:2402:1: ( ( rule__Table__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:2403:2: ( rule__Table__NameAssignment_1 )
            {
             before(grammarAccess.getTableAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:2404:2: ( rule__Table__NameAssignment_1 )
            // InternalDBSchemaGen.g:2404:3: rule__Table__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Table__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTableAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__1__Impl"


    // $ANTLR start "rule__Table__Group__2"
    // InternalDBSchemaGen.g:2412:1: rule__Table__Group__2 : rule__Table__Group__2__Impl rule__Table__Group__3 ;
    public final void rule__Table__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2416:1: ( rule__Table__Group__2__Impl rule__Table__Group__3 )
            // InternalDBSchemaGen.g:2417:2: rule__Table__Group__2__Impl rule__Table__Group__3
            {
            pushFollow(FOLLOW_19);
            rule__Table__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Table__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__2"


    // $ANTLR start "rule__Table__Group__2__Impl"
    // InternalDBSchemaGen.g:2424:1: rule__Table__Group__2__Impl : ( '{' ) ;
    public final void rule__Table__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2428:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:2429:1: ( '{' )
            {
            // InternalDBSchemaGen.g:2429:1: ( '{' )
            // InternalDBSchemaGen.g:2430:2: '{'
            {
             before(grammarAccess.getTableAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getTableAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__2__Impl"


    // $ANTLR start "rule__Table__Group__3"
    // InternalDBSchemaGen.g:2439:1: rule__Table__Group__3 : rule__Table__Group__3__Impl rule__Table__Group__4 ;
    public final void rule__Table__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2443:1: ( rule__Table__Group__3__Impl rule__Table__Group__4 )
            // InternalDBSchemaGen.g:2444:2: rule__Table__Group__3__Impl rule__Table__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__Table__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Table__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__3"


    // $ANTLR start "rule__Table__Group__3__Impl"
    // InternalDBSchemaGen.g:2451:1: rule__Table__Group__3__Impl : ( ( rule__Table__ColumnsAssignment_3 )* ) ;
    public final void rule__Table__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2455:1: ( ( ( rule__Table__ColumnsAssignment_3 )* ) )
            // InternalDBSchemaGen.g:2456:1: ( ( rule__Table__ColumnsAssignment_3 )* )
            {
            // InternalDBSchemaGen.g:2456:1: ( ( rule__Table__ColumnsAssignment_3 )* )
            // InternalDBSchemaGen.g:2457:2: ( rule__Table__ColumnsAssignment_3 )*
            {
             before(grammarAccess.getTableAccess().getColumnsAssignment_3()); 
            // InternalDBSchemaGen.g:2458:2: ( rule__Table__ColumnsAssignment_3 )*
            loop22:
            do {
                int alt22=2;
                int LA22_0 = input.LA(1);

                if ( (LA22_0==RULE_ID) ) {
                    alt22=1;
                }


                switch (alt22) {
            	case 1 :
            	    // InternalDBSchemaGen.g:2458:3: rule__Table__ColumnsAssignment_3
            	    {
            	    pushFollow(FOLLOW_20);
            	    rule__Table__ColumnsAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop22;
                }
            } while (true);

             after(grammarAccess.getTableAccess().getColumnsAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__3__Impl"


    // $ANTLR start "rule__Table__Group__4"
    // InternalDBSchemaGen.g:2466:1: rule__Table__Group__4 : rule__Table__Group__4__Impl rule__Table__Group__5 ;
    public final void rule__Table__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2470:1: ( rule__Table__Group__4__Impl rule__Table__Group__5 )
            // InternalDBSchemaGen.g:2471:2: rule__Table__Group__4__Impl rule__Table__Group__5
            {
            pushFollow(FOLLOW_19);
            rule__Table__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Table__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__4"


    // $ANTLR start "rule__Table__Group__4__Impl"
    // InternalDBSchemaGen.g:2478:1: rule__Table__Group__4__Impl : ( ( rule__Table__AuditAssignment_4 )? ) ;
    public final void rule__Table__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2482:1: ( ( ( rule__Table__AuditAssignment_4 )? ) )
            // InternalDBSchemaGen.g:2483:1: ( ( rule__Table__AuditAssignment_4 )? )
            {
            // InternalDBSchemaGen.g:2483:1: ( ( rule__Table__AuditAssignment_4 )? )
            // InternalDBSchemaGen.g:2484:2: ( rule__Table__AuditAssignment_4 )?
            {
             before(grammarAccess.getTableAccess().getAuditAssignment_4()); 
            // InternalDBSchemaGen.g:2485:2: ( rule__Table__AuditAssignment_4 )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==51) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalDBSchemaGen.g:2485:3: rule__Table__AuditAssignment_4
                    {
                    pushFollow(FOLLOW_2);
                    rule__Table__AuditAssignment_4();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTableAccess().getAuditAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__4__Impl"


    // $ANTLR start "rule__Table__Group__5"
    // InternalDBSchemaGen.g:2493:1: rule__Table__Group__5 : rule__Table__Group__5__Impl rule__Table__Group__6 ;
    public final void rule__Table__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2497:1: ( rule__Table__Group__5__Impl rule__Table__Group__6 )
            // InternalDBSchemaGen.g:2498:2: rule__Table__Group__5__Impl rule__Table__Group__6
            {
            pushFollow(FOLLOW_19);
            rule__Table__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Table__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__5"


    // $ANTLR start "rule__Table__Group__5__Impl"
    // InternalDBSchemaGen.g:2505:1: rule__Table__Group__5__Impl : ( ( rule__Table__ConstraintsAssignment_5 )* ) ;
    public final void rule__Table__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2509:1: ( ( ( rule__Table__ConstraintsAssignment_5 )* ) )
            // InternalDBSchemaGen.g:2510:1: ( ( rule__Table__ConstraintsAssignment_5 )* )
            {
            // InternalDBSchemaGen.g:2510:1: ( ( rule__Table__ConstraintsAssignment_5 )* )
            // InternalDBSchemaGen.g:2511:2: ( rule__Table__ConstraintsAssignment_5 )*
            {
             before(grammarAccess.getTableAccess().getConstraintsAssignment_5()); 
            // InternalDBSchemaGen.g:2512:2: ( rule__Table__ConstraintsAssignment_5 )*
            loop24:
            do {
                int alt24=2;
                int LA24_0 = input.LA(1);

                if ( ((LA24_0>=57 && LA24_0<=58)||LA24_0==62) ) {
                    alt24=1;
                }


                switch (alt24) {
            	case 1 :
            	    // InternalDBSchemaGen.g:2512:3: rule__Table__ConstraintsAssignment_5
            	    {
            	    pushFollow(FOLLOW_21);
            	    rule__Table__ConstraintsAssignment_5();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop24;
                }
            } while (true);

             after(grammarAccess.getTableAccess().getConstraintsAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__5__Impl"


    // $ANTLR start "rule__Table__Group__6"
    // InternalDBSchemaGen.g:2520:1: rule__Table__Group__6 : rule__Table__Group__6__Impl ;
    public final void rule__Table__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2524:1: ( rule__Table__Group__6__Impl )
            // InternalDBSchemaGen.g:2525:2: rule__Table__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Table__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__6"


    // $ANTLR start "rule__Table__Group__6__Impl"
    // InternalDBSchemaGen.g:2531:1: rule__Table__Group__6__Impl : ( '}' ) ;
    public final void rule__Table__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2535:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:2536:1: ( '}' )
            {
            // InternalDBSchemaGen.g:2536:1: ( '}' )
            // InternalDBSchemaGen.g:2537:2: '}'
            {
             before(grammarAccess.getTableAccess().getRightCurlyBracketKeyword_6()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getTableAccess().getRightCurlyBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__Group__6__Impl"


    // $ANTLR start "rule__AuditFeature__Group__0"
    // InternalDBSchemaGen.g:2547:1: rule__AuditFeature__Group__0 : rule__AuditFeature__Group__0__Impl rule__AuditFeature__Group__1 ;
    public final void rule__AuditFeature__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2551:1: ( rule__AuditFeature__Group__0__Impl rule__AuditFeature__Group__1 )
            // InternalDBSchemaGen.g:2552:2: rule__AuditFeature__Group__0__Impl rule__AuditFeature__Group__1
            {
            pushFollow(FOLLOW_22);
            rule__AuditFeature__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group__0"


    // $ANTLR start "rule__AuditFeature__Group__0__Impl"
    // InternalDBSchemaGen.g:2559:1: rule__AuditFeature__Group__0__Impl : ( 'enable_audit' ) ;
    public final void rule__AuditFeature__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2563:1: ( ( 'enable_audit' ) )
            // InternalDBSchemaGen.g:2564:1: ( 'enable_audit' )
            {
            // InternalDBSchemaGen.g:2564:1: ( 'enable_audit' )
            // InternalDBSchemaGen.g:2565:2: 'enable_audit'
            {
             before(grammarAccess.getAuditFeatureAccess().getEnable_auditKeyword_0()); 
            match(input,51,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getEnable_auditKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group__0__Impl"


    // $ANTLR start "rule__AuditFeature__Group__1"
    // InternalDBSchemaGen.g:2574:1: rule__AuditFeature__Group__1 : rule__AuditFeature__Group__1__Impl ;
    public final void rule__AuditFeature__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2578:1: ( rule__AuditFeature__Group__1__Impl )
            // InternalDBSchemaGen.g:2579:2: rule__AuditFeature__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group__1"


    // $ANTLR start "rule__AuditFeature__Group__1__Impl"
    // InternalDBSchemaGen.g:2585:1: rule__AuditFeature__Group__1__Impl : ( ( rule__AuditFeature__Group_1__0 )? ) ;
    public final void rule__AuditFeature__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2589:1: ( ( ( rule__AuditFeature__Group_1__0 )? ) )
            // InternalDBSchemaGen.g:2590:1: ( ( rule__AuditFeature__Group_1__0 )? )
            {
            // InternalDBSchemaGen.g:2590:1: ( ( rule__AuditFeature__Group_1__0 )? )
            // InternalDBSchemaGen.g:2591:2: ( rule__AuditFeature__Group_1__0 )?
            {
             before(grammarAccess.getAuditFeatureAccess().getGroup_1()); 
            // InternalDBSchemaGen.g:2592:2: ( rule__AuditFeature__Group_1__0 )?
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==52) ) {
                alt25=1;
            }
            switch (alt25) {
                case 1 :
                    // InternalDBSchemaGen.g:2592:3: rule__AuditFeature__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__AuditFeature__Group_1__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAuditFeatureAccess().getGroup_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group__1__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1__0"
    // InternalDBSchemaGen.g:2601:1: rule__AuditFeature__Group_1__0 : rule__AuditFeature__Group_1__0__Impl rule__AuditFeature__Group_1__1 ;
    public final void rule__AuditFeature__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2605:1: ( rule__AuditFeature__Group_1__0__Impl rule__AuditFeature__Group_1__1 )
            // InternalDBSchemaGen.g:2606:2: rule__AuditFeature__Group_1__0__Impl rule__AuditFeature__Group_1__1
            {
            pushFollow(FOLLOW_23);
            rule__AuditFeature__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__0"


    // $ANTLR start "rule__AuditFeature__Group_1__0__Impl"
    // InternalDBSchemaGen.g:2613:1: rule__AuditFeature__Group_1__0__Impl : ( 'track' ) ;
    public final void rule__AuditFeature__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2617:1: ( ( 'track' ) )
            // InternalDBSchemaGen.g:2618:1: ( 'track' )
            {
            // InternalDBSchemaGen.g:2618:1: ( 'track' )
            // InternalDBSchemaGen.g:2619:2: 'track'
            {
             before(grammarAccess.getAuditFeatureAccess().getTrackKeyword_1_0()); 
            match(input,52,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getTrackKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__0__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1__1"
    // InternalDBSchemaGen.g:2628:1: rule__AuditFeature__Group_1__1 : rule__AuditFeature__Group_1__1__Impl rule__AuditFeature__Group_1__2 ;
    public final void rule__AuditFeature__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2632:1: ( rule__AuditFeature__Group_1__1__Impl rule__AuditFeature__Group_1__2 )
            // InternalDBSchemaGen.g:2633:2: rule__AuditFeature__Group_1__1__Impl rule__AuditFeature__Group_1__2
            {
            pushFollow(FOLLOW_3);
            rule__AuditFeature__Group_1__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__1"


    // $ANTLR start "rule__AuditFeature__Group_1__1__Impl"
    // InternalDBSchemaGen.g:2640:1: rule__AuditFeature__Group_1__1__Impl : ( '(' ) ;
    public final void rule__AuditFeature__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2644:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:2645:1: ( '(' )
            {
            // InternalDBSchemaGen.g:2645:1: ( '(' )
            // InternalDBSchemaGen.g:2646:2: '('
            {
             before(grammarAccess.getAuditFeatureAccess().getLeftParenthesisKeyword_1_1()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getLeftParenthesisKeyword_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__1__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1__2"
    // InternalDBSchemaGen.g:2655:1: rule__AuditFeature__Group_1__2 : rule__AuditFeature__Group_1__2__Impl rule__AuditFeature__Group_1__3 ;
    public final void rule__AuditFeature__Group_1__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2659:1: ( rule__AuditFeature__Group_1__2__Impl rule__AuditFeature__Group_1__3 )
            // InternalDBSchemaGen.g:2660:2: rule__AuditFeature__Group_1__2__Impl rule__AuditFeature__Group_1__3
            {
            pushFollow(FOLLOW_24);
            rule__AuditFeature__Group_1__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__2"


    // $ANTLR start "rule__AuditFeature__Group_1__2__Impl"
    // InternalDBSchemaGen.g:2667:1: rule__AuditFeature__Group_1__2__Impl : ( ( rule__AuditFeature__ColumnsAssignment_1_2 ) ) ;
    public final void rule__AuditFeature__Group_1__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2671:1: ( ( ( rule__AuditFeature__ColumnsAssignment_1_2 ) ) )
            // InternalDBSchemaGen.g:2672:1: ( ( rule__AuditFeature__ColumnsAssignment_1_2 ) )
            {
            // InternalDBSchemaGen.g:2672:1: ( ( rule__AuditFeature__ColumnsAssignment_1_2 ) )
            // InternalDBSchemaGen.g:2673:2: ( rule__AuditFeature__ColumnsAssignment_1_2 )
            {
             before(grammarAccess.getAuditFeatureAccess().getColumnsAssignment_1_2()); 
            // InternalDBSchemaGen.g:2674:2: ( rule__AuditFeature__ColumnsAssignment_1_2 )
            // InternalDBSchemaGen.g:2674:3: rule__AuditFeature__ColumnsAssignment_1_2
            {
            pushFollow(FOLLOW_2);
            rule__AuditFeature__ColumnsAssignment_1_2();

            state._fsp--;


            }

             after(grammarAccess.getAuditFeatureAccess().getColumnsAssignment_1_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__2__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1__3"
    // InternalDBSchemaGen.g:2682:1: rule__AuditFeature__Group_1__3 : rule__AuditFeature__Group_1__3__Impl rule__AuditFeature__Group_1__4 ;
    public final void rule__AuditFeature__Group_1__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2686:1: ( rule__AuditFeature__Group_1__3__Impl rule__AuditFeature__Group_1__4 )
            // InternalDBSchemaGen.g:2687:2: rule__AuditFeature__Group_1__3__Impl rule__AuditFeature__Group_1__4
            {
            pushFollow(FOLLOW_24);
            rule__AuditFeature__Group_1__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__3"


    // $ANTLR start "rule__AuditFeature__Group_1__3__Impl"
    // InternalDBSchemaGen.g:2694:1: rule__AuditFeature__Group_1__3__Impl : ( ( rule__AuditFeature__Group_1_3__0 )* ) ;
    public final void rule__AuditFeature__Group_1__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2698:1: ( ( ( rule__AuditFeature__Group_1_3__0 )* ) )
            // InternalDBSchemaGen.g:2699:1: ( ( rule__AuditFeature__Group_1_3__0 )* )
            {
            // InternalDBSchemaGen.g:2699:1: ( ( rule__AuditFeature__Group_1_3__0 )* )
            // InternalDBSchemaGen.g:2700:2: ( rule__AuditFeature__Group_1_3__0 )*
            {
             before(grammarAccess.getAuditFeatureAccess().getGroup_1_3()); 
            // InternalDBSchemaGen.g:2701:2: ( rule__AuditFeature__Group_1_3__0 )*
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( (LA26_0==55) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalDBSchemaGen.g:2701:3: rule__AuditFeature__Group_1_3__0
            	    {
            	    pushFollow(FOLLOW_25);
            	    rule__AuditFeature__Group_1_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop26;
                }
            } while (true);

             after(grammarAccess.getAuditFeatureAccess().getGroup_1_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__3__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1__4"
    // InternalDBSchemaGen.g:2709:1: rule__AuditFeature__Group_1__4 : rule__AuditFeature__Group_1__4__Impl ;
    public final void rule__AuditFeature__Group_1__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2713:1: ( rule__AuditFeature__Group_1__4__Impl )
            // InternalDBSchemaGen.g:2714:2: rule__AuditFeature__Group_1__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__4"


    // $ANTLR start "rule__AuditFeature__Group_1__4__Impl"
    // InternalDBSchemaGen.g:2720:1: rule__AuditFeature__Group_1__4__Impl : ( ')' ) ;
    public final void rule__AuditFeature__Group_1__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2724:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:2725:1: ( ')' )
            {
            // InternalDBSchemaGen.g:2725:1: ( ')' )
            // InternalDBSchemaGen.g:2726:2: ')'
            {
             before(grammarAccess.getAuditFeatureAccess().getRightParenthesisKeyword_1_4()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getRightParenthesisKeyword_1_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1__4__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1_3__0"
    // InternalDBSchemaGen.g:2736:1: rule__AuditFeature__Group_1_3__0 : rule__AuditFeature__Group_1_3__0__Impl rule__AuditFeature__Group_1_3__1 ;
    public final void rule__AuditFeature__Group_1_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2740:1: ( rule__AuditFeature__Group_1_3__0__Impl rule__AuditFeature__Group_1_3__1 )
            // InternalDBSchemaGen.g:2741:2: rule__AuditFeature__Group_1_3__0__Impl rule__AuditFeature__Group_1_3__1
            {
            pushFollow(FOLLOW_3);
            rule__AuditFeature__Group_1_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1_3__0"


    // $ANTLR start "rule__AuditFeature__Group_1_3__0__Impl"
    // InternalDBSchemaGen.g:2748:1: rule__AuditFeature__Group_1_3__0__Impl : ( ',' ) ;
    public final void rule__AuditFeature__Group_1_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2752:1: ( ( ',' ) )
            // InternalDBSchemaGen.g:2753:1: ( ',' )
            {
            // InternalDBSchemaGen.g:2753:1: ( ',' )
            // InternalDBSchemaGen.g:2754:2: ','
            {
             before(grammarAccess.getAuditFeatureAccess().getCommaKeyword_1_3_0()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getCommaKeyword_1_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1_3__0__Impl"


    // $ANTLR start "rule__AuditFeature__Group_1_3__1"
    // InternalDBSchemaGen.g:2763:1: rule__AuditFeature__Group_1_3__1 : rule__AuditFeature__Group_1_3__1__Impl ;
    public final void rule__AuditFeature__Group_1_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2767:1: ( rule__AuditFeature__Group_1_3__1__Impl )
            // InternalDBSchemaGen.g:2768:2: rule__AuditFeature__Group_1_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AuditFeature__Group_1_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1_3__1"


    // $ANTLR start "rule__AuditFeature__Group_1_3__1__Impl"
    // InternalDBSchemaGen.g:2774:1: rule__AuditFeature__Group_1_3__1__Impl : ( ( rule__AuditFeature__ColumnsAssignment_1_3_1 ) ) ;
    public final void rule__AuditFeature__Group_1_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2778:1: ( ( ( rule__AuditFeature__ColumnsAssignment_1_3_1 ) ) )
            // InternalDBSchemaGen.g:2779:1: ( ( rule__AuditFeature__ColumnsAssignment_1_3_1 ) )
            {
            // InternalDBSchemaGen.g:2779:1: ( ( rule__AuditFeature__ColumnsAssignment_1_3_1 ) )
            // InternalDBSchemaGen.g:2780:2: ( rule__AuditFeature__ColumnsAssignment_1_3_1 )
            {
             before(grammarAccess.getAuditFeatureAccess().getColumnsAssignment_1_3_1()); 
            // InternalDBSchemaGen.g:2781:2: ( rule__AuditFeature__ColumnsAssignment_1_3_1 )
            // InternalDBSchemaGen.g:2781:3: rule__AuditFeature__ColumnsAssignment_1_3_1
            {
            pushFollow(FOLLOW_2);
            rule__AuditFeature__ColumnsAssignment_1_3_1();

            state._fsp--;


            }

             after(grammarAccess.getAuditFeatureAccess().getColumnsAssignment_1_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__Group_1_3__1__Impl"


    // $ANTLR start "rule__Column__Group__0"
    // InternalDBSchemaGen.g:2790:1: rule__Column__Group__0 : rule__Column__Group__0__Impl rule__Column__Group__1 ;
    public final void rule__Column__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2794:1: ( rule__Column__Group__0__Impl rule__Column__Group__1 )
            // InternalDBSchemaGen.g:2795:2: rule__Column__Group__0__Impl rule__Column__Group__1
            {
            pushFollow(FOLLOW_26);
            rule__Column__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Column__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__0"


    // $ANTLR start "rule__Column__Group__0__Impl"
    // InternalDBSchemaGen.g:2802:1: rule__Column__Group__0__Impl : ( ( rule__Column__NameAssignment_0 ) ) ;
    public final void rule__Column__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2806:1: ( ( ( rule__Column__NameAssignment_0 ) ) )
            // InternalDBSchemaGen.g:2807:1: ( ( rule__Column__NameAssignment_0 ) )
            {
            // InternalDBSchemaGen.g:2807:1: ( ( rule__Column__NameAssignment_0 ) )
            // InternalDBSchemaGen.g:2808:2: ( rule__Column__NameAssignment_0 )
            {
             before(grammarAccess.getColumnAccess().getNameAssignment_0()); 
            // InternalDBSchemaGen.g:2809:2: ( rule__Column__NameAssignment_0 )
            // InternalDBSchemaGen.g:2809:3: rule__Column__NameAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__Column__NameAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getColumnAccess().getNameAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__0__Impl"


    // $ANTLR start "rule__Column__Group__1"
    // InternalDBSchemaGen.g:2817:1: rule__Column__Group__1 : rule__Column__Group__1__Impl rule__Column__Group__2 ;
    public final void rule__Column__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2821:1: ( rule__Column__Group__1__Impl rule__Column__Group__2 )
            // InternalDBSchemaGen.g:2822:2: rule__Column__Group__1__Impl rule__Column__Group__2
            {
            pushFollow(FOLLOW_27);
            rule__Column__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Column__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__1"


    // $ANTLR start "rule__Column__Group__1__Impl"
    // InternalDBSchemaGen.g:2829:1: rule__Column__Group__1__Impl : ( ':' ) ;
    public final void rule__Column__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2833:1: ( ( ':' ) )
            // InternalDBSchemaGen.g:2834:1: ( ':' )
            {
            // InternalDBSchemaGen.g:2834:1: ( ':' )
            // InternalDBSchemaGen.g:2835:2: ':'
            {
             before(grammarAccess.getColumnAccess().getColonKeyword_1()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getColumnAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__1__Impl"


    // $ANTLR start "rule__Column__Group__2"
    // InternalDBSchemaGen.g:2844:1: rule__Column__Group__2 : rule__Column__Group__2__Impl rule__Column__Group__3 ;
    public final void rule__Column__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2848:1: ( rule__Column__Group__2__Impl rule__Column__Group__3 )
            // InternalDBSchemaGen.g:2849:2: rule__Column__Group__2__Impl rule__Column__Group__3
            {
            pushFollow(FOLLOW_28);
            rule__Column__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Column__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__2"


    // $ANTLR start "rule__Column__Group__2__Impl"
    // InternalDBSchemaGen.g:2856:1: rule__Column__Group__2__Impl : ( ( rule__Column__TypeAssignment_2 ) ) ;
    public final void rule__Column__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2860:1: ( ( ( rule__Column__TypeAssignment_2 ) ) )
            // InternalDBSchemaGen.g:2861:1: ( ( rule__Column__TypeAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:2861:1: ( ( rule__Column__TypeAssignment_2 ) )
            // InternalDBSchemaGen.g:2862:2: ( rule__Column__TypeAssignment_2 )
            {
             before(grammarAccess.getColumnAccess().getTypeAssignment_2()); 
            // InternalDBSchemaGen.g:2863:2: ( rule__Column__TypeAssignment_2 )
            // InternalDBSchemaGen.g:2863:3: rule__Column__TypeAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Column__TypeAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getColumnAccess().getTypeAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__2__Impl"


    // $ANTLR start "rule__Column__Group__3"
    // InternalDBSchemaGen.g:2871:1: rule__Column__Group__3 : rule__Column__Group__3__Impl ;
    public final void rule__Column__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2875:1: ( rule__Column__Group__3__Impl )
            // InternalDBSchemaGen.g:2876:2: rule__Column__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Column__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__3"


    // $ANTLR start "rule__Column__Group__3__Impl"
    // InternalDBSchemaGen.g:2882:1: rule__Column__Group__3__Impl : ( ( rule__Column__ConstraintsAssignment_3 )* ) ;
    public final void rule__Column__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2886:1: ( ( ( rule__Column__ConstraintsAssignment_3 )* ) )
            // InternalDBSchemaGen.g:2887:1: ( ( rule__Column__ConstraintsAssignment_3 )* )
            {
            // InternalDBSchemaGen.g:2887:1: ( ( rule__Column__ConstraintsAssignment_3 )* )
            // InternalDBSchemaGen.g:2888:2: ( rule__Column__ConstraintsAssignment_3 )*
            {
             before(grammarAccess.getColumnAccess().getConstraintsAssignment_3()); 
            // InternalDBSchemaGen.g:2889:2: ( rule__Column__ConstraintsAssignment_3 )*
            loop27:
            do {
                int alt27=2;
                int LA27_0 = input.LA(1);

                if ( ((LA27_0>=98 && LA27_0<=100)) ) {
                    alt27=1;
                }


                switch (alt27) {
            	case 1 :
            	    // InternalDBSchemaGen.g:2889:3: rule__Column__ConstraintsAssignment_3
            	    {
            	    pushFollow(FOLLOW_29);
            	    rule__Column__ConstraintsAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop27;
                }
            } while (true);

             after(grammarAccess.getColumnAccess().getConstraintsAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__Group__3__Impl"


    // $ANTLR start "rule__SizedType__Group_0__0"
    // InternalDBSchemaGen.g:2898:1: rule__SizedType__Group_0__0 : rule__SizedType__Group_0__0__Impl rule__SizedType__Group_0__1 ;
    public final void rule__SizedType__Group_0__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2902:1: ( rule__SizedType__Group_0__0__Impl rule__SizedType__Group_0__1 )
            // InternalDBSchemaGen.g:2903:2: rule__SizedType__Group_0__0__Impl rule__SizedType__Group_0__1
            {
            pushFollow(FOLLOW_23);
            rule__SizedType__Group_0__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_0__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__0"


    // $ANTLR start "rule__SizedType__Group_0__0__Impl"
    // InternalDBSchemaGen.g:2910:1: rule__SizedType__Group_0__0__Impl : ( ( rule__SizedType__TypeAssignment_0_0 ) ) ;
    public final void rule__SizedType__Group_0__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2914:1: ( ( ( rule__SizedType__TypeAssignment_0_0 ) ) )
            // InternalDBSchemaGen.g:2915:1: ( ( rule__SizedType__TypeAssignment_0_0 ) )
            {
            // InternalDBSchemaGen.g:2915:1: ( ( rule__SizedType__TypeAssignment_0_0 ) )
            // InternalDBSchemaGen.g:2916:2: ( rule__SizedType__TypeAssignment_0_0 )
            {
             before(grammarAccess.getSizedTypeAccess().getTypeAssignment_0_0()); 
            // InternalDBSchemaGen.g:2917:2: ( rule__SizedType__TypeAssignment_0_0 )
            // InternalDBSchemaGen.g:2917:3: rule__SizedType__TypeAssignment_0_0
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__TypeAssignment_0_0();

            state._fsp--;


            }

             after(grammarAccess.getSizedTypeAccess().getTypeAssignment_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__0__Impl"


    // $ANTLR start "rule__SizedType__Group_0__1"
    // InternalDBSchemaGen.g:2925:1: rule__SizedType__Group_0__1 : rule__SizedType__Group_0__1__Impl rule__SizedType__Group_0__2 ;
    public final void rule__SizedType__Group_0__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2929:1: ( rule__SizedType__Group_0__1__Impl rule__SizedType__Group_0__2 )
            // InternalDBSchemaGen.g:2930:2: rule__SizedType__Group_0__1__Impl rule__SizedType__Group_0__2
            {
            pushFollow(FOLLOW_16);
            rule__SizedType__Group_0__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_0__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__1"


    // $ANTLR start "rule__SizedType__Group_0__1__Impl"
    // InternalDBSchemaGen.g:2937:1: rule__SizedType__Group_0__1__Impl : ( '(' ) ;
    public final void rule__SizedType__Group_0__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2941:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:2942:1: ( '(' )
            {
            // InternalDBSchemaGen.g:2942:1: ( '(' )
            // InternalDBSchemaGen.g:2943:2: '('
            {
             before(grammarAccess.getSizedTypeAccess().getLeftParenthesisKeyword_0_1()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getLeftParenthesisKeyword_0_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__1__Impl"


    // $ANTLR start "rule__SizedType__Group_0__2"
    // InternalDBSchemaGen.g:2952:1: rule__SizedType__Group_0__2 : rule__SizedType__Group_0__2__Impl rule__SizedType__Group_0__3 ;
    public final void rule__SizedType__Group_0__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2956:1: ( rule__SizedType__Group_0__2__Impl rule__SizedType__Group_0__3 )
            // InternalDBSchemaGen.g:2957:2: rule__SizedType__Group_0__2__Impl rule__SizedType__Group_0__3
            {
            pushFollow(FOLLOW_30);
            rule__SizedType__Group_0__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_0__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__2"


    // $ANTLR start "rule__SizedType__Group_0__2__Impl"
    // InternalDBSchemaGen.g:2964:1: rule__SizedType__Group_0__2__Impl : ( ( rule__SizedType__SizeAssignment_0_2 ) ) ;
    public final void rule__SizedType__Group_0__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2968:1: ( ( ( rule__SizedType__SizeAssignment_0_2 ) ) )
            // InternalDBSchemaGen.g:2969:1: ( ( rule__SizedType__SizeAssignment_0_2 ) )
            {
            // InternalDBSchemaGen.g:2969:1: ( ( rule__SizedType__SizeAssignment_0_2 ) )
            // InternalDBSchemaGen.g:2970:2: ( rule__SizedType__SizeAssignment_0_2 )
            {
             before(grammarAccess.getSizedTypeAccess().getSizeAssignment_0_2()); 
            // InternalDBSchemaGen.g:2971:2: ( rule__SizedType__SizeAssignment_0_2 )
            // InternalDBSchemaGen.g:2971:3: rule__SizedType__SizeAssignment_0_2
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__SizeAssignment_0_2();

            state._fsp--;


            }

             after(grammarAccess.getSizedTypeAccess().getSizeAssignment_0_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__2__Impl"


    // $ANTLR start "rule__SizedType__Group_0__3"
    // InternalDBSchemaGen.g:2979:1: rule__SizedType__Group_0__3 : rule__SizedType__Group_0__3__Impl ;
    public final void rule__SizedType__Group_0__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2983:1: ( rule__SizedType__Group_0__3__Impl )
            // InternalDBSchemaGen.g:2984:2: rule__SizedType__Group_0__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__Group_0__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__3"


    // $ANTLR start "rule__SizedType__Group_0__3__Impl"
    // InternalDBSchemaGen.g:2990:1: rule__SizedType__Group_0__3__Impl : ( ')' ) ;
    public final void rule__SizedType__Group_0__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:2994:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:2995:1: ( ')' )
            {
            // InternalDBSchemaGen.g:2995:1: ( ')' )
            // InternalDBSchemaGen.g:2996:2: ')'
            {
             before(grammarAccess.getSizedTypeAccess().getRightParenthesisKeyword_0_3()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getRightParenthesisKeyword_0_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_0__3__Impl"


    // $ANTLR start "rule__SizedType__Group_1__0"
    // InternalDBSchemaGen.g:3006:1: rule__SizedType__Group_1__0 : rule__SizedType__Group_1__0__Impl rule__SizedType__Group_1__1 ;
    public final void rule__SizedType__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3010:1: ( rule__SizedType__Group_1__0__Impl rule__SizedType__Group_1__1 )
            // InternalDBSchemaGen.g:3011:2: rule__SizedType__Group_1__0__Impl rule__SizedType__Group_1__1
            {
            pushFollow(FOLLOW_23);
            rule__SizedType__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__0"


    // $ANTLR start "rule__SizedType__Group_1__0__Impl"
    // InternalDBSchemaGen.g:3018:1: rule__SizedType__Group_1__0__Impl : ( ( rule__SizedType__TypeAssignment_1_0 ) ) ;
    public final void rule__SizedType__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3022:1: ( ( ( rule__SizedType__TypeAssignment_1_0 ) ) )
            // InternalDBSchemaGen.g:3023:1: ( ( rule__SizedType__TypeAssignment_1_0 ) )
            {
            // InternalDBSchemaGen.g:3023:1: ( ( rule__SizedType__TypeAssignment_1_0 ) )
            // InternalDBSchemaGen.g:3024:2: ( rule__SizedType__TypeAssignment_1_0 )
            {
             before(grammarAccess.getSizedTypeAccess().getTypeAssignment_1_0()); 
            // InternalDBSchemaGen.g:3025:2: ( rule__SizedType__TypeAssignment_1_0 )
            // InternalDBSchemaGen.g:3025:3: rule__SizedType__TypeAssignment_1_0
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__TypeAssignment_1_0();

            state._fsp--;


            }

             after(grammarAccess.getSizedTypeAccess().getTypeAssignment_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__0__Impl"


    // $ANTLR start "rule__SizedType__Group_1__1"
    // InternalDBSchemaGen.g:3033:1: rule__SizedType__Group_1__1 : rule__SizedType__Group_1__1__Impl rule__SizedType__Group_1__2 ;
    public final void rule__SizedType__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3037:1: ( rule__SizedType__Group_1__1__Impl rule__SizedType__Group_1__2 )
            // InternalDBSchemaGen.g:3038:2: rule__SizedType__Group_1__1__Impl rule__SizedType__Group_1__2
            {
            pushFollow(FOLLOW_16);
            rule__SizedType__Group_1__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_1__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__1"


    // $ANTLR start "rule__SizedType__Group_1__1__Impl"
    // InternalDBSchemaGen.g:3045:1: rule__SizedType__Group_1__1__Impl : ( '(' ) ;
    public final void rule__SizedType__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3049:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:3050:1: ( '(' )
            {
            // InternalDBSchemaGen.g:3050:1: ( '(' )
            // InternalDBSchemaGen.g:3051:2: '('
            {
             before(grammarAccess.getSizedTypeAccess().getLeftParenthesisKeyword_1_1()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getLeftParenthesisKeyword_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__1__Impl"


    // $ANTLR start "rule__SizedType__Group_1__2"
    // InternalDBSchemaGen.g:3060:1: rule__SizedType__Group_1__2 : rule__SizedType__Group_1__2__Impl rule__SizedType__Group_1__3 ;
    public final void rule__SizedType__Group_1__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3064:1: ( rule__SizedType__Group_1__2__Impl rule__SizedType__Group_1__3 )
            // InternalDBSchemaGen.g:3065:2: rule__SizedType__Group_1__2__Impl rule__SizedType__Group_1__3
            {
            pushFollow(FOLLOW_31);
            rule__SizedType__Group_1__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_1__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__2"


    // $ANTLR start "rule__SizedType__Group_1__2__Impl"
    // InternalDBSchemaGen.g:3072:1: rule__SizedType__Group_1__2__Impl : ( ( rule__SizedType__PrecisionAssignment_1_2 ) ) ;
    public final void rule__SizedType__Group_1__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3076:1: ( ( ( rule__SizedType__PrecisionAssignment_1_2 ) ) )
            // InternalDBSchemaGen.g:3077:1: ( ( rule__SizedType__PrecisionAssignment_1_2 ) )
            {
            // InternalDBSchemaGen.g:3077:1: ( ( rule__SizedType__PrecisionAssignment_1_2 ) )
            // InternalDBSchemaGen.g:3078:2: ( rule__SizedType__PrecisionAssignment_1_2 )
            {
             before(grammarAccess.getSizedTypeAccess().getPrecisionAssignment_1_2()); 
            // InternalDBSchemaGen.g:3079:2: ( rule__SizedType__PrecisionAssignment_1_2 )
            // InternalDBSchemaGen.g:3079:3: rule__SizedType__PrecisionAssignment_1_2
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__PrecisionAssignment_1_2();

            state._fsp--;


            }

             after(grammarAccess.getSizedTypeAccess().getPrecisionAssignment_1_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__2__Impl"


    // $ANTLR start "rule__SizedType__Group_1__3"
    // InternalDBSchemaGen.g:3087:1: rule__SizedType__Group_1__3 : rule__SizedType__Group_1__3__Impl rule__SizedType__Group_1__4 ;
    public final void rule__SizedType__Group_1__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3091:1: ( rule__SizedType__Group_1__3__Impl rule__SizedType__Group_1__4 )
            // InternalDBSchemaGen.g:3092:2: rule__SizedType__Group_1__3__Impl rule__SizedType__Group_1__4
            {
            pushFollow(FOLLOW_16);
            rule__SizedType__Group_1__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_1__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__3"


    // $ANTLR start "rule__SizedType__Group_1__3__Impl"
    // InternalDBSchemaGen.g:3099:1: rule__SizedType__Group_1__3__Impl : ( ',' ) ;
    public final void rule__SizedType__Group_1__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3103:1: ( ( ',' ) )
            // InternalDBSchemaGen.g:3104:1: ( ',' )
            {
            // InternalDBSchemaGen.g:3104:1: ( ',' )
            // InternalDBSchemaGen.g:3105:2: ','
            {
             before(grammarAccess.getSizedTypeAccess().getCommaKeyword_1_3()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getCommaKeyword_1_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__3__Impl"


    // $ANTLR start "rule__SizedType__Group_1__4"
    // InternalDBSchemaGen.g:3114:1: rule__SizedType__Group_1__4 : rule__SizedType__Group_1__4__Impl rule__SizedType__Group_1__5 ;
    public final void rule__SizedType__Group_1__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3118:1: ( rule__SizedType__Group_1__4__Impl rule__SizedType__Group_1__5 )
            // InternalDBSchemaGen.g:3119:2: rule__SizedType__Group_1__4__Impl rule__SizedType__Group_1__5
            {
            pushFollow(FOLLOW_30);
            rule__SizedType__Group_1__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SizedType__Group_1__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__4"


    // $ANTLR start "rule__SizedType__Group_1__4__Impl"
    // InternalDBSchemaGen.g:3126:1: rule__SizedType__Group_1__4__Impl : ( ( rule__SizedType__ScaleAssignment_1_4 ) ) ;
    public final void rule__SizedType__Group_1__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3130:1: ( ( ( rule__SizedType__ScaleAssignment_1_4 ) ) )
            // InternalDBSchemaGen.g:3131:1: ( ( rule__SizedType__ScaleAssignment_1_4 ) )
            {
            // InternalDBSchemaGen.g:3131:1: ( ( rule__SizedType__ScaleAssignment_1_4 ) )
            // InternalDBSchemaGen.g:3132:2: ( rule__SizedType__ScaleAssignment_1_4 )
            {
             before(grammarAccess.getSizedTypeAccess().getScaleAssignment_1_4()); 
            // InternalDBSchemaGen.g:3133:2: ( rule__SizedType__ScaleAssignment_1_4 )
            // InternalDBSchemaGen.g:3133:3: rule__SizedType__ScaleAssignment_1_4
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__ScaleAssignment_1_4();

            state._fsp--;


            }

             after(grammarAccess.getSizedTypeAccess().getScaleAssignment_1_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__4__Impl"


    // $ANTLR start "rule__SizedType__Group_1__5"
    // InternalDBSchemaGen.g:3141:1: rule__SizedType__Group_1__5 : rule__SizedType__Group_1__5__Impl ;
    public final void rule__SizedType__Group_1__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3145:1: ( rule__SizedType__Group_1__5__Impl )
            // InternalDBSchemaGen.g:3146:2: rule__SizedType__Group_1__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SizedType__Group_1__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__5"


    // $ANTLR start "rule__SizedType__Group_1__5__Impl"
    // InternalDBSchemaGen.g:3152:1: rule__SizedType__Group_1__5__Impl : ( ')' ) ;
    public final void rule__SizedType__Group_1__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3156:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:3157:1: ( ')' )
            {
            // InternalDBSchemaGen.g:3157:1: ( ')' )
            // InternalDBSchemaGen.g:3158:2: ')'
            {
             before(grammarAccess.getSizedTypeAccess().getRightParenthesisKeyword_1_5()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getRightParenthesisKeyword_1_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__Group_1__5__Impl"


    // $ANTLR start "rule__PrimaryKey__Group__0"
    // InternalDBSchemaGen.g:3168:1: rule__PrimaryKey__Group__0 : rule__PrimaryKey__Group__0__Impl rule__PrimaryKey__Group__1 ;
    public final void rule__PrimaryKey__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3172:1: ( rule__PrimaryKey__Group__0__Impl rule__PrimaryKey__Group__1 )
            // InternalDBSchemaGen.g:3173:2: rule__PrimaryKey__Group__0__Impl rule__PrimaryKey__Group__1
            {
            pushFollow(FOLLOW_23);
            rule__PrimaryKey__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PrimaryKey__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__0"


    // $ANTLR start "rule__PrimaryKey__Group__0__Impl"
    // InternalDBSchemaGen.g:3180:1: rule__PrimaryKey__Group__0__Impl : ( 'primary_key' ) ;
    public final void rule__PrimaryKey__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3184:1: ( ( 'primary_key' ) )
            // InternalDBSchemaGen.g:3185:1: ( 'primary_key' )
            {
            // InternalDBSchemaGen.g:3185:1: ( 'primary_key' )
            // InternalDBSchemaGen.g:3186:2: 'primary_key'
            {
             before(grammarAccess.getPrimaryKeyAccess().getPrimary_keyKeyword_0()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getPrimaryKeyAccess().getPrimary_keyKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__0__Impl"


    // $ANTLR start "rule__PrimaryKey__Group__1"
    // InternalDBSchemaGen.g:3195:1: rule__PrimaryKey__Group__1 : rule__PrimaryKey__Group__1__Impl rule__PrimaryKey__Group__2 ;
    public final void rule__PrimaryKey__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3199:1: ( rule__PrimaryKey__Group__1__Impl rule__PrimaryKey__Group__2 )
            // InternalDBSchemaGen.g:3200:2: rule__PrimaryKey__Group__1__Impl rule__PrimaryKey__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__PrimaryKey__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PrimaryKey__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__1"


    // $ANTLR start "rule__PrimaryKey__Group__1__Impl"
    // InternalDBSchemaGen.g:3207:1: rule__PrimaryKey__Group__1__Impl : ( '(' ) ;
    public final void rule__PrimaryKey__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3211:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:3212:1: ( '(' )
            {
            // InternalDBSchemaGen.g:3212:1: ( '(' )
            // InternalDBSchemaGen.g:3213:2: '('
            {
             before(grammarAccess.getPrimaryKeyAccess().getLeftParenthesisKeyword_1()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getPrimaryKeyAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__1__Impl"


    // $ANTLR start "rule__PrimaryKey__Group__2"
    // InternalDBSchemaGen.g:3222:1: rule__PrimaryKey__Group__2 : rule__PrimaryKey__Group__2__Impl rule__PrimaryKey__Group__3 ;
    public final void rule__PrimaryKey__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3226:1: ( rule__PrimaryKey__Group__2__Impl rule__PrimaryKey__Group__3 )
            // InternalDBSchemaGen.g:3227:2: rule__PrimaryKey__Group__2__Impl rule__PrimaryKey__Group__3
            {
            pushFollow(FOLLOW_30);
            rule__PrimaryKey__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PrimaryKey__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__2"


    // $ANTLR start "rule__PrimaryKey__Group__2__Impl"
    // InternalDBSchemaGen.g:3234:1: rule__PrimaryKey__Group__2__Impl : ( ( rule__PrimaryKey__ColumnAssignment_2 ) ) ;
    public final void rule__PrimaryKey__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3238:1: ( ( ( rule__PrimaryKey__ColumnAssignment_2 ) ) )
            // InternalDBSchemaGen.g:3239:1: ( ( rule__PrimaryKey__ColumnAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:3239:1: ( ( rule__PrimaryKey__ColumnAssignment_2 ) )
            // InternalDBSchemaGen.g:3240:2: ( rule__PrimaryKey__ColumnAssignment_2 )
            {
             before(grammarAccess.getPrimaryKeyAccess().getColumnAssignment_2()); 
            // InternalDBSchemaGen.g:3241:2: ( rule__PrimaryKey__ColumnAssignment_2 )
            // InternalDBSchemaGen.g:3241:3: rule__PrimaryKey__ColumnAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__PrimaryKey__ColumnAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getPrimaryKeyAccess().getColumnAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__2__Impl"


    // $ANTLR start "rule__PrimaryKey__Group__3"
    // InternalDBSchemaGen.g:3249:1: rule__PrimaryKey__Group__3 : rule__PrimaryKey__Group__3__Impl ;
    public final void rule__PrimaryKey__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3253:1: ( rule__PrimaryKey__Group__3__Impl )
            // InternalDBSchemaGen.g:3254:2: rule__PrimaryKey__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__PrimaryKey__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__3"


    // $ANTLR start "rule__PrimaryKey__Group__3__Impl"
    // InternalDBSchemaGen.g:3260:1: rule__PrimaryKey__Group__3__Impl : ( ')' ) ;
    public final void rule__PrimaryKey__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3264:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:3265:1: ( ')' )
            {
            // InternalDBSchemaGen.g:3265:1: ( ')' )
            // InternalDBSchemaGen.g:3266:2: ')'
            {
             before(grammarAccess.getPrimaryKeyAccess().getRightParenthesisKeyword_3()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getPrimaryKeyAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__Group__3__Impl"


    // $ANTLR start "rule__ForeignKey__Group__0"
    // InternalDBSchemaGen.g:3276:1: rule__ForeignKey__Group__0 : rule__ForeignKey__Group__0__Impl rule__ForeignKey__Group__1 ;
    public final void rule__ForeignKey__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3280:1: ( rule__ForeignKey__Group__0__Impl rule__ForeignKey__Group__1 )
            // InternalDBSchemaGen.g:3281:2: rule__ForeignKey__Group__0__Impl rule__ForeignKey__Group__1
            {
            pushFollow(FOLLOW_23);
            rule__ForeignKey__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__0"


    // $ANTLR start "rule__ForeignKey__Group__0__Impl"
    // InternalDBSchemaGen.g:3288:1: rule__ForeignKey__Group__0__Impl : ( 'foreign_key' ) ;
    public final void rule__ForeignKey__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3292:1: ( ( 'foreign_key' ) )
            // InternalDBSchemaGen.g:3293:1: ( 'foreign_key' )
            {
            // InternalDBSchemaGen.g:3293:1: ( 'foreign_key' )
            // InternalDBSchemaGen.g:3294:2: 'foreign_key'
            {
             before(grammarAccess.getForeignKeyAccess().getForeign_keyKeyword_0()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getForeign_keyKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__0__Impl"


    // $ANTLR start "rule__ForeignKey__Group__1"
    // InternalDBSchemaGen.g:3303:1: rule__ForeignKey__Group__1 : rule__ForeignKey__Group__1__Impl rule__ForeignKey__Group__2 ;
    public final void rule__ForeignKey__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3307:1: ( rule__ForeignKey__Group__1__Impl rule__ForeignKey__Group__2 )
            // InternalDBSchemaGen.g:3308:2: rule__ForeignKey__Group__1__Impl rule__ForeignKey__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__ForeignKey__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__1"


    // $ANTLR start "rule__ForeignKey__Group__1__Impl"
    // InternalDBSchemaGen.g:3315:1: rule__ForeignKey__Group__1__Impl : ( '(' ) ;
    public final void rule__ForeignKey__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3319:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:3320:1: ( '(' )
            {
            // InternalDBSchemaGen.g:3320:1: ( '(' )
            // InternalDBSchemaGen.g:3321:2: '('
            {
             before(grammarAccess.getForeignKeyAccess().getLeftParenthesisKeyword_1()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__1__Impl"


    // $ANTLR start "rule__ForeignKey__Group__2"
    // InternalDBSchemaGen.g:3330:1: rule__ForeignKey__Group__2 : rule__ForeignKey__Group__2__Impl rule__ForeignKey__Group__3 ;
    public final void rule__ForeignKey__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3334:1: ( rule__ForeignKey__Group__2__Impl rule__ForeignKey__Group__3 )
            // InternalDBSchemaGen.g:3335:2: rule__ForeignKey__Group__2__Impl rule__ForeignKey__Group__3
            {
            pushFollow(FOLLOW_30);
            rule__ForeignKey__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__2"


    // $ANTLR start "rule__ForeignKey__Group__2__Impl"
    // InternalDBSchemaGen.g:3342:1: rule__ForeignKey__Group__2__Impl : ( ( rule__ForeignKey__ColumnAssignment_2 ) ) ;
    public final void rule__ForeignKey__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3346:1: ( ( ( rule__ForeignKey__ColumnAssignment_2 ) ) )
            // InternalDBSchemaGen.g:3347:1: ( ( rule__ForeignKey__ColumnAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:3347:1: ( ( rule__ForeignKey__ColumnAssignment_2 ) )
            // InternalDBSchemaGen.g:3348:2: ( rule__ForeignKey__ColumnAssignment_2 )
            {
             before(grammarAccess.getForeignKeyAccess().getColumnAssignment_2()); 
            // InternalDBSchemaGen.g:3349:2: ( rule__ForeignKey__ColumnAssignment_2 )
            // InternalDBSchemaGen.g:3349:3: rule__ForeignKey__ColumnAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__ColumnAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getForeignKeyAccess().getColumnAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__2__Impl"


    // $ANTLR start "rule__ForeignKey__Group__3"
    // InternalDBSchemaGen.g:3357:1: rule__ForeignKey__Group__3 : rule__ForeignKey__Group__3__Impl rule__ForeignKey__Group__4 ;
    public final void rule__ForeignKey__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3361:1: ( rule__ForeignKey__Group__3__Impl rule__ForeignKey__Group__4 )
            // InternalDBSchemaGen.g:3362:2: rule__ForeignKey__Group__3__Impl rule__ForeignKey__Group__4
            {
            pushFollow(FOLLOW_32);
            rule__ForeignKey__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__3"


    // $ANTLR start "rule__ForeignKey__Group__3__Impl"
    // InternalDBSchemaGen.g:3369:1: rule__ForeignKey__Group__3__Impl : ( ')' ) ;
    public final void rule__ForeignKey__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3373:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:3374:1: ( ')' )
            {
            // InternalDBSchemaGen.g:3374:1: ( ')' )
            // InternalDBSchemaGen.g:3375:2: ')'
            {
             before(grammarAccess.getForeignKeyAccess().getRightParenthesisKeyword_3()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__3__Impl"


    // $ANTLR start "rule__ForeignKey__Group__4"
    // InternalDBSchemaGen.g:3384:1: rule__ForeignKey__Group__4 : rule__ForeignKey__Group__4__Impl rule__ForeignKey__Group__5 ;
    public final void rule__ForeignKey__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3388:1: ( rule__ForeignKey__Group__4__Impl rule__ForeignKey__Group__5 )
            // InternalDBSchemaGen.g:3389:2: rule__ForeignKey__Group__4__Impl rule__ForeignKey__Group__5
            {
            pushFollow(FOLLOW_3);
            rule__ForeignKey__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__4"


    // $ANTLR start "rule__ForeignKey__Group__4__Impl"
    // InternalDBSchemaGen.g:3396:1: rule__ForeignKey__Group__4__Impl : ( 'references' ) ;
    public final void rule__ForeignKey__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3400:1: ( ( 'references' ) )
            // InternalDBSchemaGen.g:3401:1: ( 'references' )
            {
            // InternalDBSchemaGen.g:3401:1: ( 'references' )
            // InternalDBSchemaGen.g:3402:2: 'references'
            {
             before(grammarAccess.getForeignKeyAccess().getReferencesKeyword_4()); 
            match(input,59,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getReferencesKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__4__Impl"


    // $ANTLR start "rule__ForeignKey__Group__5"
    // InternalDBSchemaGen.g:3411:1: rule__ForeignKey__Group__5 : rule__ForeignKey__Group__5__Impl rule__ForeignKey__Group__6 ;
    public final void rule__ForeignKey__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3415:1: ( rule__ForeignKey__Group__5__Impl rule__ForeignKey__Group__6 )
            // InternalDBSchemaGen.g:3416:2: rule__ForeignKey__Group__5__Impl rule__ForeignKey__Group__6
            {
            pushFollow(FOLLOW_23);
            rule__ForeignKey__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__5"


    // $ANTLR start "rule__ForeignKey__Group__5__Impl"
    // InternalDBSchemaGen.g:3423:1: rule__ForeignKey__Group__5__Impl : ( ( rule__ForeignKey__TableAssignment_5 ) ) ;
    public final void rule__ForeignKey__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3427:1: ( ( ( rule__ForeignKey__TableAssignment_5 ) ) )
            // InternalDBSchemaGen.g:3428:1: ( ( rule__ForeignKey__TableAssignment_5 ) )
            {
            // InternalDBSchemaGen.g:3428:1: ( ( rule__ForeignKey__TableAssignment_5 ) )
            // InternalDBSchemaGen.g:3429:2: ( rule__ForeignKey__TableAssignment_5 )
            {
             before(grammarAccess.getForeignKeyAccess().getTableAssignment_5()); 
            // InternalDBSchemaGen.g:3430:2: ( rule__ForeignKey__TableAssignment_5 )
            // InternalDBSchemaGen.g:3430:3: rule__ForeignKey__TableAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__TableAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getForeignKeyAccess().getTableAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__5__Impl"


    // $ANTLR start "rule__ForeignKey__Group__6"
    // InternalDBSchemaGen.g:3438:1: rule__ForeignKey__Group__6 : rule__ForeignKey__Group__6__Impl rule__ForeignKey__Group__7 ;
    public final void rule__ForeignKey__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3442:1: ( rule__ForeignKey__Group__6__Impl rule__ForeignKey__Group__7 )
            // InternalDBSchemaGen.g:3443:2: rule__ForeignKey__Group__6__Impl rule__ForeignKey__Group__7
            {
            pushFollow(FOLLOW_3);
            rule__ForeignKey__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__6"


    // $ANTLR start "rule__ForeignKey__Group__6__Impl"
    // InternalDBSchemaGen.g:3450:1: rule__ForeignKey__Group__6__Impl : ( '(' ) ;
    public final void rule__ForeignKey__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3454:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:3455:1: ( '(' )
            {
            // InternalDBSchemaGen.g:3455:1: ( '(' )
            // InternalDBSchemaGen.g:3456:2: '('
            {
             before(grammarAccess.getForeignKeyAccess().getLeftParenthesisKeyword_6()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getLeftParenthesisKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__6__Impl"


    // $ANTLR start "rule__ForeignKey__Group__7"
    // InternalDBSchemaGen.g:3465:1: rule__ForeignKey__Group__7 : rule__ForeignKey__Group__7__Impl rule__ForeignKey__Group__8 ;
    public final void rule__ForeignKey__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3469:1: ( rule__ForeignKey__Group__7__Impl rule__ForeignKey__Group__8 )
            // InternalDBSchemaGen.g:3470:2: rule__ForeignKey__Group__7__Impl rule__ForeignKey__Group__8
            {
            pushFollow(FOLLOW_30);
            rule__ForeignKey__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__7"


    // $ANTLR start "rule__ForeignKey__Group__7__Impl"
    // InternalDBSchemaGen.g:3477:1: rule__ForeignKey__Group__7__Impl : ( ( rule__ForeignKey__RefColumnAssignment_7 ) ) ;
    public final void rule__ForeignKey__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3481:1: ( ( ( rule__ForeignKey__RefColumnAssignment_7 ) ) )
            // InternalDBSchemaGen.g:3482:1: ( ( rule__ForeignKey__RefColumnAssignment_7 ) )
            {
            // InternalDBSchemaGen.g:3482:1: ( ( rule__ForeignKey__RefColumnAssignment_7 ) )
            // InternalDBSchemaGen.g:3483:2: ( rule__ForeignKey__RefColumnAssignment_7 )
            {
             before(grammarAccess.getForeignKeyAccess().getRefColumnAssignment_7()); 
            // InternalDBSchemaGen.g:3484:2: ( rule__ForeignKey__RefColumnAssignment_7 )
            // InternalDBSchemaGen.g:3484:3: rule__ForeignKey__RefColumnAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__RefColumnAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getForeignKeyAccess().getRefColumnAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__7__Impl"


    // $ANTLR start "rule__ForeignKey__Group__8"
    // InternalDBSchemaGen.g:3492:1: rule__ForeignKey__Group__8 : rule__ForeignKey__Group__8__Impl rule__ForeignKey__Group__9 ;
    public final void rule__ForeignKey__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3496:1: ( rule__ForeignKey__Group__8__Impl rule__ForeignKey__Group__9 )
            // InternalDBSchemaGen.g:3497:2: rule__ForeignKey__Group__8__Impl rule__ForeignKey__Group__9
            {
            pushFollow(FOLLOW_33);
            rule__ForeignKey__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__8"


    // $ANTLR start "rule__ForeignKey__Group__8__Impl"
    // InternalDBSchemaGen.g:3504:1: rule__ForeignKey__Group__8__Impl : ( ')' ) ;
    public final void rule__ForeignKey__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3508:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:3509:1: ( ')' )
            {
            // InternalDBSchemaGen.g:3509:1: ( ')' )
            // InternalDBSchemaGen.g:3510:2: ')'
            {
             before(grammarAccess.getForeignKeyAccess().getRightParenthesisKeyword_8()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getRightParenthesisKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__8__Impl"


    // $ANTLR start "rule__ForeignKey__Group__9"
    // InternalDBSchemaGen.g:3519:1: rule__ForeignKey__Group__9 : rule__ForeignKey__Group__9__Impl rule__ForeignKey__Group__10 ;
    public final void rule__ForeignKey__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3523:1: ( rule__ForeignKey__Group__9__Impl rule__ForeignKey__Group__10 )
            // InternalDBSchemaGen.g:3524:2: rule__ForeignKey__Group__9__Impl rule__ForeignKey__Group__10
            {
            pushFollow(FOLLOW_33);
            rule__ForeignKey__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__9"


    // $ANTLR start "rule__ForeignKey__Group__9__Impl"
    // InternalDBSchemaGen.g:3531:1: rule__ForeignKey__Group__9__Impl : ( ( rule__ForeignKey__Group_9__0 )? ) ;
    public final void rule__ForeignKey__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3535:1: ( ( ( rule__ForeignKey__Group_9__0 )? ) )
            // InternalDBSchemaGen.g:3536:1: ( ( rule__ForeignKey__Group_9__0 )? )
            {
            // InternalDBSchemaGen.g:3536:1: ( ( rule__ForeignKey__Group_9__0 )? )
            // InternalDBSchemaGen.g:3537:2: ( rule__ForeignKey__Group_9__0 )?
            {
             before(grammarAccess.getForeignKeyAccess().getGroup_9()); 
            // InternalDBSchemaGen.g:3538:2: ( rule__ForeignKey__Group_9__0 )?
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==60) ) {
                alt28=1;
            }
            switch (alt28) {
                case 1 :
                    // InternalDBSchemaGen.g:3538:3: rule__ForeignKey__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ForeignKey__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getForeignKeyAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__9__Impl"


    // $ANTLR start "rule__ForeignKey__Group__10"
    // InternalDBSchemaGen.g:3546:1: rule__ForeignKey__Group__10 : rule__ForeignKey__Group__10__Impl ;
    public final void rule__ForeignKey__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3550:1: ( rule__ForeignKey__Group__10__Impl )
            // InternalDBSchemaGen.g:3551:2: rule__ForeignKey__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group__10__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__10"


    // $ANTLR start "rule__ForeignKey__Group__10__Impl"
    // InternalDBSchemaGen.g:3557:1: rule__ForeignKey__Group__10__Impl : ( ( rule__ForeignKey__Group_10__0 )? ) ;
    public final void rule__ForeignKey__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3561:1: ( ( ( rule__ForeignKey__Group_10__0 )? ) )
            // InternalDBSchemaGen.g:3562:1: ( ( rule__ForeignKey__Group_10__0 )? )
            {
            // InternalDBSchemaGen.g:3562:1: ( ( rule__ForeignKey__Group_10__0 )? )
            // InternalDBSchemaGen.g:3563:2: ( rule__ForeignKey__Group_10__0 )?
            {
             before(grammarAccess.getForeignKeyAccess().getGroup_10()); 
            // InternalDBSchemaGen.g:3564:2: ( rule__ForeignKey__Group_10__0 )?
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==61) ) {
                alt29=1;
            }
            switch (alt29) {
                case 1 :
                    // InternalDBSchemaGen.g:3564:3: rule__ForeignKey__Group_10__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ForeignKey__Group_10__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getForeignKeyAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group__10__Impl"


    // $ANTLR start "rule__ForeignKey__Group_9__0"
    // InternalDBSchemaGen.g:3573:1: rule__ForeignKey__Group_9__0 : rule__ForeignKey__Group_9__0__Impl rule__ForeignKey__Group_9__1 ;
    public final void rule__ForeignKey__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3577:1: ( rule__ForeignKey__Group_9__0__Impl rule__ForeignKey__Group_9__1 )
            // InternalDBSchemaGen.g:3578:2: rule__ForeignKey__Group_9__0__Impl rule__ForeignKey__Group_9__1
            {
            pushFollow(FOLLOW_34);
            rule__ForeignKey__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_9__0"


    // $ANTLR start "rule__ForeignKey__Group_9__0__Impl"
    // InternalDBSchemaGen.g:3585:1: rule__ForeignKey__Group_9__0__Impl : ( 'on_delete' ) ;
    public final void rule__ForeignKey__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3589:1: ( ( 'on_delete' ) )
            // InternalDBSchemaGen.g:3590:1: ( 'on_delete' )
            {
            // InternalDBSchemaGen.g:3590:1: ( 'on_delete' )
            // InternalDBSchemaGen.g:3591:2: 'on_delete'
            {
             before(grammarAccess.getForeignKeyAccess().getOn_deleteKeyword_9_0()); 
            match(input,60,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getOn_deleteKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_9__0__Impl"


    // $ANTLR start "rule__ForeignKey__Group_9__1"
    // InternalDBSchemaGen.g:3600:1: rule__ForeignKey__Group_9__1 : rule__ForeignKey__Group_9__1__Impl ;
    public final void rule__ForeignKey__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3604:1: ( rule__ForeignKey__Group_9__1__Impl )
            // InternalDBSchemaGen.g:3605:2: rule__ForeignKey__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_9__1"


    // $ANTLR start "rule__ForeignKey__Group_9__1__Impl"
    // InternalDBSchemaGen.g:3611:1: rule__ForeignKey__Group_9__1__Impl : ( ( rule__ForeignKey__OnDeleteAssignment_9_1 ) ) ;
    public final void rule__ForeignKey__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3615:1: ( ( ( rule__ForeignKey__OnDeleteAssignment_9_1 ) ) )
            // InternalDBSchemaGen.g:3616:1: ( ( rule__ForeignKey__OnDeleteAssignment_9_1 ) )
            {
            // InternalDBSchemaGen.g:3616:1: ( ( rule__ForeignKey__OnDeleteAssignment_9_1 ) )
            // InternalDBSchemaGen.g:3617:2: ( rule__ForeignKey__OnDeleteAssignment_9_1 )
            {
             before(grammarAccess.getForeignKeyAccess().getOnDeleteAssignment_9_1()); 
            // InternalDBSchemaGen.g:3618:2: ( rule__ForeignKey__OnDeleteAssignment_9_1 )
            // InternalDBSchemaGen.g:3618:3: rule__ForeignKey__OnDeleteAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__OnDeleteAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getForeignKeyAccess().getOnDeleteAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_9__1__Impl"


    // $ANTLR start "rule__ForeignKey__Group_10__0"
    // InternalDBSchemaGen.g:3627:1: rule__ForeignKey__Group_10__0 : rule__ForeignKey__Group_10__0__Impl rule__ForeignKey__Group_10__1 ;
    public final void rule__ForeignKey__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3631:1: ( rule__ForeignKey__Group_10__0__Impl rule__ForeignKey__Group_10__1 )
            // InternalDBSchemaGen.g:3632:2: rule__ForeignKey__Group_10__0__Impl rule__ForeignKey__Group_10__1
            {
            pushFollow(FOLLOW_34);
            rule__ForeignKey__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_10__0"


    // $ANTLR start "rule__ForeignKey__Group_10__0__Impl"
    // InternalDBSchemaGen.g:3639:1: rule__ForeignKey__Group_10__0__Impl : ( 'on_update' ) ;
    public final void rule__ForeignKey__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3643:1: ( ( 'on_update' ) )
            // InternalDBSchemaGen.g:3644:1: ( 'on_update' )
            {
            // InternalDBSchemaGen.g:3644:1: ( 'on_update' )
            // InternalDBSchemaGen.g:3645:2: 'on_update'
            {
             before(grammarAccess.getForeignKeyAccess().getOn_updateKeyword_10_0()); 
            match(input,61,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getOn_updateKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_10__0__Impl"


    // $ANTLR start "rule__ForeignKey__Group_10__1"
    // InternalDBSchemaGen.g:3654:1: rule__ForeignKey__Group_10__1 : rule__ForeignKey__Group_10__1__Impl ;
    public final void rule__ForeignKey__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3658:1: ( rule__ForeignKey__Group_10__1__Impl )
            // InternalDBSchemaGen.g:3659:2: rule__ForeignKey__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_10__1"


    // $ANTLR start "rule__ForeignKey__Group_10__1__Impl"
    // InternalDBSchemaGen.g:3665:1: rule__ForeignKey__Group_10__1__Impl : ( ( rule__ForeignKey__OnUpdateAssignment_10_1 ) ) ;
    public final void rule__ForeignKey__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3669:1: ( ( ( rule__ForeignKey__OnUpdateAssignment_10_1 ) ) )
            // InternalDBSchemaGen.g:3670:1: ( ( rule__ForeignKey__OnUpdateAssignment_10_1 ) )
            {
            // InternalDBSchemaGen.g:3670:1: ( ( rule__ForeignKey__OnUpdateAssignment_10_1 ) )
            // InternalDBSchemaGen.g:3671:2: ( rule__ForeignKey__OnUpdateAssignment_10_1 )
            {
             before(grammarAccess.getForeignKeyAccess().getOnUpdateAssignment_10_1()); 
            // InternalDBSchemaGen.g:3672:2: ( rule__ForeignKey__OnUpdateAssignment_10_1 )
            // InternalDBSchemaGen.g:3672:3: rule__ForeignKey__OnUpdateAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__ForeignKey__OnUpdateAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getForeignKeyAccess().getOnUpdateAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__Group_10__1__Impl"


    // $ANTLR start "rule__UniqueConstraint__Group__0"
    // InternalDBSchemaGen.g:3681:1: rule__UniqueConstraint__Group__0 : rule__UniqueConstraint__Group__0__Impl rule__UniqueConstraint__Group__1 ;
    public final void rule__UniqueConstraint__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3685:1: ( rule__UniqueConstraint__Group__0__Impl rule__UniqueConstraint__Group__1 )
            // InternalDBSchemaGen.g:3686:2: rule__UniqueConstraint__Group__0__Impl rule__UniqueConstraint__Group__1
            {
            pushFollow(FOLLOW_23);
            rule__UniqueConstraint__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UniqueConstraint__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__0"


    // $ANTLR start "rule__UniqueConstraint__Group__0__Impl"
    // InternalDBSchemaGen.g:3693:1: rule__UniqueConstraint__Group__0__Impl : ( 'unique' ) ;
    public final void rule__UniqueConstraint__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3697:1: ( ( 'unique' ) )
            // InternalDBSchemaGen.g:3698:1: ( 'unique' )
            {
            // InternalDBSchemaGen.g:3698:1: ( 'unique' )
            // InternalDBSchemaGen.g:3699:2: 'unique'
            {
             before(grammarAccess.getUniqueConstraintAccess().getUniqueKeyword_0()); 
            match(input,62,FOLLOW_2); 
             after(grammarAccess.getUniqueConstraintAccess().getUniqueKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__0__Impl"


    // $ANTLR start "rule__UniqueConstraint__Group__1"
    // InternalDBSchemaGen.g:3708:1: rule__UniqueConstraint__Group__1 : rule__UniqueConstraint__Group__1__Impl rule__UniqueConstraint__Group__2 ;
    public final void rule__UniqueConstraint__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3712:1: ( rule__UniqueConstraint__Group__1__Impl rule__UniqueConstraint__Group__2 )
            // InternalDBSchemaGen.g:3713:2: rule__UniqueConstraint__Group__1__Impl rule__UniqueConstraint__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__UniqueConstraint__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UniqueConstraint__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__1"


    // $ANTLR start "rule__UniqueConstraint__Group__1__Impl"
    // InternalDBSchemaGen.g:3720:1: rule__UniqueConstraint__Group__1__Impl : ( '(' ) ;
    public final void rule__UniqueConstraint__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3724:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:3725:1: ( '(' )
            {
            // InternalDBSchemaGen.g:3725:1: ( '(' )
            // InternalDBSchemaGen.g:3726:2: '('
            {
             before(grammarAccess.getUniqueConstraintAccess().getLeftParenthesisKeyword_1()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getUniqueConstraintAccess().getLeftParenthesisKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__1__Impl"


    // $ANTLR start "rule__UniqueConstraint__Group__2"
    // InternalDBSchemaGen.g:3735:1: rule__UniqueConstraint__Group__2 : rule__UniqueConstraint__Group__2__Impl rule__UniqueConstraint__Group__3 ;
    public final void rule__UniqueConstraint__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3739:1: ( rule__UniqueConstraint__Group__2__Impl rule__UniqueConstraint__Group__3 )
            // InternalDBSchemaGen.g:3740:2: rule__UniqueConstraint__Group__2__Impl rule__UniqueConstraint__Group__3
            {
            pushFollow(FOLLOW_30);
            rule__UniqueConstraint__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__UniqueConstraint__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__2"


    // $ANTLR start "rule__UniqueConstraint__Group__2__Impl"
    // InternalDBSchemaGen.g:3747:1: rule__UniqueConstraint__Group__2__Impl : ( ( rule__UniqueConstraint__ColumnAssignment_2 ) ) ;
    public final void rule__UniqueConstraint__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3751:1: ( ( ( rule__UniqueConstraint__ColumnAssignment_2 ) ) )
            // InternalDBSchemaGen.g:3752:1: ( ( rule__UniqueConstraint__ColumnAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:3752:1: ( ( rule__UniqueConstraint__ColumnAssignment_2 ) )
            // InternalDBSchemaGen.g:3753:2: ( rule__UniqueConstraint__ColumnAssignment_2 )
            {
             before(grammarAccess.getUniqueConstraintAccess().getColumnAssignment_2()); 
            // InternalDBSchemaGen.g:3754:2: ( rule__UniqueConstraint__ColumnAssignment_2 )
            // InternalDBSchemaGen.g:3754:3: rule__UniqueConstraint__ColumnAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__UniqueConstraint__ColumnAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getUniqueConstraintAccess().getColumnAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__2__Impl"


    // $ANTLR start "rule__UniqueConstraint__Group__3"
    // InternalDBSchemaGen.g:3762:1: rule__UniqueConstraint__Group__3 : rule__UniqueConstraint__Group__3__Impl ;
    public final void rule__UniqueConstraint__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3766:1: ( rule__UniqueConstraint__Group__3__Impl )
            // InternalDBSchemaGen.g:3767:2: rule__UniqueConstraint__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__UniqueConstraint__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__3"


    // $ANTLR start "rule__UniqueConstraint__Group__3__Impl"
    // InternalDBSchemaGen.g:3773:1: rule__UniqueConstraint__Group__3__Impl : ( ')' ) ;
    public final void rule__UniqueConstraint__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3777:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:3778:1: ( ')' )
            {
            // InternalDBSchemaGen.g:3778:1: ( ')' )
            // InternalDBSchemaGen.g:3779:2: ')'
            {
             before(grammarAccess.getUniqueConstraintAccess().getRightParenthesisKeyword_3()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getUniqueConstraintAccess().getRightParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__Group__3__Impl"


    // $ANTLR start "rule__ColumnConstraint__Group_2__0"
    // InternalDBSchemaGen.g:3789:1: rule__ColumnConstraint__Group_2__0 : rule__ColumnConstraint__Group_2__0__Impl rule__ColumnConstraint__Group_2__1 ;
    public final void rule__ColumnConstraint__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3793:1: ( rule__ColumnConstraint__Group_2__0__Impl rule__ColumnConstraint__Group_2__1 )
            // InternalDBSchemaGen.g:3794:2: rule__ColumnConstraint__Group_2__0__Impl rule__ColumnConstraint__Group_2__1
            {
            pushFollow(FOLLOW_12);
            rule__ColumnConstraint__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ColumnConstraint__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__Group_2__0"


    // $ANTLR start "rule__ColumnConstraint__Group_2__0__Impl"
    // InternalDBSchemaGen.g:3801:1: rule__ColumnConstraint__Group_2__0__Impl : ( ( rule__ColumnConstraint__DefaultAssignment_2_0 ) ) ;
    public final void rule__ColumnConstraint__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3805:1: ( ( ( rule__ColumnConstraint__DefaultAssignment_2_0 ) ) )
            // InternalDBSchemaGen.g:3806:1: ( ( rule__ColumnConstraint__DefaultAssignment_2_0 ) )
            {
            // InternalDBSchemaGen.g:3806:1: ( ( rule__ColumnConstraint__DefaultAssignment_2_0 ) )
            // InternalDBSchemaGen.g:3807:2: ( rule__ColumnConstraint__DefaultAssignment_2_0 )
            {
             before(grammarAccess.getColumnConstraintAccess().getDefaultAssignment_2_0()); 
            // InternalDBSchemaGen.g:3808:2: ( rule__ColumnConstraint__DefaultAssignment_2_0 )
            // InternalDBSchemaGen.g:3808:3: rule__ColumnConstraint__DefaultAssignment_2_0
            {
            pushFollow(FOLLOW_2);
            rule__ColumnConstraint__DefaultAssignment_2_0();

            state._fsp--;


            }

             after(grammarAccess.getColumnConstraintAccess().getDefaultAssignment_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__Group_2__0__Impl"


    // $ANTLR start "rule__ColumnConstraint__Group_2__1"
    // InternalDBSchemaGen.g:3816:1: rule__ColumnConstraint__Group_2__1 : rule__ColumnConstraint__Group_2__1__Impl ;
    public final void rule__ColumnConstraint__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3820:1: ( rule__ColumnConstraint__Group_2__1__Impl )
            // InternalDBSchemaGen.g:3821:2: rule__ColumnConstraint__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ColumnConstraint__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__Group_2__1"


    // $ANTLR start "rule__ColumnConstraint__Group_2__1__Impl"
    // InternalDBSchemaGen.g:3827:1: rule__ColumnConstraint__Group_2__1__Impl : ( ( rule__ColumnConstraint__ValueAssignment_2_1 ) ) ;
    public final void rule__ColumnConstraint__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3831:1: ( ( ( rule__ColumnConstraint__ValueAssignment_2_1 ) ) )
            // InternalDBSchemaGen.g:3832:1: ( ( rule__ColumnConstraint__ValueAssignment_2_1 ) )
            {
            // InternalDBSchemaGen.g:3832:1: ( ( rule__ColumnConstraint__ValueAssignment_2_1 ) )
            // InternalDBSchemaGen.g:3833:2: ( rule__ColumnConstraint__ValueAssignment_2_1 )
            {
             before(grammarAccess.getColumnConstraintAccess().getValueAssignment_2_1()); 
            // InternalDBSchemaGen.g:3834:2: ( rule__ColumnConstraint__ValueAssignment_2_1 )
            // InternalDBSchemaGen.g:3834:3: rule__ColumnConstraint__ValueAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__ColumnConstraint__ValueAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getColumnConstraintAccess().getValueAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__Group_2__1__Impl"


    // $ANTLR start "rule__View__Group__0"
    // InternalDBSchemaGen.g:3843:1: rule__View__Group__0 : rule__View__Group__0__Impl rule__View__Group__1 ;
    public final void rule__View__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3847:1: ( rule__View__Group__0__Impl rule__View__Group__1 )
            // InternalDBSchemaGen.g:3848:2: rule__View__Group__0__Impl rule__View__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__View__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__0"


    // $ANTLR start "rule__View__Group__0__Impl"
    // InternalDBSchemaGen.g:3855:1: rule__View__Group__0__Impl : ( 'view' ) ;
    public final void rule__View__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3859:1: ( ( 'view' ) )
            // InternalDBSchemaGen.g:3860:1: ( 'view' )
            {
            // InternalDBSchemaGen.g:3860:1: ( 'view' )
            // InternalDBSchemaGen.g:3861:2: 'view'
            {
             before(grammarAccess.getViewAccess().getViewKeyword_0()); 
            match(input,63,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getViewKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__0__Impl"


    // $ANTLR start "rule__View__Group__1"
    // InternalDBSchemaGen.g:3870:1: rule__View__Group__1 : rule__View__Group__1__Impl rule__View__Group__2 ;
    public final void rule__View__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3874:1: ( rule__View__Group__1__Impl rule__View__Group__2 )
            // InternalDBSchemaGen.g:3875:2: rule__View__Group__1__Impl rule__View__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__View__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__1"


    // $ANTLR start "rule__View__Group__1__Impl"
    // InternalDBSchemaGen.g:3882:1: rule__View__Group__1__Impl : ( ( rule__View__NameAssignment_1 ) ) ;
    public final void rule__View__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3886:1: ( ( ( rule__View__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:3887:1: ( ( rule__View__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:3887:1: ( ( rule__View__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:3888:2: ( rule__View__NameAssignment_1 )
            {
             before(grammarAccess.getViewAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:3889:2: ( rule__View__NameAssignment_1 )
            // InternalDBSchemaGen.g:3889:3: rule__View__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__View__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getViewAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__1__Impl"


    // $ANTLR start "rule__View__Group__2"
    // InternalDBSchemaGen.g:3897:1: rule__View__Group__2 : rule__View__Group__2__Impl rule__View__Group__3 ;
    public final void rule__View__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3901:1: ( rule__View__Group__2__Impl rule__View__Group__3 )
            // InternalDBSchemaGen.g:3902:2: rule__View__Group__2__Impl rule__View__Group__3
            {
            pushFollow(FOLLOW_35);
            rule__View__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__2"


    // $ANTLR start "rule__View__Group__2__Impl"
    // InternalDBSchemaGen.g:3909:1: rule__View__Group__2__Impl : ( '{' ) ;
    public final void rule__View__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3913:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:3914:1: ( '{' )
            {
            // InternalDBSchemaGen.g:3914:1: ( '{' )
            // InternalDBSchemaGen.g:3915:2: '{'
            {
             before(grammarAccess.getViewAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__2__Impl"


    // $ANTLR start "rule__View__Group__3"
    // InternalDBSchemaGen.g:3924:1: rule__View__Group__3 : rule__View__Group__3__Impl rule__View__Group__4 ;
    public final void rule__View__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3928:1: ( rule__View__Group__3__Impl rule__View__Group__4 )
            // InternalDBSchemaGen.g:3929:2: rule__View__Group__3__Impl rule__View__Group__4
            {
            pushFollow(FOLLOW_12);
            rule__View__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__3"


    // $ANTLR start "rule__View__Group__3__Impl"
    // InternalDBSchemaGen.g:3936:1: rule__View__Group__3__Impl : ( 'select' ) ;
    public final void rule__View__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3940:1: ( ( 'select' ) )
            // InternalDBSchemaGen.g:3941:1: ( 'select' )
            {
            // InternalDBSchemaGen.g:3941:1: ( 'select' )
            // InternalDBSchemaGen.g:3942:2: 'select'
            {
             before(grammarAccess.getViewAccess().getSelectKeyword_3()); 
            match(input,64,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getSelectKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__3__Impl"


    // $ANTLR start "rule__View__Group__4"
    // InternalDBSchemaGen.g:3951:1: rule__View__Group__4 : rule__View__Group__4__Impl rule__View__Group__5 ;
    public final void rule__View__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3955:1: ( rule__View__Group__4__Impl rule__View__Group__5 )
            // InternalDBSchemaGen.g:3956:2: rule__View__Group__4__Impl rule__View__Group__5
            {
            pushFollow(FOLLOW_36);
            rule__View__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__4"


    // $ANTLR start "rule__View__Group__4__Impl"
    // InternalDBSchemaGen.g:3963:1: rule__View__Group__4__Impl : ( ( rule__View__QueryAssignment_4 ) ) ;
    public final void rule__View__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3967:1: ( ( ( rule__View__QueryAssignment_4 ) ) )
            // InternalDBSchemaGen.g:3968:1: ( ( rule__View__QueryAssignment_4 ) )
            {
            // InternalDBSchemaGen.g:3968:1: ( ( rule__View__QueryAssignment_4 ) )
            // InternalDBSchemaGen.g:3969:2: ( rule__View__QueryAssignment_4 )
            {
             before(grammarAccess.getViewAccess().getQueryAssignment_4()); 
            // InternalDBSchemaGen.g:3970:2: ( rule__View__QueryAssignment_4 )
            // InternalDBSchemaGen.g:3970:3: rule__View__QueryAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__View__QueryAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getViewAccess().getQueryAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__4__Impl"


    // $ANTLR start "rule__View__Group__5"
    // InternalDBSchemaGen.g:3978:1: rule__View__Group__5 : rule__View__Group__5__Impl rule__View__Group__6 ;
    public final void rule__View__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3982:1: ( rule__View__Group__5__Impl rule__View__Group__6 )
            // InternalDBSchemaGen.g:3983:2: rule__View__Group__5__Impl rule__View__Group__6
            {
            pushFollow(FOLLOW_36);
            rule__View__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__5"


    // $ANTLR start "rule__View__Group__5__Impl"
    // InternalDBSchemaGen.g:3990:1: rule__View__Group__5__Impl : ( ( rule__View__Group_5__0 )? ) ;
    public final void rule__View__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:3994:1: ( ( ( rule__View__Group_5__0 )? ) )
            // InternalDBSchemaGen.g:3995:1: ( ( rule__View__Group_5__0 )? )
            {
            // InternalDBSchemaGen.g:3995:1: ( ( rule__View__Group_5__0 )? )
            // InternalDBSchemaGen.g:3996:2: ( rule__View__Group_5__0 )?
            {
             before(grammarAccess.getViewAccess().getGroup_5()); 
            // InternalDBSchemaGen.g:3997:2: ( rule__View__Group_5__0 )?
            int alt30=2;
            int LA30_0 = input.LA(1);

            if ( (LA30_0==65) ) {
                alt30=1;
            }
            switch (alt30) {
                case 1 :
                    // InternalDBSchemaGen.g:3997:3: rule__View__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__View__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getViewAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__5__Impl"


    // $ANTLR start "rule__View__Group__6"
    // InternalDBSchemaGen.g:4005:1: rule__View__Group__6 : rule__View__Group__6__Impl ;
    public final void rule__View__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4009:1: ( rule__View__Group__6__Impl )
            // InternalDBSchemaGen.g:4010:2: rule__View__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__View__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__6"


    // $ANTLR start "rule__View__Group__6__Impl"
    // InternalDBSchemaGen.g:4016:1: rule__View__Group__6__Impl : ( '}' ) ;
    public final void rule__View__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4020:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:4021:1: ( '}' )
            {
            // InternalDBSchemaGen.g:4021:1: ( '}' )
            // InternalDBSchemaGen.g:4022:2: '}'
            {
             before(grammarAccess.getViewAccess().getRightCurlyBracketKeyword_6()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getRightCurlyBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group__6__Impl"


    // $ANTLR start "rule__View__Group_5__0"
    // InternalDBSchemaGen.g:4032:1: rule__View__Group_5__0 : rule__View__Group_5__0__Impl rule__View__Group_5__1 ;
    public final void rule__View__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4036:1: ( rule__View__Group_5__0__Impl rule__View__Group_5__1 )
            // InternalDBSchemaGen.g:4037:2: rule__View__Group_5__0__Impl rule__View__Group_5__1
            {
            pushFollow(FOLLOW_37);
            rule__View__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__View__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group_5__0"


    // $ANTLR start "rule__View__Group_5__0__Impl"
    // InternalDBSchemaGen.g:4044:1: rule__View__Group_5__0__Impl : ( 'materialized' ) ;
    public final void rule__View__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4048:1: ( ( 'materialized' ) )
            // InternalDBSchemaGen.g:4049:1: ( 'materialized' )
            {
            // InternalDBSchemaGen.g:4049:1: ( 'materialized' )
            // InternalDBSchemaGen.g:4050:2: 'materialized'
            {
             before(grammarAccess.getViewAccess().getMaterializedKeyword_5_0()); 
            match(input,65,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getMaterializedKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group_5__0__Impl"


    // $ANTLR start "rule__View__Group_5__1"
    // InternalDBSchemaGen.g:4059:1: rule__View__Group_5__1 : rule__View__Group_5__1__Impl ;
    public final void rule__View__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4063:1: ( rule__View__Group_5__1__Impl )
            // InternalDBSchemaGen.g:4064:2: rule__View__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__View__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group_5__1"


    // $ANTLR start "rule__View__Group_5__1__Impl"
    // InternalDBSchemaGen.g:4070:1: rule__View__Group_5__1__Impl : ( ( rule__View__IsMaterializedAssignment_5_1 ) ) ;
    public final void rule__View__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4074:1: ( ( ( rule__View__IsMaterializedAssignment_5_1 ) ) )
            // InternalDBSchemaGen.g:4075:1: ( ( rule__View__IsMaterializedAssignment_5_1 ) )
            {
            // InternalDBSchemaGen.g:4075:1: ( ( rule__View__IsMaterializedAssignment_5_1 ) )
            // InternalDBSchemaGen.g:4076:2: ( rule__View__IsMaterializedAssignment_5_1 )
            {
             before(grammarAccess.getViewAccess().getIsMaterializedAssignment_5_1()); 
            // InternalDBSchemaGen.g:4077:2: ( rule__View__IsMaterializedAssignment_5_1 )
            // InternalDBSchemaGen.g:4077:3: rule__View__IsMaterializedAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__View__IsMaterializedAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getViewAccess().getIsMaterializedAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__Group_5__1__Impl"


    // $ANTLR start "rule__Sequence__Group__0"
    // InternalDBSchemaGen.g:4086:1: rule__Sequence__Group__0 : rule__Sequence__Group__0__Impl rule__Sequence__Group__1 ;
    public final void rule__Sequence__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4090:1: ( rule__Sequence__Group__0__Impl rule__Sequence__Group__1 )
            // InternalDBSchemaGen.g:4091:2: rule__Sequence__Group__0__Impl rule__Sequence__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Sequence__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__0"


    // $ANTLR start "rule__Sequence__Group__0__Impl"
    // InternalDBSchemaGen.g:4098:1: rule__Sequence__Group__0__Impl : ( 'sequence' ) ;
    public final void rule__Sequence__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4102:1: ( ( 'sequence' ) )
            // InternalDBSchemaGen.g:4103:1: ( 'sequence' )
            {
            // InternalDBSchemaGen.g:4103:1: ( 'sequence' )
            // InternalDBSchemaGen.g:4104:2: 'sequence'
            {
             before(grammarAccess.getSequenceAccess().getSequenceKeyword_0()); 
            match(input,66,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getSequenceKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__0__Impl"


    // $ANTLR start "rule__Sequence__Group__1"
    // InternalDBSchemaGen.g:4113:1: rule__Sequence__Group__1 : rule__Sequence__Group__1__Impl rule__Sequence__Group__2 ;
    public final void rule__Sequence__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4117:1: ( rule__Sequence__Group__1__Impl rule__Sequence__Group__2 )
            // InternalDBSchemaGen.g:4118:2: rule__Sequence__Group__1__Impl rule__Sequence__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__Sequence__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__1"


    // $ANTLR start "rule__Sequence__Group__1__Impl"
    // InternalDBSchemaGen.g:4125:1: rule__Sequence__Group__1__Impl : ( ( rule__Sequence__NameAssignment_1 ) ) ;
    public final void rule__Sequence__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4129:1: ( ( ( rule__Sequence__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:4130:1: ( ( rule__Sequence__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:4130:1: ( ( rule__Sequence__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:4131:2: ( rule__Sequence__NameAssignment_1 )
            {
             before(grammarAccess.getSequenceAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:4132:2: ( rule__Sequence__NameAssignment_1 )
            // InternalDBSchemaGen.g:4132:3: rule__Sequence__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__1__Impl"


    // $ANTLR start "rule__Sequence__Group__2"
    // InternalDBSchemaGen.g:4140:1: rule__Sequence__Group__2 : rule__Sequence__Group__2__Impl rule__Sequence__Group__3 ;
    public final void rule__Sequence__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4144:1: ( rule__Sequence__Group__2__Impl rule__Sequence__Group__3 )
            // InternalDBSchemaGen.g:4145:2: rule__Sequence__Group__2__Impl rule__Sequence__Group__3
            {
            pushFollow(FOLLOW_38);
            rule__Sequence__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__2"


    // $ANTLR start "rule__Sequence__Group__2__Impl"
    // InternalDBSchemaGen.g:4152:1: rule__Sequence__Group__2__Impl : ( '{' ) ;
    public final void rule__Sequence__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4156:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:4157:1: ( '{' )
            {
            // InternalDBSchemaGen.g:4157:1: ( '{' )
            // InternalDBSchemaGen.g:4158:2: '{'
            {
             before(grammarAccess.getSequenceAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__2__Impl"


    // $ANTLR start "rule__Sequence__Group__3"
    // InternalDBSchemaGen.g:4167:1: rule__Sequence__Group__3 : rule__Sequence__Group__3__Impl rule__Sequence__Group__4 ;
    public final void rule__Sequence__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4171:1: ( rule__Sequence__Group__3__Impl rule__Sequence__Group__4 )
            // InternalDBSchemaGen.g:4172:2: rule__Sequence__Group__3__Impl rule__Sequence__Group__4
            {
            pushFollow(FOLLOW_16);
            rule__Sequence__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__3"


    // $ANTLR start "rule__Sequence__Group__3__Impl"
    // InternalDBSchemaGen.g:4179:1: rule__Sequence__Group__3__Impl : ( 'start' ) ;
    public final void rule__Sequence__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4183:1: ( ( 'start' ) )
            // InternalDBSchemaGen.g:4184:1: ( 'start' )
            {
            // InternalDBSchemaGen.g:4184:1: ( 'start' )
            // InternalDBSchemaGen.g:4185:2: 'start'
            {
             before(grammarAccess.getSequenceAccess().getStartKeyword_3()); 
            match(input,67,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getStartKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__3__Impl"


    // $ANTLR start "rule__Sequence__Group__4"
    // InternalDBSchemaGen.g:4194:1: rule__Sequence__Group__4 : rule__Sequence__Group__4__Impl rule__Sequence__Group__5 ;
    public final void rule__Sequence__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4198:1: ( rule__Sequence__Group__4__Impl rule__Sequence__Group__5 )
            // InternalDBSchemaGen.g:4199:2: rule__Sequence__Group__4__Impl rule__Sequence__Group__5
            {
            pushFollow(FOLLOW_39);
            rule__Sequence__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__4"


    // $ANTLR start "rule__Sequence__Group__4__Impl"
    // InternalDBSchemaGen.g:4206:1: rule__Sequence__Group__4__Impl : ( ( rule__Sequence__StartAssignment_4 ) ) ;
    public final void rule__Sequence__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4210:1: ( ( ( rule__Sequence__StartAssignment_4 ) ) )
            // InternalDBSchemaGen.g:4211:1: ( ( rule__Sequence__StartAssignment_4 ) )
            {
            // InternalDBSchemaGen.g:4211:1: ( ( rule__Sequence__StartAssignment_4 ) )
            // InternalDBSchemaGen.g:4212:2: ( rule__Sequence__StartAssignment_4 )
            {
             before(grammarAccess.getSequenceAccess().getStartAssignment_4()); 
            // InternalDBSchemaGen.g:4213:2: ( rule__Sequence__StartAssignment_4 )
            // InternalDBSchemaGen.g:4213:3: rule__Sequence__StartAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__StartAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getStartAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__4__Impl"


    // $ANTLR start "rule__Sequence__Group__5"
    // InternalDBSchemaGen.g:4221:1: rule__Sequence__Group__5 : rule__Sequence__Group__5__Impl rule__Sequence__Group__6 ;
    public final void rule__Sequence__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4225:1: ( rule__Sequence__Group__5__Impl rule__Sequence__Group__6 )
            // InternalDBSchemaGen.g:4226:2: rule__Sequence__Group__5__Impl rule__Sequence__Group__6
            {
            pushFollow(FOLLOW_16);
            rule__Sequence__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__5"


    // $ANTLR start "rule__Sequence__Group__5__Impl"
    // InternalDBSchemaGen.g:4233:1: rule__Sequence__Group__5__Impl : ( 'increment' ) ;
    public final void rule__Sequence__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4237:1: ( ( 'increment' ) )
            // InternalDBSchemaGen.g:4238:1: ( 'increment' )
            {
            // InternalDBSchemaGen.g:4238:1: ( 'increment' )
            // InternalDBSchemaGen.g:4239:2: 'increment'
            {
             before(grammarAccess.getSequenceAccess().getIncrementKeyword_5()); 
            match(input,68,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getIncrementKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__5__Impl"


    // $ANTLR start "rule__Sequence__Group__6"
    // InternalDBSchemaGen.g:4248:1: rule__Sequence__Group__6 : rule__Sequence__Group__6__Impl rule__Sequence__Group__7 ;
    public final void rule__Sequence__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4252:1: ( rule__Sequence__Group__6__Impl rule__Sequence__Group__7 )
            // InternalDBSchemaGen.g:4253:2: rule__Sequence__Group__6__Impl rule__Sequence__Group__7
            {
            pushFollow(FOLLOW_40);
            rule__Sequence__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__6"


    // $ANTLR start "rule__Sequence__Group__6__Impl"
    // InternalDBSchemaGen.g:4260:1: rule__Sequence__Group__6__Impl : ( ( rule__Sequence__IncrementAssignment_6 ) ) ;
    public final void rule__Sequence__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4264:1: ( ( ( rule__Sequence__IncrementAssignment_6 ) ) )
            // InternalDBSchemaGen.g:4265:1: ( ( rule__Sequence__IncrementAssignment_6 ) )
            {
            // InternalDBSchemaGen.g:4265:1: ( ( rule__Sequence__IncrementAssignment_6 ) )
            // InternalDBSchemaGen.g:4266:2: ( rule__Sequence__IncrementAssignment_6 )
            {
             before(grammarAccess.getSequenceAccess().getIncrementAssignment_6()); 
            // InternalDBSchemaGen.g:4267:2: ( rule__Sequence__IncrementAssignment_6 )
            // InternalDBSchemaGen.g:4267:3: rule__Sequence__IncrementAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__IncrementAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getIncrementAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__6__Impl"


    // $ANTLR start "rule__Sequence__Group__7"
    // InternalDBSchemaGen.g:4275:1: rule__Sequence__Group__7 : rule__Sequence__Group__7__Impl rule__Sequence__Group__8 ;
    public final void rule__Sequence__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4279:1: ( rule__Sequence__Group__7__Impl rule__Sequence__Group__8 )
            // InternalDBSchemaGen.g:4280:2: rule__Sequence__Group__7__Impl rule__Sequence__Group__8
            {
            pushFollow(FOLLOW_40);
            rule__Sequence__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__7"


    // $ANTLR start "rule__Sequence__Group__7__Impl"
    // InternalDBSchemaGen.g:4287:1: rule__Sequence__Group__7__Impl : ( ( rule__Sequence__Group_7__0 )? ) ;
    public final void rule__Sequence__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4291:1: ( ( ( rule__Sequence__Group_7__0 )? ) )
            // InternalDBSchemaGen.g:4292:1: ( ( rule__Sequence__Group_7__0 )? )
            {
            // InternalDBSchemaGen.g:4292:1: ( ( rule__Sequence__Group_7__0 )? )
            // InternalDBSchemaGen.g:4293:2: ( rule__Sequence__Group_7__0 )?
            {
             before(grammarAccess.getSequenceAccess().getGroup_7()); 
            // InternalDBSchemaGen.g:4294:2: ( rule__Sequence__Group_7__0 )?
            int alt31=2;
            int LA31_0 = input.LA(1);

            if ( (LA31_0==69) ) {
                alt31=1;
            }
            switch (alt31) {
                case 1 :
                    // InternalDBSchemaGen.g:4294:3: rule__Sequence__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Sequence__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getSequenceAccess().getGroup_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__7__Impl"


    // $ANTLR start "rule__Sequence__Group__8"
    // InternalDBSchemaGen.g:4302:1: rule__Sequence__Group__8 : rule__Sequence__Group__8__Impl rule__Sequence__Group__9 ;
    public final void rule__Sequence__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4306:1: ( rule__Sequence__Group__8__Impl rule__Sequence__Group__9 )
            // InternalDBSchemaGen.g:4307:2: rule__Sequence__Group__8__Impl rule__Sequence__Group__9
            {
            pushFollow(FOLLOW_40);
            rule__Sequence__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__8"


    // $ANTLR start "rule__Sequence__Group__8__Impl"
    // InternalDBSchemaGen.g:4314:1: rule__Sequence__Group__8__Impl : ( ( rule__Sequence__Group_8__0 )? ) ;
    public final void rule__Sequence__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4318:1: ( ( ( rule__Sequence__Group_8__0 )? ) )
            // InternalDBSchemaGen.g:4319:1: ( ( rule__Sequence__Group_8__0 )? )
            {
            // InternalDBSchemaGen.g:4319:1: ( ( rule__Sequence__Group_8__0 )? )
            // InternalDBSchemaGen.g:4320:2: ( rule__Sequence__Group_8__0 )?
            {
             before(grammarAccess.getSequenceAccess().getGroup_8()); 
            // InternalDBSchemaGen.g:4321:2: ( rule__Sequence__Group_8__0 )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==70) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalDBSchemaGen.g:4321:3: rule__Sequence__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Sequence__Group_8__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getSequenceAccess().getGroup_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__8__Impl"


    // $ANTLR start "rule__Sequence__Group__9"
    // InternalDBSchemaGen.g:4329:1: rule__Sequence__Group__9 : rule__Sequence__Group__9__Impl rule__Sequence__Group__10 ;
    public final void rule__Sequence__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4333:1: ( rule__Sequence__Group__9__Impl rule__Sequence__Group__10 )
            // InternalDBSchemaGen.g:4334:2: rule__Sequence__Group__9__Impl rule__Sequence__Group__10
            {
            pushFollow(FOLLOW_40);
            rule__Sequence__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__9"


    // $ANTLR start "rule__Sequence__Group__9__Impl"
    // InternalDBSchemaGen.g:4341:1: rule__Sequence__Group__9__Impl : ( ( rule__Sequence__Group_9__0 )? ) ;
    public final void rule__Sequence__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4345:1: ( ( ( rule__Sequence__Group_9__0 )? ) )
            // InternalDBSchemaGen.g:4346:1: ( ( rule__Sequence__Group_9__0 )? )
            {
            // InternalDBSchemaGen.g:4346:1: ( ( rule__Sequence__Group_9__0 )? )
            // InternalDBSchemaGen.g:4347:2: ( rule__Sequence__Group_9__0 )?
            {
             before(grammarAccess.getSequenceAccess().getGroup_9()); 
            // InternalDBSchemaGen.g:4348:2: ( rule__Sequence__Group_9__0 )?
            int alt33=2;
            int LA33_0 = input.LA(1);

            if ( (LA33_0==71) ) {
                alt33=1;
            }
            switch (alt33) {
                case 1 :
                    // InternalDBSchemaGen.g:4348:3: rule__Sequence__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Sequence__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getSequenceAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__9__Impl"


    // $ANTLR start "rule__Sequence__Group__10"
    // InternalDBSchemaGen.g:4356:1: rule__Sequence__Group__10 : rule__Sequence__Group__10__Impl ;
    public final void rule__Sequence__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4360:1: ( rule__Sequence__Group__10__Impl )
            // InternalDBSchemaGen.g:4361:2: rule__Sequence__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__Group__10__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__10"


    // $ANTLR start "rule__Sequence__Group__10__Impl"
    // InternalDBSchemaGen.g:4367:1: rule__Sequence__Group__10__Impl : ( '}' ) ;
    public final void rule__Sequence__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4371:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:4372:1: ( '}' )
            {
            // InternalDBSchemaGen.g:4372:1: ( '}' )
            // InternalDBSchemaGen.g:4373:2: '}'
            {
             before(grammarAccess.getSequenceAccess().getRightCurlyBracketKeyword_10()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getRightCurlyBracketKeyword_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group__10__Impl"


    // $ANTLR start "rule__Sequence__Group_7__0"
    // InternalDBSchemaGen.g:4383:1: rule__Sequence__Group_7__0 : rule__Sequence__Group_7__0__Impl rule__Sequence__Group_7__1 ;
    public final void rule__Sequence__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4387:1: ( rule__Sequence__Group_7__0__Impl rule__Sequence__Group_7__1 )
            // InternalDBSchemaGen.g:4388:2: rule__Sequence__Group_7__0__Impl rule__Sequence__Group_7__1
            {
            pushFollow(FOLLOW_16);
            rule__Sequence__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group_7__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_7__0"


    // $ANTLR start "rule__Sequence__Group_7__0__Impl"
    // InternalDBSchemaGen.g:4395:1: rule__Sequence__Group_7__0__Impl : ( 'min_value' ) ;
    public final void rule__Sequence__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4399:1: ( ( 'min_value' ) )
            // InternalDBSchemaGen.g:4400:1: ( 'min_value' )
            {
            // InternalDBSchemaGen.g:4400:1: ( 'min_value' )
            // InternalDBSchemaGen.g:4401:2: 'min_value'
            {
             before(grammarAccess.getSequenceAccess().getMin_valueKeyword_7_0()); 
            match(input,69,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getMin_valueKeyword_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_7__0__Impl"


    // $ANTLR start "rule__Sequence__Group_7__1"
    // InternalDBSchemaGen.g:4410:1: rule__Sequence__Group_7__1 : rule__Sequence__Group_7__1__Impl ;
    public final void rule__Sequence__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4414:1: ( rule__Sequence__Group_7__1__Impl )
            // InternalDBSchemaGen.g:4415:2: rule__Sequence__Group_7__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__Group_7__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_7__1"


    // $ANTLR start "rule__Sequence__Group_7__1__Impl"
    // InternalDBSchemaGen.g:4421:1: rule__Sequence__Group_7__1__Impl : ( ( rule__Sequence__MinValueAssignment_7_1 ) ) ;
    public final void rule__Sequence__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4425:1: ( ( ( rule__Sequence__MinValueAssignment_7_1 ) ) )
            // InternalDBSchemaGen.g:4426:1: ( ( rule__Sequence__MinValueAssignment_7_1 ) )
            {
            // InternalDBSchemaGen.g:4426:1: ( ( rule__Sequence__MinValueAssignment_7_1 ) )
            // InternalDBSchemaGen.g:4427:2: ( rule__Sequence__MinValueAssignment_7_1 )
            {
             before(grammarAccess.getSequenceAccess().getMinValueAssignment_7_1()); 
            // InternalDBSchemaGen.g:4428:2: ( rule__Sequence__MinValueAssignment_7_1 )
            // InternalDBSchemaGen.g:4428:3: rule__Sequence__MinValueAssignment_7_1
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__MinValueAssignment_7_1();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getMinValueAssignment_7_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_7__1__Impl"


    // $ANTLR start "rule__Sequence__Group_8__0"
    // InternalDBSchemaGen.g:4437:1: rule__Sequence__Group_8__0 : rule__Sequence__Group_8__0__Impl rule__Sequence__Group_8__1 ;
    public final void rule__Sequence__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4441:1: ( rule__Sequence__Group_8__0__Impl rule__Sequence__Group_8__1 )
            // InternalDBSchemaGen.g:4442:2: rule__Sequence__Group_8__0__Impl rule__Sequence__Group_8__1
            {
            pushFollow(FOLLOW_16);
            rule__Sequence__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_8__0"


    // $ANTLR start "rule__Sequence__Group_8__0__Impl"
    // InternalDBSchemaGen.g:4449:1: rule__Sequence__Group_8__0__Impl : ( 'max_value' ) ;
    public final void rule__Sequence__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4453:1: ( ( 'max_value' ) )
            // InternalDBSchemaGen.g:4454:1: ( 'max_value' )
            {
            // InternalDBSchemaGen.g:4454:1: ( 'max_value' )
            // InternalDBSchemaGen.g:4455:2: 'max_value'
            {
             before(grammarAccess.getSequenceAccess().getMax_valueKeyword_8_0()); 
            match(input,70,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getMax_valueKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_8__0__Impl"


    // $ANTLR start "rule__Sequence__Group_8__1"
    // InternalDBSchemaGen.g:4464:1: rule__Sequence__Group_8__1 : rule__Sequence__Group_8__1__Impl ;
    public final void rule__Sequence__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4468:1: ( rule__Sequence__Group_8__1__Impl )
            // InternalDBSchemaGen.g:4469:2: rule__Sequence__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_8__1"


    // $ANTLR start "rule__Sequence__Group_8__1__Impl"
    // InternalDBSchemaGen.g:4475:1: rule__Sequence__Group_8__1__Impl : ( ( rule__Sequence__MaxValueAssignment_8_1 ) ) ;
    public final void rule__Sequence__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4479:1: ( ( ( rule__Sequence__MaxValueAssignment_8_1 ) ) )
            // InternalDBSchemaGen.g:4480:1: ( ( rule__Sequence__MaxValueAssignment_8_1 ) )
            {
            // InternalDBSchemaGen.g:4480:1: ( ( rule__Sequence__MaxValueAssignment_8_1 ) )
            // InternalDBSchemaGen.g:4481:2: ( rule__Sequence__MaxValueAssignment_8_1 )
            {
             before(grammarAccess.getSequenceAccess().getMaxValueAssignment_8_1()); 
            // InternalDBSchemaGen.g:4482:2: ( rule__Sequence__MaxValueAssignment_8_1 )
            // InternalDBSchemaGen.g:4482:3: rule__Sequence__MaxValueAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__MaxValueAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getMaxValueAssignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_8__1__Impl"


    // $ANTLR start "rule__Sequence__Group_9__0"
    // InternalDBSchemaGen.g:4491:1: rule__Sequence__Group_9__0 : rule__Sequence__Group_9__0__Impl rule__Sequence__Group_9__1 ;
    public final void rule__Sequence__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4495:1: ( rule__Sequence__Group_9__0__Impl rule__Sequence__Group_9__1 )
            // InternalDBSchemaGen.g:4496:2: rule__Sequence__Group_9__0__Impl rule__Sequence__Group_9__1
            {
            pushFollow(FOLLOW_37);
            rule__Sequence__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Sequence__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_9__0"


    // $ANTLR start "rule__Sequence__Group_9__0__Impl"
    // InternalDBSchemaGen.g:4503:1: rule__Sequence__Group_9__0__Impl : ( 'cycle' ) ;
    public final void rule__Sequence__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4507:1: ( ( 'cycle' ) )
            // InternalDBSchemaGen.g:4508:1: ( 'cycle' )
            {
            // InternalDBSchemaGen.g:4508:1: ( 'cycle' )
            // InternalDBSchemaGen.g:4509:2: 'cycle'
            {
             before(grammarAccess.getSequenceAccess().getCycleKeyword_9_0()); 
            match(input,71,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getCycleKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_9__0__Impl"


    // $ANTLR start "rule__Sequence__Group_9__1"
    // InternalDBSchemaGen.g:4518:1: rule__Sequence__Group_9__1 : rule__Sequence__Group_9__1__Impl ;
    public final void rule__Sequence__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4522:1: ( rule__Sequence__Group_9__1__Impl )
            // InternalDBSchemaGen.g:4523:2: rule__Sequence__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_9__1"


    // $ANTLR start "rule__Sequence__Group_9__1__Impl"
    // InternalDBSchemaGen.g:4529:1: rule__Sequence__Group_9__1__Impl : ( ( rule__Sequence__CycleEnabledAssignment_9_1 ) ) ;
    public final void rule__Sequence__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4533:1: ( ( ( rule__Sequence__CycleEnabledAssignment_9_1 ) ) )
            // InternalDBSchemaGen.g:4534:1: ( ( rule__Sequence__CycleEnabledAssignment_9_1 ) )
            {
            // InternalDBSchemaGen.g:4534:1: ( ( rule__Sequence__CycleEnabledAssignment_9_1 ) )
            // InternalDBSchemaGen.g:4535:2: ( rule__Sequence__CycleEnabledAssignment_9_1 )
            {
             before(grammarAccess.getSequenceAccess().getCycleEnabledAssignment_9_1()); 
            // InternalDBSchemaGen.g:4536:2: ( rule__Sequence__CycleEnabledAssignment_9_1 )
            // InternalDBSchemaGen.g:4536:3: rule__Sequence__CycleEnabledAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__Sequence__CycleEnabledAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getSequenceAccess().getCycleEnabledAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__Group_9__1__Impl"


    // $ANTLR start "rule__Index__Group__0"
    // InternalDBSchemaGen.g:4545:1: rule__Index__Group__0 : rule__Index__Group__0__Impl rule__Index__Group__1 ;
    public final void rule__Index__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4549:1: ( rule__Index__Group__0__Impl rule__Index__Group__1 )
            // InternalDBSchemaGen.g:4550:2: rule__Index__Group__0__Impl rule__Index__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Index__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__0"


    // $ANTLR start "rule__Index__Group__0__Impl"
    // InternalDBSchemaGen.g:4557:1: rule__Index__Group__0__Impl : ( 'index' ) ;
    public final void rule__Index__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4561:1: ( ( 'index' ) )
            // InternalDBSchemaGen.g:4562:1: ( 'index' )
            {
            // InternalDBSchemaGen.g:4562:1: ( 'index' )
            // InternalDBSchemaGen.g:4563:2: 'index'
            {
             before(grammarAccess.getIndexAccess().getIndexKeyword_0()); 
            match(input,72,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getIndexKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__0__Impl"


    // $ANTLR start "rule__Index__Group__1"
    // InternalDBSchemaGen.g:4572:1: rule__Index__Group__1 : rule__Index__Group__1__Impl rule__Index__Group__2 ;
    public final void rule__Index__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4576:1: ( rule__Index__Group__1__Impl rule__Index__Group__2 )
            // InternalDBSchemaGen.g:4577:2: rule__Index__Group__1__Impl rule__Index__Group__2
            {
            pushFollow(FOLLOW_41);
            rule__Index__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__1"


    // $ANTLR start "rule__Index__Group__1__Impl"
    // InternalDBSchemaGen.g:4584:1: rule__Index__Group__1__Impl : ( ( rule__Index__NameAssignment_1 ) ) ;
    public final void rule__Index__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4588:1: ( ( ( rule__Index__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:4589:1: ( ( rule__Index__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:4589:1: ( ( rule__Index__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:4590:2: ( rule__Index__NameAssignment_1 )
            {
             before(grammarAccess.getIndexAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:4591:2: ( rule__Index__NameAssignment_1 )
            // InternalDBSchemaGen.g:4591:3: rule__Index__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Index__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getIndexAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__1__Impl"


    // $ANTLR start "rule__Index__Group__2"
    // InternalDBSchemaGen.g:4599:1: rule__Index__Group__2 : rule__Index__Group__2__Impl rule__Index__Group__3 ;
    public final void rule__Index__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4603:1: ( rule__Index__Group__2__Impl rule__Index__Group__3 )
            // InternalDBSchemaGen.g:4604:2: rule__Index__Group__2__Impl rule__Index__Group__3
            {
            pushFollow(FOLLOW_3);
            rule__Index__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__2"


    // $ANTLR start "rule__Index__Group__2__Impl"
    // InternalDBSchemaGen.g:4611:1: rule__Index__Group__2__Impl : ( 'on' ) ;
    public final void rule__Index__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4615:1: ( ( 'on' ) )
            // InternalDBSchemaGen.g:4616:1: ( 'on' )
            {
            // InternalDBSchemaGen.g:4616:1: ( 'on' )
            // InternalDBSchemaGen.g:4617:2: 'on'
            {
             before(grammarAccess.getIndexAccess().getOnKeyword_2()); 
            match(input,73,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getOnKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__2__Impl"


    // $ANTLR start "rule__Index__Group__3"
    // InternalDBSchemaGen.g:4626:1: rule__Index__Group__3 : rule__Index__Group__3__Impl rule__Index__Group__4 ;
    public final void rule__Index__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4630:1: ( rule__Index__Group__3__Impl rule__Index__Group__4 )
            // InternalDBSchemaGen.g:4631:2: rule__Index__Group__3__Impl rule__Index__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__Index__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__3"


    // $ANTLR start "rule__Index__Group__3__Impl"
    // InternalDBSchemaGen.g:4638:1: rule__Index__Group__3__Impl : ( ( rule__Index__TableAssignment_3 ) ) ;
    public final void rule__Index__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4642:1: ( ( ( rule__Index__TableAssignment_3 ) ) )
            // InternalDBSchemaGen.g:4643:1: ( ( rule__Index__TableAssignment_3 ) )
            {
            // InternalDBSchemaGen.g:4643:1: ( ( rule__Index__TableAssignment_3 ) )
            // InternalDBSchemaGen.g:4644:2: ( rule__Index__TableAssignment_3 )
            {
             before(grammarAccess.getIndexAccess().getTableAssignment_3()); 
            // InternalDBSchemaGen.g:4645:2: ( rule__Index__TableAssignment_3 )
            // InternalDBSchemaGen.g:4645:3: rule__Index__TableAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Index__TableAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getIndexAccess().getTableAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__3__Impl"


    // $ANTLR start "rule__Index__Group__4"
    // InternalDBSchemaGen.g:4653:1: rule__Index__Group__4 : rule__Index__Group__4__Impl rule__Index__Group__5 ;
    public final void rule__Index__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4657:1: ( rule__Index__Group__4__Impl rule__Index__Group__5 )
            // InternalDBSchemaGen.g:4658:2: rule__Index__Group__4__Impl rule__Index__Group__5
            {
            pushFollow(FOLLOW_42);
            rule__Index__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__4"


    // $ANTLR start "rule__Index__Group__4__Impl"
    // InternalDBSchemaGen.g:4665:1: rule__Index__Group__4__Impl : ( '{' ) ;
    public final void rule__Index__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4669:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:4670:1: ( '{' )
            {
            // InternalDBSchemaGen.g:4670:1: ( '{' )
            // InternalDBSchemaGen.g:4671:2: '{'
            {
             before(grammarAccess.getIndexAccess().getLeftCurlyBracketKeyword_4()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getLeftCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__4__Impl"


    // $ANTLR start "rule__Index__Group__5"
    // InternalDBSchemaGen.g:4680:1: rule__Index__Group__5 : rule__Index__Group__5__Impl rule__Index__Group__6 ;
    public final void rule__Index__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4684:1: ( rule__Index__Group__5__Impl rule__Index__Group__6 )
            // InternalDBSchemaGen.g:4685:2: rule__Index__Group__5__Impl rule__Index__Group__6
            {
            pushFollow(FOLLOW_23);
            rule__Index__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__5"


    // $ANTLR start "rule__Index__Group__5__Impl"
    // InternalDBSchemaGen.g:4692:1: rule__Index__Group__5__Impl : ( 'columns' ) ;
    public final void rule__Index__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4696:1: ( ( 'columns' ) )
            // InternalDBSchemaGen.g:4697:1: ( 'columns' )
            {
            // InternalDBSchemaGen.g:4697:1: ( 'columns' )
            // InternalDBSchemaGen.g:4698:2: 'columns'
            {
             before(grammarAccess.getIndexAccess().getColumnsKeyword_5()); 
            match(input,74,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getColumnsKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__5__Impl"


    // $ANTLR start "rule__Index__Group__6"
    // InternalDBSchemaGen.g:4707:1: rule__Index__Group__6 : rule__Index__Group__6__Impl rule__Index__Group__7 ;
    public final void rule__Index__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4711:1: ( rule__Index__Group__6__Impl rule__Index__Group__7 )
            // InternalDBSchemaGen.g:4712:2: rule__Index__Group__6__Impl rule__Index__Group__7
            {
            pushFollow(FOLLOW_3);
            rule__Index__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__6"


    // $ANTLR start "rule__Index__Group__6__Impl"
    // InternalDBSchemaGen.g:4719:1: rule__Index__Group__6__Impl : ( '(' ) ;
    public final void rule__Index__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4723:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:4724:1: ( '(' )
            {
            // InternalDBSchemaGen.g:4724:1: ( '(' )
            // InternalDBSchemaGen.g:4725:2: '('
            {
             before(grammarAccess.getIndexAccess().getLeftParenthesisKeyword_6()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getLeftParenthesisKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__6__Impl"


    // $ANTLR start "rule__Index__Group__7"
    // InternalDBSchemaGen.g:4734:1: rule__Index__Group__7 : rule__Index__Group__7__Impl rule__Index__Group__8 ;
    public final void rule__Index__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4738:1: ( rule__Index__Group__7__Impl rule__Index__Group__8 )
            // InternalDBSchemaGen.g:4739:2: rule__Index__Group__7__Impl rule__Index__Group__8
            {
            pushFollow(FOLLOW_24);
            rule__Index__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__7"


    // $ANTLR start "rule__Index__Group__7__Impl"
    // InternalDBSchemaGen.g:4746:1: rule__Index__Group__7__Impl : ( ( rule__Index__ColumnsAssignment_7 ) ) ;
    public final void rule__Index__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4750:1: ( ( ( rule__Index__ColumnsAssignment_7 ) ) )
            // InternalDBSchemaGen.g:4751:1: ( ( rule__Index__ColumnsAssignment_7 ) )
            {
            // InternalDBSchemaGen.g:4751:1: ( ( rule__Index__ColumnsAssignment_7 ) )
            // InternalDBSchemaGen.g:4752:2: ( rule__Index__ColumnsAssignment_7 )
            {
             before(grammarAccess.getIndexAccess().getColumnsAssignment_7()); 
            // InternalDBSchemaGen.g:4753:2: ( rule__Index__ColumnsAssignment_7 )
            // InternalDBSchemaGen.g:4753:3: rule__Index__ColumnsAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__Index__ColumnsAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getIndexAccess().getColumnsAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__7__Impl"


    // $ANTLR start "rule__Index__Group__8"
    // InternalDBSchemaGen.g:4761:1: rule__Index__Group__8 : rule__Index__Group__8__Impl rule__Index__Group__9 ;
    public final void rule__Index__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4765:1: ( rule__Index__Group__8__Impl rule__Index__Group__9 )
            // InternalDBSchemaGen.g:4766:2: rule__Index__Group__8__Impl rule__Index__Group__9
            {
            pushFollow(FOLLOW_24);
            rule__Index__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__8"


    // $ANTLR start "rule__Index__Group__8__Impl"
    // InternalDBSchemaGen.g:4773:1: rule__Index__Group__8__Impl : ( ( rule__Index__Group_8__0 )* ) ;
    public final void rule__Index__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4777:1: ( ( ( rule__Index__Group_8__0 )* ) )
            // InternalDBSchemaGen.g:4778:1: ( ( rule__Index__Group_8__0 )* )
            {
            // InternalDBSchemaGen.g:4778:1: ( ( rule__Index__Group_8__0 )* )
            // InternalDBSchemaGen.g:4779:2: ( rule__Index__Group_8__0 )*
            {
             before(grammarAccess.getIndexAccess().getGroup_8()); 
            // InternalDBSchemaGen.g:4780:2: ( rule__Index__Group_8__0 )*
            loop34:
            do {
                int alt34=2;
                int LA34_0 = input.LA(1);

                if ( (LA34_0==55) ) {
                    alt34=1;
                }


                switch (alt34) {
            	case 1 :
            	    // InternalDBSchemaGen.g:4780:3: rule__Index__Group_8__0
            	    {
            	    pushFollow(FOLLOW_25);
            	    rule__Index__Group_8__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop34;
                }
            } while (true);

             after(grammarAccess.getIndexAccess().getGroup_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__8__Impl"


    // $ANTLR start "rule__Index__Group__9"
    // InternalDBSchemaGen.g:4788:1: rule__Index__Group__9 : rule__Index__Group__9__Impl rule__Index__Group__10 ;
    public final void rule__Index__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4792:1: ( rule__Index__Group__9__Impl rule__Index__Group__10 )
            // InternalDBSchemaGen.g:4793:2: rule__Index__Group__9__Impl rule__Index__Group__10
            {
            pushFollow(FOLLOW_43);
            rule__Index__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__9"


    // $ANTLR start "rule__Index__Group__9__Impl"
    // InternalDBSchemaGen.g:4800:1: rule__Index__Group__9__Impl : ( ')' ) ;
    public final void rule__Index__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4804:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:4805:1: ( ')' )
            {
            // InternalDBSchemaGen.g:4805:1: ( ')' )
            // InternalDBSchemaGen.g:4806:2: ')'
            {
             before(grammarAccess.getIndexAccess().getRightParenthesisKeyword_9()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getRightParenthesisKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__9__Impl"


    // $ANTLR start "rule__Index__Group__10"
    // InternalDBSchemaGen.g:4815:1: rule__Index__Group__10 : rule__Index__Group__10__Impl rule__Index__Group__11 ;
    public final void rule__Index__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4819:1: ( rule__Index__Group__10__Impl rule__Index__Group__11 )
            // InternalDBSchemaGen.g:4820:2: rule__Index__Group__10__Impl rule__Index__Group__11
            {
            pushFollow(FOLLOW_43);
            rule__Index__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__10"


    // $ANTLR start "rule__Index__Group__10__Impl"
    // InternalDBSchemaGen.g:4827:1: rule__Index__Group__10__Impl : ( ( rule__Index__Group_10__0 )? ) ;
    public final void rule__Index__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4831:1: ( ( ( rule__Index__Group_10__0 )? ) )
            // InternalDBSchemaGen.g:4832:1: ( ( rule__Index__Group_10__0 )? )
            {
            // InternalDBSchemaGen.g:4832:1: ( ( rule__Index__Group_10__0 )? )
            // InternalDBSchemaGen.g:4833:2: ( rule__Index__Group_10__0 )?
            {
             before(grammarAccess.getIndexAccess().getGroup_10()); 
            // InternalDBSchemaGen.g:4834:2: ( rule__Index__Group_10__0 )?
            int alt35=2;
            int LA35_0 = input.LA(1);

            if ( (LA35_0==75) ) {
                alt35=1;
            }
            switch (alt35) {
                case 1 :
                    // InternalDBSchemaGen.g:4834:3: rule__Index__Group_10__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Index__Group_10__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getIndexAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__10__Impl"


    // $ANTLR start "rule__Index__Group__11"
    // InternalDBSchemaGen.g:4842:1: rule__Index__Group__11 : rule__Index__Group__11__Impl ;
    public final void rule__Index__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4846:1: ( rule__Index__Group__11__Impl )
            // InternalDBSchemaGen.g:4847:2: rule__Index__Group__11__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Index__Group__11__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__11"


    // $ANTLR start "rule__Index__Group__11__Impl"
    // InternalDBSchemaGen.g:4853:1: rule__Index__Group__11__Impl : ( '}' ) ;
    public final void rule__Index__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4857:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:4858:1: ( '}' )
            {
            // InternalDBSchemaGen.g:4858:1: ( '}' )
            // InternalDBSchemaGen.g:4859:2: '}'
            {
             before(grammarAccess.getIndexAccess().getRightCurlyBracketKeyword_11()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getRightCurlyBracketKeyword_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group__11__Impl"


    // $ANTLR start "rule__Index__Group_8__0"
    // InternalDBSchemaGen.g:4869:1: rule__Index__Group_8__0 : rule__Index__Group_8__0__Impl rule__Index__Group_8__1 ;
    public final void rule__Index__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4873:1: ( rule__Index__Group_8__0__Impl rule__Index__Group_8__1 )
            // InternalDBSchemaGen.g:4874:2: rule__Index__Group_8__0__Impl rule__Index__Group_8__1
            {
            pushFollow(FOLLOW_3);
            rule__Index__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_8__0"


    // $ANTLR start "rule__Index__Group_8__0__Impl"
    // InternalDBSchemaGen.g:4881:1: rule__Index__Group_8__0__Impl : ( ',' ) ;
    public final void rule__Index__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4885:1: ( ( ',' ) )
            // InternalDBSchemaGen.g:4886:1: ( ',' )
            {
            // InternalDBSchemaGen.g:4886:1: ( ',' )
            // InternalDBSchemaGen.g:4887:2: ','
            {
             before(grammarAccess.getIndexAccess().getCommaKeyword_8_0()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getCommaKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_8__0__Impl"


    // $ANTLR start "rule__Index__Group_8__1"
    // InternalDBSchemaGen.g:4896:1: rule__Index__Group_8__1 : rule__Index__Group_8__1__Impl ;
    public final void rule__Index__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4900:1: ( rule__Index__Group_8__1__Impl )
            // InternalDBSchemaGen.g:4901:2: rule__Index__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Index__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_8__1"


    // $ANTLR start "rule__Index__Group_8__1__Impl"
    // InternalDBSchemaGen.g:4907:1: rule__Index__Group_8__1__Impl : ( ( rule__Index__ColumnsAssignment_8_1 ) ) ;
    public final void rule__Index__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4911:1: ( ( ( rule__Index__ColumnsAssignment_8_1 ) ) )
            // InternalDBSchemaGen.g:4912:1: ( ( rule__Index__ColumnsAssignment_8_1 ) )
            {
            // InternalDBSchemaGen.g:4912:1: ( ( rule__Index__ColumnsAssignment_8_1 ) )
            // InternalDBSchemaGen.g:4913:2: ( rule__Index__ColumnsAssignment_8_1 )
            {
             before(grammarAccess.getIndexAccess().getColumnsAssignment_8_1()); 
            // InternalDBSchemaGen.g:4914:2: ( rule__Index__ColumnsAssignment_8_1 )
            // InternalDBSchemaGen.g:4914:3: rule__Index__ColumnsAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__Index__ColumnsAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getIndexAccess().getColumnsAssignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_8__1__Impl"


    // $ANTLR start "rule__Index__Group_10__0"
    // InternalDBSchemaGen.g:4923:1: rule__Index__Group_10__0 : rule__Index__Group_10__0__Impl rule__Index__Group_10__1 ;
    public final void rule__Index__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4927:1: ( rule__Index__Group_10__0__Impl rule__Index__Group_10__1 )
            // InternalDBSchemaGen.g:4928:2: rule__Index__Group_10__0__Impl rule__Index__Group_10__1
            {
            pushFollow(FOLLOW_44);
            rule__Index__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Index__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_10__0"


    // $ANTLR start "rule__Index__Group_10__0__Impl"
    // InternalDBSchemaGen.g:4935:1: rule__Index__Group_10__0__Impl : ( 'type' ) ;
    public final void rule__Index__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4939:1: ( ( 'type' ) )
            // InternalDBSchemaGen.g:4940:1: ( 'type' )
            {
            // InternalDBSchemaGen.g:4940:1: ( 'type' )
            // InternalDBSchemaGen.g:4941:2: 'type'
            {
             before(grammarAccess.getIndexAccess().getTypeKeyword_10_0()); 
            match(input,75,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getTypeKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_10__0__Impl"


    // $ANTLR start "rule__Index__Group_10__1"
    // InternalDBSchemaGen.g:4950:1: rule__Index__Group_10__1 : rule__Index__Group_10__1__Impl ;
    public final void rule__Index__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4954:1: ( rule__Index__Group_10__1__Impl )
            // InternalDBSchemaGen.g:4955:2: rule__Index__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Index__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_10__1"


    // $ANTLR start "rule__Index__Group_10__1__Impl"
    // InternalDBSchemaGen.g:4961:1: rule__Index__Group_10__1__Impl : ( ( rule__Index__TypeAssignment_10_1 ) ) ;
    public final void rule__Index__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4965:1: ( ( ( rule__Index__TypeAssignment_10_1 ) ) )
            // InternalDBSchemaGen.g:4966:1: ( ( rule__Index__TypeAssignment_10_1 ) )
            {
            // InternalDBSchemaGen.g:4966:1: ( ( rule__Index__TypeAssignment_10_1 ) )
            // InternalDBSchemaGen.g:4967:2: ( rule__Index__TypeAssignment_10_1 )
            {
             before(grammarAccess.getIndexAccess().getTypeAssignment_10_1()); 
            // InternalDBSchemaGen.g:4968:2: ( rule__Index__TypeAssignment_10_1 )
            // InternalDBSchemaGen.g:4968:3: rule__Index__TypeAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__Index__TypeAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getIndexAccess().getTypeAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__Group_10__1__Impl"


    // $ANTLR start "rule__Trigger__Group__0"
    // InternalDBSchemaGen.g:4977:1: rule__Trigger__Group__0 : rule__Trigger__Group__0__Impl rule__Trigger__Group__1 ;
    public final void rule__Trigger__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4981:1: ( rule__Trigger__Group__0__Impl rule__Trigger__Group__1 )
            // InternalDBSchemaGen.g:4982:2: rule__Trigger__Group__0__Impl rule__Trigger__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Trigger__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__0"


    // $ANTLR start "rule__Trigger__Group__0__Impl"
    // InternalDBSchemaGen.g:4989:1: rule__Trigger__Group__0__Impl : ( 'trigger' ) ;
    public final void rule__Trigger__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:4993:1: ( ( 'trigger' ) )
            // InternalDBSchemaGen.g:4994:1: ( 'trigger' )
            {
            // InternalDBSchemaGen.g:4994:1: ( 'trigger' )
            // InternalDBSchemaGen.g:4995:2: 'trigger'
            {
             before(grammarAccess.getTriggerAccess().getTriggerKeyword_0()); 
            match(input,76,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getTriggerKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__0__Impl"


    // $ANTLR start "rule__Trigger__Group__1"
    // InternalDBSchemaGen.g:5004:1: rule__Trigger__Group__1 : rule__Trigger__Group__1__Impl rule__Trigger__Group__2 ;
    public final void rule__Trigger__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5008:1: ( rule__Trigger__Group__1__Impl rule__Trigger__Group__2 )
            // InternalDBSchemaGen.g:5009:2: rule__Trigger__Group__1__Impl rule__Trigger__Group__2
            {
            pushFollow(FOLLOW_41);
            rule__Trigger__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__1"


    // $ANTLR start "rule__Trigger__Group__1__Impl"
    // InternalDBSchemaGen.g:5016:1: rule__Trigger__Group__1__Impl : ( ( rule__Trigger__NameAssignment_1 ) ) ;
    public final void rule__Trigger__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5020:1: ( ( ( rule__Trigger__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:5021:1: ( ( rule__Trigger__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:5021:1: ( ( rule__Trigger__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:5022:2: ( rule__Trigger__NameAssignment_1 )
            {
             before(grammarAccess.getTriggerAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:5023:2: ( rule__Trigger__NameAssignment_1 )
            // InternalDBSchemaGen.g:5023:3: rule__Trigger__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__1__Impl"


    // $ANTLR start "rule__Trigger__Group__2"
    // InternalDBSchemaGen.g:5031:1: rule__Trigger__Group__2 : rule__Trigger__Group__2__Impl rule__Trigger__Group__3 ;
    public final void rule__Trigger__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5035:1: ( rule__Trigger__Group__2__Impl rule__Trigger__Group__3 )
            // InternalDBSchemaGen.g:5036:2: rule__Trigger__Group__2__Impl rule__Trigger__Group__3
            {
            pushFollow(FOLLOW_3);
            rule__Trigger__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__2"


    // $ANTLR start "rule__Trigger__Group__2__Impl"
    // InternalDBSchemaGen.g:5043:1: rule__Trigger__Group__2__Impl : ( 'on' ) ;
    public final void rule__Trigger__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5047:1: ( ( 'on' ) )
            // InternalDBSchemaGen.g:5048:1: ( 'on' )
            {
            // InternalDBSchemaGen.g:5048:1: ( 'on' )
            // InternalDBSchemaGen.g:5049:2: 'on'
            {
             before(grammarAccess.getTriggerAccess().getOnKeyword_2()); 
            match(input,73,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getOnKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__2__Impl"


    // $ANTLR start "rule__Trigger__Group__3"
    // InternalDBSchemaGen.g:5058:1: rule__Trigger__Group__3 : rule__Trigger__Group__3__Impl rule__Trigger__Group__4 ;
    public final void rule__Trigger__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5062:1: ( rule__Trigger__Group__3__Impl rule__Trigger__Group__4 )
            // InternalDBSchemaGen.g:5063:2: rule__Trigger__Group__3__Impl rule__Trigger__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__Trigger__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__3"


    // $ANTLR start "rule__Trigger__Group__3__Impl"
    // InternalDBSchemaGen.g:5070:1: rule__Trigger__Group__3__Impl : ( ( rule__Trigger__TableAssignment_3 ) ) ;
    public final void rule__Trigger__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5074:1: ( ( ( rule__Trigger__TableAssignment_3 ) ) )
            // InternalDBSchemaGen.g:5075:1: ( ( rule__Trigger__TableAssignment_3 ) )
            {
            // InternalDBSchemaGen.g:5075:1: ( ( rule__Trigger__TableAssignment_3 ) )
            // InternalDBSchemaGen.g:5076:2: ( rule__Trigger__TableAssignment_3 )
            {
             before(grammarAccess.getTriggerAccess().getTableAssignment_3()); 
            // InternalDBSchemaGen.g:5077:2: ( rule__Trigger__TableAssignment_3 )
            // InternalDBSchemaGen.g:5077:3: rule__Trigger__TableAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__TableAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getTableAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__3__Impl"


    // $ANTLR start "rule__Trigger__Group__4"
    // InternalDBSchemaGen.g:5085:1: rule__Trigger__Group__4 : rule__Trigger__Group__4__Impl rule__Trigger__Group__5 ;
    public final void rule__Trigger__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5089:1: ( rule__Trigger__Group__4__Impl rule__Trigger__Group__5 )
            // InternalDBSchemaGen.g:5090:2: rule__Trigger__Group__4__Impl rule__Trigger__Group__5
            {
            pushFollow(FOLLOW_45);
            rule__Trigger__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__4"


    // $ANTLR start "rule__Trigger__Group__4__Impl"
    // InternalDBSchemaGen.g:5097:1: rule__Trigger__Group__4__Impl : ( '{' ) ;
    public final void rule__Trigger__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5101:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:5102:1: ( '{' )
            {
            // InternalDBSchemaGen.g:5102:1: ( '{' )
            // InternalDBSchemaGen.g:5103:2: '{'
            {
             before(grammarAccess.getTriggerAccess().getLeftCurlyBracketKeyword_4()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getLeftCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__4__Impl"


    // $ANTLR start "rule__Trigger__Group__5"
    // InternalDBSchemaGen.g:5112:1: rule__Trigger__Group__5 : rule__Trigger__Group__5__Impl rule__Trigger__Group__6 ;
    public final void rule__Trigger__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5116:1: ( rule__Trigger__Group__5__Impl rule__Trigger__Group__6 )
            // InternalDBSchemaGen.g:5117:2: rule__Trigger__Group__5__Impl rule__Trigger__Group__6
            {
            pushFollow(FOLLOW_46);
            rule__Trigger__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__5"


    // $ANTLR start "rule__Trigger__Group__5__Impl"
    // InternalDBSchemaGen.g:5124:1: rule__Trigger__Group__5__Impl : ( 'event' ) ;
    public final void rule__Trigger__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5128:1: ( ( 'event' ) )
            // InternalDBSchemaGen.g:5129:1: ( 'event' )
            {
            // InternalDBSchemaGen.g:5129:1: ( 'event' )
            // InternalDBSchemaGen.g:5130:2: 'event'
            {
             before(grammarAccess.getTriggerAccess().getEventKeyword_5()); 
            match(input,77,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getEventKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__5__Impl"


    // $ANTLR start "rule__Trigger__Group__6"
    // InternalDBSchemaGen.g:5139:1: rule__Trigger__Group__6 : rule__Trigger__Group__6__Impl rule__Trigger__Group__7 ;
    public final void rule__Trigger__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5143:1: ( rule__Trigger__Group__6__Impl rule__Trigger__Group__7 )
            // InternalDBSchemaGen.g:5144:2: rule__Trigger__Group__6__Impl rule__Trigger__Group__7
            {
            pushFollow(FOLLOW_47);
            rule__Trigger__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__6"


    // $ANTLR start "rule__Trigger__Group__6__Impl"
    // InternalDBSchemaGen.g:5151:1: rule__Trigger__Group__6__Impl : ( ( rule__Trigger__EventAssignment_6 ) ) ;
    public final void rule__Trigger__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5155:1: ( ( ( rule__Trigger__EventAssignment_6 ) ) )
            // InternalDBSchemaGen.g:5156:1: ( ( rule__Trigger__EventAssignment_6 ) )
            {
            // InternalDBSchemaGen.g:5156:1: ( ( rule__Trigger__EventAssignment_6 ) )
            // InternalDBSchemaGen.g:5157:2: ( rule__Trigger__EventAssignment_6 )
            {
             before(grammarAccess.getTriggerAccess().getEventAssignment_6()); 
            // InternalDBSchemaGen.g:5158:2: ( rule__Trigger__EventAssignment_6 )
            // InternalDBSchemaGen.g:5158:3: rule__Trigger__EventAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__EventAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getEventAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__6__Impl"


    // $ANTLR start "rule__Trigger__Group__7"
    // InternalDBSchemaGen.g:5166:1: rule__Trigger__Group__7 : rule__Trigger__Group__7__Impl rule__Trigger__Group__8 ;
    public final void rule__Trigger__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5170:1: ( rule__Trigger__Group__7__Impl rule__Trigger__Group__8 )
            // InternalDBSchemaGen.g:5171:2: rule__Trigger__Group__7__Impl rule__Trigger__Group__8
            {
            pushFollow(FOLLOW_12);
            rule__Trigger__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__7"


    // $ANTLR start "rule__Trigger__Group__7__Impl"
    // InternalDBSchemaGen.g:5178:1: rule__Trigger__Group__7__Impl : ( 'action' ) ;
    public final void rule__Trigger__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5182:1: ( ( 'action' ) )
            // InternalDBSchemaGen.g:5183:1: ( 'action' )
            {
            // InternalDBSchemaGen.g:5183:1: ( 'action' )
            // InternalDBSchemaGen.g:5184:2: 'action'
            {
             before(grammarAccess.getTriggerAccess().getActionKeyword_7()); 
            match(input,78,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getActionKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__7__Impl"


    // $ANTLR start "rule__Trigger__Group__8"
    // InternalDBSchemaGen.g:5193:1: rule__Trigger__Group__8 : rule__Trigger__Group__8__Impl rule__Trigger__Group__9 ;
    public final void rule__Trigger__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5197:1: ( rule__Trigger__Group__8__Impl rule__Trigger__Group__9 )
            // InternalDBSchemaGen.g:5198:2: rule__Trigger__Group__8__Impl rule__Trigger__Group__9
            {
            pushFollow(FOLLOW_48);
            rule__Trigger__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__8"


    // $ANTLR start "rule__Trigger__Group__8__Impl"
    // InternalDBSchemaGen.g:5205:1: rule__Trigger__Group__8__Impl : ( ( rule__Trigger__ActionAssignment_8 ) ) ;
    public final void rule__Trigger__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5209:1: ( ( ( rule__Trigger__ActionAssignment_8 ) ) )
            // InternalDBSchemaGen.g:5210:1: ( ( rule__Trigger__ActionAssignment_8 ) )
            {
            // InternalDBSchemaGen.g:5210:1: ( ( rule__Trigger__ActionAssignment_8 ) )
            // InternalDBSchemaGen.g:5211:2: ( rule__Trigger__ActionAssignment_8 )
            {
             before(grammarAccess.getTriggerAccess().getActionAssignment_8()); 
            // InternalDBSchemaGen.g:5212:2: ( rule__Trigger__ActionAssignment_8 )
            // InternalDBSchemaGen.g:5212:3: rule__Trigger__ActionAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__ActionAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getActionAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__8__Impl"


    // $ANTLR start "rule__Trigger__Group__9"
    // InternalDBSchemaGen.g:5220:1: rule__Trigger__Group__9 : rule__Trigger__Group__9__Impl rule__Trigger__Group__10 ;
    public final void rule__Trigger__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5224:1: ( rule__Trigger__Group__9__Impl rule__Trigger__Group__10 )
            // InternalDBSchemaGen.g:5225:2: rule__Trigger__Group__9__Impl rule__Trigger__Group__10
            {
            pushFollow(FOLLOW_49);
            rule__Trigger__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__9"


    // $ANTLR start "rule__Trigger__Group__9__Impl"
    // InternalDBSchemaGen.g:5232:1: rule__Trigger__Group__9__Impl : ( 'timing' ) ;
    public final void rule__Trigger__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5236:1: ( ( 'timing' ) )
            // InternalDBSchemaGen.g:5237:1: ( 'timing' )
            {
            // InternalDBSchemaGen.g:5237:1: ( 'timing' )
            // InternalDBSchemaGen.g:5238:2: 'timing'
            {
             before(grammarAccess.getTriggerAccess().getTimingKeyword_9()); 
            match(input,79,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getTimingKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__9__Impl"


    // $ANTLR start "rule__Trigger__Group__10"
    // InternalDBSchemaGen.g:5247:1: rule__Trigger__Group__10 : rule__Trigger__Group__10__Impl rule__Trigger__Group__11 ;
    public final void rule__Trigger__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5251:1: ( rule__Trigger__Group__10__Impl rule__Trigger__Group__11 )
            // InternalDBSchemaGen.g:5252:2: rule__Trigger__Group__10__Impl rule__Trigger__Group__11
            {
            pushFollow(FOLLOW_50);
            rule__Trigger__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__10"


    // $ANTLR start "rule__Trigger__Group__10__Impl"
    // InternalDBSchemaGen.g:5259:1: rule__Trigger__Group__10__Impl : ( ( rule__Trigger__TimingAssignment_10 ) ) ;
    public final void rule__Trigger__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5263:1: ( ( ( rule__Trigger__TimingAssignment_10 ) ) )
            // InternalDBSchemaGen.g:5264:1: ( ( rule__Trigger__TimingAssignment_10 ) )
            {
            // InternalDBSchemaGen.g:5264:1: ( ( rule__Trigger__TimingAssignment_10 ) )
            // InternalDBSchemaGen.g:5265:2: ( rule__Trigger__TimingAssignment_10 )
            {
             before(grammarAccess.getTriggerAccess().getTimingAssignment_10()); 
            // InternalDBSchemaGen.g:5266:2: ( rule__Trigger__TimingAssignment_10 )
            // InternalDBSchemaGen.g:5266:3: rule__Trigger__TimingAssignment_10
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__TimingAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getTimingAssignment_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__10__Impl"


    // $ANTLR start "rule__Trigger__Group__11"
    // InternalDBSchemaGen.g:5274:1: rule__Trigger__Group__11 : rule__Trigger__Group__11__Impl rule__Trigger__Group__12 ;
    public final void rule__Trigger__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5278:1: ( rule__Trigger__Group__11__Impl rule__Trigger__Group__12 )
            // InternalDBSchemaGen.g:5279:2: rule__Trigger__Group__11__Impl rule__Trigger__Group__12
            {
            pushFollow(FOLLOW_50);
            rule__Trigger__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__11"


    // $ANTLR start "rule__Trigger__Group__11__Impl"
    // InternalDBSchemaGen.g:5286:1: rule__Trigger__Group__11__Impl : ( ( rule__Trigger__Group_11__0 )? ) ;
    public final void rule__Trigger__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5290:1: ( ( ( rule__Trigger__Group_11__0 )? ) )
            // InternalDBSchemaGen.g:5291:1: ( ( rule__Trigger__Group_11__0 )? )
            {
            // InternalDBSchemaGen.g:5291:1: ( ( rule__Trigger__Group_11__0 )? )
            // InternalDBSchemaGen.g:5292:2: ( rule__Trigger__Group_11__0 )?
            {
             before(grammarAccess.getTriggerAccess().getGroup_11()); 
            // InternalDBSchemaGen.g:5293:2: ( rule__Trigger__Group_11__0 )?
            int alt36=2;
            int LA36_0 = input.LA(1);

            if ( (LA36_0==80) ) {
                alt36=1;
            }
            switch (alt36) {
                case 1 :
                    // InternalDBSchemaGen.g:5293:3: rule__Trigger__Group_11__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Trigger__Group_11__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTriggerAccess().getGroup_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__11__Impl"


    // $ANTLR start "rule__Trigger__Group__12"
    // InternalDBSchemaGen.g:5301:1: rule__Trigger__Group__12 : rule__Trigger__Group__12__Impl ;
    public final void rule__Trigger__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5305:1: ( rule__Trigger__Group__12__Impl )
            // InternalDBSchemaGen.g:5306:2: rule__Trigger__Group__12__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__Group__12__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__12"


    // $ANTLR start "rule__Trigger__Group__12__Impl"
    // InternalDBSchemaGen.g:5312:1: rule__Trigger__Group__12__Impl : ( '}' ) ;
    public final void rule__Trigger__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5316:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:5317:1: ( '}' )
            {
            // InternalDBSchemaGen.g:5317:1: ( '}' )
            // InternalDBSchemaGen.g:5318:2: '}'
            {
             before(grammarAccess.getTriggerAccess().getRightCurlyBracketKeyword_12()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getRightCurlyBracketKeyword_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group__12__Impl"


    // $ANTLR start "rule__Trigger__Group_11__0"
    // InternalDBSchemaGen.g:5328:1: rule__Trigger__Group_11__0 : rule__Trigger__Group_11__0__Impl rule__Trigger__Group_11__1 ;
    public final void rule__Trigger__Group_11__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5332:1: ( rule__Trigger__Group_11__0__Impl rule__Trigger__Group_11__1 )
            // InternalDBSchemaGen.g:5333:2: rule__Trigger__Group_11__0__Impl rule__Trigger__Group_11__1
            {
            pushFollow(FOLLOW_12);
            rule__Trigger__Group_11__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Trigger__Group_11__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group_11__0"


    // $ANTLR start "rule__Trigger__Group_11__0__Impl"
    // InternalDBSchemaGen.g:5340:1: rule__Trigger__Group_11__0__Impl : ( 'function' ) ;
    public final void rule__Trigger__Group_11__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5344:1: ( ( 'function' ) )
            // InternalDBSchemaGen.g:5345:1: ( 'function' )
            {
            // InternalDBSchemaGen.g:5345:1: ( 'function' )
            // InternalDBSchemaGen.g:5346:2: 'function'
            {
             before(grammarAccess.getTriggerAccess().getFunctionKeyword_11_0()); 
            match(input,80,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getFunctionKeyword_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group_11__0__Impl"


    // $ANTLR start "rule__Trigger__Group_11__1"
    // InternalDBSchemaGen.g:5355:1: rule__Trigger__Group_11__1 : rule__Trigger__Group_11__1__Impl ;
    public final void rule__Trigger__Group_11__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5359:1: ( rule__Trigger__Group_11__1__Impl )
            // InternalDBSchemaGen.g:5360:2: rule__Trigger__Group_11__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__Group_11__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group_11__1"


    // $ANTLR start "rule__Trigger__Group_11__1__Impl"
    // InternalDBSchemaGen.g:5366:1: rule__Trigger__Group_11__1__Impl : ( ( rule__Trigger__FunctionAssignment_11_1 ) ) ;
    public final void rule__Trigger__Group_11__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5370:1: ( ( ( rule__Trigger__FunctionAssignment_11_1 ) ) )
            // InternalDBSchemaGen.g:5371:1: ( ( rule__Trigger__FunctionAssignment_11_1 ) )
            {
            // InternalDBSchemaGen.g:5371:1: ( ( rule__Trigger__FunctionAssignment_11_1 ) )
            // InternalDBSchemaGen.g:5372:2: ( rule__Trigger__FunctionAssignment_11_1 )
            {
             before(grammarAccess.getTriggerAccess().getFunctionAssignment_11_1()); 
            // InternalDBSchemaGen.g:5373:2: ( rule__Trigger__FunctionAssignment_11_1 )
            // InternalDBSchemaGen.g:5373:3: rule__Trigger__FunctionAssignment_11_1
            {
            pushFollow(FOLLOW_2);
            rule__Trigger__FunctionAssignment_11_1();

            state._fsp--;


            }

             after(grammarAccess.getTriggerAccess().getFunctionAssignment_11_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__Group_11__1__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__0"
    // InternalDBSchemaGen.g:5382:1: rule__StoredProcedure__Group__0 : rule__StoredProcedure__Group__0__Impl rule__StoredProcedure__Group__1 ;
    public final void rule__StoredProcedure__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5386:1: ( rule__StoredProcedure__Group__0__Impl rule__StoredProcedure__Group__1 )
            // InternalDBSchemaGen.g:5387:2: rule__StoredProcedure__Group__0__Impl rule__StoredProcedure__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__StoredProcedure__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__0"


    // $ANTLR start "rule__StoredProcedure__Group__0__Impl"
    // InternalDBSchemaGen.g:5394:1: rule__StoredProcedure__Group__0__Impl : ( 'procedure' ) ;
    public final void rule__StoredProcedure__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5398:1: ( ( 'procedure' ) )
            // InternalDBSchemaGen.g:5399:1: ( 'procedure' )
            {
            // InternalDBSchemaGen.g:5399:1: ( 'procedure' )
            // InternalDBSchemaGen.g:5400:2: 'procedure'
            {
             before(grammarAccess.getStoredProcedureAccess().getProcedureKeyword_0()); 
            match(input,81,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getProcedureKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__0__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__1"
    // InternalDBSchemaGen.g:5409:1: rule__StoredProcedure__Group__1 : rule__StoredProcedure__Group__1__Impl rule__StoredProcedure__Group__2 ;
    public final void rule__StoredProcedure__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5413:1: ( rule__StoredProcedure__Group__1__Impl rule__StoredProcedure__Group__2 )
            // InternalDBSchemaGen.g:5414:2: rule__StoredProcedure__Group__1__Impl rule__StoredProcedure__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__StoredProcedure__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__1"


    // $ANTLR start "rule__StoredProcedure__Group__1__Impl"
    // InternalDBSchemaGen.g:5421:1: rule__StoredProcedure__Group__1__Impl : ( ( rule__StoredProcedure__NameAssignment_1 ) ) ;
    public final void rule__StoredProcedure__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5425:1: ( ( ( rule__StoredProcedure__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:5426:1: ( ( rule__StoredProcedure__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:5426:1: ( ( rule__StoredProcedure__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:5427:2: ( rule__StoredProcedure__NameAssignment_1 )
            {
             before(grammarAccess.getStoredProcedureAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:5428:2: ( rule__StoredProcedure__NameAssignment_1 )
            // InternalDBSchemaGen.g:5428:3: rule__StoredProcedure__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__1__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__2"
    // InternalDBSchemaGen.g:5436:1: rule__StoredProcedure__Group__2 : rule__StoredProcedure__Group__2__Impl rule__StoredProcedure__Group__3 ;
    public final void rule__StoredProcedure__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5440:1: ( rule__StoredProcedure__Group__2__Impl rule__StoredProcedure__Group__3 )
            // InternalDBSchemaGen.g:5441:2: rule__StoredProcedure__Group__2__Impl rule__StoredProcedure__Group__3
            {
            pushFollow(FOLLOW_51);
            rule__StoredProcedure__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__2"


    // $ANTLR start "rule__StoredProcedure__Group__2__Impl"
    // InternalDBSchemaGen.g:5448:1: rule__StoredProcedure__Group__2__Impl : ( '{' ) ;
    public final void rule__StoredProcedure__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5452:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:5453:1: ( '{' )
            {
            // InternalDBSchemaGen.g:5453:1: ( '{' )
            // InternalDBSchemaGen.g:5454:2: '{'
            {
             before(grammarAccess.getStoredProcedureAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__2__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__3"
    // InternalDBSchemaGen.g:5463:1: rule__StoredProcedure__Group__3 : rule__StoredProcedure__Group__3__Impl rule__StoredProcedure__Group__4 ;
    public final void rule__StoredProcedure__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5467:1: ( rule__StoredProcedure__Group__3__Impl rule__StoredProcedure__Group__4 )
            // InternalDBSchemaGen.g:5468:2: rule__StoredProcedure__Group__3__Impl rule__StoredProcedure__Group__4
            {
            pushFollow(FOLLOW_23);
            rule__StoredProcedure__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__3"


    // $ANTLR start "rule__StoredProcedure__Group__3__Impl"
    // InternalDBSchemaGen.g:5475:1: rule__StoredProcedure__Group__3__Impl : ( 'parameters' ) ;
    public final void rule__StoredProcedure__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5479:1: ( ( 'parameters' ) )
            // InternalDBSchemaGen.g:5480:1: ( 'parameters' )
            {
            // InternalDBSchemaGen.g:5480:1: ( 'parameters' )
            // InternalDBSchemaGen.g:5481:2: 'parameters'
            {
             before(grammarAccess.getStoredProcedureAccess().getParametersKeyword_3()); 
            match(input,82,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getParametersKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__3__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__4"
    // InternalDBSchemaGen.g:5490:1: rule__StoredProcedure__Group__4 : rule__StoredProcedure__Group__4__Impl rule__StoredProcedure__Group__5 ;
    public final void rule__StoredProcedure__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5494:1: ( rule__StoredProcedure__Group__4__Impl rule__StoredProcedure__Group__5 )
            // InternalDBSchemaGen.g:5495:2: rule__StoredProcedure__Group__4__Impl rule__StoredProcedure__Group__5
            {
            pushFollow(FOLLOW_52);
            rule__StoredProcedure__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__4"


    // $ANTLR start "rule__StoredProcedure__Group__4__Impl"
    // InternalDBSchemaGen.g:5502:1: rule__StoredProcedure__Group__4__Impl : ( '(' ) ;
    public final void rule__StoredProcedure__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5506:1: ( ( '(' ) )
            // InternalDBSchemaGen.g:5507:1: ( '(' )
            {
            // InternalDBSchemaGen.g:5507:1: ( '(' )
            // InternalDBSchemaGen.g:5508:2: '('
            {
             before(grammarAccess.getStoredProcedureAccess().getLeftParenthesisKeyword_4()); 
            match(input,53,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getLeftParenthesisKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__4__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__5"
    // InternalDBSchemaGen.g:5517:1: rule__StoredProcedure__Group__5 : rule__StoredProcedure__Group__5__Impl rule__StoredProcedure__Group__6 ;
    public final void rule__StoredProcedure__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5521:1: ( rule__StoredProcedure__Group__5__Impl rule__StoredProcedure__Group__6 )
            // InternalDBSchemaGen.g:5522:2: rule__StoredProcedure__Group__5__Impl rule__StoredProcedure__Group__6
            {
            pushFollow(FOLLOW_52);
            rule__StoredProcedure__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__5"


    // $ANTLR start "rule__StoredProcedure__Group__5__Impl"
    // InternalDBSchemaGen.g:5529:1: rule__StoredProcedure__Group__5__Impl : ( ( rule__StoredProcedure__Group_5__0 )? ) ;
    public final void rule__StoredProcedure__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5533:1: ( ( ( rule__StoredProcedure__Group_5__0 )? ) )
            // InternalDBSchemaGen.g:5534:1: ( ( rule__StoredProcedure__Group_5__0 )? )
            {
            // InternalDBSchemaGen.g:5534:1: ( ( rule__StoredProcedure__Group_5__0 )? )
            // InternalDBSchemaGen.g:5535:2: ( rule__StoredProcedure__Group_5__0 )?
            {
             before(grammarAccess.getStoredProcedureAccess().getGroup_5()); 
            // InternalDBSchemaGen.g:5536:2: ( rule__StoredProcedure__Group_5__0 )?
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( (LA37_0==RULE_ID) ) {
                alt37=1;
            }
            switch (alt37) {
                case 1 :
                    // InternalDBSchemaGen.g:5536:3: rule__StoredProcedure__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__StoredProcedure__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getStoredProcedureAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__5__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__6"
    // InternalDBSchemaGen.g:5544:1: rule__StoredProcedure__Group__6 : rule__StoredProcedure__Group__6__Impl rule__StoredProcedure__Group__7 ;
    public final void rule__StoredProcedure__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5548:1: ( rule__StoredProcedure__Group__6__Impl rule__StoredProcedure__Group__7 )
            // InternalDBSchemaGen.g:5549:2: rule__StoredProcedure__Group__6__Impl rule__StoredProcedure__Group__7
            {
            pushFollow(FOLLOW_53);
            rule__StoredProcedure__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__6"


    // $ANTLR start "rule__StoredProcedure__Group__6__Impl"
    // InternalDBSchemaGen.g:5556:1: rule__StoredProcedure__Group__6__Impl : ( ')' ) ;
    public final void rule__StoredProcedure__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5560:1: ( ( ')' ) )
            // InternalDBSchemaGen.g:5561:1: ( ')' )
            {
            // InternalDBSchemaGen.g:5561:1: ( ')' )
            // InternalDBSchemaGen.g:5562:2: ')'
            {
             before(grammarAccess.getStoredProcedureAccess().getRightParenthesisKeyword_6()); 
            match(input,54,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getRightParenthesisKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__6__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__7"
    // InternalDBSchemaGen.g:5571:1: rule__StoredProcedure__Group__7 : rule__StoredProcedure__Group__7__Impl rule__StoredProcedure__Group__8 ;
    public final void rule__StoredProcedure__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5575:1: ( rule__StoredProcedure__Group__7__Impl rule__StoredProcedure__Group__8 )
            // InternalDBSchemaGen.g:5576:2: rule__StoredProcedure__Group__7__Impl rule__StoredProcedure__Group__8
            {
            pushFollow(FOLLOW_12);
            rule__StoredProcedure__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__7"


    // $ANTLR start "rule__StoredProcedure__Group__7__Impl"
    // InternalDBSchemaGen.g:5583:1: rule__StoredProcedure__Group__7__Impl : ( 'returns' ) ;
    public final void rule__StoredProcedure__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5587:1: ( ( 'returns' ) )
            // InternalDBSchemaGen.g:5588:1: ( 'returns' )
            {
            // InternalDBSchemaGen.g:5588:1: ( 'returns' )
            // InternalDBSchemaGen.g:5589:2: 'returns'
            {
             before(grammarAccess.getStoredProcedureAccess().getReturnsKeyword_7()); 
            match(input,83,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getReturnsKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__7__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__8"
    // InternalDBSchemaGen.g:5598:1: rule__StoredProcedure__Group__8 : rule__StoredProcedure__Group__8__Impl rule__StoredProcedure__Group__9 ;
    public final void rule__StoredProcedure__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5602:1: ( rule__StoredProcedure__Group__8__Impl rule__StoredProcedure__Group__9 )
            // InternalDBSchemaGen.g:5603:2: rule__StoredProcedure__Group__8__Impl rule__StoredProcedure__Group__9
            {
            pushFollow(FOLLOW_54);
            rule__StoredProcedure__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__8"


    // $ANTLR start "rule__StoredProcedure__Group__8__Impl"
    // InternalDBSchemaGen.g:5610:1: rule__StoredProcedure__Group__8__Impl : ( ( rule__StoredProcedure__ReturnTypeAssignment_8 ) ) ;
    public final void rule__StoredProcedure__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5614:1: ( ( ( rule__StoredProcedure__ReturnTypeAssignment_8 ) ) )
            // InternalDBSchemaGen.g:5615:1: ( ( rule__StoredProcedure__ReturnTypeAssignment_8 ) )
            {
            // InternalDBSchemaGen.g:5615:1: ( ( rule__StoredProcedure__ReturnTypeAssignment_8 ) )
            // InternalDBSchemaGen.g:5616:2: ( rule__StoredProcedure__ReturnTypeAssignment_8 )
            {
             before(grammarAccess.getStoredProcedureAccess().getReturnTypeAssignment_8()); 
            // InternalDBSchemaGen.g:5617:2: ( rule__StoredProcedure__ReturnTypeAssignment_8 )
            // InternalDBSchemaGen.g:5617:3: rule__StoredProcedure__ReturnTypeAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__ReturnTypeAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getReturnTypeAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__8__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__9"
    // InternalDBSchemaGen.g:5625:1: rule__StoredProcedure__Group__9 : rule__StoredProcedure__Group__9__Impl rule__StoredProcedure__Group__10 ;
    public final void rule__StoredProcedure__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5629:1: ( rule__StoredProcedure__Group__9__Impl rule__StoredProcedure__Group__10 )
            // InternalDBSchemaGen.g:5630:2: rule__StoredProcedure__Group__9__Impl rule__StoredProcedure__Group__10
            {
            pushFollow(FOLLOW_12);
            rule__StoredProcedure__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__9"


    // $ANTLR start "rule__StoredProcedure__Group__9__Impl"
    // InternalDBSchemaGen.g:5637:1: rule__StoredProcedure__Group__9__Impl : ( 'language' ) ;
    public final void rule__StoredProcedure__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5641:1: ( ( 'language' ) )
            // InternalDBSchemaGen.g:5642:1: ( 'language' )
            {
            // InternalDBSchemaGen.g:5642:1: ( 'language' )
            // InternalDBSchemaGen.g:5643:2: 'language'
            {
             before(grammarAccess.getStoredProcedureAccess().getLanguageKeyword_9()); 
            match(input,84,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getLanguageKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__9__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__10"
    // InternalDBSchemaGen.g:5652:1: rule__StoredProcedure__Group__10 : rule__StoredProcedure__Group__10__Impl rule__StoredProcedure__Group__11 ;
    public final void rule__StoredProcedure__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5656:1: ( rule__StoredProcedure__Group__10__Impl rule__StoredProcedure__Group__11 )
            // InternalDBSchemaGen.g:5657:2: rule__StoredProcedure__Group__10__Impl rule__StoredProcedure__Group__11
            {
            pushFollow(FOLLOW_55);
            rule__StoredProcedure__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__10"


    // $ANTLR start "rule__StoredProcedure__Group__10__Impl"
    // InternalDBSchemaGen.g:5664:1: rule__StoredProcedure__Group__10__Impl : ( ( rule__StoredProcedure__LanguageAssignment_10 ) ) ;
    public final void rule__StoredProcedure__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5668:1: ( ( ( rule__StoredProcedure__LanguageAssignment_10 ) ) )
            // InternalDBSchemaGen.g:5669:1: ( ( rule__StoredProcedure__LanguageAssignment_10 ) )
            {
            // InternalDBSchemaGen.g:5669:1: ( ( rule__StoredProcedure__LanguageAssignment_10 ) )
            // InternalDBSchemaGen.g:5670:2: ( rule__StoredProcedure__LanguageAssignment_10 )
            {
             before(grammarAccess.getStoredProcedureAccess().getLanguageAssignment_10()); 
            // InternalDBSchemaGen.g:5671:2: ( rule__StoredProcedure__LanguageAssignment_10 )
            // InternalDBSchemaGen.g:5671:3: rule__StoredProcedure__LanguageAssignment_10
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__LanguageAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getLanguageAssignment_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__10__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__11"
    // InternalDBSchemaGen.g:5679:1: rule__StoredProcedure__Group__11 : rule__StoredProcedure__Group__11__Impl rule__StoredProcedure__Group__12 ;
    public final void rule__StoredProcedure__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5683:1: ( rule__StoredProcedure__Group__11__Impl rule__StoredProcedure__Group__12 )
            // InternalDBSchemaGen.g:5684:2: rule__StoredProcedure__Group__11__Impl rule__StoredProcedure__Group__12
            {
            pushFollow(FOLLOW_12);
            rule__StoredProcedure__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__11"


    // $ANTLR start "rule__StoredProcedure__Group__11__Impl"
    // InternalDBSchemaGen.g:5691:1: rule__StoredProcedure__Group__11__Impl : ( 'body' ) ;
    public final void rule__StoredProcedure__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5695:1: ( ( 'body' ) )
            // InternalDBSchemaGen.g:5696:1: ( 'body' )
            {
            // InternalDBSchemaGen.g:5696:1: ( 'body' )
            // InternalDBSchemaGen.g:5697:2: 'body'
            {
             before(grammarAccess.getStoredProcedureAccess().getBodyKeyword_11()); 
            match(input,85,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getBodyKeyword_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__11__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__12"
    // InternalDBSchemaGen.g:5706:1: rule__StoredProcedure__Group__12 : rule__StoredProcedure__Group__12__Impl rule__StoredProcedure__Group__13 ;
    public final void rule__StoredProcedure__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5710:1: ( rule__StoredProcedure__Group__12__Impl rule__StoredProcedure__Group__13 )
            // InternalDBSchemaGen.g:5711:2: rule__StoredProcedure__Group__12__Impl rule__StoredProcedure__Group__13
            {
            pushFollow(FOLLOW_11);
            rule__StoredProcedure__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__12"


    // $ANTLR start "rule__StoredProcedure__Group__12__Impl"
    // InternalDBSchemaGen.g:5718:1: rule__StoredProcedure__Group__12__Impl : ( ( rule__StoredProcedure__BodyAssignment_12 ) ) ;
    public final void rule__StoredProcedure__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5722:1: ( ( ( rule__StoredProcedure__BodyAssignment_12 ) ) )
            // InternalDBSchemaGen.g:5723:1: ( ( rule__StoredProcedure__BodyAssignment_12 ) )
            {
            // InternalDBSchemaGen.g:5723:1: ( ( rule__StoredProcedure__BodyAssignment_12 ) )
            // InternalDBSchemaGen.g:5724:2: ( rule__StoredProcedure__BodyAssignment_12 )
            {
             before(grammarAccess.getStoredProcedureAccess().getBodyAssignment_12()); 
            // InternalDBSchemaGen.g:5725:2: ( rule__StoredProcedure__BodyAssignment_12 )
            // InternalDBSchemaGen.g:5725:3: rule__StoredProcedure__BodyAssignment_12
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__BodyAssignment_12();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getBodyAssignment_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__12__Impl"


    // $ANTLR start "rule__StoredProcedure__Group__13"
    // InternalDBSchemaGen.g:5733:1: rule__StoredProcedure__Group__13 : rule__StoredProcedure__Group__13__Impl ;
    public final void rule__StoredProcedure__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5737:1: ( rule__StoredProcedure__Group__13__Impl )
            // InternalDBSchemaGen.g:5738:2: rule__StoredProcedure__Group__13__Impl
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group__13__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__13"


    // $ANTLR start "rule__StoredProcedure__Group__13__Impl"
    // InternalDBSchemaGen.g:5744:1: rule__StoredProcedure__Group__13__Impl : ( '}' ) ;
    public final void rule__StoredProcedure__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5748:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:5749:1: ( '}' )
            {
            // InternalDBSchemaGen.g:5749:1: ( '}' )
            // InternalDBSchemaGen.g:5750:2: '}'
            {
             before(grammarAccess.getStoredProcedureAccess().getRightCurlyBracketKeyword_13()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getRightCurlyBracketKeyword_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group__13__Impl"


    // $ANTLR start "rule__StoredProcedure__Group_5__0"
    // InternalDBSchemaGen.g:5760:1: rule__StoredProcedure__Group_5__0 : rule__StoredProcedure__Group_5__0__Impl rule__StoredProcedure__Group_5__1 ;
    public final void rule__StoredProcedure__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5764:1: ( rule__StoredProcedure__Group_5__0__Impl rule__StoredProcedure__Group_5__1 )
            // InternalDBSchemaGen.g:5765:2: rule__StoredProcedure__Group_5__0__Impl rule__StoredProcedure__Group_5__1
            {
            pushFollow(FOLLOW_31);
            rule__StoredProcedure__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5__0"


    // $ANTLR start "rule__StoredProcedure__Group_5__0__Impl"
    // InternalDBSchemaGen.g:5772:1: rule__StoredProcedure__Group_5__0__Impl : ( ( rule__StoredProcedure__ParametersAssignment_5_0 ) ) ;
    public final void rule__StoredProcedure__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5776:1: ( ( ( rule__StoredProcedure__ParametersAssignment_5_0 ) ) )
            // InternalDBSchemaGen.g:5777:1: ( ( rule__StoredProcedure__ParametersAssignment_5_0 ) )
            {
            // InternalDBSchemaGen.g:5777:1: ( ( rule__StoredProcedure__ParametersAssignment_5_0 ) )
            // InternalDBSchemaGen.g:5778:2: ( rule__StoredProcedure__ParametersAssignment_5_0 )
            {
             before(grammarAccess.getStoredProcedureAccess().getParametersAssignment_5_0()); 
            // InternalDBSchemaGen.g:5779:2: ( rule__StoredProcedure__ParametersAssignment_5_0 )
            // InternalDBSchemaGen.g:5779:3: rule__StoredProcedure__ParametersAssignment_5_0
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__ParametersAssignment_5_0();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getParametersAssignment_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5__0__Impl"


    // $ANTLR start "rule__StoredProcedure__Group_5__1"
    // InternalDBSchemaGen.g:5787:1: rule__StoredProcedure__Group_5__1 : rule__StoredProcedure__Group_5__1__Impl ;
    public final void rule__StoredProcedure__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5791:1: ( rule__StoredProcedure__Group_5__1__Impl )
            // InternalDBSchemaGen.g:5792:2: rule__StoredProcedure__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5__1"


    // $ANTLR start "rule__StoredProcedure__Group_5__1__Impl"
    // InternalDBSchemaGen.g:5798:1: rule__StoredProcedure__Group_5__1__Impl : ( ( rule__StoredProcedure__Group_5_1__0 )* ) ;
    public final void rule__StoredProcedure__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5802:1: ( ( ( rule__StoredProcedure__Group_5_1__0 )* ) )
            // InternalDBSchemaGen.g:5803:1: ( ( rule__StoredProcedure__Group_5_1__0 )* )
            {
            // InternalDBSchemaGen.g:5803:1: ( ( rule__StoredProcedure__Group_5_1__0 )* )
            // InternalDBSchemaGen.g:5804:2: ( rule__StoredProcedure__Group_5_1__0 )*
            {
             before(grammarAccess.getStoredProcedureAccess().getGroup_5_1()); 
            // InternalDBSchemaGen.g:5805:2: ( rule__StoredProcedure__Group_5_1__0 )*
            loop38:
            do {
                int alt38=2;
                int LA38_0 = input.LA(1);

                if ( (LA38_0==55) ) {
                    alt38=1;
                }


                switch (alt38) {
            	case 1 :
            	    // InternalDBSchemaGen.g:5805:3: rule__StoredProcedure__Group_5_1__0
            	    {
            	    pushFollow(FOLLOW_25);
            	    rule__StoredProcedure__Group_5_1__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop38;
                }
            } while (true);

             after(grammarAccess.getStoredProcedureAccess().getGroup_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5__1__Impl"


    // $ANTLR start "rule__StoredProcedure__Group_5_1__0"
    // InternalDBSchemaGen.g:5814:1: rule__StoredProcedure__Group_5_1__0 : rule__StoredProcedure__Group_5_1__0__Impl rule__StoredProcedure__Group_5_1__1 ;
    public final void rule__StoredProcedure__Group_5_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5818:1: ( rule__StoredProcedure__Group_5_1__0__Impl rule__StoredProcedure__Group_5_1__1 )
            // InternalDBSchemaGen.g:5819:2: rule__StoredProcedure__Group_5_1__0__Impl rule__StoredProcedure__Group_5_1__1
            {
            pushFollow(FOLLOW_3);
            rule__StoredProcedure__Group_5_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group_5_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5_1__0"


    // $ANTLR start "rule__StoredProcedure__Group_5_1__0__Impl"
    // InternalDBSchemaGen.g:5826:1: rule__StoredProcedure__Group_5_1__0__Impl : ( ',' ) ;
    public final void rule__StoredProcedure__Group_5_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5830:1: ( ( ',' ) )
            // InternalDBSchemaGen.g:5831:1: ( ',' )
            {
            // InternalDBSchemaGen.g:5831:1: ( ',' )
            // InternalDBSchemaGen.g:5832:2: ','
            {
             before(grammarAccess.getStoredProcedureAccess().getCommaKeyword_5_1_0()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getCommaKeyword_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5_1__0__Impl"


    // $ANTLR start "rule__StoredProcedure__Group_5_1__1"
    // InternalDBSchemaGen.g:5841:1: rule__StoredProcedure__Group_5_1__1 : rule__StoredProcedure__Group_5_1__1__Impl ;
    public final void rule__StoredProcedure__Group_5_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5845:1: ( rule__StoredProcedure__Group_5_1__1__Impl )
            // InternalDBSchemaGen.g:5846:2: rule__StoredProcedure__Group_5_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__Group_5_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5_1__1"


    // $ANTLR start "rule__StoredProcedure__Group_5_1__1__Impl"
    // InternalDBSchemaGen.g:5852:1: rule__StoredProcedure__Group_5_1__1__Impl : ( ( rule__StoredProcedure__ParametersAssignment_5_1_1 ) ) ;
    public final void rule__StoredProcedure__Group_5_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5856:1: ( ( ( rule__StoredProcedure__ParametersAssignment_5_1_1 ) ) )
            // InternalDBSchemaGen.g:5857:1: ( ( rule__StoredProcedure__ParametersAssignment_5_1_1 ) )
            {
            // InternalDBSchemaGen.g:5857:1: ( ( rule__StoredProcedure__ParametersAssignment_5_1_1 ) )
            // InternalDBSchemaGen.g:5858:2: ( rule__StoredProcedure__ParametersAssignment_5_1_1 )
            {
             before(grammarAccess.getStoredProcedureAccess().getParametersAssignment_5_1_1()); 
            // InternalDBSchemaGen.g:5859:2: ( rule__StoredProcedure__ParametersAssignment_5_1_1 )
            // InternalDBSchemaGen.g:5859:3: rule__StoredProcedure__ParametersAssignment_5_1_1
            {
            pushFollow(FOLLOW_2);
            rule__StoredProcedure__ParametersAssignment_5_1_1();

            state._fsp--;


            }

             after(grammarAccess.getStoredProcedureAccess().getParametersAssignment_5_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__Group_5_1__1__Impl"


    // $ANTLR start "rule__ProcedureParameter__Group__0"
    // InternalDBSchemaGen.g:5868:1: rule__ProcedureParameter__Group__0 : rule__ProcedureParameter__Group__0__Impl rule__ProcedureParameter__Group__1 ;
    public final void rule__ProcedureParameter__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5872:1: ( rule__ProcedureParameter__Group__0__Impl rule__ProcedureParameter__Group__1 )
            // InternalDBSchemaGen.g:5873:2: rule__ProcedureParameter__Group__0__Impl rule__ProcedureParameter__Group__1
            {
            pushFollow(FOLLOW_12);
            rule__ProcedureParameter__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ProcedureParameter__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcedureParameter__Group__0"


    // $ANTLR start "rule__ProcedureParameter__Group__0__Impl"
    // InternalDBSchemaGen.g:5880:1: rule__ProcedureParameter__Group__0__Impl : ( ( rule__ProcedureParameter__NameAssignment_0 ) ) ;
    public final void rule__ProcedureParameter__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5884:1: ( ( ( rule__ProcedureParameter__NameAssignment_0 ) ) )
            // InternalDBSchemaGen.g:5885:1: ( ( rule__ProcedureParameter__NameAssignment_0 ) )
            {
            // InternalDBSchemaGen.g:5885:1: ( ( rule__ProcedureParameter__NameAssignment_0 ) )
            // InternalDBSchemaGen.g:5886:2: ( rule__ProcedureParameter__NameAssignment_0 )
            {
             before(grammarAccess.getProcedureParameterAccess().getNameAssignment_0()); 
            // InternalDBSchemaGen.g:5887:2: ( rule__ProcedureParameter__NameAssignment_0 )
            // InternalDBSchemaGen.g:5887:3: rule__ProcedureParameter__NameAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__ProcedureParameter__NameAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getProcedureParameterAccess().getNameAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcedureParameter__Group__0__Impl"


    // $ANTLR start "rule__ProcedureParameter__Group__1"
    // InternalDBSchemaGen.g:5895:1: rule__ProcedureParameter__Group__1 : rule__ProcedureParameter__Group__1__Impl ;
    public final void rule__ProcedureParameter__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5899:1: ( rule__ProcedureParameter__Group__1__Impl )
            // InternalDBSchemaGen.g:5900:2: rule__ProcedureParameter__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ProcedureParameter__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcedureParameter__Group__1"


    // $ANTLR start "rule__ProcedureParameter__Group__1__Impl"
    // InternalDBSchemaGen.g:5906:1: rule__ProcedureParameter__Group__1__Impl : ( ( rule__ProcedureParameter__TypeAssignment_1 ) ) ;
    public final void rule__ProcedureParameter__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5910:1: ( ( ( rule__ProcedureParameter__TypeAssignment_1 ) ) )
            // InternalDBSchemaGen.g:5911:1: ( ( rule__ProcedureParameter__TypeAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:5911:1: ( ( rule__ProcedureParameter__TypeAssignment_1 ) )
            // InternalDBSchemaGen.g:5912:2: ( rule__ProcedureParameter__TypeAssignment_1 )
            {
             before(grammarAccess.getProcedureParameterAccess().getTypeAssignment_1()); 
            // InternalDBSchemaGen.g:5913:2: ( rule__ProcedureParameter__TypeAssignment_1 )
            // InternalDBSchemaGen.g:5913:3: rule__ProcedureParameter__TypeAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ProcedureParameter__TypeAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getProcedureParameterAccess().getTypeAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcedureParameter__Group__1__Impl"


    // $ANTLR start "rule__TableAlter__Group__0"
    // InternalDBSchemaGen.g:5922:1: rule__TableAlter__Group__0 : rule__TableAlter__Group__0__Impl rule__TableAlter__Group__1 ;
    public final void rule__TableAlter__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5926:1: ( rule__TableAlter__Group__0__Impl rule__TableAlter__Group__1 )
            // InternalDBSchemaGen.g:5927:2: rule__TableAlter__Group__0__Impl rule__TableAlter__Group__1
            {
            pushFollow(FOLLOW_56);
            rule__TableAlter__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__0"


    // $ANTLR start "rule__TableAlter__Group__0__Impl"
    // InternalDBSchemaGen.g:5934:1: rule__TableAlter__Group__0__Impl : ( 'alter' ) ;
    public final void rule__TableAlter__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5938:1: ( ( 'alter' ) )
            // InternalDBSchemaGen.g:5939:1: ( 'alter' )
            {
            // InternalDBSchemaGen.g:5939:1: ( 'alter' )
            // InternalDBSchemaGen.g:5940:2: 'alter'
            {
             before(grammarAccess.getTableAlterAccess().getAlterKeyword_0()); 
            match(input,86,FOLLOW_2); 
             after(grammarAccess.getTableAlterAccess().getAlterKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__0__Impl"


    // $ANTLR start "rule__TableAlter__Group__1"
    // InternalDBSchemaGen.g:5949:1: rule__TableAlter__Group__1 : rule__TableAlter__Group__1__Impl rule__TableAlter__Group__2 ;
    public final void rule__TableAlter__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5953:1: ( rule__TableAlter__Group__1__Impl rule__TableAlter__Group__2 )
            // InternalDBSchemaGen.g:5954:2: rule__TableAlter__Group__1__Impl rule__TableAlter__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__TableAlter__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__1"


    // $ANTLR start "rule__TableAlter__Group__1__Impl"
    // InternalDBSchemaGen.g:5961:1: rule__TableAlter__Group__1__Impl : ( 'table' ) ;
    public final void rule__TableAlter__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5965:1: ( ( 'table' ) )
            // InternalDBSchemaGen.g:5966:1: ( 'table' )
            {
            // InternalDBSchemaGen.g:5966:1: ( 'table' )
            // InternalDBSchemaGen.g:5967:2: 'table'
            {
             before(grammarAccess.getTableAlterAccess().getTableKeyword_1()); 
            match(input,50,FOLLOW_2); 
             after(grammarAccess.getTableAlterAccess().getTableKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__1__Impl"


    // $ANTLR start "rule__TableAlter__Group__2"
    // InternalDBSchemaGen.g:5976:1: rule__TableAlter__Group__2 : rule__TableAlter__Group__2__Impl rule__TableAlter__Group__3 ;
    public final void rule__TableAlter__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5980:1: ( rule__TableAlter__Group__2__Impl rule__TableAlter__Group__3 )
            // InternalDBSchemaGen.g:5981:2: rule__TableAlter__Group__2__Impl rule__TableAlter__Group__3
            {
            pushFollow(FOLLOW_7);
            rule__TableAlter__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__2"


    // $ANTLR start "rule__TableAlter__Group__2__Impl"
    // InternalDBSchemaGen.g:5988:1: rule__TableAlter__Group__2__Impl : ( ( rule__TableAlter__TableAssignment_2 ) ) ;
    public final void rule__TableAlter__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:5992:1: ( ( ( rule__TableAlter__TableAssignment_2 ) ) )
            // InternalDBSchemaGen.g:5993:1: ( ( rule__TableAlter__TableAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:5993:1: ( ( rule__TableAlter__TableAssignment_2 ) )
            // InternalDBSchemaGen.g:5994:2: ( rule__TableAlter__TableAssignment_2 )
            {
             before(grammarAccess.getTableAlterAccess().getTableAssignment_2()); 
            // InternalDBSchemaGen.g:5995:2: ( rule__TableAlter__TableAssignment_2 )
            // InternalDBSchemaGen.g:5995:3: rule__TableAlter__TableAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__TableAlter__TableAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getTableAlterAccess().getTableAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__2__Impl"


    // $ANTLR start "rule__TableAlter__Group__3"
    // InternalDBSchemaGen.g:6003:1: rule__TableAlter__Group__3 : rule__TableAlter__Group__3__Impl rule__TableAlter__Group__4 ;
    public final void rule__TableAlter__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6007:1: ( rule__TableAlter__Group__3__Impl rule__TableAlter__Group__4 )
            // InternalDBSchemaGen.g:6008:2: rule__TableAlter__Group__3__Impl rule__TableAlter__Group__4
            {
            pushFollow(FOLLOW_57);
            rule__TableAlter__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__3"


    // $ANTLR start "rule__TableAlter__Group__3__Impl"
    // InternalDBSchemaGen.g:6015:1: rule__TableAlter__Group__3__Impl : ( '{' ) ;
    public final void rule__TableAlter__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6019:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:6020:1: ( '{' )
            {
            // InternalDBSchemaGen.g:6020:1: ( '{' )
            // InternalDBSchemaGen.g:6021:2: '{'
            {
             before(grammarAccess.getTableAlterAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getTableAlterAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__3__Impl"


    // $ANTLR start "rule__TableAlter__Group__4"
    // InternalDBSchemaGen.g:6030:1: rule__TableAlter__Group__4 : rule__TableAlter__Group__4__Impl rule__TableAlter__Group__5 ;
    public final void rule__TableAlter__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6034:1: ( rule__TableAlter__Group__4__Impl rule__TableAlter__Group__5 )
            // InternalDBSchemaGen.g:6035:2: rule__TableAlter__Group__4__Impl rule__TableAlter__Group__5
            {
            pushFollow(FOLLOW_57);
            rule__TableAlter__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__4"


    // $ANTLR start "rule__TableAlter__Group__4__Impl"
    // InternalDBSchemaGen.g:6042:1: rule__TableAlter__Group__4__Impl : ( ( rule__TableAlter__ModificationsAssignment_4 )* ) ;
    public final void rule__TableAlter__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6046:1: ( ( ( rule__TableAlter__ModificationsAssignment_4 )* ) )
            // InternalDBSchemaGen.g:6047:1: ( ( rule__TableAlter__ModificationsAssignment_4 )* )
            {
            // InternalDBSchemaGen.g:6047:1: ( ( rule__TableAlter__ModificationsAssignment_4 )* )
            // InternalDBSchemaGen.g:6048:2: ( rule__TableAlter__ModificationsAssignment_4 )*
            {
             before(grammarAccess.getTableAlterAccess().getModificationsAssignment_4()); 
            // InternalDBSchemaGen.g:6049:2: ( rule__TableAlter__ModificationsAssignment_4 )*
            loop39:
            do {
                int alt39=2;
                int LA39_0 = input.LA(1);

                if ( (LA39_0==87||(LA39_0>=89 && LA39_0<=91)) ) {
                    alt39=1;
                }


                switch (alt39) {
            	case 1 :
            	    // InternalDBSchemaGen.g:6049:3: rule__TableAlter__ModificationsAssignment_4
            	    {
            	    pushFollow(FOLLOW_58);
            	    rule__TableAlter__ModificationsAssignment_4();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop39;
                }
            } while (true);

             after(grammarAccess.getTableAlterAccess().getModificationsAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__4__Impl"


    // $ANTLR start "rule__TableAlter__Group__5"
    // InternalDBSchemaGen.g:6057:1: rule__TableAlter__Group__5 : rule__TableAlter__Group__5__Impl ;
    public final void rule__TableAlter__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6061:1: ( rule__TableAlter__Group__5__Impl )
            // InternalDBSchemaGen.g:6062:2: rule__TableAlter__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TableAlter__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__5"


    // $ANTLR start "rule__TableAlter__Group__5__Impl"
    // InternalDBSchemaGen.g:6068:1: rule__TableAlter__Group__5__Impl : ( '}' ) ;
    public final void rule__TableAlter__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6072:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:6073:1: ( '}' )
            {
            // InternalDBSchemaGen.g:6073:1: ( '}' )
            // InternalDBSchemaGen.g:6074:2: '}'
            {
             before(grammarAccess.getTableAlterAccess().getRightCurlyBracketKeyword_5()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getTableAlterAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__Group__5__Impl"


    // $ANTLR start "rule__AddColumnModification__Group__0"
    // InternalDBSchemaGen.g:6084:1: rule__AddColumnModification__Group__0 : rule__AddColumnModification__Group__0__Impl rule__AddColumnModification__Group__1 ;
    public final void rule__AddColumnModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6088:1: ( rule__AddColumnModification__Group__0__Impl rule__AddColumnModification__Group__1 )
            // InternalDBSchemaGen.g:6089:2: rule__AddColumnModification__Group__0__Impl rule__AddColumnModification__Group__1
            {
            pushFollow(FOLLOW_59);
            rule__AddColumnModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AddColumnModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__Group__0"


    // $ANTLR start "rule__AddColumnModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6096:1: rule__AddColumnModification__Group__0__Impl : ( 'add' ) ;
    public final void rule__AddColumnModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6100:1: ( ( 'add' ) )
            // InternalDBSchemaGen.g:6101:1: ( 'add' )
            {
            // InternalDBSchemaGen.g:6101:1: ( 'add' )
            // InternalDBSchemaGen.g:6102:2: 'add'
            {
             before(grammarAccess.getAddColumnModificationAccess().getAddKeyword_0()); 
            match(input,87,FOLLOW_2); 
             after(grammarAccess.getAddColumnModificationAccess().getAddKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__Group__0__Impl"


    // $ANTLR start "rule__AddColumnModification__Group__1"
    // InternalDBSchemaGen.g:6111:1: rule__AddColumnModification__Group__1 : rule__AddColumnModification__Group__1__Impl rule__AddColumnModification__Group__2 ;
    public final void rule__AddColumnModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6115:1: ( rule__AddColumnModification__Group__1__Impl rule__AddColumnModification__Group__2 )
            // InternalDBSchemaGen.g:6116:2: rule__AddColumnModification__Group__1__Impl rule__AddColumnModification__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__AddColumnModification__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AddColumnModification__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__Group__1"


    // $ANTLR start "rule__AddColumnModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6123:1: rule__AddColumnModification__Group__1__Impl : ( 'column' ) ;
    public final void rule__AddColumnModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6127:1: ( ( 'column' ) )
            // InternalDBSchemaGen.g:6128:1: ( 'column' )
            {
            // InternalDBSchemaGen.g:6128:1: ( 'column' )
            // InternalDBSchemaGen.g:6129:2: 'column'
            {
             before(grammarAccess.getAddColumnModificationAccess().getColumnKeyword_1()); 
            match(input,88,FOLLOW_2); 
             after(grammarAccess.getAddColumnModificationAccess().getColumnKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__Group__1__Impl"


    // $ANTLR start "rule__AddColumnModification__Group__2"
    // InternalDBSchemaGen.g:6138:1: rule__AddColumnModification__Group__2 : rule__AddColumnModification__Group__2__Impl ;
    public final void rule__AddColumnModification__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6142:1: ( rule__AddColumnModification__Group__2__Impl )
            // InternalDBSchemaGen.g:6143:2: rule__AddColumnModification__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AddColumnModification__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__Group__2"


    // $ANTLR start "rule__AddColumnModification__Group__2__Impl"
    // InternalDBSchemaGen.g:6149:1: rule__AddColumnModification__Group__2__Impl : ( ( rule__AddColumnModification__ColumnAssignment_2 ) ) ;
    public final void rule__AddColumnModification__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6153:1: ( ( ( rule__AddColumnModification__ColumnAssignment_2 ) ) )
            // InternalDBSchemaGen.g:6154:1: ( ( rule__AddColumnModification__ColumnAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:6154:1: ( ( rule__AddColumnModification__ColumnAssignment_2 ) )
            // InternalDBSchemaGen.g:6155:2: ( rule__AddColumnModification__ColumnAssignment_2 )
            {
             before(grammarAccess.getAddColumnModificationAccess().getColumnAssignment_2()); 
            // InternalDBSchemaGen.g:6156:2: ( rule__AddColumnModification__ColumnAssignment_2 )
            // InternalDBSchemaGen.g:6156:3: rule__AddColumnModification__ColumnAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__AddColumnModification__ColumnAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getAddColumnModificationAccess().getColumnAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__Group__2__Impl"


    // $ANTLR start "rule__DropColumnModification__Group__0"
    // InternalDBSchemaGen.g:6165:1: rule__DropColumnModification__Group__0 : rule__DropColumnModification__Group__0__Impl rule__DropColumnModification__Group__1 ;
    public final void rule__DropColumnModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6169:1: ( rule__DropColumnModification__Group__0__Impl rule__DropColumnModification__Group__1 )
            // InternalDBSchemaGen.g:6170:2: rule__DropColumnModification__Group__0__Impl rule__DropColumnModification__Group__1
            {
            pushFollow(FOLLOW_59);
            rule__DropColumnModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DropColumnModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__Group__0"


    // $ANTLR start "rule__DropColumnModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6177:1: rule__DropColumnModification__Group__0__Impl : ( 'drop' ) ;
    public final void rule__DropColumnModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6181:1: ( ( 'drop' ) )
            // InternalDBSchemaGen.g:6182:1: ( 'drop' )
            {
            // InternalDBSchemaGen.g:6182:1: ( 'drop' )
            // InternalDBSchemaGen.g:6183:2: 'drop'
            {
             before(grammarAccess.getDropColumnModificationAccess().getDropKeyword_0()); 
            match(input,89,FOLLOW_2); 
             after(grammarAccess.getDropColumnModificationAccess().getDropKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__Group__0__Impl"


    // $ANTLR start "rule__DropColumnModification__Group__1"
    // InternalDBSchemaGen.g:6192:1: rule__DropColumnModification__Group__1 : rule__DropColumnModification__Group__1__Impl rule__DropColumnModification__Group__2 ;
    public final void rule__DropColumnModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6196:1: ( rule__DropColumnModification__Group__1__Impl rule__DropColumnModification__Group__2 )
            // InternalDBSchemaGen.g:6197:2: rule__DropColumnModification__Group__1__Impl rule__DropColumnModification__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__DropColumnModification__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DropColumnModification__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__Group__1"


    // $ANTLR start "rule__DropColumnModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6204:1: rule__DropColumnModification__Group__1__Impl : ( 'column' ) ;
    public final void rule__DropColumnModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6208:1: ( ( 'column' ) )
            // InternalDBSchemaGen.g:6209:1: ( 'column' )
            {
            // InternalDBSchemaGen.g:6209:1: ( 'column' )
            // InternalDBSchemaGen.g:6210:2: 'column'
            {
             before(grammarAccess.getDropColumnModificationAccess().getColumnKeyword_1()); 
            match(input,88,FOLLOW_2); 
             after(grammarAccess.getDropColumnModificationAccess().getColumnKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__Group__1__Impl"


    // $ANTLR start "rule__DropColumnModification__Group__2"
    // InternalDBSchemaGen.g:6219:1: rule__DropColumnModification__Group__2 : rule__DropColumnModification__Group__2__Impl ;
    public final void rule__DropColumnModification__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6223:1: ( rule__DropColumnModification__Group__2__Impl )
            // InternalDBSchemaGen.g:6224:2: rule__DropColumnModification__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DropColumnModification__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__Group__2"


    // $ANTLR start "rule__DropColumnModification__Group__2__Impl"
    // InternalDBSchemaGen.g:6230:1: rule__DropColumnModification__Group__2__Impl : ( ( rule__DropColumnModification__NameAssignment_2 ) ) ;
    public final void rule__DropColumnModification__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6234:1: ( ( ( rule__DropColumnModification__NameAssignment_2 ) ) )
            // InternalDBSchemaGen.g:6235:1: ( ( rule__DropColumnModification__NameAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:6235:1: ( ( rule__DropColumnModification__NameAssignment_2 ) )
            // InternalDBSchemaGen.g:6236:2: ( rule__DropColumnModification__NameAssignment_2 )
            {
             before(grammarAccess.getDropColumnModificationAccess().getNameAssignment_2()); 
            // InternalDBSchemaGen.g:6237:2: ( rule__DropColumnModification__NameAssignment_2 )
            // InternalDBSchemaGen.g:6237:3: rule__DropColumnModification__NameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__DropColumnModification__NameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getDropColumnModificationAccess().getNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__Group__2__Impl"


    // $ANTLR start "rule__ModifyColumnModification__Group__0"
    // InternalDBSchemaGen.g:6246:1: rule__ModifyColumnModification__Group__0 : rule__ModifyColumnModification__Group__0__Impl rule__ModifyColumnModification__Group__1 ;
    public final void rule__ModifyColumnModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6250:1: ( rule__ModifyColumnModification__Group__0__Impl rule__ModifyColumnModification__Group__1 )
            // InternalDBSchemaGen.g:6251:2: rule__ModifyColumnModification__Group__0__Impl rule__ModifyColumnModification__Group__1
            {
            pushFollow(FOLLOW_59);
            rule__ModifyColumnModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ModifyColumnModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__Group__0"


    // $ANTLR start "rule__ModifyColumnModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6258:1: rule__ModifyColumnModification__Group__0__Impl : ( 'modify' ) ;
    public final void rule__ModifyColumnModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6262:1: ( ( 'modify' ) )
            // InternalDBSchemaGen.g:6263:1: ( 'modify' )
            {
            // InternalDBSchemaGen.g:6263:1: ( 'modify' )
            // InternalDBSchemaGen.g:6264:2: 'modify'
            {
             before(grammarAccess.getModifyColumnModificationAccess().getModifyKeyword_0()); 
            match(input,90,FOLLOW_2); 
             after(grammarAccess.getModifyColumnModificationAccess().getModifyKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__Group__0__Impl"


    // $ANTLR start "rule__ModifyColumnModification__Group__1"
    // InternalDBSchemaGen.g:6273:1: rule__ModifyColumnModification__Group__1 : rule__ModifyColumnModification__Group__1__Impl rule__ModifyColumnModification__Group__2 ;
    public final void rule__ModifyColumnModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6277:1: ( rule__ModifyColumnModification__Group__1__Impl rule__ModifyColumnModification__Group__2 )
            // InternalDBSchemaGen.g:6278:2: rule__ModifyColumnModification__Group__1__Impl rule__ModifyColumnModification__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__ModifyColumnModification__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ModifyColumnModification__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__Group__1"


    // $ANTLR start "rule__ModifyColumnModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6285:1: rule__ModifyColumnModification__Group__1__Impl : ( 'column' ) ;
    public final void rule__ModifyColumnModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6289:1: ( ( 'column' ) )
            // InternalDBSchemaGen.g:6290:1: ( 'column' )
            {
            // InternalDBSchemaGen.g:6290:1: ( 'column' )
            // InternalDBSchemaGen.g:6291:2: 'column'
            {
             before(grammarAccess.getModifyColumnModificationAccess().getColumnKeyword_1()); 
            match(input,88,FOLLOW_2); 
             after(grammarAccess.getModifyColumnModificationAccess().getColumnKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__Group__1__Impl"


    // $ANTLR start "rule__ModifyColumnModification__Group__2"
    // InternalDBSchemaGen.g:6300:1: rule__ModifyColumnModification__Group__2 : rule__ModifyColumnModification__Group__2__Impl ;
    public final void rule__ModifyColumnModification__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6304:1: ( rule__ModifyColumnModification__Group__2__Impl )
            // InternalDBSchemaGen.g:6305:2: rule__ModifyColumnModification__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ModifyColumnModification__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__Group__2"


    // $ANTLR start "rule__ModifyColumnModification__Group__2__Impl"
    // InternalDBSchemaGen.g:6311:1: rule__ModifyColumnModification__Group__2__Impl : ( ( rule__ModifyColumnModification__ColumnAssignment_2 ) ) ;
    public final void rule__ModifyColumnModification__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6315:1: ( ( ( rule__ModifyColumnModification__ColumnAssignment_2 ) ) )
            // InternalDBSchemaGen.g:6316:1: ( ( rule__ModifyColumnModification__ColumnAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:6316:1: ( ( rule__ModifyColumnModification__ColumnAssignment_2 ) )
            // InternalDBSchemaGen.g:6317:2: ( rule__ModifyColumnModification__ColumnAssignment_2 )
            {
             before(grammarAccess.getModifyColumnModificationAccess().getColumnAssignment_2()); 
            // InternalDBSchemaGen.g:6318:2: ( rule__ModifyColumnModification__ColumnAssignment_2 )
            // InternalDBSchemaGen.g:6318:3: rule__ModifyColumnModification__ColumnAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ModifyColumnModification__ColumnAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getModifyColumnModificationAccess().getColumnAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__Group__2__Impl"


    // $ANTLR start "rule__RenameColumnModification__Group__0"
    // InternalDBSchemaGen.g:6327:1: rule__RenameColumnModification__Group__0 : rule__RenameColumnModification__Group__0__Impl rule__RenameColumnModification__Group__1 ;
    public final void rule__RenameColumnModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6331:1: ( rule__RenameColumnModification__Group__0__Impl rule__RenameColumnModification__Group__1 )
            // InternalDBSchemaGen.g:6332:2: rule__RenameColumnModification__Group__0__Impl rule__RenameColumnModification__Group__1
            {
            pushFollow(FOLLOW_59);
            rule__RenameColumnModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__0"


    // $ANTLR start "rule__RenameColumnModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6339:1: rule__RenameColumnModification__Group__0__Impl : ( 'rename' ) ;
    public final void rule__RenameColumnModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6343:1: ( ( 'rename' ) )
            // InternalDBSchemaGen.g:6344:1: ( 'rename' )
            {
            // InternalDBSchemaGen.g:6344:1: ( 'rename' )
            // InternalDBSchemaGen.g:6345:2: 'rename'
            {
             before(grammarAccess.getRenameColumnModificationAccess().getRenameKeyword_0()); 
            match(input,91,FOLLOW_2); 
             after(grammarAccess.getRenameColumnModificationAccess().getRenameKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__0__Impl"


    // $ANTLR start "rule__RenameColumnModification__Group__1"
    // InternalDBSchemaGen.g:6354:1: rule__RenameColumnModification__Group__1 : rule__RenameColumnModification__Group__1__Impl rule__RenameColumnModification__Group__2 ;
    public final void rule__RenameColumnModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6358:1: ( rule__RenameColumnModification__Group__1__Impl rule__RenameColumnModification__Group__2 )
            // InternalDBSchemaGen.g:6359:2: rule__RenameColumnModification__Group__1__Impl rule__RenameColumnModification__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__RenameColumnModification__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__1"


    // $ANTLR start "rule__RenameColumnModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6366:1: rule__RenameColumnModification__Group__1__Impl : ( 'column' ) ;
    public final void rule__RenameColumnModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6370:1: ( ( 'column' ) )
            // InternalDBSchemaGen.g:6371:1: ( 'column' )
            {
            // InternalDBSchemaGen.g:6371:1: ( 'column' )
            // InternalDBSchemaGen.g:6372:2: 'column'
            {
             before(grammarAccess.getRenameColumnModificationAccess().getColumnKeyword_1()); 
            match(input,88,FOLLOW_2); 
             after(grammarAccess.getRenameColumnModificationAccess().getColumnKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__1__Impl"


    // $ANTLR start "rule__RenameColumnModification__Group__2"
    // InternalDBSchemaGen.g:6381:1: rule__RenameColumnModification__Group__2 : rule__RenameColumnModification__Group__2__Impl rule__RenameColumnModification__Group__3 ;
    public final void rule__RenameColumnModification__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6385:1: ( rule__RenameColumnModification__Group__2__Impl rule__RenameColumnModification__Group__3 )
            // InternalDBSchemaGen.g:6386:2: rule__RenameColumnModification__Group__2__Impl rule__RenameColumnModification__Group__3
            {
            pushFollow(FOLLOW_60);
            rule__RenameColumnModification__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__2"


    // $ANTLR start "rule__RenameColumnModification__Group__2__Impl"
    // InternalDBSchemaGen.g:6393:1: rule__RenameColumnModification__Group__2__Impl : ( ( rule__RenameColumnModification__OldNameAssignment_2 ) ) ;
    public final void rule__RenameColumnModification__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6397:1: ( ( ( rule__RenameColumnModification__OldNameAssignment_2 ) ) )
            // InternalDBSchemaGen.g:6398:1: ( ( rule__RenameColumnModification__OldNameAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:6398:1: ( ( rule__RenameColumnModification__OldNameAssignment_2 ) )
            // InternalDBSchemaGen.g:6399:2: ( rule__RenameColumnModification__OldNameAssignment_2 )
            {
             before(grammarAccess.getRenameColumnModificationAccess().getOldNameAssignment_2()); 
            // InternalDBSchemaGen.g:6400:2: ( rule__RenameColumnModification__OldNameAssignment_2 )
            // InternalDBSchemaGen.g:6400:3: rule__RenameColumnModification__OldNameAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__OldNameAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getRenameColumnModificationAccess().getOldNameAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__2__Impl"


    // $ANTLR start "rule__RenameColumnModification__Group__3"
    // InternalDBSchemaGen.g:6408:1: rule__RenameColumnModification__Group__3 : rule__RenameColumnModification__Group__3__Impl rule__RenameColumnModification__Group__4 ;
    public final void rule__RenameColumnModification__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6412:1: ( rule__RenameColumnModification__Group__3__Impl rule__RenameColumnModification__Group__4 )
            // InternalDBSchemaGen.g:6413:2: rule__RenameColumnModification__Group__3__Impl rule__RenameColumnModification__Group__4
            {
            pushFollow(FOLLOW_3);
            rule__RenameColumnModification__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__3"


    // $ANTLR start "rule__RenameColumnModification__Group__3__Impl"
    // InternalDBSchemaGen.g:6420:1: rule__RenameColumnModification__Group__3__Impl : ( 'to' ) ;
    public final void rule__RenameColumnModification__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6424:1: ( ( 'to' ) )
            // InternalDBSchemaGen.g:6425:1: ( 'to' )
            {
            // InternalDBSchemaGen.g:6425:1: ( 'to' )
            // InternalDBSchemaGen.g:6426:2: 'to'
            {
             before(grammarAccess.getRenameColumnModificationAccess().getToKeyword_3()); 
            match(input,92,FOLLOW_2); 
             after(grammarAccess.getRenameColumnModificationAccess().getToKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__3__Impl"


    // $ANTLR start "rule__RenameColumnModification__Group__4"
    // InternalDBSchemaGen.g:6435:1: rule__RenameColumnModification__Group__4 : rule__RenameColumnModification__Group__4__Impl ;
    public final void rule__RenameColumnModification__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6439:1: ( rule__RenameColumnModification__Group__4__Impl )
            // InternalDBSchemaGen.g:6440:2: rule__RenameColumnModification__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__4"


    // $ANTLR start "rule__RenameColumnModification__Group__4__Impl"
    // InternalDBSchemaGen.g:6446:1: rule__RenameColumnModification__Group__4__Impl : ( ( rule__RenameColumnModification__NewNameAssignment_4 ) ) ;
    public final void rule__RenameColumnModification__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6450:1: ( ( ( rule__RenameColumnModification__NewNameAssignment_4 ) ) )
            // InternalDBSchemaGen.g:6451:1: ( ( rule__RenameColumnModification__NewNameAssignment_4 ) )
            {
            // InternalDBSchemaGen.g:6451:1: ( ( rule__RenameColumnModification__NewNameAssignment_4 ) )
            // InternalDBSchemaGen.g:6452:2: ( rule__RenameColumnModification__NewNameAssignment_4 )
            {
             before(grammarAccess.getRenameColumnModificationAccess().getNewNameAssignment_4()); 
            // InternalDBSchemaGen.g:6453:2: ( rule__RenameColumnModification__NewNameAssignment_4 )
            // InternalDBSchemaGen.g:6453:3: rule__RenameColumnModification__NewNameAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__RenameColumnModification__NewNameAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getRenameColumnModificationAccess().getNewNameAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__Group__4__Impl"


    // $ANTLR start "rule__AddConstraintModification__Group__0"
    // InternalDBSchemaGen.g:6462:1: rule__AddConstraintModification__Group__0 : rule__AddConstraintModification__Group__0__Impl rule__AddConstraintModification__Group__1 ;
    public final void rule__AddConstraintModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6466:1: ( rule__AddConstraintModification__Group__0__Impl rule__AddConstraintModification__Group__1 )
            // InternalDBSchemaGen.g:6467:2: rule__AddConstraintModification__Group__0__Impl rule__AddConstraintModification__Group__1
            {
            pushFollow(FOLLOW_61);
            rule__AddConstraintModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AddConstraintModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddConstraintModification__Group__0"


    // $ANTLR start "rule__AddConstraintModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6474:1: rule__AddConstraintModification__Group__0__Impl : ( 'add' ) ;
    public final void rule__AddConstraintModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6478:1: ( ( 'add' ) )
            // InternalDBSchemaGen.g:6479:1: ( 'add' )
            {
            // InternalDBSchemaGen.g:6479:1: ( 'add' )
            // InternalDBSchemaGen.g:6480:2: 'add'
            {
             before(grammarAccess.getAddConstraintModificationAccess().getAddKeyword_0()); 
            match(input,87,FOLLOW_2); 
             after(grammarAccess.getAddConstraintModificationAccess().getAddKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddConstraintModification__Group__0__Impl"


    // $ANTLR start "rule__AddConstraintModification__Group__1"
    // InternalDBSchemaGen.g:6489:1: rule__AddConstraintModification__Group__1 : rule__AddConstraintModification__Group__1__Impl ;
    public final void rule__AddConstraintModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6493:1: ( rule__AddConstraintModification__Group__1__Impl )
            // InternalDBSchemaGen.g:6494:2: rule__AddConstraintModification__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AddConstraintModification__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddConstraintModification__Group__1"


    // $ANTLR start "rule__AddConstraintModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6500:1: rule__AddConstraintModification__Group__1__Impl : ( ( rule__AddConstraintModification__ConstraintAssignment_1 ) ) ;
    public final void rule__AddConstraintModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6504:1: ( ( ( rule__AddConstraintModification__ConstraintAssignment_1 ) ) )
            // InternalDBSchemaGen.g:6505:1: ( ( rule__AddConstraintModification__ConstraintAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:6505:1: ( ( rule__AddConstraintModification__ConstraintAssignment_1 ) )
            // InternalDBSchemaGen.g:6506:2: ( rule__AddConstraintModification__ConstraintAssignment_1 )
            {
             before(grammarAccess.getAddConstraintModificationAccess().getConstraintAssignment_1()); 
            // InternalDBSchemaGen.g:6507:2: ( rule__AddConstraintModification__ConstraintAssignment_1 )
            // InternalDBSchemaGen.g:6507:3: rule__AddConstraintModification__ConstraintAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__AddConstraintModification__ConstraintAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getAddConstraintModificationAccess().getConstraintAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddConstraintModification__Group__1__Impl"


    // $ANTLR start "rule__DropConstraintModification__Group__0"
    // InternalDBSchemaGen.g:6516:1: rule__DropConstraintModification__Group__0 : rule__DropConstraintModification__Group__0__Impl rule__DropConstraintModification__Group__1 ;
    public final void rule__DropConstraintModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6520:1: ( rule__DropConstraintModification__Group__0__Impl rule__DropConstraintModification__Group__1 )
            // InternalDBSchemaGen.g:6521:2: rule__DropConstraintModification__Group__0__Impl rule__DropConstraintModification__Group__1
            {
            pushFollow(FOLLOW_61);
            rule__DropConstraintModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DropConstraintModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropConstraintModification__Group__0"


    // $ANTLR start "rule__DropConstraintModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6528:1: rule__DropConstraintModification__Group__0__Impl : ( 'drop' ) ;
    public final void rule__DropConstraintModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6532:1: ( ( 'drop' ) )
            // InternalDBSchemaGen.g:6533:1: ( 'drop' )
            {
            // InternalDBSchemaGen.g:6533:1: ( 'drop' )
            // InternalDBSchemaGen.g:6534:2: 'drop'
            {
             before(grammarAccess.getDropConstraintModificationAccess().getDropKeyword_0()); 
            match(input,89,FOLLOW_2); 
             after(grammarAccess.getDropConstraintModificationAccess().getDropKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropConstraintModification__Group__0__Impl"


    // $ANTLR start "rule__DropConstraintModification__Group__1"
    // InternalDBSchemaGen.g:6543:1: rule__DropConstraintModification__Group__1 : rule__DropConstraintModification__Group__1__Impl ;
    public final void rule__DropConstraintModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6547:1: ( rule__DropConstraintModification__Group__1__Impl )
            // InternalDBSchemaGen.g:6548:2: rule__DropConstraintModification__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DropConstraintModification__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropConstraintModification__Group__1"


    // $ANTLR start "rule__DropConstraintModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6554:1: rule__DropConstraintModification__Group__1__Impl : ( ( rule__DropConstraintModification__ConstraintAssignment_1 ) ) ;
    public final void rule__DropConstraintModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6558:1: ( ( ( rule__DropConstraintModification__ConstraintAssignment_1 ) ) )
            // InternalDBSchemaGen.g:6559:1: ( ( rule__DropConstraintModification__ConstraintAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:6559:1: ( ( rule__DropConstraintModification__ConstraintAssignment_1 ) )
            // InternalDBSchemaGen.g:6560:2: ( rule__DropConstraintModification__ConstraintAssignment_1 )
            {
             before(grammarAccess.getDropConstraintModificationAccess().getConstraintAssignment_1()); 
            // InternalDBSchemaGen.g:6561:2: ( rule__DropConstraintModification__ConstraintAssignment_1 )
            // InternalDBSchemaGen.g:6561:3: rule__DropConstraintModification__ConstraintAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__DropConstraintModification__ConstraintAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getDropConstraintModificationAccess().getConstraintAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropConstraintModification__Group__1__Impl"


    // $ANTLR start "rule__ModifyConstraintModification__Group__0"
    // InternalDBSchemaGen.g:6570:1: rule__ModifyConstraintModification__Group__0 : rule__ModifyConstraintModification__Group__0__Impl rule__ModifyConstraintModification__Group__1 ;
    public final void rule__ModifyConstraintModification__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6574:1: ( rule__ModifyConstraintModification__Group__0__Impl rule__ModifyConstraintModification__Group__1 )
            // InternalDBSchemaGen.g:6575:2: rule__ModifyConstraintModification__Group__0__Impl rule__ModifyConstraintModification__Group__1
            {
            pushFollow(FOLLOW_61);
            rule__ModifyConstraintModification__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ModifyConstraintModification__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyConstraintModification__Group__0"


    // $ANTLR start "rule__ModifyConstraintModification__Group__0__Impl"
    // InternalDBSchemaGen.g:6582:1: rule__ModifyConstraintModification__Group__0__Impl : ( 'modify' ) ;
    public final void rule__ModifyConstraintModification__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6586:1: ( ( 'modify' ) )
            // InternalDBSchemaGen.g:6587:1: ( 'modify' )
            {
            // InternalDBSchemaGen.g:6587:1: ( 'modify' )
            // InternalDBSchemaGen.g:6588:2: 'modify'
            {
             before(grammarAccess.getModifyConstraintModificationAccess().getModifyKeyword_0()); 
            match(input,90,FOLLOW_2); 
             after(grammarAccess.getModifyConstraintModificationAccess().getModifyKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyConstraintModification__Group__0__Impl"


    // $ANTLR start "rule__ModifyConstraintModification__Group__1"
    // InternalDBSchemaGen.g:6597:1: rule__ModifyConstraintModification__Group__1 : rule__ModifyConstraintModification__Group__1__Impl ;
    public final void rule__ModifyConstraintModification__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6601:1: ( rule__ModifyConstraintModification__Group__1__Impl )
            // InternalDBSchemaGen.g:6602:2: rule__ModifyConstraintModification__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ModifyConstraintModification__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyConstraintModification__Group__1"


    // $ANTLR start "rule__ModifyConstraintModification__Group__1__Impl"
    // InternalDBSchemaGen.g:6608:1: rule__ModifyConstraintModification__Group__1__Impl : ( ( rule__ModifyConstraintModification__ConstraintAssignment_1 ) ) ;
    public final void rule__ModifyConstraintModification__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6612:1: ( ( ( rule__ModifyConstraintModification__ConstraintAssignment_1 ) ) )
            // InternalDBSchemaGen.g:6613:1: ( ( rule__ModifyConstraintModification__ConstraintAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:6613:1: ( ( rule__ModifyConstraintModification__ConstraintAssignment_1 ) )
            // InternalDBSchemaGen.g:6614:2: ( rule__ModifyConstraintModification__ConstraintAssignment_1 )
            {
             before(grammarAccess.getModifyConstraintModificationAccess().getConstraintAssignment_1()); 
            // InternalDBSchemaGen.g:6615:2: ( rule__ModifyConstraintModification__ConstraintAssignment_1 )
            // InternalDBSchemaGen.g:6615:3: rule__ModifyConstraintModification__ConstraintAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ModifyConstraintModification__ConstraintAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getModifyConstraintModificationAccess().getConstraintAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyConstraintModification__Group__1__Impl"


    // $ANTLR start "rule__ConstraintRef__Group_0__0"
    // InternalDBSchemaGen.g:6624:1: rule__ConstraintRef__Group_0__0 : rule__ConstraintRef__Group_0__0__Impl rule__ConstraintRef__Group_0__1 ;
    public final void rule__ConstraintRef__Group_0__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6628:1: ( rule__ConstraintRef__Group_0__0__Impl rule__ConstraintRef__Group_0__1 )
            // InternalDBSchemaGen.g:6629:2: rule__ConstraintRef__Group_0__0__Impl rule__ConstraintRef__Group_0__1
            {
            pushFollow(FOLLOW_3);
            rule__ConstraintRef__Group_0__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Group_0__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_0__0"


    // $ANTLR start "rule__ConstraintRef__Group_0__0__Impl"
    // InternalDBSchemaGen.g:6636:1: rule__ConstraintRef__Group_0__0__Impl : ( 'primary_key' ) ;
    public final void rule__ConstraintRef__Group_0__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6640:1: ( ( 'primary_key' ) )
            // InternalDBSchemaGen.g:6641:1: ( 'primary_key' )
            {
            // InternalDBSchemaGen.g:6641:1: ( 'primary_key' )
            // InternalDBSchemaGen.g:6642:2: 'primary_key'
            {
             before(grammarAccess.getConstraintRefAccess().getPrimary_keyKeyword_0_0()); 
            match(input,57,FOLLOW_2); 
             after(grammarAccess.getConstraintRefAccess().getPrimary_keyKeyword_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_0__0__Impl"


    // $ANTLR start "rule__ConstraintRef__Group_0__1"
    // InternalDBSchemaGen.g:6651:1: rule__ConstraintRef__Group_0__1 : rule__ConstraintRef__Group_0__1__Impl ;
    public final void rule__ConstraintRef__Group_0__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6655:1: ( rule__ConstraintRef__Group_0__1__Impl )
            // InternalDBSchemaGen.g:6656:2: rule__ConstraintRef__Group_0__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Group_0__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_0__1"


    // $ANTLR start "rule__ConstraintRef__Group_0__1__Impl"
    // InternalDBSchemaGen.g:6662:1: rule__ConstraintRef__Group_0__1__Impl : ( ( rule__ConstraintRef__ColumnAssignment_0_1 ) ) ;
    public final void rule__ConstraintRef__Group_0__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6666:1: ( ( ( rule__ConstraintRef__ColumnAssignment_0_1 ) ) )
            // InternalDBSchemaGen.g:6667:1: ( ( rule__ConstraintRef__ColumnAssignment_0_1 ) )
            {
            // InternalDBSchemaGen.g:6667:1: ( ( rule__ConstraintRef__ColumnAssignment_0_1 ) )
            // InternalDBSchemaGen.g:6668:2: ( rule__ConstraintRef__ColumnAssignment_0_1 )
            {
             before(grammarAccess.getConstraintRefAccess().getColumnAssignment_0_1()); 
            // InternalDBSchemaGen.g:6669:2: ( rule__ConstraintRef__ColumnAssignment_0_1 )
            // InternalDBSchemaGen.g:6669:3: rule__ConstraintRef__ColumnAssignment_0_1
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__ColumnAssignment_0_1();

            state._fsp--;


            }

             after(grammarAccess.getConstraintRefAccess().getColumnAssignment_0_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_0__1__Impl"


    // $ANTLR start "rule__ConstraintRef__Group_1__0"
    // InternalDBSchemaGen.g:6678:1: rule__ConstraintRef__Group_1__0 : rule__ConstraintRef__Group_1__0__Impl rule__ConstraintRef__Group_1__1 ;
    public final void rule__ConstraintRef__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6682:1: ( rule__ConstraintRef__Group_1__0__Impl rule__ConstraintRef__Group_1__1 )
            // InternalDBSchemaGen.g:6683:2: rule__ConstraintRef__Group_1__0__Impl rule__ConstraintRef__Group_1__1
            {
            pushFollow(FOLLOW_3);
            rule__ConstraintRef__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Group_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_1__0"


    // $ANTLR start "rule__ConstraintRef__Group_1__0__Impl"
    // InternalDBSchemaGen.g:6690:1: rule__ConstraintRef__Group_1__0__Impl : ( 'foreign_key' ) ;
    public final void rule__ConstraintRef__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6694:1: ( ( 'foreign_key' ) )
            // InternalDBSchemaGen.g:6695:1: ( 'foreign_key' )
            {
            // InternalDBSchemaGen.g:6695:1: ( 'foreign_key' )
            // InternalDBSchemaGen.g:6696:2: 'foreign_key'
            {
             before(grammarAccess.getConstraintRefAccess().getForeign_keyKeyword_1_0()); 
            match(input,58,FOLLOW_2); 
             after(grammarAccess.getConstraintRefAccess().getForeign_keyKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_1__0__Impl"


    // $ANTLR start "rule__ConstraintRef__Group_1__1"
    // InternalDBSchemaGen.g:6705:1: rule__ConstraintRef__Group_1__1 : rule__ConstraintRef__Group_1__1__Impl ;
    public final void rule__ConstraintRef__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6709:1: ( rule__ConstraintRef__Group_1__1__Impl )
            // InternalDBSchemaGen.g:6710:2: rule__ConstraintRef__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Group_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_1__1"


    // $ANTLR start "rule__ConstraintRef__Group_1__1__Impl"
    // InternalDBSchemaGen.g:6716:1: rule__ConstraintRef__Group_1__1__Impl : ( ( rule__ConstraintRef__ColumnAssignment_1_1 ) ) ;
    public final void rule__ConstraintRef__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6720:1: ( ( ( rule__ConstraintRef__ColumnAssignment_1_1 ) ) )
            // InternalDBSchemaGen.g:6721:1: ( ( rule__ConstraintRef__ColumnAssignment_1_1 ) )
            {
            // InternalDBSchemaGen.g:6721:1: ( ( rule__ConstraintRef__ColumnAssignment_1_1 ) )
            // InternalDBSchemaGen.g:6722:2: ( rule__ConstraintRef__ColumnAssignment_1_1 )
            {
             before(grammarAccess.getConstraintRefAccess().getColumnAssignment_1_1()); 
            // InternalDBSchemaGen.g:6723:2: ( rule__ConstraintRef__ColumnAssignment_1_1 )
            // InternalDBSchemaGen.g:6723:3: rule__ConstraintRef__ColumnAssignment_1_1
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__ColumnAssignment_1_1();

            state._fsp--;


            }

             after(grammarAccess.getConstraintRefAccess().getColumnAssignment_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_1__1__Impl"


    // $ANTLR start "rule__ConstraintRef__Group_2__0"
    // InternalDBSchemaGen.g:6732:1: rule__ConstraintRef__Group_2__0 : rule__ConstraintRef__Group_2__0__Impl rule__ConstraintRef__Group_2__1 ;
    public final void rule__ConstraintRef__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6736:1: ( rule__ConstraintRef__Group_2__0__Impl rule__ConstraintRef__Group_2__1 )
            // InternalDBSchemaGen.g:6737:2: rule__ConstraintRef__Group_2__0__Impl rule__ConstraintRef__Group_2__1
            {
            pushFollow(FOLLOW_3);
            rule__ConstraintRef__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_2__0"


    // $ANTLR start "rule__ConstraintRef__Group_2__0__Impl"
    // InternalDBSchemaGen.g:6744:1: rule__ConstraintRef__Group_2__0__Impl : ( 'unique' ) ;
    public final void rule__ConstraintRef__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6748:1: ( ( 'unique' ) )
            // InternalDBSchemaGen.g:6749:1: ( 'unique' )
            {
            // InternalDBSchemaGen.g:6749:1: ( 'unique' )
            // InternalDBSchemaGen.g:6750:2: 'unique'
            {
             before(grammarAccess.getConstraintRefAccess().getUniqueKeyword_2_0()); 
            match(input,62,FOLLOW_2); 
             after(grammarAccess.getConstraintRefAccess().getUniqueKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_2__0__Impl"


    // $ANTLR start "rule__ConstraintRef__Group_2__1"
    // InternalDBSchemaGen.g:6759:1: rule__ConstraintRef__Group_2__1 : rule__ConstraintRef__Group_2__1__Impl ;
    public final void rule__ConstraintRef__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6763:1: ( rule__ConstraintRef__Group_2__1__Impl )
            // InternalDBSchemaGen.g:6764:2: rule__ConstraintRef__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_2__1"


    // $ANTLR start "rule__ConstraintRef__Group_2__1__Impl"
    // InternalDBSchemaGen.g:6770:1: rule__ConstraintRef__Group_2__1__Impl : ( ( rule__ConstraintRef__ColumnAssignment_2_1 ) ) ;
    public final void rule__ConstraintRef__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6774:1: ( ( ( rule__ConstraintRef__ColumnAssignment_2_1 ) ) )
            // InternalDBSchemaGen.g:6775:1: ( ( rule__ConstraintRef__ColumnAssignment_2_1 ) )
            {
            // InternalDBSchemaGen.g:6775:1: ( ( rule__ConstraintRef__ColumnAssignment_2_1 ) )
            // InternalDBSchemaGen.g:6776:2: ( rule__ConstraintRef__ColumnAssignment_2_1 )
            {
             before(grammarAccess.getConstraintRefAccess().getColumnAssignment_2_1()); 
            // InternalDBSchemaGen.g:6777:2: ( rule__ConstraintRef__ColumnAssignment_2_1 )
            // InternalDBSchemaGen.g:6777:3: rule__ConstraintRef__ColumnAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__ConstraintRef__ColumnAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getConstraintRefAccess().getColumnAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__Group_2__1__Impl"


    // $ANTLR start "rule__DropTableCommand__Group__0"
    // InternalDBSchemaGen.g:6786:1: rule__DropTableCommand__Group__0 : rule__DropTableCommand__Group__0__Impl rule__DropTableCommand__Group__1 ;
    public final void rule__DropTableCommand__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6790:1: ( rule__DropTableCommand__Group__0__Impl rule__DropTableCommand__Group__1 )
            // InternalDBSchemaGen.g:6791:2: rule__DropTableCommand__Group__0__Impl rule__DropTableCommand__Group__1
            {
            pushFollow(FOLLOW_56);
            rule__DropTableCommand__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DropTableCommand__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__0"


    // $ANTLR start "rule__DropTableCommand__Group__0__Impl"
    // InternalDBSchemaGen.g:6798:1: rule__DropTableCommand__Group__0__Impl : ( 'drop' ) ;
    public final void rule__DropTableCommand__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6802:1: ( ( 'drop' ) )
            // InternalDBSchemaGen.g:6803:1: ( 'drop' )
            {
            // InternalDBSchemaGen.g:6803:1: ( 'drop' )
            // InternalDBSchemaGen.g:6804:2: 'drop'
            {
             before(grammarAccess.getDropTableCommandAccess().getDropKeyword_0()); 
            match(input,89,FOLLOW_2); 
             after(grammarAccess.getDropTableCommandAccess().getDropKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__0__Impl"


    // $ANTLR start "rule__DropTableCommand__Group__1"
    // InternalDBSchemaGen.g:6813:1: rule__DropTableCommand__Group__1 : rule__DropTableCommand__Group__1__Impl rule__DropTableCommand__Group__2 ;
    public final void rule__DropTableCommand__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6817:1: ( rule__DropTableCommand__Group__1__Impl rule__DropTableCommand__Group__2 )
            // InternalDBSchemaGen.g:6818:2: rule__DropTableCommand__Group__1__Impl rule__DropTableCommand__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__DropTableCommand__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DropTableCommand__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__1"


    // $ANTLR start "rule__DropTableCommand__Group__1__Impl"
    // InternalDBSchemaGen.g:6825:1: rule__DropTableCommand__Group__1__Impl : ( 'table' ) ;
    public final void rule__DropTableCommand__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6829:1: ( ( 'table' ) )
            // InternalDBSchemaGen.g:6830:1: ( 'table' )
            {
            // InternalDBSchemaGen.g:6830:1: ( 'table' )
            // InternalDBSchemaGen.g:6831:2: 'table'
            {
             before(grammarAccess.getDropTableCommandAccess().getTableKeyword_1()); 
            match(input,50,FOLLOW_2); 
             after(grammarAccess.getDropTableCommandAccess().getTableKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__1__Impl"


    // $ANTLR start "rule__DropTableCommand__Group__2"
    // InternalDBSchemaGen.g:6840:1: rule__DropTableCommand__Group__2 : rule__DropTableCommand__Group__2__Impl rule__DropTableCommand__Group__3 ;
    public final void rule__DropTableCommand__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6844:1: ( rule__DropTableCommand__Group__2__Impl rule__DropTableCommand__Group__3 )
            // InternalDBSchemaGen.g:6845:2: rule__DropTableCommand__Group__2__Impl rule__DropTableCommand__Group__3
            {
            pushFollow(FOLLOW_62);
            rule__DropTableCommand__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DropTableCommand__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__2"


    // $ANTLR start "rule__DropTableCommand__Group__2__Impl"
    // InternalDBSchemaGen.g:6852:1: rule__DropTableCommand__Group__2__Impl : ( ( rule__DropTableCommand__TableAssignment_2 ) ) ;
    public final void rule__DropTableCommand__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6856:1: ( ( ( rule__DropTableCommand__TableAssignment_2 ) ) )
            // InternalDBSchemaGen.g:6857:1: ( ( rule__DropTableCommand__TableAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:6857:1: ( ( rule__DropTableCommand__TableAssignment_2 ) )
            // InternalDBSchemaGen.g:6858:2: ( rule__DropTableCommand__TableAssignment_2 )
            {
             before(grammarAccess.getDropTableCommandAccess().getTableAssignment_2()); 
            // InternalDBSchemaGen.g:6859:2: ( rule__DropTableCommand__TableAssignment_2 )
            // InternalDBSchemaGen.g:6859:3: rule__DropTableCommand__TableAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__DropTableCommand__TableAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getDropTableCommandAccess().getTableAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__2__Impl"


    // $ANTLR start "rule__DropTableCommand__Group__3"
    // InternalDBSchemaGen.g:6867:1: rule__DropTableCommand__Group__3 : rule__DropTableCommand__Group__3__Impl ;
    public final void rule__DropTableCommand__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6871:1: ( rule__DropTableCommand__Group__3__Impl )
            // InternalDBSchemaGen.g:6872:2: rule__DropTableCommand__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DropTableCommand__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__3"


    // $ANTLR start "rule__DropTableCommand__Group__3__Impl"
    // InternalDBSchemaGen.g:6878:1: rule__DropTableCommand__Group__3__Impl : ( ( rule__DropTableCommand__DropModeAssignment_3 )? ) ;
    public final void rule__DropTableCommand__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6882:1: ( ( ( rule__DropTableCommand__DropModeAssignment_3 )? ) )
            // InternalDBSchemaGen.g:6883:1: ( ( rule__DropTableCommand__DropModeAssignment_3 )? )
            {
            // InternalDBSchemaGen.g:6883:1: ( ( rule__DropTableCommand__DropModeAssignment_3 )? )
            // InternalDBSchemaGen.g:6884:2: ( rule__DropTableCommand__DropModeAssignment_3 )?
            {
             before(grammarAccess.getDropTableCommandAccess().getDropModeAssignment_3()); 
            // InternalDBSchemaGen.g:6885:2: ( rule__DropTableCommand__DropModeAssignment_3 )?
            int alt40=2;
            int LA40_0 = input.LA(1);

            if ( ((LA40_0>=19 && LA40_0<=20)) ) {
                alt40=1;
            }
            switch (alt40) {
                case 1 :
                    // InternalDBSchemaGen.g:6885:3: rule__DropTableCommand__DropModeAssignment_3
                    {
                    pushFollow(FOLLOW_2);
                    rule__DropTableCommand__DropModeAssignment_3();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getDropTableCommandAccess().getDropModeAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__Group__3__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__0"
    // InternalDBSchemaGen.g:6894:1: rule__SchemaPattern__Group__0 : rule__SchemaPattern__Group__0__Impl rule__SchemaPattern__Group__1 ;
    public final void rule__SchemaPattern__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6898:1: ( rule__SchemaPattern__Group__0__Impl rule__SchemaPattern__Group__1 )
            // InternalDBSchemaGen.g:6899:2: rule__SchemaPattern__Group__0__Impl rule__SchemaPattern__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__SchemaPattern__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__0"


    // $ANTLR start "rule__SchemaPattern__Group__0__Impl"
    // InternalDBSchemaGen.g:6906:1: rule__SchemaPattern__Group__0__Impl : ( 'pattern' ) ;
    public final void rule__SchemaPattern__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6910:1: ( ( 'pattern' ) )
            // InternalDBSchemaGen.g:6911:1: ( 'pattern' )
            {
            // InternalDBSchemaGen.g:6911:1: ( 'pattern' )
            // InternalDBSchemaGen.g:6912:2: 'pattern'
            {
             before(grammarAccess.getSchemaPatternAccess().getPatternKeyword_0()); 
            match(input,93,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getPatternKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__0__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__1"
    // InternalDBSchemaGen.g:6921:1: rule__SchemaPattern__Group__1 : rule__SchemaPattern__Group__1__Impl rule__SchemaPattern__Group__2 ;
    public final void rule__SchemaPattern__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6925:1: ( rule__SchemaPattern__Group__1__Impl rule__SchemaPattern__Group__2 )
            // InternalDBSchemaGen.g:6926:2: rule__SchemaPattern__Group__1__Impl rule__SchemaPattern__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__SchemaPattern__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__1"


    // $ANTLR start "rule__SchemaPattern__Group__1__Impl"
    // InternalDBSchemaGen.g:6933:1: rule__SchemaPattern__Group__1__Impl : ( ( rule__SchemaPattern__NameAssignment_1 ) ) ;
    public final void rule__SchemaPattern__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6937:1: ( ( ( rule__SchemaPattern__NameAssignment_1 ) ) )
            // InternalDBSchemaGen.g:6938:1: ( ( rule__SchemaPattern__NameAssignment_1 ) )
            {
            // InternalDBSchemaGen.g:6938:1: ( ( rule__SchemaPattern__NameAssignment_1 ) )
            // InternalDBSchemaGen.g:6939:2: ( rule__SchemaPattern__NameAssignment_1 )
            {
             before(grammarAccess.getSchemaPatternAccess().getNameAssignment_1()); 
            // InternalDBSchemaGen.g:6940:2: ( rule__SchemaPattern__NameAssignment_1 )
            // InternalDBSchemaGen.g:6940:3: rule__SchemaPattern__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSchemaPatternAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__1__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__2"
    // InternalDBSchemaGen.g:6948:1: rule__SchemaPattern__Group__2 : rule__SchemaPattern__Group__2__Impl rule__SchemaPattern__Group__3 ;
    public final void rule__SchemaPattern__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6952:1: ( rule__SchemaPattern__Group__2__Impl rule__SchemaPattern__Group__3 )
            // InternalDBSchemaGen.g:6953:2: rule__SchemaPattern__Group__2__Impl rule__SchemaPattern__Group__3
            {
            pushFollow(FOLLOW_63);
            rule__SchemaPattern__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__2"


    // $ANTLR start "rule__SchemaPattern__Group__2__Impl"
    // InternalDBSchemaGen.g:6960:1: rule__SchemaPattern__Group__2__Impl : ( '{' ) ;
    public final void rule__SchemaPattern__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6964:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:6965:1: ( '{' )
            {
            // InternalDBSchemaGen.g:6965:1: ( '{' )
            // InternalDBSchemaGen.g:6966:2: '{'
            {
             before(grammarAccess.getSchemaPatternAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__2__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__3"
    // InternalDBSchemaGen.g:6975:1: rule__SchemaPattern__Group__3 : rule__SchemaPattern__Group__3__Impl rule__SchemaPattern__Group__4 ;
    public final void rule__SchemaPattern__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6979:1: ( rule__SchemaPattern__Group__3__Impl rule__SchemaPattern__Group__4 )
            // InternalDBSchemaGen.g:6980:2: rule__SchemaPattern__Group__3__Impl rule__SchemaPattern__Group__4
            {
            pushFollow(FOLLOW_64);
            rule__SchemaPattern__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__3"


    // $ANTLR start "rule__SchemaPattern__Group__3__Impl"
    // InternalDBSchemaGen.g:6987:1: rule__SchemaPattern__Group__3__Impl : ( 'type' ) ;
    public final void rule__SchemaPattern__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:6991:1: ( ( 'type' ) )
            // InternalDBSchemaGen.g:6992:1: ( 'type' )
            {
            // InternalDBSchemaGen.g:6992:1: ( 'type' )
            // InternalDBSchemaGen.g:6993:2: 'type'
            {
             before(grammarAccess.getSchemaPatternAccess().getTypeKeyword_3()); 
            match(input,75,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getTypeKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__3__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__4"
    // InternalDBSchemaGen.g:7002:1: rule__SchemaPattern__Group__4 : rule__SchemaPattern__Group__4__Impl rule__SchemaPattern__Group__5 ;
    public final void rule__SchemaPattern__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7006:1: ( rule__SchemaPattern__Group__4__Impl rule__SchemaPattern__Group__5 )
            // InternalDBSchemaGen.g:7007:2: rule__SchemaPattern__Group__4__Impl rule__SchemaPattern__Group__5
            {
            pushFollow(FOLLOW_65);
            rule__SchemaPattern__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__4"


    // $ANTLR start "rule__SchemaPattern__Group__4__Impl"
    // InternalDBSchemaGen.g:7014:1: rule__SchemaPattern__Group__4__Impl : ( ( rule__SchemaPattern__TypeAssignment_4 ) ) ;
    public final void rule__SchemaPattern__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7018:1: ( ( ( rule__SchemaPattern__TypeAssignment_4 ) ) )
            // InternalDBSchemaGen.g:7019:1: ( ( rule__SchemaPattern__TypeAssignment_4 ) )
            {
            // InternalDBSchemaGen.g:7019:1: ( ( rule__SchemaPattern__TypeAssignment_4 ) )
            // InternalDBSchemaGen.g:7020:2: ( rule__SchemaPattern__TypeAssignment_4 )
            {
             before(grammarAccess.getSchemaPatternAccess().getTypeAssignment_4()); 
            // InternalDBSchemaGen.g:7021:2: ( rule__SchemaPattern__TypeAssignment_4 )
            // InternalDBSchemaGen.g:7021:3: rule__SchemaPattern__TypeAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__TypeAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getSchemaPatternAccess().getTypeAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__4__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__5"
    // InternalDBSchemaGen.g:7029:1: rule__SchemaPattern__Group__5 : rule__SchemaPattern__Group__5__Impl rule__SchemaPattern__Group__6 ;
    public final void rule__SchemaPattern__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7033:1: ( rule__SchemaPattern__Group__5__Impl rule__SchemaPattern__Group__6 )
            // InternalDBSchemaGen.g:7034:2: rule__SchemaPattern__Group__5__Impl rule__SchemaPattern__Group__6
            {
            pushFollow(FOLLOW_65);
            rule__SchemaPattern__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__5"


    // $ANTLR start "rule__SchemaPattern__Group__5__Impl"
    // InternalDBSchemaGen.g:7041:1: rule__SchemaPattern__Group__5__Impl : ( ( rule__SchemaPattern__Group_5__0 )? ) ;
    public final void rule__SchemaPattern__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7045:1: ( ( ( rule__SchemaPattern__Group_5__0 )? ) )
            // InternalDBSchemaGen.g:7046:1: ( ( rule__SchemaPattern__Group_5__0 )? )
            {
            // InternalDBSchemaGen.g:7046:1: ( ( rule__SchemaPattern__Group_5__0 )? )
            // InternalDBSchemaGen.g:7047:2: ( rule__SchemaPattern__Group_5__0 )?
            {
             before(grammarAccess.getSchemaPatternAccess().getGroup_5()); 
            // InternalDBSchemaGen.g:7048:2: ( rule__SchemaPattern__Group_5__0 )?
            int alt41=2;
            int LA41_0 = input.LA(1);

            if ( (LA41_0==95) ) {
                alt41=1;
            }
            switch (alt41) {
                case 1 :
                    // InternalDBSchemaGen.g:7048:3: rule__SchemaPattern__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__SchemaPattern__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getSchemaPatternAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__5__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__6"
    // InternalDBSchemaGen.g:7056:1: rule__SchemaPattern__Group__6 : rule__SchemaPattern__Group__6__Impl rule__SchemaPattern__Group__7 ;
    public final void rule__SchemaPattern__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7060:1: ( rule__SchemaPattern__Group__6__Impl rule__SchemaPattern__Group__7 )
            // InternalDBSchemaGen.g:7061:2: rule__SchemaPattern__Group__6__Impl rule__SchemaPattern__Group__7
            {
            pushFollow(FOLLOW_60);
            rule__SchemaPattern__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__6"


    // $ANTLR start "rule__SchemaPattern__Group__6__Impl"
    // InternalDBSchemaGen.g:7068:1: rule__SchemaPattern__Group__6__Impl : ( 'apply' ) ;
    public final void rule__SchemaPattern__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7072:1: ( ( 'apply' ) )
            // InternalDBSchemaGen.g:7073:1: ( 'apply' )
            {
            // InternalDBSchemaGen.g:7073:1: ( 'apply' )
            // InternalDBSchemaGen.g:7074:2: 'apply'
            {
             before(grammarAccess.getSchemaPatternAccess().getApplyKeyword_6()); 
            match(input,94,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getApplyKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__6__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__7"
    // InternalDBSchemaGen.g:7083:1: rule__SchemaPattern__Group__7 : rule__SchemaPattern__Group__7__Impl rule__SchemaPattern__Group__8 ;
    public final void rule__SchemaPattern__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7087:1: ( rule__SchemaPattern__Group__7__Impl rule__SchemaPattern__Group__8 )
            // InternalDBSchemaGen.g:7088:2: rule__SchemaPattern__Group__7__Impl rule__SchemaPattern__Group__8
            {
            pushFollow(FOLLOW_3);
            rule__SchemaPattern__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__7"


    // $ANTLR start "rule__SchemaPattern__Group__7__Impl"
    // InternalDBSchemaGen.g:7095:1: rule__SchemaPattern__Group__7__Impl : ( 'to' ) ;
    public final void rule__SchemaPattern__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7099:1: ( ( 'to' ) )
            // InternalDBSchemaGen.g:7100:1: ( 'to' )
            {
            // InternalDBSchemaGen.g:7100:1: ( 'to' )
            // InternalDBSchemaGen.g:7101:2: 'to'
            {
             before(grammarAccess.getSchemaPatternAccess().getToKeyword_7()); 
            match(input,92,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getToKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__7__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__8"
    // InternalDBSchemaGen.g:7110:1: rule__SchemaPattern__Group__8 : rule__SchemaPattern__Group__8__Impl rule__SchemaPattern__Group__9 ;
    public final void rule__SchemaPattern__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7114:1: ( rule__SchemaPattern__Group__8__Impl rule__SchemaPattern__Group__9 )
            // InternalDBSchemaGen.g:7115:2: rule__SchemaPattern__Group__8__Impl rule__SchemaPattern__Group__9
            {
            pushFollow(FOLLOW_66);
            rule__SchemaPattern__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__8"


    // $ANTLR start "rule__SchemaPattern__Group__8__Impl"
    // InternalDBSchemaGen.g:7122:1: rule__SchemaPattern__Group__8__Impl : ( ( rule__SchemaPattern__TablesAssignment_8 ) ) ;
    public final void rule__SchemaPattern__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7126:1: ( ( ( rule__SchemaPattern__TablesAssignment_8 ) ) )
            // InternalDBSchemaGen.g:7127:1: ( ( rule__SchemaPattern__TablesAssignment_8 ) )
            {
            // InternalDBSchemaGen.g:7127:1: ( ( rule__SchemaPattern__TablesAssignment_8 ) )
            // InternalDBSchemaGen.g:7128:2: ( rule__SchemaPattern__TablesAssignment_8 )
            {
             before(grammarAccess.getSchemaPatternAccess().getTablesAssignment_8()); 
            // InternalDBSchemaGen.g:7129:2: ( rule__SchemaPattern__TablesAssignment_8 )
            // InternalDBSchemaGen.g:7129:3: rule__SchemaPattern__TablesAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__TablesAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getSchemaPatternAccess().getTablesAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__8__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__9"
    // InternalDBSchemaGen.g:7137:1: rule__SchemaPattern__Group__9 : rule__SchemaPattern__Group__9__Impl rule__SchemaPattern__Group__10 ;
    public final void rule__SchemaPattern__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7141:1: ( rule__SchemaPattern__Group__9__Impl rule__SchemaPattern__Group__10 )
            // InternalDBSchemaGen.g:7142:2: rule__SchemaPattern__Group__9__Impl rule__SchemaPattern__Group__10
            {
            pushFollow(FOLLOW_66);
            rule__SchemaPattern__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__9"


    // $ANTLR start "rule__SchemaPattern__Group__9__Impl"
    // InternalDBSchemaGen.g:7149:1: rule__SchemaPattern__Group__9__Impl : ( ( rule__SchemaPattern__Group_9__0 )* ) ;
    public final void rule__SchemaPattern__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7153:1: ( ( ( rule__SchemaPattern__Group_9__0 )* ) )
            // InternalDBSchemaGen.g:7154:1: ( ( rule__SchemaPattern__Group_9__0 )* )
            {
            // InternalDBSchemaGen.g:7154:1: ( ( rule__SchemaPattern__Group_9__0 )* )
            // InternalDBSchemaGen.g:7155:2: ( rule__SchemaPattern__Group_9__0 )*
            {
             before(grammarAccess.getSchemaPatternAccess().getGroup_9()); 
            // InternalDBSchemaGen.g:7156:2: ( rule__SchemaPattern__Group_9__0 )*
            loop42:
            do {
                int alt42=2;
                int LA42_0 = input.LA(1);

                if ( (LA42_0==55) ) {
                    alt42=1;
                }


                switch (alt42) {
            	case 1 :
            	    // InternalDBSchemaGen.g:7156:3: rule__SchemaPattern__Group_9__0
            	    {
            	    pushFollow(FOLLOW_25);
            	    rule__SchemaPattern__Group_9__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop42;
                }
            } while (true);

             after(grammarAccess.getSchemaPatternAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__9__Impl"


    // $ANTLR start "rule__SchemaPattern__Group__10"
    // InternalDBSchemaGen.g:7164:1: rule__SchemaPattern__Group__10 : rule__SchemaPattern__Group__10__Impl ;
    public final void rule__SchemaPattern__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7168:1: ( rule__SchemaPattern__Group__10__Impl )
            // InternalDBSchemaGen.g:7169:2: rule__SchemaPattern__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group__10__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__10"


    // $ANTLR start "rule__SchemaPattern__Group__10__Impl"
    // InternalDBSchemaGen.g:7175:1: rule__SchemaPattern__Group__10__Impl : ( '}' ) ;
    public final void rule__SchemaPattern__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7179:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:7180:1: ( '}' )
            {
            // InternalDBSchemaGen.g:7180:1: ( '}' )
            // InternalDBSchemaGen.g:7181:2: '}'
            {
             before(grammarAccess.getSchemaPatternAccess().getRightCurlyBracketKeyword_10()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getRightCurlyBracketKeyword_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group__10__Impl"


    // $ANTLR start "rule__SchemaPattern__Group_5__0"
    // InternalDBSchemaGen.g:7191:1: rule__SchemaPattern__Group_5__0 : rule__SchemaPattern__Group_5__0__Impl rule__SchemaPattern__Group_5__1 ;
    public final void rule__SchemaPattern__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7195:1: ( rule__SchemaPattern__Group_5__0__Impl rule__SchemaPattern__Group_5__1 )
            // InternalDBSchemaGen.g:7196:2: rule__SchemaPattern__Group_5__0__Impl rule__SchemaPattern__Group_5__1
            {
            pushFollow(FOLLOW_7);
            rule__SchemaPattern__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__0"


    // $ANTLR start "rule__SchemaPattern__Group_5__0__Impl"
    // InternalDBSchemaGen.g:7203:1: rule__SchemaPattern__Group_5__0__Impl : ( 'options' ) ;
    public final void rule__SchemaPattern__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7207:1: ( ( 'options' ) )
            // InternalDBSchemaGen.g:7208:1: ( 'options' )
            {
            // InternalDBSchemaGen.g:7208:1: ( 'options' )
            // InternalDBSchemaGen.g:7209:2: 'options'
            {
             before(grammarAccess.getSchemaPatternAccess().getOptionsKeyword_5_0()); 
            match(input,95,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getOptionsKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__0__Impl"


    // $ANTLR start "rule__SchemaPattern__Group_5__1"
    // InternalDBSchemaGen.g:7218:1: rule__SchemaPattern__Group_5__1 : rule__SchemaPattern__Group_5__1__Impl rule__SchemaPattern__Group_5__2 ;
    public final void rule__SchemaPattern__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7222:1: ( rule__SchemaPattern__Group_5__1__Impl rule__SchemaPattern__Group_5__2 )
            // InternalDBSchemaGen.g:7223:2: rule__SchemaPattern__Group_5__1__Impl rule__SchemaPattern__Group_5__2
            {
            pushFollow(FOLLOW_67);
            rule__SchemaPattern__Group_5__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group_5__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__1"


    // $ANTLR start "rule__SchemaPattern__Group_5__1__Impl"
    // InternalDBSchemaGen.g:7230:1: rule__SchemaPattern__Group_5__1__Impl : ( '{' ) ;
    public final void rule__SchemaPattern__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7234:1: ( ( '{' ) )
            // InternalDBSchemaGen.g:7235:1: ( '{' )
            {
            // InternalDBSchemaGen.g:7235:1: ( '{' )
            // InternalDBSchemaGen.g:7236:2: '{'
            {
             before(grammarAccess.getSchemaPatternAccess().getLeftCurlyBracketKeyword_5_1()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getLeftCurlyBracketKeyword_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__1__Impl"


    // $ANTLR start "rule__SchemaPattern__Group_5__2"
    // InternalDBSchemaGen.g:7245:1: rule__SchemaPattern__Group_5__2 : rule__SchemaPattern__Group_5__2__Impl rule__SchemaPattern__Group_5__3 ;
    public final void rule__SchemaPattern__Group_5__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7249:1: ( rule__SchemaPattern__Group_5__2__Impl rule__SchemaPattern__Group_5__3 )
            // InternalDBSchemaGen.g:7250:2: rule__SchemaPattern__Group_5__2__Impl rule__SchemaPattern__Group_5__3
            {
            pushFollow(FOLLOW_67);
            rule__SchemaPattern__Group_5__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group_5__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__2"


    // $ANTLR start "rule__SchemaPattern__Group_5__2__Impl"
    // InternalDBSchemaGen.g:7257:1: rule__SchemaPattern__Group_5__2__Impl : ( ( rule__SchemaPattern__OptionsAssignment_5_2 )* ) ;
    public final void rule__SchemaPattern__Group_5__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7261:1: ( ( ( rule__SchemaPattern__OptionsAssignment_5_2 )* ) )
            // InternalDBSchemaGen.g:7262:1: ( ( rule__SchemaPattern__OptionsAssignment_5_2 )* )
            {
            // InternalDBSchemaGen.g:7262:1: ( ( rule__SchemaPattern__OptionsAssignment_5_2 )* )
            // InternalDBSchemaGen.g:7263:2: ( rule__SchemaPattern__OptionsAssignment_5_2 )*
            {
             before(grammarAccess.getSchemaPatternAccess().getOptionsAssignment_5_2()); 
            // InternalDBSchemaGen.g:7264:2: ( rule__SchemaPattern__OptionsAssignment_5_2 )*
            loop43:
            do {
                int alt43=2;
                int LA43_0 = input.LA(1);

                if ( (LA43_0==RULE_ID) ) {
                    alt43=1;
                }


                switch (alt43) {
            	case 1 :
            	    // InternalDBSchemaGen.g:7264:3: rule__SchemaPattern__OptionsAssignment_5_2
            	    {
            	    pushFollow(FOLLOW_20);
            	    rule__SchemaPattern__OptionsAssignment_5_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop43;
                }
            } while (true);

             after(grammarAccess.getSchemaPatternAccess().getOptionsAssignment_5_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__2__Impl"


    // $ANTLR start "rule__SchemaPattern__Group_5__3"
    // InternalDBSchemaGen.g:7272:1: rule__SchemaPattern__Group_5__3 : rule__SchemaPattern__Group_5__3__Impl ;
    public final void rule__SchemaPattern__Group_5__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7276:1: ( rule__SchemaPattern__Group_5__3__Impl )
            // InternalDBSchemaGen.g:7277:2: rule__SchemaPattern__Group_5__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group_5__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__3"


    // $ANTLR start "rule__SchemaPattern__Group_5__3__Impl"
    // InternalDBSchemaGen.g:7283:1: rule__SchemaPattern__Group_5__3__Impl : ( '}' ) ;
    public final void rule__SchemaPattern__Group_5__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7287:1: ( ( '}' ) )
            // InternalDBSchemaGen.g:7288:1: ( '}' )
            {
            // InternalDBSchemaGen.g:7288:1: ( '}' )
            // InternalDBSchemaGen.g:7289:2: '}'
            {
             before(grammarAccess.getSchemaPatternAccess().getRightCurlyBracketKeyword_5_3()); 
            match(input,42,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getRightCurlyBracketKeyword_5_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_5__3__Impl"


    // $ANTLR start "rule__SchemaPattern__Group_9__0"
    // InternalDBSchemaGen.g:7299:1: rule__SchemaPattern__Group_9__0 : rule__SchemaPattern__Group_9__0__Impl rule__SchemaPattern__Group_9__1 ;
    public final void rule__SchemaPattern__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7303:1: ( rule__SchemaPattern__Group_9__0__Impl rule__SchemaPattern__Group_9__1 )
            // InternalDBSchemaGen.g:7304:2: rule__SchemaPattern__Group_9__0__Impl rule__SchemaPattern__Group_9__1
            {
            pushFollow(FOLLOW_3);
            rule__SchemaPattern__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_9__0"


    // $ANTLR start "rule__SchemaPattern__Group_9__0__Impl"
    // InternalDBSchemaGen.g:7311:1: rule__SchemaPattern__Group_9__0__Impl : ( ',' ) ;
    public final void rule__SchemaPattern__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7315:1: ( ( ',' ) )
            // InternalDBSchemaGen.g:7316:1: ( ',' )
            {
            // InternalDBSchemaGen.g:7316:1: ( ',' )
            // InternalDBSchemaGen.g:7317:2: ','
            {
             before(grammarAccess.getSchemaPatternAccess().getCommaKeyword_9_0()); 
            match(input,55,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getCommaKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_9__0__Impl"


    // $ANTLR start "rule__SchemaPattern__Group_9__1"
    // InternalDBSchemaGen.g:7326:1: rule__SchemaPattern__Group_9__1 : rule__SchemaPattern__Group_9__1__Impl ;
    public final void rule__SchemaPattern__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7330:1: ( rule__SchemaPattern__Group_9__1__Impl )
            // InternalDBSchemaGen.g:7331:2: rule__SchemaPattern__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_9__1"


    // $ANTLR start "rule__SchemaPattern__Group_9__1__Impl"
    // InternalDBSchemaGen.g:7337:1: rule__SchemaPattern__Group_9__1__Impl : ( ( rule__SchemaPattern__TablesAssignment_9_1 ) ) ;
    public final void rule__SchemaPattern__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7341:1: ( ( ( rule__SchemaPattern__TablesAssignment_9_1 ) ) )
            // InternalDBSchemaGen.g:7342:1: ( ( rule__SchemaPattern__TablesAssignment_9_1 ) )
            {
            // InternalDBSchemaGen.g:7342:1: ( ( rule__SchemaPattern__TablesAssignment_9_1 ) )
            // InternalDBSchemaGen.g:7343:2: ( rule__SchemaPattern__TablesAssignment_9_1 )
            {
             before(grammarAccess.getSchemaPatternAccess().getTablesAssignment_9_1()); 
            // InternalDBSchemaGen.g:7344:2: ( rule__SchemaPattern__TablesAssignment_9_1 )
            // InternalDBSchemaGen.g:7344:3: rule__SchemaPattern__TablesAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__SchemaPattern__TablesAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getSchemaPatternAccess().getTablesAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__Group_9__1__Impl"


    // $ANTLR start "rule__PatternOption__Group__0"
    // InternalDBSchemaGen.g:7353:1: rule__PatternOption__Group__0 : rule__PatternOption__Group__0__Impl rule__PatternOption__Group__1 ;
    public final void rule__PatternOption__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7357:1: ( rule__PatternOption__Group__0__Impl rule__PatternOption__Group__1 )
            // InternalDBSchemaGen.g:7358:2: rule__PatternOption__Group__0__Impl rule__PatternOption__Group__1
            {
            pushFollow(FOLLOW_26);
            rule__PatternOption__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PatternOption__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__Group__0"


    // $ANTLR start "rule__PatternOption__Group__0__Impl"
    // InternalDBSchemaGen.g:7365:1: rule__PatternOption__Group__0__Impl : ( ( rule__PatternOption__KeyAssignment_0 ) ) ;
    public final void rule__PatternOption__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7369:1: ( ( ( rule__PatternOption__KeyAssignment_0 ) ) )
            // InternalDBSchemaGen.g:7370:1: ( ( rule__PatternOption__KeyAssignment_0 ) )
            {
            // InternalDBSchemaGen.g:7370:1: ( ( rule__PatternOption__KeyAssignment_0 ) )
            // InternalDBSchemaGen.g:7371:2: ( rule__PatternOption__KeyAssignment_0 )
            {
             before(grammarAccess.getPatternOptionAccess().getKeyAssignment_0()); 
            // InternalDBSchemaGen.g:7372:2: ( rule__PatternOption__KeyAssignment_0 )
            // InternalDBSchemaGen.g:7372:3: rule__PatternOption__KeyAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__PatternOption__KeyAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getPatternOptionAccess().getKeyAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__Group__0__Impl"


    // $ANTLR start "rule__PatternOption__Group__1"
    // InternalDBSchemaGen.g:7380:1: rule__PatternOption__Group__1 : rule__PatternOption__Group__1__Impl rule__PatternOption__Group__2 ;
    public final void rule__PatternOption__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7384:1: ( rule__PatternOption__Group__1__Impl rule__PatternOption__Group__2 )
            // InternalDBSchemaGen.g:7385:2: rule__PatternOption__Group__1__Impl rule__PatternOption__Group__2
            {
            pushFollow(FOLLOW_12);
            rule__PatternOption__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PatternOption__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__Group__1"


    // $ANTLR start "rule__PatternOption__Group__1__Impl"
    // InternalDBSchemaGen.g:7392:1: rule__PatternOption__Group__1__Impl : ( ':' ) ;
    public final void rule__PatternOption__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7396:1: ( ( ':' ) )
            // InternalDBSchemaGen.g:7397:1: ( ':' )
            {
            // InternalDBSchemaGen.g:7397:1: ( ':' )
            // InternalDBSchemaGen.g:7398:2: ':'
            {
             before(grammarAccess.getPatternOptionAccess().getColonKeyword_1()); 
            match(input,56,FOLLOW_2); 
             after(grammarAccess.getPatternOptionAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__Group__1__Impl"


    // $ANTLR start "rule__PatternOption__Group__2"
    // InternalDBSchemaGen.g:7407:1: rule__PatternOption__Group__2 : rule__PatternOption__Group__2__Impl ;
    public final void rule__PatternOption__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7411:1: ( rule__PatternOption__Group__2__Impl )
            // InternalDBSchemaGen.g:7412:2: rule__PatternOption__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__PatternOption__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__Group__2"


    // $ANTLR start "rule__PatternOption__Group__2__Impl"
    // InternalDBSchemaGen.g:7418:1: rule__PatternOption__Group__2__Impl : ( ( rule__PatternOption__ValueAssignment_2 ) ) ;
    public final void rule__PatternOption__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7422:1: ( ( ( rule__PatternOption__ValueAssignment_2 ) ) )
            // InternalDBSchemaGen.g:7423:1: ( ( rule__PatternOption__ValueAssignment_2 ) )
            {
            // InternalDBSchemaGen.g:7423:1: ( ( rule__PatternOption__ValueAssignment_2 ) )
            // InternalDBSchemaGen.g:7424:2: ( rule__PatternOption__ValueAssignment_2 )
            {
             before(grammarAccess.getPatternOptionAccess().getValueAssignment_2()); 
            // InternalDBSchemaGen.g:7425:2: ( rule__PatternOption__ValueAssignment_2 )
            // InternalDBSchemaGen.g:7425:3: rule__PatternOption__ValueAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__PatternOption__ValueAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getPatternOptionAccess().getValueAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__Group__2__Impl"


    // $ANTLR start "rule__DatabaseSchema__NameAssignment_1"
    // InternalDBSchemaGen.g:7434:1: rule__DatabaseSchema__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__DatabaseSchema__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7438:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7439:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:7439:2: ( RULE_ID )
            // InternalDBSchemaGen.g:7440:3: RULE_ID
            {
             before(grammarAccess.getDatabaseSchemaAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDatabaseSchemaAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__NameAssignment_1"


    // $ANTLR start "rule__DatabaseSchema__ConfigAssignment_2"
    // InternalDBSchemaGen.g:7449:1: rule__DatabaseSchema__ConfigAssignment_2 : ( ruleDatabaseConfig ) ;
    public final void rule__DatabaseSchema__ConfigAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7453:1: ( ( ruleDatabaseConfig ) )
            // InternalDBSchemaGen.g:7454:2: ( ruleDatabaseConfig )
            {
            // InternalDBSchemaGen.g:7454:2: ( ruleDatabaseConfig )
            // InternalDBSchemaGen.g:7455:3: ruleDatabaseConfig
            {
             before(grammarAccess.getDatabaseSchemaAccess().getConfigDatabaseConfigParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleDatabaseConfig();

            state._fsp--;

             after(grammarAccess.getDatabaseSchemaAccess().getConfigDatabaseConfigParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__ConfigAssignment_2"


    // $ANTLR start "rule__DatabaseSchema__ElementsAssignment_3"
    // InternalDBSchemaGen.g:7464:1: rule__DatabaseSchema__ElementsAssignment_3 : ( ruleSchemaElement ) ;
    public final void rule__DatabaseSchema__ElementsAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7468:1: ( ( ruleSchemaElement ) )
            // InternalDBSchemaGen.g:7469:2: ( ruleSchemaElement )
            {
            // InternalDBSchemaGen.g:7469:2: ( ruleSchemaElement )
            // InternalDBSchemaGen.g:7470:3: ruleSchemaElement
            {
             before(grammarAccess.getDatabaseSchemaAccess().getElementsSchemaElementParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleSchemaElement();

            state._fsp--;

             after(grammarAccess.getDatabaseSchemaAccess().getElementsSchemaElementParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__ElementsAssignment_3"


    // $ANTLR start "rule__DatabaseSchema__PatternsAssignment_4"
    // InternalDBSchemaGen.g:7479:1: rule__DatabaseSchema__PatternsAssignment_4 : ( ruleSchemaPattern ) ;
    public final void rule__DatabaseSchema__PatternsAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7483:1: ( ( ruleSchemaPattern ) )
            // InternalDBSchemaGen.g:7484:2: ( ruleSchemaPattern )
            {
            // InternalDBSchemaGen.g:7484:2: ( ruleSchemaPattern )
            // InternalDBSchemaGen.g:7485:3: ruleSchemaPattern
            {
             before(grammarAccess.getDatabaseSchemaAccess().getPatternsSchemaPatternParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleSchemaPattern();

            state._fsp--;

             after(grammarAccess.getDatabaseSchemaAccess().getPatternsSchemaPatternParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseSchema__PatternsAssignment_4"


    // $ANTLR start "rule__DatabaseConfig__TargetAssignment_3"
    // InternalDBSchemaGen.g:7494:1: rule__DatabaseConfig__TargetAssignment_3 : ( ruleDatabaseType ) ;
    public final void rule__DatabaseConfig__TargetAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7498:1: ( ( ruleDatabaseType ) )
            // InternalDBSchemaGen.g:7499:2: ( ruleDatabaseType )
            {
            // InternalDBSchemaGen.g:7499:2: ( ruleDatabaseType )
            // InternalDBSchemaGen.g:7500:3: ruleDatabaseType
            {
             before(grammarAccess.getDatabaseConfigAccess().getTargetDatabaseTypeEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleDatabaseType();

            state._fsp--;

             after(grammarAccess.getDatabaseConfigAccess().getTargetDatabaseTypeEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__TargetAssignment_3"


    // $ANTLR start "rule__DatabaseConfig__CharsetAssignment_4_1"
    // InternalDBSchemaGen.g:7509:1: rule__DatabaseConfig__CharsetAssignment_4_1 : ( RULE_STRING ) ;
    public final void rule__DatabaseConfig__CharsetAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7513:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:7514:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:7514:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:7515:3: RULE_STRING
            {
             before(grammarAccess.getDatabaseConfigAccess().getCharsetSTRINGTerminalRuleCall_4_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getCharsetSTRINGTerminalRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__CharsetAssignment_4_1"


    // $ANTLR start "rule__DatabaseConfig__VersionAssignment_5_1"
    // InternalDBSchemaGen.g:7524:1: rule__DatabaseConfig__VersionAssignment_5_1 : ( RULE_STRING ) ;
    public final void rule__DatabaseConfig__VersionAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7528:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:7529:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:7529:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:7530:3: RULE_STRING
            {
             before(grammarAccess.getDatabaseConfigAccess().getVersionSTRINGTerminalRuleCall_5_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDatabaseConfigAccess().getVersionSTRINGTerminalRuleCall_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__VersionAssignment_5_1"


    // $ANTLR start "rule__DatabaseConfig__DatabaseAssignment_7"
    // InternalDBSchemaGen.g:7539:1: rule__DatabaseConfig__DatabaseAssignment_7 : ( ruleDatabaseInfo ) ;
    public final void rule__DatabaseConfig__DatabaseAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7543:1: ( ( ruleDatabaseInfo ) )
            // InternalDBSchemaGen.g:7544:2: ( ruleDatabaseInfo )
            {
            // InternalDBSchemaGen.g:7544:2: ( ruleDatabaseInfo )
            // InternalDBSchemaGen.g:7545:3: ruleDatabaseInfo
            {
             before(grammarAccess.getDatabaseConfigAccess().getDatabaseDatabaseInfoParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleDatabaseInfo();

            state._fsp--;

             after(grammarAccess.getDatabaseConfigAccess().getDatabaseDatabaseInfoParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseConfig__DatabaseAssignment_7"


    // $ANTLR start "rule__DatabaseInfo__NameAssignment_2"
    // InternalDBSchemaGen.g:7554:1: rule__DatabaseInfo__NameAssignment_2 : ( RULE_STRING ) ;
    public final void rule__DatabaseInfo__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7558:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:7559:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:7559:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:7560:3: RULE_STRING
            {
             before(grammarAccess.getDatabaseInfoAccess().getNameSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getNameSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__NameAssignment_2"


    // $ANTLR start "rule__DatabaseInfo__HostAssignment_4"
    // InternalDBSchemaGen.g:7569:1: rule__DatabaseInfo__HostAssignment_4 : ( RULE_STRING ) ;
    public final void rule__DatabaseInfo__HostAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7573:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:7574:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:7574:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:7575:3: RULE_STRING
            {
             before(grammarAccess.getDatabaseInfoAccess().getHostSTRINGTerminalRuleCall_4_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getHostSTRINGTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__HostAssignment_4"


    // $ANTLR start "rule__DatabaseInfo__PortAssignment_6"
    // InternalDBSchemaGen.g:7584:1: rule__DatabaseInfo__PortAssignment_6 : ( RULE_INT ) ;
    public final void rule__DatabaseInfo__PortAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7588:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:7589:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:7589:2: ( RULE_INT )
            // InternalDBSchemaGen.g:7590:3: RULE_INT
            {
             before(grammarAccess.getDatabaseInfoAccess().getPortINTTerminalRuleCall_6_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getPortINTTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__PortAssignment_6"


    // $ANTLR start "rule__DatabaseInfo__UsernameAssignment_8"
    // InternalDBSchemaGen.g:7599:1: rule__DatabaseInfo__UsernameAssignment_8 : ( RULE_STRING ) ;
    public final void rule__DatabaseInfo__UsernameAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7603:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:7604:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:7604:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:7605:3: RULE_STRING
            {
             before(grammarAccess.getDatabaseInfoAccess().getUsernameSTRINGTerminalRuleCall_8_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getUsernameSTRINGTerminalRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__UsernameAssignment_8"


    // $ANTLR start "rule__DatabaseInfo__PasswordAssignment_10"
    // InternalDBSchemaGen.g:7614:1: rule__DatabaseInfo__PasswordAssignment_10 : ( RULE_STRING ) ;
    public final void rule__DatabaseInfo__PasswordAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7618:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:7619:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:7619:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:7620:3: RULE_STRING
            {
             before(grammarAccess.getDatabaseInfoAccess().getPasswordSTRINGTerminalRuleCall_10_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getDatabaseInfoAccess().getPasswordSTRINGTerminalRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DatabaseInfo__PasswordAssignment_10"


    // $ANTLR start "rule__Table__NameAssignment_1"
    // InternalDBSchemaGen.g:7629:1: rule__Table__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Table__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7633:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7634:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:7634:2: ( RULE_ID )
            // InternalDBSchemaGen.g:7635:3: RULE_ID
            {
             before(grammarAccess.getTableAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTableAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__NameAssignment_1"


    // $ANTLR start "rule__Table__ColumnsAssignment_3"
    // InternalDBSchemaGen.g:7644:1: rule__Table__ColumnsAssignment_3 : ( ruleColumn ) ;
    public final void rule__Table__ColumnsAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7648:1: ( ( ruleColumn ) )
            // InternalDBSchemaGen.g:7649:2: ( ruleColumn )
            {
            // InternalDBSchemaGen.g:7649:2: ( ruleColumn )
            // InternalDBSchemaGen.g:7650:3: ruleColumn
            {
             before(grammarAccess.getTableAccess().getColumnsColumnParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleColumn();

            state._fsp--;

             after(grammarAccess.getTableAccess().getColumnsColumnParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__ColumnsAssignment_3"


    // $ANTLR start "rule__Table__AuditAssignment_4"
    // InternalDBSchemaGen.g:7659:1: rule__Table__AuditAssignment_4 : ( ruleAuditFeature ) ;
    public final void rule__Table__AuditAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7663:1: ( ( ruleAuditFeature ) )
            // InternalDBSchemaGen.g:7664:2: ( ruleAuditFeature )
            {
            // InternalDBSchemaGen.g:7664:2: ( ruleAuditFeature )
            // InternalDBSchemaGen.g:7665:3: ruleAuditFeature
            {
             before(grammarAccess.getTableAccess().getAuditAuditFeatureParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleAuditFeature();

            state._fsp--;

             after(grammarAccess.getTableAccess().getAuditAuditFeatureParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__AuditAssignment_4"


    // $ANTLR start "rule__Table__ConstraintsAssignment_5"
    // InternalDBSchemaGen.g:7674:1: rule__Table__ConstraintsAssignment_5 : ( ruleTableConstraint ) ;
    public final void rule__Table__ConstraintsAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7678:1: ( ( ruleTableConstraint ) )
            // InternalDBSchemaGen.g:7679:2: ( ruleTableConstraint )
            {
            // InternalDBSchemaGen.g:7679:2: ( ruleTableConstraint )
            // InternalDBSchemaGen.g:7680:3: ruleTableConstraint
            {
             before(grammarAccess.getTableAccess().getConstraintsTableConstraintParserRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleTableConstraint();

            state._fsp--;

             after(grammarAccess.getTableAccess().getConstraintsTableConstraintParserRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Table__ConstraintsAssignment_5"


    // $ANTLR start "rule__AuditFeature__ColumnsAssignment_1_2"
    // InternalDBSchemaGen.g:7689:1: rule__AuditFeature__ColumnsAssignment_1_2 : ( RULE_ID ) ;
    public final void rule__AuditFeature__ColumnsAssignment_1_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7693:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7694:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:7694:2: ( RULE_ID )
            // InternalDBSchemaGen.g:7695:3: RULE_ID
            {
             before(grammarAccess.getAuditFeatureAccess().getColumnsIDTerminalRuleCall_1_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getColumnsIDTerminalRuleCall_1_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__ColumnsAssignment_1_2"


    // $ANTLR start "rule__AuditFeature__ColumnsAssignment_1_3_1"
    // InternalDBSchemaGen.g:7704:1: rule__AuditFeature__ColumnsAssignment_1_3_1 : ( RULE_ID ) ;
    public final void rule__AuditFeature__ColumnsAssignment_1_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7708:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7709:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:7709:2: ( RULE_ID )
            // InternalDBSchemaGen.g:7710:3: RULE_ID
            {
             before(grammarAccess.getAuditFeatureAccess().getColumnsIDTerminalRuleCall_1_3_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getAuditFeatureAccess().getColumnsIDTerminalRuleCall_1_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AuditFeature__ColumnsAssignment_1_3_1"


    // $ANTLR start "rule__Column__NameAssignment_0"
    // InternalDBSchemaGen.g:7719:1: rule__Column__NameAssignment_0 : ( RULE_ID ) ;
    public final void rule__Column__NameAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7723:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7724:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:7724:2: ( RULE_ID )
            // InternalDBSchemaGen.g:7725:3: RULE_ID
            {
             before(grammarAccess.getColumnAccess().getNameIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getColumnAccess().getNameIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__NameAssignment_0"


    // $ANTLR start "rule__Column__TypeAssignment_2"
    // InternalDBSchemaGen.g:7734:1: rule__Column__TypeAssignment_2 : ( ruleDataType ) ;
    public final void rule__Column__TypeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7738:1: ( ( ruleDataType ) )
            // InternalDBSchemaGen.g:7739:2: ( ruleDataType )
            {
            // InternalDBSchemaGen.g:7739:2: ( ruleDataType )
            // InternalDBSchemaGen.g:7740:3: ruleDataType
            {
             before(grammarAccess.getColumnAccess().getTypeDataTypeParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleDataType();

            state._fsp--;

             after(grammarAccess.getColumnAccess().getTypeDataTypeParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__TypeAssignment_2"


    // $ANTLR start "rule__Column__ConstraintsAssignment_3"
    // InternalDBSchemaGen.g:7749:1: rule__Column__ConstraintsAssignment_3 : ( ruleColumnConstraint ) ;
    public final void rule__Column__ConstraintsAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7753:1: ( ( ruleColumnConstraint ) )
            // InternalDBSchemaGen.g:7754:2: ( ruleColumnConstraint )
            {
            // InternalDBSchemaGen.g:7754:2: ( ruleColumnConstraint )
            // InternalDBSchemaGen.g:7755:3: ruleColumnConstraint
            {
             before(grammarAccess.getColumnAccess().getConstraintsColumnConstraintParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleColumnConstraint();

            state._fsp--;

             after(grammarAccess.getColumnAccess().getConstraintsColumnConstraintParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Column__ConstraintsAssignment_3"


    // $ANTLR start "rule__SimpleType__TypeAssignment"
    // InternalDBSchemaGen.g:7764:1: rule__SimpleType__TypeAssignment : ( ( rule__SimpleType__TypeAlternatives_0 ) ) ;
    public final void rule__SimpleType__TypeAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7768:1: ( ( ( rule__SimpleType__TypeAlternatives_0 ) ) )
            // InternalDBSchemaGen.g:7769:2: ( ( rule__SimpleType__TypeAlternatives_0 ) )
            {
            // InternalDBSchemaGen.g:7769:2: ( ( rule__SimpleType__TypeAlternatives_0 ) )
            // InternalDBSchemaGen.g:7770:3: ( rule__SimpleType__TypeAlternatives_0 )
            {
             before(grammarAccess.getSimpleTypeAccess().getTypeAlternatives_0()); 
            // InternalDBSchemaGen.g:7771:3: ( rule__SimpleType__TypeAlternatives_0 )
            // InternalDBSchemaGen.g:7771:4: rule__SimpleType__TypeAlternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__SimpleType__TypeAlternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getSimpleTypeAccess().getTypeAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SimpleType__TypeAssignment"


    // $ANTLR start "rule__SizedType__TypeAssignment_0_0"
    // InternalDBSchemaGen.g:7779:1: rule__SizedType__TypeAssignment_0_0 : ( ( 'VARCHAR' ) ) ;
    public final void rule__SizedType__TypeAssignment_0_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7783:1: ( ( ( 'VARCHAR' ) ) )
            // InternalDBSchemaGen.g:7784:2: ( ( 'VARCHAR' ) )
            {
            // InternalDBSchemaGen.g:7784:2: ( ( 'VARCHAR' ) )
            // InternalDBSchemaGen.g:7785:3: ( 'VARCHAR' )
            {
             before(grammarAccess.getSizedTypeAccess().getTypeVARCHARKeyword_0_0_0()); 
            // InternalDBSchemaGen.g:7786:3: ( 'VARCHAR' )
            // InternalDBSchemaGen.g:7787:4: 'VARCHAR'
            {
             before(grammarAccess.getSizedTypeAccess().getTypeVARCHARKeyword_0_0_0()); 
            match(input,96,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getTypeVARCHARKeyword_0_0_0()); 

            }

             after(grammarAccess.getSizedTypeAccess().getTypeVARCHARKeyword_0_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__TypeAssignment_0_0"


    // $ANTLR start "rule__SizedType__SizeAssignment_0_2"
    // InternalDBSchemaGen.g:7798:1: rule__SizedType__SizeAssignment_0_2 : ( RULE_INT ) ;
    public final void rule__SizedType__SizeAssignment_0_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7802:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:7803:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:7803:2: ( RULE_INT )
            // InternalDBSchemaGen.g:7804:3: RULE_INT
            {
             before(grammarAccess.getSizedTypeAccess().getSizeINTTerminalRuleCall_0_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getSizeINTTerminalRuleCall_0_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__SizeAssignment_0_2"


    // $ANTLR start "rule__SizedType__TypeAssignment_1_0"
    // InternalDBSchemaGen.g:7813:1: rule__SizedType__TypeAssignment_1_0 : ( ( 'DECIMAL' ) ) ;
    public final void rule__SizedType__TypeAssignment_1_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7817:1: ( ( ( 'DECIMAL' ) ) )
            // InternalDBSchemaGen.g:7818:2: ( ( 'DECIMAL' ) )
            {
            // InternalDBSchemaGen.g:7818:2: ( ( 'DECIMAL' ) )
            // InternalDBSchemaGen.g:7819:3: ( 'DECIMAL' )
            {
             before(grammarAccess.getSizedTypeAccess().getTypeDECIMALKeyword_1_0_0()); 
            // InternalDBSchemaGen.g:7820:3: ( 'DECIMAL' )
            // InternalDBSchemaGen.g:7821:4: 'DECIMAL'
            {
             before(grammarAccess.getSizedTypeAccess().getTypeDECIMALKeyword_1_0_0()); 
            match(input,97,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getTypeDECIMALKeyword_1_0_0()); 

            }

             after(grammarAccess.getSizedTypeAccess().getTypeDECIMALKeyword_1_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__TypeAssignment_1_0"


    // $ANTLR start "rule__SizedType__PrecisionAssignment_1_2"
    // InternalDBSchemaGen.g:7832:1: rule__SizedType__PrecisionAssignment_1_2 : ( RULE_INT ) ;
    public final void rule__SizedType__PrecisionAssignment_1_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7836:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:7837:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:7837:2: ( RULE_INT )
            // InternalDBSchemaGen.g:7838:3: RULE_INT
            {
             before(grammarAccess.getSizedTypeAccess().getPrecisionINTTerminalRuleCall_1_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getPrecisionINTTerminalRuleCall_1_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__PrecisionAssignment_1_2"


    // $ANTLR start "rule__SizedType__ScaleAssignment_1_4"
    // InternalDBSchemaGen.g:7847:1: rule__SizedType__ScaleAssignment_1_4 : ( RULE_INT ) ;
    public final void rule__SizedType__ScaleAssignment_1_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7851:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:7852:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:7852:2: ( RULE_INT )
            // InternalDBSchemaGen.g:7853:3: RULE_INT
            {
             before(grammarAccess.getSizedTypeAccess().getScaleINTTerminalRuleCall_1_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSizedTypeAccess().getScaleINTTerminalRuleCall_1_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SizedType__ScaleAssignment_1_4"


    // $ANTLR start "rule__PrimaryKey__ColumnAssignment_2"
    // InternalDBSchemaGen.g:7862:1: rule__PrimaryKey__ColumnAssignment_2 : ( ( RULE_ID ) ) ;
    public final void rule__PrimaryKey__ColumnAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7866:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:7867:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:7867:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7868:3: ( RULE_ID )
            {
             before(grammarAccess.getPrimaryKeyAccess().getColumnColumnCrossReference_2_0()); 
            // InternalDBSchemaGen.g:7869:3: ( RULE_ID )
            // InternalDBSchemaGen.g:7870:4: RULE_ID
            {
             before(grammarAccess.getPrimaryKeyAccess().getColumnColumnIDTerminalRuleCall_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getPrimaryKeyAccess().getColumnColumnIDTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getPrimaryKeyAccess().getColumnColumnCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PrimaryKey__ColumnAssignment_2"


    // $ANTLR start "rule__ForeignKey__ColumnAssignment_2"
    // InternalDBSchemaGen.g:7881:1: rule__ForeignKey__ColumnAssignment_2 : ( ( RULE_ID ) ) ;
    public final void rule__ForeignKey__ColumnAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7885:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:7886:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:7886:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7887:3: ( RULE_ID )
            {
             before(grammarAccess.getForeignKeyAccess().getColumnColumnCrossReference_2_0()); 
            // InternalDBSchemaGen.g:7888:3: ( RULE_ID )
            // InternalDBSchemaGen.g:7889:4: RULE_ID
            {
             before(grammarAccess.getForeignKeyAccess().getColumnColumnIDTerminalRuleCall_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getColumnColumnIDTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getForeignKeyAccess().getColumnColumnCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__ColumnAssignment_2"


    // $ANTLR start "rule__ForeignKey__TableAssignment_5"
    // InternalDBSchemaGen.g:7900:1: rule__ForeignKey__TableAssignment_5 : ( ( RULE_ID ) ) ;
    public final void rule__ForeignKey__TableAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7904:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:7905:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:7905:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7906:3: ( RULE_ID )
            {
             before(grammarAccess.getForeignKeyAccess().getTableTableCrossReference_5_0()); 
            // InternalDBSchemaGen.g:7907:3: ( RULE_ID )
            // InternalDBSchemaGen.g:7908:4: RULE_ID
            {
             before(grammarAccess.getForeignKeyAccess().getTableTableIDTerminalRuleCall_5_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getTableTableIDTerminalRuleCall_5_0_1()); 

            }

             after(grammarAccess.getForeignKeyAccess().getTableTableCrossReference_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__TableAssignment_5"


    // $ANTLR start "rule__ForeignKey__RefColumnAssignment_7"
    // InternalDBSchemaGen.g:7919:1: rule__ForeignKey__RefColumnAssignment_7 : ( ( RULE_ID ) ) ;
    public final void rule__ForeignKey__RefColumnAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7923:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:7924:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:7924:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7925:3: ( RULE_ID )
            {
             before(grammarAccess.getForeignKeyAccess().getRefColumnColumnCrossReference_7_0()); 
            // InternalDBSchemaGen.g:7926:3: ( RULE_ID )
            // InternalDBSchemaGen.g:7927:4: RULE_ID
            {
             before(grammarAccess.getForeignKeyAccess().getRefColumnColumnIDTerminalRuleCall_7_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getForeignKeyAccess().getRefColumnColumnIDTerminalRuleCall_7_0_1()); 

            }

             after(grammarAccess.getForeignKeyAccess().getRefColumnColumnCrossReference_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__RefColumnAssignment_7"


    // $ANTLR start "rule__ForeignKey__OnDeleteAssignment_9_1"
    // InternalDBSchemaGen.g:7938:1: rule__ForeignKey__OnDeleteAssignment_9_1 : ( ruleReferentialAction ) ;
    public final void rule__ForeignKey__OnDeleteAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7942:1: ( ( ruleReferentialAction ) )
            // InternalDBSchemaGen.g:7943:2: ( ruleReferentialAction )
            {
            // InternalDBSchemaGen.g:7943:2: ( ruleReferentialAction )
            // InternalDBSchemaGen.g:7944:3: ruleReferentialAction
            {
             before(grammarAccess.getForeignKeyAccess().getOnDeleteReferentialActionEnumRuleCall_9_1_0()); 
            pushFollow(FOLLOW_2);
            ruleReferentialAction();

            state._fsp--;

             after(grammarAccess.getForeignKeyAccess().getOnDeleteReferentialActionEnumRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__OnDeleteAssignment_9_1"


    // $ANTLR start "rule__ForeignKey__OnUpdateAssignment_10_1"
    // InternalDBSchemaGen.g:7953:1: rule__ForeignKey__OnUpdateAssignment_10_1 : ( ruleReferentialAction ) ;
    public final void rule__ForeignKey__OnUpdateAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7957:1: ( ( ruleReferentialAction ) )
            // InternalDBSchemaGen.g:7958:2: ( ruleReferentialAction )
            {
            // InternalDBSchemaGen.g:7958:2: ( ruleReferentialAction )
            // InternalDBSchemaGen.g:7959:3: ruleReferentialAction
            {
             before(grammarAccess.getForeignKeyAccess().getOnUpdateReferentialActionEnumRuleCall_10_1_0()); 
            pushFollow(FOLLOW_2);
            ruleReferentialAction();

            state._fsp--;

             after(grammarAccess.getForeignKeyAccess().getOnUpdateReferentialActionEnumRuleCall_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ForeignKey__OnUpdateAssignment_10_1"


    // $ANTLR start "rule__UniqueConstraint__ColumnAssignment_2"
    // InternalDBSchemaGen.g:7968:1: rule__UniqueConstraint__ColumnAssignment_2 : ( ( RULE_ID ) ) ;
    public final void rule__UniqueConstraint__ColumnAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7972:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:7973:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:7973:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:7974:3: ( RULE_ID )
            {
             before(grammarAccess.getUniqueConstraintAccess().getColumnColumnCrossReference_2_0()); 
            // InternalDBSchemaGen.g:7975:3: ( RULE_ID )
            // InternalDBSchemaGen.g:7976:4: RULE_ID
            {
             before(grammarAccess.getUniqueConstraintAccess().getColumnColumnIDTerminalRuleCall_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getUniqueConstraintAccess().getColumnColumnIDTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getUniqueConstraintAccess().getColumnColumnCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__UniqueConstraint__ColumnAssignment_2"


    // $ANTLR start "rule__ColumnConstraint__NotNullAssignment_0"
    // InternalDBSchemaGen.g:7987:1: rule__ColumnConstraint__NotNullAssignment_0 : ( ( 'not_null' ) ) ;
    public final void rule__ColumnConstraint__NotNullAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:7991:1: ( ( ( 'not_null' ) ) )
            // InternalDBSchemaGen.g:7992:2: ( ( 'not_null' ) )
            {
            // InternalDBSchemaGen.g:7992:2: ( ( 'not_null' ) )
            // InternalDBSchemaGen.g:7993:3: ( 'not_null' )
            {
             before(grammarAccess.getColumnConstraintAccess().getNotNullNot_nullKeyword_0_0()); 
            // InternalDBSchemaGen.g:7994:3: ( 'not_null' )
            // InternalDBSchemaGen.g:7995:4: 'not_null'
            {
             before(grammarAccess.getColumnConstraintAccess().getNotNullNot_nullKeyword_0_0()); 
            match(input,98,FOLLOW_2); 
             after(grammarAccess.getColumnConstraintAccess().getNotNullNot_nullKeyword_0_0()); 

            }

             after(grammarAccess.getColumnConstraintAccess().getNotNullNot_nullKeyword_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__NotNullAssignment_0"


    // $ANTLR start "rule__ColumnConstraint__AutoIncrementAssignment_1"
    // InternalDBSchemaGen.g:8006:1: rule__ColumnConstraint__AutoIncrementAssignment_1 : ( ( 'auto_increment' ) ) ;
    public final void rule__ColumnConstraint__AutoIncrementAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8010:1: ( ( ( 'auto_increment' ) ) )
            // InternalDBSchemaGen.g:8011:2: ( ( 'auto_increment' ) )
            {
            // InternalDBSchemaGen.g:8011:2: ( ( 'auto_increment' ) )
            // InternalDBSchemaGen.g:8012:3: ( 'auto_increment' )
            {
             before(grammarAccess.getColumnConstraintAccess().getAutoIncrementAuto_incrementKeyword_1_0()); 
            // InternalDBSchemaGen.g:8013:3: ( 'auto_increment' )
            // InternalDBSchemaGen.g:8014:4: 'auto_increment'
            {
             before(grammarAccess.getColumnConstraintAccess().getAutoIncrementAuto_incrementKeyword_1_0()); 
            match(input,99,FOLLOW_2); 
             after(grammarAccess.getColumnConstraintAccess().getAutoIncrementAuto_incrementKeyword_1_0()); 

            }

             after(grammarAccess.getColumnConstraintAccess().getAutoIncrementAuto_incrementKeyword_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__AutoIncrementAssignment_1"


    // $ANTLR start "rule__ColumnConstraint__DefaultAssignment_2_0"
    // InternalDBSchemaGen.g:8025:1: rule__ColumnConstraint__DefaultAssignment_2_0 : ( ( 'default' ) ) ;
    public final void rule__ColumnConstraint__DefaultAssignment_2_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8029:1: ( ( ( 'default' ) ) )
            // InternalDBSchemaGen.g:8030:2: ( ( 'default' ) )
            {
            // InternalDBSchemaGen.g:8030:2: ( ( 'default' ) )
            // InternalDBSchemaGen.g:8031:3: ( 'default' )
            {
             before(grammarAccess.getColumnConstraintAccess().getDefaultDefaultKeyword_2_0_0()); 
            // InternalDBSchemaGen.g:8032:3: ( 'default' )
            // InternalDBSchemaGen.g:8033:4: 'default'
            {
             before(grammarAccess.getColumnConstraintAccess().getDefaultDefaultKeyword_2_0_0()); 
            match(input,100,FOLLOW_2); 
             after(grammarAccess.getColumnConstraintAccess().getDefaultDefaultKeyword_2_0_0()); 

            }

             after(grammarAccess.getColumnConstraintAccess().getDefaultDefaultKeyword_2_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__DefaultAssignment_2_0"


    // $ANTLR start "rule__ColumnConstraint__ValueAssignment_2_1"
    // InternalDBSchemaGen.g:8044:1: rule__ColumnConstraint__ValueAssignment_2_1 : ( RULE_STRING ) ;
    public final void rule__ColumnConstraint__ValueAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8048:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8049:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8049:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8050:3: RULE_STRING
            {
             before(grammarAccess.getColumnConstraintAccess().getValueSTRINGTerminalRuleCall_2_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getColumnConstraintAccess().getValueSTRINGTerminalRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ColumnConstraint__ValueAssignment_2_1"


    // $ANTLR start "rule__View__NameAssignment_1"
    // InternalDBSchemaGen.g:8059:1: rule__View__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__View__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8063:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8064:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8064:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8065:3: RULE_ID
            {
             before(grammarAccess.getViewAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__NameAssignment_1"


    // $ANTLR start "rule__View__QueryAssignment_4"
    // InternalDBSchemaGen.g:8074:1: rule__View__QueryAssignment_4 : ( RULE_STRING ) ;
    public final void rule__View__QueryAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8078:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8079:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8079:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8080:3: RULE_STRING
            {
             before(grammarAccess.getViewAccess().getQuerySTRINGTerminalRuleCall_4_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getViewAccess().getQuerySTRINGTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__QueryAssignment_4"


    // $ANTLR start "rule__View__IsMaterializedAssignment_5_1"
    // InternalDBSchemaGen.g:8089:1: rule__View__IsMaterializedAssignment_5_1 : ( ruleYesNo ) ;
    public final void rule__View__IsMaterializedAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8093:1: ( ( ruleYesNo ) )
            // InternalDBSchemaGen.g:8094:2: ( ruleYesNo )
            {
            // InternalDBSchemaGen.g:8094:2: ( ruleYesNo )
            // InternalDBSchemaGen.g:8095:3: ruleYesNo
            {
             before(grammarAccess.getViewAccess().getIsMaterializedYesNoEnumRuleCall_5_1_0()); 
            pushFollow(FOLLOW_2);
            ruleYesNo();

            state._fsp--;

             after(grammarAccess.getViewAccess().getIsMaterializedYesNoEnumRuleCall_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__View__IsMaterializedAssignment_5_1"


    // $ANTLR start "rule__Sequence__NameAssignment_1"
    // InternalDBSchemaGen.g:8104:1: rule__Sequence__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Sequence__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8108:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8109:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8109:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8110:3: RULE_ID
            {
             before(grammarAccess.getSequenceAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__NameAssignment_1"


    // $ANTLR start "rule__Sequence__StartAssignment_4"
    // InternalDBSchemaGen.g:8119:1: rule__Sequence__StartAssignment_4 : ( RULE_INT ) ;
    public final void rule__Sequence__StartAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8123:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:8124:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:8124:2: ( RULE_INT )
            // InternalDBSchemaGen.g:8125:3: RULE_INT
            {
             before(grammarAccess.getSequenceAccess().getStartINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getStartINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__StartAssignment_4"


    // $ANTLR start "rule__Sequence__IncrementAssignment_6"
    // InternalDBSchemaGen.g:8134:1: rule__Sequence__IncrementAssignment_6 : ( RULE_INT ) ;
    public final void rule__Sequence__IncrementAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8138:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:8139:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:8139:2: ( RULE_INT )
            // InternalDBSchemaGen.g:8140:3: RULE_INT
            {
             before(grammarAccess.getSequenceAccess().getIncrementINTTerminalRuleCall_6_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getIncrementINTTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__IncrementAssignment_6"


    // $ANTLR start "rule__Sequence__MinValueAssignment_7_1"
    // InternalDBSchemaGen.g:8149:1: rule__Sequence__MinValueAssignment_7_1 : ( RULE_INT ) ;
    public final void rule__Sequence__MinValueAssignment_7_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8153:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:8154:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:8154:2: ( RULE_INT )
            // InternalDBSchemaGen.g:8155:3: RULE_INT
            {
             before(grammarAccess.getSequenceAccess().getMinValueINTTerminalRuleCall_7_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getMinValueINTTerminalRuleCall_7_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__MinValueAssignment_7_1"


    // $ANTLR start "rule__Sequence__MaxValueAssignment_8_1"
    // InternalDBSchemaGen.g:8164:1: rule__Sequence__MaxValueAssignment_8_1 : ( RULE_INT ) ;
    public final void rule__Sequence__MaxValueAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8168:1: ( ( RULE_INT ) )
            // InternalDBSchemaGen.g:8169:2: ( RULE_INT )
            {
            // InternalDBSchemaGen.g:8169:2: ( RULE_INT )
            // InternalDBSchemaGen.g:8170:3: RULE_INT
            {
             before(grammarAccess.getSequenceAccess().getMaxValueINTTerminalRuleCall_8_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSequenceAccess().getMaxValueINTTerminalRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__MaxValueAssignment_8_1"


    // $ANTLR start "rule__Sequence__CycleEnabledAssignment_9_1"
    // InternalDBSchemaGen.g:8179:1: rule__Sequence__CycleEnabledAssignment_9_1 : ( ruleYesNo ) ;
    public final void rule__Sequence__CycleEnabledAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8183:1: ( ( ruleYesNo ) )
            // InternalDBSchemaGen.g:8184:2: ( ruleYesNo )
            {
            // InternalDBSchemaGen.g:8184:2: ( ruleYesNo )
            // InternalDBSchemaGen.g:8185:3: ruleYesNo
            {
             before(grammarAccess.getSequenceAccess().getCycleEnabledYesNoEnumRuleCall_9_1_0()); 
            pushFollow(FOLLOW_2);
            ruleYesNo();

            state._fsp--;

             after(grammarAccess.getSequenceAccess().getCycleEnabledYesNoEnumRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Sequence__CycleEnabledAssignment_9_1"


    // $ANTLR start "rule__Index__NameAssignment_1"
    // InternalDBSchemaGen.g:8194:1: rule__Index__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Index__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8198:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8199:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8199:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8200:3: RULE_ID
            {
             before(grammarAccess.getIndexAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__NameAssignment_1"


    // $ANTLR start "rule__Index__TableAssignment_3"
    // InternalDBSchemaGen.g:8209:1: rule__Index__TableAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__Index__TableAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8213:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8214:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8214:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8215:3: ( RULE_ID )
            {
             before(grammarAccess.getIndexAccess().getTableTableCrossReference_3_0()); 
            // InternalDBSchemaGen.g:8216:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8217:4: RULE_ID
            {
             before(grammarAccess.getIndexAccess().getTableTableIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getTableTableIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getIndexAccess().getTableTableCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__TableAssignment_3"


    // $ANTLR start "rule__Index__ColumnsAssignment_7"
    // InternalDBSchemaGen.g:8228:1: rule__Index__ColumnsAssignment_7 : ( ( RULE_ID ) ) ;
    public final void rule__Index__ColumnsAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8232:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8233:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8233:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8234:3: ( RULE_ID )
            {
             before(grammarAccess.getIndexAccess().getColumnsColumnCrossReference_7_0()); 
            // InternalDBSchemaGen.g:8235:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8236:4: RULE_ID
            {
             before(grammarAccess.getIndexAccess().getColumnsColumnIDTerminalRuleCall_7_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getColumnsColumnIDTerminalRuleCall_7_0_1()); 

            }

             after(grammarAccess.getIndexAccess().getColumnsColumnCrossReference_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__ColumnsAssignment_7"


    // $ANTLR start "rule__Index__ColumnsAssignment_8_1"
    // InternalDBSchemaGen.g:8247:1: rule__Index__ColumnsAssignment_8_1 : ( ( RULE_ID ) ) ;
    public final void rule__Index__ColumnsAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8251:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8252:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8252:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8253:3: ( RULE_ID )
            {
             before(grammarAccess.getIndexAccess().getColumnsColumnCrossReference_8_1_0()); 
            // InternalDBSchemaGen.g:8254:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8255:4: RULE_ID
            {
             before(grammarAccess.getIndexAccess().getColumnsColumnIDTerminalRuleCall_8_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getIndexAccess().getColumnsColumnIDTerminalRuleCall_8_1_0_1()); 

            }

             after(grammarAccess.getIndexAccess().getColumnsColumnCrossReference_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__ColumnsAssignment_8_1"


    // $ANTLR start "rule__Index__TypeAssignment_10_1"
    // InternalDBSchemaGen.g:8266:1: rule__Index__TypeAssignment_10_1 : ( ruleIndexType ) ;
    public final void rule__Index__TypeAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8270:1: ( ( ruleIndexType ) )
            // InternalDBSchemaGen.g:8271:2: ( ruleIndexType )
            {
            // InternalDBSchemaGen.g:8271:2: ( ruleIndexType )
            // InternalDBSchemaGen.g:8272:3: ruleIndexType
            {
             before(grammarAccess.getIndexAccess().getTypeIndexTypeEnumRuleCall_10_1_0()); 
            pushFollow(FOLLOW_2);
            ruleIndexType();

            state._fsp--;

             after(grammarAccess.getIndexAccess().getTypeIndexTypeEnumRuleCall_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Index__TypeAssignment_10_1"


    // $ANTLR start "rule__Trigger__NameAssignment_1"
    // InternalDBSchemaGen.g:8281:1: rule__Trigger__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__Trigger__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8285:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8286:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8286:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8287:3: RULE_ID
            {
             before(grammarAccess.getTriggerAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__NameAssignment_1"


    // $ANTLR start "rule__Trigger__TableAssignment_3"
    // InternalDBSchemaGen.g:8296:1: rule__Trigger__TableAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__Trigger__TableAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8300:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8301:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8301:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8302:3: ( RULE_ID )
            {
             before(grammarAccess.getTriggerAccess().getTableTableCrossReference_3_0()); 
            // InternalDBSchemaGen.g:8303:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8304:4: RULE_ID
            {
             before(grammarAccess.getTriggerAccess().getTableTableIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getTableTableIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getTriggerAccess().getTableTableCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__TableAssignment_3"


    // $ANTLR start "rule__Trigger__EventAssignment_6"
    // InternalDBSchemaGen.g:8315:1: rule__Trigger__EventAssignment_6 : ( ruleTriggerEvent ) ;
    public final void rule__Trigger__EventAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8319:1: ( ( ruleTriggerEvent ) )
            // InternalDBSchemaGen.g:8320:2: ( ruleTriggerEvent )
            {
            // InternalDBSchemaGen.g:8320:2: ( ruleTriggerEvent )
            // InternalDBSchemaGen.g:8321:3: ruleTriggerEvent
            {
             before(grammarAccess.getTriggerAccess().getEventTriggerEventEnumRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleTriggerEvent();

            state._fsp--;

             after(grammarAccess.getTriggerAccess().getEventTriggerEventEnumRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__EventAssignment_6"


    // $ANTLR start "rule__Trigger__ActionAssignment_8"
    // InternalDBSchemaGen.g:8330:1: rule__Trigger__ActionAssignment_8 : ( RULE_STRING ) ;
    public final void rule__Trigger__ActionAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8334:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8335:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8335:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8336:3: RULE_STRING
            {
             before(grammarAccess.getTriggerAccess().getActionSTRINGTerminalRuleCall_8_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getActionSTRINGTerminalRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__ActionAssignment_8"


    // $ANTLR start "rule__Trigger__TimingAssignment_10"
    // InternalDBSchemaGen.g:8345:1: rule__Trigger__TimingAssignment_10 : ( ruleTriggerTiming ) ;
    public final void rule__Trigger__TimingAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8349:1: ( ( ruleTriggerTiming ) )
            // InternalDBSchemaGen.g:8350:2: ( ruleTriggerTiming )
            {
            // InternalDBSchemaGen.g:8350:2: ( ruleTriggerTiming )
            // InternalDBSchemaGen.g:8351:3: ruleTriggerTiming
            {
             before(grammarAccess.getTriggerAccess().getTimingTriggerTimingEnumRuleCall_10_0()); 
            pushFollow(FOLLOW_2);
            ruleTriggerTiming();

            state._fsp--;

             after(grammarAccess.getTriggerAccess().getTimingTriggerTimingEnumRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__TimingAssignment_10"


    // $ANTLR start "rule__Trigger__FunctionAssignment_11_1"
    // InternalDBSchemaGen.g:8360:1: rule__Trigger__FunctionAssignment_11_1 : ( RULE_STRING ) ;
    public final void rule__Trigger__FunctionAssignment_11_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8364:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8365:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8365:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8366:3: RULE_STRING
            {
             before(grammarAccess.getTriggerAccess().getFunctionSTRINGTerminalRuleCall_11_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getTriggerAccess().getFunctionSTRINGTerminalRuleCall_11_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Trigger__FunctionAssignment_11_1"


    // $ANTLR start "rule__StoredProcedure__NameAssignment_1"
    // InternalDBSchemaGen.g:8375:1: rule__StoredProcedure__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__StoredProcedure__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8379:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8380:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8380:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8381:3: RULE_ID
            {
             before(grammarAccess.getStoredProcedureAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__NameAssignment_1"


    // $ANTLR start "rule__StoredProcedure__ParametersAssignment_5_0"
    // InternalDBSchemaGen.g:8390:1: rule__StoredProcedure__ParametersAssignment_5_0 : ( ruleProcedureParameter ) ;
    public final void rule__StoredProcedure__ParametersAssignment_5_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8394:1: ( ( ruleProcedureParameter ) )
            // InternalDBSchemaGen.g:8395:2: ( ruleProcedureParameter )
            {
            // InternalDBSchemaGen.g:8395:2: ( ruleProcedureParameter )
            // InternalDBSchemaGen.g:8396:3: ruleProcedureParameter
            {
             before(grammarAccess.getStoredProcedureAccess().getParametersProcedureParameterParserRuleCall_5_0_0()); 
            pushFollow(FOLLOW_2);
            ruleProcedureParameter();

            state._fsp--;

             after(grammarAccess.getStoredProcedureAccess().getParametersProcedureParameterParserRuleCall_5_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__ParametersAssignment_5_0"


    // $ANTLR start "rule__StoredProcedure__ParametersAssignment_5_1_1"
    // InternalDBSchemaGen.g:8405:1: rule__StoredProcedure__ParametersAssignment_5_1_1 : ( ruleProcedureParameter ) ;
    public final void rule__StoredProcedure__ParametersAssignment_5_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8409:1: ( ( ruleProcedureParameter ) )
            // InternalDBSchemaGen.g:8410:2: ( ruleProcedureParameter )
            {
            // InternalDBSchemaGen.g:8410:2: ( ruleProcedureParameter )
            // InternalDBSchemaGen.g:8411:3: ruleProcedureParameter
            {
             before(grammarAccess.getStoredProcedureAccess().getParametersProcedureParameterParserRuleCall_5_1_1_0()); 
            pushFollow(FOLLOW_2);
            ruleProcedureParameter();

            state._fsp--;

             after(grammarAccess.getStoredProcedureAccess().getParametersProcedureParameterParserRuleCall_5_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__ParametersAssignment_5_1_1"


    // $ANTLR start "rule__StoredProcedure__ReturnTypeAssignment_8"
    // InternalDBSchemaGen.g:8420:1: rule__StoredProcedure__ReturnTypeAssignment_8 : ( RULE_STRING ) ;
    public final void rule__StoredProcedure__ReturnTypeAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8424:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8425:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8425:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8426:3: RULE_STRING
            {
             before(grammarAccess.getStoredProcedureAccess().getReturnTypeSTRINGTerminalRuleCall_8_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getReturnTypeSTRINGTerminalRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__ReturnTypeAssignment_8"


    // $ANTLR start "rule__StoredProcedure__LanguageAssignment_10"
    // InternalDBSchemaGen.g:8435:1: rule__StoredProcedure__LanguageAssignment_10 : ( RULE_STRING ) ;
    public final void rule__StoredProcedure__LanguageAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8439:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8440:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8440:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8441:3: RULE_STRING
            {
             before(grammarAccess.getStoredProcedureAccess().getLanguageSTRINGTerminalRuleCall_10_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getLanguageSTRINGTerminalRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__LanguageAssignment_10"


    // $ANTLR start "rule__StoredProcedure__BodyAssignment_12"
    // InternalDBSchemaGen.g:8450:1: rule__StoredProcedure__BodyAssignment_12 : ( RULE_STRING ) ;
    public final void rule__StoredProcedure__BodyAssignment_12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8454:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8455:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8455:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8456:3: RULE_STRING
            {
             before(grammarAccess.getStoredProcedureAccess().getBodySTRINGTerminalRuleCall_12_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getStoredProcedureAccess().getBodySTRINGTerminalRuleCall_12_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__StoredProcedure__BodyAssignment_12"


    // $ANTLR start "rule__ProcedureParameter__NameAssignment_0"
    // InternalDBSchemaGen.g:8465:1: rule__ProcedureParameter__NameAssignment_0 : ( RULE_ID ) ;
    public final void rule__ProcedureParameter__NameAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8469:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8470:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8470:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8471:3: RULE_ID
            {
             before(grammarAccess.getProcedureParameterAccess().getNameIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getProcedureParameterAccess().getNameIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcedureParameter__NameAssignment_0"


    // $ANTLR start "rule__ProcedureParameter__TypeAssignment_1"
    // InternalDBSchemaGen.g:8480:1: rule__ProcedureParameter__TypeAssignment_1 : ( RULE_STRING ) ;
    public final void rule__ProcedureParameter__TypeAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8484:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8485:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8485:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8486:3: RULE_STRING
            {
             before(grammarAccess.getProcedureParameterAccess().getTypeSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getProcedureParameterAccess().getTypeSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ProcedureParameter__TypeAssignment_1"


    // $ANTLR start "rule__TableAlter__TableAssignment_2"
    // InternalDBSchemaGen.g:8495:1: rule__TableAlter__TableAssignment_2 : ( ( RULE_ID ) ) ;
    public final void rule__TableAlter__TableAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8499:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8500:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8500:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8501:3: ( RULE_ID )
            {
             before(grammarAccess.getTableAlterAccess().getTableTableCrossReference_2_0()); 
            // InternalDBSchemaGen.g:8502:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8503:4: RULE_ID
            {
             before(grammarAccess.getTableAlterAccess().getTableTableIDTerminalRuleCall_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getTableAlterAccess().getTableTableIDTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getTableAlterAccess().getTableTableCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__TableAssignment_2"


    // $ANTLR start "rule__TableAlter__ModificationsAssignment_4"
    // InternalDBSchemaGen.g:8514:1: rule__TableAlter__ModificationsAssignment_4 : ( ruleTableModification ) ;
    public final void rule__TableAlter__ModificationsAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8518:1: ( ( ruleTableModification ) )
            // InternalDBSchemaGen.g:8519:2: ( ruleTableModification )
            {
            // InternalDBSchemaGen.g:8519:2: ( ruleTableModification )
            // InternalDBSchemaGen.g:8520:3: ruleTableModification
            {
             before(grammarAccess.getTableAlterAccess().getModificationsTableModificationParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleTableModification();

            state._fsp--;

             after(grammarAccess.getTableAlterAccess().getModificationsTableModificationParserRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TableAlter__ModificationsAssignment_4"


    // $ANTLR start "rule__AddColumnModification__ColumnAssignment_2"
    // InternalDBSchemaGen.g:8529:1: rule__AddColumnModification__ColumnAssignment_2 : ( ruleColumn ) ;
    public final void rule__AddColumnModification__ColumnAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8533:1: ( ( ruleColumn ) )
            // InternalDBSchemaGen.g:8534:2: ( ruleColumn )
            {
            // InternalDBSchemaGen.g:8534:2: ( ruleColumn )
            // InternalDBSchemaGen.g:8535:3: ruleColumn
            {
             before(grammarAccess.getAddColumnModificationAccess().getColumnColumnParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleColumn();

            state._fsp--;

             after(grammarAccess.getAddColumnModificationAccess().getColumnColumnParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddColumnModification__ColumnAssignment_2"


    // $ANTLR start "rule__DropColumnModification__NameAssignment_2"
    // InternalDBSchemaGen.g:8544:1: rule__DropColumnModification__NameAssignment_2 : ( RULE_ID ) ;
    public final void rule__DropColumnModification__NameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8548:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8549:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8549:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8550:3: RULE_ID
            {
             before(grammarAccess.getDropColumnModificationAccess().getNameIDTerminalRuleCall_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDropColumnModificationAccess().getNameIDTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropColumnModification__NameAssignment_2"


    // $ANTLR start "rule__ModifyColumnModification__ColumnAssignment_2"
    // InternalDBSchemaGen.g:8559:1: rule__ModifyColumnModification__ColumnAssignment_2 : ( ruleColumn ) ;
    public final void rule__ModifyColumnModification__ColumnAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8563:1: ( ( ruleColumn ) )
            // InternalDBSchemaGen.g:8564:2: ( ruleColumn )
            {
            // InternalDBSchemaGen.g:8564:2: ( ruleColumn )
            // InternalDBSchemaGen.g:8565:3: ruleColumn
            {
             before(grammarAccess.getModifyColumnModificationAccess().getColumnColumnParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleColumn();

            state._fsp--;

             after(grammarAccess.getModifyColumnModificationAccess().getColumnColumnParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyColumnModification__ColumnAssignment_2"


    // $ANTLR start "rule__RenameColumnModification__OldNameAssignment_2"
    // InternalDBSchemaGen.g:8574:1: rule__RenameColumnModification__OldNameAssignment_2 : ( RULE_ID ) ;
    public final void rule__RenameColumnModification__OldNameAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8578:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8579:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8579:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8580:3: RULE_ID
            {
             before(grammarAccess.getRenameColumnModificationAccess().getOldNameIDTerminalRuleCall_2_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRenameColumnModificationAccess().getOldNameIDTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__OldNameAssignment_2"


    // $ANTLR start "rule__RenameColumnModification__NewNameAssignment_4"
    // InternalDBSchemaGen.g:8589:1: rule__RenameColumnModification__NewNameAssignment_4 : ( RULE_ID ) ;
    public final void rule__RenameColumnModification__NewNameAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8593:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8594:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8594:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8595:3: RULE_ID
            {
             before(grammarAccess.getRenameColumnModificationAccess().getNewNameIDTerminalRuleCall_4_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRenameColumnModificationAccess().getNewNameIDTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RenameColumnModification__NewNameAssignment_4"


    // $ANTLR start "rule__AddConstraintModification__ConstraintAssignment_1"
    // InternalDBSchemaGen.g:8604:1: rule__AddConstraintModification__ConstraintAssignment_1 : ( ruleTableConstraint ) ;
    public final void rule__AddConstraintModification__ConstraintAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8608:1: ( ( ruleTableConstraint ) )
            // InternalDBSchemaGen.g:8609:2: ( ruleTableConstraint )
            {
            // InternalDBSchemaGen.g:8609:2: ( ruleTableConstraint )
            // InternalDBSchemaGen.g:8610:3: ruleTableConstraint
            {
             before(grammarAccess.getAddConstraintModificationAccess().getConstraintTableConstraintParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleTableConstraint();

            state._fsp--;

             after(grammarAccess.getAddConstraintModificationAccess().getConstraintTableConstraintParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddConstraintModification__ConstraintAssignment_1"


    // $ANTLR start "rule__DropConstraintModification__ConstraintAssignment_1"
    // InternalDBSchemaGen.g:8619:1: rule__DropConstraintModification__ConstraintAssignment_1 : ( ruleConstraintRef ) ;
    public final void rule__DropConstraintModification__ConstraintAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8623:1: ( ( ruleConstraintRef ) )
            // InternalDBSchemaGen.g:8624:2: ( ruleConstraintRef )
            {
            // InternalDBSchemaGen.g:8624:2: ( ruleConstraintRef )
            // InternalDBSchemaGen.g:8625:3: ruleConstraintRef
            {
             before(grammarAccess.getDropConstraintModificationAccess().getConstraintConstraintRefParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleConstraintRef();

            state._fsp--;

             after(grammarAccess.getDropConstraintModificationAccess().getConstraintConstraintRefParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropConstraintModification__ConstraintAssignment_1"


    // $ANTLR start "rule__ModifyConstraintModification__ConstraintAssignment_1"
    // InternalDBSchemaGen.g:8634:1: rule__ModifyConstraintModification__ConstraintAssignment_1 : ( ruleTableConstraint ) ;
    public final void rule__ModifyConstraintModification__ConstraintAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8638:1: ( ( ruleTableConstraint ) )
            // InternalDBSchemaGen.g:8639:2: ( ruleTableConstraint )
            {
            // InternalDBSchemaGen.g:8639:2: ( ruleTableConstraint )
            // InternalDBSchemaGen.g:8640:3: ruleTableConstraint
            {
             before(grammarAccess.getModifyConstraintModificationAccess().getConstraintTableConstraintParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleTableConstraint();

            state._fsp--;

             after(grammarAccess.getModifyConstraintModificationAccess().getConstraintTableConstraintParserRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ModifyConstraintModification__ConstraintAssignment_1"


    // $ANTLR start "rule__ConstraintRef__ColumnAssignment_0_1"
    // InternalDBSchemaGen.g:8649:1: rule__ConstraintRef__ColumnAssignment_0_1 : ( ( RULE_ID ) ) ;
    public final void rule__ConstraintRef__ColumnAssignment_0_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8653:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8654:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8654:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8655:3: ( RULE_ID )
            {
             before(grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_0_1_0()); 
            // InternalDBSchemaGen.g:8656:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8657:4: RULE_ID
            {
             before(grammarAccess.getConstraintRefAccess().getColumnColumnIDTerminalRuleCall_0_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConstraintRefAccess().getColumnColumnIDTerminalRuleCall_0_1_0_1()); 

            }

             after(grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_0_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__ColumnAssignment_0_1"


    // $ANTLR start "rule__ConstraintRef__ColumnAssignment_1_1"
    // InternalDBSchemaGen.g:8668:1: rule__ConstraintRef__ColumnAssignment_1_1 : ( ( RULE_ID ) ) ;
    public final void rule__ConstraintRef__ColumnAssignment_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8672:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8673:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8673:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8674:3: ( RULE_ID )
            {
             before(grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_1_1_0()); 
            // InternalDBSchemaGen.g:8675:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8676:4: RULE_ID
            {
             before(grammarAccess.getConstraintRefAccess().getColumnColumnIDTerminalRuleCall_1_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConstraintRefAccess().getColumnColumnIDTerminalRuleCall_1_1_0_1()); 

            }

             after(grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__ColumnAssignment_1_1"


    // $ANTLR start "rule__ConstraintRef__ColumnAssignment_2_1"
    // InternalDBSchemaGen.g:8687:1: rule__ConstraintRef__ColumnAssignment_2_1 : ( ( RULE_ID ) ) ;
    public final void rule__ConstraintRef__ColumnAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8691:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8692:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8692:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8693:3: ( RULE_ID )
            {
             before(grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_2_1_0()); 
            // InternalDBSchemaGen.g:8694:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8695:4: RULE_ID
            {
             before(grammarAccess.getConstraintRefAccess().getColumnColumnIDTerminalRuleCall_2_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getConstraintRefAccess().getColumnColumnIDTerminalRuleCall_2_1_0_1()); 

            }

             after(grammarAccess.getConstraintRefAccess().getColumnColumnCrossReference_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConstraintRef__ColumnAssignment_2_1"


    // $ANTLR start "rule__DropTableCommand__TableAssignment_2"
    // InternalDBSchemaGen.g:8706:1: rule__DropTableCommand__TableAssignment_2 : ( ( RULE_ID ) ) ;
    public final void rule__DropTableCommand__TableAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8710:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8711:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8711:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8712:3: ( RULE_ID )
            {
             before(grammarAccess.getDropTableCommandAccess().getTableTableCrossReference_2_0()); 
            // InternalDBSchemaGen.g:8713:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8714:4: RULE_ID
            {
             before(grammarAccess.getDropTableCommandAccess().getTableTableIDTerminalRuleCall_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getDropTableCommandAccess().getTableTableIDTerminalRuleCall_2_0_1()); 

            }

             after(grammarAccess.getDropTableCommandAccess().getTableTableCrossReference_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__TableAssignment_2"


    // $ANTLR start "rule__DropTableCommand__DropModeAssignment_3"
    // InternalDBSchemaGen.g:8725:1: rule__DropTableCommand__DropModeAssignment_3 : ( ruleDropMode ) ;
    public final void rule__DropTableCommand__DropModeAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8729:1: ( ( ruleDropMode ) )
            // InternalDBSchemaGen.g:8730:2: ( ruleDropMode )
            {
            // InternalDBSchemaGen.g:8730:2: ( ruleDropMode )
            // InternalDBSchemaGen.g:8731:3: ruleDropMode
            {
             before(grammarAccess.getDropTableCommandAccess().getDropModeDropModeEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleDropMode();

            state._fsp--;

             after(grammarAccess.getDropTableCommandAccess().getDropModeDropModeEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DropTableCommand__DropModeAssignment_3"


    // $ANTLR start "rule__SchemaPattern__NameAssignment_1"
    // InternalDBSchemaGen.g:8740:1: rule__SchemaPattern__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__SchemaPattern__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8744:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8745:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8745:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8746:3: RULE_ID
            {
             before(grammarAccess.getSchemaPatternAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__NameAssignment_1"


    // $ANTLR start "rule__SchemaPattern__TypeAssignment_4"
    // InternalDBSchemaGen.g:8755:1: rule__SchemaPattern__TypeAssignment_4 : ( rulePatternType ) ;
    public final void rule__SchemaPattern__TypeAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8759:1: ( ( rulePatternType ) )
            // InternalDBSchemaGen.g:8760:2: ( rulePatternType )
            {
            // InternalDBSchemaGen.g:8760:2: ( rulePatternType )
            // InternalDBSchemaGen.g:8761:3: rulePatternType
            {
             before(grammarAccess.getSchemaPatternAccess().getTypePatternTypeEnumRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            rulePatternType();

            state._fsp--;

             after(grammarAccess.getSchemaPatternAccess().getTypePatternTypeEnumRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__TypeAssignment_4"


    // $ANTLR start "rule__SchemaPattern__OptionsAssignment_5_2"
    // InternalDBSchemaGen.g:8770:1: rule__SchemaPattern__OptionsAssignment_5_2 : ( rulePatternOption ) ;
    public final void rule__SchemaPattern__OptionsAssignment_5_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8774:1: ( ( rulePatternOption ) )
            // InternalDBSchemaGen.g:8775:2: ( rulePatternOption )
            {
            // InternalDBSchemaGen.g:8775:2: ( rulePatternOption )
            // InternalDBSchemaGen.g:8776:3: rulePatternOption
            {
             before(grammarAccess.getSchemaPatternAccess().getOptionsPatternOptionParserRuleCall_5_2_0()); 
            pushFollow(FOLLOW_2);
            rulePatternOption();

            state._fsp--;

             after(grammarAccess.getSchemaPatternAccess().getOptionsPatternOptionParserRuleCall_5_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__OptionsAssignment_5_2"


    // $ANTLR start "rule__SchemaPattern__TablesAssignment_8"
    // InternalDBSchemaGen.g:8785:1: rule__SchemaPattern__TablesAssignment_8 : ( ( RULE_ID ) ) ;
    public final void rule__SchemaPattern__TablesAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8789:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8790:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8790:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8791:3: ( RULE_ID )
            {
             before(grammarAccess.getSchemaPatternAccess().getTablesTableCrossReference_8_0()); 
            // InternalDBSchemaGen.g:8792:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8793:4: RULE_ID
            {
             before(grammarAccess.getSchemaPatternAccess().getTablesTableIDTerminalRuleCall_8_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getTablesTableIDTerminalRuleCall_8_0_1()); 

            }

             after(grammarAccess.getSchemaPatternAccess().getTablesTableCrossReference_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__TablesAssignment_8"


    // $ANTLR start "rule__SchemaPattern__TablesAssignment_9_1"
    // InternalDBSchemaGen.g:8804:1: rule__SchemaPattern__TablesAssignment_9_1 : ( ( RULE_ID ) ) ;
    public final void rule__SchemaPattern__TablesAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8808:1: ( ( ( RULE_ID ) ) )
            // InternalDBSchemaGen.g:8809:2: ( ( RULE_ID ) )
            {
            // InternalDBSchemaGen.g:8809:2: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8810:3: ( RULE_ID )
            {
             before(grammarAccess.getSchemaPatternAccess().getTablesTableCrossReference_9_1_0()); 
            // InternalDBSchemaGen.g:8811:3: ( RULE_ID )
            // InternalDBSchemaGen.g:8812:4: RULE_ID
            {
             before(grammarAccess.getSchemaPatternAccess().getTablesTableIDTerminalRuleCall_9_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSchemaPatternAccess().getTablesTableIDTerminalRuleCall_9_1_0_1()); 

            }

             after(grammarAccess.getSchemaPatternAccess().getTablesTableCrossReference_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SchemaPattern__TablesAssignment_9_1"


    // $ANTLR start "rule__PatternOption__KeyAssignment_0"
    // InternalDBSchemaGen.g:8823:1: rule__PatternOption__KeyAssignment_0 : ( RULE_ID ) ;
    public final void rule__PatternOption__KeyAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8827:1: ( ( RULE_ID ) )
            // InternalDBSchemaGen.g:8828:2: ( RULE_ID )
            {
            // InternalDBSchemaGen.g:8828:2: ( RULE_ID )
            // InternalDBSchemaGen.g:8829:3: RULE_ID
            {
             before(grammarAccess.getPatternOptionAccess().getKeyIDTerminalRuleCall_0_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getPatternOptionAccess().getKeyIDTerminalRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__KeyAssignment_0"


    // $ANTLR start "rule__PatternOption__ValueAssignment_2"
    // InternalDBSchemaGen.g:8838:1: rule__PatternOption__ValueAssignment_2 : ( RULE_STRING ) ;
    public final void rule__PatternOption__ValueAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDBSchemaGen.g:8842:1: ( ( RULE_STRING ) )
            // InternalDBSchemaGen.g:8843:2: ( RULE_STRING )
            {
            // InternalDBSchemaGen.g:8843:2: ( RULE_STRING )
            // InternalDBSchemaGen.g:8844:3: RULE_STRING
            {
             before(grammarAccess.getPatternOptionAccess().getValueSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getPatternOptionAccess().getValueSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PatternOption__ValueAssignment_2"

    // Delegated rules


    protected DFA7 dfa7 = new DFA7(this);
    static final String dfa_1s = "\13\uffff";
    static final String dfa_2s = "\1\127\3\71\7\uffff";
    static final String dfa_3s = "\1\133\3\130\7\uffff";
    static final String dfa_4s = "\4\uffff\1\4\1\1\1\5\1\6\1\2\1\7\1\3";
    static final String dfa_5s = "\13\uffff}>";
    static final String[] dfa_6s = {
            "\1\1\1\uffff\1\2\1\3\1\4",
            "\2\6\3\uffff\1\6\31\uffff\1\5",
            "\2\7\3\uffff\1\7\31\uffff\1\10",
            "\2\11\3\uffff\1\11\31\uffff\1\12",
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

    class DFA7 extends DFA {

        public DFA7(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 7;
            this.eot = dfa_1;
            this.eof = dfa_1;
            this.min = dfa_2;
            this.max = dfa_3;
            this.accept = dfa_4;
            this.special = dfa_5;
            this.transition = dfa_6;
        }
        public String getDescription() {
            return "1272:1: rule__TableModification__Alternatives : ( ( ruleAddColumnModification ) | ( ruleDropColumnModification ) | ( ruleModifyColumnModification ) | ( ruleRenameColumnModification ) | ( ruleAddConstraintModification ) | ( ruleDropConstraintModification ) | ( ruleModifyConstraintModification ) );";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x8004004000000000L,0x0000000022421104L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x8004000000000002L,0x0000000002421104L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000002L,0x0000000020000000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000008000000000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000038000000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x00001A0000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000040000000000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0001000000000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0002000000000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x4608040000000010L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x4600000000000002L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0010000000000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0020000000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x00C0000000000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0080000000000002L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0100000000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x000000000000F800L,0x0000000300000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000000000000L,0x0000001C00000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000002L,0x0000001C00000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0040000000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0080000000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0800000000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x3000000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x00000001C0000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000001L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0000040000000000L,0x0000000000000002L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0000001800000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000008L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000010L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0000040000000000L,0x00000000000000E0L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000200L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000400L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000040000000000L,0x0000000000000800L});
    public static final BitSet FOLLOW_44 = new BitSet(new long[]{0x0000000600000000L});
    public static final BitSet FOLLOW_45 = new BitSet(new long[]{0x0000000000000000L,0x0000000000002000L});
    public static final BitSet FOLLOW_46 = new BitSet(new long[]{0x0000000000E00000L});
    public static final BitSet FOLLOW_47 = new BitSet(new long[]{0x0000000000000000L,0x0000000000004000L});
    public static final BitSet FOLLOW_48 = new BitSet(new long[]{0x0000000000000000L,0x0000000000008000L});
    public static final BitSet FOLLOW_49 = new BitSet(new long[]{0x0000000007000000L});
    public static final BitSet FOLLOW_50 = new BitSet(new long[]{0x0000040000000000L,0x0000000000010000L});
    public static final BitSet FOLLOW_51 = new BitSet(new long[]{0x0000000000000000L,0x0000000000040000L});
    public static final BitSet FOLLOW_52 = new BitSet(new long[]{0x0040000000000010L});
    public static final BitSet FOLLOW_53 = new BitSet(new long[]{0x0000000000000000L,0x0000000000080000L});
    public static final BitSet FOLLOW_54 = new BitSet(new long[]{0x0000000000000000L,0x0000000000100000L});
    public static final BitSet FOLLOW_55 = new BitSet(new long[]{0x0000000000000000L,0x0000000000200000L});
    public static final BitSet FOLLOW_56 = new BitSet(new long[]{0x0004000000000000L});
    public static final BitSet FOLLOW_57 = new BitSet(new long[]{0x0000040000000000L,0x000000000E800000L});
    public static final BitSet FOLLOW_58 = new BitSet(new long[]{0x0000000000000002L,0x000000000E800000L});
    public static final BitSet FOLLOW_59 = new BitSet(new long[]{0x0000000000000000L,0x0000000001000000L});
    public static final BitSet FOLLOW_60 = new BitSet(new long[]{0x0000000000000000L,0x0000000010000000L});
    public static final BitSet FOLLOW_61 = new BitSet(new long[]{0x4600000000000000L});
    public static final BitSet FOLLOW_62 = new BitSet(new long[]{0x0000000000180000L});
    public static final BitSet FOLLOW_63 = new BitSet(new long[]{0x0000000000000000L,0x0000000000000800L});
    public static final BitSet FOLLOW_64 = new BitSet(new long[]{0x0000000000070000L});
    public static final BitSet FOLLOW_65 = new BitSet(new long[]{0x0000000000000000L,0x00000000C0000000L});
    public static final BitSet FOLLOW_66 = new BitSet(new long[]{0x0080040000000000L});
    public static final BitSet FOLLOW_67 = new BitSet(new long[]{0x0000040000000010L});

}