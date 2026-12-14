package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: renamed from: sJ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7613sJ1 {
    public final List a;
    public final C7416rb b;
    public final int c;
    public int d;

    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    public C7613sJ1(List list, C7416rb c7416rb) {
        this.a = list;
        this.b = c7416rb;
        MotionEvent motionEvent = c7416rb != null ? (MotionEvent) ((YJ1) c7416rb.R).Q : null;
        int i = 0;
        this.c = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = c7416rb != null ? (MotionEvent) ((YJ1) c7416rb.R).Q : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = c7416rb != null ? (MotionEvent) ((YJ1) c7416rb.R).Q : null;
        int i2 = 1;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i = 1;
            } else if (actionMasked == 1) {
                i = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i = 1;
                        break;
                    case 6:
                        i = 2;
                        break;
                    case 7:
                        i = 3;
                        break;
                    case 8:
                        i = 6;
                        break;
                    case 9:
                        i = 4;
                        break;
                    case 10:
                        i = 5;
                        break;
                }
            } else {
                i = 3;
            }
            i2 = i;
        } else {
            int size = list.size();
            while (i < size) {
                C9489zJ1 c9489zJ1 = (C9489zJ1) list.get(i);
                if (AbstractC7158qc3.e(c9489zJ1)) {
                    i2 = 2;
                } else if (!AbstractC7158qc3.c(c9489zJ1)) {
                    i++;
                }
            }
            i2 = 3;
        }
        this.d = i2;
    }
}
