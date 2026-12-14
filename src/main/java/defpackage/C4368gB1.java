package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: renamed from: gB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4368gB1 {
    public final int a;
    public int b;
    public boolean c;
    public final Object d;
    public Serializable e;

    public C4368gB1() {
        this.a = 700;
        this.b = 12;
        this.d = new StringBuilder();
        this.c = true;
    }

    public int a(boolean z) {
        StringBuilder sb = (StringBuilder) this.d;
        for (int iMin = Math.min(sb.length(), this.a) - 1; iMin >= 0; iMin--) {
            char cCharAt = sb.charAt(iMin);
            if (cCharAt == '\n' || AbstractC5868ln2.y(".?!।", cCharAt)) {
                int i = iMin + 1;
                boolean z2 = false;
                if (i < sb.length() ? Qg3.j(sb.charAt(i)) : !z) {
                    if (cCharAt == '.') {
                        int i2 = iMin - 1;
                        int i3 = 0;
                        while (i2 >= 0 && Character.isDigit(sb.charAt(i2))) {
                            i3++;
                            i2--;
                        }
                        if (i3 != 0 && i3 <= 2) {
                            if (i2 >= 0 && sb.charAt(i2) == '(') {
                                i2--;
                            }
                            if (i2 < 0 || Qg3.j(sb.charAt(i2))) {
                                z2 = true;
                            }
                        }
                        if (!z2) {
                        }
                    }
                    return i;
                }
                continue;
            }
        }
        return -1;
    }

    public ArrayList b() {
        StringBuilder sb;
        EnumC2536Yj2 enumC2536Yj2;
        int iMin;
        ArrayList arrayList = new ArrayList();
        while (true) {
            sb = (StringBuilder) this.d;
            boolean z = !AbstractC8011tn2.o(sb);
            enumC2536Yj2 = EnumC2536Yj2.DRAIN;
            if (!z) {
                break;
            }
            int length = sb.length();
            int i = this.a;
            if (length <= i) {
                arrayList.add(AbstractC5868ln2.s0(sb.toString()).toString());
                sb.setLength(0);
                break;
            }
            int iA = a(false);
            Integer numValueOf = Integer.valueOf(iA);
            String str = null;
            if (iA <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iMin = numValueOf.intValue();
            } else {
                iMin = Math.min(sb.length(), i);
                int iLastIndexOf = sb.lastIndexOf(" ", iMin - 1);
                if (iLastIndexOf > iMin / 2) {
                    iMin = iLastIndexOf;
                }
            }
            String string = AbstractC5868ln2.s0(sb.substring(0, iMin)).toString();
            sb.delete(0, iMin);
            if (string.length() != 0) {
                this.c = false;
                this.e = enumC2536Yj2;
                str = string;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        sb.setLength(0);
        if (!arrayList.isEmpty()) {
            this.c = false;
            this.e = enumC2536Yj2;
        }
        return arrayList;
    }

    public void c(int i) {
        ((InterfaceC0139Bi0) this.d).k(AbstractC0450Ei.r((byte[]) this.e, 0, i));
        byte[] bArr = (byte[]) this.e;
        System.arraycopy(bArr, i, bArr, 0, this.b - i);
        this.b -= i;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [byte[], java.io.Serializable] */
    public void d(int i, byte[] bArr) {
        if (i <= 0) {
            return;
        }
        int i2 = this.b + i;
        byte[] bArr2 = (byte[]) this.e;
        if (i2 > bArr2.length) {
            this.e = Arrays.copyOf(bArr2, Math.max(bArr2.length * 2, i2));
        }
        System.arraycopy(bArr, 0, (byte[]) this.e, this.b, i);
        int i3 = this.b + i;
        this.b = i3;
        if (this.c) {
            int i4 = i3 & (-2);
            if (i4 >= 480) {
                this.c = false;
                c(i4);
                return;
            }
            return;
        }
        while (true) {
            int i5 = this.b;
            int i6 = this.a;
            if (i5 < i6) {
                return;
            } else {
                c(i6);
            }
        }
    }

    public void e() {
        int i = this.b & (-2);
        if (i > 0) {
            c(i);
        }
        this.b = 0;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    public C5911ly1 f() {
        int i;
        char cCharAt;
        char cCharAt2;
        int i2 = -1;
        int iA = a(true);
        int i3 = 0;
        StringBuilder sb = (StringBuilder) this.d;
        if (iA > 0) {
            String string = AbstractC5868ln2.s0(sb.substring(0, iA)).toString();
            if (string.length() >= this.b && AbstractC5868ln2.y(string, ' ')) {
                return new C5911ly1(Integer.valueOf(iA), EnumC2536Yj2.SENTENCE);
            }
        }
        boolean z = this.c;
        int i4 = this.a;
        if (z) {
            int iMin = Math.min(sb.length(), i4) - 1;
            while (iMin >= 0) {
                char cCharAt3 = sb.charAt(iMin);
                if (AbstractC5868ln2.y(",;:—…", cCharAt3) && (i = iMin + 1) < sb.length()) {
                    int i5 = iMin - 1;
                    int iMax = Math.max(i3, iMin - 48);
                    while (true) {
                        char c = ']';
                        if (i5 < iMax || (cCharAt2 = sb.charAt(i5)) == ']' || cCharAt2 == '\n') {
                            if (!Qg3.j(sb.charAt(i)) && cCharAt3 != 8212 && cCharAt3 != 8230) {
                                break;
                            }
                            int i6 = i3;
                            int length = i6;
                            for (String str : AbstractC5868ln2.d0(sb.substring(i3, i), new char[]{' ', '\t', '\n', '\r'}, i3, 6)) {
                                if (str.length() != 0) {
                                    if (str.length() >= 3 && str.charAt(i3) == '[' && str.charAt(str.length() - 1) == c) {
                                        Iterable iterableO = AbstractC9316yf3.o(1, str.length() - 1);
                                        if (!(iterableO instanceof Collection) || !((Collection) iterableO).isEmpty()) {
                                            YB0 it = iterableO.iterator();
                                            while (true) {
                                                if (it.Q) {
                                                    int iA2 = it.a();
                                                    char cCharAt4 = str.charAt(iA2);
                                                    if (('a' > cCharAt4 || cCharAt4 >= '{') && (('A' > (cCharAt = str.charAt(iA2)) || cCharAt >= '[') && str.charAt(iA2) != '_')) {
                                                        if (i6 > 0) {
                                                            length++;
                                                        }
                                                        i6++;
                                                        length += str.length();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (i6 > 0) {
                                            length++;
                                        }
                                        i6++;
                                        length += str.length();
                                    }
                                }
                                i3 = 0;
                                c = ']';
                            }
                            if (i6 < 4 || length < 25) {
                                break;
                                break;
                            }
                            i2 = i;
                            break;
                        }
                        if (cCharAt2 == '[') {
                            break;
                        }
                        i5--;
                    }
                }
                iMin--;
                i3 = 0;
            }
            if (i2 > 0) {
                return new C5911ly1(Integer.valueOf(i2), EnumC2536Yj2.CLAUSE);
            }
        }
        if (iA > 0 || sb.length() <= i4) {
            return null;
        }
        int iMin2 = Math.min(sb.length(), i4);
        int iLastIndexOf = sb.lastIndexOf(" ", iMin2 - 1);
        if (iLastIndexOf > iMin2 / 2) {
            iMin2 = iLastIndexOf;
        }
        return new C5911ly1(Integer.valueOf(iMin2), EnumC2536Yj2.LENGTH);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.io.Serializable] */
    public C4368gB1(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = 4800;
        this.d = interfaceC0139Bi0;
        this.e = new byte[9600];
        this.c = true;
    }
}
