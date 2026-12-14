package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class OJ {
    public static final LQ1 a = new LQ1("<(head|body|style|script|header|nav|main|section|article|aside|footer|form|table)\\b", MQ1.IGNORE_CASE);
    public static final LQ1 b = new LQ1("<([a-zA-Z][a-zA-Z0-9-]*)[^>]*\\bid\\s*=\\s*[\"']([^\"']{1,60})[\"']");
    public static final LQ1 c = new LQ1("<([a-zA-Z][a-zA-Z0-9-]*)[^>]*\\bclass\\s*=\\s*[\"']([^\"']{1,80})[\"']");
    public static final LQ1 d = new LQ1("^\\s{0,8}(?:export\\s+)?(?:async\\s+)?function\\s+([A-Za-z_$][A-Za-z0-9_$]{0,60})");
    public static final LQ1 e = new LQ1("^\\s{0,8}(?:export\\s+)?(?:const|let|var)\\s+([A-Za-z_$][A-Za-z0-9_$]{0,60})\\s*=\\s*(?:async\\s*)?\\(");
    public static final LQ1 f = new LQ1("^\\s{0,8}(?:(?:public|private|internal|protected|open|abstract|final|static|suspend|export|default)\\s+){0,4}(class|interface|object|fun|def|struct|enum)\\s+([A-Za-z_][A-Za-z0-9_]{0,60})");
    public static final LQ1 g = new LQ1("^\\s{0,4}([.#:@a-zA-Z][^\\{\\}\\n]{0,100}?)\\s*\\{\\s*$");
}
