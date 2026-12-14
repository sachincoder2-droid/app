package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: l40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5671l40 {
    public long a;
    public int b;
    public final C8791wi c;

    public C5671l40(int i) {
        switch (i) {
            case 1:
                this.a = 120000L;
                this.b = 64;
                this.c = new C8791wi();
                break;
            case 2:
                this.a = 600000L;
                this.b = 16;
                this.c = new C8791wi();
                break;
            case 3:
                this.a = 180000L;
                this.b = 3;
                this.c = new C8791wi();
                break;
            default:
                this.c = new C8791wi();
                break;
        }
    }

    public void a(long j, String str) {
        int i;
        int iK;
        Map map = AbstractC4265fo1.a;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        c4696hQ1.O = true;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (i3 >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i3);
            if (cCharAt == '[' && !z) {
                int i4 = i3 + 1;
                if (AbstractC5868ln2.K(str, ']', i4, false, 4) > i3) {
                    AbstractC4265fo1.b(sb, c4696hQ1, hashSet, arrayList);
                    if ((!arrayList.isEmpty()) && AbstractC6552oM.R(arrayList) != null) {
                        arrayList.add(null);
                    }
                    c4696hQ1.O = true;
                    z = true;
                    i3 = i4;
                }
            }
            if (cCharAt == ']' && z) {
                AbstractC4265fo1.b(sb, c4696hQ1, hashSet, arrayList);
                if ((!arrayList.isEmpty()) && AbstractC6552oM.R(arrayList) != null) {
                    arrayList.add(null);
                }
                c4696hQ1.O = true;
                i3++;
                z = false;
            } else {
                Character ch = (Character) AbstractC4265fo1.a.get(Character.valueOf(cCharAt));
                if (ch == null || ((i3 != 0 && Character.isLetterOrDigit(str.charAt(i3 - 1))) || (iK = AbstractC5868ln2.K(str, ch.charValue(), (i = i3 + 1), false, 4)) <= i3 || AbstractC4265fo1.e(str.substring(i, iK)).size() < 3)) {
                    if (AbstractC4265fo1.a(cCharAt)) {
                        sb.append(cCharAt);
                    } else {
                        AbstractC4265fo1.b(sb, c4696hQ1, hashSet, arrayList);
                    }
                    i3++;
                } else {
                    AbstractC4265fo1.b(sb, c4696hQ1, hashSet, arrayList);
                    if ((!arrayList.isEmpty()) && AbstractC6552oM.R(arrayList) != null) {
                        arrayList.add(null);
                    }
                    i3 = iK + 1;
                }
            }
        }
        AbstractC4265fo1.b(sb, c4696hQ1, hashSet, arrayList);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((String) it.next()) != null && (i2 = i2 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        C3462co1 c3462co1 = i2 >= 3 ? new C3462co1(arrayList, hashSet, j) : null;
        if (c3462co1 == null) {
            return;
        }
        synchronized (this.c) {
            this.c.h(c3462co1);
            while (true) {
                C8791wi c8791wi = this.c;
                if (c8791wi.Q > this.b) {
                    c8791wi.o();
                }
            }
        }
    }

    public List b(long j) {
        List listQ0;
        synchronized (this.c) {
            while ((!this.c.isEmpty()) && j - ((C3462co1) this.c.first()).c > this.a) {
                try {
                    this.c.o();
                } catch (Throwable th) {
                    throw th;
                }
            }
            listQ0 = AbstractC6552oM.q0(this.c);
        }
        return listQ0;
    }

    public synchronized void c(long j, String str, String str2) {
        try {
            C8791wi c8791wi = this.c;
            ArrayList<H40> arrayList = new ArrayList();
            for (Object obj : c8791wi) {
                H40 h40 = (H40) obj;
                if (AbstractC2894ag3.b(h40.a, str) && AbstractC2894ag3.b(h40.b, str2)) {
                    arrayList.add(obj);
                }
            }
            for (H40 h41 : arrayList) {
                long j2 = h41.g;
                if (j2 < 0 || j > j2) {
                    h41.g = j;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
