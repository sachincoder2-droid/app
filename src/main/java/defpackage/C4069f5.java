package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;

/* JADX INFO: renamed from: f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4069f5 implements BN1 {
    public final Range a;

    public C4069f5(C9124xy c9124xy) {
        Range[] rangeArr = (Range[]) c9124xy.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        Range range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range range2 : rangeArr) {
                Range range3 = new Range(Integer.valueOf(((Integer) range2.getLower()).intValue() >= 1000 ? ((Integer) range2.getLower()).intValue() / 1000 : ((Integer) range2.getLower()).intValue()), Integer.valueOf(((Integer) range2.getUpper()).intValue() >= 1000 ? ((Integer) range2.getUpper()).intValue() / 1000 : ((Integer) range2.getUpper()).intValue()));
                if (((Integer) range3.getUpper()).intValue() == 30 && (range == null || ((Integer) range3.getLower()).intValue() < ((Integer) range.getLower()).intValue())) {
                    range = range3;
                }
            }
        }
        this.a = range;
    }
}
