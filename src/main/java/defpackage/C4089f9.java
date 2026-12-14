package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4089f9 {
    public volatile InterfaceC8398vE2 a = C8770wd3.i0;
    public final int b = 400;
    public final C8791wi c = new C8791wi();
    public final Object d = new Object();

    public final void a(long j) {
        while (true) {
            C8791wi c8791wi = this.c;
            if (!(!c8791wi.isEmpty()) || j - ((C3821e9) c8791wi.first()).a <= 90000) {
                return;
            } else {
                c8791wi.o();
            }
        }
    }

    public final String b(long j) {
        synchronized (this.d) {
            a(j);
            if (this.c.isEmpty()) {
                return null;
            }
            Iterator it = this.c.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((C3821e9) it.next()).c;
            }
            if (i < 3000) {
                return null;
            }
            C8791wi c8791wi = this.c;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c8791wi, 10));
            Iterator it2 = c8791wi.iterator();
            while (it2.hasNext()) {
                arrayList.add(Long.valueOf(((C3821e9) it2.next()).b));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).longValue() != 0) {
                    arrayList2.add(obj);
                }
            }
            int size = AbstractC6552oM.C(arrayList2).size();
            int i2 = i / 1000;
            C8791wi c8791wi2 = this.c;
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = c8791wi2.iterator();
            while (it3.hasNext()) {
                String str = ((C3821e9) it3.next()).e;
                if (str != null) {
                    arrayList3.add(str);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (true ^ AbstractC8011tn2.o((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            if (!arrayList4.isEmpty()) {
                return "[background context, pichhle 90s: " + AbstractC5868ln2.p0(this.b, AbstractC6552oM.Q(arrayList4, " … ", null, null, null, 62)) + "]";
            }
            return "[background: pichhle 90s me " + (size >= 2 ? size + " alag log" : size == 1 ? "koi aur" : "background me koi") + " ~" + i2 + "s baat kar rahe the, par tujhe address nahi kiya — tune wo nahi suna. Agar user kisi aisi baat ka zikr kare jo tune nahi suni, guess mat karna, pooch lena.]";
        }
    }
}
