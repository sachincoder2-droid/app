package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class NX {
    public final String a;
    public final C6666om0 b;

    public NX(Set set, C6666om0 c6666om0) {
        this.a = b(set);
        this.b = c6666om0;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C2125Ul c2125Ul = (C2125Ul) it.next();
            sb.append(c2125Ul.a);
            sb.append('/');
            sb.append(c2125Ul.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        C6666om0 c6666om0 = this.b;
        synchronized (((HashSet) c6666om0.P)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) c6666om0.P);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) c6666om0.P)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) c6666om0.P);
        }
        sb.append(b(setUnmodifiableSet2));
        return sb.toString();
    }
}
