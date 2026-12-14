package defpackage;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC7738sm1("activity")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"LE2;", "Lum1;", "LD2;", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0})
public class E2 extends AbstractC8274um1 {
    public final Activity c;

    public E2(Context context) {
        for (Object obj : Z42.h(context, G1.R)) {
            if (((Context) obj) instanceof Activity) {
                this.c = (Activity) obj;
            }
        }
        obj = null;
        this.c = (Activity) obj;
    }

    @Override // defpackage.AbstractC8274um1
    public final AbstractC2439Xl1 a() {
        return new D2(this);
    }

    @Override // defpackage.AbstractC8274um1
    public final AbstractC2439Xl1 c(AbstractC2439Xl1 abstractC2439Xl1) {
        throw new IllegalStateException(AbstractC3708dj.l(new StringBuilder("Destination "), ((D2) abstractC2439Xl1).U, " does not have an Intent set.").toString());
    }

    @Override // defpackage.AbstractC8274um1
    public final boolean f() {
        Activity activity = this.c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
