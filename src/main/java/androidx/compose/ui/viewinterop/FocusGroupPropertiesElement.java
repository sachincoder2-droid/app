package androidx.compose.ui.viewinterop;

import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/viewinterop/FocusGroupPropertiesElement;", "Lhi1;", "Lpf0;", "<init>", "()V", "ui_release"}, k = 1, mv = {1, 8, 0})
final class FocusGroupPropertiesElement extends AbstractC4776hi1 {
    public static final FocusGroupPropertiesElement b = new FocusGroupPropertiesElement();

    private FocusGroupPropertiesElement() {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return -1929324230;
    }

    @Override // defpackage.AbstractC4776hi1
    public final AbstractC2902ai1 m() {
        return new ViewTreeObserverOnGlobalFocusChangeListenerC6902pf0();
    }

    @Override // defpackage.AbstractC4776hi1
    public final /* bridge */ /* synthetic */ void n(AbstractC2902ai1 abstractC2902ai1) {
    }
}
