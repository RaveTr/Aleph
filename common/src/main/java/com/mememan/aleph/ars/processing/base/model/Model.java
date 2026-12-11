package com.mememan.aleph.ars.processing.base.model;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public interface Model<ID, ST extends SlotTransform<ST>, MS extends ModelSlot<ID, ST>> {
    int ABSENT_SLOT_INDEX = -1;

    MS slotAt(int targetSlotIdx);

    int indexOf(ID targetSlotId);
    int parentIndexAt(int targetSlotIdx);

    int levelAt(int targetSlotIdx);

    int childCount(int targetSlotIdx);
    int childAt(int targetSlotIdx, int relativeChildIdx);

    int slotIndexAt(int targetRank, int relativeSlotIdx);
    int countSlotsInRank(int targetRank);

    int slotCount();
    int rankCount();

    default ST restAt(int targetSlotIdx) {
        return slotAt(targetSlotIdx).getDefaultTransform();
    }

    @Nullable
    default MS slotBy(ID targetSlotId) {
        int targetSlotIdx = indexOf(targetSlotId);

        return targetSlotIdx == ABSENT_SLOT_INDEX ? null : slotAt(targetSlotIdx);
    }

    default MS requireSlotBy(ID targetSlotId) {
        return slotAt(requireIndexOf(targetSlotId));
    }

    default MS requireSlotBy(MS targetSlot) {
        return slotAt(requireIndexOf(targetSlot));
    }

    default int indexOf(MS targetSlot) {
        return indexOf(targetSlot.getId());
    }

    default int requireIndexOf(ID targetSlotId) {
        int targetSlotIdx = indexOf(targetSlotId);

        if (targetSlotIdx == ABSENT_SLOT_INDEX) throw new UnknownSlotException(targetSlotId);
        else return targetSlotIdx;
    }

    default int requireIndexOf(MS targetSlot) {
        return requireIndexOf(targetSlot.getId());
    }

    default boolean contains(int targetSlotIdx) {
        return targetSlotIdx >= 0 && targetSlotIdx < slotCount();
    }

    default boolean contains(ID targetSlotId) {
        return indexOf(targetSlotId) != ABSENT_SLOT_INDEX;
    }

    default boolean contains(MS targetSlot) {
        return targetSlot != null && indexOf(targetSlot) != ABSENT_SLOT_INDEX;
    }

    default boolean isRoot(int targetSlotIdx) {
        return parentIndexAt(targetSlotIdx) == ABSENT_SLOT_INDEX;
    }

    default boolean isLeaf(int targetSlotIdx) {
        return childCount(targetSlotIdx) == 0;
    }

    default IntList parentIndicesOf(int targetSlotIdx) {
        IntArrayList parentIndices = new IntArrayList(levelAt(targetSlotIdx));

        for (int parentIdx = parentIndexAt(targetSlotIdx); parentIdx != ABSENT_SLOT_INDEX; parentIdx = parentIndexAt(parentIdx)) {
            parentIndices.add(parentIdx);
        }

        for (int lowIdx = 0, highIdx = parentIndices.size() - 1; lowIdx < highIdx; lowIdx++, highIdx--) {
            int swap = parentIndices.getInt(lowIdx);

            parentIndices.set(lowIdx, parentIndices.getInt(highIdx));
            parentIndices.set(highIdx, swap);
        }

        return parentIndices;
    }

    default IntList childIndicesOf(int targetSlotIdx) {
        int childCount = childCount(targetSlotIdx);
        IntArrayList childIndices = new IntArrayList(childCount);

        for (int relativeChildIdx = 0; relativeChildIdx < childCount; relativeChildIdx++) {
            childIndices.add(childAt(targetSlotIdx, relativeChildIdx));
        }

        return childIndices;
    }

    default List<MS> parentsOf(int targetSlotIdx) {
        IntList parentIndices = parentIndicesOf(targetSlotIdx);
        List<MS> parents = new ArrayList<>(parentIndices.size());

        for (int idx = 0; idx < parentIndices.size(); idx++) {
            parents.add(slotAt(parentIndices.getInt(idx)));
        }

        return parents;
    }

    default List<MS> parentsOf(ID targetSlotId) {
        return parentsOf(requireIndexOf(targetSlotId));
    }

    default List<MS> parentsOf(MS targetSlot) {
        return parentsOf(requireIndexOf(targetSlot));
    }

    default List<MS> childrenOf(int targetSlotIdx) {
        int childCount = childCount(targetSlotIdx);
        List<MS> children = new ObjectArrayList<>(childCount);

        for (int relativeChildIdx = 0; relativeChildIdx < childCount; relativeChildIdx++) {
            children.add(slotAt(childAt(targetSlotIdx, relativeChildIdx)));
        }

        return children;
    }

    default List<MS> childrenOf(ID targetSlotId) {
        return childrenOf(requireIndexOf(targetSlotId));
    }

    default List<MS> childrenOf(MS targetSlot) {
        return childrenOf(requireIndexOf(targetSlot));
    }

    default int subtreeSize(int targetSlotIdx) {
        int slotLevel = levelAt(targetSlotIdx);
        int slotCount = slotCount();
        int endIdx = targetSlotIdx + 1;

        while (endIdx < slotCount && levelAt(endIdx) > slotLevel) {
            endIdx++;
        }

        return endIdx - targetSlotIdx;
    }

    default boolean isEmpty() {
        return slotCount() == 0;
    }

    default boolean isFlat() {
        return rankCount() <= 1;
    }
}
