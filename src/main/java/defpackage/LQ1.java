package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class LQ1 implements Serializable {
    public final Pattern O;

    public LQ1(Pattern pattern) {
        this.O = pattern;
    }

    public static C6869pY0 b(LQ1 lq1, CharSequence charSequence) {
        return AbstractC3697dg3.a(lq1.O.matcher(charSequence), 0, charSequence);
    }

    public static C1187Lk0 c(LQ1 lq1, CharSequence charSequence) {
        lq1.getClass();
        int i = 0;
        if (charSequence.length() >= 0) {
            return new C1187Lk0(0, new C7(lq1, charSequence, i, 1), KQ1.W);
        }
        StringBuilder sbH = AbstractC6079mb1.h("Start index out of bounds: ", 0, ", input length: ");
        sbH.append(charSequence.length());
        throw new IndexOutOfBoundsException(sbH.toString());
    }

    public final boolean a(CharSequence charSequence) {
        return this.O.matcher(charSequence).find();
    }

    public final C6869pY0 d(String str) {
        Matcher matcher = this.O.matcher(str);
        if (matcher.matches()) {
            return new C6869pY0(matcher, str);
        }
        return null;
    }

    public final boolean e(CharSequence charSequence) {
        return this.O.matcher(charSequence).matches();
    }

    public final String f(CharSequence charSequence, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int i = 0;
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(this.O.matcher(charSequence), 0, charSequence);
        if (c6869pY0A == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, i, c6869pY0A.b().O);
            sb.append((CharSequence) interfaceC0139Bi0.k(c6869pY0A));
            i = c6869pY0A.b().P + 1;
            c6869pY0A = c6869pY0A.c();
            if (i >= length) {
                break;
            }
        } while (c6869pY0A != null);
        if (i < length) {
            sb.append(charSequence, i, length);
        }
        return sb.toString();
    }

    public final String g(CharSequence charSequence, String str) {
        return this.O.matcher(charSequence).replaceAll(str);
    }

    public final List h(int i, CharSequence charSequence) {
        AbstractC5868ln2.b0(i);
        Matcher matcher = this.O.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return Collections.singletonList(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        return this.O.toString();
    }

    public LQ1(String str) {
        this(Pattern.compile(str));
    }

    public LQ1(String str, MQ1 mq1) {
        this(Pattern.compile(str, C7324rE0.i(mq1.O)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LQ1(String str, Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((MQ1) it.next()).O;
        }
        this(Pattern.compile(str, C7324rE0.i(i)));
    }
}
