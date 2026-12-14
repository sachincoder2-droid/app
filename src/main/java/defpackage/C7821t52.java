package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: t52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7821t52 {
    public final InterfaceC7553s52 a;

    public C7821t52(ArrayList arrayList, Executor executor, C8320uy c8320uy) {
        if (Build.VERSION.SDK_INT < 28) {
            this.a = new C7285r52(arrayList, executor, c8320uy);
        } else {
            this.a = new C7018q52(arrayList, executor, c8320uy);
        }
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) ((C8582vw1) it.next()).a.c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7821t52)) {
            return false;
        }
        return this.a.equals(((C7821t52) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
