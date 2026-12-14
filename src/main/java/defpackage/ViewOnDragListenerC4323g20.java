package defpackage;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import defpackage.AbstractC2902ai1;

/* JADX INFO: renamed from: g20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC4323g20 implements View.OnDragListener, InterfaceC4055f20 {
    public final C4859i20 a = new C4859i20();
    public final C0346Di b = new C0346Di(0);
    public final DragAndDropModifierOnDragListener$modifier$1 c = new AbstractC4776hi1() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.b.a.hashCode();
        }

        @Override // defpackage.AbstractC4776hi1
        public final AbstractC2902ai1 m() {
            return this.b.a;
        }

        @Override // defpackage.AbstractC4776hi1
        public final /* bridge */ /* synthetic */ void n(AbstractC2902ai1 abstractC2902ai1) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        LW1 lw1 = new LW1(dragEvent, 21);
        int action = dragEvent.getAction();
        EnumC2779aF2 enumC2779aF2 = EnumC2779aF2.O;
        C4859i20 c4859i20 = this.a;
        switch (action) {
            case 1:
                c4859i20.getClass();
                C4696hQ1 c4696hQ1 = new C4696hQ1();
                C4591h20 c4591h20 = new C4591h20(lw1, c4859i20, c4696hQ1);
                if (c4591h20.k(c4859i20) == enumC2779aF2) {
                    Wb3.g(c4859i20, c4591h20);
                }
                boolean z = c4696hQ1.O;
                C0346Di c0346Di = this.b;
                c0346Di.getClass();
                C9327yi c9327yi = new C9327yi(c0346Di);
                while (c9327yi.hasNext()) {
                    ((C4859i20) c9327yi.next()).U0(lw1);
                }
                return z;
            case 2:
                c4859i20.T0(lw1);
                return false;
            case 3:
                return c4859i20.Q0(lw1);
            case 4:
                c4859i20.getClass();
                I i = new I(lw1, 21);
                if (i.k(c4859i20) != enumC2779aF2) {
                    return false;
                }
                Wb3.g(c4859i20, i);
                return false;
            case 5:
                c4859i20.R0(lw1);
                return false;
            case 6:
                c4859i20.S0(lw1);
                return false;
            default:
                return false;
        }
    }
}
