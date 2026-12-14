package defpackage;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: gy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4571gy extends Exception {
    public static final Set P = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));
    public final int O;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));
    }

    public C4571gy(RuntimeException runtimeException) {
        super("Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.", runtimeException);
        this.O = 10001;
        if (P.contains(10001)) {
            new CameraAccessException(10001, null, runtimeException);
        }
    }

    public static C4571gy a(CameraAccessException cameraAccessException) {
        return new C4571gy(cameraAccessException);
    }

    public C4571gy(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.O = cameraAccessException.getReason();
    }

    public C4571gy(String str, AssertionError assertionError) {
        super(String.format("%s (%d): %s", "CAMERA_CHARACTERISTICS_CREATION_ERROR", 10002, str), assertionError);
        this.O = 10002;
        if (P.contains(10002)) {
            new CameraAccessException(10002, str, assertionError);
        }
    }
}
