package defpackage;

/* JADX INFO: renamed from: a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2746a8 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("OpenRouter", "https://openrouter.ai/api/v1", "", "deepseek/deepseek-v4.1-flash"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("DeepSeek", "https://api.deepseek.com/v1", "deepseek-chat", "deepseek-chat"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Gemini", "https://generativelanguage.googleapis.com/v1beta/openai", "gemini-3.5-flash-lite", "gemini-3.5-flash-lite"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("Groq", "https://api.groq.com/openai/v1", "llama-3.3-70b-versatile", "llama-3.3-70b-versatile"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("OpenAI", "https://api.openai.com/v1", "gpt-4o-mini", "gpt-4o-mini"),
    S("Maya Agentic Plan", "maya-plan://agentic", "deepseek-flash", "DeepSeek flash");

    public final String O;
    public final String P;
    public final String Q;
    public final String R;

    EnumC2746a8(String str, String str2, String str3, String str4) {
        this.O = str;
        this.P = str2;
        this.Q = str3;
        this.R = str4;
    }
}
