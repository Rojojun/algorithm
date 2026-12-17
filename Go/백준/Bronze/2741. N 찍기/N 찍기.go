package main

import "fmt"

func main() {
    var len int
    fmt.Scan(&len)
    
    for i := 0; i < len; i++ {
        fmt.Println(i + 1)
    }
}