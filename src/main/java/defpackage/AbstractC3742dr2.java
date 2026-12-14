package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: dr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3742dr2 {
    public static final Set a;
    public static final Set b;
    public static final LinkedHashSet c;
    public static final Set d;
    public static final Set e;
    public static final Set f;

    static {
        Set setI = B52.i("package", "import", "class", "interface", "object", "fun", "val", "var", "if", "else", "when", "for", "while", "do", "return", "break", "continue", "try", "catch", "finally", "throw", "is", "in", "as", "null", "true", "false", "this", "super", "private", "public", "internal", "protected", "override", "open", "abstract", "data", "sealed", "enum", "companion", "const", "lateinit", "suspend", "inline", "typealias", "by", "init", "constructor", "operator", "vararg");
        a = setI;
        b = B52.i("package", "import", "class", "interface", "enum", "extends", "implements", "public", "private", "protected", "static", "final", "abstract", "void", "int", "long", "double", "float", "boolean", "char", "byte", "short", "new", "return", "if", "else", "for", "while", "do", "switch", "case", "default", "break", "continue", "try", "catch", "finally", "throw", "throws", "this", "super", "null", "true", "false", "instanceof", "synchronized", "volatile", "var");
        c = B52.g(setI, B52.i("plugins", "android", "dependencies", "repositories", "implementation", "api", "id", "apply", "def", "task", "buildscript", "allprojects", "compileOnly", "testImplementation", "namespace"));
        d = B52.i("true", "false", "null");
        e = B52.i("if", "then", "else", "elif", "fi", "for", "in", "do", "done", "while", "until", "case", "esac", "function", "return", "export", "local", "readonly", "set", "unset", "source", "exit", "echo", "cd", "pkg", "apt", "sudo");
        f = B52.i("def", "class", "import", "from", "as", "return", "if", "elif", "else", "for", "while", "in", "not", "and", "or", "is", "None", "True", "False", "try", "except", "finally", "raise", "with", "lambda", "pass", "break", "continue", "yield", "global", "nonlocal", "async", "await", "print", "self");
    }

    public static ArrayList a(String str, C3731dp c3731dp, Set set, boolean z) {
        int i;
        int iE;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = c3731dp.O;
        if (i3 == 2) {
            int iL = AbstractC5868ln2.L(str, "*/", 0, false, 6);
            if (iL < 0) {
                List listSingletonList = Collections.singletonList(new C3475cr2(0, str.length(), 5));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listSingletonList) {
                    C3475cr2 c3475cr2 = (C3475cr2) obj;
                    if (c3475cr2.b > c3475cr2.a) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            }
            i = iL + 2;
            arrayList.add(new C3475cr2(0, i, 5));
            c3731dp.O = 1;
        } else if (i3 == 4) {
            int iL2 = AbstractC5868ln2.L(str, "\"\"\"", 0, false, 6);
            if (iL2 < 0) {
                List listSingletonList2 = Collections.singletonList(new C3475cr2(0, str.length(), 3));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listSingletonList2) {
                    C3475cr2 c3475cr3 = (C3475cr2) obj2;
                    if (c3475cr3.b > c3475cr3.a) {
                        arrayList3.add(obj2);
                    }
                }
                return arrayList3;
            }
            i = iL2 + 3;
            arrayList.add(new C3475cr2(0, i, 3));
            c3731dp.O = 1;
        } else {
            i = 0;
        }
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' && str.startsWith("//", i)) {
                arrayList.add(new C3475cr2(i, str.length(), 5));
                return arrayList;
            }
            if (cCharAt == '/' && str.startsWith("/*", i)) {
                int iL3 = AbstractC5868ln2.L(str, "*/", i + 2, false, 4);
                if (iL3 < 0) {
                    arrayList.add(new C3475cr2(i, str.length(), 5));
                    c3731dp.O = 2;
                    return arrayList;
                }
                iE = iL3 + 2;
                arrayList.add(new C3475cr2(i, iE, 5));
            } else if (z && str.startsWith("\"\"\"", i)) {
                int iL4 = AbstractC5868ln2.L(str, "\"\"\"", i + 3, false, 4);
                if (iL4 < 0) {
                    arrayList.add(new C3475cr2(i, str.length(), 3));
                    c3731dp.O = 4;
                    return arrayList;
                }
                iE = iL4 + 3;
                arrayList.add(new C3475cr2(i, iE, 3));
            } else if (cCharAt == '\"' || cCharAt == '\'') {
                iE = e(str, i, cCharAt);
                AbstractC9355yo2.j(i, iE, 3, arrayList);
            } else {
                if (cCharAt == '@' && (i2 = i + 1) < str.length() && Character.isLetter(str.charAt(i2))) {
                    iE = g(i2, str);
                } else if (Character.isDigit(cCharAt) && (i == 0 || !b(str.charAt(i - 1)))) {
                    iE = d(i, str);
                    AbstractC9355yo2.j(i, iE, 4, arrayList);
                } else if (c(cCharAt)) {
                    iE = g(i, str);
                    String strSubstring = str.substring(i, iE);
                    if (set.contains(strSubstring)) {
                        AbstractC9355yo2.j(i, iE, 1, arrayList);
                    } else if (Character.isUpperCase(strSubstring.charAt(0))) {
                    }
                } else {
                    i++;
                }
                AbstractC9355yo2.j(i, iE, 2, arrayList);
            }
            i = iE;
        }
        return arrayList;
    }

    public static boolean b(char c2) {
        return Character.isLetterOrDigit(c2) || c2 == '_';
    }

    public static boolean c(char c2) {
        return Character.isLetter(c2) || c2 == '_';
    }

    public static int d(int i, String str) {
        while (i < str.length() && (Character.isLetterOrDigit(str.charAt(i)) || str.charAt(i) == '.' || str.charAt(i) == '_')) {
            i++;
        }
        return i;
    }

    public static int e(String str, int i, char c2) {
        char cCharAt;
        do {
            i++;
            while (i < str.length()) {
                cCharAt = str.charAt(i);
                if (cCharAt == '\\') {
                    i += 2;
                }
            }
            return str.length();
        } while (cCharAt != c2);
        return i + 1;
    }

    public static int f(int i, String str) {
        while (i < str.length() && (Character.isLetterOrDigit(str.charAt(i)) || str.charAt(i) == ':' || str.charAt(i) == '-' || str.charAt(i) == '_' || str.charAt(i) == '.')) {
            i++;
        }
        return i;
    }

    public static int g(int i, String str) {
        while (i < str.length() && b(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
