package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Bi3 implements Ai3 {
    public final ArrayList a;

    public Bi3(Context context, C9599zi3 c9599zi3) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (c9599zi3.b) {
            arrayList.add(new Fi3(context, c9599zi3));
        }
    }

    @Override // defpackage.Ai3
    public final void a(C0991Jn0 c0991Jn0) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Ai3) it.next()).a(c0991Jn0);
        }
    }
}
