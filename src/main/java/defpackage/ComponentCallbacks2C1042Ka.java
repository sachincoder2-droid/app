package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: Ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C1042Ka implements ComponentCallbacks2 {
    public final /* synthetic */ Configuration O;
    public final /* synthetic */ C7789sz0 P;

    public ComponentCallbacks2C1042Ka(Configuration configuration, C7789sz0 c7789sz0) {
        this.O = configuration;
        this.P = c7789sz0;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.O;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.P.a.entrySet().iterator();
        while (it.hasNext()) {
            C7254qz0 c7254qz0 = (C7254qz0) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (c7254qz0 == null || Configuration.needNewResources(iUpdateFrom, c7254qz0.b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.P.a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        this.P.a.clear();
    }
}
