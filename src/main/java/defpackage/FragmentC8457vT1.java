package defpackage;

import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;

/* JADX INFO: renamed from: vT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"LvT1;", "Landroid/app/Fragment;", "<init>", "()V", "RF0", "Bg3", "uT1", "lifecycle-runtime_release"}, k = 1, mv = {1, 8, 0})
public class FragmentC8457vT1 extends Fragment {
    public static final /* synthetic */ int P = 0;
    public RF0 O;

    public final void a(EnumC3077bN0 enumC3077bN0) {
        if (Build.VERSION.SDK_INT < 29) {
            Bg3.a(getActivity(), enumC3077bN0);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC3077bN0.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC3077bN0.ON_DESTROY);
        this.O = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC3077bN0.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        RF0 rf0 = this.O;
        if (rf0 != null) {
            ((C7086qL1) rf0.P).c();
        }
        a(EnumC3077bN0.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        RF0 rf0 = this.O;
        if (rf0 != null) {
            C7086qL1 c7086qL1 = (C7086qL1) rf0.P;
            int i = c7086qL1.O + 1;
            c7086qL1.O = i;
            if (i == 1 && c7086qL1.R) {
                c7086qL1.T.d(EnumC3077bN0.ON_START);
                c7086qL1.R = false;
            }
        }
        a(EnumC3077bN0.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC3077bN0.ON_STOP);
    }
}
