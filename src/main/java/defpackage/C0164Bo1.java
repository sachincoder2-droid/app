package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Bo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0164Bo1 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public final boolean d;
    public final Bundle e;
    public final ArrayList f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public boolean j;

    public C0164Bo1(String str, PendingIntent pendingIntent) {
        this(null, str, pendingIntent, new Bundle());
    }

    public final C0268Co1 a() {
        if (this.i && this.c == null) {
            throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            if (it.hasNext()) {
                AbstractC9355yo2.m(it.next());
                throw null;
            }
        }
        return new C0268Co1(this.a, this.b, this.c, this.e, arrayList2.isEmpty() ? null : (IS1[]) arrayList2.toArray(new IS1[arrayList2.size()]), arrayList.isEmpty() ? null : (IS1[]) arrayList.toArray(new IS1[arrayList.size()]), this.d, this.g, this.h, this.i, this.j);
    }

    public C0164Bo1(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        this.d = true;
        this.h = true;
        this.a = iconCompat;
        this.b = C0892Io1.c(charSequence);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = 0;
        this.h = true;
        this.i = false;
        this.j = false;
    }
}
