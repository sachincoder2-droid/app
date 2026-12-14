package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class Og3 {
    public static C6986pz0 a;

    public static C2053Tt a(int i, int i2, int i3) {
        C2053Tt uq;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if (i != -2) {
            if (i == -1) {
                if (i2 == 1) {
                    return new UQ(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i != 0) {
                if (i != Integer.MAX_VALUE) {
                    return i2 == 1 ? new C2053Tt(i, null) : new UQ(i, i2, null);
                }
                return new C2053Tt(Reader.READ_DONE, null);
            }
            uq = i2 == 1 ? new C2053Tt(0, null) : new UQ(1, i2, null);
        } else if (i2 == 1) {
            InterfaceC8659wD.e.getClass();
            uq = new C2053Tt(C8391vD.b, null);
        } else {
            uq = new UQ(1, i2, null);
        }
        return uq;
    }

    public static final int b(String str, ArrayList arrayList) {
        Integer num;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (AbstractC8011tn2.u(str, AbstractC5868ln2.v0((String) obj, '*', '$'), false)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((String) it.next()).length());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((String) it.next()).length());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
