var minMoves = function(target, maxDoubles) {
    let ans = 0
    while(target > 1 && maxDoubles > 0) {
        if(target % 2 == 0) {
            target /= 2
            maxDoubles -= 1 
        } else target -= 1
        ans += 1
    }
    return ans + target - 1
};