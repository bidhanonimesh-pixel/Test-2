package com.candy.assistant;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutomationEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/candy/assistant/UiEl;", "", "label", "", "role", "fullId", "bounds", "Landroid/graphics/Rect;", "editable", "", "checked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;ZLjava/lang/Boolean;)V", "getLabel", "()Ljava/lang/String;", "getRole", "getFullId", "getBounds", "()Landroid/graphics/Rect;", "getEditable", "()Z", "getChecked", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = EnergyCoreView.BARS)
final class UiEl {
    private final Rect bounds;
    private final Boolean checked;
    private final boolean editable;
    private final String fullId;
    private final String label;
    private final String role;

    public UiEl(String label, String role, String fullId, Rect bounds, boolean editable, Boolean checked) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(fullId, "fullId");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.label = label;
        this.role = role;
        this.fullId = fullId;
        this.bounds = bounds;
        this.editable = editable;
        this.checked = checked;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getFullId() {
        return this.fullId;
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final Boolean getChecked() {
        return this.checked;
    }
}
