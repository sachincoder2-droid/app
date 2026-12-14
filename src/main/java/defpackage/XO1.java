package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class XO1 implements WK2 {
    public final C3880eN1 b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public XO1(InterfaceC1449Ny interfaceC1449Ny) {
        InterfaceC8896x60 interfaceC8896x60K = interfaceC1449Ny.k();
        for (W30 w30 : interfaceC1449Ny.a()) {
            if (Integer.valueOf(w30.a).equals(3) && w30.b == 10) {
                interfaceC8896x60K = new C7398rW2(interfaceC8896x60K);
                break;
            }
        }
        this.b = new C3880eN1(new NY(interfaceC8896x60K, interfaceC1449Ny.l()), interfaceC1449Ny, BZ.a);
        for (W30 w31 : interfaceC1449Ny.a()) {
            WO1 wo1 = new WO1(new C7398rW2(this.b, w31));
            if (!new ArrayList(wo1.a.keySet()).isEmpty()) {
                this.c.put(w31, wo1);
            }
        }
    }

    public static boolean e(W30 w30) {
        int i = w30.a;
        return (i == 0 || i == 2 || w30.b == 0) ? false : true;
    }

    @Override // defpackage.WK2
    public final C1297Mm a(C6129mm c6129mm, W30 w30) {
        WO1 wo1D = d(w30);
        if (wo1D == null) {
            return null;
        }
        return wo1D.a(c6129mm);
    }

    @Override // defpackage.WK2
    public final C1297Mm b(Size size, W30 w30) {
        C6129mm c6129mm;
        WO1 wo1D = d(w30);
        C1297Mm c1297MmA = null;
        if (wo1D != null) {
            TreeMap treeMap = wo1D.b;
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(size);
            if (entryCeilingEntry != null) {
                c6129mm = (C6129mm) entryCeilingEntry.getValue();
            } else {
                Map.Entry entryFloorEntry = treeMap.floorEntry(size);
                c6129mm = entryFloorEntry != null ? (C6129mm) entryFloorEntry.getValue() : C6129mm.i;
            }
            Objects.toString(c6129mm);
            Objects.toString(size);
            if (c6129mm != C6129mm.i && (c1297MmA = wo1D.a(c6129mm)) == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
            }
        }
        return c1297MmA;
    }

    @Override // defpackage.WK2
    public final ArrayList c(W30 w30) {
        WO1 wo1D = d(w30);
        return wo1D == null ? new ArrayList() : new ArrayList(wo1D.a.keySet());
    }

    public final WO1 d(W30 w30) {
        boolean zContains;
        boolean zE = e(w30);
        HashMap map = this.c;
        if (zE) {
            return (WO1) map.get(w30);
        }
        HashMap map2 = this.d;
        if (map2.containsKey(w30)) {
            return (WO1) map2.get(w30);
        }
        Set setKeySet = map.keySet();
        if (!e(w30)) {
            Iterator it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    zContains = false;
                    break;
                }
                W30 w31 = (W30) it.next();
                Re3.f("Fully specified range is not actually fully specified.", e(w31));
                int i = w30.b;
                if (i == 0 || i == w31.b) {
                    Re3.f("Fully specified range is not actually fully specified.", e(w31));
                    int i2 = w30.a;
                    if (i2 != 0) {
                        int i3 = w31.a;
                        if ((i2 != 2 || i3 == 1) && i2 != i3) {
                        }
                    }
                    zContains = true;
                    break;
                }
            }
        } else {
            zContains = setKeySet.contains(w30);
        }
        WO1 wo1 = !zContains ? null : new WO1(new C7398rW2(this.b, w30));
        map2.put(w30, wo1);
        return wo1;
    }
}
