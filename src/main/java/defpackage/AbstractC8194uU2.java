package defpackage;

import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: uU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8194uU2 {
    public static final LQ1 a;
    public static final LQ1 b;
    public static final LQ1 c;
    public static final Set d;
    public static final List e;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = new LQ1("^\\[\\s*shape\\s*:\\s*([a-zA-Z]+)\\s*(.*?)\\s*\\]$", mq1);
        b = new LQ1("^\\[\\s*(?:image|img|picture|diagram)\\s*:\\s*(.+?)\\s*\\]$", mq1);
        c = new LQ1("^\\d+[.)]\\s+(.*)$");
        d = B52.i("tan", "tanh", "text", "textbf", "textit", "texttt", "textrm", "textsf", "textsc", "tbinom", "tilde", "top", "triangle", "triangleq", "trianglelefteq", "times", "theta", "tau", "to", "tfrac", "therefore", "nabla", "ne", "neq", "neg", "newline", "nonumber", "notin", "nu", "nsubseteq", "nsupseteq", "nleq", "ngeq", "nmid", "nparallel", "nrightarrow", "nearrow", "nwarrow", "nicefrac", "nolimits", "nobreak");
        e = AbstractC6820pM.i(new C5911ly1("\\rightarrow", "→"), new C5911ly1("\\leftarrow", "←"), new C5911ly1("\\Rightarrow", "⇒"), new C5911ly1("\\leftrightarrow", "↔"), new C5911ly1("\\top", "⊤"), new C5911ly1("\\to", "→"), new C5911ly1("\\left", ""), new C5911ly1("\\right", ""), new C5911ly1("\\leq", "≤"), new C5911ly1("\\le", "≤"), new C5911ly1("\\geq", "≥"), new C5911ly1("\\ge", "≥"), new C5911ly1("\\newline", "\n"), new C5911ly1("\\nonumber", ""), new C5911ly1("\\neg", "¬"), new C5911ly1("\\neq", "≠"), new C5911ly1("\\ne", "≠"), new C5911ly1("\\approx", "≈"), new C5911ly1("\\equiv", "≡"), new C5911ly1("\\propto", "∝"), new C5911ly1("\\times", "×"), new C5911ly1("\\div", "÷"), new C5911ly1("\\cdot", "·"), new C5911ly1("\\pm", "±"), new C5911ly1("\\mp", "∓"), new C5911ly1("\\infty", "∞"), new C5911ly1("\\inf", "inf"), new C5911ly1("\\partial", "∂"), new C5911ly1("\\nabla", "∇"), new C5911ly1("\\sum", "∑"), new C5911ly1("\\prod", "∏"), new C5911ly1("\\int", "∫"), new C5911ly1("\\degree", "°"), new C5911ly1("\\circ", "°"), new C5911ly1("\\angle", "∠"), new C5911ly1("\\triangle", "△"), new C5911ly1("\\therefore", "∴"), new C5911ly1("\\because", "∵"), new C5911ly1("\\forall", "∀"), new C5911ly1("\\exists", "∃"), new C5911ly1("\\in", "∈"), new C5911ly1("\\notin", "∉"), new C5911ly1("\\subseteq", "⊆"), new C5911ly1("\\subset", "⊂"), new C5911ly1("\\supseteq", "⊇"), new C5911ly1("\\supset", "⊃"), new C5911ly1("\\cup", "∪"), new C5911ly1("\\cap", "∩"), new C5911ly1("\\alpha", "α"), new C5911ly1("\\beta", "β"), new C5911ly1("\\gamma", "γ"), new C5911ly1("\\delta", "δ"), new C5911ly1("\\epsilon", "ε"), new C5911ly1("\\varepsilon", "ε"), new C5911ly1("\\zeta", "ζ"), new C5911ly1("\\eta", "η"), new C5911ly1("\\theta", "θ"), new C5911ly1("\\iota", "ι"), new C5911ly1("\\kappa", "κ"), new C5911ly1("\\lambda", "λ"), new C5911ly1("\\mu", "μ"), new C5911ly1("\\nu", "ν"), new C5911ly1("\\xi", "ξ"), new C5911ly1("\\rho", "ρ"), new C5911ly1("\\sigma", "σ"), new C5911ly1("\\tau", "τ"), new C5911ly1("\\upsilon", "υ"), new C5911ly1("\\phi", "φ"), new C5911ly1("\\chi", "χ"), new C5911ly1("\\psi", "ψ"), new C5911ly1("\\omega", "ω"), new C5911ly1("\\Gamma", "Γ"), new C5911ly1("\\Delta", "Δ"), new C5911ly1("\\Theta", "Θ"), new C5911ly1("\\Lambda", "Λ"), new C5911ly1("\\Xi", "Ξ"), new C5911ly1("\\Pi", "Π"), new C5911ly1("\\Sigma", "Σ"), new C5911ly1("\\Phi", "Φ"), new C5911ly1("\\Psi", "Ψ"), new C5911ly1("\\Omega", "Ω"), new C5911ly1("\\pi", "π"), new C5911ly1("\\sqrt", "√"), new C5911ly1("\\quad", "  "), new C5911ly1("\\qquad", "    "), new C5911ly1("\\ldots", "…"), new C5911ly1("\\dots", "…"), new C5911ly1("\\cdots", "…"));
    }

    public static String a(String str) {
        String string;
        String string2;
        String string3 = AbstractC5868ln2.s0(str).toString();
        if (string3.length() == 0) {
            return string3;
        }
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(string3, "**", "", false), "__", "", false), "`", "", false);
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("\\*(\\S[^*]*\\S|\\S)\\*").matcher(strR), 0, strR);
        if (c6869pY0A == null) {
            string = strR.toString();
        } else {
            int length = strR.length();
            StringBuilder sb = new StringBuilder(length);
            int i = 0;
            do {
                sb.append((CharSequence) strR, i, c6869pY0A.b().O);
                sb.append((CharSequence) c6869pY0A.a().get(1));
                i = c6869pY0A.b().P + 1;
                c6869pY0A = c6869pY0A.c();
                if (i >= length) {
                    break;
                }
            } while (c6869pY0A != null);
            if (i < length) {
                sb.append((CharSequence) strR, i, length);
            }
            string = sb.toString();
        }
        C6869pY0 c6869pY0A2 = AbstractC3697dg3.a(Pattern.compile("(?<![A-Za-z0-9])_(\\S[^_]*\\S|\\S)_(?![A-Za-z0-9])").matcher(string), 0, string);
        if (c6869pY0A2 == null) {
            string2 = string.toString();
        } else {
            int length2 = string.length();
            StringBuilder sb2 = new StringBuilder(length2);
            int i2 = 0;
            do {
                sb2.append((CharSequence) string, i2, c6869pY0A2.b().O);
                sb2.append((CharSequence) c6869pY0A2.a().get(1));
                i2 = c6869pY0A2.b().P + 1;
                c6869pY0A2 = c6869pY0A2.c();
                if (i2 >= length2) {
                    break;
                }
            } while (c6869pY0A2 != null);
            if (i2 < length2) {
                sb2.append((CharSequence) string, i2, length2);
            }
            string2 = sb2.toString();
        }
        int i3 = 0;
        for (int i4 = 0; i4 < string2.length(); i4++) {
            if (string2.charAt(i4) == '$') {
                i3++;
            }
        }
        if (i3 >= 2) {
            int i5 = 0;
            for (int i6 = 0; i6 < string2.length(); i6++) {
                if (string2.charAt(i6) == '$') {
                    i5++;
                }
            }
            if (i5 % 2 == 0) {
                string2 = AbstractC8011tn2.r(string2, "$", "", false);
            }
        }
        return AbstractC5868ln2.s0(Pattern.compile("[ \\t]{2,}").matcher(string2).replaceAll(" ")).toString();
    }

    public static String b(int i, String str) {
        return a(AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.A(i, str), '#')).toString());
    }
}
