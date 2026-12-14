package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class KA {
    public final ArrayList a;

    public KA(int i) {
        switch (i) {
            case 1:
                this.a = new ArrayList(20);
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public void a(String str, String str2) {
        AbstractC4480gc3.a(str);
        AbstractC4480gc3.b(str2, str);
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(AbstractC5868ln2.s0(str2).toString());
    }

    public C2558Yp0 b() {
        return new C2558Yp0((String[]) this.a.toArray(new String[0]));
    }

    public boolean c(Class cls) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((BN1) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public BN1 d(Class cls) {
        for (BN1 bn1 : this.a) {
            if (bn1.getClass() == cls) {
                return bn1;
            }
        }
        return null;
    }

    public ArrayList e(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (BN1 bn1 : this.a) {
            if (cls.isAssignableFrom(bn1.getClass())) {
                arrayList.add(bn1);
            }
        }
        return arrayList;
    }

    public void f(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void g(String str, String str2) {
        AbstractC4480gc3.a(str);
        AbstractC4480gc3.b(str2, str);
        f(str);
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(AbstractC5868ln2.s0(str2).toString());
    }

    public KA(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }
}
