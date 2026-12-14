package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* JADX INFO: renamed from: La, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C1146La implements ComponentCallbacks2 {
    public final /* synthetic */ C6854pU1 O;

    public ComponentCallbacks2C1146La(C6854pU1 c6854pU1) {
        this.O = c6854pU1;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C6854pU1 c6854pU1 = this.O;
        synchronized (c6854pU1) {
            c6854pU1.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C6854pU1 c6854pU1 = this.O;
        synchronized (c6854pU1) {
            c6854pU1.a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        C6854pU1 c6854pU1 = this.O;
        synchronized (c6854pU1) {
            c6854pU1.a.a();
        }
    }
}
