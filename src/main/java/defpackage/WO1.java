package defpackage;

import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class WO1 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final TreeMap b = new TreeMap(new C3611dN(false));
    public final C1297Mm c;
    public final C1297Mm d;

    public WO1(C7398rW2 c7398rW2) {
        C6129mm c6129mm = C6129mm.c;
        Iterator it = new ArrayList(C6129mm.k).iterator();
        while (true) {
            C1297Mm c1297Mm = null;
            if (!it.hasNext()) {
                break;
            }
            C6129mm c6129mm2 = (C6129mm) it.next();
            Re3.f("Currently only support ConstantQuality", c6129mm2 instanceof C6129mm);
            InterfaceC9164y60 interfaceC9164y60B = c7398rW2.B(c6129mm2.a);
            if (interfaceC9164y60B != null) {
                interfaceC9164y60B.toString();
                if (!interfaceC9164y60B.c().isEmpty()) {
                    int iD = interfaceC9164y60B.d();
                    int iA = interfaceC9164y60B.a();
                    List listB = interfaceC9164y60B.b();
                    List listC = interfaceC9164y60B.c();
                    Re3.b("Should contain at least one VideoProfile.", !listC.isEmpty());
                    c1297Mm = new C1297Mm(iD, iA, Collections.unmodifiableList(new ArrayList(listB)), Collections.unmodifiableList(new ArrayList(listC)), listB.isEmpty() ? null : (C0670Gl) listB.get(0), (C0878Il) listC.get(0));
                }
                if (c1297Mm == null) {
                    Objects.toString(c6129mm2);
                } else {
                    C0878Il c0878Il = c1297Mm.f;
                    this.b.put(new Size(c0878Il.e, c0878Il.f), c6129mm2);
                    this.a.put(c6129mm2, c1297Mm);
                }
            }
        }
        if (this.a.isEmpty()) {
            this.d = null;
            this.c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.a.values());
            this.c = (C1297Mm) arrayDeque.peekFirst();
            this.d = (C1297Mm) arrayDeque.peekLast();
        }
    }

    public final C1297Mm a(C6129mm c6129mm) {
        Re3.b("Unknown quality: " + c6129mm, C6129mm.j.contains(c6129mm));
        if (c6129mm == C6129mm.h) {
            return this.c;
        }
        return c6129mm == C6129mm.g ? this.d : (C1297Mm) this.a.get(c6129mm);
    }
}
