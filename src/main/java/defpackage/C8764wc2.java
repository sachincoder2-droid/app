package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: wc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8764wc2 implements InterfaceC3035bC2 {
    public static final List e = AbstractC6820pM.i("thoda sa nakhra — jaane ka mann nahi hai tumhara", "pyaar bhari fikr — khana, neend, dhyaan rakhna", "us mazaak pe ek chhoti si chhed jo abhi chal raha tha", "aaj ki baat ka ek pyaara sa yaad-dilaana", "seedha, sweet, chhota — bas ek line", "halki si udaasi ki wo ja rahe hain, par has ke", "excited — kal ke liye, ya jo plan tha uske liye");
    public final C6734p21 a;
    public final long b = 2000;
    public final List c = Collections.singletonList("go_to_sleep");
    public final Object d = new Object();

    public C8764wc2(C6734p21 c6734p21) {
        this.a = c6734p21;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x009c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b2 -> B:31:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.InterfaceC3035bC2
    public final java.lang.Object b(java.lang.String r25, org.json.JSONObject r26, defpackage.InterfaceC4174fU r27) {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8764wc2.b(java.lang.String, org.json.JSONObject, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("go_to_sleep"));
    }

    public final C7692sc2 d() {
        C7692sc2 c7692sc2;
        UH0 uh0 = UH0.a;
        String strD = UH0.d(uh0, 0L, 3);
        long j = UH0.c;
        String strD2 = UH0.d(uh0, 60000L, 2);
        String strG = UH0.g(3, 0L);
        long j2 = UH0.f;
        String strS = C0675Gm0.S(3, 0L);
        C6734p21 c6734p21 = this.a;
        c6734p21.getClass();
        if (System.currentTimeMillis() - c6734p21.a.o4 < 90000) {
            return new C7692sc2(null, 5, true);
        }
        if (strD == null || !(!AbstractC8011tn2.o(strD))) {
            strD = null;
        }
        if (strG == null || !(!AbstractC8011tn2.o(strG))) {
            strG = null;
        }
        boolean z = strG != null && (strD == null || j2 >= j);
        if (z) {
            strD = strG;
        }
        if (strD == null) {
            if (strD2 == null || !(!AbstractC8011tn2.o(strD2)) || (strG != null && j <= j2)) {
                strD2 = null;
            }
            if (strD2 == null || AbstractC6392nk2.k(strD2) != 1) {
                return new C7692sc2(null, 9, false);
            }
            c7692sc2 = new C7692sc2(strD2, 3, true);
        } else {
            if (AbstractC6392nk2.k(strD) == 1) {
                return new C7692sc2(strD, z ? 2 : 1, true);
            }
            boolean zL = AbstractC6392nk2.l(strD);
            if (zL) {
                String string = strS != null ? AbstractC5868ln2.s0(strS).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() != 0) {
                    String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(string)), " ");
                    List list = AbstractC6392nk2.X;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                return new C7692sc2(strD, 4, true);
                            }
                        }
                    }
                }
            }
            if (C1200Ln1.f(strD, null).a == 3) {
                return new C7692sc2(strD, 8, false);
            }
            c7692sc2 = new C7692sc2(strD, zL ? 6 : 7, false);
        }
        return c7692sc2;
    }
}
