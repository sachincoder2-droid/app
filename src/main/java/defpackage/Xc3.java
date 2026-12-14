package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Xc3 implements Tc3 {
    public final ArrayList a;

    public Xc3(Context context, Qc3 qc3) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (qc3.b) {
            arrayList.add(new C5823ld3(context, qc3));
        }
    }

    @Override // defpackage.Tc3
    public final void a(AW2 aw2) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Tc3) it.next()).a(aw2);
        }
    }
}
