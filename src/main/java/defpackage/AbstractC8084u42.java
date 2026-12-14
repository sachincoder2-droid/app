package defpackage;

import java.util.Collections;

/* JADX INFO: renamed from: u42, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8084u42 {
    public static final /* synthetic */ InterfaceC2777aF0[] a;

    static {
        C3446ck1 c3446ck1 = new C3446ck1("stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;");
        DQ1.a.getClass();
        a = new InterfaceC2777aF0[]{c3446ck1, new C3446ck1("progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;"), new C3446ck1("paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C3446ck1("liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3446ck1("focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3446ck1("isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3446ck1("isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3446ck1("contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;"), new C3446ck1("contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3446ck1("traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F"), new C3446ck1("horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C3446ck1("verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C3446ck1("role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3446ck1("testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C3446ck1("textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C3446ck1("isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3446ck1("editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C3446ck1("textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"), new C3446ck1("imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3446ck1("selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3446ck1("collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;"), new C3446ck1("collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;"), new C3446ck1("toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;"), new C3446ck1("isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C3446ck1("maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C3446ck1("customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;")};
        C8352v42 c8352v42 = C7548s42.a;
        C8352v42 c8352v43 = AbstractC4871i42.a;
    }

    public static final C8352v42 a(String str) {
        C8352v42 c8352v42 = new C8352v42(str);
        c8352v42.c = true;
        return c8352v42;
    }

    public static final C8352v42 b(String str, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return new C8352v42(str, true, interfaceC0555Fi0);
    }

    public static void c(C5137j42 c5137j42, InterfaceC0139Bi0 interfaceC0139Bi0) {
        c5137j42.f(AbstractC4871i42.a, new I0(null, interfaceC0139Bi0));
    }

    public static final void d(C5137j42 c5137j42) {
        C8352v42 c8352v42 = C7548s42.a;
        c5137j42.f(C7548s42.h, UG2.a);
    }

    public static final void e(C5137j42 c5137j42, String str) {
        C8352v42 c8352v42 = C7548s42.a;
        c5137j42.f(C7548s42.a, Collections.singletonList(str));
    }

    public static final void f(C5137j42 c5137j42) {
        C8352v42 c8352v42 = C7548s42.j;
        InterfaceC2777aF0 interfaceC2777aF0 = a[3];
        c8352v42.a(c5137j42, new C4155fP0());
    }

    public static final void g(C5137j42 c5137j42, int i) {
        C8352v42 c8352v42 = C7548s42.s;
        InterfaceC2777aF0 interfaceC2777aF0 = a[12];
        c8352v42.a(c5137j42, new C6058mW1(i));
    }

    public static final void h(C5137j42 c5137j42) {
        C8352v42 c8352v42 = C7548s42.l;
        InterfaceC2777aF0 interfaceC2777aF0 = a[6];
        c8352v42.a(c5137j42, Boolean.TRUE);
    }
}
