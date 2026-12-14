package defpackage;

import android.graphics.RenderNode;
import android.icu.text.Transliterator;
import android.net.wifi.p2p.WifiP2pConfig;

/* JADX INFO: renamed from: Pm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1610Pm0 {
    public static /* synthetic */ RenderNode f() {
        return new RenderNode("orb3d");
    }

    public static /* synthetic */ WifiP2pConfig.Builder j() {
        return new WifiP2pConfig.Builder();
    }

    public static /* bridge */ /* synthetic */ boolean v(Object obj) {
        return obj instanceof Transliterator;
    }
}
