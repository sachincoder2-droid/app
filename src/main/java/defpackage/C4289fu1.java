package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: fu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4289fu1 implements InterfaceC3035bC2 {
    public static final List c = AbstractC6820pM.i("query", "setting", "name", "page", "key", "q");
    public final Context a;
    public final List b = Collections.singletonList("open_setting");

    public C4289fu1(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01b6 -> B:78:0x01b9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(defpackage.C4289fu1 r20, defpackage.H52 r21, java.lang.String r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4289fu1.d(fu1, H52, java.lang.String, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C3486cu1(this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("open_setting"));
    }
}
