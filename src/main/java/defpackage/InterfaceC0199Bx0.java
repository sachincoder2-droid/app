package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: renamed from: Bx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0199Bx0 extends WN1 {
    public static final C0358Dl m = new C0358Dl(null, "camerax.core.imageOutput.targetAspectRatio", AbstractC0762Hi.class);
    public static final C0358Dl n;
    public static final C0358Dl o;
    public static final C0358Dl p;
    public static final C0358Dl q;
    public static final C0358Dl r;
    public static final C0358Dl s;
    public static final C0358Dl t;
    public static final C0358Dl u;
    public static final C0358Dl v;

    static {
        Class cls = Integer.TYPE;
        n = new C0358Dl(null, "camerax.core.imageOutput.targetRotation", cls);
        o = new C0358Dl(null, "camerax.core.imageOutput.appTargetRotation", cls);
        p = new C0358Dl(null, "camerax.core.imageOutput.mirrorMode", cls);
        q = new C0358Dl(null, "camerax.core.imageOutput.targetResolution", Size.class);
        r = new C0358Dl(null, "camerax.core.imageOutput.defaultResolution", Size.class);
        s = new C0358Dl(null, "camerax.core.imageOutput.maxResolution", Size.class);
        t = new C0358Dl(null, "camerax.core.imageOutput.supportedResolutions", List.class);
        u = new C0358Dl(null, "camerax.core.imageOutput.resolutionSelector", C4980iU1.class);
        v = new C0358Dl(null, "camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void v(InterfaceC0199Bx0 interfaceC0199Bx0) {
        boolean zA = interfaceC0199Bx0.a(m);
        boolean z = ((Size) interfaceC0199Bx0.d(q, null)) != null;
        if (zA && z) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((C4980iU1) interfaceC0199Bx0.d(u, null)) != null) {
            if (zA || z) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }
}
