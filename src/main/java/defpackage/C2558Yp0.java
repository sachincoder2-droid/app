package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: Yp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2558Yp0 implements Iterable, TE0 {
    public final String[] O;

    public C2558Yp0(String[] strArr) {
        this.O = strArr;
    }

    public final String d(String str) {
        String[] strArr = this.O;
        int length = strArr.length - 2;
        int iE = AbstractC3157bf3.e(length, 0, -2);
        if (iE <= length) {
            while (!AbstractC8011tn2.n(str, strArr[length])) {
                if (length != iE) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String e(int i) {
        return this.O[i * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2558Yp0) {
            if (Arrays.equals(this.O, ((C2558Yp0) obj).O)) {
                return true;
            }
        }
        return false;
    }

    public final KA f() {
        KA ka = new KA(1);
        ka.a.addAll(Arrays.asList(this.O));
        return ka;
    }

    public final String h(int i) {
        return this.O[(i * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.O);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        C5911ly1[] c5911ly1Arr = new C5911ly1[size];
        for (int i = 0; i < size; i++) {
            c5911ly1Arr[i] = new C5911ly1(e(i), h(i));
        }
        return new C2974b0(c5911ly1Arr, 1);
    }

    public final int size() {
        return this.O.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strE = e(i);
            String strH = h(i);
            sb.append(strE);
            sb.append(": ");
            if (AbstractC5471kJ2.q(strE)) {
                strH = "██";
            }
            sb.append(strH);
            sb.append("\n");
        }
        return sb.toString();
    }
}
